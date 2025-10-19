Create user us_pd password '12131945';
alter user us_pd with SUPERUSER;
Create tablespace US_PD_Table_Space
owner us_pd
location 'D:\To do List';
Create database user_pd owner us_pd
Tablespace US_PD_Table_Space;
Create table us_email_pd(
id_user serial primary key,
username VARCHAR(15) unique not null,
email VARCHAr(50) not null,
password_hash varchar(255) not null
);
select *from us_email_pd;
insert into us_email_pd(username,email,password_hash)values('simon','simongeletaw2@gmail.com','121')
alter table us_email_pd add column created_at timestamp DEFAULT current_timestamp ;
alter table us_email_pd add columnlast_login timestamp;
create unique index idx_for_email on us_email_pd(email);
