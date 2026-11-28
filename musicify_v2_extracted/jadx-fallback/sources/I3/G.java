package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G implements C3.C1004w.a, J4.C1373a3.g, J4.i4.f, p152h.b, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6981b;

    public /* synthetic */ G(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6980a = r2
            r0.f6981b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f6981b
            com.apple.android.music.library.LibraryRecentlyAddedViewModel r0 = (com.apple.android.music.library.LibraryRecentlyAddedViewModel) r0
            w6.c r1 = (p452w6.c) r1
            com.apple.android.music.library.LibraryRecentlyAddedViewModel.b(r0, r1)
            return
    }

    @Override // p152h.b
    public void c(java.lang.Object r2) {
            r1 = this;
            h.a r2 = (p152h.a) r2
            int r0 = com.apple.android.music.commerce.activities.p.f40018i0
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r1.f6981b
            com.apple.android.music.commerce.activities.p r1 = (com.apple.android.music.commerce.activities.p) r1
            com.apple.android.music.account.DialogConnectorViewModel r1 = r1.U()
            oi.l r1 = r1.consumePendingPrivacySplashCallback()
            if (r1 == 0) goto L1f
            yb.d r2 = new yb.d
            r2.<init>()
            r1.invoke(r2)
        L1f:
            return
    }

    @Override // J4.C1373a3.g
    public void f(J4.C1452q2.e r1) {
            r0 = this;
            java.lang.Object r0 = r0.f6981b
            J4.a3 r0 = (J4.C1373a3) r0
            J4.G2 r0 = r0.f8389f
            J4.n4 r0 = r0.f8095t
            r0.g0()
            return
    }

    @Override // J4.i4.f
    public java.lang.Object g(J4.G2 r1, J4.C1452q2.e r2, int r3) {
            r0 = this;
            java.lang.Object r0 = r0.f6981b
            z3.w r0 = (p509z3.C7059w) r0
            Uf.l0 r0 = Uf.E.E(r0)
            Zf.q r0 = r1.r(r2, r0)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f6980a
            z3.F$c r2 = (z3.F.c) r2
            switch(r0) {
                case 0: goto L13;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r1.f6981b
            J4.o1$c r1 = (J4.C1441o1.c) r1
            J4.m4 r1 = r1.f8863a
            z3.o r1 = r1.f8814s
            r2.onDeviceInfoChanged(r1)
            return
        L13:
            java.lang.Object r1 = r1.f6981b
            I3.s0 r1 = (I3.s0) r1
            boolean r1 = r1.m()
            r2.onIsPlayingChanged(r1)
            return
    }
}
