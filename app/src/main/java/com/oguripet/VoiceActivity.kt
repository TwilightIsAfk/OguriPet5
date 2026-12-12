package com.oguripet
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.widget.Toast

/** Invisible screen that opens the phone's own microphone popup over the current app. */
class VoiceActivity : Activity() {
  private var said: String? = null
  override fun onCreate(b: Bundle?) {
    super.onCreate(b)
    if (b != null) return
    val tag = if (lang == "pt") "pt-BR" else "en-US"
    runCatching {
      startActivityForResult(Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
        .putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
        .putExtra(RecognizerIntent.EXTRA_LANGUAGE, tag), 1)
    }.onFailure {
      Toast.makeText(this, t("Instale ou ative o app Google para usar a voz.", "Install or enable the Google app to use voice."), Toast.LENGTH_LONG).show()
      finish()
    }
  }
  override fun onActivityResult(code: Int, result: Int, data: Intent?) {
    said = data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.firstOrNull()
    finish()
  }
  override fun onDestroy() {
    if (isFinishing) OverlayService.heard(said)
    super.onDestroy()
  }
}
