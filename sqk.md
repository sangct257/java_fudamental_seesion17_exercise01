create database seesion17_ex01;

create table movies (
    id serial primary key ,
    title varchar(100) not null,
    director varchar(100) not null,
    year int
);

create or replace procedure proc_add_movie(
    p_title varchar(100),
    p_director varchar(100),
    p_year int
)
language plpgsql
as $$
    begin
        insert into movies(title, director, year) values (p_title,p_director,p_year);
    end;
$$;

create or replace procedure proc_list_movies(
    inout p_result_set refcursor
)
language plpgsql
as $$
    begin
        open p_result_set for
        select * from movies;
    end;
$$;

create or replace procedure proc_update_movie(
    p_id int,
    p_title varchar(100),
    p_director varchar(100),
    p_year int
)
language plpgsql
as $$
    begin
        update movies set title = p_title , director = p_director , year = p_year where id=p_id;
    end;
$$;

create or replace procedure proc_delete_movie(
    p_id int
)
language plpgsql
as $$
    begin
        delete from movies where id = p_id;
    end;
$$;
