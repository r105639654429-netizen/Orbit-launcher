# Orbit Launcher

Launcher Android em desenvolvimento para Minecraft: Java Edition.

## Estado atual — v0.3.0
- Aplicativo Android nativo em Kotlin e Jetpack Compose.
- Interface inicial em preto e azul-gelo.
- Consulta do manifesto oficial de versões do Minecraft.
- Lista dinâmica e seleção de versões.
- Download do arquivo client JAR da versão escolhida.
- Verificação SHA-1 do JAR antes de concluir a instalação.
- Metadados da versão e JAR salvos no armazenamento privado do aplicativo em `files/minecraft/versions/<versão>/`.

## Limitações importantes
O instalador atual baixa somente o arquivo client JAR e os metadados da versão. Isso **não é uma instalação completa** do Minecraft: ainda faltam bibliotecas, assets, natives, runtime Java compatível com Android, autenticação Microsoft e integração com um mecanismo de execução. O botão de jogar permanece desativado até essas partes serem implementadas e testadas.

A lista do manifesto não garante que todas as versões sejam executáveis no Android.

## Próximas etapas
1. Resolver e baixar bibliotecas e assets exigidos por cada versão.
2. Preparar runtimes Java e arquivos nativos compatíveis com Android/arquitetura do aparelho.
3. Integrar um mecanismo Android compatível e licenciado para executar Minecraft Java.
4. Implementar autenticação Microsoft segura e gerenciamento de instâncias/mods/loaders.

Qualquer integração com Amethyst/PojavLauncher deverá preservar os créditos e cumprir as licenças aplicáveis, incluindo LGPL-3.0 quando pertinente.

## Requisitos de desenvolvimento
- Android SDK 35
- JDK 17
- Android Gradle Plugin 8.7.3
