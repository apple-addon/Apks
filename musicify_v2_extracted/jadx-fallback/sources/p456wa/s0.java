package p456wa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class s0 implements Zb.g {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayLockupFactory$Lockup$6", f = "ReplayLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f82162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f82163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.B f82164c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f82165d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f82166e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ N8.d f82167f;

        public a(com.apple.android.music.mediaapi.models.MediaEntity r1, java.lang.String r2, kotlin.jvm.internal.B r3, int r4, java.lang.String r5, N8.d r6, kotlin.coroutines.Continuation<? super wa.s0.a> r7) {
                r0 = this;
                r0.f82162a = r1
                r0.f82163b = r2
                r0.f82164c = r3
                r0.f82165d = r4
                r0.f82166e = r5
                r0.f82167f = r6
                r1 = 2
                r0.<init>(r1, r7)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
                r8 = this;
                wa.s0$a r0 = new wa.s0$a
                java.lang.String r5 = r8.f82166e
                N8.d r6 = r8.f82167f
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r8.f82162a
                java.lang.String r2 = r8.f82163b
                kotlin.jvm.internal.B r3 = r8.f82164c
                int r4 = r8.f82165d
                r7 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                wa.s0$a r0 = (wa.s0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r15)
                com.apple.android.music.mediaapi.models.MediaEntity r15 = r14.f82162a
                java.lang.String r0 = r15.getId()
                com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.ARTIST_PERIOD_SUMMARIES
                java.lang.String r1 = r1.getType()
                java.lang.String r2 = r14.f82163b
                boolean r1 = r2.equals(r1)
                if (r1 != 0) goto L39
                com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.MUSIC_SUMMARIES_MILESTONES
                java.lang.String r1 = r1.getType()
                boolean r1 = r2.equals(r1)
                if (r1 == 0) goto L26
                goto L39
            L26:
                com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.PLAYLISTS
                java.lang.String r1 = r1.getType()
                boolean r1 = r2.equals(r1)
                if (r1 == 0) goto L36
                java.lang.String r1 = "SuperHero"
            L34:
                r2 = r1
                goto L3c
            L36:
                java.lang.String r1 = "ShelfItem"
                goto L34
            L39:
                java.lang.String r1 = "PosterItem"
                goto L34
            L3c:
                int r3 = r15.getContentType()
                java.lang.String r4 = r15.getKind()
                java.lang.String r5 = r15.getTitle()
                kotlin.jvm.internal.B r15 = r14.f82164c
                boolean r8 = r15.f62965a
                r11 = 0
                r12 = 0
                int r1 = r14.f82165d
                java.lang.String r6 = r14.f82166e
                r7 = 0
                r9 = 0
                N8.d r10 = r14.f82167f
                r13 = 6784(0x1a80, float:9.506E-42)
                Rb.I.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f82168a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f82169b = null;

        static {
                W8.d[] r0 = W8.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                W8.d r2 = W8.d.Swiping     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                W8.d r3 = W8.d.Stacked     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                wa.s0.b.f82168a = r0
                Sb.P1[] r0 = Sb.P1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Sb.P1 r3 = Sb.P1.Start     // Catch: java.lang.NoSuchFieldError -> L2a
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2a
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L2a
            L2a:
                Sb.P1 r1 = Sb.P1.Pause     // Catch: java.lang.NoSuchFieldError -> L32
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L32
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L32
            L32:
                wa.s0.b.f82169b = r0
                return
        }
    }

    @Override // Zb.g
    public final void a(O0.i r32, int r33, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r34, W8.d r35, boolean r36, java.lang.String r37, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r38, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r39, boolean r40, p506z0.InterfaceC6988n r41, int r42) {
            r31 = this;
            r4 = r33
            r0 = r34
            r6 = r37
            r7 = r38
            r2 = r39
            r14 = r41
            r8 = 10
            r9 = 1
            java.lang.String r1 = "modifier"
            r3 = r32
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "entities"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "gridType"
            r10 = r35
            kotlin.jvm.internal.l.g(r10, r1)
            java.lang.String r1 = "onClicked"
            kotlin.jvm.internal.l.g(r7, r1)
            java.lang.String r1 = "onLongClicked"
            kotlin.jvm.internal.l.g(r2, r1)
            r1 = 1370221908(0x51abed54, float:9.230264E10)
            r14.P(r1)
            java.lang.Object r1 = r0.get(r4)
            r11 = r1
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            java.lang.String r12 = r11.getType()
            boolean r1 = r11 instanceof com.apple.android.music.mediaapi.models.MusicSummaries
            if (r1 == 0) goto L7f
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L4c:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L5e
            java.lang.Object r3 = r0.next()
            boolean r5 = r3 instanceof com.apple.android.music.mediaapi.models.MusicSummaries
            if (r5 == 0) goto L4c
            r1.add(r3)
            goto L4c
        L5e:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r3 = p042bi.p.A(r1, r8)
            r0.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
        L6b:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L7f
            java.lang.Object r3 = r1.next()
            com.apple.android.music.mediaapi.models.MusicSummaries r3 = (com.apple.android.music.mediaapi.models.MusicSummaries) r3
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.unwrapEntity()
            r0.add(r3)
            goto L6b
        L7f:
            java.lang.Object r1 = r0.get(r4)
            r13 = r1
            com.apple.android.music.mediaapi.models.MediaEntity r13 = (com.apple.android.music.mediaapi.models.MediaEntity) r13
            z0.E1 r1 = p312p1.C5675o0.l
            java.lang.Object r1 = r14.y(r1)
            d1.a r1 = (p069d1.a) r1
            O0.i$a r15 = O0.i.a.f14365a
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r13.getAttributes()
            r22 = 0
            if (r3 == 0) goto L9d
            java.lang.String r3 = r3.getStatus()
            goto L9f
        L9d:
            r3 = r22
        L9f:
            com.apple.android.music.mediaapi.models.MilestoneStatus r23 = com.apple.android.music.mediaapi.models.MilestoneStatus.IN_PROGRESS
            java.lang.String r5 = r23.getKey()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r5)
            r18 = r3 ^ 1
            r3 = -660116183(0xffffffffd8a76d29, float:-1.4726982E15)
            r14.P(r3)
            boolean r3 = r11 instanceof com.apple.android.music.mediaapi.models.MusicSummariesMilestones
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            r24 = 29360128(0x1c00000, float:7.052966E-38)
            r8 = 8388608(0x800000, float:1.1754944E-38)
            r25 = 12582912(0xc00000, float:1.7632415E-38)
            r26 = 0
            if (r3 == 0) goto Lc5
            r1 = r0
            r8 = r5
            r19 = r22
            goto L124
        Lc5:
            r3 = -660112361(0xffffffffd8a77c17, float:-1.4732112E15)
            r14.P(r3)
            boolean r3 = r14.C(r1)
            r16 = r42 & r24
            r9 = r16 ^ r25
            if (r9 <= r8) goto Ldb
            boolean r9 = r14.O(r2)
            if (r9 != 0) goto Ldf
        Ldb:
            r9 = r42 & r25
            if (r9 != r8) goto Le1
        Ldf:
            r9 = 1
            goto Le3
        Le1:
            r9 = r26
        Le3:
            r3 = r3 | r9
            r9 = r42 & 112(0x70, float:1.57E-43)
            r9 = r9 ^ 48
            r8 = 32
            if (r9 <= r8) goto Lf2
            boolean r9 = r14.e(r4)
            if (r9 != 0) goto Lf6
        Lf2:
            r9 = r42 & 48
            if (r9 != r8) goto Lf8
        Lf6:
            r8 = 1
            goto Lfa
        Lf8:
            r8 = r26
        Lfa:
            r3 = r3 | r8
            boolean r8 = r14.C(r0)
            r3 = r3 | r8
            java.lang.Object r8 = r14.A()
            if (r3 != 0) goto L108
            if (r8 != r5) goto L10a
        L108:
            r4 = r0
            goto L10e
        L10a:
            r1 = r0
            r0 = r8
            r8 = r5
            goto L11d
        L10e:
            com.apple.android.music.profiles.g0 r0 = new com.apple.android.music.profiles.g0
            r3 = r5
            r5 = 1
            r8 = r3
            r3 = r33
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = r4
            r4 = r3
            r14.t(r0)
        L11d:
            oi.a r0 = (p308oi.a) r0
            r14.J()
            r19 = r0
        L124:
            r0 = -660104480(0xffffffffd8a79ae0, float:-1.474269E15)
            java.lang.Object r0 = A.b.c(r14, r0)
            if (r0 != r8) goto L131
            Q.l r0 = H4.b.b(r14)
        L131:
            r16 = r0
            Q.k r16 = (Q.k) r16
            r14.J()
            r0 = -660123422(0xffffffffd8a750e2, float:-1.4717266E15)
            r14.P(r0)
            boolean r0 = r14.O(r12)
            r3 = 3670016(0x380000, float:5.142788E-39)
            r3 = r42 & r3
            r5 = 1572864(0x180000, float:2.204052E-39)
            r3 = r3 ^ r5
            r9 = 1048576(0x100000, float:1.469368E-39)
            if (r3 <= r9) goto L153
            boolean r3 = r14.O(r7)
            if (r3 != 0) goto L157
        L153:
            r3 = r42 & r5
            if (r3 != r9) goto L159
        L157:
            r3 = 1
            goto L15b
        L159:
            r3 = r26
        L15b:
            r0 = r0 | r3
            r3 = r42 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r5 = 32
            if (r3 <= r5) goto L16a
            boolean r9 = r14.e(r4)
            if (r9 != 0) goto L16e
        L16a:
            r9 = r42 & 48
            if (r9 != r5) goto L170
        L16e:
            r5 = 1
            goto L172
        L170:
            r5 = r26
        L172:
            r0 = r0 | r5
            boolean r5 = r14.C(r1)
            r0 = r0 | r5
            java.lang.Object r5 = r14.A()
            if (r0 != 0) goto L180
            if (r5 != r8) goto L188
        L180:
            wa.o0 r5 = new wa.o0
            r5.<init>(r12, r7, r4, r1)
            r14.t(r5)
        L188:
            r20 = r5
            oi.a r20 = (p308oi.a) r20
            r14.J()
            r21 = 440(0x1b8, float:6.17E-43)
            r17 = 0
            O0.i r7 = K.U.d(r15, r16, r17, r18, r19, r20, r21)
            java.lang.String r0 = r13.getArtworkBGColor()
            if (r0 == 0) goto L1ac
            int r0 = com.apple.android.music.utils.F.o(r0)
            long r9 = F3.m.c(r0)
            V0.y r0 = new V0.y
            r0.<init>(r9)
            r15 = r0
            goto L1ae
        L1ac:
            r15 = r22
        L1ae:
            kotlin.jvm.internal.B r0 = new kotlin.jvm.internal.B
            r0.<init>()
            com.apple.android.music.mediaapi.models.Type r5 = com.apple.android.music.mediaapi.models.Type.SONG_PERIOD_SUMMARIES
            java.lang.String r5 = r5.getType()
            boolean r5 = kotlin.jvm.internal.l.c(r12, r5)
            if (r5 != 0) goto L1cb
            com.apple.android.music.mediaapi.models.Type r5 = com.apple.android.music.mediaapi.models.Type.MONTHLY_SONG_PERIOD_SUMMARIES
            java.lang.String r5 = r5.getType()
            boolean r5 = kotlin.jvm.internal.l.c(r12, r5)
            if (r5 == 0) goto L1d3
        L1cb:
            r31 = r0
            r30 = r11
            r0 = r12
            r5 = r13
            goto L930
        L1d3:
            com.apple.android.music.mediaapi.models.Type r5 = com.apple.android.music.mediaapi.models.Type.ARTIST_PERIOD_SUMMARIES
            java.lang.String r5 = r5.getType()
            boolean r5 = kotlin.jvm.internal.l.c(r12, r5)
            r9 = 2131886099(0x7f120013, float:1.9406767E38)
            r10 = 2
            if (r5 == 0) goto L304
            r1 = 1013559251(0x3c69afd3, float:0.014263111)
            r14.P(r1)
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r11.getAttributes()
            if (r1 == 0) goto L1f4
            java.lang.Integer r1 = r1.getListenTimeInMinutes()
            goto L1f6
        L1f4:
            r1 = r22
        L1f6:
            r2 = -660041371(0xffffffffd8a89165, float:-1.4827393E15)
            r14.P(r2)
            if (r1 != 0) goto L201
            r9 = r22
            goto L212
        L201:
            int r1 = r1.intValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r1 = O1.q.q(r9, r1, r2, r14)
            r9 = r1
        L212:
            r14.J()
            int[] r1 = wa.s0.b.f82168a
            int r2 = r35.ordinal()
            r1 = r1[r2]
            r2 = 1
            if (r1 == r2) goto L270
            if (r1 != r10) goto L261
            r1 = -659981899(0xffffffffd8a979b5, float:-1.4907215E15)
            r14.P(r1)
            java.lang.String r8 = r13.getTitle()
            int r1 = r4 + 1
            java.lang.Integer r10 = java.lang.Integer.valueOf(r1)
            r1 = r11
            java.lang.String r11 = r13.getImageUrl()
            a0.g r14 = p003a0.h.f28635a
            boolean r17 = r13.isFavorite()
            int r18 = com.apple.android.music.utils.C4170q0.c(r13)
            r19 = 0
            r21 = 805306368(0x30000000, float:4.656613E-10)
            r2 = r13
            r13 = 0
            r3 = r12
            r12 = r15
            r15 = 0
            r16 = 0
            r22 = 0
            r23 = 4416(0x1140, float:6.188E-42)
            r20 = r41
            r5 = r1
            r1 = r2
            r2 = r3
            Vb.L.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r14 = r20
            r14.J()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L2f8
        L261:
            r0 = -660035077(0xffffffffd8a8a9fb, float:-1.4835841E15)
            r14.P(r0)
            r14.J()
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L270:
            r5 = r11
            r2 = r12
            r1 = r13
            r3 = 1013781583(0x3c6d144f, float:0.014470174)
            r14.P(r3)
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r1.getAttributes()
            if (r3 == 0) goto L284
            com.apple.android.music.mediaapi.models.internals.Artwork r3 = r3.getHero()
            goto L286
        L284:
            r3 = r22
        L286:
            if (r3 == 0) goto L28c
            java.lang.String r22 = r3.getUrl()
        L28c:
            if (r22 == 0) goto L29a
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r3 = r3.getUrl()
            j7.a r10 = p199j7.a.FLIP_BLUR_HERO
            r8.<init>(r3, r10)
            goto L2a5
        L29a:
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r3 = r1.getImageUrl()
            j7.a r10 = p199j7.a.FLIP_BLUR_NON_HERO
            r8.<init>(r3, r10)
        L2a5:
            java.lang.Object r3 = r8.component1()
            r12 = r3
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r3 = r8.component2()
            r18 = r3
            j7.a r18 = (p199j7.a) r18
            java.lang.String r8 = r1.getTitle()
            r3 = 1
            int r3 = r3 + r4
            r10 = -660009154(0xffffffffd8a90f3e, float:-1.4870634E15)
            r14.P(r10)
            if (r12 == 0) goto L2c7
            if (r15 == 0) goto L2c7
            long r10 = r15.f23313a
            goto L2ce
        L2c7:
            r10 = 2131099694(0x7f06002e, float:1.7811748E38)
            long r10 = p411u1.a.a(r14, r10)
        L2ce:
            r14.J()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            V0.y r13 = new V0.y
            r13.<init>(r10)
            H0.h r19 = p456wa.C6672d.f82053a
            r17 = 0
            r21 = 918552576(0x36c00000, float:5.722046E-6)
            r10 = 0
            r14 = 1
            r15 = 2131232646(0x7f080786, float:1.8081407E38)
            r16 = 1
            r22 = 384(0x180, float:5.38E-43)
            r23 = 1032(0x408, float:1.446E-42)
            r20 = r41
            r11 = r3
            Vb.C2571e0.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r14 = r20
            r14.J()
            kotlin.Unit r3 = kotlin.Unit.f62964a
        L2f8:
            r14.J()
            r31 = r0
            r29 = r2
        L2ff:
            r30 = r5
            r5 = r1
            goto La20
        L304:
            r5 = r12
            r12 = r7
            r7 = r5
            r5 = r11
            r11 = r13
            com.apple.android.music.mediaapi.models.Type r13 = com.apple.android.music.mediaapi.models.Type.ALBUM_PERIOD_SUMMARIES
            java.lang.String r9 = r13.getType()
            boolean r9 = kotlin.jvm.internal.l.c(r7, r9)
            if (r9 != 0) goto L32d
            com.apple.android.music.mediaapi.models.Type r9 = com.apple.android.music.mediaapi.models.Type.PLAYLIST_PERIOD_SUMMARIES
            java.lang.String r9 = r9.getType()
            boolean r9 = kotlin.jvm.internal.l.c(r7, r9)
            if (r9 != 0) goto L32d
            com.apple.android.music.mediaapi.models.Type r9 = com.apple.android.music.mediaapi.models.Type.STATION_PERIOD_SUMMARIES
            java.lang.String r9 = r9.getType()
            boolean r9 = kotlin.jvm.internal.l.c(r7, r9)
            if (r9 == 0) goto L336
        L32d:
            r31 = r0
            r30 = r5
            r0 = r7
            r5 = r11
            r7 = r12
            goto L80c
        L336:
            com.apple.android.music.mediaapi.models.Type r9 = com.apple.android.music.mediaapi.models.Type.MUSIC_SUMMARIES_MILESTONES
            java.lang.String r9 = r9.getType()
            boolean r9 = kotlin.jvm.internal.l.c(r7, r9)
            if (r9 == 0) goto L57f
            r1 = 1018902039(0x3cbb3617, float:0.02285294)
            r14.P(r1)
            boolean r1 = B3.h.m(r14)
            if (r1 == 0) goto L362
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r11.getAttributes()
            if (r1 == 0) goto L35f
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = r1.getArtwork()
            if (r1 == 0) goto L35f
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = r1.getDarkFlavor()
            goto L372
        L35f:
            r1 = r22
            goto L372
        L362:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r11.getAttributes()
            if (r1 == 0) goto L35f
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = r1.getArtwork()
            if (r1 == 0) goto L35f
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = r1.getLightFlavor()
        L372:
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r11.getAttributes()
            if (r2 == 0) goto L387
            java.lang.String r2 = r2.getDateReached()
            if (r2 == 0) goto L387
            java.time.LocalDate r2 = com.apple.android.music.utils.C4153i.h(r2)
            java.lang.String r2 = com.apple.android.music.utils.C4153i.m(r2)
            goto L389
        L387:
            r2 = r22
        L389:
            int[] r3 = wa.s0.b.f82168a
            int r9 = r35.ordinal()
            r3 = r3[r9]
            r9 = 2132019350(0x7f140896, float:1.9677032E38)
            r13 = 1
            if (r3 == r13) goto L468
            if (r3 != r10) goto L459
            r3 = 1021170929(0x3cddd4f1, float:0.027079077)
            r14.P(r3)
            r3 = -659794318(0xffffffffd8ac5672, float:-1.5158982E15)
            r14.P(r3)
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r11.getAttributes()
            if (r3 == 0) goto L3b0
            java.lang.String r3 = r3.getKind()
            goto L3b2
        L3b0:
            r3 = r22
        L3b2:
            com.apple.android.music.mediaapi.models.MilestoneType r8 = com.apple.android.music.mediaapi.models.MilestoneType.SONG
            java.lang.String r8 = r8.getKey()
            boolean r8 = kotlin.jvm.internal.l.c(r3, r8)
            if (r8 == 0) goto L3c9
            r3 = -1710934437(0xffffffff9a05365b, float:-2.7547663E-23)
            r8 = 2132019892(0x7f140ab4, float:1.9678132E38)
            java.lang.String r3 = C3.C0993k.b(r14, r3, r8, r14)
            goto L402
        L3c9:
            com.apple.android.music.mediaapi.models.MilestoneType r8 = com.apple.android.music.mediaapi.models.MilestoneType.ARTIST
            java.lang.String r8 = r8.getKey()
            boolean r8 = kotlin.jvm.internal.l.c(r3, r8)
            if (r8 == 0) goto L3e0
            r3 = -1710931363(0xffffffff9a05425d, float:-2.7557363E-23)
            r8 = 2132017679(0x7f14020f, float:1.9673643E38)
            java.lang.String r3 = C3.C0993k.b(r14, r3, r8, r14)
            goto L402
        L3e0:
            com.apple.android.music.mediaapi.models.MilestoneType r8 = com.apple.android.music.mediaapi.models.MilestoneType.LISTEN_TIME
            java.lang.String r8 = r8.getKey()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r8)
            if (r3 == 0) goto L3f7
            r3 = -1710928067(0xffffffff9a054f3d, float:-2.7567764E-23)
            r8 = 2132018916(0x7f1406e4, float:1.9676152E38)
            java.lang.String r3 = C3.C0993k.b(r14, r3, r8, r14)
            goto L402
        L3f7:
            r3 = -1499086171(0xffffffffa6a5c2a5, float:-1.1501933E-15)
            r14.P(r3)
            r14.J()
            r3 = r22
        L402:
            r14.J()
            r8 = -659778232(0xffffffffd8ac9548, float:-1.5180573E15)
            r14.P(r8)
            com.apple.android.music.mediaapi.models.internals.Attributes r8 = r11.getAttributes()
            if (r8 == 0) goto L416
            java.lang.String r8 = r8.getStatus()
            goto L418
        L416:
            r8 = r22
        L418:
            java.lang.String r10 = r23.getKey()
            boolean r8 = kotlin.jvm.internal.l.c(r8, r10)
            if (r8 == 0) goto L426
            java.lang.String r2 = O1.q.s(r14, r9)
        L426:
            r8 = r2
            r14.J()
            if (r1 == 0) goto L430
            java.lang.String r22 = r1.getUrl()
        L430:
            r10 = r22
            int r14 = com.apple.android.music.utils.C4170q0.c(r11)
            r19 = 0
            r21 = 196608(0x30000, float:2.75506E-40)
            r2 = r7
            r7 = r12
            r12 = 0
            r13 = 0
            r1 = r11
            r11 = r15
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r22 = 8000(0x1f40, float:1.121E-41)
            r20 = r41
            r9 = r3
            r3 = r2
            Vb.C2564b.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r14 = r20
            r14.J()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            goto L576
        L459:
            r0 = -659852530(0xffffffffd8ab730e, float:-1.5080852E15)
            r14.P(r0)
            r14.J()
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L468:
            r3 = r7
            r7 = r11
            r10 = 1019420545(0x3cc31f81, float:0.023818733)
            r14.P(r10)
            r10 = -659851017(0xffffffffd8ab78f7, float:-1.5082882E15)
            r14.P(r10)
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r7.getAttributes()
            if (r10 == 0) goto L481
            java.lang.String r10 = r10.getKind()
            goto L483
        L481:
            r10 = r22
        L483:
            com.apple.android.music.mediaapi.models.MilestoneType r11 = com.apple.android.music.mediaapi.models.MilestoneType.SONG
            java.lang.String r11 = r11.getKey()
            boolean r11 = kotlin.jvm.internal.l.c(r10, r11)
            if (r11 == 0) goto L49a
            r10 = -1710991182(0xffffffff9a0458b2, float:-2.7368608E-23)
            r11 = 2132019355(0x7f14089b, float:1.9677043E38)
            java.lang.String r10 = C3.C0993k.b(r14, r10, r11, r14)
            goto L4d3
        L49a:
            com.apple.android.music.mediaapi.models.MilestoneType r11 = com.apple.android.music.mediaapi.models.MilestoneType.ARTIST
            java.lang.String r11 = r11.getKey()
            boolean r11 = kotlin.jvm.internal.l.c(r10, r11)
            if (r11 == 0) goto L4b1
            r10 = -1710987372(0xffffffff9a046794, float:-2.738063E-23)
            r11 = 2132019353(0x7f140899, float:1.9677038E38)
            java.lang.String r10 = C3.C0993k.b(r14, r10, r11, r14)
            goto L4d3
        L4b1:
            com.apple.android.music.mediaapi.models.MilestoneType r11 = com.apple.android.music.mediaapi.models.MilestoneType.LISTEN_TIME
            java.lang.String r11 = r11.getKey()
            boolean r10 = kotlin.jvm.internal.l.c(r10, r11)
            if (r10 == 0) goto L4c8
            r10 = -1710983340(0xffffffff9a047754, float:-2.7393353E-23)
            r11 = 2132019354(0x7f14089a, float:1.967704E38)
            java.lang.String r10 = C3.C0993k.b(r14, r10, r11, r14)
            goto L4d3
        L4c8:
            r10 = -1500777531(0xffffffffa68bf3c5, float:-9.711136E-16)
            r14.P(r10)
            r14.J()
            r10 = r22
        L4d3:
            r14.J()
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r7.getAttributes()
            if (r11 == 0) goto L4e1
            java.lang.String r11 = r11.getStatus()
            goto L4e3
        L4e1:
            r11 = r22
        L4e3:
            java.lang.String r13 = r23.getKey()
            boolean r11 = kotlin.jvm.internal.l.c(r11, r13)
            if (r11 == 0) goto L4f5
            r2 = 1020090703(0x3ccd594f, float:0.025067)
            java.lang.String r2 = C3.C0993k.b(r14, r2, r9, r14)
            goto L50e
        L4f5:
            r9 = 1020218144(0x3ccf4b20, float:0.025304377)
            r14.P(r9)
            if (r2 != 0) goto L500
            r2 = r22
            goto L50b
        L500:
            r9 = 2132019352(0x7f140898, float:1.9677036E38)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r2 = O1.q.r(r9, r2, r14)
        L50b:
            r14.J()
        L50e:
            r9 = -659816388(0xffffffffd8ac003c, float:-1.512936E15)
            r14.P(r9)
            java.lang.Object r9 = r14.A()
            if (r9 != r8) goto L524
            Dc.a r9 = new Dc.a
            r11 = 10
            r9.<init>(r11)
            r14.t(r9)
        L524:
            oi.l r9 = (p308oi.l) r9
            r14.J()
            r13 = 1
            O0.i r9 = p447w1.v.b(r12, r13, r9)
            r11 = -659814345(0xffffffffd8ac0837, float:-1.5132103E15)
            r14.P(r11)
            boolean r11 = r14.C(r7)
            boolean r12 = r14.O(r10)
            r11 = r11 | r12
            boolean r12 = r14.O(r2)
            r11 = r11 | r12
            java.lang.Object r12 = r14.A()
            if (r11 != 0) goto L54a
            if (r12 != r8) goto L553
        L54a:
            Y9.c r12 = new Y9.c
            r8 = 3
            r12.<init>(r7, r10, r2, r8)
            r14.t(r12)
        L553:
            oi.l r12 = (p308oi.l) r12
            r14.J()
            O0.i r8 = p447w1.v.a(r9, r12)
            r11 = r7
            r7 = r8
            a0.g r8 = p003a0.h.f28635a
            if (r1 == 0) goto L566
            java.lang.String r22 = r1.getUrl()
        L566:
            r12 = r15
            r15 = 0
            r13 = 0
            r9 = r10
            r1 = r11
            r11 = r22
            r10 = r2
            Vb.C2579i0.a(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r14.J()
            kotlin.Unit r2 = kotlin.Unit.f62964a
        L576:
            r14.J()
            r31 = r0
            r29 = r3
            goto L2ff
        L57f:
            r9 = r11
            com.apple.android.music.mediaapi.models.Type r10 = com.apple.android.music.mediaapi.models.Type.PLAYLISTS
            java.lang.String r10 = r10.getType()
            boolean r10 = kotlin.jvm.internal.l.c(r7, r10)
            if (r10 == 0) goto L62b
            r1 = 1022557156(0x3cf2fbe4, float:0.029661126)
            r14.P(r1)
            z0.E1 r1 = Rb.n.f17014i
            java.lang.Object r1 = r14.y(r1)
            N8.q r1 = (N8.q) r1
            N8.d r1 = r1.getMetricImpressionLogger()
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r9.getAttributes()
            if (r2 == 0) goto L5b4
            java.util.Map r2 = r2.getEditorialVideo()
            if (r2 == 0) goto L5b4
            boolean r2 = r2.isEmpty()
            r13 = 1
            r2 = r2 ^ r13
            if (r2 != r13) goto L5b4
            r2 = 1
            goto L5b6
        L5b4:
            r2 = r26
        L5b6:
            r0.f62965a = r2
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r9.getAttributes()
            if (r2 == 0) goto L5c4
            java.util.Map r2 = r2.getEditorialArtwork()
            r10 = r2
            goto L5c6
        L5c4:
            r10 = r22
        L5c6:
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r9.getAttributes()
            if (r2 == 0) goto L5d0
            java.util.Map r22 = r2.getEditorialVideo()
        L5d0:
            r11 = r22
            java.lang.String r2 = r9.getId()
            java.lang.String r3 = r9.getDescription()
            r13 = -659732378(0xffffffffd8ad4866, float:-1.5242117E15)
            r14.P(r13)
            boolean r13 = r14.C(r1)
            boolean r15 = r14.C(r9)
            r13 = r13 | r15
            r15 = 458752(0x70000, float:6.42848E-40)
            r15 = r42 & r15
            r16 = 196608(0x30000, float:2.75506E-40)
            r15 = r15 ^ r16
            r31 = r0
            r0 = 131072(0x20000, float:1.83671E-40)
            if (r15 <= r0) goto L5fd
            boolean r15 = r14.O(r6)
            if (r15 != 0) goto L601
        L5fd:
            r15 = r42 & r16
            if (r15 != r0) goto L603
        L601:
            r26 = 1
        L603:
            r0 = r13 | r26
            java.lang.Object r13 = r14.A()
            if (r0 != 0) goto L60d
            if (r13 != r8) goto L615
        L60d:
            wa.q0 r13 = new wa.q0
            r13.<init>(r1, r9, r6)
            r14.t(r13)
        L615:
            oi.l r13 = (p308oi.l) r13
            r14.J()
            r15 = 0
            r0 = r7
            r7 = r12
            r12 = 0
            r8 = r3
            r1 = r9
            r9 = r2
            Vb.F0.a(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r14.J()
        L627:
            r29 = r0
            goto L2ff
        L62b:
            r31 = r0
            r0 = r7
            r11 = r9
            r7 = r12
            com.apple.android.music.mediaapi.models.Type r9 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r9 = r9.getType()
            boolean r9 = kotlin.jvm.internal.l.c(r0, r9)
            java.lang.String r10 = "toUpperCase(...)"
            java.lang.String r12 = "getDefault(...)"
            if (r9 == 0) goto L690
            r1 = 1023693678(0x3d04536e, float:0.032306127)
            r14.P(r1)
            java.lang.Integer r1 = r5.getAssociatedMonth()
            if (r1 == 0) goto L666
            int r1 = r1.intValue()
            java.time.format.TextStyle r2 = java.time.format.TextStyle.FULL_STANDALONE
            java.lang.String r1 = com.apple.android.music.utils.C4153i.n(r1, r2)
            java.util.Locale r2 = java.util.Locale.getDefault()
            kotlin.jvm.internal.l.f(r2, r12)
            java.lang.String r1 = r1.toUpperCase(r2)
            kotlin.jvm.internal.l.f(r1, r10)
            r8 = r1
            goto L668
        L666:
            r8 = r22
        L668:
            java.lang.String r9 = r11.getTitle()
            java.lang.String r10 = r11.getImageUrl()
            int r14 = com.apple.android.music.utils.C4170q0.c(r11)
            r19 = 0
            r21 = 0
            r12 = 0
            r13 = 0
            r1 = r11
            r11 = r15
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r22 = 8032(0x1f60, float:1.1255E-41)
            r20 = r41
            Vb.C2564b.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r14 = r20
            r14.J()
            goto L627
        L690:
            com.apple.android.music.mediaapi.models.Type r9 = com.apple.android.music.mediaapi.models.Type.ALBUMS
            java.lang.String r9 = r9.getType()
            boolean r9 = kotlin.jvm.internal.l.c(r0, r9)
            if (r9 == 0) goto L709
            r1 = 1024394836(0x3d0f0654, float:0.034918144)
            r14.P(r1)
            java.lang.Integer r1 = r11.getAssociatedMonth()
            if (r1 == 0) goto L6c2
            int r1 = r1.intValue()
            java.time.format.TextStyle r2 = java.time.format.TextStyle.FULL_STANDALONE
            java.lang.String r1 = com.apple.android.music.utils.C4153i.n(r1, r2)
            java.util.Locale r2 = java.util.Locale.getDefault()
            kotlin.jvm.internal.l.f(r2, r12)
            java.lang.String r1 = r1.toUpperCase(r2)
            kotlin.jvm.internal.l.f(r1, r10)
            r8 = r1
            goto L6c4
        L6c2:
            r8 = r22
        L6c4:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r11.getAttributes()
            if (r1 == 0) goto L6ce
            java.lang.String r22 = r1.getArtistName()
        L6ce:
            java.lang.String r10 = r11.getTitle()
            java.lang.String r13 = r11.getImageUrl()
            int r20 = com.apple.android.music.utils.C4170q0.c(r11)
            boolean r18 = r11.isExplicit()
            boolean r19 = r11.isFavorite()
            r25 = 0
            r27 = 0
            r9 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r21 = 0
            r1 = r11
            r11 = r22
            r22 = 0
            r23 = 0
            r24 = 0
            r28 = 0
            r29 = 509604(0x7c6a4, float:7.14107E-40)
            r26 = r41
            Vb.x0.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            r14 = r26
            r14.J()
            goto L627
        L709:
            r9 = r7
            r7 = r11
            com.apple.android.music.mediaapi.models.Type r11 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r11 = r11.getType()
            boolean r11 = kotlin.jvm.internal.l.c(r0, r11)
            if (r11 == 0) goto L7ff
            r11 = 1025317861(0x3d1d1be5, float:0.03835668)
            r14.P(r11)
            java.lang.Integer r11 = r7.getAssociatedMonth()
            if (r11 == 0) goto L72e
            int r11 = r11.intValue()
            java.time.format.TextStyle r13 = java.time.format.TextStyle.FULL_STANDALONE
            java.lang.String r11 = com.apple.android.music.utils.C4153i.n(r11, r13)
            goto L730
        L72e:
            r11 = r22
        L730:
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r7.getAttributes()
            if (r13 == 0) goto L73b
            java.lang.String r13 = r13.getArtistName()
            goto L73d
        L73b:
            r13 = r22
        L73d:
            r30 = r5
            if (r11 == 0) goto L751
            java.util.Locale r5 = java.util.Locale.getDefault()
            kotlin.jvm.internal.l.f(r5, r12)
            java.lang.String r5 = r11.toUpperCase(r5)
            kotlin.jvm.internal.l.f(r5, r10)
            r22 = r5
        L751:
            r12 = r9
            java.lang.String r9 = r7.getId()
            java.lang.String r10 = r7.getTitle()
            java.lang.String r5 = r7.getImageUrl()
            boolean r19 = r7.isFavorite()
            r11 = r22
            int r22 = com.apple.android.music.utils.C4170q0.c(r7)
            boolean r20 = r7.isExplicit()
            lb.a r16 = Oc.c.h()
            mb.a r16 = r16.f()
            r35 = r5
            z0.E1 r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r5 = r14.y(r5)
            android.content.Context r5 = (android.content.Context) r5
            r6 = r16
            mb.b r6 = (p262mb.b) r6
            boolean r5 = r6.h(r5)
            r6 = 1
            r5 = r5 ^ r6
            boolean r21 = p338q8.G0.F(r7, r5)
            r5 = -659625065(0xffffffffd8aeeb97, float:-1.538615E15)
            r14.P(r5)
            r5 = r42 & r24
            r5 = r5 ^ r25
            r6 = 8388608(0x800000, float:1.1754944E-38)
            if (r5 <= r6) goto L7a0
            boolean r5 = r14.O(r2)
            if (r5 != 0) goto L7a4
        L7a0:
            r5 = r42 & r25
            if (r5 != r6) goto L7a8
        L7a4:
            r5 = 1
        L7a5:
            r6 = 32
            goto L7ab
        L7a8:
            r5 = r26
            goto L7a5
        L7ab:
            if (r3 <= r6) goto L7b3
            boolean r3 = r14.e(r4)
            if (r3 != 0) goto L7b7
        L7b3:
            r3 = r42 & 48
            if (r3 != r6) goto L7b9
        L7b7:
            r26 = 1
        L7b9:
            r3 = r5 | r26
            boolean r5 = r14.C(r1)
            r3 = r3 | r5
            java.lang.Object r5 = r14.A()
            if (r3 != 0) goto L7c8
            if (r5 != r8) goto L7d0
        L7c8:
            wa.r0 r5 = new wa.r0
            r5.<init>(r4, r1, r2)
            r14.t(r5)
        L7d0:
            r23 = r5
            oi.a r23 = (p308oi.a) r23
            r14.J()
            int r1 = r42 >> 9
            r27 = r1 & 112(0x70, float:1.57E-43)
            r24 = 0
            r26 = 0
            r1 = r7
            r7 = r12
            r12 = 0
            r8 = r11
            r11 = r13
            r13 = 0
            r16 = 0
            r17 = 0
            r28 = 394848(0x60660, float:5.533E-40)
            r18 = r36
            r5 = r1
            r25 = r14
            r14 = r35
            Vb.J0.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r14 = r25
            r14.J()
        L7fb:
            r29 = r0
            goto La20
        L7ff:
            r30 = r5
            r5 = r7
            r1 = 1026592457(0x3d308ec9, float:0.04310492)
            r14.P(r1)
            r14.J()
            goto L7fb
        L80c:
            r1 = 1016272681(0x3c931729, float:0.01795538)
            r14.P(r1)
            java.lang.String r1 = r13.getType()
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L82b
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r5.getAttributes()
            if (r1 == 0) goto L828
            java.lang.String r1 = r1.getArtistName()
        L826:
            r11 = r1
            goto L842
        L828:
            r11 = r22
            goto L842
        L82b:
            com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.PLAYLIST_PERIOD_SUMMARIES
            java.lang.String r1 = r1.getType()
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L828
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r5.getAttributes()
            if (r1 == 0) goto L828
            java.lang.String r1 = r1.getCuratorName()
            goto L826
        L842:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r30.getAttributes()
            if (r1 == 0) goto L84d
            java.lang.Integer r1 = r1.getListenTimeInMinutes()
            goto L84f
        L84d:
            r1 = r22
        L84f:
            r2 = -659943195(0xffffffffd8aa10e5, float:-1.4959163E15)
            r14.P(r2)
            if (r1 != 0) goto L85a
            r12 = r22
            goto L86e
        L85a:
            int r1 = r1.intValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = 2131886099(0x7f120013, float:1.9406767E38)
            java.lang.String r1 = O1.q.q(r3, r1, r2, r14)
            r12 = r1
        L86e:
            r14.J()
            java.lang.String r1 = r5.getImageUrl()
            if (r1 != 0) goto L8e9
            java.lang.Long r1 = r5.getPersistentId()
            if (r1 != 0) goto L87e
            goto L8e9
        L87e:
            r1 = 1017539806(0x3ca66cde, float:0.020315584)
            r14.P(r1)
            r1 = -659909745(0xffffffffd8aa938f, float:-1.5004059E15)
            r14.P(r1)
            java.lang.Object r1 = r14.A()
            if (r1 != r8) goto L897
            z0.C0 r1 = C4.f.h(r22)
            r14.t(r1)
        L897:
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r14.J()
            z0.E1 r2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r2 = r14.y(r2)
            android.content.Context r2 = (android.content.Context) r2
            r3 = 27648(0x6c00, float:3.8743E-41)
            com.apple.android.music.common.coil.ImageUtilKt.b(r2, r5, r1, r14, r3)
            r13 = 1
            int r2 = r4 + 1
            java.lang.String r10 = r5.getTitle()
            java.lang.Object r1 = r1.getValue()
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            int r20 = com.apple.android.music.utils.C4170q0.c(r5)
            boolean r18 = r5.isExplicit()
            boolean r19 = r5.isFavorite()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            r25 = 0
            r27 = 0
            r8 = 0
            r13 = 0
            r16 = 0
            r17 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r28 = 0
            r29 = 509506(0x7c642, float:7.1397E-40)
            r26 = r14
            r14 = r1
            Vb.x0.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            r14 = r26
            r14.J()
            goto L92b
        L8e9:
            r1 = 1016827922(0x3c9b9012, float:0.018989597)
            r14.P(r1)
            r13 = 1
            int r1 = r4 + 1
            java.lang.String r10 = r5.getTitle()
            java.lang.String r13 = r5.getImageUrl()
            int r20 = com.apple.android.music.utils.C4170q0.c(r5)
            boolean r18 = r5.isExplicit()
            boolean r19 = r5.isFavorite()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r1)
            r25 = 0
            r27 = 0
            r8 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r28 = 0
            r29 = 509570(0x7c682, float:7.1406E-40)
            r26 = r41
            Vb.x0.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            r14 = r26
            r14.J()
        L92b:
            r14.J()
            goto L7fb
        L930:
            r6 = 1012144690(0x3c541a32, float:0.012945699)
            r14.P(r6)
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r5.getAttributes()
            if (r6 == 0) goto L942
            java.lang.String r6 = r6.getArtistName()
            r11 = r6
            goto L944
        L942:
            r11 = r22
        L944:
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r30.getAttributes()
            if (r6 == 0) goto L94f
            java.lang.Integer r6 = r6.getPlayCount()
            goto L951
        L94f:
            r6 = r22
        L951:
            r9 = -660083716(0xffffffffd8a7ebfc, float:-1.4770559E15)
            r14.P(r9)
            if (r6 != 0) goto L95c
        L959:
            r12 = r22
            goto L970
        L95c:
            int r6 = r6.intValue()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            r10 = 2131886111(0x7f12001f, float:1.9406792E38)
            java.lang.String r22 = O1.q.q(r10, r6, r9, r14)
            goto L959
        L970:
            r14.J()
            java.lang.String r9 = r5.getId()
            java.lang.String r10 = r5.getTitle()
            r13 = 1
            int r6 = r4 + 1
            java.lang.String r13 = r5.getImageUrl()
            boolean r19 = r5.isFavorite()
            boolean r20 = r5.isExplicit()
            lb.a r16 = Oc.c.h()
            mb.a r16 = r16.f()
            r29 = r0
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = r14.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            r35 = r6
            r6 = r16
            mb.b r6 = (p262mb.b) r6
            boolean r0 = r6.h(r0)
            r6 = 1
            r0 = r0 ^ r6
            boolean r21 = p338q8.G0.F(r5, r0)
            int r22 = com.apple.android.music.utils.C4170q0.c(r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r35)
            r6 = -660051945(0xffffffffd8a86817, float:-1.4813201E15)
            r14.P(r6)
            r6 = r42 & r24
            r6 = r6 ^ r25
            r35 = r0
            r0 = 8388608(0x800000, float:1.1754944E-38)
            if (r6 <= r0) goto L9ca
            boolean r6 = r14.O(r2)
            if (r6 != 0) goto L9ce
        L9ca:
            r6 = r42 & r25
            if (r6 != r0) goto L9d2
        L9ce:
            r0 = 1
        L9cf:
            r6 = 32
            goto L9d5
        L9d2:
            r0 = r26
            goto L9cf
        L9d5:
            if (r3 <= r6) goto L9dd
            boolean r3 = r14.e(r4)
            if (r3 != 0) goto L9e1
        L9dd:
            r3 = r42 & 48
            if (r3 != r6) goto L9e3
        L9e1:
            r26 = 1
        L9e3:
            r0 = r0 | r26
            boolean r3 = r14.C(r1)
            r0 = r0 | r3
            java.lang.Object r3 = r14.A()
            if (r0 != 0) goto L9f2
            if (r3 != r8) goto L9fa
        L9f2:
            wa.p0 r3 = new wa.p0
            r3.<init>(r4, r1, r2)
            r14.t(r3)
        L9fa:
            r23 = r3
            oi.a r23 = (p308oi.a) r23
            r14.J()
            int r0 = r42 >> 9
            r27 = r0 & 112(0x70, float:1.57E-43)
            r24 = 0
            r26 = 0
            r8 = 0
            r16 = 0
            r17 = 0
            r28 = 394754(0x60602, float:5.53168E-40)
            r18 = r36
            r25 = r14
            r14 = r13
            r13 = r35
            Vb.J0.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r14 = r25
            r14.J()
        La20:
            if (r29 == 0) goto La46
            z0.E1 r0 = Rb.n.f17014i
            java.lang.Object r0 = r14.y(r0)
            N8.q r0 = (N8.q) r0
            N8.d r6 = r0.getMetricImpressionLogger()
            java.lang.String r8 = r30.getId()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r4)
            wa.s0$a r0 = new wa.s0$a
            r7 = 0
            r3 = r31
            r1 = r5
            r2 = r29
            r5 = r37
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            p506z0.V.f(r8, r9, r0, r14)
        La46:
            r14.J()
            return
    }
}
