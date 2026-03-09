import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DataRetriever {
//    Le nombre total de pièces vendus par marque et modèle de voiture, par exemple :
//    marque | modele | nbre_pieces_vendus
//    KIA | SPORTAGE | 10
//    KIA | SORENTO | 20
//    KIA | WINDSTORM | 0
//    DAEWOO | SPORTAGE | 0
//            ...
    List<PieceSoldByBrandAndModel> soldByBrandAndModelList (){
        List<PieceSoldByBrandAndModel> lists = new ArrayList<>();
        DBConnection dbConnection = new DBConnection();
        String sql = """
select sum(v.quantity) as quantity_sold,m.modeleVoiture,m.marqueVoiture from modeleVoiture m join pieceAuto p on  p.id_modele_voiture = m.id join vente v on v.id_piece_auto = p.id group by m.modeleVoiture, m.marqueVoiture;

""";
        try(Connection connection = dbConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while(rs.next()){
                PieceSoldByBrandAndModel pcs = new PieceSoldByBrandAndModel();
                pcs.setModele(Modele.valueOf(rs.getString("modeleVoiture")));
                pcs.setMarque(Marque.valueOf(rs.getString("marqueVoiture")));
                pcs.setNumber_sold(rs.getInt("quantity_sold"));
                lists.add(pcs);
            }
            return lists;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public PieceSoldByBrand getPieceSoldByBrand(){

        DBConnection dbConnection = new DBConnection();

        String sql = """
        select 
        sum(case when m.marqueVoiture = 'KIA' then v.quantity else 0 end) as nbre_kia,
        sum(case when m.marqueVoiture = 'HYUNDAI' then v.quantity else 0 end) as nbre_hyundai,
        sum(case when m.marqueVoiture = 'DAEWOO' then v.quantity else 0 end) as nbre_daewoo,
        sum(case when m.marqueVoiture = 'FORD' then v.quantity else 0 end) as nbre_ford,
        sum(case when m.marqueVoiture = 'GMC' then v.quantity else 0 end) as nbre_gmc,
        sum(case when m.marqueVoiture = 'DODGE' then v.quantity else 0 end) as nbre_dodge
        from modeleVoiture m
        join pieceAuto p on p.id_modele_voiture = m.id
        join vente v on v.id_piece_auto = p.id;
    """;

        try(Connection connection = dbConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            PieceSoldByBrand result = new PieceSoldByBrand();

            if(rs.next()){
                result.setNbreKia(rs.getInt("nbre_kia"));
                result.setNbreHyundai(rs.getInt("nbre_hyundai"));
                result.setNbreDaewoo(rs.getInt("nbre_daewoo"));
                result.setNbreFord(rs.getInt("nbre_ford"));
                result.setNbreGmc(rs.getInt("nbre_gmc"));
                result.setNbreDodge(rs.getInt("nbre_dodge"));
            }

            return result;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public List<PercentageSaleByBrand> percentageSaleByBrandBefore2026(){

        List<PercentageSaleByBrand> lists = new ArrayList<>();
        DBConnection dbConnection = new DBConnection();

        String sql = """
        select 
        m.marqueVoiture as marque,
        (sum(v.quantity) * 100.0 /
            (
                select sum(v2.quantity)
                from vente v2
                where v2.date_vente < '2026-01-01'
            )
        ) as pourcentage
        from vente v
        join pieceAuto p on v.id_piece_auto = p.id
        join modeleVoiture m on p.id_modele_voiture = m.id
        where v.date_vente < '2026-01-01'
        group by m.marqueVoiture
        """;

        try(Connection connection = dbConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while(rs.next()){
                PercentageSaleByBrand psb = new PercentageSaleByBrand();

                psb.setMarque(Marque.valueOf(rs.getString("marque")));
                psb.setPourcentage(rs.getDouble("pourcentage"));

                lists.add(psb);
            }

            return lists;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public PieceSoldByModel getPieceSoldByModel() {
        String sql = """
        select 
            sum(case when m.modeleVoiture='GETZ' then v.quantity else 0 end) as nbre_getz,
            sum(case when m.modeleVoiture='SORENTO' then v.quantity else 0 end) as nbre_sorento
        from vente v
        join pieceAuto p on v.id_piece_auto = p.id
        join modeleVoiture m on p.id_modele_voiture = m.id;
    """;

        try(Connection conn = new DBConnection().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            PieceSoldByModel model = new PieceSoldByModel();
            if(rs.next()){
                model.setNbreGetz(rs.getInt("nbre_getz"));
                model.setNbreSorento(rs.getInt("nbre_sorento"));
            }
            return model;

        } catch(SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public TotalPriceByBrand getTotalPriceKia() {
        String sql = """
        select sum(v.quantity * p.price) as total_price
        from vente v
        join pieceAuto p on v.id_piece_auto = p.id
        join modeleVoiture m on p.id_modele_voiture = m.id
        where m.marqueVoiture = 'KIA';
    """;

        try(Connection conn = new DBConnection().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            TotalPriceByBrand total = new TotalPriceByBrand();
            total.setMarque(Marque.KIA);

            if(rs.next()){
                total.setTotalPrice(rs.getDouble("total_price"));
            }

            return total;

        } catch(SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public List<ReparationByBrand> getReparationByBrand() {

        List<ReparationByBrand> list = new ArrayList<>();
        String sql = """
        select 
            m.marqueVoiture, 
            count(r.id) as nbre_reparation
        from reparation r
        join modeleVoiture m on r.id_modele_voiture = m.id
        group by m.marqueVoiture;
    """;

        try(Connection conn = new DBConnection().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while(rs.next()){
                ReparationByBrand rb = new ReparationByBrand();
                rb.setMarque(Marque.valueOf(rs.getString("marqueVoiture")));
                rb.setNbreReparation(rs.getInt("nbre_reparation"));
                list.add(rb);
            }
            return list;

        } catch(SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public ReparationPercentageAllModels getReparationPercentageAllModels() {

        String sql = """
        select
            round(sum(case when m.modeleVoiture='SPORTAGE' then 1 else 0 end) * 100.0 / count(r.id), 2) as nbre_reparation_sportage,
            round(sum(case when m.modeleVoiture='SORENTO' then 1 else 0 end) * 100.0 / count(r.id), 2) as nbre_reparation_sorento,
            round(sum(case when m.modeleVoiture='WINDSTORM' then 1 else 0 end) * 100.0 / count(r.id), 2) as nbre_reparation_windstorm,
            round(sum(case when m.modeleVoiture='GETZ' then 1 else 0 end) * 100.0 / count(r.id), 2) as nbre_reparation_getz,
            round(sum(case when m.modeleVoiture='PRIDE' then 1 else 0 end) * 100.0 / count(r.id), 2) as nbre_reparation_pride,
            round(sum(case when m.modeleVoiture='LACETTI' then 1 else 0 end) * 100.0 / count(r.id), 2) as nbre_reparation_lacetti,
            round(sum(case when m.modeleVoiture='RANGER' then 1 else 0 end) * 100.0 / count(r.id), 2) as nbre_reparation_ranger,
            round(sum(case when m.modeleVoiture='EVEREST' then 1 else 0 end) * 100.0 / count(r.id), 2) as nbre_reparation_everest,
            round(sum(case when m.modeleVoiture='YUKON' then 1 else 0 end) * 100.0 / count(r.id), 2) as nbre_reparation_yukon,
            round(sum(case when m.modeleVoiture='RAM' then 1 else 0 end) * 100.0 / count(r.id), 2) as nbre_reparation_ram
        from reparation r
        join modeleVoiture m on r.id_modele_voiture = m.id;
    """;

        try(Connection conn = new DBConnection().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            ReparationPercentageAllModels model = new ReparationPercentageAllModels();
            if(rs.next()){
                model.setSportage(rs.getDouble("nbre_reparation_sportage"));
                model.setSorento(rs.getDouble("nbre_reparation_sorento"));
                model.setWindstorm(rs.getDouble("nbre_reparation_windstorm"));
                model.setGetz(rs.getDouble("nbre_reparation_getz"));
                model.setPride(rs.getDouble("nbre_reparation_pride"));
                model.setLacetti(rs.getDouble("nbre_reparation_lacetti"));
                model.setRanger(rs.getDouble("nbre_reparation_ranger"));
                model.setEverest(rs.getDouble("nbre_reparation_everest"));
                model.setYukon(rs.getDouble("nbre_reparation_yukon"));
                model.setRam(rs.getDouble("nbre_reparation_ram"));
            }

            return model;

        } catch(SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public List<ReparationCostByBrandMechanic> getReparationCostByBrandMechanic() {
        List<ReparationCostByBrandMechanic> list = new ArrayList<>();

        String sql = """
        select 
            m.marqueVoiture as marque,
            mech.name as nom_mecanicien,
            sum(r.cost) as cout_reparation
        from reparation r
        join modeleVoiture m on r.id_modele_voiture = m.id
        join mechanic mech on r.id_mechanic = mech.id
        group by m.marqueVoiture, mech.name
        order by cout_reparation desc;
    """;

        try(Connection conn = new DBConnection().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while(rs.next()){
                ReparationCostByBrandMechanic rc = new ReparationCostByBrandMechanic();
                rc.setMarque(Marque.valueOf(rs.getString("marque")));
                rc.setNomMechanicien(rs.getString("nom_mecanicien"));
                rc.setCoutReparation(rs.getDouble("cout_reparation"));
                list.add(rc);
            }

            return list;

        } catch(SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public MechanicLeastRevenue getMechanicLeastRevenue() {

        String sql = """
        select 
            mech.name as mecanicien,
            sum(r.cost) as cout_reparation_rapporte
        from reparation r
        join mechanic mech on r.id_mechanic = mech.id
        group by mech.name
        order by cout_reparation_rapporte asc
        limit 1;
    """;

        try(Connection conn = new DBConnection().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            MechanicLeastRevenue mec = new MechanicLeastRevenue();
            if(rs.next()){
                mec.setNomMechanicien(rs.getString("mecanicien"));
                mec.setCoutReparationRapporte(rs.getDouble("cout_reparation_rapporte"));
            }

            return mec;

        } catch(SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
