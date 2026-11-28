package p113F4;

import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
import p047C3.C0497K;
import p047C3.C0519d0;
import p987z3.C25701B;

/* JADX INFO: renamed from: F4.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1276h {

    /* JADX INFO: renamed from: a */
    public static final Pattern f3885a = Pattern.compile("^NOTE([ \t].*)?$");

    /* JADX INFO: renamed from: a */
    public static boolean m2235a(C0497K c0497k) {
        c0497k.getClass();
        String strM895n = c0497k.m895n(StandardCharsets.UTF_8);
        return strM895n != null && strM895n.startsWith("WEBVTT");
    }

    /* JADX INFO: renamed from: b */
    public static float m2236b(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* JADX INFO: renamed from: c */
    public static long m2237c(String str) {
        int i10 = C0519d0.f1713a;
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

    /* JADX INFO: renamed from: d */
    public static void m2238d(C0497K c0497k) throws C25701B {
        int i10 = c0497k.f1632b;
        if (m2235a(c0497k)) {
            return;
        }
        c0497k.m883N(i10);
        throw C25701B.m32071a(null, "Expected WEBVTT. Got " + c0497k.m895n(StandardCharsets.UTF_8));
    }
}
