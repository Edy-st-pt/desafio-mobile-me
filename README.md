# Desafio de Estágio - Aplicativo de Cadastro e Login (Android Nativo)

Este projeto foi desenvolvido como um desafio técnico para uma vaga de estágio em Desenvolvimento Mobile. 
O aplicativo consiste em um fluxo completo de cadastro e login de usuários, com persistência de dados e manutenção de sessão.

## Funcionalidades Implementadas

- [✔] **Splash Screen:** Tela de apresentação inicial do aplicativo.

- [✔] **Tela de Cadastro:**
    - Campos para nome de usuário, e-mail e senha.
    - Validação de e-mail e de senha com no mínimo 6 caracteres.
    - Validação para impedir cadastro de usuário ou e-mail já existente.
    - Retorno para a tela de login após o cadastro.
  
- [✔] **Tela de Login:**
    - Campos que aceitam nome de usuário **ou** e-mail, e senha.
    - Validação de campos vazios.
  
- [✔] **Tela Principal:**
    - Exibição do nome de usuário e e-mail do usuário logado.
    - Botão de Logout funcional que encerra a sessão.
  
- [✔] **Persistência de Dados:**
    - As informações do usuário são salvas localmente usando `SharedPreferences`.
    - O estado de login é mantido mesmo se o aplicativo for fechado, redirecionando o usuário para a tela principal ao reabrir.

## Tecnologias Utilizadas

- **Linguagem:** Kotlin
- **Arquitetura:** Padrão de Activities do Android
- **UI:** Android Views com XML
- **Persistência de Dados:** SharedPreferences
- **IDE:** Android Studio

## Como Executar

1. Clone este repositório.
2. Abra o projeto no Android Studio.
3. Aguarde o Gradle sincronizar as dependências.
4. Execute o aplicativo em um emulador ou dispositivo físico.