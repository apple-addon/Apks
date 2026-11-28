package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q0 implements C3.C1004w.a, J4.C1373a3.g, C3.InterfaceC0997o, com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8231b;

    public /* synthetic */ Q0(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f8230a = r1
            r0.f8231b = r2
            r0.<init>()
            return
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r2) {
            r1 = this;
            J4.n4 r2 = (J4.n4) r2
            java.lang.Object r2 = r1.f8230a
            J4.i4 r2 = (J4.i4) r2
            java.lang.ref.WeakReference<J4.G2> r2 = r2.f8625g
            java.lang.Object r2 = r2.get()
            J4.G2 r2 = (J4.G2) r2
            if (r2 == 0) goto L1f
            boolean r0 = r2.p()
            if (r0 == 0) goto L17
            goto L1f
        L17:
            java.lang.Object r1 = r1.f8231b
            J4.q2$e r1 = (J4.C1452q2.e) r1
            r0 = 0
            r2.m(r1, r0)
        L1f:
            return
    }

    @Override // J4.C1373a3.g
    public void f(J4.C1452q2.e r4) {
            r3 = this;
            java.lang.Object r0 = r3.f8230a
            J4.a3 r0 = (J4.C1373a3) r0
            J4.G2 r0 = r0.f8389f
            J4.n4 r1 = r0.f8095t
            z3.w r1 = r1.m0()
            if (r1 != 0) goto Lf
            return
        Lf:
            J4.q2$e r4 = r0.z(r4)
            J4.q2$b r2 = r0.f8081e
            J4.q2 r0 = r0.f8087k
            java.lang.String r1 = r1.f86989a
            java.lang.Object r3 = r3.f8231b
            z3.G r3 = (p509z3.G) r3
            r2.d(r0, r4, r1, r3)
            return
    }

    @Override // com.airbnb.epoxy.i0
    public void g(com.airbnb.epoxy.AbstractC3245w r8, java.lang.Object r9, int r10) {
            r7 = this;
            com.apple.android.music.t1 r8 = (com.apple.android.music.t1) r8
            com.airbnb.epoxy.l$a r9 = (com.airbnb.epoxy.AbstractC3235l.a) r9
            if (r10 != 0) goto L4b
            r8 = 0
            if (r9 == 0) goto Lc
            androidx.databinding.ViewDataBinding r9 = r9.f37500a
            goto Ld
        Lc:
            r9 = r8
        Ld:
            boolean r10 = r9 instanceof p338q8.Ge
            if (r10 == 0) goto L14
            q8.Ge r9 = (p338q8.Ge) r9
            goto L15
        L14:
            r9 = r8
        L15:
            if (r9 == 0) goto L4b
            r10 = 2131363718(0x7f0a0786, float:1.8347253E38)
            android.view.View r0 = r9.f30564d
            java.lang.Object r10 = r0.getTag(r10)
            boolean r0 = r10 instanceof java.lang.Integer
            if (r0 == 0) goto L27
            r8 = r10
            java.lang.Integer r8 = (java.lang.Integer) r8
        L27:
            if (r8 == 0) goto L2f
            int r8 = r8.intValue()
        L2d:
            r2 = r8
            goto L31
        L2f:
            r8 = -1
            goto L2d
        L31:
            java.lang.Object r8 = r7.f8230a
            r0 = r8
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            java.lang.String r4 = r0.getId()
            java.lang.String r3 = "ShelfItem"
            r5 = 0
            android.view.View r1 = r9.f30564d
            r6 = 96
            com.apple.android.music.metrics.c.c(r0, r1, r2, r3, r4, r5, r6)
            java.lang.Object r7 = r7.f8231b
            X8.m0 r7 = (X8.m0) r7
            r7.getClass()
        L4b:
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            z3.F$c r2 = (z3.F.c) r2
            java.lang.Object r0 = r1.f8230a
            J4.m4 r0 = (J4.m4) r0
            java.lang.Object r1 = r1.f8231b
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            boolean r0 = r0.f8817v
            r2.onPlayWhenReadyChanged(r0, r1)
            return
    }
}
