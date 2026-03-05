create database vehicule;
\c vehicule;
\dt
create type marque as enum('KIA','HYUNDAI','DAEWOO','FORD', 'GMC','DODGE');
create type  "modele" as enum( 'SPORTAGE', 'SORENTO',' WINDSTORM','GETZ', 'PRIDE','LACETTI','RANGER', 'EVEREST', 'YUKON' , 'RAM');
create table modeleVoiture (
id serial primary key ,
    marqueVoiture marque,
    modeleVoiture "modele"
);
create table pieceAuto(
    id serial primary key ,
    id_modele_voiture int not null references modeleVoiture(id),
    serialNumber VARCHAR(50) not null ,
    price NUMERIC(10,2) NOT NULL
);
create table vente(
    id serial primary key ,
    id_piece_auto int not null references pieceAuto(id),
    quantity int,
    date timestamp
);
create table mechanic(
    id serial primary key ,
    name varchar(100) not null ,
    marqueVoiture marque
) ;

create table reparation(
    id serial primary key ,
    id_mechanic int not null references mechanic(id),
    id_modele_voiture int not null references modeleVoiture(id),
    cost numeric(10,2) not null
);