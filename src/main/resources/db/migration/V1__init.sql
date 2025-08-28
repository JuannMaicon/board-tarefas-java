-- V1__init.sql
create table if not exists tasks (
  id identity primary key,
  title varchar(140) not null,
  description varchar(2000),
  status varchar(16) not null,
  priority varchar(16) not null,
  due_date date,
  created_at timestamp with time zone default CURRENT_TIMESTAMP not null,
  updated_at timestamp with time zone default CURRENT_TIMESTAMP not null
);
