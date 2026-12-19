# Shadow Launcher

Projeto inicial de um launcher leve para Android, escrito em Kotlin e sem dependencias de interface adicionais.

> **Estado:** base inicial. O runtime Java/Minecraft ainda nao esta incluido, portanto este app ainda nao instala nem inicia o jogo. O pedido de 90/120 Hz e apenas uma preferencia para a tela: suporte real e FPS dependem do aparelho, do Android, da GPU e do jogo.

## Compilar

Requer JDK 17, Android SDK (API 35) e Gradle 8.9:

```sh
gradle assembleDebug
```

O APK de depuracao fica em `app/build/outputs/apk/debug/app-debug.apk`.

## Baixar APK e ZIP pelo GitHub

- Cada push em `main` publica APK e ZIP como artifact na execucao de **Actions > Build Android APK**.
- Para publicar os dois arquivos na pagina **Releases**, crie e envie uma tag `v*`, por exemplo `v0.1.0`. O workflow compila e anexa o APK e um ZIP contendo esse APK.

## Recursos atuais

- Interface Android nativa, sem bibliotecas de UI externas.
- Lista as taxas de atualizacao reportadas pela tela.
- Permite solicitar a maior taxa disponivel ate 120 Hz (ou a maior taxa reportada, se nenhuma for menor ou igual a 120 Hz).

A taxa preferida e uma solicitacao ao sistema, nao uma garantia de 90/120 Hz ou 90/120 FPS.
