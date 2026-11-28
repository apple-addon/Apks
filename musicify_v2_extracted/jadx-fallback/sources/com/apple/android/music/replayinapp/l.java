package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f48520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.replayinapp.b f48521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<java.lang.String, java.lang.String, kotlin.Unit> f48522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N8.d f48523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> f48524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> f48525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p456wa.B0 f48526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p456wa.E0 f48527h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<com.apple.android.music.replayinapp.a, android.os.Bundle, kotlin.Unit> f48528j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.replayinapp.data.ReplayRoomData, kotlin.Unit> f48529k;

    public l(java.util.ArrayList r1, com.apple.android.music.replayinapp.b r2, p308oi.p r3, N8.d r4, p308oi.q r5, p308oi.q r6, p456wa.B0 r7, p456wa.E0 r8, p308oi.p r9, p308oi.l r10) {
            r0 = this;
            r0.<init>()
            r0.f48520a = r1
            r0.f48521b = r2
            r0.f48522c = r3
            r0.f48523d = r4
            r0.f48524e = r5
            r0.f48525f = r6
            r0.f48526g = r7
            r0.f48527h = r8
            r0.f48528j = r9
            r0.f48529k = r10
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(U.InterfaceC2404d r31, java.lang.Integer r32, p506z0.InterfaceC6988n r33, java.lang.Integer r34) {
            r30 = this;
            r0 = r30
            r2 = r31
            U.d r2 = (U.InterfaceC2404d) r2
            r3 = r32
            java.lang.Number r3 = (java.lang.Number) r3
            int r6 = r3.intValue()
            r13 = r33
            z0.n r13 = (p506z0.InterfaceC6988n) r13
            r3 = r34
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "$this$items"
            kotlin.jvm.internal.l.g(r2, r4)
            r2 = r3 & 48
            if (r2 != 0) goto L2f
            boolean r2 = r13.e(r6)
            if (r2 == 0) goto L2c
            r2 = 32
            goto L2e
        L2c:
            r2 = 16
        L2e:
            r3 = r3 | r2
        L2f:
            r2 = r3 & 145(0x91, float:2.03E-43)
            r5 = 144(0x90, float:2.02E-43)
            if (r2 != r5) goto L41
            boolean r2 = r13.j()
            if (r2 != 0) goto L3c
            goto L41
        L3c:
            r13.I()
            goto L61c
        L41:
            java.util.ArrayList r2 = r0.f48520a
            java.lang.Object r2 = r2.get(r6)
            r8 = r2
            java.lang.String r8 = (java.lang.String) r8
            int r2 = r8.hashCode()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            O0.i$a r14 = O0.i.a.f14365a
            r7 = -1865828127(0xffffffff90c9b8e1, float:-7.956537E-29)
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> r11 = r0.f48525f
            com.apple.android.music.replayinapp.b r9 = r0.f48521b
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, android.os.Bundle, kotlin.Unit> r12 = r0.f48524e
            N8.d r15 = r0.f48523d
            r26 = 0
            r10 = 0
            if (r2 == r7) goto L114
            r7 = 516576965(0x1eca56c5, float:2.1423469E-20)
            if (r2 == r7) goto L85
            r7 = 1117905926(0x42a1e406, float:80.94536)
            if (r2 == r7) goto L6f
        L6c:
            r2 = r10
            goto L11d
        L6f:
            java.lang.String r2 = "minutes_listened"
            boolean r2 = r8.equals(r2)
            if (r2 != 0) goto L78
            goto L6c
        L78:
            r0 = -215767164(0xfffffffff323a784, float:-1.2966034E31)
            r13.P(r0)
            r13.J()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L61c
        L85:
            java.lang.String r2 = "highlight_reel"
            boolean r2 = r8.equals(r2)
            if (r2 == 0) goto L6c
            r1 = -217134543(0xfffffffff30eca31, float:-1.1312974E31)
            r13.P(r1)
            com.apple.android.music.replayinapp.b$d r9 = (com.apple.android.music.replayinapp.b.d) r9
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r9.f48502b
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r1.getMeta()
            if (r1 == 0) goto La2
            com.apple.android.music.mediaapi.models.internals.HighlightReel r1 = r1.getHighlightReel()
            goto La3
        La2:
            r1 = r10
        La3:
            if (r1 == 0) goto Laa
            java.lang.String r2 = r1.getUrl()
            goto Lab
        Laa:
            r2 = r10
        Lab:
            if (r1 == 0) goto L10d
            if (r2 == 0) goto L10d
            java.lang.String r8 = r1.getTitle()
            java.lang.String r9 = r1.getCtaTitle()
            java.util.Map r1 = r1.getArtwork()
            if (r1 == 0) goto Lcd
            java.lang.String r3 = "mobileFlavor"
            java.lang.Object r1 = r1.get(r3)
            com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork r1 = (com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork) r1
            if (r1 == 0) goto Lcd
            java.lang.String r1 = r1.getUrl()
            r11 = r1
            goto Lce
        Lcd:
            r11 = r10
        Lce:
            oi.p<java.lang.String, java.lang.String, kotlin.Unit> r12 = r0.f48522c
            r14 = 0
            r7 = 0
            r29 = r10
            r10 = r2
            r2 = r29
            p456wa.C6680h.a(r7, r8, r9, r10, r11, r12, r13, r14)
            r0 = 2132019348(0x7f140894, float:1.9677028E38)
            java.lang.String r0 = O1.q.s(r13, r0)
            r1 = 1239949160(0x49e81f68, float:1901549.0)
            r13.P(r1)
            boolean r1 = r13.O(r0)
            boolean r3 = r13.O(r8)
            r1 = r1 | r3
            boolean r3 = r13.C(r15)
            r1 = r1 | r3
            java.lang.Object r3 = r13.A()
            if (r1 != 0) goto Lfd
            if (r3 != r5) goto L105
        Lfd:
            wa.e0 r3 = new wa.e0
            r3.<init>(r0, r8, r15, r2)
            r13.t(r3)
        L105:
            oi.p r3 = (p308oi.p) r3
            r13.J()
            p506z0.V.g(r0, r3, r13)
        L10d:
            r13.J()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L61c
        L114:
            r2 = r10
            java.lang.String r7 = "playlists"
            boolean r7 = r8.equals(r7)
            if (r7 != 0) goto L50a
        L11d:
            r7 = -212974312(0xfffffffff34e4518, float:-1.6342385E31)
            r13.P(r7)
            com.apple.android.music.replayinapp.b$d r9 = (com.apple.android.music.replayinapp.b.d) r9
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r9.f48502b
            java.util.Map r7 = r7.getViews()
            if (r7 == 0) goto L136
            java.lang.Object r7 = r7.get(r8)
            r10 = r7
            com.apple.android.music.mediaapi.models.internals.Relationship r10 = (com.apple.android.music.mediaapi.models.internals.Relationship) r10
            r7 = r10
            goto L137
        L136:
            r7 = r2
        L137:
            if (r7 == 0) goto L145
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r7.getEntities()
            if (r9 == 0) goto L145
            java.util.List r10 = p042bi.n.m0(r9)
            r9 = r10
            goto L146
        L145:
            r9 = r2
        L146:
            r10 = r9
            java.util.Collection r10 = (java.util.Collection) r10
            if (r10 == 0) goto L503
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L153
            goto L503
        L153:
            wa.B0 r10 = r0.f48526g
            java.lang.String r2 = r10.getId()
            java.lang.String r1 = "-"
            java.lang.String r1 = J3.C1334e.a(r2, r1, r8)
            java.lang.String r2 = "top-genres"
            boolean r2 = r8.equals(r2)
            wa.E0 r4 = r0.f48527h
            r33 = r1
            oi.p<com.apple.android.music.replayinapp.a, android.os.Bundle, kotlin.Unit> r1 = r0.f48528j
            if (r2 == 0) goto L1ec
            r2 = -212798108(0xfffffffff350f564, float:-1.6555403E31)
            r13.P(r2)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            r2 = r10
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r8 = r9.iterator()
        L17f:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L19d
            java.lang.Object r9 = r8.next()
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
            if (r9 == 0) goto L196
            java.lang.String r9 = r9.getGenreName()
            goto L197
        L196:
            r9 = 0
        L197:
            if (r9 == 0) goto L17f
            r10.add(r9)
            goto L17f
        L19d:
            java.lang.String r9 = r7.getTitle()
            int r2 = r2.getYear()
            java.util.List<android.graphics.Bitmap> r11 = r4.f81883a
            r4 = 1240079349(0x49ea1bf5, float:1917822.6)
            r13.P(r4)
            boolean r4 = r13.C(r7)
            r8 = r3 & 112(0x70, float:1.57E-43)
            r12 = 32
            if (r8 != r12) goto L1b9
            r8 = 1
            goto L1bb
        L1b9:
            r8 = r26
        L1bb:
            r4 = r4 | r8
            boolean r8 = r13.O(r1)
            r4 = r4 | r8
            java.lang.Object r8 = r13.A()
            if (r4 != 0) goto L1c9
            if (r8 != r5) goto L1d1
        L1c9:
            wa.Z r8 = new wa.Z
            r8.<init>(r1, r7, r6)
            r13.t(r8)
        L1d1:
            r12 = r8
            oi.a r12 = (p308oi.a) r12
            r13.J()
            r8 = 0
            r29 = r7
            r7 = r2
            r2 = r29
            p456wa.N0.b(r7, r8, r9, r10, r11, r12, r13)
            r13.J()
            r28 = r3
            r4 = r5
            r1 = r14
            r3 = r15
        L1e8:
            r5 = r33
            goto L4ae
        L1ec:
            r2 = r10
            java.lang.String r10 = "year-summary-comparison"
            boolean r10 = r8.equals(r10)
            if (r10 == 0) goto L2ae
            r8 = -211592828(0xfffffffff3635984, float:-1.8012497E31)
            r13.P(r8)
            if (r7 == 0) goto L20f
            com.apple.android.music.mediaapi.models.internals.Meta r8 = r7.getMeta()
            if (r8 == 0) goto L20f
            com.apple.android.music.mediaapi.models.internals.Comparison[] r8 = r8.getComparisonOrder()
            if (r8 == 0) goto L20f
            java.util.List r10 = p042bi.n.m0(r8)
            r8 = r10
            goto L210
        L20f:
            r8 = 0
        L210:
            r10 = r8
            java.util.Collection r10 = (java.util.Collection) r10
            if (r10 == 0) goto L21b
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L222
        L21b:
            r28 = r3
            r4 = r7
            r1 = r14
            r3 = r15
            goto L2a7
        L222:
            java.lang.String r10 = r7.getTitle()
            r11 = r10
            int r10 = r2.getYear()
            r2 = r11
            java.util.List<android.graphics.Bitmap> r11 = r4.f81883a
            r31 = r2
            r2 = 1240125034(0x49eace6a, float:1923533.2)
            r13.P(r2)
            boolean r2 = r13.C(r7)
            r34 = r2
            r2 = r3 & 112(0x70, float:1.57E-43)
            r28 = r3
            r3 = 32
            if (r2 != r3) goto L246
            r3 = 1
            goto L248
        L246:
            r3 = r26
        L248:
            r3 = r34 | r3
            boolean r16 = r13.O(r12)
            r3 = r3 | r16
            r34 = r3
            java.lang.Object r3 = r13.A()
            if (r34 != 0) goto L25a
            if (r3 != r5) goto L262
        L25a:
            wa.a0 r3 = new wa.a0
            r3.<init>(r12, r7, r6)
            r13.t(r3)
        L262:
            oi.l r3 = (p308oi.l) r3
            r13.J()
            r12 = 1240143018(0x49eb14aa, float:1925781.2)
            r13.P(r12)
            boolean r12 = r13.C(r7)
            r34 = r3
            r3 = 32
            if (r2 != r3) goto L279
            r2 = 1
            goto L27b
        L279:
            r2 = r26
        L27b:
            r2 = r2 | r12
            boolean r3 = r13.O(r1)
            r2 = r2 | r3
            java.lang.Object r3 = r13.A()
            if (r2 != 0) goto L289
            if (r3 != r5) goto L291
        L289:
            K.j1 r3 = new K.j1
            r3.<init>(r1, r7, r6)
            r13.t(r3)
        L291:
            oi.l r3 = (p308oi.l) r3
            r13.J()
            java.util.List<android.graphics.Bitmap> r12 = r4.f81884b
            r16 = 0
            r4 = r7
            r1 = r14
            r7 = r31
            r14 = r3
            r3 = r15
            r15 = r13
            r13 = r34
            p456wa.C6703v.d(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r13 = r15
        L2a7:
            r13.J()
            r2 = r4
            r4 = r5
            goto L1e8
        L2ae:
            r28 = r3
            r4 = r7
            r1 = r14
            r3 = r15
            r7 = -209531359(0xfffffffff382ce21, float:-2.072691E31)
            r13.P(r7)
            r7 = r6
            java.lang.String r6 = r4.getHref()
            java.lang.Object r10 = p042bi.v.d0(r9)
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            if (r10 == 0) goto L2cb
            java.lang.String r10 = r10.getType()
            goto L2cc
        L2cb:
            r10 = 0
        L2cc:
            com.apple.android.music.mediaapi.models.Type r14 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r14 = r14.getType()
            boolean r14 = kotlin.jvm.internal.l.c(r10, r14)
            if (r14 != 0) goto L2f4
            com.apple.android.music.mediaapi.models.Type r14 = com.apple.android.music.mediaapi.models.Type.SONG_PERIOD_SUMMARIES
            java.lang.String r14 = r14.getType()
            boolean r14 = kotlin.jvm.internal.l.c(r10, r14)
            if (r14 != 0) goto L2f4
            com.apple.android.music.mediaapi.models.Type r14 = com.apple.android.music.mediaapi.models.Type.MONTHLY_SONG_PERIOD_SUMMARIES
            java.lang.String r14 = r14.getType()
            boolean r10 = kotlin.jvm.internal.l.c(r10, r14)
            if (r10 == 0) goto L2f1
            goto L2f4
        L2f1:
            r14 = r26
            goto L2f5
        L2f4:
            r14 = 1
        L2f5:
            java.lang.String r15 = r4.getTitle()
            int r10 = r8.hashCode()
            r34 = r4
            java.lang.String r4 = "top-songs"
            r16 = r7
            java.lang.String r7 = "top-songs-for-months"
            r31 = r10
            java.lang.String r10 = "top-song-by-month"
            switch(r31) {
                case -1313771642: goto L39c;
                case -448024928: goto L38e;
                case -174341928: goto L380;
                case 254178921: goto L372;
                case 764474398: goto L366;
                case 1173460170: goto L35a;
                case 1248171831: goto L34c;
                case 1443874443: goto L33d;
                case 1482131860: goto L32e;
                case 1659122397: goto L322;
                case 1704312668: goto L310;
                default: goto L30c;
            }
        L30c:
            r31 = r14
            goto L3a4
        L310:
            r31 = r14
            java.lang.String r14 = "top-albums"
            boolean r14 = r8.equals(r14)
            if (r14 != 0) goto L31c
            goto L3a4
        L31c:
            W8.c r14 = W8.c.f24807b
        L31e:
            r17 = r14
            goto L3ac
        L322:
            r31 = r14
            java.lang.String r14 = "achieved-milestones"
            boolean r14 = r8.equals(r14)
            if (r14 != 0) goto L349
            goto L3a4
        L32e:
            r31 = r14
            java.lang.String r14 = "top-artists"
            boolean r14 = r8.equals(r14)
            if (r14 != 0) goto L33a
            goto L3a4
        L33a:
            W8.c r14 = W8.c.f24810d
            goto L31e
        L33d:
            r31 = r14
            java.lang.String r14 = "achieved-and-in-progress-milestones"
            boolean r14 = r8.equals(r14)
            if (r14 != 0) goto L349
            goto L3a4
        L349:
            W8.c r14 = W8.c.f24810d
            goto L31e
        L34c:
            r31 = r14
            java.lang.String r14 = "top-stations"
            boolean r14 = r8.equals(r14)
            if (r14 != 0) goto L357
            goto L3a4
        L357:
            W8.c r14 = W8.c.f24807b
            goto L31e
        L35a:
            r31 = r14
            boolean r14 = r8.equals(r10)
            if (r14 != 0) goto L363
            goto L3a4
        L363:
            W8.c r14 = W8.c.f24804a
            goto L31e
        L366:
            r31 = r14
            boolean r14 = r8.equals(r7)
            if (r14 != 0) goto L36f
            goto L3a4
        L36f:
            W8.c r14 = W8.c.f24804a
            goto L31e
        L372:
            r31 = r14
            java.lang.String r14 = "top-playlists"
            boolean r14 = r8.equals(r14)
            if (r14 != 0) goto L37d
            goto L3a4
        L37d:
            W8.c r14 = W8.c.f24807b
            goto L31e
        L380:
            r31 = r14
            java.lang.String r14 = "top-artist-by-month"
            boolean r14 = r8.equals(r14)
            if (r14 != 0) goto L38b
            goto L3a4
        L38b:
            W8.c r14 = W8.c.f24807b
            goto L31e
        L38e:
            r31 = r14
            java.lang.String r14 = "top-album-by-month"
            boolean r14 = r8.equals(r14)
            if (r14 != 0) goto L399
            goto L3a4
        L399:
            W8.c r14 = W8.c.f24807b
            goto L31e
        L39c:
            r31 = r14
            boolean r14 = r8.equals(r4)
            if (r14 != 0) goto L3a8
        L3a4:
            W8.c r14 = W8.c.f24810d
            goto L31e
        L3a8:
            W8.c r14 = W8.c.f24804a
            goto L31e
        L3ac:
            int r14 = r8.hashCode()
            r18 = r15
            r15 = -1313771642(0xffffffffb1b16f86, float:-5.1640567E-9)
            if (r14 == r15) goto L3d0
            r4 = 764474398(0x2d90f41e, float:1.6479314E-11)
            if (r14 == r4) goto L3c9
            r4 = 1173460170(0x45f194ca, float:7730.5986)
            if (r14 == r4) goto L3c2
            goto L3d6
        L3c2:
            boolean r4 = r8.equals(r10)
            if (r4 != 0) goto L3d8
            goto L3d6
        L3c9:
            boolean r4 = r8.equals(r7)
            if (r4 == 0) goto L3d6
            goto L3d8
        L3d0:
            boolean r4 = r8.equals(r4)
            if (r4 != 0) goto L3d8
        L3d6:
            r14 = 1
            goto L3da
        L3d8:
            r4 = 4
            r14 = r4
        L3da:
            r4 = 1240191027(0x49ebd033, float:1931782.4)
            r13.P(r4)
            boolean r4 = r13.C(r9)
            boolean r7 = r13.O(r6)
            r4 = r4 | r7
            boolean r2 = r13.C(r2)
            r2 = r2 | r4
            boolean r4 = r13.O(r8)
            r2 = r2 | r4
            r15 = r28 & 112(0x70, float:1.57E-43)
            r4 = 32
            if (r15 != r4) goto L3fb
            r7 = 1
            goto L3fd
        L3fb:
            r7 = r26
        L3fd:
            r2 = r2 | r7
            oi.l<com.apple.android.music.replayinapp.data.ReplayRoomData, kotlin.Unit> r7 = r0.f48529k
            boolean r7 = r13.O(r7)
            r2 = r2 | r7
            java.lang.Object r7 = r13.A()
            if (r2 != 0) goto L40d
            if (r7 != r5) goto L40f
        L40d:
            r2 = r4
            goto L417
        L40f:
            r2 = r34
            r32 = r14
            r6 = r16
            r14 = r5
            goto L42e
        L417:
            wa.b0 r4 = new wa.b0
            wa.B0 r7 = r0.f48526g
            oi.l<com.apple.android.music.replayinapp.data.ReplayRoomData, kotlin.Unit> r10 = r0.f48529k
            r2 = r34
            r32 = r14
            r14 = r5
            r5 = r9
            r9 = r16
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r6 = r9
            r9 = r5
            r13.t(r4)
            r7 = r4
        L42e:
            oi.a r7 = (p308oi.a) r7
            r13.J()
            r4 = 1240251771(0x49ecbd7b, float:1939375.4)
            r13.P(r4)
            boolean r4 = r13.C(r2)
            r5 = 32
            if (r15 != r5) goto L443
            r5 = 1
            goto L445
        L443:
            r5 = r26
        L445:
            r4 = r4 | r5
            boolean r5 = r13.O(r12)
            r4 = r4 | r5
            java.lang.Object r5 = r13.A()
            if (r4 != 0) goto L453
            if (r5 != r14) goto L45b
        L453:
            wa.c0 r5 = new wa.c0
            r5.<init>(r12, r2, r6)
            r13.t(r5)
        L45b:
            r19 = r5
            oi.q r19 = (p308oi.q) r19
            r13.J()
            r4 = 1240272768(0x49ed0f80, float:1942000.0)
            r13.P(r4)
            boolean r4 = r13.O(r11)
            java.lang.Object r5 = r13.A()
            if (r4 != 0) goto L474
            if (r5 != r14) goto L47c
        L474:
            wa.d0 r5 = new wa.d0
            r5.<init>(r11)
            r13.t(r5)
        L47c:
            r20 = r5
            oi.p r20 = (p308oi.p) r20
            r13.J()
            r24 = 0
            r25 = 35085(0x890d, float:4.9165E-41)
            r8 = r18
            r18 = r7
            r7 = 0
            r5 = r9
            r9 = 0
            r4 = r14
            r14 = 0
            r11 = r17
            r17 = 0
            r21 = 0
            r23 = 0
            r15 = r31
            r12 = r32
            r16 = r33
            r10 = r5
            r22 = r13
            r13 = r31
            Sb.I4.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r5 = r16
            r13 = r22
            r13.J()
        L4ae:
            z0.E1 r7 = Rb.n.f17008c
            java.lang.Object r7 = r13.y(r7)
            bc.l r7 = (p036bc.l) r7
            float r7 = r7.f35823h
            O0.i r1 = S.C2062f1.f(r1, r7)
            E1.M.c(r1, r13)
            if (r3 == 0) goto L503
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            r7 = 1240289543(0x49ed5107, float:1944096.9)
            r13.P(r7)
            boolean r7 = r13.O(r5)
            r8 = r28 & 112(0x70, float:1.57E-43)
            r12 = 32
            if (r8 != r12) goto L4d8
            r27 = 1
            goto L4da
        L4d8:
            r27 = r26
        L4da:
            r7 = r7 | r27
            boolean r8 = r13.C(r2)
            r7 = r7 | r8
            boolean r3 = r13.C(r3)
            r3 = r3 | r7
            java.lang.Object r7 = r13.A()
            if (r3 != 0) goto L4ee
            if (r7 != r4) goto L4fb
        L4ee:
            wa.f0 r4 = new wa.f0
            r9 = 0
            N8.d r8 = r0.f48523d
            r7 = r2
            r4.<init>(r5, r6, r7, r8, r9)
            r13.t(r4)
            r7 = r4
        L4fb:
            oi.p r7 = (p308oi.p) r7
            r13.J()
            p506z0.V.f(r5, r1, r7, r13)
        L503:
            r13.J()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L61c
        L50a:
            r28 = r3
            r4 = r5
            r1 = r14
            r3 = r15
            r0 = -215380191(0xfffffffff3298f21, float:-1.3433856E31)
            r13.P(r0)
            com.apple.android.music.replayinapp.b$d r9 = (com.apple.android.music.replayinapp.b.d) r9
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r9.f48502b
            java.util.Map r0 = r0.getRelationships()
            java.lang.String r2 = "playlist"
            if (r0 == 0) goto L535
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L535
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r0.getMeta()
            if (r0 == 0) goto L535
            java.lang.String r10 = r0.getTitle()
            r8 = r10
            goto L536
        L535:
            r8 = 0
        L536:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r9.f48502b
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto L551
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L551
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto L551
            java.util.List r10 = p042bi.n.m0(r0)
            goto L552
        L551:
            r10 = 0
        L552:
            r0 = r10
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L617
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L55f
            goto L617
        L55f:
            W8.c r0 = W8.c.full
            r2 = 1240001206(0x49e8eab6, float:1908054.8)
            r13.P(r2)
            boolean r2 = r13.O(r8)
            r5 = r28 & 112(0x70, float:1.57E-43)
            r7 = 32
            if (r5 != r7) goto L573
            r7 = 1
            goto L575
        L573:
            r7 = r26
        L575:
            r2 = r2 | r7
            boolean r7 = r13.O(r12)
            r2 = r2 | r7
            java.lang.Object r7 = r13.A()
            if (r2 != 0) goto L583
            if (r7 != r4) goto L58b
        L583:
            wa.Y r7 = new wa.Y
            r7.<init>(r12, r8, r6)
            r13.t(r7)
        L58b:
            r19 = r7
            oi.q r19 = (p308oi.q) r19
            r13.J()
            r2 = 1240019792(0x49e93350, float:1910378.0)
            r13.P(r2)
            boolean r2 = r13.O(r11)
            java.lang.Object r7 = r13.A()
            if (r2 != 0) goto L5a7
            if (r7 != r4) goto L5a5
            goto L5a7
        L5a5:
            r2 = 1
            goto L5b0
        L5a7:
            k8.f r7 = new k8.f
            r2 = 1
            r7.<init>(r11, r2)
            r13.t(r7)
        L5b0:
            r20 = r7
            oi.p r20 = (p308oi.p) r20
            r13.J()
            r24 = 6
            r25 = 39885(0x9bcd, float:5.5891E-41)
            r7 = 0
            r9 = 0
            r12 = 0
            r22 = r13
            r13 = 0
            r14 = 0
            r15 = 0
            java.lang.String r16 = "seeAll"
            r17 = 0
            r18 = 0
            r21 = 0
            r23 = 196608(0x30000, float:2.75506E-40)
            r11 = r0
            Sb.I4.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r13 = r22
            r0 = 2131166679(0x7f0705d7, float:1.794761E38)
            float r0 = E1.M.f(r13, r0)
            O0.i r0 = S.C2062f1.f(r1, r0)
            E1.M.c(r0, r13)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r1 = 1240031296(0x49e96040, float:1911816.0)
            r13.P(r1)
            r12 = 32
            if (r5 != r12) goto L5f2
            r1 = r2
            goto L5f4
        L5f2:
            r1 = r26
        L5f4:
            boolean r2 = r13.O(r8)
            r1 = r1 | r2
            boolean r2 = r13.C(r3)
            r1 = r1 | r2
            java.lang.Object r2 = r13.A()
            if (r1 != 0) goto L606
            if (r2 != r4) goto L60f
        L606:
            wa.g0 r2 = new wa.g0
            r1 = 0
            r2.<init>(r6, r8, r3, r1)
            r13.t(r2)
        L60f:
            oi.p r2 = (p308oi.p) r2
            r13.J()
            p506z0.V.g(r0, r2, r13)
        L617:
            r13.J()
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L61c:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
