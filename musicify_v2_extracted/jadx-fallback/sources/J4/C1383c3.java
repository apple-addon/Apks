package J4;

/* JADX INFO: renamed from: J4.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1383c3 implements Zf.l<java.util.List<p509z3.C7059w>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J4.C1452q2.e f8459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J4.C1373a3 f8461c;

    public C1383c3(J4.C1373a3 r1, J4.C1452q2.e r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f8461c = r1
            r0.f8459a = r2
            r0.f8460b = r3
            return
    }

    @Override // Zf.l
    public final void a(java.lang.Throwable r1) {
            r0 = this;
            return
    }

    @Override // Zf.l
    public final void onSuccess(java.util.List<p509z3.C7059w> r6) {
            r5 = this;
            java.util.List r6 = (java.util.List) r6
            J4.a3 r0 = r5.f8461c
            J4.G2 r0 = r0.f8389f
            android.os.Handler r1 = r0.l
            J4.b3 r2 = new J4.b3
            J4.q2$e r3 = r5.f8459a
            int r4 = r5.f8460b
            r2.<init>(r5, r4, r6, r3)
            J4.A2 r5 = new J4.A2
            r5.<init>(r0, r3, r2)
            C3.d0.S(r1, r5)
            return
    }
}
