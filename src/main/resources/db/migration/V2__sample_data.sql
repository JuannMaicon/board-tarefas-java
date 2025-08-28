-- V2__sample_data.sql
insert into tasks (title, description, status, priority, due_date)
values
  ('Estudar migrations', 'Criar scripts de versionamento com Flyway', 'TODO', 'HIGH', current_date + 2),
  ('Camada de serviço', 'Adicionar regras de negócio e transações', 'DOING', 'MEDIUM', current_date + 5),
  ('UI integrada', 'Conectar fetch JS com endpoints REST', 'DONE', 'LOW', current_date - 1);
