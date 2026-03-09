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
}
