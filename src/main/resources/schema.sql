select sum(v.quantity),m.modeleVoiture,m.marqueVoiture from modeleVoiture m join pieceAuto p on  p.id_modele_voiture = m.id join vente v on v.id_piece_auto = p.id group by m.modeleVoiture, m.marqueVoiture;


select sum(case when m.marqueVoiture = 'KIA' then v.quantity else 0 end) as nbre_kia,
       sum(case when m.marqueVoiture = 'HYUNDAI' then v.quantity else 0 end) as nbre_hyundai,
       sum(case when m.marqueVoiture = 'DAEWOO' then v.quantity else 0 end) as nbre_daewoo,
       sum(case when m.marqueVoiture = 'FORD' then v.quantity else 0 end) as nbre_ford,
       sum(case when m.marqueVoiture = 'GMC' then v.quantity else 0 end) as nbre_gmc,
       sum(case when m.marqueVoiture = 'DODGE' then v.quantity else 0 end) as nbre_dodge
from modeleVoiture m join pieceAuto p on  p.id_modele_voiture = m.id join vente v on v.id_piece_auto = p.id;

select count(p.id_modele_voiture) as all_piece from pieceAuto p;
select count(v.id_piece_auto) as sold_piece from vente v;



create view total_piece as select count(p.id_modele_voiture) as nbre_all_piece, m.marqueVoiture from pieceAuto p join modeleVoiture m on  p.id_modele_voiture = m.id group by m.marqueVoiture
create view total_sold_piece as select sum(v.quantity) as nbre_sold_piece,m.marqueVoiture   from vente v join pieceAuto p on  v.id_piece_auto = p.id join modeleVoiture m on  p.id_modele_voiture = m.id group by m.marqueVoiture
-- c) Le pourcentage de vente par marque avant la date du 1er janvier 2026, par exemple :
-- marque | pourcentage
-- KIA | 75%
-- DAEWOO | 25%

select * from total_piece;
-- Le prix total de pièces vendus pour la marque KIA
select (price * v.quantity) as total_price_kia from pieceAuto p join modeleVoiture m  on  p.id_modele_voiture = m.id join vente v on v.id_piece_auto = p.id where m.marqueVoiture = 'KIA';


select count(r.id),m.marqueVoiture, m.modeleVoiture from reparation   r join modeleVoiture m on r.id_modele_voiture = m.id group by m.modeleVoiture, m.marqueVoiture;
select count( m.modeleVoiture) as nbre ,m.modeleVoiture  from modeleVoiture m group by m.modeleVoiture;
select count( m.modeleVoiture) as nbre ,m.modeleVoiture  from modeleVoiture m join reparation r on r.id_modele_voiture = m.id  group by m.modeleVoiture;
 select sum(cost) as cost_reparation ,m.marqueVoiture, name from reparation r join modeleVoiture m on r.id_modele_voiture = m.id join mechanic on r.id_mechanic = mechanic.id group by m.marqueVoiture, name  order by cost_reparation asc  limit 1;