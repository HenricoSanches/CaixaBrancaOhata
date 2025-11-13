# 📘 README – Análise Estática do Código Java (Validação de Usuário com JDBC)

## 📌 Sobre o Projeto
Este repositório contém a **análise estática (caixa branca)** de um código Java que verifica usuários em um banco MySQL via JDBC. Inclui:

- ✔ Código original reproduzido  
- ✔ Versão corrigida e comentada  
- ✔ Notação de grafo de fluxo (ASCII e Mermaid)  
- ✔ Complexidade ciclomática + cálculos  
- ✔ Caminhos básicos  
- ✔ Testes manuais  
- ✔ Planilha de análise estática  
- ✔ Classe de teste automatizada (TestLogin.java)

---

# 🧪 1. Análise Estática (Caixa Branca)
### ❌ Código documentado?
Não.

### ⚠️ Nomenclatura adequada?
Parcialmente.

### ❌ Legibilidade adequada?
Não.

### ❌ NullPointer tratado?
Não.

### ❌ Conexões fechadas?
Não.

Planilha completa: **Analise_Codigo.xlsx**

---

# 🔎 2. Grafo de Fluxo (Mermaid)

```mermaid
graph TD
  Start([Início]) --> BuildSQL[Monta SQL]
  BuildSQL --> TryBlock[Try]
  TryBlock --> Exec[executeQuery()]
  Exec --> Check{rs.next?}
  Check -- Sim --> Found[result=true]
  Check -- Não --> NotFound[return false]
  Found --> Return
  NotFound --> Return
```

---

# 🔎 3. Grafo ASCII
           +---------------------+
           |       Início        |
           +----------+----------+
                      |
                      v
        +-------------+-------------+
        |   Montagem da SQL Query   |
        +-------------+-------------+
                      |
                      v
            +---------+---------+
            |       Try         |
            +---------+---------+
                      |
                      v
             +--------+--------+
             | executeQuery()  |
             +--------+--------+
                      |
                      v
           +----------+-----------+
           |   rs.next() ?        |
           +------+---------------+
                  |Sim                     |Não
                  v                        v
     +------------+-----------+     +-------+-------+
     | result = true          |     |   Retorna     |
     | nome = rs.get("nome")  |     |   resultado   |
     +------------+-----------+     +---------------+
                  |
                  v
          +-------+--------+
          |    Retorno     |
          +----------------+

---

# 🧮 4. Complexidade Ciclomática

N = 12 nós  
E = 13 arestas  

V(G) = E - N + 2  
V(G) = 13 - 12 + 2  
V(G) = **3**

---

# 🛣️ 5. Caminhos Básicos

### Caminho 1 — Usuário encontrado
Início → SQL → Try → executeQuery → rs.next = true → return

### Caminho 2 — Usuário não encontrado
Início → SQL → Try → executeQuery → rs.next = false → return

### Caminho 3 — Exceção
Início → SQL → Try → Exception → return

---

# 🧾 6. Testes

Classe de teste incluída: **TestLogin.java**

---

# 📥 7. Como Rodar
```bash
javac src/login/*.java
java login.TestLogin
```

---

# 👤 Autor  
Henrico Sanches – Facens  
