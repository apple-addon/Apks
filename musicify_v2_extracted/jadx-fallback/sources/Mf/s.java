package Mf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements Mf.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f12518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f12519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Mf.t f12520c;

    public s(Mf.t r1, long r2, long r4) {
            r0 = this;
            r0.<init>()
            r0.f12518a = r2
            r0.f12519b = r4
            java.util.Objects.requireNonNull(r1)
            r0.f12520c = r1
            return
    }

    @Override // Mf.b.c
    public final Ve.F a(Mf.v r11) {
            r10 = this;
            Mf.t r0 = r10.f12520c
            Mf.p r2 = r0.f12521a
            long r7 = r10.f12519b
            java.lang.Long r0 = java.lang.Long.valueOf(r7)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            Rf.B r1 = r2.f12511a
            java.lang.String r3 = "requestExpressIntegrityToken(%s)"
            r1.b(r3, r0)
            Ve.l r3 = new Ve.l
            r3.<init>()
            Mf.k r1 = new Mf.k
            long r5 = r10.f12518a
            r9 = r3
            r4 = r11
            r1.<init>(r2, r3, r4, r5, r7, r9)
            Rf.d r10 = r2.f12515e
            r10.getClass()
            Rf.E r11 = new Rf.E
            r11.<init>(r10, r3, r3, r1)
            android.os.Handler r10 = r10.a()
            r10.post(r11)
            Ve.F r10 = r3.f24187a
            return r10
    }
}
