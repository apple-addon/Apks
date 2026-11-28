package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class P3 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0.i f19688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f19690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f19691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f19692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f19693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> f19694g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> f19695h;

    public P3(O0.i r1, int r2, float r3, int r4, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r5, java.lang.String r6, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r7, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r8) {
            r0 = this;
            r0.<init>()
            r0.f19688a = r1
            r0.f19689b = r2
            r0.f19690c = r3
            r0.f19691d = r4
            r0.f19692e = r5
            r0.f19693f = r6
            r0.f19694g = r7
            r0.f19695h = r8
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r18, java.lang.Integer r19) {
            r17 = this;
            r0 = r17
            r1 = 1
            r12 = r18
            z0.n r12 = (p506z0.InterfaceC6988n) r12
            r2 = r19
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r2 = r2 & 3
            r3 = 2
            if (r2 != r3) goto L20
            boolean r2 = r12.j()
            if (r2 != 0) goto L1b
            goto L20
        L1b:
            r12.I()
            goto L103
        L20:
            int r14 = r0.f19689b
            r15 = 0
            if (r14 <= 0) goto L29
            float r2 = r0.f19690c
        L27:
            r5 = r2
            goto L2b
        L29:
            float r2 = (float) r15
            goto L27
        L2b:
            O0.i r3 = r0.f19688a
            r4 = 0
            r8 = 13
            r6 = 0
            r7 = 0
            O0.i r2 = S.O0.j(r3, r4, r5, r6, r7, r8)
            S.e$k r3 = S.C2057e.f18731a
            z0.E1 r3 = Rb.n.f17008c
            java.lang.Object r3 = r12.y(r3)
            bc.l r3 = (p036bc.l) r3
            float r3 = r3.f35818c
            S.e$j r3 = S.C2057e.g(r3)
            O0.e$b r4 = O0.c.a.f14348j
            S.a1 r3 = S.Y0.a(r3, r4, r12, r15)
            long r4 = r12.m()
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r12.q()
            O0.i r2 = O0.h.c(r2, r12)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r7 = r12.k()
            if (r7 == 0) goto L106
            r12.G()
            boolean r7 = r12.g()
            if (r7 == 0) goto L76
            r12.H(r6)
            goto L79
        L76:
            r12.r()
        L79:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r6, r12)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r3, r12)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r12, r3, r4)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r12, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r3, r12)
            r2 = 1779745804(0x6a14c40c, float:4.4961707E25)
            r12.P(r2)
            r2 = r15
        L9d:
            int r3 = r0.f19691d
            if (r2 >= r3) goto Lfd
            int r3 = r3 * r14
            int r4 = r3 + r2
            r3 = 1065353216(0x3f800000, float:1.0)
            double r5 = (double) r3
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 <= 0) goto Lae
            goto Lb3
        Lae:
            java.lang.String r5 = "invalid weight; must be greater than zero"
            T.a.a(r5)
        Lb3:
            S.x0 r5 = new S.x0
            r5.<init>(r3, r1)
            r3 = r5
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r5 = r0.f19692e
            int r6 = r5.size()
            if (r4 >= r6) goto Lec
            r6 = -662239038(0xffffffffd88708c2, float:-1.1877735E15)
            r12.P(r6)
            z0.E1 r6 = Rb.n.f17013h
            java.lang.Object r6 = r12.y(r6)
            Zb.g r6 = (Zb.g) r6
            r7 = r2
            r2 = r6
            W8.d r6 = W8.d.Stacked
            r8 = r7
            if (r14 <= 0) goto Ld8
            r7 = r1
            goto Ld9
        Ld8:
            r7 = r15
        Ld9:
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType, kotlin.Unit> r9 = r0.f19694g
            oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r10 = r0.f19695h
            r11 = 0
            r13 = 100666368(0x6000c00, float:2.408294E-35)
            r16 = r8
            java.lang.String r8 = r0.f19693f
            r2.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r12.J()
            goto Lfa
        Lec:
            r16 = r2
            r2 = -661585899(0xffffffffd8910015, float:-1.2754363E15)
            r12.P(r2)
            E1.M.c(r3, r12)
            r12.J()
        Lfa:
            int r2 = r16 + 1
            goto L9d
        Lfd:
            r12.J()
            r12.u()
        L103:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L106:
            Nj.K.g()
            r0 = 0
            throw r0
    }
}
