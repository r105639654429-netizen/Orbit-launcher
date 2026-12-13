# Orbit Launcher

Launcher Android em desenvolvimento para Minecraft: Java Edition, com interface própria e integração planejada sobre um motor Android existente.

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

## Limitações e próximos passos
1. Confirmar que o workflow consegue compilar o motor com todos os submódulos, NDK e runtimes necessários.
2. Testar instalação e inicialização do APK do motor em aparelho Android real, incluindo compatibilidade do dispositivo.
3. Integrar a interface Orbit ao motor sem duplicar downloads ou configurações.
4. Adaptar identidade visual, ícone, telas de versão, configurações e experiência de instalação.
5. Preservar autenticação segura, dados do usuário e compatibilidade com as licenças de cada componente.

O APK de interface não é um launcher jogável. O APK do motor só será considerado funcional depois de compilado com sucesso e testado em dispositivo real.

## Build automatizado
O workflow `.github/workflows/android.yml` gera dois artefatos separados quando os respectivos jobs terminam com sucesso:
- `orbit-interface-prototype`: protótipo da interface Orbit.
- `orbit-launcher-engine-debug`: compilação de depuração do motor Amethyst com identidade de aplicativo Orbit.

Acompanhe em: https://github.com/r105639654429-netizen/Orbit-launcher/actions

## Licenças e créditos
O motor Amethyst é licenciado sob LGPL-3.0. Atribuição e texto da licença estão em `THIRD_PARTY_NOTICES.md` e `LICENSE-AMETHYST-LGPL-3.0.txt`. Amethyst inclui dependências com licenças próprias; consulte os avisos do projeto upstream antes de redistribuir qualquer build.
