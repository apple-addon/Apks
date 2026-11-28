package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F4 implements p308oi.r<X.K, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f19482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f19483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> f19484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> f19485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f19486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f19487g;

    public F4(int r1, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r2, java.lang.String r3, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r4, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r5, boolean r6, float r7) {
            r0 = this;
            r0.<init>()
            r0.f19481a = r1
            r0.f19482b = r2
            r0.f19483c = r3
            r0.f19484d = r4
            r0.f19485e = r5
            r0.f19486f = r6
            r0.f19487g = r7
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(X.K r19, java.lang.Integer r20, p506z0.InterfaceC6988n r21, java.lang.Integer r22) {
            r18 = this;
            r0 = r18
            r1 = r19
            X.K r1 = (X.K) r1
            r2 = r20
            java.lang.Number r2 = (java.lang.Number) r2
            int r5 = r2.intValue()
            r13 = r21
            z0.n r13 = (p506z0.InterfaceC6988n) r13
            r2 = r22
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$HorizontalPager"
            kotlin.jvm.internal.l.g(r1, r3)
            r1 = 1
            O0.i$a r4 = O0.i.a.f14365a
            int r3 = r0.f19481a
            if (r3 <= r1) goto Lf1
            r2 = 1930770026(0x7315366a, float:1.1821837E31)
            r13.P(r2)
            int r5 = r5 * r3
            int r3 = r3 + r5
            int r3 = r3 - r1
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r0.f19482b
            int r6 = p042bi.o.s(r2)
            if (r3 > r6) goto L38
            goto L3c
        L38:
            int r3 = p042bi.o.s(r2)
        L3c:
            if (r5 > r3) goto Led
            S.e$l r2 = S.C2057e.f18733c
            O0.e$a r6 = O0.c.a.f14350m
            r7 = 0
            S.z r2 = S.C2099x.a(r2, r6, r13, r7)
            long r8 = r13.m()
            int r6 = java.lang.Long.hashCode(r8)
            z0.J0 r8 = r13.q()
            O0.i r9 = O0.h.c(r4, r13)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r11 = r13.k()
            if (r11 == 0) goto Le8
            r13.G()
            boolean r11 = r13.g()
            if (r11 == 0) goto L71
            r13.H(r10)
            goto L74
        L71:
            r13.r()
        L74:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r10, r13)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r2, r13)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r13, r2, r6)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r13, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r9, r2, r13)
            r2 = 1763917948(0x6923407c, float:1.2334964E25)
            r13.P(r2)
            if (r5 > r3) goto Le1
            r8 = r5
        L9a:
            z0.E1 r2 = Rb.n.f17013h
            java.lang.Object r2 = r13.y(r2)
            r6 = r2
            Zb.g r6 = (Zb.g) r6
            W8.d r10 = W8.d.Swiping
            if (r8 <= r5) goto Lab
            r11 = r1
        La8:
            r16 = r13
            goto Lad
        Lab:
            r11 = r7
            goto La8
        Lad:
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType, kotlin.Unit> r13 = r0.f19484d
            r17 = 3078(0xc06, float:4.313E-42)
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r9 = r0.f19482b
            java.lang.String r12 = r0.f19483c
            oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r14 = r0.f19485e
            boolean r15 = r0.f19486f
            r2 = r7
            r7 = r4
            r6.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r13 = r16
            r6 = 1763941726(0x69239d5e, float:1.2362378E25)
            r13.P(r6)
            if (r8 >= r3) goto Ld8
            float r6 = (float) r2
            float r7 = r0.f19487g
            int r6 = O1.f.a(r7, r6)
            if (r6 <= 0) goto Ld8
            O0.i r6 = S.C2062f1.f(r4, r7)
            E1.M.c(r6, r13)
        Ld8:
            r13.J()
            if (r8 == r3) goto Le1
            int r8 = r8 + 1
            r7 = r2
            goto L9a
        Le1:
            r13.J()
            r13.u()
            goto Led
        Le8:
            Nj.K.g()
            r0 = 0
            throw r0
        Led:
            r13.J()
            goto L117
        Lf1:
            r1 = 1932275541(0x732c2f55, float:1.3641893E31)
            r13.P(r1)
            z0.E1 r1 = Rb.n.f17013h
            java.lang.Object r1 = r13.y(r1)
            r3 = r1
            Zb.g r3 = (Zb.g) r3
            W8.d r7 = W8.d.Swiping
            r1 = r2 & 112(0x70, float:1.57E-43)
            r14 = r1 | 27654(0x6c06, float:3.8752E-41)
            java.lang.String r9 = r0.f19483c
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType, kotlin.Unit> r10 = r0.f19484d
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r6 = r0.f19482b
            r8 = 0
            oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r11 = r0.f19485e
            boolean r12 = r0.f19486f
            r3.a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r13.J()
        L117:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
