# OguriPet

Mascote flutuante com IA local (llama.cpp b6000 + Qwen3-0.6B Q4_K_M incluído no APK). Android 12+, arm64. Projeto de fã para uso pessoal; personagem e imagens pertencem à Cygames.

**Estado: ainda não compilado nem testado.** Se o Actions falhar, o log mostra o erro.

## Gerar o APK
1. Extraia o ZIP e envie o conteúdo para a raiz de um repositório, **incluindo a pasta oculta `.github`** (GitHub Desktop ou `git push` preservam; o upload pelo navegador pode ignorá-la).
2. Aba **Actions** > **Build APK** > **Run workflow**.
3. Abra **Releases** no repositório, baixe e instale o `app-debug.apk` (cerca de 500 MB).

A compilação baixa as duas imagens (sem alterações) e o llama.cpp. O `gradle-wrapper.jar` (binário) não está no ZIP; o workflow o gera. Se o Android recusar a atualização, desinstale a versão anterior (isso apaga histórico, memória e personagens).

## Primeiro uso
1. A IA já vem incluída. No primeiro carregamento ela é copiada para a área privada (reserve ~1,5 GB livres). **Selecionar modelo GGUF** é opcional, para trocar de modelo.
2. **Carregar e ver informações do modelo**.
3. **Mostrar Oguri flutuante** > conceda "Sobrepor a outros apps" e toque no botão de novo. Toque duplo abre a caixa de texto; segure para falar (com o microfone ativado); arraste para mover.
4. Voz: instale a voz japonesa offline em Ajustes do Android > Conversão de texto em voz.
5. Microfone: ative em Ajustes do app. Segurar usa o serviço de voz do celular; a chamada pelo nome precisa do idioma offline (ou do reconhecimento online).

## Limitações
- Recomendado 6 GB de RAM ou mais; respostas podem levar dezenas de segundos (somente CPU).
- O modelo pode errar fatos sobre Umamusume. A tradução japonesa é gerada pelo próprio modelo.
- Tela: com o serviço de Acessibilidade ativado, ela lê o texto visível quando você fala com ela e lembra os últimos apps. Não vê imagens. O filtro de bancos e senhas não é perfeito; desligue quando não quiser.
- A internet só é usada para baixar a personalidade por link em **Adicionar personagem**.
- Personagens extras têm histórico e memória próprios. A voz é a japonesa do aparelho, com tom e velocidade ajustáveis.
- A overlay depende da permissão; alguns fabricantes encerram serviços para poupar bateria.
