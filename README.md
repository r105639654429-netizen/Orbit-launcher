# Orbit Launcher

Launcher Android em desenvolvimento para Minecraft: Java Edition. Além do protótipo de interface, o projeto agora testa uma base completa de launcher Android usando Fold Craft Launcher (FCL), com uma identidade Orbit aplicada durante a compilação.

## Estado atual

### Interface Orbit — protótipo
- Aplicativo Android nativo em Kotlin e Jetpack Compose.
- Interface inicial em preto e azul-gelo.
- Consulta do manifesto oficial e seleção de versões.
- Download do client JAR e verificação SHA-1.
- Download de bibliotecas de artefato e assets.
- Arquivos salvos no armazenamento privado do aplicativo.
- O botão JOGAR permanece desativado nesta interface: ela ainda não chama o motor Java.

### Motor Android — integração Amethyst
- O workflow também prepara uma compilação do Amethyst-Android, projeto baseado em PojavLauncher.
- Fonte upstream fixada no commit `9423d6054115767b56de7ed0b83ed18fc1eba3c2`.
- O build baixa os submódulos upstream e usa o Gradle Wrapper do próprio Amethyst.
- O build aplica a identidade de aplicativo Orbit (nome e application ID) no ambiente de compilação.
- O APK do motor é publicado separadamente como artefato `orbit-launcher-engine-debug`.
- A interface Compose original e o motor Amethyst ainda são dois APKs/alvos de compilação separados; a integração visual e a passagem de configurações entre eles ainda precisam ser implementadas.

### Motor alternativo — Fold Craft Launcher (FCL)
- Novo alvo de compilação baseado no Fold Craft Launcher, que combina o núcleo HMCL com o backend Amethyst-Android.
- Fonte upstream fixada no commit `5b503c050b011566ab5d5f9357300365dfcd3874`.
- Compilação dedicada ARM64, adequada como candidata de teste para celulares Android 64-bit.
- A compilação aplica o nome Orbit, application ID próprio e uma paleta visual unificada preto-noturno/azul-gelo à interface nativa do FCL.
- Os documentos originais EULA e Política de Privacidade, seus links e o fluxo de consentimento do FCL são preservados sem bypass.
- A modificação é identificada como não oficial; os avisos de copyright e a licença GPL-3.0 são mantidos. Não distribuir sem fornecer os avisos e o código-fonte correspondente.
- O APK FCL é um candidato de motor completo, mas cada build precisa ser compilado, instalado e testado no Galaxy A05 antes de ser considerado funcional.

## Limitações e próximos passos
1. Confirmar que o workflow consegue compilar o motor com todos os submódulos, NDK e runtimes necessários.
2. Testar instalação e inicialização do APK do motor em aparelho Android real, incluindo compatibilidade do dispositivo.
3. Integrar a interface Orbit ao motor sem duplicar downloads ou configurações.
4. Adaptar identidade visual, ícone, telas de versão, configurações e experiência de instalação.
5. Preservar autenticação segura, dados do usuário e compatibilidade com as licenças de cada componente.

O APK de interface não é um launcher jogável. O APK do motor só será considerado funcional depois de compilado com sucesso e testado em dispositivo real.

## Build automatizado
O workflow `.github/workflows/android.yml` gera os seguintes artefatos quando os respectivos jobs terminam com sucesso:
- `orbit-interface-prototype`: protótipo da interface Orbit.
- `orbit-launcher-engine-debug`: compilação de depuração do motor Amethyst com identidade de aplicativo Orbit.
- `orbit-launcher-fcl-arm64-debug`: candidato ARM64 baseado no Fold Craft Launcher, com identidade Orbit.

Acompanhe em: https://github.com/r105639654429-netizen/Orbit-launcher/actions

## Licenças e créditos
O motor Amethyst é licenciado sob LGPL-3.0. Atribuição e texto da licença estão em `THIRD_PARTY_NOTICES.md` e `LICENSE-AMETHYST-LGPL-3.0.txt`.

O alvo alternativo FCL é licenciado sob GPL-3.0. A licença está em `LICENSE-FCL-GPL-3.0.txt`. O projeto upstream é https://github.com/FCL-Team/FoldCraftLauncher, fixado no commit `5b503c050b011566ab5d5f9357300365dfcd3874`. O FCL incorpora o núcleo HMCL e o backend Amethyst-Android, além de componentes com licenças próprias. Consulte os avisos do upstream e preserve as obrigações de disponibilização do código-fonte ao redistribuir.
