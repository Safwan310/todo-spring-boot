CREATE TABLE todo_details (
    id uuid primary key default gen_random_uuid(),
    owner_id uuid not null,
    title varchar(200) not null,
content text null,
done boolean not null default false,
created_at timestamptz not null default now(),
updated_at timestamptz not null default now()
);
create index idx_todo_details_owner_id on todo_details (owner_id);