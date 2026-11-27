# Pendências — Trabalho Final POO

## Prioridade alta

- [x] **Locacao:** Implementar cálculo da multa por atraso.
- [x] **Locacao:** Definir controle de atraso pela quantidade de dias efetivamente utilizados.
- [x] **Locacao:** Armazenar o valor adicional da devolução para consulta posterior.
- [ ] **GUI:** Implementar a interface gráfica com Java Swing, utilizando os recursos ensinados pelo professor.
- [ ] **GUI:** Exibir os detalhes das locações, incluindo cliente, equipamentos, valores individuais e total.
- [ ] **Testes:** Validar o funcionamento completo do sistema.

## Prioridade média

- [x] **SistemaLocacao:** Impedir equipamentos duplicados na mesma locação.
- [x] **SistemaLocacao:** Verificar disponibilidade antes de registrar a locação.
- [x] **SistemaLocacao:** Evitar encerramento repetido.
- [ ] **Locacao:** Evitar alterações diretas na lista retornada por `getEquipamentos()` — melhoria opcional.
- [ ] **Equipamento:** Validar diária negativa no construtor — melhoria opcional.
- [x] **SistemaLocacao:** Validar quantidade de dias maior que zero nas operações que recebem essa informação.
- [x] **SistemaLocacao:** Impedir cadastro de equipamentos com IDs duplicados.

## Prioridade baixa

- [x] **Equipamento:** Adicionar `getDescricao()`.
- [x] **SistemaLocacao:** Validar CPF informado e impedir cadastros duplicados.
- [ ] **Cliente:** Avaliar sobrescrita de `equals()` — opcional, não necessária para a implementação atual.
- [x] **Equipamento:** Manter o método `calcularDiaria()`, utilizado corretamente pelas subclasses.
- [ ] **Cliente e subclasses:** Adicionar `@Override` aos métodos sobrescritos — opcional.
- [ ] **Equipamento:** Avaliar a precisão de `Double` para valores monetários — melhoria opcional.

## Dúvidas e decisões

- [x] **Multa:** Cobrar as diárias excedentes com acréscimo de 30%, utilizando o valor médio diário da locação.
- [x] **Identificação:** Gerar IDs sequenciais no formato `LOC001`, `LOC002` etc.
- [x] **Validações:** Centralizar as operações e verificações de cadastro e locação em `SistemaLocacao`, mantendo os cálculos próprios dos objetos em `model`.
- [x] **Preços:** Som (normal), iluminação (+10%) e projeção (-10% a partir de 5 dias).
- [x] **Organização:** Agrupar os métodos de `SistemaLocacao` por Clientes, Equipamentos e Locações.
- [x] **Cliente:** Incluir o e-mail exigido pelo professor.
- [x] **Interface:** Utilizar Swing, sem extrapolar os recursos apresentados na Aula 08.

---

## Situação atual

As regras de negócio e os métodos de consulta estão implementados.

**Próximas etapas:**
1. Desenvolver a GUI com Java Swing.
2. Integrar os métodos do `SistemaLocacao`.
3. Testar cadastros, consultas, locações e devoluções.
4. Corrigir eventuais problemas encontrados nos testes.

As melhorias opcionais não são necessárias para concluir o trabalho.