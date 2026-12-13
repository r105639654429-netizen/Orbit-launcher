# Orbit Launcher

Launcher Android em desenvolvimento para Minecraft: Java Edition.

## Estado atual — v0.4.0
- Aplicativo Android nativo em Kotlin e Jetpack Compose.
- Interface inicial em preto e azul-gelo.
- Consulta do manifesto oficial e seleção de versões.
- Download do client JAR e verificação SHA-1.
- Download dos arquivos de bibliotecas declarados como artefatos no manifesto.
- Download do índice de assets e dos objetos de recursos.
- Arquivos salvos no armazenamento privado do aplicativo em `files/minecraft/`.
- Workflow do GitHub Actions configurado para compilar um APK debug e publicar o APK como artefato da execução.

## Limitações importantes
Esta etapa prepara o JAR, as bibliotecas de artefato e os assets. Ainda não implementa a avaliação completa das regras de plataforma das bibliotecas, download/extração dos natives, construção integral dos argumentos JVM e do classpath, runtime Java Android, autenticação Microsoft ou integração com um mecanismo gráfico de execução. Portanto, o botão JOGAR continua desativado: os arquivos baixados ainda não formam uma instalação executável completa.

A lista do manifesto também não garante que toda versão histórica ou snapshot seja compatível com Android.

## Próximas etapas técnicas
1. Avaliar regras de bibliotecas por sistema operacional/arquitetura e resolver classifiers natives.
2. Extrair natives de forma segura e montar classpath e argumentos por versão.
3. Integrar runtime Java Android e backend gráfico/entrada compatível.
4. Integrar um launcher Android existente, mantendo créditos e licenças.
5. Implementar autenticação Microsoft segura e testar em aparelhos reais.

## Build automatizado
O workflow `.github/workflows/android.yml` compila `:app:assembleDebug` com JDK 17 e Android SDK 35. O APK, quando o workflow concluir com sucesso, fica disponível nos artefatos da execução do GitHub Actions.

## Licenças
Qualquer integração com Amethyst/PojavLauncher deverá preservar os créditos e cumprir as licenças aplicáveis, incluindo LGPL-3.0 quando pertinente.
