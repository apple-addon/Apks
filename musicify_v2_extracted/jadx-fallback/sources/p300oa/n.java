package p300oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n extends Zb.f {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.RadioScheduleLockupFactory$Lockup$2$1", f = "RadioScheduleLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f67185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f67186b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p300oa.n f67187c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f67188d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ N8.d f67189e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f67190f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f67191g;

        public a(java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, p300oa.n r3, int r4, N8.d r5, java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation<? super oa.n.a> r8) {
                r0 = this;
                r0.f67185a = r1
                r0.f67186b = r2
                r0.f67187c = r3
                r0.f67188d = r4
                r0.f67189e = r5
                r0.f67190f = r6
                r0.f67191g = r7
                r1 = 2
                r0.<init>(r1, r8)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
                r9 = this;
                oa.n$a r0 = new oa.n$a
                java.lang.String r6 = r9.f67190f
                java.lang.String r7 = r9.f67191g
                java.lang.String r1 = r9.f67185a
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r9.f67186b
                oa.n r3 = r9.f67187c
                int r4 = r9.f67188d
                N8.d r5 = r9.f67189e
                r8 = r11
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                oa.n$a r0 = (oa.n.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r15)
                com.apple.android.music.mediaapi.models.MediaEntity r15 = r14.f67186b
                java.lang.String r0 = r15.getId()
                oa.n r1 = r14.f67187c
                r1.getClass()
                java.lang.String r2 = Zb.f.c(r15)
                int r3 = r15.getContentType()
                java.lang.String r4 = r15.getKind()
                java.lang.String r5 = r15.getTitle()
                java.lang.String r11 = r14.f67190f
                java.lang.String r12 = r14.f67191g
                int r1 = r14.f67188d
                java.lang.String r6 = r14.f67185a
                r8 = 0
                r9 = 0
                N8.d r10 = r14.f67189e
                r13 = 512(0x200, float:7.17E-43)
                r7 = r6
                Rb.I.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    @Override // Zb.f, Zb.g
    public final void a(O0.i r35, int r36, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r37, W8.d r38, boolean r39, java.lang.String r40, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r41, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r42, boolean r43, p506z0.InterfaceC6988n r44, int r45) {
            r34 = this;
            r5 = r34
            r4 = r36
            r0 = r37
            r2 = r41
            r6 = r42
            r15 = r44
            java.lang.String r1 = "modifier"
            r7 = r35
            kotlin.jvm.internal.l.g(r7, r1)
            java.lang.String r1 = "entities"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "gridType"
            r3 = r38
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "onClicked"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "onLongClicked"
            kotlin.jvm.internal.l.g(r6, r1)
            r1 = 480871525(0x1ca98465, float:1.1217705E-21)
            r15.P(r1)
            java.lang.Object r1 = r0.get(r4)
            r14 = r1
            com.apple.android.music.mediaapi.models.MediaEntity r14 = (com.apple.android.music.mediaapi.models.MediaEntity) r14
            z0.E1 r1 = p312p1.C5675o0.l
            java.lang.Object r1 = r15.y(r1)
            d1.a r1 = (p069d1.a) r1
            java.lang.String r3 = r14.getType()
            java.lang.String r8 = r14.getArtworkBGColor()
            r16 = 0
            if (r8 == 0) goto L5a
            int r8 = com.apple.android.music.utils.F.o(r8)
            long r8 = F3.m.c(r8)
            V0.y r10 = new V0.y
            r10.<init>(r8)
            r17 = r10
            goto L5c
        L5a:
            r17 = r16
        L5c:
            r8 = -148006340(0xfffffffff72d9a3c, float:-3.5210766E33)
            r15.P(r8)
            java.lang.Object r8 = r15.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != r9) goto L6e
            Q.l r8 = H4.b.b(r15)
        L6e:
            Q.k r8 = (Q.k) r8
            r15.J()
            r10 = -148012462(0xfffffffff72d8252, float:-3.519182E33)
            r15.P(r10)
            boolean r10 = r15.C(r1)
            r11 = 29360128(0x1c00000, float:7.052966E-38)
            r11 = r45 & r11
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            r11 = r11 ^ r18
            r12 = 8388608(0x800000, float:1.1754944E-38)
            r19 = 0
            r20 = 1
            if (r11 <= r12) goto L93
            boolean r13 = r15.O(r6)
            if (r13 != 0) goto L97
        L93:
            r13 = r45 & r18
            if (r13 != r12) goto L9a
        L97:
            r13 = r20
            goto L9c
        L9a:
            r13 = r19
        L9c:
            r10 = r10 | r13
            r13 = r45 & 112(0x70, float:1.57E-43)
            r13 = r13 ^ 48
            r38 = r10
            r10 = 32
            if (r13 <= r10) goto Lad
            boolean r21 = r15.e(r4)
            if (r21 != 0) goto Lb1
        Lad:
            r12 = r45 & 48
            if (r12 != r10) goto Lb4
        Lb1:
            r12 = r20
            goto Lb6
        Lb4:
            r12 = r19
        Lb6:
            r12 = r38 | r12
            boolean r21 = r15.C(r0)
            r12 = r12 | r21
            java.lang.Object r10 = r15.A()
            if (r12 != 0) goto Lc6
            if (r10 != r9) goto Lce
        Lc6:
            oa.k r10 = new oa.k
            r10.<init>(r1, r6, r4, r0)
            r15.t(r10)
        Lce:
            oi.a r10 = (p308oi.a) r10
            r15.J()
            r1 = -148018603(0xfffffffff72d6a55, float:-3.5172814E33)
            r15.P(r1)
            boolean r1 = r15.O(r3)
            r12 = 3670016(0x380000, float:5.142788E-39)
            r12 = r45 & r12
            r21 = 1572864(0x180000, float:2.204052E-39)
            r12 = r12 ^ r21
            r22 = r1
            r1 = 1048576(0x100000, float:1.469368E-39)
            if (r12 <= r1) goto Lf1
            boolean r12 = r15.O(r2)
            if (r12 != 0) goto Lf5
        Lf1:
            r12 = r45 & r21
            if (r12 != r1) goto Lf8
        Lf5:
            r1 = r20
            goto Lfa
        Lf8:
            r1 = r19
        Lfa:
            r1 = r22 | r1
            r12 = 32
            if (r13 <= r12) goto L10a
            boolean r21 = r15.e(r4)
            if (r21 != 0) goto L107
            goto L10a
        L107:
            r38 = r1
            goto L110
        L10a:
            r38 = r1
            r1 = r45 & 48
            if (r1 != r12) goto L113
        L110:
            r1 = r20
            goto L115
        L113:
            r1 = r19
        L115:
            r1 = r38 | r1
            boolean r21 = r15.C(r0)
            r1 = r1 | r21
            r21 = 1879048192(0x70000000, float:1.5845633E29)
            r22 = r45 & r21
            r23 = 805306368(0x30000000, float:4.656613E-10)
            r38 = r10
            r10 = r22 ^ r23
            r22 = r13
            r13 = 536870912(0x20000000, float:1.0842022E-19)
            if (r10 <= r13) goto L133
            boolean r24 = r15.O(r5)
            if (r24 != 0) goto L137
        L133:
            r12 = r45 & r23
            if (r12 != r13) goto L13a
        L137:
            r12 = r20
            goto L13c
        L13a:
            r12 = r19
        L13c:
            r1 = r1 | r12
            java.lang.Object r12 = r15.A()
            if (r1 != 0) goto L149
            if (r12 != r9) goto L146
            goto L149
        L146:
            r1 = r4
            r4 = r0
            goto L157
        L149:
            oa.l r0 = new oa.l
            r1 = r3
            r3 = r4
            r4 = r37
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = r3
            r15.t(r0)
            r12 = r0
        L157:
            oi.a r12 = (p308oi.a) r12
            r15.J()
            r0 = r9
            r9 = 0
            r2 = r10
            r10 = 0
            r3 = r13
            r13 = 444(0x1bc, float:6.22E-43)
            r25 = r2
            r2 = r11
            r5 = r22
            r3 = 8388608(0x800000, float:1.1754944E-38)
            r11 = r38
            O0.i r26 = K.U.d(r7, r8, r9, r10, r11, r12, r13)
            boolean r7 = r14 instanceof com.apple.android.music.mediaapi.models.StationEvent
            if (r7 == 0) goto L178
            r7 = r14
            com.apple.android.music.mediaapi.models.StationEvent r7 = (com.apple.android.music.mediaapi.models.StationEvent) r7
            goto L17a
        L178:
            r7 = r16
        L17a:
            com.apple.android.music.mediaapi.models.internals.Attributes r8 = r14.getAttributes()
            if (r8 == 0) goto L18b
            java.lang.String r8 = r8.getStartTime()
            if (r8 == 0) goto L18b
            java.time.Instant r8 = java.time.Instant.parse(r8)     // Catch: java.lang.Exception -> L18b
            goto L18d
        L18b:
            r8 = r16
        L18d:
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r14.getAttributes()
            if (r9 == 0) goto L19e
            java.lang.String r9 = r9.getEndTime()
            if (r9 == 0) goto L19e
            java.time.Instant r9 = java.time.Instant.parse(r9)     // Catch: java.lang.Exception -> L19e
            goto L1a0
        L19e:
            r9 = r16
        L1a0:
            java.time.Instant r10 = java.time.Instant.now()
            if (r7 == 0) goto L1ab
            java.util.Date r11 = r7.getStartTime()
            goto L1ad
        L1ab:
            r11 = r16
        L1ad:
            if (r7 == 0) goto L1b4
            java.util.Date r7 = r7.getEndTime()
            goto L1b6
        L1b4:
            r7 = r16
        L1b6:
            if (r8 == 0) goto L1cd
            if (r9 == 0) goto L1cd
            if (r11 == 0) goto L1cd
            if (r7 == 0) goto L1cd
            boolean r8 = r10.isBefore(r8)
            if (r8 != 0) goto L1cd
            boolean r8 = r10.isBefore(r9)
            if (r8 == 0) goto L1cd
            r13 = r20
            goto L1cf
        L1cd:
            r13 = r19
        L1cf:
            if (r11 == 0) goto L1e7
            if (r7 == 0) goto L1e7
            java.util.Locale r8 = java.util.Locale.US
            java.util.Locale r9 = java.util.Locale.getDefault()
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            r9 = 16384(0x4000, float:2.2959E-41)
            int[] r9 = new int[]{r9}
            java.lang.String r16 = com.apple.android.music.utils.L0.d(r11, r7, r8, r9)
        L1e7:
            r12 = r16
            java.lang.String r7 = r14.getSubtitle()
            z0.E1 r8 = Rb.n.f17008c
            java.lang.Object r8 = r15.y(r8)
            bc.l r8 = (p036bc.l) r8
            float r8 = r8.f35817b
            r29 = 0
            r30 = 0
            r28 = 0
            r31 = 14
            r27 = r8
            O0.i r8 = S.O0.j(r26, r27, r28, r29, r30, r31)
            java.lang.String r9 = r14.getTitle()
            java.lang.String r10 = r14.getImageUrl()
            r11 = r10
            int r10 = com.apple.android.music.utils.C4170q0.c(r14)
            r16 = r14
            boolean r14 = r16.isExplicit()
            r35 = r7
            r7 = -147957510(0xfffffffff72e58fa, float:-3.5361887E33)
            r15.P(r7)
            if (r2 <= r3) goto L228
            boolean r2 = r15.O(r6)
            if (r2 != 0) goto L22c
        L228:
            r2 = r45 & r18
            if (r2 != r3) goto L231
        L22c:
            r3 = r20
        L22e:
            r2 = 32
            goto L234
        L231:
            r3 = r19
            goto L22e
        L234:
            if (r5 <= r2) goto L23c
            boolean r7 = r15.e(r1)
            if (r7 != 0) goto L240
        L23c:
            r7 = r45 & 48
            if (r7 != r2) goto L243
        L240:
            r7 = r20
            goto L245
        L243:
            r7 = r19
        L245:
            r3 = r3 | r7
            boolean r7 = r15.C(r4)
            r3 = r3 | r7
            java.lang.Object r7 = r15.A()
            if (r3 != 0) goto L253
            if (r7 != r0) goto L25b
        L253:
            oa.m r7 = new oa.m
            r7.<init>(r1, r4, r6)
            r15.t(r7)
        L25b:
            oi.a r7 = (p308oi.a) r7
            r15.J()
            int r3 = r45 << 15
            r3 = r3 & r21
            r4 = r11
            r11 = r7
            r7 = 0
            r6 = r0
            r0 = r8
            r8 = 0
            r18 = r16
            r16 = r3
            r3 = 0
            r21 = r6
            r6 = 0
            r22 = r5
            r5 = r17
            r17 = 0
            r24 = r18
            r18 = 456(0x1c8, float:6.39E-43)
            r2 = r35
            r1 = r9
            r32 = r21
            r33 = r22
            r9 = r39
            Vb.D.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r7 = r2
            r6 = r12
            z0.E1 r0 = Rb.n.f17014i
            java.lang.Object r0 = r15.y(r0)
            N8.q r0 = (N8.q) r0
            N8.d r5 = r0.getMetricImpressionLogger()
            java.lang.String r9 = r24.getId()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r36)
            r0 = -147949907(0xfffffffff72e76ad, float:-3.5385417E33)
            r15.P(r0)
            r0 = 458752(0x70000, float:6.42848E-40)
            r0 = r45 & r0
            r1 = 196608(0x30000, float:2.75506E-40)
            r0 = r0 ^ r1
            r2 = 131072(0x20000, float:1.83671E-40)
            if (r0 <= r2) goto L2b8
            r0 = r40
            boolean r3 = r15.O(r0)
            if (r3 != 0) goto L2be
            goto L2ba
        L2b8:
            r0 = r40
        L2ba:
            r1 = r45 & r1
            if (r1 != r2) goto L2c3
        L2be:
            r1 = r20
        L2c0:
            r2 = r24
            goto L2c6
        L2c3:
            r1 = r19
            goto L2c0
        L2c6:
            boolean r3 = r15.C(r2)
            r1 = r1 | r3
            r3 = r25
            r4 = 536870912(0x20000000, float:1.0842022E-19)
            if (r3 <= r4) goto L2da
            r3 = r34
            boolean r8 = r15.O(r3)
            if (r8 != 0) goto L2e0
            goto L2dc
        L2da:
            r3 = r34
        L2dc:
            r8 = r45 & r23
            if (r8 != r4) goto L2e3
        L2e0:
            r4 = r20
            goto L2e5
        L2e3:
            r4 = r19
        L2e5:
            r1 = r1 | r4
            r4 = r33
            r12 = 32
            if (r4 <= r12) goto L2f5
            r4 = r36
            boolean r8 = r15.e(r4)
            if (r8 != 0) goto L2fb
            goto L2f7
        L2f5:
            r4 = r36
        L2f7:
            r8 = r45 & 48
            if (r8 != r12) goto L2fd
        L2fb:
            r19 = r20
        L2fd:
            r1 = r1 | r19
            boolean r8 = r15.C(r5)
            r1 = r1 | r8
            boolean r8 = r15.O(r6)
            r1 = r1 | r8
            boolean r8 = r15.O(r7)
            r1 = r1 | r8
            java.lang.Object r8 = r15.A()
            if (r1 != 0) goto L318
            r1 = r32
            if (r8 != r1) goto L324
        L318:
            oa.n$a r0 = new oa.n$a
            r8 = 0
            r1 = r40
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r15.t(r0)
            r8 = r0
        L324:
            oi.p r8 = (p308oi.p) r8
            r15.J()
            p506z0.V.f(r9, r10, r8, r15)
            r15.J()
            return
    }
}
