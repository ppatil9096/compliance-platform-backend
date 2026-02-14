-- V1__baseline.sql

create table if not exists audit_event (
  id varchar(36) primary key,
  actor varchar(80) not null,
  action varchar(80) not null,
  entity_type varchar(120) not null,
  entity_id varchar(36) not null,
  details varchar(2000),
  created_at timestamp not null
);

create table if not exists compliance_type (
  id varchar(36) primary key,
  name varchar(120) not null,
  frequency varchar(20) not null,
  enabled boolean not null,
  severity integer not null,
  remind_days1 integer not null,
  remind_days2 integer not null,
  remind_days3 integer not null,
  created_at timestamp not null
);

create table if not exists compliance_item (
  id varchar(36) primary key,
  compliance_type_id varchar(36) not null,
  title varchar(120) not null,
  notes varchar(2000),
  due_date date not null,
  status varchar(20) not null,
  owner varchar(80),
  reviewer varchar(80),
  created_at timestamp not null,
  updated_at timestamp
);

create table if not exists document (
  id varchar(36) primary key,
  compliance_item_id varchar(36) not null,
  file_name varchar(200) not null,
  content_type varchar(80) not null,
  size_bytes bigint not null,
  storage_path varchar(400) not null,
  uploaded_at timestamp not null,
  uploaded_by varchar(80) not null
);

create table if not exists notification (
  id varchar(36) primary key,
  username varchar(80) not null,
  message varchar(220) not null,
  read boolean not null,
  created_at timestamp not null
);
