package F8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f4095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f4096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f4097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p514z8.a f4098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f4099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl f4100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public F8.h f4101g;

    public k(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, p514z8.a r14) {
            r9 = this;
            java.lang.String r0 = "keyServerUri"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "keyCertUri"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "keyServerProtocolType"
            kotlin.jvm.internal.l.g(r13, r0)
            r9.<init>()
            r9.f4095a = r11
            r9.f4096b = r12
            r9.f4097c = r13
            r9.f4098d = r14
            java.lang.String r11 = java.io.File.separator
            java.util.Locale r12 = java.util.Locale.ROOT
            java.lang.String r13 = "ROOT"
            kotlin.jvm.internal.l.f(r12, r13)
            java.lang.String r13 = "HLS"
            java.lang.String r12 = r13.toLowerCase(r12)
            java.lang.String r13 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r12, r13)
            java.lang.String r10 = J3.C1334e.a(r10, r11, r12)
            java.lang.String r12 = r14.f87247a
            java.lang.String r10 = J3.C1334e.a(r10, r11, r12)
            r9.f4099e = r10
            com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r0 = new com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl
            com.apple.android.music.playback.player.AppMediaPlayerContext r1 = new com.apple.android.music.playback.player.AppMediaPlayerContext
            r1.<init>()
            r5 = 0
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r7 = 62
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl$Companion r10 = com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl.Companion
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r10 = r10.getInstance()
            r10.isEnhancedAudioEnabled()
            r10.isHlsConfigurationValid()
            boolean r11 = r10.isEnhancedAudioEnabled()
            java.lang.String r12 = "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate"
            if (r11 == 0) goto L76
            boolean r11 = r10.isHlsConfigurationValid()
            if (r11 == 0) goto L76
            java.lang.String r11 = r10.getCertificateUrl()
            java.lang.String r13 = r10.getLicenseServerUrl()
            java.lang.String r10 = r10.getSharedLicenseKeyUri()
            r0.saveInitAssetUrls(r11, r12, r13, r10)
            goto L7f
        L76:
            java.lang.String r10 = "https://s.mzstatic.com/skdtool_2021_certbundle.bin"
            java.lang.String r11 = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/music/fps"
            java.lang.String r13 = "skd://itunes.apple.com/P000000000/s1/e1"
            r0.saveInitAssetUrls(r10, r12, r11, r13)
        L7f:
            r9.f4100f = r0
            return
    }

    public static kotlin.Pair b(java.util.Map r5) {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        Ld:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L37
            java.lang.Object r1 = r5.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            com.apple.android.music.playback.player.HlsFormat r2 = (com.apple.android.music.playback.player.HlsFormat) r2
            java.lang.String r2 = r2.getCodecs()
            java.lang.String r3 = "mp4a.40.2"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto Ld
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            r0.put(r2, r1)
            goto Ld
        L37:
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L44:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L77
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            com.apple.android.music.playback.player.HlsFormat r2 = (com.apple.android.music.playback.player.HlsFormat) r2
            java.lang.String r2 = r2.getAudioGroupId()
            java.lang.String r3 = "downmix"
            r4 = 0
            boolean r3 = Gj.A.F(r2, r3, r4)
            if (r3 != 0) goto L44
            java.lang.String r3 = "binaural"
            boolean r2 = Gj.A.F(r2, r3, r4)
            if (r2 != 0) goto L44
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            r5.put(r2, r1)
            goto L44
        L77:
            java.util.Set r5 = r5.entrySet()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
            boolean r0 = r5.hasNext()
            r1 = 0
            if (r0 != 0) goto L8a
            r0 = r1
            goto Lbd
        L8a:
            java.lang.Object r0 = r5.next()
            boolean r2 = r5.hasNext()
            if (r2 != 0) goto L95
            goto Lbd
        L95:
            r2 = r0
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.playback.player.HlsFormat r2 = (com.apple.android.music.playback.player.HlsFormat) r2
            int r2 = r2.getBitrate()
        La2:
            java.lang.Object r3 = r5.next()
            r4 = r3
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.playback.player.HlsFormat r4 = (com.apple.android.music.playback.player.HlsFormat) r4
            int r4 = r4.getBitrate()
            if (r2 >= r4) goto Lb7
            r0 = r3
            r2 = r4
        Lb7:
            boolean r3 = r5.hasNext()
            if (r3 != 0) goto La2
        Lbd:
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            if (r0 == 0) goto Ld4
            java.lang.Object r5 = r0.getKey()
            android.net.Uri r5 = (android.net.Uri) r5
            if (r5 == 0) goto Ld4
            kotlin.Pair r0 = new kotlin.Pair
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r5, r1)
            return r0
        Ld4:
            return r1
    }

    public static kotlin.Pair c(java.util.Map r5) {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        Ld:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L37
            java.lang.Object r1 = r5.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            com.apple.android.music.playback.player.HlsFormat r2 = (com.apple.android.music.playback.player.HlsFormat) r2
            java.lang.String r2 = r2.getCodecs()
            java.lang.String r3 = "ec+3"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto Ld
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            r0.put(r2, r1)
            goto Ld
        L37:
            java.util.Set r5 = r0.entrySet()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
            boolean r0 = r5.hasNext()
            r1 = 0
            if (r0 != 0) goto L4a
            r0 = r1
            goto L7d
        L4a:
            java.lang.Object r0 = r5.next()
            boolean r2 = r5.hasNext()
            if (r2 != 0) goto L55
            goto L7d
        L55:
            r2 = r0
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.playback.player.HlsFormat r2 = (com.apple.android.music.playback.player.HlsFormat) r2
            int r2 = r2.getBitrate()
        L62:
            java.lang.Object r3 = r5.next()
            r4 = r3
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.playback.player.HlsFormat r4 = (com.apple.android.music.playback.player.HlsFormat) r4
            int r4 = r4.getBitrate()
            if (r2 >= r4) goto L77
            r0 = r3
            r2 = r4
        L77:
            boolean r3 = r5.hasNext()
            if (r3 != 0) goto L62
        L7d:
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            if (r0 == 0) goto L94
            java.lang.Object r5 = r0.getKey()
            android.net.Uri r5 = (android.net.Uri) r5
            if (r5 == 0) goto L94
            kotlin.Pair r0 = new kotlin.Pair
            r1 = 4
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r5, r1)
            return r0
        L94:
            return r1
    }

    public static kotlin.Pair d(java.util.Map r5) {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        Ld:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L40
            java.lang.Object r1 = r5.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            com.apple.android.music.playback.player.HlsFormat r2 = (com.apple.android.music.playback.player.HlsFormat) r2
            java.lang.String r3 = r2.getCodecs()
            java.lang.String r4 = "alac"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto Ld
            r3 = 48000(0xbb80, float:6.7262E-41)
            int r2 = r2.getSampleRate()
            if (r3 >= r2) goto Ld
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            r0.put(r2, r1)
            goto Ld
        L40:
            java.util.Set r5 = r0.entrySet()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
            boolean r0 = r5.hasNext()
            r1 = 0
            if (r0 != 0) goto L53
            r0 = r1
            goto L86
        L53:
            java.lang.Object r0 = r5.next()
            boolean r2 = r5.hasNext()
            if (r2 != 0) goto L5e
            goto L86
        L5e:
            r2 = r0
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.playback.player.HlsFormat r2 = (com.apple.android.music.playback.player.HlsFormat) r2
            int r2 = r2.getSampleRate()
        L6b:
            java.lang.Object r3 = r5.next()
            r4 = r3
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.playback.player.HlsFormat r4 = (com.apple.android.music.playback.player.HlsFormat) r4
            int r4 = r4.getSampleRate()
            if (r2 >= r4) goto L80
            r0 = r3
            r2 = r4
        L80:
            boolean r3 = r5.hasNext()
            if (r3 != 0) goto L6b
        L86:
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            if (r0 == 0) goto L9d
            java.lang.Object r5 = r0.getKey()
            android.net.Uri r5 = (android.net.Uri) r5
            if (r5 == 0) goto L9d
            kotlin.Pair r0 = new kotlin.Pair
            r1 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r5, r1)
            return r0
        L9d:
            return r1
    }

    public static kotlin.Pair e(java.util.Map r5) {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        Ld:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L40
            java.lang.Object r1 = r5.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            com.apple.android.music.playback.player.HlsFormat r2 = (com.apple.android.music.playback.player.HlsFormat) r2
            java.lang.String r3 = r2.getCodecs()
            java.lang.String r4 = "alac"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto Ld
            r3 = 48000(0xbb80, float:6.7262E-41)
            int r2 = r2.getSampleRate()
            if (r3 < r2) goto Ld
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            r0.put(r2, r1)
            goto Ld
        L40:
            java.util.Set r5 = r0.entrySet()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
            boolean r0 = r5.hasNext()
            r1 = 0
            if (r0 != 0) goto L53
            r0 = r1
            goto L86
        L53:
            java.lang.Object r0 = r5.next()
            boolean r2 = r5.hasNext()
            if (r2 != 0) goto L5e
            goto L86
        L5e:
            r2 = r0
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.playback.player.HlsFormat r2 = (com.apple.android.music.playback.player.HlsFormat) r2
            int r2 = r2.getSampleRate()
        L6b:
            java.lang.Object r3 = r5.next()
            r4 = r3
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.playback.player.HlsFormat r4 = (com.apple.android.music.playback.player.HlsFormat) r4
            int r4 = r4.getSampleRate()
            if (r2 <= r4) goto L80
            r0 = r3
            r2 = r4
        L80:
            boolean r3 = r5.hasNext()
            if (r3 != 0) goto L6b
        L86:
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            if (r0 == 0) goto L9d
            java.lang.Object r5 = r0.getKey()
            android.net.Uri r5 = (android.net.Uri) r5
            if (r5 == 0) goto L9d
            kotlin.Pair r0 = new kotlin.Pair
            r1 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r5, r1)
            return r0
        L9d:
            return r1
    }

    public static int f() {
            ja.u0 r0 = p202ja.C5143u0.f60961a
            r0.getClass()
            ja.E0 r0 = p202ja.C5143u0.j()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5143u0.f60962b
            java.lang.Object r0 = r0.d(r2, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L21
            r0 = 0
            boolean r0 = com.apple.android.music.util.AudioDeviceCapabilities.isDolbyAtmosAvailable(r0)
            if (r0 == 0) goto L21
            goto L4b
        L21:
            java.lang.String r0 = p202ja.C5143u0.i()
            java.lang.String r1 = "HIGH_QUALITY"
            boolean r1 = r1.equals(r0)
            r2 = 1
            if (r1 == 0) goto L2f
            return r2
        L2f:
            java.lang.String r1 = "LOSSLESS"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L39
            r0 = 2
            return r0
        L39:
            java.lang.String r1 = "HIGH_RES_LOSSLESS"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L43
            r0 = 3
            return r0
        L43:
            java.lang.String r1 = "DOLBY_ATMOS"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L4d
        L4b:
            r0 = 4
            return r0
        L4d:
            java.lang.String r1 = "DOLBY_AUDIO"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L57
            r0 = 5
            return r0
        L57:
            java.lang.String r1 = "NONE"
            r1.equals(r0)
            return r2
    }

    public static kotlin.Pair g(int r1, java.util.Map r2) {
            r0 = 2
            if (r1 == r0) goto L6a
            r0 = 3
            if (r1 == r0) goto L59
            r0 = 4
            if (r1 == r0) goto Le
            kotlin.Pair r1 = b(r2)
            return r1
        Le:
            java.lang.String r1 = p202ja.C5143u0.i()
            java.lang.String r0 = "HIGH_RES_LOSSLESS"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            if (r1 == 0) goto L31
            kotlin.Pair r1 = c(r2)
            if (r1 != 0) goto L30
            kotlin.Pair r1 = d(r2)
            if (r1 != 0) goto L30
            kotlin.Pair r1 = e(r2)
            if (r1 != 0) goto L30
            kotlin.Pair r1 = b(r2)
        L30:
            return r1
        L31:
            java.lang.String r1 = p202ja.C5143u0.i()
            java.lang.String r0 = "LOSSLESS"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            if (r1 == 0) goto L4e
            kotlin.Pair r1 = c(r2)
            if (r1 != 0) goto L4d
            kotlin.Pair r1 = e(r2)
            if (r1 != 0) goto L4d
            kotlin.Pair r1 = b(r2)
        L4d:
            return r1
        L4e:
            kotlin.Pair r1 = c(r2)
            if (r1 != 0) goto L58
            kotlin.Pair r1 = b(r2)
        L58:
            return r1
        L59:
            kotlin.Pair r1 = d(r2)
            if (r1 != 0) goto L69
            kotlin.Pair r1 = e(r2)
            if (r1 != 0) goto L69
            kotlin.Pair r1 = b(r2)
        L69:
            return r1
        L6a:
            kotlin.Pair r1 = e(r2)
            if (r1 != 0) goto L74
            kotlin.Pair r1 = b(r2)
        L74:
            return r1
    }

    public final void a(F8.h r1) {
            r0 = this;
            java.util.Objects.toString(r1)
            java.io.File r1 = new java.io.File
            java.lang.String r0 = r0.f4099e
            r1.<init>(r0)
            H1.a.h(r1)
            return
    }

    public final java.lang.Object h(com.apple.android.music.playback.player.HlsPlaylistData r13, p150gi.c r14) throws java.lang.RuntimeException {
            r12 = this;
            boolean r0 = r14 instanceof F8.i
            if (r0 == 0) goto L14
            r0 = r14
            F8.i r0 = (F8.i) r0
            int r1 = r0.f4086e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f4086e = r1
        L12:
            r9 = r0
            goto L1a
        L14:
            F8.i r0 = new F8.i
            r0.<init>(r12, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r9.f4084c
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f4086e
            r10 = 3
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L48
            if (r1 == r3) goto L40
            if (r1 == r2) goto L38
            if (r1 != r10) goto L30
            p020ai.r.b(r14)
            goto Ld9
        L30:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L38:
            com.apple.android.music.playback.player.HlsPlaylistData r12 = r9.f4083b
            F8.k r13 = r9.f4082a
            p020ai.r.b(r14)
            goto L94
        L40:
            com.apple.android.music.playback.player.HlsPlaylistData r13 = r9.f4083b
            F8.k r12 = r9.f4082a
            p020ai.r.b(r14)
            goto L5f
        L48:
            p020ai.r.b(r14)
            r9.f4082a = r12
            r9.f4083b = r13
            r9.f4086e = r3
            java.lang.String r14 = r12.f4096b
            java.lang.String r1 = "1"
            com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r3 = r12.f4100f
            java.lang.Object r14 = r3.provisionCertificate(r14, r1, r9)
            if (r14 != r0) goto L5f
            goto Ld8
        L5f:
            r9.f4082a = r12
            r9.f4083b = r13
            r9.f4086e = r2
            r12.getClass()
            java.lang.String r14 = r13.getPreFetchEncryptionKeyUri()
            int r14 = r14.length()
            if (r14 != 0) goto L76
            java.lang.String r14 = "skd://itunes.apple.com/P000000000/s1/e1"
        L74:
            r4 = r14
            goto L7b
        L76:
            java.lang.String r14 = r13.getPreFetchEncryptionKeyUri()
            goto L74
        L7b:
            java.lang.String r6 = r13.getPreFetchEncryptionKeyVersion()
            java.lang.String r7 = r12.f4096b
            r8 = 0
            com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r1 = r12.f4100f
            java.lang.String r2 = "0"
            java.lang.String r3 = r12.f4095a
            java.lang.String r5 = r12.f4097c
            java.lang.Object r14 = r1.provisionLicenseKey(r2, r3, r4, r5, r6, r7, r8, r9)
            if (r14 != r0) goto L91
            goto Ld8
        L91:
            r11 = r13
            r13 = r12
            r12 = r11
        L94:
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r14 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r14
            java.lang.String r1 = r14.getKey()
            int r1 = r1.length()
            if (r1 == 0) goto Lfe
            boolean r14 = r14.requiresRefresh()
            if (r14 != 0) goto Lfe
            r14 = 0
            r9.f4082a = r14
            r9.f4083b = r14
            r9.f4086e = r10
            z8.a r1 = r13.f4098d
            java.lang.String r2 = r1.f87247a
            if (r2 != 0) goto Lb4
            goto Ld6
        Lb4:
            java.lang.String r1 = r1.f87248b
            if (r1 == 0) goto Ld6
            int r1 = r1.length()
            if (r1 != 0) goto Lbf
            goto Ld6
        Lbf:
            java.lang.String r4 = r12.getEncryptionKeyUri()
            java.lang.String r6 = r12.getEncryptionKeyVersion()
            java.lang.String r7 = r13.f4096b
            java.lang.String r8 = r13.f4099e
            com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r1 = r13.f4100f
            java.lang.String r3 = r13.f4095a
            java.lang.String r5 = r13.f4097c
            java.lang.Object r12 = r1.provisionLicenseKey(r2, r3, r4, r5, r6, r7, r8, r9)
            r14 = r12
        Ld6:
            if (r14 != r0) goto Ld9
        Ld8:
            return r0
        Ld9:
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r14 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r14
            if (r14 == 0) goto Lf6
            java.lang.String r12 = r14.getKey()
            int r12 = r12.length()
            if (r12 == 0) goto Lf6
            boolean r12 = r14.requiresRefresh()
            if (r12 != 0) goto Lf6
            boolean r12 = r14.isOffline()
            if (r12 == 0) goto Lf6
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        Lf6:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException
            java.lang.String r13 = "ERROR invalid content key"
            r12.<init>(r13)
            throw r12
        Lfe:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException
            java.lang.String r13 = "ERROR invalid shared key"
            r12.<init>(r13)
            throw r12
    }

    public final java.util.Map<android.net.Uri, com.apple.android.music.playback.player.HlsFormat> i(android.net.Uri r6) {
            r5 = this;
            java.lang.String r0 = java.io.File.separator
            java.lang.String r1 = r6.getLastPathSegment()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r5.f4099e
            r2.append(r3)
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
            r6.toString()
            Ak.G r1 = A8.c.f366a
            java.lang.String r1 = r6.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r2 = 0
            Ak.d r1 = A8.c.a(r1, r2)
            Ak.E r1 = r1.d()
            jk.D r4 = r1.f622a
            boolean r4 = r4.c()
            if (r4 != 0) goto L3e
            F8.h r6 = F8.h.NETWORK_CONSTRAINT_ERROR
            r5.f4101g = r6
            return r2
        L3e:
            T r5 = r1.f623b
            jk.F r5 = (jk.F) r5
            if (r5 == 0) goto L74
            java.lang.String r5 = r5.i()
            java.io.File r1 = new java.io.File
            r1.<init>(r3)
            r1.mkdirs()
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile
            java.lang.String r2 = "rw"
            r1.<init>(r0, r2)
            r2 = 0
            r1.setLength(r2)
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b
            byte[] r0 = r5.getBytes(r0)
            java.lang.String r2 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            r1.write(r0)
            r1.close()
            com.apple.android.music.playback.player.ExoPlayerHlsParser$Companion r0 = com.apple.android.music.playback.player.ExoPlayerHlsParser.Companion
            java.util.Map r5 = r0.getVariantsFromHlsMasterPlaylist(r6, r5)
            return r5
        L74:
            return r2
    }

    public final com.apple.android.music.playback.player.HlsPlaylistData j(android.net.Uri r7) {
            r6 = this;
            java.lang.String r0 = java.io.File.separator
            java.lang.String r1 = r7.getLastPathSegment()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r6.f4099e
            r2.append(r3)
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
            r7.toString()
            Ak.G r1 = A8.c.f366a
            java.lang.String r1 = r7.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r2 = 0
            Ak.d r1 = A8.c.a(r1, r2)
            Ak.E r1 = r1.d()
            jk.D r4 = r1.f622a
            boolean r4 = r4.c()
            if (r4 != 0) goto L3e
            F8.h r7 = F8.h.NETWORK_CONSTRAINT_ERROR
            r6.f4101g = r7
            return r2
        L3e:
            T r1 = r1.f623b
            jk.F r1 = (jk.F) r1
            if (r1 == 0) goto L7b
            java.lang.String r1 = r1.i()
            java.io.File r4 = new java.io.File
            r4.<init>(r3)
            r4.mkdirs()
            java.io.RandomAccessFile r3 = new java.io.RandomAccessFile
            java.lang.String r4 = "rw"
            r3.<init>(r0, r4)
            r4 = 0
            r3.setLength(r4)
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b
            byte[] r0 = r1.getBytes(r0)
            java.lang.String r4 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r0, r4)
            r3.write(r0)
            r3.close()
            com.apple.android.music.playback.player.ExoPlayerHlsParser$Companion r0 = com.apple.android.music.playback.player.ExoPlayerHlsParser.Companion
            com.apple.android.music.playback.player.HlsPlaylistData r7 = r0.getPlaylistFromHlsPlaylist(r7, r1)
            if (r7 != 0) goto L7a
            F8.h r7 = F8.h.STORE_ERROR
            r6.f4101g = r7
            return r2
        L7a:
            return r7
        L7b:
            return r2
    }

    public final java.lang.Object k(p150gi.c r13) {
            r12 = this;
            boolean r0 = r13 instanceof F8.j
            if (r0 == 0) goto L13
            r0 = r13
            F8.j r0 = (F8.j) r0
            int r1 = r0.f4094h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4094h = r1
            goto L18
        L13:
            F8.j r0 = new F8.j
            r0.<init>(r12, r13)
        L18:
            java.lang.Object r13 = r0.f4092f
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f4094h
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            com.apple.android.music.playback.player.HlsPlaylistData r12 = r0.f4091e
            java.lang.Integer r1 = r0.f4090d
            android.net.Uri r2 = r0.f4089c
            android.net.Uri r3 = r0.f4088b
            F8.k r0 = r0.f4087a
            p020ai.r.b(r13)     // Catch: java.lang.Exception -> L34
            r4 = r12
            r12 = r0
            goto Lce
        L34:
            r12 = r0
            goto L13f
        L37:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3f:
            p020ai.r.b(r13)
            z8.a r13 = r12.f4098d
            java.lang.String r13 = r13.f87260o
            if (r13 != 0) goto L52
            F8.h r13 = F8.h.STORE_ERROR     // Catch: java.lang.Exception -> L13f
            r12.f4101g = r13     // Catch: java.lang.Exception -> L13f
            r12.a(r13)     // Catch: java.lang.Exception -> L13f
            kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L13f
            return r12
        L52:
            android.net.Uri r13 = android.net.Uri.parse(r13)     // Catch: java.lang.Exception -> L13f
            java.util.Map r2 = r12.i(r13)     // Catch: java.lang.Exception -> L13f
            if (r2 != 0) goto L66
            F8.h r13 = F8.h.RETRY_ITEM     // Catch: java.lang.Exception -> L13f
            r12.f4101g = r13     // Catch: java.lang.Exception -> L13f
            r12.a(r13)     // Catch: java.lang.Exception -> L13f
            kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L13f
            return r12
        L66:
            int r4 = f()     // Catch: java.lang.Exception -> L13f
            r5 = -1
            if (r4 != r5) goto L77
            F8.h r13 = F8.h.RETRY_DIFFERENT_FLAVOR     // Catch: java.lang.Exception -> L13f
            r12.f4101g = r13     // Catch: java.lang.Exception -> L13f
            r12.a(r13)     // Catch: java.lang.Exception -> L13f
            kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L13f
            return r12
        L77:
            kotlin.Pair r2 = g(r4, r2)     // Catch: java.lang.Exception -> L13f
            r4 = 0
            if (r2 == 0) goto L85
            java.lang.Object r5 = r2.getFirst()     // Catch: java.lang.Exception -> L13f
            android.net.Uri r5 = (android.net.Uri) r5     // Catch: java.lang.Exception -> L13f
            goto L86
        L85:
            r5 = r4
        L86:
            if (r2 == 0) goto L8f
            java.lang.Object r2 = r2.getSecond()     // Catch: java.lang.Exception -> L13f
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.Exception -> L13f
            goto L90
        L8f:
            r2 = r4
        L90:
            if (r5 != 0) goto L9c
            F8.h r13 = F8.h.STORE_ERROR     // Catch: java.lang.Exception -> L13f
            r12.f4101g = r13     // Catch: java.lang.Exception -> L13f
            r12.a(r13)     // Catch: java.lang.Exception -> L13f
            kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L13f
            return r12
        L9c:
            if (r2 != 0) goto La8
            F8.h r13 = F8.h.STORE_ERROR     // Catch: java.lang.Exception -> L13f
            r12.f4101g = r13     // Catch: java.lang.Exception -> L13f
            r12.a(r13)     // Catch: java.lang.Exception -> L13f
            kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L13f
            return r12
        La8:
            com.apple.android.music.playback.player.HlsPlaylistData r4 = r12.j(r5)     // Catch: java.lang.Exception -> L13f
            if (r4 != 0) goto Lb8
            F8.h r13 = F8.h.RETRY_ITEM     // Catch: java.lang.Exception -> L13f
            r12.f4101g = r13     // Catch: java.lang.Exception -> L13f
            r12.a(r13)     // Catch: java.lang.Exception -> L13f
            kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L13f
            return r12
        Lb8:
            r0.f4087a = r12     // Catch: java.lang.Exception -> L13f
            r0.f4088b = r13     // Catch: java.lang.Exception -> L13f
            r0.f4089c = r5     // Catch: java.lang.Exception -> L13f
            r0.f4090d = r2     // Catch: java.lang.Exception -> L13f
            r0.f4091e = r4     // Catch: java.lang.Exception -> L13f
            r0.f4094h = r3     // Catch: java.lang.Exception -> L13f
            java.lang.Object r0 = r12.h(r4, r0)     // Catch: java.lang.Exception -> L13f
            if (r0 != r1) goto Lcb
            return r1
        Lcb:
            r3 = r13
            r1 = r2
            r2 = r5
        Lce:
            z8.a r13 = r12.f4098d     // Catch: java.lang.Exception -> L13f
            java.lang.String r0 = r12.f4099e
            r13.f87256j = r0     // Catch: java.lang.Exception -> L13f
            java.lang.String r3 = r3.getLastPathSegment()     // Catch: java.lang.Exception -> L13f
            r13.f87261p = r3     // Catch: java.lang.Exception -> L13f
            java.lang.String r3 = r4.getFileName()     // Catch: java.lang.Exception -> L13f
            r13.f87255i = r3     // Catch: java.lang.Exception -> L13f
            java.lang.String r3 = r4.getFileDownloadUri()     // Catch: java.lang.Exception -> L13f
            r13.f87253g = r3     // Catch: java.lang.Exception -> L13f
            long r3 = r4.getFileSize()     // Catch: java.lang.Exception -> L13f
            r13.f87254h = r3     // Catch: java.lang.Exception -> L13f
            int r3 = r1.intValue()     // Catch: java.lang.Exception -> L13f
            switch(r3) {
                case -1: goto L108;
                case 0: goto L105;
                case 1: goto L102;
                case 2: goto Lff;
                case 3: goto Lfc;
                case 4: goto Lf9;
                case 5: goto Lf6;
                default: goto Lf3;
            }     // Catch: java.lang.Exception -> L13f
        Lf3:
            com.apple.android.music.playback.model.AudioQuality r3 = com.apple.android.music.playback.model.AudioQuality.HIGH_QUALITY     // Catch: java.lang.Exception -> L13f
            goto L10a
        Lf6:
            com.apple.android.music.playback.model.AudioQuality r3 = com.apple.android.music.playback.model.AudioQuality.DOLBY_AUDIO     // Catch: java.lang.Exception -> L13f
            goto L10a
        Lf9:
            com.apple.android.music.playback.model.AudioQuality r3 = com.apple.android.music.playback.model.AudioQuality.DOLBY_ATMOS     // Catch: java.lang.Exception -> L13f
            goto L10a
        Lfc:
            com.apple.android.music.playback.model.AudioQuality r3 = com.apple.android.music.playback.model.AudioQuality.HIGH_RES_LOSSLESS     // Catch: java.lang.Exception -> L13f
            goto L10a
        Lff:
            com.apple.android.music.playback.model.AudioQuality r3 = com.apple.android.music.playback.model.AudioQuality.LOSSLESS     // Catch: java.lang.Exception -> L13f
            goto L10a
        L102:
            com.apple.android.music.playback.model.AudioQuality r3 = com.apple.android.music.playback.model.AudioQuality.HIGH_QUALITY     // Catch: java.lang.Exception -> L13f
            goto L10a
        L105:
            com.apple.android.music.playback.model.AudioQuality r3 = com.apple.android.music.playback.model.AudioQuality.HIGH_EFFICIENCY     // Catch: java.lang.Exception -> L13f
            goto L10a
        L108:
            com.apple.android.music.playback.model.AudioQuality r3 = com.apple.android.music.playback.model.AudioQuality.NONE     // Catch: java.lang.Exception -> L13f
        L10a:
            java.util.Objects.toString(r3)     // Catch: java.lang.Exception -> L13f
            r13.l = r3     // Catch: java.lang.Exception -> L13f
            com.apple.android.music.playback.util.HlsDownloadInfo r4 = new com.apple.android.music.playback.util.HlsDownloadInfo     // Catch: java.lang.Exception -> L13f
            java.lang.String r5 = r12.f4099e     // Catch: java.lang.Exception -> L13f
            java.lang.String r3 = r13.f87261p     // Catch: java.lang.Exception -> L13f
            java.lang.String r6 = ""
            if (r3 != 0) goto L11a
            r3 = r6
        L11a:
            java.lang.String r2 = r2.getLastPathSegment()     // Catch: java.lang.Exception -> L13f
            if (r2 != 0) goto L122
            r7 = r6
            goto L123
        L122:
            r7 = r2
        L123:
            java.lang.String r2 = r13.f87255i     // Catch: java.lang.Exception -> L13f
            if (r2 != 0) goto L129
            r8 = r6
            goto L12a
        L129:
            r8 = r2
        L12a:
            int r9 = r1.intValue()     // Catch: java.lang.Exception -> L13f
            long r10 = r13.f87254h     // Catch: java.lang.Exception -> L13f
            r6 = r3
            r4.<init>(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L13f
            com.apple.android.music.playback.util.HlsDownloadInfo$Companion r13 = com.apple.android.music.playback.util.HlsDownloadInfo.Companion     // Catch: java.lang.Exception -> L13f
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> L13f
            r1.<init>(r0)     // Catch: java.lang.Exception -> L13f
            r13.serializing(r1, r4)     // Catch: java.lang.Exception -> L13f
            goto L146
        L13f:
            F8.h r13 = F8.h.RETRY_ITEM
            r12.f4101g = r13
            r12.a(r13)
        L146:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
