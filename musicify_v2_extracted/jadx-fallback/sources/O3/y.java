package O3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"InlinedApi"})
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.HashMap<O3.y.a, java.util.List<O3.r>> f14585a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f14586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f14587b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f14588c;

        public a(java.lang.String r1, boolean r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f14586a = r1
                r0.f14587b = r2
                r0.f14588c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 == 0) goto L29
                java.lang.Class r2 = r5.getClass()
                java.lang.Class<O3.y$a> r3 = O3.y.a.class
                if (r2 == r3) goto L10
                goto L29
            L10:
                O3.y$a r5 = (O3.y.a) r5
                java.lang.String r2 = r4.f14586a
                java.lang.String r3 = r5.f14586a
                boolean r2 = android.text.TextUtils.equals(r2, r3)
                if (r2 == 0) goto L29
                boolean r2 = r4.f14587b
                boolean r3 = r5.f14587b
                if (r2 != r3) goto L29
                boolean r4 = r4.f14588c
                boolean r5 = r5.f14588c
                if (r4 != r5) goto L29
                return r0
            L29:
                return r1
        }

        public final int hashCode() {
                r5 = this;
                java.lang.String r0 = r5.f14586a
                r1 = 31
                int r0 = J3.C.a(r1, r1, r0)
                boolean r2 = r5.f14587b
                r3 = 1237(0x4d5, float:1.733E-42)
                r4 = 1231(0x4cf, float:1.725E-42)
                if (r2 == 0) goto L12
                r2 = r4
                goto L13
            L12:
                r2 = r3
            L13:
                int r0 = r0 + r2
                int r0 = r0 * r1
                boolean r5 = r5.f14588c
                if (r5 == 0) goto L1a
                r3 = r4
            L1a:
                int r0 = r0 + r3
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends java.lang.Exception {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.media.MediaCodecInfo[] f14590b;

        public c(boolean r1, boolean r2, boolean r3) {
                r0 = this;
                r0.<init>()
                if (r1 != 0) goto Lc
                if (r2 != 0) goto Lc
                if (r3 == 0) goto La
                goto Lc
            La:
                r1 = 0
                goto Ld
            Lc:
                r1 = 1
            Ld:
                r0.f14589a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d<T> {
        int getScore(T r1);
    }

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            O3.y.f14585a = r0
            return
    }

    public static void a(java.lang.String r2, java.util.ArrayList r3) {
            java.lang.String r0 = "audio/raw"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L15
            J3.s r2 = new J3.s
            r2.<init>()
            O3.x r0 = new O3.x
            r0.<init>(r2)
            java.util.Collections.sort(r3, r0)
        L15:
            int r2 = android.os.Build.VERSION.SDK_INT
            r0 = 32
            if (r2 >= r0) goto L3c
            int r2 = r3.size()
            r0 = 1
            if (r2 <= r0) goto L3c
            r2 = 0
            java.lang.Object r0 = r3.get(r2)
            O3.r r0 = (O3.r) r0
            java.lang.String r0 = r0.f14487a
            java.lang.String r1 = "OMX.qti.audio.decoder.flac"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L3c
            java.lang.Object r2 = r3.remove(r2)
            O3.r r2 = (O3.r) r2
            r3.add(r2)
        L3c:
            return
    }

    public static android.media.MediaCodecInfo.CodecProfileLevel b(int r1, int r2) {
            android.media.MediaCodecInfo$CodecProfileLevel r0 = new android.media.MediaCodecInfo$CodecProfileLevel
            r0.<init>()
            r0.profile = r1
            r0.level = r2
            return r0
    }

    public static java.lang.String c(p509z3.r r5) {
            java.lang.String r0 = r5.f86915o
            java.lang.String r1 = "audio/eac3-joc"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Ld
            java.lang.String r5 = "audio/eac3"
            return r5
        Ld:
            java.lang.String r0 = "video/dolby-vision"
            java.lang.String r1 = r5.f86915o
            boolean r0 = r0.equals(r1)
            java.lang.String r2 = "video/hevc"
            r3 = 0
            if (r0 == 0) goto L4f
            android.util.Pair r0 = C3.C0994l.b(r5)
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r0.first
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r4 = 16
            if (r0 == r4) goto L4e
            r4 = 256(0x100, float:3.59E-43)
            if (r0 != r4) goto L31
            goto L4e
        L31:
            r4 = 512(0x200, float:7.17E-43)
            if (r0 != r4) goto L38
            java.lang.String r5 = "video/avc"
            return r5
        L38:
            r4 = 1024(0x400, float:1.435E-42)
            if (r0 != r4) goto L4f
            z3.l r5 = r5.f86883E
            if (r5 == 0) goto L4b
            int r0 = r5.f86779c
            r1 = 6
            if (r0 != r1) goto L4b
            int r5 = r5.f86778b
            r0 = 1
            if (r5 != r0) goto L4b
            return r3
        L4b:
            java.lang.String r5 = "video/av01"
            return r5
        L4e:
            return r2
        L4f:
            java.lang.String r5 = "video/mv-hevc"
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L58
            return r2
        L58:
            return r3
    }

    public static java.lang.String d(android.media.MediaCodecInfo r4, java.lang.String r5, java.lang.String r6) {
            java.lang.String[] r4 = r4.getSupportedTypes()
            int r0 = r4.length
            r1 = 0
        L6:
            if (r1 >= r0) goto L14
            r2 = r4[r1]
            boolean r3 = r2.equalsIgnoreCase(r6)
            if (r3 == 0) goto L11
            return r2
        L11:
            int r1 = r1 + 1
            goto L6
        L14:
            java.lang.String r4 = "video/dolby-vision"
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L3a
            java.lang.String r4 = "OMX.MS.HEVCDV.Decoder"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L27
            java.lang.String r4 = "video/hevcdv"
            return r4
        L27:
            java.lang.String r4 = "OMX.RTK.video.decoder"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L37
            java.lang.String r4 = "OMX.realtek.video.decoder.tunneled"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L8e
        L37:
            java.lang.String r4 = "video/dv_hevc"
            return r4
        L3a:
            java.lang.String r4 = "video/mv-hevc"
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L55
            java.lang.String r4 = "c2.qti.mvhevc.decoder"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L52
            java.lang.String r4 = "c2.qti.mvhevc.decoder.secure"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L8e
        L52:
            java.lang.String r4 = "video/x-mvhevc"
            return r4
        L55:
            java.lang.String r4 = "audio/alac"
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L68
            java.lang.String r4 = "OMX.lge.alac.decoder"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L68
            java.lang.String r4 = "audio/x-lg-alac"
            return r4
        L68:
            java.lang.String r4 = "audio/flac"
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L7b
            java.lang.String r4 = "OMX.lge.flac.decoder"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L7b
            java.lang.String r4 = "audio/x-lg-flac"
            return r4
        L7b:
            java.lang.String r4 = "audio/ac3"
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L8e
            java.lang.String r4 = "OMX.lge.ac3.decoder"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L8e
            java.lang.String r4 = "audio/lg-ac3"
            return r4
        L8e:
            r4 = 0
            return r4
    }

    public static synchronized java.util.List<O3.r> e(java.lang.String r5, boolean r6, boolean r7) throws O3.y.b {
            java.lang.Class<O3.y> r0 = O3.y.class
            monitor-enter(r0)
            O3.y$a r1 = new O3.y$a     // Catch: java.lang.Throwable -> L29
            r1.<init>(r5, r6, r7)     // Catch: java.lang.Throwable -> L29
            java.util.HashMap<O3.y$a, java.util.List<O3.r>> r2 = O3.y.f14585a     // Catch: java.lang.Throwable -> L29
            java.lang.Object r3 = r2.get(r1)     // Catch: java.lang.Throwable -> L29
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L29
            if (r3 == 0) goto L14
            monitor-exit(r0)
            return r3
        L14:
            java.lang.String r3 = "video/mv-hevc"
            boolean r3 = r5.equals(r3)     // Catch: java.lang.Throwable -> L29
            O3.y$c r4 = new O3.y$c     // Catch: java.lang.Throwable -> L29
            r4.<init>(r6, r7, r3)     // Catch: java.lang.Throwable -> L29
            java.util.ArrayList r7 = f(r1, r4)     // Catch: java.lang.Throwable -> L29
            if (r6 == 0) goto L2b
            r7.isEmpty()     // Catch: java.lang.Throwable -> L29
            goto L2b
        L29:
            r5 = move-exception
            goto L37
        L2b:
            a(r5, r7)     // Catch: java.lang.Throwable -> L29
            Uf.E r5 = Uf.E.y(r7)     // Catch: java.lang.Throwable -> L29
            r2.put(r1, r5)     // Catch: java.lang.Throwable -> L29
            monitor-exit(r0)
            return r5
        L37:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L29
            throw r5
    }

    public static java.util.ArrayList f(O3.y.a r17, O3.y.c r18) throws O3.y.b {
            r0 = r17
            r1 = r18
            java.lang.String r2 = "secure-playback"
            java.lang.String r3 = "tunneled-playback"
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Exception -> Lc5
            r4.<init>()     // Catch: java.lang.Exception -> Lc5
            java.lang.String r6 = r0.f14586a     // Catch: java.lang.Exception -> Lc5
            android.media.MediaCodecInfo[] r5 = r1.f14590b     // Catch: java.lang.Exception -> Lc5
            int r13 = r1.f14589a
            if (r5 != 0) goto L20
            android.media.MediaCodecList r5 = new android.media.MediaCodecList     // Catch: java.lang.Exception -> Lc5
            r5.<init>(r13)     // Catch: java.lang.Exception -> Lc5
            android.media.MediaCodecInfo[] r5 = r5.getCodecInfos()     // Catch: java.lang.Exception -> Lc5
            r1.f14590b = r5     // Catch: java.lang.Exception -> Lc5
        L20:
            android.media.MediaCodecInfo[] r5 = r1.f14590b     // Catch: java.lang.Exception -> Lc5
            int r14 = r5.length     // Catch: java.lang.Exception -> Lc5
            r5 = 0
            r15 = r5
        L25:
            if (r15 >= r14) goto Lc4
            android.media.MediaCodecInfo[] r5 = r1.f14590b     // Catch: java.lang.Exception -> Lc5
            if (r5 != 0) goto L36
            android.media.MediaCodecList r5 = new android.media.MediaCodecList     // Catch: java.lang.Exception -> Lc5
            r5.<init>(r13)     // Catch: java.lang.Exception -> Lc5
            android.media.MediaCodecInfo[] r5 = r5.getCodecInfos()     // Catch: java.lang.Exception -> Lc5
            r1.f14590b = r5     // Catch: java.lang.Exception -> Lc5
        L36:
            android.media.MediaCodecInfo[] r5 = r1.f14590b     // Catch: java.lang.Exception -> Lc5
            r5 = r5[r15]     // Catch: java.lang.Exception -> Lc5
            boolean r7 = r5.isAlias()     // Catch: java.lang.Exception -> Lc5
            if (r7 == 0) goto L41
            goto L9b
        L41:
            java.lang.String r7 = r5.getName()     // Catch: java.lang.Exception -> Lc5
            r8 = 1
            boolean r8 = h(r5, r7, r8, r6)     // Catch: java.lang.Exception -> Lc5
            if (r8 != 0) goto L4d
            goto L9b
        L4d:
            r8 = r7
            java.lang.String r7 = d(r5, r8, r6)     // Catch: java.lang.Exception -> Lc5
            if (r7 != 0) goto L55
            goto L9b
        L55:
            r9 = r8
            android.media.MediaCodecInfo$CodecCapabilities r8 = r5.getCapabilitiesForType(r7)     // Catch: java.lang.Exception -> La0
            boolean r10 = r8.isFeatureSupported(r3)     // Catch: java.lang.Exception -> La0
            boolean r11 = r8.isFeatureRequired(r3)     // Catch: java.lang.Exception -> La0
            boolean r12 = r0.f14588c     // Catch: java.lang.Exception -> La0
            if (r12 != 0) goto L68
            if (r11 != 0) goto L9b
        L68:
            if (r12 == 0) goto L6d
            if (r10 != 0) goto L6d
            goto L9b
        L6d:
            boolean r10 = r8.isFeatureSupported(r2)     // Catch: java.lang.Exception -> La0
            boolean r11 = r8.isFeatureRequired(r2)     // Catch: java.lang.Exception -> La0
            boolean r12 = r0.f14587b
            if (r12 != 0) goto L7b
            if (r11 != 0) goto L9b
        L7b:
            if (r12 == 0) goto L80
            if (r10 != 0) goto L80
            goto L9b
        L80:
            r11 = r5
            r5 = r9
            boolean r9 = r11.isHardwareAccelerated()     // Catch: java.lang.Exception -> L9e
            boolean r16 = r11.isSoftwareOnly()     // Catch: java.lang.Exception -> L9e
            boolean r11 = r11.isVendor()     // Catch: java.lang.Exception -> L9e
            if (r12 == r10) goto L91
            goto L9b
        L91:
            r12 = 0
            r10 = r16
            O3.r r8 = O3.r.i(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L9e
            r4.add(r8)     // Catch: java.lang.Exception -> L9e
        L9b:
            int r15 = r15 + 1
            goto L25
        L9e:
            r0 = move-exception
            goto La2
        La0:
            r0 = move-exception
            r5 = r9
        La2:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lc5
            r1.<init>()     // Catch: java.lang.Exception -> Lc5
            java.lang.String r2 = "Failed to query codec "
            r1.append(r2)     // Catch: java.lang.Exception -> Lc5
            r1.append(r5)     // Catch: java.lang.Exception -> Lc5
            java.lang.String r2 = " ("
            r1.append(r2)     // Catch: java.lang.Exception -> Lc5
            r1.append(r7)     // Catch: java.lang.Exception -> Lc5
            java.lang.String r2 = ")"
            r1.append(r2)     // Catch: java.lang.Exception -> Lc5
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lc5
            C3.C1005x.d(r1)     // Catch: java.lang.Exception -> Lc5
            throw r0     // Catch: java.lang.Exception -> Lc5
        Lc4:
            return r4
        Lc5:
            r0 = move-exception
            O3.y$b r1 = new O3.y$b
            java.lang.String r2 = "Failed to query underlying media codecs"
            r1.<init>(r2, r0)
            throw r1
    }

    public static Uf.l0 g(I.W r1, p509z3.r r2, boolean r3, boolean r4) throws O3.y.b {
            java.lang.String r0 = r2.f86915o
            r1.getClass()
            java.util.List r1 = e(r0, r3, r4)
            java.lang.String r2 = c(r2)
            if (r2 != 0) goto L12
            Uf.l0 r2 = Uf.l0.f22820e
            goto L16
        L12:
            java.util.List r2 = e(r2, r3, r4)
        L16:
            Uf.E$a r3 = new Uf.E$a
            r3.<init>()
            r3.e(r1)
            r3.e(r2)
            Uf.l0 r1 = r3.g()
            return r1
    }

    public static boolean h(android.media.MediaCodecInfo r4, java.lang.String r5, boolean r6, java.lang.String r7) {
            boolean r4 = r4.isEncoder()
            r0 = 0
            if (r4 != 0) goto Leb
            if (r6 != 0) goto L13
            java.lang.String r4 = ".secure"
            boolean r4 = r5.endsWith(r4)
            if (r4 == 0) goto L13
            goto Leb
        L13:
            java.lang.String r4 = C3.d0.f1723d
            java.lang.String r6 = "OPD2203"
            boolean r6 = r4.equals(r6)
            if (r6 == 0) goto L41
            java.lang.String r6 = C3.d0.f1722c
            java.lang.String r1 = "OnePlus"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L41
            java.lang.String r6 = android.os.Build.HARDWARE
            java.lang.String r1 = "mt8798"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L41
            java.lang.String r6 = "video/dolby-vision"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L41
            int r6 = C3.d0.f1720a
            r7 = 34
            if (r6 > r7) goto L41
            goto Leb
        L41:
            java.lang.String r6 = C3.d0.f1721b
            java.lang.String r7 = "rosemary"
            boolean r7 = r6.equals(r7)
            r1 = 1
            java.lang.String r2 = "Xiaomi"
            if (r7 == 0) goto L60
            java.lang.String r7 = C3.d0.f1722c
            boolean r7 = r7.equals(r2)
            if (r7 == 0) goto L60
            java.lang.String r7 = "2207117BPG"
            boolean r7 = r4.equals(r7)
            if (r7 == 0) goto L60
            r7 = r1
            goto L61
        L60:
            r7 = r0
        L61:
            java.lang.String r3 = "maltose"
            boolean r6 = r6.equals(r3)
            if (r6 == 0) goto L7a
            java.lang.String r6 = C3.d0.f1722c
            boolean r6 = r6.equals(r2)
            if (r6 == 0) goto L7a
            java.lang.String r6 = "M2101K7BL"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L7a
            goto L7c
        L7a:
            if (r7 == 0) goto Lea
        L7c:
            java.lang.String r4 = "c2.mtk.hevc.decoder"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto Lea
            java.util.UUID r4 = p509z3.C7048k.f86768e     // Catch: java.lang.Exception -> Ld4
            androidx.media3.exoplayer.drm.t r5 = new androidx.media3.exoplayer.drm.t     // Catch: java.lang.Exception -> L8c android.media.UnsupportedSchemeException -> L8e
            r5.<init>(r4)     // Catch: java.lang.Exception -> L8c android.media.UnsupportedSchemeException -> L8e
            goto Lb7
        L8c:
            r5 = move-exception
            goto L90
        L8e:
            r5 = move-exception
            goto L96
        L90:
            androidx.media3.exoplayer.drm.z r6 = new androidx.media3.exoplayer.drm.z     // Catch: androidx.media3.exoplayer.drm.z -> L9c java.lang.Exception -> Ld4
            r6.<init>(r5)     // Catch: androidx.media3.exoplayer.drm.z -> L9c java.lang.Exception -> Ld4
            throw r6     // Catch: androidx.media3.exoplayer.drm.z -> L9c java.lang.Exception -> Ld4
        L96:
            androidx.media3.exoplayer.drm.z r6 = new androidx.media3.exoplayer.drm.z     // Catch: androidx.media3.exoplayer.drm.z -> L9c java.lang.Exception -> Ld4
            r6.<init>(r5)     // Catch: androidx.media3.exoplayer.drm.z -> L9c java.lang.Exception -> Ld4
            throw r6     // Catch: androidx.media3.exoplayer.drm.z -> L9c java.lang.Exception -> Ld4
        L9c:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld4
            java.lang.String r6 = "Failed to instantiate a FrameworkMediaDrm for uuid: "
            r5.<init>(r6)     // Catch: java.lang.Exception -> Ld4
            r5.append(r4)     // Catch: java.lang.Exception -> Ld4
            java.lang.String r4 = "."
            r5.append(r4)     // Catch: java.lang.Exception -> Ld4
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Exception -> Ld4
            C3.C1005x.d(r4)     // Catch: java.lang.Exception -> Ld4
            androidx.media3.exoplayer.drm.n r5 = new androidx.media3.exoplayer.drm.n     // Catch: java.lang.Exception -> Ld4
            r5.<init>()     // Catch: java.lang.Exception -> Ld4
        Lb7:
            java.lang.String r4 = "oemCryptoApiVersion"
            java.lang.String r4 = r5.getPropertyString(r4)     // Catch: java.lang.Exception -> Ld4
            java.lang.String r6 = "version"
            java.lang.String r5 = r5.getPropertyString(r6)     // Catch: java.lang.Exception -> Ld4
            java.lang.String r6 = "16"
            boolean r4 = r4.equals(r6)     // Catch: java.lang.Exception -> Ld4
            if (r4 != 0) goto Leb
            java.lang.String r4 = "16.1."
            boolean r4 = r5.startsWith(r4)     // Catch: java.lang.Exception -> Ld4
            if (r4 != 0) goto Leb
            goto Lea
        Ld4:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "hasUsableDrmInfo(), message: "
            r5.<init>(r6)
            java.lang.String r4 = r4.getMessage()
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            C3.C1005x.d(r4)
        Lea:
            return r1
        Leb:
            return r0
    }
}
