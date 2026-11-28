package G8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements Dh.e, C3.C1004w.a, J4.i4.f, C3.InterfaceC0997o, W0.i, Dh.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5097b;

    public /* synthetic */ g(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5096a = r2
            r0.f5097b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f5096a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            J4.n4 r3 = (J4.n4) r3
            java.lang.Object r2 = r2.f5097b
            J4.f r2 = (J4.C1394f) r2
            r2.h(r3)
            return
        Lf:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r3 = r3.getMessage()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "addDownloadablePlaylist query operation resulted in ERROR "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = " "
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.Object r2 = r2.f5097b
            G8.x r2 = (G8.x) r2
            r2.k(r3)
            return
    }

    @Override // J4.i4.f
    public java.lang.Object g(J4.G2 r1, J4.C1452q2.e r2, int r3) {
            r0 = this;
            java.lang.Object r0 = r0.f5097b
            z3.w r0 = (p509z3.C7059w) r0
            Uf.l0 r0 = Uf.E.E(r0)
            Zf.q r0 = r1.r(r2, r0)
            return r0
    }

    @Override // W0.i
    public double h(double r2) {
            r1 = this;
            float[] r0 = W0.e.f24662a
            java.lang.Object r1 = r1.f5097b
            W0.p r1 = (W0.p) r1
            double r1 = W0.e.a(r1, r2)
            return r1
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f5097b
            J4.m4 r0 = (J4.m4) r0
            z3.o r0 = r0.f8814s
            r1.onDeviceInfoChanged(r0)
            return
    }

    @Override // Dh.h
    public boolean test(java.lang.Object r1) {
            r0 = this;
            com.apple.android.music.common.O r1 = (com.apple.android.music.common.O) r1
            java.lang.Object r0 = r0.f5097b
            com.apple.android.music.common.N r0 = (com.apple.android.music.common.N) r0
            r0.getClass()
            com.apple.android.music.model.CollectionItemView r0 = r1.f40600d
            com.apple.android.music.model.ArtworkVariantType r1 = r1.f40599c
            java.lang.String r1 = r0.getImageUrl(r1)
            if (r1 != 0) goto L15
            r1 = 1
            goto L16
        L15:
            r1 = 0
        L16:
            r0.getId()
            r0.getTitle()
            return r1
    }
}
