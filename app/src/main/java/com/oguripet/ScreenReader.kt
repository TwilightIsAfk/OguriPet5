package com.oguripet
import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.view.accessibility.AccessibilityWindowInfo

/** Reads the screen only while the person has it enabled in Android's accessibility settings. Nothing is saved. */
class ScreenReader : AccessibilityService() {
  companion object { var instance: ScreenReader? = null }
  private val recent = ArrayDeque<String>()
  private val sensitive = Regex("bank|banco|nubank|itau|bradesco|santander|caixa|picpay|wallet|paypal|mercadopago|authenticator|password|keepass|bitwarden|lastpass", RegexOption.IGNORE_CASE)

  override fun onServiceConnected() { instance = this }
  override fun onDestroy() { instance = null; super.onDestroy() }
  override fun onInterrupt() {}
  private fun appName(pkg: String) = runCatching { packageManager.getApplicationLabel(packageManager.getApplicationInfo(pkg, 0)).toString() }.getOrDefault(pkg)
  private fun ignored(pkg: String) = pkg == packageName || pkg == "com.android.systemui" || "inputmethod" in pkg || sensitive.containsMatchIn(pkg)
  override fun onAccessibilityEvent(event: AccessibilityEvent) {
    val pkg = event.packageName?.toString() ?: return
    if (ignored(pkg)) return
    val name = appName(pkg)
    if (recent.lastOrNull() != name) { recent.addLast(name); if (recent.size > 5) recent.removeFirst() }
  }
  /** Current app, its visible text and the last apps used. */
  fun describe(): String {
    val history = "Recent apps: " + recent.joinToString(", ")
    val root = windows.filter { it.type == AccessibilityWindowInfo.TYPE_APPLICATION }.mapNotNull { it.root }
      .firstOrNull { it.packageName?.toString() != packageName } ?: return history
    val pkg = root.packageName?.toString() ?: return history
    if (ignored(pkg)) return history
    val text = StringBuilder()
    var secret = false
    fun walk(node: AccessibilityNodeInfo) {
      if (node.isPassword) secret = true
      if (secret || text.length > 700) return
      if (node.isVisibleToUser) (node.text ?: node.contentDescription)?.let { text.append(it.take(100)).append(" | ") }
      for (i in 0 until node.childCount) node.getChild(i)?.let { walk(it) }
    }
    walk(root)
    return if (secret) history else "Current app: ${appName(pkg)}\nOn screen: $text\n$history"
  }
}
