package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.Ticket> f62027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f62028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f62029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N8.q f62030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> f62031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> f62032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f62033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.concerts.l f62034h;

    public K(java.util.List<com.apple.android.music.mediaapi.models.Ticket> r1, com.apple.android.music.mediaapi.models.MediaEntity r2, p506z0.InterfaceC7000t0<java.lang.Boolean> r3, N8.q r4, p308oi.l<? super java.lang.String, kotlin.Unit> r5, p308oi.l<? super com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r6, com.apple.android.music.mediaapi.models.MediaEntity r7, com.apple.android.music.concerts.l r8) {
            r0 = this;
            r0.<init>()
            r0.f62027a = r1
            r0.f62028b = r2
            r0.f62029c = r3
            r0.f62030d = r4
            r0.f62031e = r5
            r0.f62032f = r6
            r0.f62033g = r7
            r0.f62034h = r8
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r24, p506z0.InterfaceC6988n r25, java.lang.Integer r26) {
            r23 = this;
            r0 = r23
            r1 = r24
            U.d r1 = (U.InterfaceC2404d) r1
            r12 = r25
            z0.n r12 = (p506z0.InterfaceC6988n) r12
            r2 = r26
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$item"
            kotlin.jvm.internal.l.g(r1, r3)
            r1 = r2 & 17
            r2 = 16
            if (r1 != r2) goto L29
            boolean r1 = r12.j()
            if (r1 != 0) goto L24
            goto L29
        L24:
            r12.I()
            goto L1c8
        L29:
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            r2 = 2132019153(0x7f1407d1, float:1.9676633E38)
            java.util.List<com.apple.android.music.mediaapi.models.Ticket> r3 = r0.f62027a
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r0.f62033g
            oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r5 = r0.f62032f
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r0.f62028b
            if (r3 == 0) goto L151
            if (r6 == 0) goto L151
            r7 = -1019544514(0xffffffffc33afc3e, float:-186.98532)
            r12.P(r7)
            z0.E1 r7 = Rb.n.f17009d
            java.lang.Object r7 = r12.y(r7)
            bc.a r7 = (p036bc.a) r7
            long r7 = r7.f35641a0
            z0.E1 r9 = Rb.n.f17010e
            java.lang.Object r9 = r12.y(r9)
            bc.g r9 = (p036bc.g) r9
            g8.a r9 = r9.f35710n
            r10 = 2132018577(0x7f140591, float:1.9675465E38)
            java.lang.String r10 = O1.q.s(r12, r10)
            r13 = r7
            java.lang.String r7 = O1.q.s(r12, r2)
            r2 = 798414535(0x2f96d6c7, float:2.743745E-10)
            r12.P(r2)
            boolean r2 = r12.C(r3)
            z0.t0<java.lang.Boolean> r15 = r0.f62029c
            boolean r8 = r12.O(r15)
            r2 = r2 | r8
            N8.q r8 = r0.f62030d
            boolean r11 = r12.C(r8)
            r2 = r2 | r11
            oi.l<java.lang.String, kotlin.Unit> r11 = r0.f62031e
            boolean r16 = r12.O(r11)
            r2 = r2 | r16
            r24 = r2
            java.lang.Object r2 = r12.A()
            if (r24 != 0) goto L8a
            if (r2 != r1) goto L92
        L8a:
            com.apple.android.music.collection.mediaapi.fragment.s0 r2 = new com.apple.android.music.collection.mediaapi.fragment.s0
            r2.<init>(r3, r15, r8, r11)
            r12.t(r2)
        L92:
            oi.a r2 = (p308oi.a) r2
            r12.J()
            r3 = 798469316(0x2f97acc4, float:2.7589497E-10)
            r12.P(r3)
            boolean r3 = r12.O(r5)
            boolean r11 = r12.C(r4)
            r3 = r3 | r11
            boolean r11 = r12.C(r6)
            r3 = r3 | r11
            java.lang.Object r11 = r12.A()
            if (r3 != 0) goto Lb3
            if (r11 != r1) goto Lbb
        Lb3:
            k8.H r11 = new k8.H
            r11.<init>(r5, r4, r6)
            r12.t(r11)
        Lbb:
            oi.a r11 = (p308oi.a) r11
            r12.J()
            r3 = r13
            r13 = 1769472(0x1b0000, float:2.479558E-39)
            r14 = 1
            r6 = r10
            r10 = r2
            r2 = 0
            r21 = r8
            r8 = 2131231771(0x7f08041b, float:1.8079632E38)
            r5 = r9
            r9 = 2131231670(0x7f0803b6, float:1.8079428E38)
            r0 = r21
            Sb.a6.b(r2, r3, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.Object r2 = r15.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L14d
            r2 = 798480824(0x2f97d9b8, float:2.7621438E-10)
            r12.P(r2)
            boolean r2 = r12.O(r15)
            boolean r3 = r12.C(r0)
            r2 = r2 | r3
            java.lang.Object r3 = r12.A()
            if (r2 != 0) goto Lf8
            if (r3 != r1) goto L101
        Lf8:
            Xa.a r3 = new Xa.a
            r1 = 2
            r3.<init>(r15, r1, r0)
            r12.t(r3)
        L101:
            r2 = r3
            oi.a r2 = (p308oi.a) r2
            r12.J()
            r1 = 2
            r3 = 1
            r4 = 6
            w0.n4 r4 = p446w0.N2.f(r3, r12, r4, r1)
            k8.J r16 = new k8.J
            r1 = r23
            z0.t0<java.lang.Boolean> r5 = r1.f62029c
            java.util.List<com.apple.android.music.mediaapi.models.Ticket> r6 = r1.f62027a
            com.apple.android.music.concerts.l r7 = r1.f62034h
            oi.l<java.lang.String, kotlin.Unit> r1 = r1.f62031e
            r21 = r0
            r19 = r1
            r20 = r5
            r17 = r6
            r18 = r7
            r16.<init>(r17, r18, r19, r20, r21)
            r0 = r16
            r1 = -554873237(0xffffffffdeed4e6b, float:-8.549861E18)
            H0.h r18 = H0.i.c(r1, r3, r0, r12)
            r21 = 3072(0xc00, float:4.305E-42)
            r22 = 8186(0x1ffa, float:1.1471E-41)
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = 0
            r19 = r12
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r20 = 0
            p446w0.N2.a(r2, r3, r4, r5, r6, r7, r8, r10, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22)
            r12 = r19
        L14d:
            r12.J()
            goto L1b5
        L151:
            if (r6 == 0) goto L1ac
            r0 = -1014723518(0xffffffffc3848c42, float:-265.09576)
            r12.P(r0)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r12.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r7 = r0.f35641a0
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r0 = r12.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35710n
            java.lang.String r2 = O1.q.s(r12, r2)
            r3 = 798565699(0x2f992543, float:2.7857014E-10)
            r12.P(r3)
            boolean r3 = r12.O(r5)
            boolean r9 = r12.C(r4)
            r3 = r3 | r9
            boolean r9 = r12.C(r6)
            r3 = r3 | r9
            java.lang.Object r9 = r12.A()
            if (r3 != 0) goto L18d
            if (r9 != r1) goto L195
        L18d:
            com.apple.android.music.library3.librarypin.c r9 = new com.apple.android.music.library3.librarypin.c
            r9.<init>(r5, r4, r6)
            r12.t(r9)
        L195:
            oi.a r9 = (p308oi.a) r9
            r12.J()
            r3 = r7
            r7 = 2131231666(0x7f0803b2, float:1.807942E38)
            r10 = 24576(0x6000, float:3.4438E-41)
            r6 = r2
            r2 = 0
            r5 = r0
            r8 = r9
            r9 = r12
            Sb.a6.a(r2, r3, r5, r6, r7, r8, r9, r10)
            r12.J()
            goto L1b5
        L1ac:
            r0 = -1014080609(0xffffffffc38e5b9f, float:-284.7158)
            r12.P(r0)
            r12.J()
        L1b5:
            O0.i$a r0 = O0.i.a.f14365a
            z0.E1 r1 = Rb.n.f17008c
            java.lang.Object r1 = r12.y(r1)
            bc.l r1 = (p036bc.l) r1
            float r1 = r1.f35823h
            O0.i r0 = S.C2062f1.f(r0, r1)
            E1.M.c(r0, r12)
        L1c8:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
