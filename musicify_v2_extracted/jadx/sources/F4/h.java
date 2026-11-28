package F4;

import C3.K;
import C3.d0;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
import p509z3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f3872a = Pattern.compile("^NOTE([ \t].*)?$");

    public static boolean a(K k10) {
        k10.getClass();
        String strN = k10.n(StandardCharsets.UTF_8);
        return strN != null && strN.startsWith("WEBVTT");
    }

    public static float b(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long c(String str) {
        int i10 = d0.f1720a;
        String[] strArrSplit = str.split("\\.", 2);
        long j10 = 0;
        for (String str2 : strArrSplit[0].split(":", -1)) {
            j10 = (j10 * 60) + Long.parseLong(str2);
        }
        long j11 = j10 * 1000;
        if (strArrSplit.length == 2) {
            String strTrim = strArrSplit[1].trim();
            if (strTrim.length() != 3) {
                throw new IllegalArgumentException("Expected 3 decimal places, got: ".concat(strTrim));
            }
            j11 += Long.parseLong(strTrim);
        }
        return j11 * 1000;
    }

    public static void d(K k10) throws B {
        int i10 = k10.f1639b;
        if (a(k10)) {
            return;
        }
        k10.N(i10);
        throw B.a(null, "Expected WEBVTT. Got " + k10.n(StandardCharsets.UTF_8));
    }
}
