public class PenghitungKataHelper {

    public static int hitungKata(String teks) {
        if (teks == null || teks.trim().isEmpty()) return 0;
        String[] kata = teks.trim().split("\\s+");
        return kata.length;
    }

    public static int hitungKarakter(String teks) {
        if (teks == null) return 0;
        return teks.length();
    }

    public static int hitungKalimat(String teks) {
        if (teks == null || teks.trim().isEmpty()) return 0;
        // Pisah berdasarkan ., !, ?
        String[] kalimat = teks.split("[.!?]+");
        int count = 0;
        for (String k : kalimat) {
            if (!k.trim().isEmpty()) count++;
        }
        return count;
    }

    public static int hitungParagraf(String teks) {
        if (teks == null || teks.trim().isEmpty()) return 0;
        String[] paragraf = teks.split("\\n+");
        int count = 0;
        for (String p : paragraf) {
            if (!p.trim().isEmpty()) count++;
        }
        return count;
    }

    public static int cariKemunculan(String teks, String kataDicari) {
        if (teks == null || kataDicari == null || kataDicari.isEmpty()) return 0;
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("\\b" + java.util.regex.Pattern.quote(kataDicari) + "\\b", java.util.regex.Pattern.CASE_INSENSITIVE);
        java.util.regex.Matcher matcher = pattern.matcher(teks);
        int count = 0;
        while (matcher.find()) count++;
        return count;
    }
}
