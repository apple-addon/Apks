package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M0 {
    public static java.lang.String a(android.content.Context r2) {
            android.content.res.Resources r0 = r2.getResources()     // Catch: android.content.res.Resources.NotFoundException -> Lc
            r1 = 2132018015(0x7f14035f, float:1.9674325E38)
            java.lang.String r2 = r0.getResourcePackageName(r1)     // Catch: android.content.res.Resources.NotFoundException -> Lc
            return r2
        Lc:
            java.lang.String r2 = r2.getPackageName()
            return r2
    }
}
