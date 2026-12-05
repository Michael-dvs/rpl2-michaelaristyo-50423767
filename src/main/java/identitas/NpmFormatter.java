package identitas;

import java.util.Objects;

public final class NpmFormatter {

    private NpmFormatter() {
    }

    /**
     * Menghapus spasi dan tanda hubung dari NPM, termasuk pemisah di tengah.
     * NPM tetap berupa teks agar angka nol di awal tidak hilang.
     */
    public static String normalisasi(String npm) {
        return Objects.requireNonNull(npm, "NPM wajib diisi")
                .strip()
                .replace(" ", "")
                .replace("-", "");
    }
}
