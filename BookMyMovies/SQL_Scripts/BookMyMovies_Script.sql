create database BookMyMovies;
use BookMyMovies;

create table users (
	user_id int primary key auto_increment,
	name varchar(30),
	email varchar(30),
	phone varchar(30)
);

insert into users (name, email, phone) values 
('Ashwani Kumar', 'ashwani@gmail.com', '9877655444'),
('Ayan', 'ayan@gmail.com', '9877632344'),
('Manish', 'manish@gmail.com', '8177532344');

---------------------------------------------------------------------------------------------

create table movies (
	movie_id int primary key auto_increment,
    title varchar(30),
    genre varchar(30),
    lang varchar(30),
    duration int
);

insert into movies (title, genre, lang, duration) values
('Chhava', 'history', 'hindi', 148),
('pati panti aur woh', 'romantic-comedy', 'hindi', 140),
('ironman', 'Action', 'english', 148),
('Pushpa', 'Thriller', 'Telugu', 160),
('KGF', 'Action', 'Hindi', 170);

---------------------------------------------------------------------------------------------

create table theaters (
	theater_id int primary key auto_increment,
    name varchar(30),
    city varchar(30)
);

insert into theaters (name, city) values
('PVR', 'Delhi'),
('INOX', 'Agra'),
('IMAX', 'Pune'),
('Cinepolis', 'Mumbai'),
('Meeraj', 'nashik');

select * from theaters;

-------------------------------------------------------------------------------------------

create table shows (
	show_id int primary key auto_increment,
    movie_id int,
    theater_id int,
    timing varchar(30),
    available_seat int,
    foreign key (movie_id) references movies(movie_id),
    foreign key (theater_id) references theaters(theater_id)
);

insert into shows (movie_id, theater_id, timing, available_seat) values
(1, 1, '10:00 AM', 40),
(1, 2, '3:00 PM', 50),
(2, 3, '7:00 PM', 60),
(3, 4, '9:00 PM', 30),
(4, 5, '9:00 AM', 30),
(5, 2, '4:00 PM', 35);

alter table shows
change available_seat available_seats int;

update shows set available_seats = 56
where show_id = 3;

select * from shows where movie_id = 1 and theater_id = 2;

select * from shows;

----------------------------------------------------------------------------------------------

create table seat (
	seat_id int primary key auto_increment,
    show_id int,
    seat_number varchar(10),
    is_booked boolean default false,
	foreign key (show_id) references shows(show_id)
);

insert into seat (show_id, seat_number, is_booked) values
(1, 'A1', false),(1, 'A2', false),(1, 'A3', false),(1, 'A4', false),(1, 'A5', false),
(2, 'B1', false),(2, 'B2', false),(2, 'B3', false),(2, 'B4', false),(2, 'B5', false),
(3, 'C1', false),(3, 'C2', false),(3, 'C3', false),(3, 'C4', false),(3, 'C5', false),
(4, 'D1', false),(4, 'D2', false),(4, 'D3', false),(4, 'D4', false),(4, 'D5', false),
(5, 'E1', false),(5, 'E2', false),(5, 'E3', false),(5, 'E4', false),(5, 'E5', false);

update seat set is_booked = true
where show_id = 1 and seat_number in ('A1', 'A2');

select * from seat;
select * from seat where seat_number in ('C3', 'C4') and show_id = 3;

update seat set is_booked = false
where show_id = 1 and seat_number in ('A3', 'A4');

---------------------------------------------------------------------------------------------

create table bookings (
	booking_id int primary key auto_increment,
    user_id int,
    show_id int,
    seats_booked varchar(30),
    total_price decimal(10,2)
);

insert into bookings (user_id, show_id, seats_booked, total_price) values
(1, 1, 'A1,A2', 400);

select * from bookings;
delete from bookings where booking_id = 5;

alter table bookings auto_increment = 5;

truncate table bookings;

