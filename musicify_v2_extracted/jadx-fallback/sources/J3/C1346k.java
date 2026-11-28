package J3;

/* JADX INFO: renamed from: J3.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1346k implements C3.C1004w.a, com.airbnb.epoxy.AbstractC3245w.b, p311p0.E {
    public static int a(int r0, int r1, int r2, int r3, int r4) {
            int r0 = r0 * r1
            int r0 = r0 / r2
            int r0 = r0 + r3
            int r0 = java.lang.Math.max(r0, r4)
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int r1, int r2, int r3) {
            r0 = this;
            int r0 = com.apple.android.music.library2.LibraryMainContentEpoxyController.h(r1, r2, r3)
            return r0
    }

    @Override // p311p0.E
    public p311p0.D c(p311p0.d0 r4) {
            r3 = this;
            p0.D r3 = new p0.D
            p0.B r0 = r4.f67589c
            int r1 = r0.f67491a
            p0.D$a r1 = r0.a(r1)
            int r2 = r0.f67492b
            p0.D$a r0 = r0.a(r2)
            p0.n r4 = r4.a()
            p0.n r2 = p311p0.EnumC5631n.CROSSED
            if (r4 != r2) goto L1a
            r4 = 1
            goto L1b
        L1a:
            r4 = 0
        L1b:
            r3.<init>(r1, r0, r4)
            return r3
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
