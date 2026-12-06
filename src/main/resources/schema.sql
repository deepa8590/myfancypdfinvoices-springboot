create table if not exists "invoices"(
    id  uuid default random_uuid() primary key,
    pdf_url varchar(255) not null,
    user_id varchar(255) not null,
    amount int 
);