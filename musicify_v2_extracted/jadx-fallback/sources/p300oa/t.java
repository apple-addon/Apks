package p300oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class t implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.EditorialElement f67221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f67222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.Link> f67223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f67224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> f67225e;

    public t(com.apple.android.music.mediaapi.models.EditorialElement r1, O0.i r2, java.util.List<com.apple.android.music.mediaapi.models.Link> r3, int r4, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super android.os.Bundle, kotlin.Unit> r5) {
            r0 = this;
            r0.<init>()
            r0.f67221a = r1
            r0.f67222b = r2
            r0.f67223c = r3
            r0.f67224d = r4
            r0.f67225e = r5
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r20, p506z0.InterfaceC6988n r21, java.lang.Integer r22) {
            r19 = this;
            r0 = r19
            r1 = r20
            U.d r1 = (U.InterfaceC2404d) r1
            r6 = r21
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            r2 = r22
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$item"
            kotlin.jvm.internal.l.g(r1, r3)
            r1 = r2 & 17
            r2 = 16
            if (r1 != r2) goto L29
            boolean r1 = r6.j()
            if (r1 != 0) goto L24
            goto L29
        L24:
            r6.I()
            goto L165
        L29:
            com.apple.android.music.mediaapi.models.EditorialElement r1 = r0.f67221a
            java.lang.String r3 = r1.getTitle()
            r1 = 2019270189(0x785b9e2d, float:1.7817519E34)
            r6.P(r1)
            if (r3 == 0) goto L45
            r8 = 24576(0x6000, float:3.4438E-41)
            r9 = 44
            O0.i r2 = r0.f67222b
            r4 = 0
            r5 = 0
            r7 = r6
            r6 = 0
            Sb.Z3.a(r2, r3, r4, r5, r6, r7, r8, r9)
            goto L46
        L45:
            r7 = r6
        L46:
            r7.J()
            O0.i$a r1 = O0.i.a.f14365a
            z0.E1 r2 = Rb.n.f17008c
            java.lang.Object r2 = r7.y(r2)
            bc.l r2 = (p036bc.l) r2
            float r2 = r2.f35817b
            r3 = 0
            r6 = 14
            r4 = 0
            r5 = 0
            O0.i r2 = S.O0.j(r1, r2, r3, r4, r5, r6)
            S.e$l r3 = S.C2057e.f18733c
            O0.e$a r4 = O0.c.a.f14350m
            r8 = 0
            S.z r3 = S.C2099x.a(r3, r4, r7, r8)
            long r4 = r7.m()
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r7.q()
            O0.i r2 = O0.h.c(r2, r7)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r9 = r7.k()
            r10 = 0
            if (r9 == 0) goto L168
            r7.G()
            boolean r9 = r7.g()
            if (r9 == 0) goto L92
            r7.H(r6)
            goto L95
        L92:
            r7.r()
        L95:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r6, r7)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r3, r7)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r3, r4)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r3, r7)
            r2 = -1934544313(0xffffffff8cb13247, float:-2.7301428E-31)
            r7.P(r2)
            java.util.List<com.apple.android.music.mediaapi.models.Link> r14 = r0.f67223c
            r2 = r14
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r9 = r2.iterator()
            r13 = r8
        Lc2:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L14e
            java.lang.Object r2 = r9.next()
            int r18 = r13 + 1
            if (r13 < 0) goto L14a
            com.apple.android.music.mediaapi.models.Link r2 = (com.apple.android.music.mediaapi.models.Link) r2
            java.lang.String r3 = r2.getLabel()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r2 = r2.getUrl()
            if (r2 == 0) goto Le5
            android.net.Uri r2 = android.net.Uri.parse(r2)
            goto Le6
        Le5:
            r2 = r10
        Le6:
            if (r2 == 0) goto Lef
            java.lang.String r4 = "fcId"
            java.lang.String r2 = r2.getQueryParameter(r4)
            goto Lf0
        Lef:
            r2 = r10
        Lf0:
            if (r13 <= 0) goto Lf4
            r4 = 1
            goto Lf5
        Lf4:
            r4 = r8
        Lf5:
            r5 = 447280369(0x1aa8f4f1, float:6.9878896E-23)
            r7.P(r5)
            int r15 = r0.f67224d
            boolean r5 = r7.e(r15)
            boolean r6 = r7.O(r3)
            r5 = r5 | r6
            boolean r6 = r7.O(r2)
            r5 = r5 | r6
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> r12 = r0.f67225e
            boolean r6 = r7.O(r12)
            r5 = r5 | r6
            boolean r6 = r7.e(r13)
            r5 = r5 | r6
            boolean r6 = r7.C(r14)
            r5 = r5 | r6
            java.lang.Object r6 = r7.A()
            if (r5 != 0) goto L12a
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r5) goto L127
            goto L12a
        L127:
            r16 = r3
            goto L137
        L12a:
            oa.s r11 = new oa.s
            r17 = r2
            r16 = r3
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r7.t(r11)
            r6 = r11
        L137:
            r5 = r6
            oi.a r5 = (p308oi.a) r5
            r7.J()
            r2 = 0
            r6 = r7
            r7 = 0
            r3 = r16
            Vb.G.a(r2, r3, r4, r5, r6, r7)
            r7 = r6
            r13 = r18
            goto Lc2
        L14a:
            p042bi.o.z()
            throw r10
        L14e:
            r7.J()
            r7.u()
            z0.E1 r0 = Rb.n.f17008c
            java.lang.Object r0 = r7.y(r0)
            bc.l r0 = (p036bc.l) r0
            float r0 = r0.f35823h
            O0.i r0 = S.C2062f1.f(r1, r0)
            E1.M.c(r0, r7)
        L165:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L168:
            Nj.K.g()
            throw r10
    }
}
