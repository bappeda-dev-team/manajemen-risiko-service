package cc.kertaskerja.manrisk.service.risiko;

import cc.kertaskerja.manrisk.exception.RiskException;

final class BentukPengkomunikasian {
    private static final int MAX_LENGTH = 1500;

    private BentukPengkomunikasian() {
    }

    static String normalize(Object input) {
        if (input == null) return null;
        if (!(input instanceof String text)) {
            throw new RiskException(400, "RISK_INVALID_INPUT", "Bentuk Pengkomunikasian harus berupa teks.");
        }

        String value = text.strip();
        if (value.length() > MAX_LENGTH) {
            throw new RiskException(400, "RISK_INVALID_INPUT",
                  "Bentuk Pengkomunikasian maksimal " + MAX_LENGTH + " karakter.");
        }
        return value.isEmpty() ? null : value;
    }
}
