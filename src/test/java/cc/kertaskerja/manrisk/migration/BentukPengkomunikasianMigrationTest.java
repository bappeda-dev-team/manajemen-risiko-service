package cc.kertaskerja.manrisk.migration;

import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.Test;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.sql.DriverManager;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Testcontainers(disabledWithoutDocker = true)
class BentukPengkomunikasianMigrationTest {
    @Container
    private static final PostgreSQLContainer<?> POSTGRES = new PostgreSQLContainer<>("postgres:17-alpine");

    @Test
    void addsNullableCommunicationToAllScopesWithoutChangingLegacyRows() throws Exception {
        var flyway = Flyway.configure().dataSource(POSTGRES.getJdbcUrl(), POSTGRES.getUsername(), POSTGRES.getPassword());
        flyway.target("15").load().migrate();

        try (var connection = DriverManager.getConnection(
              POSTGRES.getJdbcUrl(), POSTGRES.getUsername(), POSTGRES.getPassword());
             var statement = connection.createStatement()) {
            statement.executeUpdate("""
                  INSERT INTO risiko_pemda (kode_risiko, tahun, kode_sasaran_pemda, pernyataan_risiko)
                  VALUES ('RSK-PEM-0001', 2026, 'SAS-PEM-001', 'Layanan terganggu')
                  """);
            statement.executeUpdate("""
                  INSERT INTO risiko_opd (kode_risiko, tahun, kode_opd, kode_sasaran_opd, pernyataan_risiko)
                  VALUES ('RSK-OPD-0001', 2026, 'OPD-001', 'SAS-001', 'Layanan terganggu')
                  """);
            statement.executeUpdate("""
                  INSERT INTO risiko_operasional (kode_risiko, tahun, kode_opd, kode_rekin, pegawai_id, pernyataan_risiko)
                  VALUES ('RSK-OPR-0001', 2026, 'OPD-001', 'REKIN-001', 'PEGAWAI-001', 'Layanan terganggu')
                  """);

            flyway.target("16").load().migrate();

            var tables = List.of("risiko_pemda", "risiko_opd", "risiko_operasional");
            var codes = List.of("RSK-PEM-0001", "RSK-OPD-0001", "RSK-OPR-0001");
            for (int i = 0; i < tables.size(); i++) {
                try (var row = statement.executeQuery(
                      "SELECT kode_risiko, bentuk_pengkomunikasian FROM " + tables.get(i))) {
                    assertTrue(row.next());
                    assertEquals(codes.get(i), row.getString("kode_risiko"));
                    assertNull(row.getString("bentuk_pengkomunikasian"));
                }
            }
        }
    }
}
