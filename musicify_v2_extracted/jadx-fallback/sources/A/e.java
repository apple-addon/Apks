package A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements C3.C1004w.a, C3.InterfaceC0997o, W0.i, com.airbnb.epoxy.AbstractC3245w.b, p506z0.InterfaceC6979i1, Z3.r, Tf.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48a;

    public /* synthetic */ e(int r1) {
            r0 = this;
            r0.f48a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ e(J3.InterfaceC1328b.a r1, int r2, int r3, boolean r4) {
            r0 = this;
            r1 = 2
            r0.f48a = r1
            r0.<init>()
            return
    }

    public static java.lang.StringBuilder d(java.lang.String r1, int r2, java.lang.String r3, int r4, java.lang.String r5) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            r0.append(r3)
            r0.append(r4)
            r0.append(r5)
            return r0
    }

    public static java.lang.StringBuilder e(java.lang.String r1, java.lang.String r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            r0.append(r2)
            return r0
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r1) {
            r0 = this;
            J4.n4 r1 = (J4.n4) r1
            r1.F()
            return
    }

    @Override // Tf.e
    public java.lang.Object apply(java.lang.Object r7) {
            r6 = this;
            android.os.Bundle r7 = (android.os.Bundle) r7
            java.lang.String r6 = p509z3.C7059w.j.f87100h
            android.os.Parcelable r6 = r7.getParcelable(r6)
            android.net.Uri r6 = (android.net.Uri) r6
            r6.getClass()
            java.lang.String r0 = p509z3.C7059w.j.f87101i
            java.lang.String r0 = r7.getString(r0)
            java.lang.String r1 = p509z3.C7059w.j.f87102j
            java.lang.String r1 = r7.getString(r1)
            java.lang.String r2 = p509z3.C7059w.j.f87103k
            r3 = 0
            int r2 = r7.getInt(r2, r3)
            java.lang.String r4 = p509z3.C7059w.j.l
            int r3 = r7.getInt(r4, r3)
            java.lang.String r4 = p509z3.C7059w.j.f87104m
            java.lang.String r4 = r7.getString(r4)
            java.lang.String r5 = p509z3.C7059w.j.f87105n
            java.lang.String r7 = r7.getString(r5)
            z3.w$j$a r5 = new z3.w$j$a
            r5.<init>()
            r5.f87113a = r6
            java.lang.String r6 = p509z3.A.n(r0)
            r5.f87114b = r6
            r5.f87115c = r1
            r5.f87116d = r2
            r5.f87117e = r3
            r5.f87118f = r4
            r5.f87119g = r7
            z3.w$j r6 = new z3.w$j
            r6.<init>(r5)
            return r6
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int r1, int r2, int r3) {
            r0 = this;
            int r0 = r0.f48a
            switch(r0) {
                case 5: goto La;
                default: goto L5;
            }
        L5:
            int r0 = com.apple.android.music.library2.LibraryUpsellEpoxyController.b(r1, r2, r3)
            return r0
        La:
            int r0 = com.apple.android.music.library2.LibraryMainContentEpoxyController.d(r1, r2, r3)
            return r0
    }

    @Override // p506z0.InterfaceC6979i1
    public boolean c() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Z3.r
    public Z3.InterfaceC2806n[] createExtractors() {
            r2 = this;
            u4.c r2 = new u4.c
            r2.<init>()
            r0 = 1
            Z3.n[] r0 = new Z3.InterfaceC2806n[r0]
            r1 = 0
            r0[r1] = r2
            return r0
    }

    @Override // W0.i
    public double h(double r1) {
            r0 = this;
            float[] r0 = W0.e.f24662a
            W0.p r0 = W0.e.f24664c
            double r0 = W0.e.a(r0, r1)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
