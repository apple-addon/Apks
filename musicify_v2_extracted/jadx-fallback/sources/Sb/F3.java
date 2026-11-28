package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F3 implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f19475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O0.i f19476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O0.i f19477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f19478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> f19479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> f19480g;

    public F3(int r1, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r2, O0.i r3, O0.i r4, java.lang.String r5, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r6, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r7) {
            r0 = this;
            r0.<init>()
            r0.f19474a = r1
            r0.f19475b = r2
            r0.f19476c = r3
            r0.f19477d = r4
            r0.f19478e = r5
            r0.f19479f = r6
            r0.f19480g = r7
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(U.InterfaceC2404d r25, java.lang.Integer r26, p506z0.InterfaceC6988n r27, java.lang.Integer r28) {
            r24 = this;
            r0 = r24
            r1 = 1
            r2 = r25
            U.d r2 = (U.InterfaceC2404d) r2
            r3 = r26
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r14 = r27
            z0.n r14 = (p506z0.InterfaceC6988n) r14
            r4 = r28
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.String r5 = "$this$items"
            kotlin.jvm.internal.l.g(r2, r5)
            r2 = r4 & 48
            if (r2 != 0) goto L30
            boolean r2 = r14.e(r3)
            if (r2 == 0) goto L2d
            r2 = 32
            goto L2f
        L2d:
            r2 = 16
        L2f:
            r4 = r4 | r2
        L30:
            r2 = r4 & 145(0x91, float:2.03E-43)
            r4 = 144(0x90, float:2.02E-43)
            if (r2 != r4) goto L42
            boolean r2 = r14.j()
            if (r2 != 0) goto L3d
            goto L42
        L3d:
            r14.I()
            goto L173
        L42:
            r2 = 582272025(0x22b4c419, float:4.8996724E-18)
            r14.P(r2)
            O0.i$a r2 = O0.i.a.f14365a
            if (r3 <= 0) goto L5d
            z0.E1 r4 = Rb.n.f17008c
            java.lang.Object r4 = r14.y(r4)
            bc.l r4 = (p036bc.l) r4
            float r4 = r4.f35823h
            O0.i r2 = S.C2062f1.f(r2, r4)
            E1.M.c(r2, r14)
        L5d:
            r14.J()
            int r2 = r0.f19474a
            int r3 = r3 * r2
            int r4 = r3 + r2
            int r4 = r4 - r1
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r5 = r0.f19475b
            int r5 = p042bi.o.s(r5)
            int r4 = java.lang.Math.min(r4, r5)
            S.e$k r5 = S.C2057e.f18731a
            z0.E1 r5 = Rb.n.f17008c
            java.lang.Object r5 = r14.y(r5)
            bc.l r5 = (p036bc.l) r5
            float r5 = r5.f35818c
            S.e$j r5 = S.C2057e.g(r5)
            O0.e$b r6 = O0.c.a.f14348j
            r7 = 0
            S.a1 r5 = S.Y0.a(r5, r6, r14, r7)
            long r8 = r14.m()
            int r6 = java.lang.Long.hashCode(r8)
            z0.J0 r8 = r14.q()
            O0.i r9 = r0.f19476c
            O0.i r9 = O0.h.c(r9, r14)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r11 = r14.k()
            if (r11 == 0) goto L176
            r14.G()
            boolean r11 = r14.g()
            if (r11 == 0) goto Lb3
            r14.H(r10)
            goto Lb6
        Lb3:
            r14.r()
        Lb6:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r10, r14)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r5, r14)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r14, r5, r6)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r14, r5)
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r9, r5, r14)
            r5 = -1893009796(0xffffffff8f2af67c, float:-8.429118E-30)
            r14.P(r5)
            r16 = 2139095039(0x7f7fffff, float:3.4028235E38)
            java.lang.String r17 = "invalid weight; must be greater than zero"
            r18 = 0
            r5 = 1065353216(0x3f800000, float:1.0)
            if (r3 > r4) goto L134
            r6 = r3
        Le5:
            z0.E1 r8 = Rb.n.f17013h
            java.lang.Object r8 = r14.y(r8)
            Zb.g r8 = (Zb.g) r8
            O0.i r9 = r0.f19477d
            double r10 = (double) r5
            int r10 = (r10 > r18 ? 1 : (r10 == r18 ? 0 : -1))
            if (r10 <= 0) goto Lf5
            goto Lf8
        Lf5:
            T.a.a(r17)
        Lf8:
            S.x0 r10 = new S.x0
            int r11 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r11 <= 0) goto L101
            r11 = r16
            goto L102
        L101:
            r11 = r5
        L102:
            r10.<init>(r11, r1)
            O0.i r9 = r9.d1(r10)
            r10 = r4
            r4 = r8
            W8.d r8 = W8.d.Stacked
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType, kotlin.Unit> r11 = r0.f19479f
            oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r12 = r0.f19480g
            r13 = 0
            r15 = 100690944(0x6006c00, float:2.415347E-35)
            r20 = r7
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r7 = r0.f19475b
            r21 = r5
            r5 = r9
            r9 = 0
            r22 = r10
            java.lang.String r10 = r0.f19478e
            r23 = r1
            r1 = r22
            r4.a(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            if (r6 == r1) goto L139
            int r6 = r6 + 1
            r4 = r1
            r7 = r20
            r1 = r23
            r5 = 1065353216(0x3f800000, float:1.0)
            goto Le5
        L134:
            r23 = r1
            r1 = r4
            r20 = r7
        L139:
            r14.J()
            int r4 = r1 - r3
            int r4 = r4 + 1
            int r2 = r2 - r4
            r0 = -1892987010(0xffffffff8f2b4f7e, float:-8.4462606E-30)
            r14.P(r0)
            r7 = r20
        L149:
            if (r7 >= r2) goto L16d
            r0 = 1065353216(0x3f800000, float:1.0)
            double r3 = (double) r0
            int r1 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r1 <= 0) goto L153
            goto L156
        L153:
            T.a.a(r17)
        L156:
            S.x0 r1 = new S.x0
            int r3 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r3 <= 0) goto L161
            r5 = r16
        L15e:
            r3 = r23
            goto L163
        L161:
            r5 = r0
            goto L15e
        L163:
            r1.<init>(r5, r3)
            E1.M.c(r1, r14)
            int r7 = r7 + r3
            r23 = r3
            goto L149
        L16d:
            r14.J()
            r14.u()
        L173:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L176:
            Nj.K.g()
            r0 = 0
            throw r0
    }
}
