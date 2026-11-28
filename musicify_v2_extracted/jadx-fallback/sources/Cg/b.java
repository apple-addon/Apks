package Cg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p521zg.a f2147b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String f2148c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f2149d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Cg.a f2150e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Cg.e f2151a;

    static {
            zg.a r0 = new zg.a
            r0.<init>()
            Cg.b.f2147b = r0
            java.lang.String r0 = "hts/cahyiseot-agolai.o/1frlglgc/aclg"
            java.lang.String r1 = "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho"
            java.lang.String r0 = a(r0, r1)
            Cg.b.f2148c = r0
            java.lang.String r0 = "AzSBpY4F0rHiHFdinTvM"
            java.lang.String r1 = "IayrSTFL9eJ69YeSUO2"
            java.lang.String r0 = a(r0, r1)
            Cg.b.f2149d = r0
            Cg.a r0 = new Cg.a
            r1 = 0
            r0.<init>(r1)
            Cg.b.f2150e = r0
            return
    }

    public b(Cg.e r1) {
            r0 = this;
            r0.<init>()
            r0.f2151a = r1
            return
    }

    public static java.lang.String a(java.lang.String r3, java.lang.String r4) {
            int r0 = r3.length()
            int r1 = r4.length()
            int r0 = r0 - r1
            if (r0 < 0) goto L3f
            r1 = 1
            if (r0 > r1) goto L3f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r3.length()
            int r2 = r4.length()
            int r2 = r2 + r1
            r0.<init>(r2)
            r1 = 0
        L1d:
            int r2 = r3.length()
            if (r1 >= r2) goto L3a
            char r2 = r3.charAt(r1)
            r0.append(r2)
            int r2 = r4.length()
            if (r2 <= r1) goto L37
            char r2 = r4.charAt(r1)
            r0.append(r2)
        L37:
            int r1 = r1 + 1
            goto L1d
        L3a:
            java.lang.String r3 = r0.toString()
            return r3
        L3f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Invalid input received"
            r3.<init>(r4)
            throw r3
    }
}
