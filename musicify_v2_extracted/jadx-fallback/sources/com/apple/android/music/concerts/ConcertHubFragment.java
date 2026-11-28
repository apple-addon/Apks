package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0014²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0007\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\t\u001a\u0004\u0018\u00010\b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/concerts/ConcertHubFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/concerts/y;", "shelvesUiState", "Lj8/C;", "locationFilterState", "Lj8/x;", "dateFilterState", "", "Lj8/A;", "genreFilterState", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "allGenres", "showTooltip", "", "LBa/C$d;", "accumulator", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConcertHubFragment extends Yb.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f42745d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f42746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p200j8.C5099h f42747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f42748c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubFragment f42749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f42750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f42751c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f42752d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f42753e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f42754f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f42755g;

        public a(com.apple.android.music.concerts.ConcertHubFragment r1, p506z0.InterfaceC7000t0 r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4, p506z0.InterfaceC7000t0 r5, p506z0.InterfaceC7000t0 r6, p506z0.InterfaceC7000t0 r7) {
                r0 = this;
                r0.<init>()
                r0.f42749a = r1
                r0.f42750b = r2
                r0.f42751c = r3
                r0.f42752d = r4
                r0.f42753e = r5
                r0.f42754f = r6
                r0.f42755g = r7
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r35, java.lang.Integer r36) {
                r34 = this;
                r0 = r34
                r1 = 2
                r2 = r35
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                r3 = r36
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                r3 = r3 & 3
                if (r3 != r1) goto L1f
                boolean r3 = r2.j()
                if (r3 != 0) goto L1a
                goto L1f
            L1a:
                r2.I()
                goto L2fb
            L1f:
                int r3 = com.apple.android.music.concerts.ConcertHubFragment.f42745d
                z0.t0 r3 = r0.f42750b
                java.lang.Object r3 = r3.getValue()
                com.apple.android.music.concerts.y r3 = (com.apple.android.music.concerts.y) r3
                r4 = 96354553(0x5be40f9, float:1.7891381E-35)
                r2.P(r4)
                com.apple.android.music.concerts.ConcertHubFragment r7 = r0.f42749a
                boolean r4 = r2.C(r7)
                java.lang.Object r5 = r2.A()
                z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
                if (r4 != 0) goto L3f
                if (r5 != r12) goto L4f
            L3f:
                com.apple.android.music.concerts.m r5 = new com.apple.android.music.concerts.m
                java.lang.Class<com.apple.android.music.concerts.ConcertHubFragment> r8 = com.apple.android.music.concerts.ConcertHubFragment.class
                java.lang.String r9 = "onDatesUpdated"
                r6 = 1
                java.lang.String r10 = "onDatesUpdated(Lcom/apple/android/music/concerts/DateOption;)V"
                r11 = 0
                r5.<init>(r6, r7, r8, r9, r10, r11)
                r2.t(r5)
            L4f:
                vi.g r5 = (p445vi.g) r5
                r2.J()
                r4 = r5
                oi.l r4 = (p308oi.l) r4
                r5 = 96356954(0x5be4a5a, float:1.7894827E-35)
                r2.P(r5)
                boolean r5 = r2.C(r7)
                java.lang.Object r6 = r2.A()
                if (r5 != 0) goto L69
                if (r6 != r12) goto L7a
            L69:
                com.apple.android.music.concerts.p r5 = new com.apple.android.music.concerts.p
                java.lang.Class<com.apple.android.music.concerts.ConcertHubFragment> r8 = com.apple.android.music.concerts.ConcertHubFragment.class
                java.lang.String r9 = "onGenresUpdated"
                r6 = 1
                java.lang.String r10 = "onGenresUpdated(Ljava/util/Set;)V"
                r11 = 0
                r5.<init>(r6, r7, r8, r9, r10, r11)
                r2.t(r5)
                r6 = r5
            L7a:
                vi.g r6 = (p445vi.g) r6
                r2.J()
                r13 = r6
                oi.l r13 = (p308oi.l) r13
                z0.t0 r5 = r0.f42751c
                java.lang.Object r5 = r5.getValue()
                r14 = r5
                j8.C r14 = (p200j8.C) r14
                z0.t0 r5 = r0.f42752d
                java.lang.Object r5 = r5.getValue()
                r15 = r5
                j8.x r15 = (p200j8.x) r15
                z0.t0 r5 = r0.f42753e
                java.lang.Object r5 = r5.getValue()
                r16 = r5
                java.util.Set r16 = (java.util.Set) r16
                r5 = 96364602(0x5be683a, float:1.7905801E-35)
                r2.P(r5)
                boolean r5 = r2.C(r7)
                java.lang.Object r6 = r2.A()
                if (r5 != 0) goto Lb0
                if (r6 != r12) goto Lc1
            Lb0:
                com.apple.android.music.concerts.q r5 = new com.apple.android.music.concerts.q
                java.lang.Class<com.apple.android.music.concerts.ConcertHubFragment> r8 = com.apple.android.music.concerts.ConcertHubFragment.class
                java.lang.String r9 = "onHeaderClicked"
                r6 = 2
                java.lang.String r10 = "onHeaderClicked(Ljava/lang/String;Ljava/lang/String;)V"
                r11 = 0
                r5.<init>(r6, r7, r8, r9, r10, r11)
                r2.t(r5)
                r6 = r5
            Lc1:
                vi.g r6 = (p445vi.g) r6
                r2.J()
                r17 = r6
                oi.p r17 = (p308oi.p) r17
                r5 = 96367034(0x5be71ba, float:1.790929E-35)
                r2.P(r5)
                boolean r5 = r2.C(r7)
                java.lang.Object r6 = r2.A()
                if (r5 != 0) goto Ldc
                if (r6 != r12) goto Led
            Ldc:
                com.apple.android.music.concerts.r r5 = new com.apple.android.music.concerts.r
                java.lang.Class<com.apple.android.music.concerts.ConcertHubFragment> r8 = com.apple.android.music.concerts.ConcertHubFragment.class
                java.lang.String r9 = "onLockupClicked"
                r6 = 3
                java.lang.String r10 = "onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V"
                r11 = 0
                r5.<init>(r6, r7, r8, r9, r10, r11)
                r2.t(r5)
                r6 = r5
            Led:
                vi.g r6 = (p445vi.g) r6
                r2.J()
                r18 = r6
                oi.q r18 = (p308oi.q) r18
                r5 = 96369598(0x5be7bbe, float:1.791297E-35)
                r2.P(r5)
                boolean r5 = r2.C(r7)
                java.lang.Object r6 = r2.A()
                if (r5 != 0) goto L108
                if (r6 != r12) goto L119
            L108:
                com.apple.android.music.concerts.s r5 = new com.apple.android.music.concerts.s
                java.lang.Class<com.apple.android.music.concerts.ConcertHubFragment> r8 = com.apple.android.music.concerts.ConcertHubFragment.class
                java.lang.String r9 = "onLockupLongClicked"
                r6 = 3
                java.lang.String r10 = "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V"
                r11 = 0
                r5.<init>(r6, r7, r8, r9, r10, r11)
                r2.t(r5)
                r6 = r5
            L119:
                vi.g r6 = (p445vi.g) r6
                r2.J()
                r19 = r6
                oi.q r19 = (p308oi.q) r19
                z0.t0 r5 = r0.f42754f
                java.lang.Object r5 = r5.getValue()
                r20 = r5
                com.apple.android.music.mediaapi.models.MediaEntity[] r20 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r20
                com.apple.android.music.concerts.ConcertHubViewModel r5 = r7.t1()
                z0.t0 r21 = r5.getShowDateBottomSheetState()
                com.apple.android.music.concerts.ConcertHubViewModel r5 = r7.t1()
                r6 = 96376114(0x5be9532, float:1.792232E-35)
                r2.P(r6)
                boolean r6 = r2.C(r5)
                java.lang.Object r8 = r2.A()
                if (r6 != 0) goto L14a
                if (r8 != r12) goto L160
            L14a:
                com.apple.android.music.concerts.t r22 = new com.apple.android.music.concerts.t
                java.lang.String r27 = "showGenresBottomSheet()V"
                r28 = 0
                r23 = 0
                java.lang.Class<com.apple.android.music.concerts.ConcertHubViewModel> r25 = com.apple.android.music.concerts.ConcertHubViewModel.class
                java.lang.String r26 = "showGenresBottomSheet"
                r24 = r5
                r22.<init>(r23, r24, r25, r26, r27, r28)
                r8 = r22
                r2.t(r8)
            L160:
                vi.g r8 = (p445vi.g) r8
                r2.J()
                r22 = r8
                oi.a r22 = (p308oi.a) r22
                com.apple.android.music.concerts.ConcertHubViewModel r5 = r7.t1()
                r6 = 96378581(0x5be9ed5, float:1.792586E-35)
                r2.P(r6)
                boolean r6 = r2.C(r5)
                java.lang.Object r8 = r2.A()
                if (r6 != 0) goto L17f
                if (r8 != r12) goto L195
            L17f:
                com.apple.android.music.concerts.u r23 = new com.apple.android.music.concerts.u
                java.lang.String r28 = "dismissGenresBottomSheet()V"
                r29 = 0
                r24 = 0
                java.lang.Class<com.apple.android.music.concerts.ConcertHubViewModel> r26 = com.apple.android.music.concerts.ConcertHubViewModel.class
                java.lang.String r27 = "dismissGenresBottomSheet"
                r25 = r5
                r23.<init>(r24, r25, r26, r27, r28, r29)
                r8 = r23
                r2.t(r8)
            L195:
                vi.g r8 = (p445vi.g) r8
                r2.J()
                r23 = r8
                oi.a r23 = (p308oi.a) r23
                r5 = 96381021(0x5bea85d, float:1.7929361E-35)
                r2.P(r5)
                boolean r5 = r2.C(r7)
                java.lang.Object r6 = r2.A()
                if (r5 != 0) goto L1b0
                if (r6 != r12) goto L1c1
            L1b0:
                com.apple.android.music.concerts.v r5 = new com.apple.android.music.concerts.v
                java.lang.Class<com.apple.android.music.concerts.ConcertHubFragment> r8 = com.apple.android.music.concerts.ConcertHubFragment.class
                java.lang.String r9 = "showLocationPicker"
                r6 = 0
                java.lang.String r10 = "showLocationPicker()V"
                r11 = 0
                r5.<init>(r6, r7, r8, r9, r10, r11)
                r2.t(r5)
                r6 = r5
            L1c1:
                vi.g r6 = (p445vi.g) r6
                r2.J()
                r24 = r6
                oi.a r24 = (p308oi.a) r24
                r5 = 96383777(0x5beb321, float:1.7933316E-35)
                r2.P(r5)
                boolean r5 = r2.C(r7)
                java.lang.Object r6 = r2.A()
                if (r5 != 0) goto L1dc
                if (r6 != r12) goto L1ed
            L1dc:
                com.apple.android.music.concerts.w r5 = new com.apple.android.music.concerts.w
                java.lang.Class<com.apple.android.music.concerts.ConcertHubFragment> r8 = com.apple.android.music.concerts.ConcertHubFragment.class
                java.lang.String r9 = "onRemoveFiltersClicked"
                r6 = 0
                java.lang.String r10 = "onRemoveFiltersClicked()V"
                r11 = 0
                r5.<init>(r6, r7, r8, r9, r10, r11)
                r2.t(r5)
                r6 = r5
            L1ed:
                vi.g r6 = (p445vi.g) r6
                r2.J()
                r25 = r6
                oi.a r25 = (p308oi.a) r25
                r5 = 96386500(0x5bebdc4, float:1.7937223E-35)
                r2.P(r5)
                boolean r5 = r2.C(r7)
                java.lang.Object r6 = r2.A()
                if (r5 != 0) goto L208
                if (r6 != r12) goto L219
            L208:
                com.apple.android.music.concerts.n r5 = new com.apple.android.music.concerts.n
                java.lang.Class<com.apple.android.music.concerts.ConcertHubFragment> r8 = com.apple.android.music.concerts.ConcertHubFragment.class
                java.lang.String r9 = "onSelectedLocationUpdated"
                r6 = 1
                java.lang.String r10 = "onSelectedLocationUpdated(Lcom/apple/android/music/concerts/LocationOption;)V"
                r11 = 0
                r5.<init>(r6, r7, r8, r9, r10, r11)
                r2.t(r5)
                r6 = r5
            L219:
                vi.g r6 = (p445vi.g) r6
                r2.J()
                r26 = r6
                oi.l r26 = (p308oi.l) r26
                z0.t0 r0 = r0.f42755g
                java.lang.Object r0 = r0.getValue()
                j8.C r0 = (p200j8.C) r0
                r5 = 96390849(0x5becec1, float:1.7943464E-35)
                r2.P(r5)
                boolean r5 = r2.C(r7)
                java.lang.Object r6 = r2.A()
                if (r5 != 0) goto L23c
                if (r6 != r12) goto L24d
            L23c:
                com.apple.android.music.concerts.o r5 = new com.apple.android.music.concerts.o
                java.lang.Class<com.apple.android.music.concerts.ConcertHubFragment> r8 = com.apple.android.music.concerts.ConcertHubFragment.class
                java.lang.String r9 = "dismissLocationTooltip"
                r6 = 1
                java.lang.String r10 = "dismissLocationTooltip(Lcom/apple/android/music/concerts/LocationOption;)V"
                r11 = 0
                r5.<init>(r6, r7, r8, r9, r10, r11)
                r2.t(r5)
                r6 = r5
            L24d:
                vi.g r6 = (p445vi.g) r6
                r2.J()
                oi.l r6 = (p308oi.l) r6
                r5 = 2069940645(0x7b60c9a5, float:1.1671643E36)
                r2.P(r5)
                z0.J r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
                java.lang.Object r5 = r2.y(r5)
                android.content.res.Resources r5 = (android.content.res.Resources) r5
                java.lang.String r8 = r7.f42748c
                r9 = -599336180(0xffffffffdc46db0c, float:-2.2389156E17)
                r2.P(r9)
                boolean r8 = r2.O(r8)
                boolean r9 = r2.O(r5)
                r8 = r8 | r9
                java.lang.Object r9 = r2.A()
                if (r8 != 0) goto L27b
                if (r9 != r12) goto L2ca
            L27b:
                b9.o r8 = new b9.o
                r8.<init>(r1)
                ai.t r1 = p020ai.l.b(r8)
                java.lang.String r8 = r7.f42748c
                if (r8 == 0) goto L2b7
                java.lang.Object r8 = r1.getValue()
                java.util.List r8 = (java.util.List) r8
                Ba.C$d r27 = new Ba.C$d
                r9 = 2132019620(0x7f1409a4, float:1.967758E38)
                java.lang.String r5 = r5.getString(r9)
                java.lang.String r9 = "getString(...)"
                kotlin.jvm.internal.l.f(r5, r9)
                O4.A r9 = new O4.A
                r10 = 6
                r9.<init>(r7, r10)
                r29 = 2131231957(0x7f0804d5, float:1.808001E38)
                r33 = 12
                r30 = 0
                r31 = 0
                r28 = r5
                r32 = r9
                r27.<init>(r28, r29, r30, r31, r32, r33)
                r5 = r27
                r8.add(r5)
            L2b7:
                boolean r5 = r1.isInitialized()
                if (r5 == 0) goto L2c5
                java.lang.Object r1 = r1.getValue()
                java.util.List r1 = (java.util.List) r1
            L2c3:
                r9 = r1
                goto L2c7
            L2c5:
                r1 = 0
                goto L2c3
            L2c7:
                r2.t(r9)
            L2ca:
                java.util.List r9 = (java.util.List) r9
                r2.J()
                r2.J()
                r8 = r22
                r22 = 0
                r5 = r14
                r7 = r16
                r10 = r19
                r11 = r20
                r12 = r21
                r14 = r23
                r16 = r25
                r21 = r2
                r2 = r3
                r3 = r4
                r19 = r6
                r20 = r9
                r4 = r13
                r6 = r15
                r9 = r18
                r15 = r24
                r18 = r0
                r13 = r8
                r8 = r17
                r17 = r26
                p221k8.S1.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            L2fb:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubFragment f42756a;

        public c(com.apple.android.music.concerts.ConcertHubFragment r1) {
                r0 = this;
                r0.f42756a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.concerts.ConcertHubFragment r0 = r0.f42756a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubFragment.c f42757a;

        public d(com.apple.android.music.concerts.ConcertHubFragment.c r1) {
                r0 = this;
                r0.f42757a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.concerts.ConcertHubFragment$c r0 = r0.f42757a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42758a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f42758a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f42758a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42759a;

        public f(p020ai.k r1) {
                r0 = this;
                r0.f42759a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f42759a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubFragment f42760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42761b;

        public g(com.apple.android.music.concerts.ConcertHubFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f42760a = r1
                r0.f42761b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f42761b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.concerts.ConcertHubFragment r2 = r2.f42760a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public ConcertHubFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.concerts.ConcertHubFragment$c r0 = new com.apple.android.music.concerts.ConcertHubFragment$c
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.concerts.ConcertHubFragment$d r2 = new com.apple.android.music.concerts.ConcertHubFragment$d
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.concerts.ConcertHubViewModel> r2 = com.apple.android.music.concerts.ConcertHubViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.concerts.ConcertHubFragment$e r2 = new com.apple.android.music.concerts.ConcertHubFragment$e
            r2.<init>(r0)
            com.apple.android.music.concerts.ConcertHubFragment$f r3 = new com.apple.android.music.concerts.ConcertHubFragment$f
            r3.<init>(r0)
            com.apple.android.music.concerts.ConcertHubFragment$g r4 = new com.apple.android.music.concerts.ConcertHubFragment$g
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f42746a = r0
            j8.h r0 = new j8.h
            r0.<init>()
            r5.f42747b = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r10, int r11) {
            r9 = this;
            r11 = -1069242510(0xffffffffc044a772, float:-3.07272)
            r10.P(r11)
            com.apple.android.music.concerts.ConcertHubViewModel r11 = r9.t1()
            Qj.x0 r11 = r11.getShelvesUiStateFlow()
            z0.t0 r2 = p333q3.b.c(r11, r10)
            com.apple.android.music.concerts.ConcertHubViewModel r11 = r9.t1()
            Qj.x0 r11 = r11.getSelectedLocationStateFlow()
            z0.t0 r3 = p333q3.b.c(r11, r10)
            com.apple.android.music.concerts.ConcertHubViewModel r11 = r9.t1()
            Qj.x0 r11 = r11.getSelectedDateRangeStateFlow()
            z0.t0 r4 = p333q3.b.c(r11, r10)
            com.apple.android.music.concerts.ConcertHubViewModel r11 = r9.t1()
            Qj.x0 r11 = r11.getSelectedGenresStateFlow()
            z0.t0 r5 = p333q3.b.c(r11, r10)
            com.apple.android.music.concerts.ConcertHubViewModel r11 = r9.t1()
            Qj.x0 r11 = r11.getAllGenres()
            z0.t0 r6 = p333q3.b.c(r11, r10)
            com.apple.android.music.concerts.ConcertHubViewModel r11 = r9.t1()
            Qj.x0 r11 = r11.getShowTooltipStateFlow()
            z0.t0 r7 = p333q3.b.c(r11, r10)
            com.apple.android.music.concerts.ConcertHubViewModel r11 = r9.t1()
            z0.t0 r11 = r11.getShowDateBottomSheetState()
            java.lang.Object r11 = r11.getValue()
            java.lang.Object r0 = r6.getValue()
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r0
            r1 = -1008702066(0xffffffffc3e06d8e, float:-448.8559)
            r10.P(r1)
            boolean r1 = r10.C(r9)
            boolean r8 = r10.O(r6)
            r1 = r1 | r8
            java.lang.Object r8 = r10.A()
            if (r1 != 0) goto L79
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != r1) goto L82
        L79:
            U5.J r8 = new U5.J
            r1 = 4
            r8.<init>(r9, r1, r6)
            r10.t(r8)
        L82:
            oi.l r8 = (p308oi.l) r8
            r10.J()
            p506z0.V.a(r11, r0, r8, r10)
            z0.E1 r11 = Rb.n.f17013h
            j8.h r0 = r9.f42747b
            z0.P0 r11 = r11.b(r0)
            com.apple.android.music.concerts.ConcertHubFragment$a r0 = new com.apple.android.music.concerts.ConcertHubFragment$a
            r1 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r9 = -1608701262(0xffffffffa01d2ab2, float:-1.3312544E-19)
            r1 = 1
            H0.h r9 = H0.i.c(r9, r1, r0, r10)
            r0 = 56
            p506z0.F.a(r11, r9, r10, r0)
            r10.J()
            return
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
            r0 = this;
            j8.h r0 = r0.f42747b
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r1 = this;
            com.apple.android.music.concerts.ConcertHubViewModel r0 = r1.t1()
            z0.t0 r0 = r0.getShowDateBottomSheetState()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L17
            java.lang.String r1 = "DatePicker"
            return r1
        L17:
            com.apple.android.music.concerts.ConcertHubViewModel r0 = r1.t1()
            Qj.x0 r0 = r0.getAllGenres()
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L28
            java.lang.String r1 = "GenrePicker"
            return r1
        L28:
            com.apple.android.music.concerts.ConcertHubViewModel r0 = r1.t1()
            boolean r0 = r0.isLocationHydrated()
            if (r0 == 0) goto L43
            com.apple.android.music.concerts.ConcertHubViewModel r1 = r1.t1()
            Qj.x0 r1 = r1.getSelectedLocationStateFlow()
            java.lang.Object r1 = r1.getValue()
            if (r1 == 0) goto L43
            java.lang.String r1 = "ConcertsLanding"
            return r1
        L43:
            java.lang.String r1 = "ConcertsLandingNoLocation"
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Concerts"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r0 = this;
            r0 = 2131689486(0x7f0f000e, float:1.9007989E38)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            android.os.Bundle r2 = r1.getArguments()
            if (r2 == 0) goto L10
            java.lang.String r0 = "playActivityFeatureName"
            java.lang.String r2 = r2.getString(r0)
            goto L11
        L10:
            r2 = 0
        L11:
            if (r2 == 0) goto L16
            r1.setPlayActivityFeatureName(r2)
        L16:
            return
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r3, r0)
            android.os.Bundle r0 = r2.getArguments()
            if (r0 == 0) goto L12
            java.lang.String r1 = "url"
            java.lang.String r0 = r0.getString(r1)
            goto L13
        L12:
            r0 = 0
        L13:
            r2.f42748c = r0
            r2.invalidateOptionsMenu()
            android.view.View r2 = super.onCreateView(r3, r4, r5)
            return r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentHidden(boolean r1) {
            r0 = this;
            super.onFragmentHidden(r1)
            android.content.Context r1 = r0.getContext()
            if (r1 == 0) goto L10
            com.apple.android.music.concerts.ConcertHubViewModel r0 = r0.t1()
            r0.initUIStates(r1)
        L10:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r3) {
            r2 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.getItemId()
            r1 = 2131364295(0x7f0a09c7, float:1.8348423E38)
            if (r0 != r1) goto L26
            java.lang.String r3 = r2.f42748c
            if (r3 == 0) goto L24
            com.apple.android.music.common.E0 r0 = com.apple.android.music.common.E0.f40437a
            android.content.Context r2 = r2.requireContext()
            java.lang.String r1 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.getClass()
            r0 = 0
            com.apple.android.music.common.E0.b(r2, r3, r0)
        L24:
            r2 = 1
            return r2
        L26:
            boolean r2 = super.onOptionsItemSelected(r3)
            return r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r1 = this;
            super.onResume()
            android.content.Context r0 = r1.getContext()
            if (r0 == 0) goto L10
            com.apple.android.music.concerts.ConcertHubViewModel r1 = r1.t1()
            r1.initUIStates(r0)
        L10:
            return
    }

    public final com.apple.android.music.concerts.ConcertHubViewModel t1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f42746a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.concerts.ConcertHubViewModel r0 = (com.apple.android.music.concerts.ConcertHubViewModel) r0
            return r0
    }
}
