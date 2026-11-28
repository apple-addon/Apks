package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class R2 implements J4.C1373a3.g, Ve.InterfaceC2603f, Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8253a;

    public /* synthetic */ R2(java.lang.Object r1) {
            r0 = this;
            r0.f8253a = r1
            r0.<init>()
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            java.lang.Long r1 = (java.lang.Long) r1
            java.lang.Object r0 = r0.f8253a
            s8.g r0 = (p379s8.g) r0
            F.a r0 = r0.f75482j
            return r0
    }

    @Override // J4.C1373a3.g
    public void f(J4.C1452q2.e r1) {
            r0 = this;
            java.lang.Object r0 = r0.f8253a
            J4.a3 r0 = (J4.C1373a3) r0
            J4.G2 r0 = r0.f8389f
            J4.n4 r0 = r0.f8095t
            r0.prepare()
            return
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(java.lang.Exception r1) {
            r0 = this;
            java.lang.Object r0 = r0.f8253a
            com.apple.android.music.utils.y r0 = (com.apple.android.music.utils.C4184y) r0
            com.apple.android.music.commerce.WebViewModel$b$b r0 = r0.f51465c
            if (r0 == 0) goto Lc
            r1 = 0
            r0.b(r1)
        Lc:
            return
    }
}
