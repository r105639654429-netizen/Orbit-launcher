# Orbit Launcher

Launcher Android para Minecraft: Java Edition.

## Estado atual — fundação do aplicativo
- Projeto Android nativo com Kotlin e Jetpack Compose.
- Identidade visual inicial em preto e azul-gelo.
- Tela inicial com versão selecionada e botão Jogar (ainda sem execução conectada).

## Objetivos do projeto
- Integrar um mecanismo compatível e licenciado para executar Minecraft Java no Android.
- Gerenciar versões release, antigas e snapshots quando suportadas pelo mecanismo integrado.
- Suportar Vanilla, Fabric, Forge e Quilt conforme a compatibilidade de cada versão.
- Oferecer gerenciamento de instâncias, mods e configurações.

## Requisitos de desenvolvimento
- Android SDK 35
- JDK 17
- Android Gradle Plugin 8.7.3

## Limitações desta etapa
O botão **JOGAR** é apenas visual nesta versão. Download de versões, autenticação Microsoft, runtime Java, integração do mecanismo e execução do Minecraft ainda não foram implementados.

Qualquer integração com Amethyst/PojavLauncher deverá preservar os créditos e cumprir as licenças aplicáveis, incluindo LGPL-3.0 quando pertinente.
