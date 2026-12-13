# Orbit Launcher

Launcher Android para Minecraft: Java Edition.

## Estado atual — v0.2.0
- Projeto Android nativo com Kotlin e Jetpack Compose.
- Interface inicial em preto e azul-gelo.
- Tela para consultar o manifesto oficial de versões do Minecraft.
- Lista de versões e seleção local na tela inicial.

## Próximas etapas
- Baixar e instalar os arquivos de uma versão selecionada.
- Integrar autenticação Microsoft de forma segura.
- Integrar um mecanismo Android compatível e licenciado para executar Minecraft Java.
- Gerenciar runtimes Java, instâncias, mods e loaders conforme compatibilidade.

## Requisitos
- Android SDK 35
- JDK 17
- Android Gradle Plugin 8.7.3

## Limitações
O botão **JOGAR** ainda não inicia o Minecraft. A lista atual consulta o manifesto oficial e permite selecionar uma versão na interface; ela ainda não baixa os arquivos do jogo.

Qualquer integração com Amethyst/PojavLauncher deverá preservar os créditos e cumprir as licenças aplicáveis, incluindo LGPL-3.0 quando pertinente.
