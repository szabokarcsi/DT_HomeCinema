CREATE TABLE IF NOT EXISTS movie(
    ID int AUTO_INCREMENT PRIMARY KEY,
    TITLE varchar(100) not null,
    RELEASED integer,
    DIRECTOR varchar(100),
    IMDB_RATING double precision,
    DESCRIPTION varchar(1000)
);

