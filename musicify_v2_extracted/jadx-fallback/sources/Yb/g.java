package Yb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Yb.f f26938a;

    public g(Yb.f r1) {
            r0 = this;
            r0.<init>()
            r0.f26938a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r12 = this;
            r4 = r13
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r14 = (java.lang.Number) r14
            int r13 = r14.intValue()
            r13 = r13 & 3
            r14 = 2
            if (r13 != r14) goto L1a
            boolean r13 = r4.j()
            if (r13 != 0) goto L15
            goto L1a
        L15:
            r4.I()
            goto L17b
        L1a:
            O0.i$a r13 = O0.i.a.f14365a
            O0.e r14 = O0.c.a.f14339a
            r11 = 0
            m1.a0 r14 = S.C2076l.d(r14, r11)
            long r0 = r4.m()
            int r0 = java.lang.Long.hashCode(r0)
            z0.J0 r1 = r4.q()
            O0.i r13 = O0.h.c(r13, r4)
            o1.g$a r2 = p291o1.InterfaceC5563g.f66765I
            r2.getClass()
            o1.E$a r2 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r3 = r4.k()
            r5 = 0
            if (r3 == 0) goto L17e
            r4.G()
            boolean r3 = r4.g()
            if (r3 == 0) goto L4e
            r4.H(r2)
            goto L51
        L4e:
            r4.r()
        L51:
            o1.g$a$c r2 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r14, r2, r4)
            o1.g$a$e r14 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r1, r14, r4)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r0)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r14, r0)
            o1.g$a$a r14 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r14)
            o1.g$a$d r14 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r13, r14, r4)
            Yb.f r12 = r12.f26938a
            r12.PageContent(r4, r11)
            r13 = -677328615(0xffffffffd7a0c919, float:-3.5357114E14)
            r4.P(r13)
            r4.J()
            r4.u()
            com.apple.android.music.ui.fragment.ComposeHostViewModel r13 = Yb.f.access$getFragmentViewModel(r12)
            com.apple.android.music.ui.modal.O0 r13 = r13.getShowBottomSheet()
            r14 = 1124955097(0x430d73d9, float:141.45253)
            r4.P(r14)
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r13 == 0) goto L112
            boolean r0 = r13 instanceof com.apple.android.music.ui.modal.i1
            if (r0 == 0) goto Lcc
            r0 = 513972809(0x1ea29a49, float:1.7216228E-20)
            r4.P(r0)
            com.apple.android.music.ui.modal.i1 r13 = (com.apple.android.music.ui.modal.i1) r13
            r0 = 1124971838(0x430db53e, float:141.70798)
            r4.P(r0)
            boolean r0 = r4.C(r12)
            java.lang.Object r1 = r4.A()
            if (r0 != 0) goto Laf
            if (r1 != r14) goto Lb8
        Laf:
            N5.S r1 = new N5.S
            r0 = 1
            r1.<init>(r12, r0)
            r4.t(r1)
        Lb8:
            r3 = r1
            oi.a r3 = (p308oi.a) r3
            r4.J()
            O0.i r1 = r13.f50749c
            r0 = 0
            java.lang.String r2 = r13.f50922f
            boolean r5 = r13.f50751e
            com.apple.android.music.ui.modal.h1.a(r0, r1, r2, r3, r4, r5)
            r4.J()
            goto L112
        Lcc:
            r0 = 514645354(0x1eacdd6a, float:1.8302783E-20)
            r4.P(r0)
            boolean r0 = r13 instanceof com.apple.android.music.ui.modal.d1
            if (r0 == 0) goto Ldb
            r0 = r13
            com.apple.android.music.ui.modal.d1 r0 = (com.apple.android.music.ui.modal.d1) r0
            java.util.ArrayList r5 = r0.f50880f
        Ldb:
            r0 = 1125010366(0x430e4bbe, float:142.29587)
            r4.P(r0)
            boolean r0 = r4.C(r12)
            java.lang.Object r1 = r4.A()
            if (r0 != 0) goto Led
            if (r1 != r14) goto Lf6
        Led:
            N5.T r1 = new N5.T
            r0 = 1
            r1.<init>(r12, r0)
            r4.t(r1)
        Lf6:
            r8 = r1
            oi.a r8 = (p308oi.a) r8
            r4.J()
            r9 = r4
            r4 = r5
            boolean r5 = r13.f50751e
            r10 = 0
            O0.i r0 = r13.f50749c
            java.util.List<com.apple.android.music.ui.modal.Z> r1 = r13.f50747a
            com.apple.android.music.ui.modal.y0 r2 = r13.f50748b
            com.apple.android.music.ui.modal.b1 r3 = r13.f50750d
            r6 = 0
            r7 = 0
            com.apple.android.music.ui.modal.D.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r4 = r9
            r4.J()
        L112:
            r4.J()
            com.apple.android.music.ui.fragment.ComposeHostViewModel r13 = Yb.f.access$getFragmentViewModel(r12)
            com.apple.android.music.ui.modal.a r13 = r13.getShowAlertDialog()
            if (r13 == 0) goto L17b
            boolean r0 = r13 instanceof com.apple.android.music.ui.modal.B0
            if (r0 == 0) goto L136
            r12 = 516079352(0x1ec2bef8, float:2.0619532E-20)
            r4.P(r12)
            com.apple.android.music.ui.modal.B0 r13 = (com.apple.android.music.ui.modal.B0) r13
            java.lang.String r12 = r13.f50838a
            oi.a<kotlin.Unit> r13 = r13.f50840c
            com.apple.android.music.ui.modal.A0.a(r12, r13, r4, r11)
            r4.J()
            goto L17b
        L136:
            boolean r0 = r13 instanceof com.apple.android.music.ui.modal.V
            if (r0 == 0) goto L169
            r0 = 516684162(0x1ecbf982, float:2.1596655E-20)
            r4.P(r0)
            com.apple.android.music.ui.modal.V r13 = (com.apple.android.music.ui.modal.V) r13
            r0 = 1125051333(0x430eebc5, float:142.92097)
            r4.P(r0)
            boolean r0 = r4.C(r12)
            java.lang.Object r1 = r4.A()
            if (r0 != 0) goto L154
            if (r1 != r14) goto L15d
        L154:
            Fj.m r1 = new Fj.m
            r14 = 4
            r1.<init>(r12, r14)
            r4.t(r1)
        L15d:
            oi.a r1 = (p308oi.a) r1
            r4.J()
            com.apple.android.music.ui.modal.U.a(r13, r1, r4, r11)
            r4.J()
            goto L17b
        L169:
            r12 = 517000238(0x1ed0cc2e, float:2.2107303E-20)
            r4.P(r12)
            oi.a<kotlin.Unit> r12 = r13.f50840c
            java.lang.String r14 = r13.f50838a
            java.lang.String r13 = r13.f50839b
            com.apple.android.music.ui.modal.C4122s0.a(r14, r13, r12, r4, r11)
            r4.J()
        L17b:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L17e:
            Nj.K.g()
            throw r5
    }
}
