package J4;

/* JADX INFO: renamed from: J4.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1480w1 implements J4.BinderC1495z1.a, C3.InterfaceC0997o, com.airbnb.epoxy.AbstractC3245w.b, p311p0.E, rf.j.a {
    public static java.lang.String d(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            r0.append(r3)
            r0.append(r4)
            java.lang.String r1 = r0.toString()
            return r1
    }

    @Override // rf.j.a
    public void a(android.animation.ValueAnimator r1, android.view.View r2) {
            r0 = this;
            java.lang.Object r0 = r1.getAnimatedValue()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            r2.setTranslationX(r0)
            return
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r1) {
            r0 = this;
            J4.n4 r1 = (J4.n4) r1
            r1.pause()
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int r1, int r2, int r3) {
            r0 = this;
            int r0 = com.apple.android.music.library2.LibraryMainContentEpoxyController.v(r1, r2, r3)
            return r0
    }

    @Override // p311p0.E
    public p311p0.D c(p311p0.d0 r1) {
            r0 = this;
            p0.E$a$a r0 = p0.E.a.C0793a.f67508a
            p0.D r0 = p311p0.H.a(r1, r0)
            return r0
    }

    @Override // J4.BinderC1495z1.a
    public void f(J4.C1391e1 r3) {
            r2 = this;
            J4.B r2 = r3.t0()
            J4.B r3 = r3.t0()
            java.util.Objects.requireNonNull(r3)
            J4.m0 r0 = new J4.m0
            r1 = 0
            r0.<init>(r3, r1)
            r2.p0(r0)
            return
    }
}
