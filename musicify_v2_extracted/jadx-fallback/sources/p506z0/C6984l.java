package p506z0;

/* JADX INFO: renamed from: z0.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6984l extends java.lang.RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.P<java.lang.Object> f86062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.H f86063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.AbstractC1101i f86064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86065d;

    public C6984l(F.P r1, F.H r2, F.AbstractC1101i r3, int r4, java.lang.Exception r5) {
            r0 = this;
            r0.<init>(r5)
            r0.f86062a = r1
            r0.f86063b = r2
            r0.f86064c = r3
            r0.f86065d = r4
            return
    }

    @Override // java.lang.Throwable
    public final java.lang.String getMessage() {
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "\n            |Failed to execute op number "
            r0.<init>(r1)
            int r1 = r7.f86065d
            r0.append(r1)
            java.lang.String r1 = ":\n            |"
            r0.append(r1)
            z0.k r1 = new z0.k
            r2 = 0
            r1.<init>(r7, r2)
            Fj.l r7 = new Fj.l
            r7.<init>(r1)
            java.util.List r7 = Fj.t.M(r7)
            r1 = 50
            java.util.List r7 = p042bi.v.H0(r1, r7)
            r1 = r7
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r4 = 0
            r5 = 0
            java.lang.String r2 = "\n"
            r3 = 0
            r6 = 62
            java.lang.String r7 = p042bi.v.j0(r1, r2, r3, r4, r5, r6)
            r0.append(r7)
            java.lang.String r7 = "\n            "
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.String r7 = Gj.s.m(r7)
            return r7
    }
}
