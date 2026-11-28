package p456wa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Gj.n f81948a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Gj.n f81949b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.HashSet<java.lang.String> f81950c = null;

    static {
            Gj.n r0 = new Gj.n
            java.lang.String r1 = "^<(\\w+)>(.*?)</\\1>(.*)$"
            r0.<init>(r1)
            p456wa.M.f81948a = r0
            Gj.n r0 = new Gj.n
            java.lang.String r1 = "<[^>]+>.*?</[^>]+>"
            r0.<init>(r1)
            p456wa.M.f81949b = r0
            java.lang.String r2 = com.apple.android.music.utils.G.f51104a
            java.lang.String r4 = "com.google.android.apps.messaging"
            java.lang.String r5 = "com.facebook.katana"
            java.lang.String r3 = "com.whatsapp"
            java.lang.String r6 = "com.instagram.android"
            java.lang.String r7 = "com.snapchat.android"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r4, r5, r6, r7}
            java.util.HashSet r0 = p042bi.L.p(r0)
            p456wa.M.f81950c = r0
            return
    }
}
