# Orbit Launcher

Launcher Android para Minecraft: Java Edition, com identidade visual e telas próprias do Orbit e um backend Java baseado no projeto open-source Amethyst-Android.

## Arquitetura atual

- **Aplicativo e experiência Orbit:** nome, identidade visual, tela de entrada e integração mantidos neste repositório.
- **Backend de execução:** Amethyst-Android, fixado no commit `9423d6054115767b56de7ed0b83ed18fc1eba3c2`, baseado no PojavLauncher. Ele fornece o runtime Java, renderização, bibliotecas nativas e inicialização do Minecraft.
- **Contas locais:** o build remove a barreira que impedia abrir o fluxo de conta local sem um perfil online. A conta local continua sendo um perfil offline do Minecraft; ela não autentica em servidores que exigem conta Microsoft.
- **Versões:** o backend gerencia manifestos, downloads, bibliotecas, runtimes e perfis de jogo.
- **Controles:** o backend mantém o editor de controles móveis e os mapas de toque.

**Importante:** Orbit não é uma cópia nem uma recompilação do Fold Craft Launcher. O workflow deste repositório não baixa, compila ou incorpora o FCL. O backend atual é Amethyst-Android/Pojav, com os créditos e a licença correspondentes preservados. O projeto ainda está em desenvolvimento; uma compilação bem-sucedida não substitui o teste de instalação e inicialização em aparelho real.

## Builds

O workflow `.github/workflows/android.yml` compila:
- `orbit-interface-prototype`: protótipo Compose independente da interface Orbit (não inicia o jogo).
- `orbit-launcher-arm64-debug`: APK ARM64 integrado, com a tela de entrada Orbit e o backend Amethyst.

O APK integrado é o único candidato para instalação no Galaxy A05. Não instalar o protótipo como se fosse o launcher jogável.

## Próximas etapas

1. Continuar substituindo telas secundárias do backend por telas Orbit, mantendo os fluxos internos de autenticação e inicialização.
2. Ligar as telas Orbit de conta, versões, configurações e controles diretamente às APIs internas do backend.
3. Testar o APK em dispositivo ARM64 real, incluindo login, conta local, instalação de versões e inicialização do jogo.
4. Manter as licenças e os avisos de todos os componentes de terceiros.

## Licenças e créditos

O backend Amethyst-Android é licenciado sob LGPL-3.0 e é baseado no PojavLauncher. Consulte `THIRD_PARTY_NOTICES.md` e `LICENSE-AMETHYST-LGPL-3.0.txt`. A identidade Orbit e as integrações deste repositório são mantidas separadamente. Não remova os avisos, atribuições ou licenças dos componentes de terceiros ao redistribuir.
