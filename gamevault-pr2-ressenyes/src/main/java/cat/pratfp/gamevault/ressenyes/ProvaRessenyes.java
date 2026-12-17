
package cat.pratfp.gamevault.ressenyes;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.Locale;

/**
 * Programa de prova de la PR2.
 */
public class ProvaRessenyes {

    public static void main(String[] args) throws SQLException {
        try (Connection con = Connexio.obre()) {
            RessenyaDao dao = new RessenyaDaoJdbc(con);

            System.out.println("== A · Consultes ==");
            System.out.println("Ressenyes: " + dao.compta());
            System.out.println("Ressenyes d'Elden Ring (joc 8):");
            dao.perJoc(8).forEach(r -> System.out.println("  " + r.data()
                    + " · nota " + r.nota() + " · " + r.comentari()));
            System.out.printf(Locale.ROOT, "Mitjana d'Elden Ring: %.2f%n",
                    dao.notaMitjana(8).orElse(0));
            System.out.println("Mitjana de Rime (joc 17): "
                    + (dao.notaMitjana(17).isPresent() ? "té notes"
                    : "sense notes"));
            System.out.println("Ressenyes de 10:");
            dao.ambTitol(10).forEach(r -> System.out.println("  "
                    + r.titol() + " · " + r.comentari()));

            System.out.println("== B · Alta, canvi i baixa ==");
            Ressenya nova = dao.insereix(Ressenya.nova(17, 12, 7, null,
                    LocalDate.of(2026, 12, 2)));
            System.out.println("Alta: id " + nova.id() + " · Rime · nota "
                    + nova.nota() + " · comentari " + nova.comentari());
            System.out.println("Canvi de nota: "
                    + dao.canviaNota(nova.id(), 9));
            System.out.println("Rime ara: " + dao.perJoc(17).get(0).nota());
            System.out.println("Baixa: " + dao.esborra(nova.id()));
            System.out.println("Baixa repetida: " + dao.esborra(nova.id()));
            System.out.println("Ressenyes: " + dao.compta());

            System.out.println("== C · Transacció ==");
            Ressenya bona = Ressenya.nova(23, 12, 8, "Per fi!",
                    LocalDate.of(2026, 12, 2));
            Ressenya dolenta = Ressenya.nova(24, 99, 6, "Jugador fantasma",
                    LocalDate.of(2026, 12, 2));
            desaDues(con, dao, bona, dolenta);
            System.out.println("Ressenyes: " + dao.compta());

            System.out.println("== D · Procediment ==");
            System.out.println("pixelmarta (jugador 1): "
                    + totalGastat(con, 1) + " €");
        }
    }

    /**
     * FORAT 8. Desa les dues ressenyes dins d'una sola transacció.
     */
    static void desaDues(Connection con, RessenyaDao dao, Ressenya r1,
                         Ressenya r2) throws SQLException {

        con.setAutoCommit(false);

        try {
            dao.insereix(r1);
            dao.insereix(r2);

            con.commit();
            System.out.println("Les dues desades (commit)");

        } catch (DaoException e) {
            con.rollback();
            System.out.println("Cap desada (rollback): " + e.getMessage());

        } finally {
            con.setAutoCommit(true);
        }
    }

    /**
     * FORAT 9. Crida el procediment total_gastat.
     */
    static BigDecimal totalGastat(Connection con, int jugadorId)
            throws SQLException {

        String sql = "{call total_gastat(?, ?, ?)}";

        try (CallableStatement cs = con.prepareCall(sql)) {
            cs.setInt(1, jugadorId);
            cs.registerOutParameter(2, Types.INTEGER);
            cs.registerOutParameter(3, Types.DECIMAL);

            cs.execute();

            return cs.getBigDecimal(3);
        }
    }
}
