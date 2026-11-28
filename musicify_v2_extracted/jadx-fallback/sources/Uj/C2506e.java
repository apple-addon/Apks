package Uj;

/* JADX INFO: renamed from: Uj.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2506e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.Collection<Nj.D> f22924a = null;

    static {
            Oj.b r0 = new Oj.b     // Catch: java.lang.Throwable -> L20
            r0.<init>()     // Catch: java.lang.Throwable -> L20
            r1 = 1
            Nj.D[] r1 = new Nj.D[r1]     // Catch: java.lang.Throwable -> L20
            r2 = 0
            r1[r2] = r0     // Catch: java.lang.Throwable -> L20
            java.util.List r0 = java.util.Arrays.asList(r1)     // Catch: java.lang.Throwable -> L20
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L20
            Fj.i r0 = Fj.p.t(r0)
            java.util.List r0 = Fj.t.M(r0)
            java.util.Collection r0 = (java.util.Collection) r0
            Uj.C2506e.f22924a = r0
            return
        L20:
            r0 = move-exception
            java.util.ServiceConfigurationError r1 = new java.util.ServiceConfigurationError
            java.lang.String r2 = r0.getMessage()
            r1.<init>(r2, r0)
            throw r1
    }
}
