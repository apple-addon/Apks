package J3;

/* JADX INFO: renamed from: J3.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1352n implements C3.C1004w.a, J4.C1391e1.c, J4.G2.e, J4.i4.f, Dh.e, p522zh.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7968b;

    public /* synthetic */ C1352n(J3.InterfaceC1328b.a r1, p509z3.W r2) {
            r0 = this;
            r1 = 0
            r0.f7967a = r1
            r0.<init>()
            r0.f7968b = r2
            return
    }

    public /* synthetic */ C1352n(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f7967a = r2
            r0.f7968b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            com.apple.android.music.common.O r1 = (com.apple.android.music.common.O) r1
            java.lang.Object r0 = r0.f7968b
            com.apple.android.music.common.N r0 = (com.apple.android.music.common.N) r0
            r0.getClass()
            com.apple.android.music.model.CollectionItemView r0 = r1.f40600d
            r0.getId()
            com.apple.android.music.model.CollectionItemView r0 = r1.f40600d
            r0.getTitle()
            return
    }

    @Override // J4.G2.e
    public void c(J4.C1452q2.d r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f7968b
            Uf.E r0 = (Uf.E) r0
            r1.a(r2, r0)
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f7968b
            J4.e1 r0 = (J4.C1391e1) r0
            J4.z1 r0 = r0.f8499c
            r1.U(r0, r2)
            return
    }

    @Override // J4.i4.f
    public java.lang.Object g(J4.G2 r1, J4.C1452q2.e r2, int r3) {
            r0 = this;
            java.lang.Object r0 = r0.f7968b
            J4.f r0 = (J4.C1394f) r0
            java.lang.Object r0 = r0.f8552j
            r0.getClass()
            z3.G r0 = (p509z3.G) r0
            J4.q2$e r2 = r1.z(r2)
            J4.q2$b r3 = r1.f8081e
            J4.q2 r1 = r1.f8087k
            Zf.o r0 = r3.e(r1, r2, r0)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f7967a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            z3.F$c r2 = (z3.F.c) r2
            java.lang.Object r1 = r1.f7968b
            J4.m4 r1 = (J4.m4) r1
            B3.c r1 = r1.f8813r
            r2.onCues(r1)
            return
        L11:
            J3.b r2 = (J3.InterfaceC1328b) r2
            java.lang.Object r1 = r1.f7968b
            z3.W r1 = (p509z3.W) r1
            r2.onVideoSizeChanged(r1)
            int r1 = r1.f86692a
            return
    }

    @Override // p522zh.p
    public void subscribe(p522zh.n r4) {
            r3 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            kb.j r1 = new kb.j
            java.lang.Object r3 = r3.f7968b
            java.lang.String r3 = (java.lang.String) r3
            Mh.a$a r4 = (Mh.a.C0120a) r4
            r2 = 0
            r1.<init>(r4, r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }
}
