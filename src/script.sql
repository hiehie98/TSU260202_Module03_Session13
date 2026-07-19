use movies;

create table movies(
                       movie_id int primary key auto_increment,
                       title varchar(100) not null ,
                       release_year year not null ,
                       director varchar(255) ,
                       genre varchar(100)
);

INSERT INTO movies (title, release_year, director, genre)
VALUES
    ('Inception', 2010, 'Christopher Nolan', 'Sci-Fi'),
    ('Parasite', 2019, 'Bong Joon-ho', 'Drama'),
    ('Spirited Away', 2001, 'Hayao Miyazaki', 'Animation');

delimiter //
create procedure insert_movie(in_title varchar(100), in_release_year year, in_director varchar(255), in_genre varchar(100))
begin
insert into movies
values (null, in_title, in_release_year, in_director, in_genre);
end //
delimiter ;

delimiter //
create procedure show_movie()
begin
select * from movies;
end //
delimiter ;

delimiter //
create procedure update_movie(in_id int, new_title varchar(100), new_release_year year, new_director varchar(100), new_genre varchar(100))
begin
update movies set title = new_title, release_year = new_release_year, director = new_director, genre = new_genre where movie_id = in_id;
end //
delimiter ;

delimiter //
create procedure delete_movie(in_id int)
begin
delete from movies where movie_id = in_id;
end //
delimiter ;
