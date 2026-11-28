package p987z3;

import java.util.HashSet;

/* JADX INFO: renamed from: z3.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25745x {

    /* JADX INFO: renamed from: a */
    public static final HashSet<String> f89061a = new HashSet<>();

    /* JADX INFO: renamed from: b */
    public static String f89062b = "media3.common";

    /* JADX INFO: renamed from: a */
    public static synchronized void m32169a(String str) {
        if (f89061a.add(str)) {
            f89062b += ", " + str;
        }
    }
}
