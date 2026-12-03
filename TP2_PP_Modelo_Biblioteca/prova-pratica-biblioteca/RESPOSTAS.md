# Respostas — Sistema de Emprestimo da Biblioteca

Nome completo: ______________________________________  RA: ______________

> Preencha **todos** os campos. Campo vazio é campo não avaliado.
> Não apague os títulos nem os rótulos em negrito: a correção procura por eles.

---

# Etapa 1 — Diagnóstico

## Problema 1 — a conversão do acervo central

**Em que consiste o problema, e o que acontece quando o sistema cresce:**
CatalogosExemplares e RelatoriosColeção fazem praticamente a mesma coisa no quesito de tradução da string para objetos Exemplar, com o item "D" aparencendo como indisponível no catálogo mas disponível no relatório

**Princípio SOLID violado:**
SRP e DIP ambos tem um motivo extra para mudar e possuem dependência em uma classe concreta

**Classes afetadas (pelo nome):**
CatalogosExemplares e RelatoriosColeção

**Que outra dependência indevida essas classes têm em relação ao
acervo central, e por que ela é um problema:**
Ambas dependem por completo da classe concreta, fazendo um new e recebendo AcervoLegadoWS de maneira direta

## Problema 2 — o ciclo de vida de Emprestimo

**Em que consiste o problema, e o que acontece quando o sistema cresce:**
O Ciclo de vida de Empréstimo possui condicionais com string, assim quando o sistema cresce somos obrigados a editar cada um dos métodos

**Princípio SOLID violado:**
OCP e SRp precisamos modificar uma classe existente e os dados do empréstimo estão totalmente misturados com outras etapas

**Classes afetadas (pelo nome):**
Emprestimo

---

# Etapa 4 — Justificativa

## Padrão aplicado ao Problema 1

**O problema que ele resolve (descreva antes de nomear o padrão):**
Converter a interface de uma classe em outra interface, que é a esperada pelo cliente, permitindo a colaboração entre classes que de outro modo seriam incompatíveis.

**Nome do padrão:**
Adapter

**Alternativa descartada e por que ela não resolveria por completo:**
Serviço legado advindo de terceiros: Este não poderia ser editado.

## Padrão aplicado ao Problema 2

**O problema que ele resolve (descreva antes de nomear o padrão):**
Implementação de estados que interagem entre si e seus sucessores, sendo escolhida pelo próprio objeto em seus estados

**Nome do padrão:**
State

**Alternativa descartada e por que ela não resolveria por completo:**
A alternativa seria trocar cada string por um enum mas isso poderia misturar as regras do negócio entre if's e switch cases.