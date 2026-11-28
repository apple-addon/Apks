package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ java.util.List<Ba.C.d> f62191H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f62192L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.concerts.l f62193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U.L f62194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f62195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N8.q f62196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> f62197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> f62198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.s<java.lang.String, java.time.LocalDateTime, java.time.LocalDateTime, java.time.ZoneId, java.lang.String, kotlin.Unit> f62199g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> f62200h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> f62201j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ N8.d f62202k;
    public final /* synthetic */ p308oi.p<java.lang.String, java.lang.String, kotlin.Unit> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> f62203x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> f62204y;

    public U(com.apple.android.music.concerts.l r1, U.L r2, p506z0.InterfaceC7000t0<java.lang.Boolean> r3, N8.q r4, p308oi.l<? super java.lang.String, kotlin.Unit> r5, p308oi.l<? super com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r6, p308oi.s<? super java.lang.String, ? super java.time.LocalDateTime, ? super java.time.LocalDateTime, ? super java.time.ZoneId, ? super java.lang.String, kotlin.Unit> r7, p308oi.l<? super com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r8, p308oi.l<? super com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r9, N8.d r10, p308oi.p<? super java.lang.String, ? super java.lang.String, kotlin.Unit> r11, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super android.os.Bundle, kotlin.Unit> r12, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super android.os.Bundle, kotlin.Unit> r13, java.util.List<Ba.C.d> r14, p308oi.a<kotlin.Unit> r15) {
            r0 = this;
            r0.<init>()
            r0.f62193a = r1
            r0.f62194b = r2
            r0.f62195c = r3
            r0.f62196d = r4
            r0.f62197e = r5
            r0.f62198f = r6
            r0.f62199g = r7
            r0.f62200h = r8
            r0.f62201j = r9
            r0.f62202k = r10
            r0.l = r11
            r0.f62203x = r12
            r0.f62204y = r13
            r0.f62191H = r14
            r0.f62192L = r15
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r29, java.lang.Integer r30) {
            r28 = this;
            r0 = r28
            r6 = r29
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            r1 = r30
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r7 = 3
            r1 = r1 & r7
            r2 = 2
            if (r1 != r2) goto L1f
            boolean r1 = r6.j()
            if (r1 != 0) goto L1a
            goto L1f
        L1a:
            r6.I()
            goto L18f
        L1f:
            O0.i$a r1 = O0.i.a.f14365a
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = S.C2062f1.d(r1, r2)
            O0.e r3 = O0.c.a.f14339a
            r8 = 0
            m1.a0 r3 = S.C2076l.d(r3, r8)
            long r4 = r6.m()
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r6.q()
            O0.i r2 = O0.h.c(r2, r6)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r10 = r6.k()
            if (r10 == 0) goto L192
            r6.G()
            boolean r10 = r6.g()
            if (r10 == 0) goto L58
            r6.H(r9)
            goto L5b
        L58:
            r6.r()
        L5b:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r9, r6)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r3, r6)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r3, r4)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r3, r6)
            S.q r9 = S.C2086q.f18836a
            mh.w r13 = Gj.f.m(r6)
            r10 = 0
            r11 = 6
            O0.i r3 = Gj.f.k(r1, r13, r10, r11)
            com.apple.android.music.concerts.l r15 = r0.f62193a
            r1 = r15
            com.apple.android.music.concerts.l$c r1 = (com.apple.android.music.concerts.l.c) r1
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r1.f42884e
            java.lang.String r4 = r2.getArtworkBGColor()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f42884e
            java.lang.String r5 = r1.getImageUrl()
            r1 = 0
            r2 = 0
            p221k8.C5226t.a(r1, r2, r3, r4, r5, r6)
            O0.i r1 = r9.b()
            O0.i r1 = Gj.f.k(r1, r13, r10, r11)
            java.lang.String r2 = "concert_details_lazy_column"
            O0.i r9 = com.apple.android.music.utils.ExtensionsKt.b(r1, r2, r6)
            Sb.v r1 = Sb.C2298v.f20504a
            r1.getClass()
            r1 = 384(0x180, float:5.38E-43)
            S.T0 r1 = Sb.C2298v.e(r8, r10, r6, r1, r7)
            z0.E1 r2 = Rb.n.f17008c
            java.lang.Object r3 = r6.y(r2)
            bc.l r3 = (p036bc.l) r3
            float r3 = r3.f35817b
            java.lang.Object r2 = r6.y(r2)
            bc.l r2 = (p036bc.l) r2
            float r4 = r2.f35817b
            r5 = 0
            r7 = 10
            r2 = r3
            r3 = 0
            S.T0 r3 = com.apple.android.music.utils.ExtensionsKt.e(r1, r2, r3, r4, r5, r6, r7)
            r1 = -366074760(0xffffffffea2e2478, float:-5.263133E25)
            r6.P(r1)
            boolean r1 = r6.C(r15)
            z0.t0<java.lang.Boolean> r2 = r0.f62195c
            boolean r4 = r6.O(r2)
            r1 = r1 | r4
            N8.q r4 = r0.f62196d
            boolean r5 = r6.C(r4)
            r1 = r1 | r5
            oi.l<java.lang.String, kotlin.Unit> r5 = r0.f62197e
            boolean r7 = r6.O(r5)
            r1 = r1 | r7
            oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r7 = r0.f62198f
            boolean r8 = r6.O(r7)
            r1 = r1 | r8
            oi.s<java.lang.String, java.time.LocalDateTime, java.time.LocalDateTime, java.time.ZoneId, java.lang.String, kotlin.Unit> r8 = r0.f62199g
            boolean r10 = r6.O(r8)
            r1 = r1 | r10
            oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r10 = r0.f62200h
            boolean r11 = r6.O(r10)
            r1 = r1 | r11
            oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r11 = r0.f62201j
            boolean r12 = r6.O(r11)
            r1 = r1 | r12
            N8.d r12 = r0.f62202k
            boolean r14 = r6.C(r12)
            r1 = r1 | r14
            oi.p<java.lang.String, java.lang.String, kotlin.Unit> r14 = r0.l
            boolean r16 = r6.O(r14)
            r1 = r1 | r16
            r29 = r1
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> r1 = r0.f62203x
            boolean r16 = r6.O(r1)
            r16 = r29 | r16
            r25 = r1
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> r1 = r0.f62204y
            boolean r17 = r6.O(r1)
            r16 = r16 | r17
            r26 = r1
            java.lang.Object r1 = r6.A()
            if (r16 != 0) goto L13d
            r16 = r2
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L157
        L13a:
            r24 = r14
            goto L140
        L13d:
            r16 = r2
            goto L13a
        L140:
            k8.E r14 = new k8.E
            r17 = r4
            r18 = r5
            r19 = r7
            r20 = r8
            r21 = r10
            r22 = r11
            r23 = r12
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r6.t(r14)
            r1 = r14
        L157:
            oi.l r1 = (p308oi.l) r1
            r6.J()
            U.L r2 = r0.f62194b
            r11 = 0
            r12 = 504(0x1f8, float:7.06E-43)
            r4 = 0
            r5 = 0
            r10 = r6
            r6 = 0
            r7 = 0
            r8 = 0
            r27 = r9
            r9 = r1
            r1 = r27
            U.C2403c.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r6 = r10
            z0.E1 r1 = Rb.n.f17007b
            z0.P0 r1 = r1.b(r13)
            k8.T r2 = new k8.T
            java.util.List<Ba.C$d> r3 = r0.f62191H
            oi.a<kotlin.Unit> r0 = r0.f62192L
            r2.<init>(r3, r0)
            r0 = 697343499(0x29909e0b, float:6.422301E-14)
            r3 = 1
            H0.h r0 = H0.i.c(r0, r3, r2, r6)
            r2 = 56
            p506z0.F.a(r1, r0, r6, r2)
            r6.u()
        L18f:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L192:
            Nj.K.g()
            r0 = 0
            throw r0
    }
}
