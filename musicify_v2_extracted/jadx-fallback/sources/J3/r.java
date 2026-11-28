package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements C3.C1004w.a, J4.G2.e, J4.i4.d, com.airbnb.epoxy.AbstractC3245w.b {
    public static java.lang.String d(int r1, int r2, java.lang.String r3, java.lang.String r4) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            r0.append(r1)
            r0.append(r4)
            r0.append(r2)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static java.lang.String e(int r1, java.lang.String r2) {
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.String r1 = r0.getString(r1)
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
    }

    @Override // J4.i4.d
    public void a(J4.n4 r1, J4.C1452q2.f r2) {
            r0 = this;
            J4.k4.f(r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int r1, int r2, int r3) {
            r0 = this;
            int r0 = com.apple.android.music.library2.LibraryMainContentEpoxyController.o(r1, r2, r3)
            return r0
    }

    @Override // J4.G2.e
    public void c(J4.C1452q2.d r1, int r2) {
            r0 = this;
            r1.getClass()
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
