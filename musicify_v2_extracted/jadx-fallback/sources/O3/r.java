package O3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f14487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f14488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f14489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.media.MediaCodecInfo.CodecCapabilities f14490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f14491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f14492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f14493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f14494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f14495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f14497k;
    public float l;

    public r(java.lang.String r1, java.lang.String r2, java.lang.String r3, android.media.MediaCodecInfo.CodecCapabilities r4, boolean r5, boolean r6, boolean r7, boolean r8, boolean r9, boolean r10) {
            r0 = this;
            r0.<init>()
            r1.getClass()
            r0.f14487a = r1
            r0.f14488b = r2
            r0.f14489c = r3
            r0.f14490d = r4
            r0.f14493g = r5
            r0.f14491e = r8
            r0.f14492f = r9
            r0.f14494h = r10
            boolean r1 = p509z3.A.m(r2)
            r0.f14495i = r1
            r1 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r0.l = r1
            r1 = -1
            r0.f14496j = r1
            r0.f14497k = r1
            return
    }

    public static boolean a(android.media.MediaCodecInfo.VideoCapabilities r3, int r4, int r5, double r6) {
            int r0 = r3.getWidthAlignment()
            int r1 = r3.getHeightAlignment()
            android.graphics.Point r2 = new android.graphics.Point
            int r4 = C3.d0.g(r4, r0)
            int r4 = r4 * r0
            int r5 = C3.d0.g(r5, r1)
            int r5 = r5 * r1
            r2.<init>(r4, r5)
            int r4 = r2.x
            int r5 = r2.y
            r0 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 == 0) goto L4c
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 >= 0) goto L28
            goto L4c
        L28:
            double r6 = java.lang.Math.floor(r6)
            boolean r0 = r3.areSizeAndRateSupported(r4, r5, r6)
            if (r0 != 0) goto L33
            goto L4a
        L33:
            android.util.Range r3 = r3.getAchievableFrameRatesFor(r4, r5)
            if (r3 != 0) goto L3a
            goto L48
        L3a:
            java.lang.Comparable r3 = r3.getUpper()
            java.lang.Double r3 = (java.lang.Double) r3
            double r3 = r3.doubleValue()
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 > 0) goto L4a
        L48:
            r3 = 1
            return r3
        L4a:
            r3 = 0
            return r3
        L4c:
            boolean r3 = r3.isSizeSupported(r4, r5)
            return r3
    }

    public static O3.r i(java.lang.String r11, java.lang.String r12, java.lang.String r13, android.media.MediaCodecInfo.CodecCapabilities r14, boolean r15, boolean r16, boolean r17, boolean r18) {
            O3.r r0 = new O3.r
            r1 = 0
            r2 = 1
            if (r14 == 0) goto L10
            java.lang.String r3 = "adaptive-playback"
            boolean r3 = r14.isFeatureSupported(r3)
            if (r3 == 0) goto L10
            r8 = r2
            goto L11
        L10:
            r8 = r1
        L11:
            if (r14 == 0) goto L19
            java.lang.String r3 = "tunneled-playback"
            boolean r3 = r14.isFeatureSupported(r3)
        L19:
            if (r18 != 0) goto L28
            if (r14 == 0) goto L26
            java.lang.String r3 = "secure-playback"
            boolean r3 = r14.isFeatureSupported(r3)
            if (r3 == 0) goto L26
            goto L28
        L26:
            r9 = r1
            goto L29
        L28:
            r9 = r2
        L29:
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 35
            if (r3 < r4) goto L6f
            if (r14 == 0) goto L6f
            java.lang.String r3 = "detached-surface"
            boolean r3 = r14.isFeatureSupported(r3)
            if (r3 == 0) goto L6f
            java.lang.String r3 = android.os.Build.MANUFACTURER
            java.lang.String r4 = "Xiaomi"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L6f
            java.lang.String r4 = "OPPO"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L6f
            java.lang.String r4 = "realme"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L6f
            java.lang.String r4 = "motorola"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L6f
            java.lang.String r4 = "LENOVO"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L64
            goto L6f
        L64:
            r10 = r2
            r1 = r11
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r2 = r12
            goto L79
        L6f:
            r10 = r1
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r1 = r11
        L79:
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    public final I3.C1285f b(p509z3.r r10, p509z3.r r11) {
            r9 = this;
            java.lang.String r0 = r10.f86915o
            java.lang.String r1 = r11.f86915o
            boolean r0 = java.util.Objects.equals(r0, r1)
            r1 = 0
            if (r0 != 0) goto Le
            r0 = 8
            goto Lf
        Le:
            r0 = r1
        Lf:
            boolean r2 = r9.f14495i
            if (r2 == 0) goto Lee
            int r2 = r10.f86879A
            int r3 = r11.f86879A
            if (r2 == r3) goto L1b
            r0 = r0 | 1024(0x400, float:1.435E-42)
        L1b:
            int r2 = r10.w
            int r3 = r10.f86922v
            int r4 = r11.w
            int r5 = r11.f86922v
            if (r3 != r5) goto L27
            if (r2 == r4) goto L28
        L27:
            r1 = 1
        L28:
            boolean r6 = r9.f14491e
            if (r6 != 0) goto L30
            if (r1 == 0) goto L30
            r0 = r0 | 512(0x200, float:7.17E-43)
        L30:
            z3.l r6 = r10.f86883E
            z3.l r7 = r11.f86883E
            boolean r8 = java.util.Objects.equals(r6, r7)
            if (r8 != 0) goto L48
            boolean r6 = p509z3.C7049l.e(r6)
            if (r6 == 0) goto L46
            boolean r6 = p509z3.C7049l.e(r7)
            if (r6 != 0) goto L48
        L46:
            r0 = r0 | 2048(0x800, float:2.87E-42)
        L48:
            java.lang.String r6 = android.os.Build.MODEL
            java.lang.String r7 = "SM-T230"
            boolean r6 = r6.startsWith(r7)
            if (r6 == 0) goto L64
            java.lang.String r6 = "OMX.MARVELL.VIDEO.HW.CODA7542DECODER"
            java.lang.String r7 = r9.f14487a
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L64
            boolean r6 = r10.b(r11)
            if (r6 != 0) goto L64
            r0 = r0 | 2
        L64:
            r6 = -1
            int r7 = r10.f86923x
            if (r7 == r6) goto L79
            int r8 = r10.f86924y
            if (r8 == r6) goto L79
            int r6 = r11.f86923x
            if (r7 != r6) goto L79
            int r6 = r11.f86924y
            if (r8 != r6) goto L79
            if (r1 == 0) goto L79
            r0 = r0 | 2
        L79:
            java.lang.String r1 = r11.f86915o
            if (r0 != 0) goto L9f
            java.lang.String r6 = "video/dolby-vision"
            boolean r6 = java.util.Objects.equals(r1, r6)
            if (r6 == 0) goto L9f
            android.util.Pair r6 = C3.C0994l.b(r10)
            android.util.Pair r7 = C3.C0994l.b(r11)
            if (r6 == 0) goto L9d
            if (r7 == 0) goto L9d
            java.lang.Object r6 = r6.first
            java.lang.Integer r6 = (java.lang.Integer) r6
            java.lang.Object r7 = r7.first
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L9f
        L9d:
            r0 = r0 | 2
        L9f:
            boolean r6 = r9.f14492f
            if (r6 == 0) goto Ld1
            java.lang.String r6 = "video/avc"
            boolean r1 = java.util.Objects.equals(r1, r6)
            if (r1 != 0) goto Lac
            goto Ld1
        Lac:
            if (r3 != r5) goto Ld1
            if (r2 == r4) goto Lb1
            goto Ld1
        Lb1:
            android.util.Pair r1 = C3.C0994l.b(r10)
            android.util.Pair r2 = C3.C0994l.b(r11)
            if (r1 == 0) goto Ld1
            if (r2 == 0) goto Ld1
            java.lang.Object r2 = r2.second
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.lang.Object r1 = r1.second
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            if (r2 <= r1) goto Ld1
            r0 = r0 | 2
        Ld1:
            if (r0 != 0) goto Le9
            I3.f r1 = new I3.f
            boolean r0 = r10.b(r11)
            if (r0 == 0) goto Lde
            r0 = 3
        Ldc:
            r5 = r0
            goto Le0
        Lde:
            r0 = 2
            goto Ldc
        Le0:
            r6 = 0
            java.lang.String r2 = r9.f14487a
            r3 = r10
            r4 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        Le9:
            r4 = r10
            r5 = r11
        Leb:
            r7 = r0
            goto L199
        Lee:
            r4 = r10
            r5 = r11
            int r10 = r4.f86885G
            int r11 = r5.f86885G
            if (r10 == r11) goto Lf8
            r0 = r0 | 4096(0x1000, float:5.74E-42)
        Lf8:
            int r10 = r4.f86886H
            int r11 = r5.f86886H
            if (r10 == r11) goto L100
            r0 = r0 | 8192(0x2000, float:1.148E-41)
        L100:
            int r10 = r4.f86887I
            int r11 = r5.f86887I
            if (r10 == r11) goto L108
            r0 = r0 | 16384(0x4000, float:2.2959E-41)
        L108:
            java.lang.String r10 = r9.f14488b
            if (r0 != 0) goto L15e
            java.lang.String r11 = "audio/mp4a-latm"
            boolean r11 = r10.equals(r11)
            java.lang.String r1 = "audio/ac4"
            if (r11 != 0) goto L11c
            boolean r11 = r10.equals(r1)
            if (r11 == 0) goto L15e
        L11c:
            android.util.Pair r11 = C3.C0994l.b(r4)
            android.util.Pair r2 = C3.C0994l.b(r5)
            if (r11 == 0) goto L15e
            if (r2 == 0) goto L15e
            java.lang.Object r3 = r11.first
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.Object r6 = r2.first
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r7 = 42
            if (r3 != r7) goto L148
            if (r6 != r7) goto L148
            I3.f r2 = new I3.f
            r6 = 3
            r7 = 0
            java.lang.String r3 = r9.f14487a
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
        L148:
            boolean r1 = r10.equals(r1)
            if (r1 == 0) goto L15e
            boolean r11 = r11.equals(r2)
            if (r11 == 0) goto L15e
            I3.f r2 = new I3.f
            r6 = 3
            r7 = 0
            java.lang.String r3 = r9.f14487a
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
        L15e:
            if (r0 != 0) goto L17a
            java.lang.String r11 = "audio/eac3-joc"
            boolean r11 = r10.equals(r11)
            if (r11 != 0) goto L170
            java.lang.String r11 = "audio/eac3"
            boolean r11 = r10.equals(r11)
            if (r11 == 0) goto L17a
        L170:
            I3.f r2 = new I3.f
            r6 = 3
            r7 = 0
            java.lang.String r3 = r9.f14487a
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
        L17a:
            boolean r11 = r4.b(r5)
            if (r11 != 0) goto L182
            r0 = r0 | 32
        L182:
            java.lang.String r11 = "audio/opus"
            boolean r10 = r11.equals(r10)
            if (r10 == 0) goto L18d
            r10 = r0 | 2
            r0 = r10
        L18d:
            if (r0 != 0) goto Leb
            I3.f r2 = new I3.f
            r6 = 1
            r7 = 0
            java.lang.String r3 = r9.f14487a
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
        L199:
            I3.f r2 = new I3.f
            java.lang.String r3 = r9.f14487a
            r6 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
    }

    public final boolean c(android.content.Context r26, p509z3.r r27, boolean r28) {
            r25 = this;
            r0 = r25
            r1 = r27
            r4 = 3
            android.util.Pair r7 = C3.C0994l.b(r1)
            java.lang.String r8 = r0.f14489c
            java.lang.String r9 = "video/hevc"
            java.lang.String r11 = r1.f86915o
            if (r11 == 0) goto Leb
            java.lang.String r12 = "video/mv-hevc"
            boolean r13 = r11.equals(r12)
            if (r13 == 0) goto Leb
            java.lang.String r13 = p509z3.A.n(r8)
            boolean r12 = r13.equals(r12)
            if (r12 == 0) goto L27
        L23:
            r18 = 1
            goto L1ea
        L27:
            boolean r12 = r13.equals(r9)
            if (r12 == 0) goto Leb
            java.util.HashMap<O3.y$a, java.util.List<O3.r>> r7 = O3.y.f14585a
            java.util.List<byte[]> r7 = r1.f86918r
            r12 = 0
        L32:
            int r13 = r7.size()
            if (r12 >= r13) goto Lcf
            java.lang.Object r13 = r7.get(r12)
            byte[] r13 = (byte[]) r13
            int r14 = r13.length
            if (r14 <= r4) goto Lc8
            boolean[] r15 = new boolean[r4]
            Uf.E$b r16 = Uf.E.f22670b
            Uf.E$a r2 = new Uf.E$a
            r2.<init>()
            r6 = 0
        L4b:
            int r3 = r13.length
            if (r6 >= r3) goto L60
            int r3 = r13.length
            int r3 = D3.g.b(r13, r6, r3, r15)
            int r6 = r13.length
            if (r3 == r6) goto L5d
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            r2.c(r6)
        L5d:
            int r6 = r3 + 3
            goto L4b
        L60:
            Uf.l0 r2 = r2.g()
            r3 = 0
        L65:
            int r6 = r2.f22822d
            if (r3 >= r6) goto Lc8
            java.lang.Object r6 = r2.get(r3)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int r6 = r6 + r4
            if (r6 >= r14) goto Lc2
            D3.i r6 = new D3.i
            java.lang.Object r15 = r2.get(r3)
            java.lang.Integer r15 = (java.lang.Integer) r15
            int r15 = r15.intValue()
            int r15 = r15 + r4
            r6.<init>(r13, r15, r14)
            D3.g$b r15 = D3.g.f(r6)
            int r5 = r15.f2563a
            r10 = 33
            if (r5 != r10) goto Lc2
            int r5 = r15.f2564b
            if (r5 != 0) goto Lc2
            r2 = 4
            r6.j(r2)
            int r2 = r6.e(r4)
            r6.i()
            r3 = 1
            r5 = 0
            D3.g$c r2 = D3.g.g(r6, r3, r2, r5)
            int[] r3 = r2.f2570e
            int r4 = r2.f2571f
            int r6 = r2.f2566a
            boolean r7 = r2.f2567b
            int r10 = r2.f2568c
            int r2 = r2.f2569d
            r22 = r2
            r23 = r3
            r24 = r4
            r19 = r6
            r20 = r7
            r21 = r10
            java.lang.String r2 = C3.C0994l.a(r19, r20, r21, r22, r23, r24)
            goto Ld1
        Lc2:
            r5 = 0
            r18 = 1
            int r3 = r3 + 1
            goto L65
        Lc8:
            r5 = 0
            r18 = 1
            int r12 = r12 + 1
            goto L32
        Lcf:
            r5 = 0
            r2 = r5
        Ld1:
            if (r2 != 0) goto Ld6
            r2 = r5
            r5 = -1
            goto Le9
        Ld6:
            java.lang.String r3 = r2.trim()
            int r4 = C3.d0.f1720a
            java.lang.String r4 = "\\."
            r5 = -1
            java.lang.String[] r3 = r3.split(r4, r5)
            z3.l r4 = r1.f86883E
            android.util.Pair r2 = C3.C0994l.c(r2, r3, r4)
        Le9:
            r7 = r2
            goto Lec
        Leb:
            r5 = -1
        Lec:
            if (r7 != 0) goto Lf0
            goto L23
        Lf0:
            java.lang.Object r2 = r7.first
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.lang.Object r3 = r7.second
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "video/dolby-vision"
            boolean r4 = r4.equals(r11)
            r6 = 8
            java.lang.String r7 = r0.f14488b
            if (r4 == 0) goto L13e
            r7.getClass()
            int r4 = r7.hashCode()
            switch(r4) {
                case -1662735862: goto L12b;
                case -1662541442: goto L122;
                case 1331836730: goto L117;
                default: goto L116;
            }
        L116:
            goto L135
        L117:
            java.lang.String r4 = "video/avc"
            boolean r4 = r7.equals(r4)
            if (r4 != 0) goto L120
            goto L135
        L120:
            r5 = 2
            goto L135
        L122:
            boolean r4 = r7.equals(r9)
            if (r4 != 0) goto L129
            goto L135
        L129:
            r5 = 1
            goto L135
        L12b:
            java.lang.String r4 = "video/av01"
            boolean r4 = r7.equals(r4)
            if (r4 != 0) goto L134
            goto L135
        L134:
            r5 = 0
        L135:
            switch(r5) {
                case 0: goto L13c;
                case 1: goto L13c;
                case 2: goto L139;
                default: goto L138;
            }
        L138:
            goto L13e
        L139:
            r2 = r6
        L13a:
            r3 = 0
            goto L13e
        L13c:
            r2 = 2
            goto L13a
        L13e:
            boolean r4 = r0.f14495i
            java.lang.String r5 = "audio/ac4"
            if (r4 != 0) goto L150
            boolean r4 = r7.equals(r5)
            if (r4 != 0) goto L150
            r4 = 42
            if (r2 == r4) goto L150
            goto L23
        L150:
            android.media.MediaCodecInfo$CodecCapabilities r4 = r0.f14490d
            if (r4 == 0) goto L158
            android.media.MediaCodecInfo$CodecProfileLevel[] r10 = r4.profileLevels
            if (r10 != 0) goto L15c
        L158:
            r10 = 0
            android.media.MediaCodecInfo$CodecProfileLevel[] r11 = new android.media.MediaCodecInfo.CodecProfileLevel[r10]
            r10 = r11
        L15c:
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L1b2
            int r5 = r10.length
            if (r5 != 0) goto L1b2
            if (r4 == 0) goto L172
            android.media.MediaCodecInfo$AudioCapabilities r4 = r4.getAudioCapabilities()
            if (r4 == 0) goto L172
            int r4 = r4.getMaxInputChannelCount()
            goto L173
        L172:
            r4 = 2
        L173:
            r5 = 18
            if (r4 <= r5) goto L179
            r6 = 16
        L179:
            android.content.pm.PackageManager r4 = r26.getPackageManager()
            java.lang.String r5 = "android.hardware.type.automotive"
            boolean r4 = r4.hasSystemFeature(r5)
            r5 = 1026(0x402, float:1.438E-42)
            if (r4 == 0) goto L191
            android.media.MediaCodecInfo$CodecProfileLevel r4 = O3.y.b(r5, r6)
            android.media.MediaCodecInfo$CodecProfileLevel[] r4 = new android.media.MediaCodecInfo.CodecProfileLevel[]{r4}
        L18f:
            r10 = r4
            goto L1b2
        L191:
            r4 = 257(0x101, float:3.6E-43)
            android.media.MediaCodecInfo$CodecProfileLevel r4 = O3.y.b(r4, r6)
            r10 = 513(0x201, float:7.19E-43)
            android.media.MediaCodecInfo$CodecProfileLevel r10 = O3.y.b(r10, r6)
            r11 = 514(0x202, float:7.2E-43)
            android.media.MediaCodecInfo$CodecProfileLevel r11 = O3.y.b(r11, r6)
            android.media.MediaCodecInfo$CodecProfileLevel r5 = O3.y.b(r5, r6)
            r12 = 1028(0x404, float:1.44E-42)
            android.media.MediaCodecInfo$CodecProfileLevel r6 = O3.y.b(r12, r6)
            android.media.MediaCodecInfo$CodecProfileLevel[] r4 = new android.media.MediaCodecInfo.CodecProfileLevel[]{r4, r10, r11, r5, r6}
            goto L18f
        L1b2:
            int r4 = r10.length
            r5 = 0
        L1b4:
            if (r5 >= r4) goto L1ee
            r6 = r10[r5]
            int r11 = r6.profile
            if (r11 != r2) goto L1c3
            int r6 = r6.level
            if (r6 >= r3) goto L1c7
            if (r28 != 0) goto L1c3
            goto L1c7
        L1c3:
            r6 = 2
        L1c4:
            r18 = 1
            goto L1eb
        L1c7:
            boolean r6 = r9.equals(r7)
            if (r6 == 0) goto L1e4
            r6 = 2
            if (r6 != r2) goto L1e5
            java.lang.String r11 = android.os.Build.DEVICE
            java.lang.String r12 = "sailfish"
            boolean r12 = r12.equals(r11)
            if (r12 != 0) goto L1e2
            java.lang.String r12 = "marlin"
            boolean r11 = r12.equals(r11)
            if (r11 == 0) goto L1e5
        L1e2:
            r11 = 1
            goto L1e6
        L1e4:
            r6 = 2
        L1e5:
            r11 = 0
        L1e6:
            if (r11 != 0) goto L1c4
            goto L23
        L1ea:
            return r18
        L1eb:
            int r5 = r5 + 1
            goto L1b4
        L1ee:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "codec.profileLevel, "
            r2.<init>(r3)
            java.lang.String r1 = r1.f86912k
            r2.append(r1)
            java.lang.String r1 = ", "
            r2.append(r1)
            r2.append(r8)
            java.lang.String r1 = r2.toString()
            r0.h(r1)
            r17 = 0
            return r17
    }

    public final boolean d(p509z3.r r3) {
            r2 = this;
            java.lang.String r0 = r3.f86915o
            java.lang.String r1 = "audio/flac"
            boolean r0 = java.util.Objects.equals(r0, r1)
            if (r0 == 0) goto L23
            int r3 = r3.f86887I
            r0 = 22
            if (r3 != r0) goto L23
            int r3 = android.os.Build.VERSION.SDK_INT
            r0 = 34
            if (r3 >= r0) goto L23
            java.lang.String r2 = r2.f14487a
            java.lang.String r3 = "c2.android.flac.decoder"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L21
            goto L23
        L21:
            r2 = 0
            return r2
        L23:
            r2 = 1
            return r2
    }

    public final boolean e(android.content.Context r8, p509z3.r r9) {
            r7 = this;
            java.lang.String r0 = r9.f86915o
            java.lang.String r1 = r7.f14488b
            boolean r0 = r1.equals(r0)
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L19
            java.lang.String r0 = O3.y.c(r9)
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L17
            goto L19
        L17:
            r0 = r3
            goto L1a
        L19:
            r0 = r2
        L1a:
            if (r0 != 0) goto L1d
            goto L2a
        L1d:
            boolean r8 = r7.c(r8, r9, r2)
            if (r8 != 0) goto L24
            goto L2a
        L24:
            boolean r8 = r7.d(r9)
            if (r8 != 0) goto L2b
        L2a:
            return r3
        L2b:
            boolean r8 = r7.f14495i
            if (r8 == 0) goto L41
            int r8 = r9.f86922v
            if (r8 <= 0) goto L13a
            int r0 = r9.w
            if (r0 > 0) goto L39
            goto L13a
        L39:
            float r9 = r9.f86925z
            double r1 = (double) r9
            boolean r7 = r7.g(r8, r0, r1)
            return r7
        L41:
            android.media.MediaCodecInfo$CodecCapabilities r8 = r7.f14490d
            r0 = -1
            int r4 = r9.f86886H
            if (r4 == r0) goto L74
            if (r8 != 0) goto L50
            java.lang.String r8 = "sampleRate.caps"
            r7.h(r8)
            return r3
        L50:
            android.media.MediaCodecInfo$AudioCapabilities r5 = r8.getAudioCapabilities()
            if (r5 != 0) goto L5c
            java.lang.String r8 = "sampleRate.aCaps"
            r7.h(r8)
            return r3
        L5c:
            boolean r5 = r5.isSampleRateSupported(r4)
            if (r5 != 0) goto L74
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "sampleRate.support, "
            r8.<init>(r9)
            r8.append(r4)
            java.lang.String r8 = r8.toString()
            r7.h(r8)
            return r3
        L74:
            int r9 = r9.f86885G
            if (r9 == r0) goto L13a
            if (r8 != 0) goto L80
            java.lang.String r8 = "channelCount.caps"
            r7.h(r8)
            return r3
        L80:
            android.media.MediaCodecInfo$AudioCapabilities r8 = r8.getAudioCapabilities()
            if (r8 != 0) goto L8c
            java.lang.String r8 = "channelCount.aCaps"
            r7.h(r8)
            return r3
        L8c:
            int r8 = r8.getMaxInputChannelCount()
            if (r8 > r2) goto L126
            if (r8 <= 0) goto L96
            goto L126
        L96:
            java.lang.String r0 = "audio/mpeg"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L126
            java.lang.String r0 = "audio/3gpp"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L126
            java.lang.String r0 = "audio/amr-wb"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L126
            java.lang.String r0 = "audio/mp4a-latm"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L126
            java.lang.String r0 = "audio/vorbis"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L126
            java.lang.String r0 = "audio/opus"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L126
            java.lang.String r0 = "audio/raw"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L126
            java.lang.String r0 = "audio/flac"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L126
            java.lang.String r0 = "audio/g711-alaw"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L126
            java.lang.String r0 = "audio/g711-mlaw"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L126
            java.lang.String r0 = "audio/gsm"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lef
            goto L126
        Lef:
            java.lang.String r0 = "audio/ac3"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lf9
            r0 = 6
            goto L106
        Lf9:
            java.lang.String r0 = "audio/eac3"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L104
            r0 = 16
            goto L106
        L104:
            r0 = 30
        L106:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "AssumedMaxChannelAdjustment: "
            r1.<init>(r4)
            java.lang.String r4 = r7.f14487a
            java.lang.String r5 = ", ["
            java.lang.String r6 = " to "
            J3.B.e(r1, r4, r5, r8, r6)
            r1.append(r0)
            java.lang.String r8 = "]"
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            C3.C1005x.g(r8)
            r8 = r0
        L126:
            if (r8 >= r9) goto L13a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "channelCount.support, "
            r8.<init>(r0)
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.h(r8)
            return r3
        L13a:
            return r2
    }

    public final boolean f(p509z3.r r2) {
            r1 = this;
            boolean r0 = r1.f14495i
            if (r0 == 0) goto L7
            boolean r1 = r1.f14491e
            return r1
        L7:
            android.util.Pair r1 = C3.C0994l.b(r2)
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r1.first
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r2 = 42
            if (r1 != r2) goto L1b
            r1 = 1
            return r1
        L1b:
            r1 = 0
            return r1
    }

    public final boolean g(int r18, int r19, double r20) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r5 = 0
            android.media.MediaCodecInfo$CodecCapabilities r6 = r0.f14490d
            if (r6 != 0) goto L13
            java.lang.String r1 = "sizeAndRate.caps"
            r0.h(r1)
            return r5
        L13:
            java.lang.String r7 = "c2.mtk.avc.decoder.secure"
            java.lang.String r8 = r0.f14487a
            boolean r7 = r7.equalsIgnoreCase(r8)
            java.lang.String r9 = "@"
            java.lang.String r10 = "x"
            if (r7 != 0) goto L29
            java.lang.String r7 = "OMX.sprd.h264.decoder.secure"
            boolean r7 = r7.equalsIgnoreCase(r8)
            if (r7 == 0) goto L48
        L29:
            r11 = 4629137466983448576(0x403e000000000000, double:30.0)
            int r7 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r7 <= 0) goto L48
            java.lang.String r6 = "sizeAndRate.workaround, "
            java.lang.String r7 = " "
            java.lang.StringBuilder r1 = J3.G.c(r6, r1, r8, r7, r10)
            r1.append(r2)
            r1.append(r9)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.h(r1)
            return r5
        L48:
            android.media.MediaCodecInfo$VideoCapabilities r6 = r6.getVideoCapabilities()
            if (r6 != 0) goto L54
            java.lang.String r1 = "sizeAndRate.vCaps"
            r0.h(r1)
            return r5
        L54:
            int r7 = android.os.Build.VERSION.SDK_INT
            java.lang.Boolean r11 = O3.s.f14498a
            r12 = 2
            r13 = 1
            if (r11 == 0) goto L66
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L66
            r16 = r5
            goto Lc2
        L66:
            java.util.List r11 = r6.getSupportedPerformancePoints()
            if (r11 == 0) goto L72
            boolean r14 = r11.isEmpty()
            if (r14 == 0) goto L75
        L72:
            r16 = r5
            goto Lc0
        L75:
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r14 = new android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint
            int r15 = (int) r3
            r14.<init>(r1, r2, r15)
            r15 = r5
            r16 = r15
        L7e:
            int r5 = r11.size()
            if (r15 >= r5) goto L95
            java.lang.Object r5 = r11.get(r15)
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r5 = (android.media.MediaCodecInfo.VideoCapabilities.PerformancePoint) r5
            boolean r5 = r5.covers(r14)
            if (r5 == 0) goto L92
            r5 = r12
            goto L96
        L92:
            int r15 = r15 + 1
            goto L7e
        L95:
            r5 = r13
        L96:
            if (r5 != r13) goto Lc2
            java.lang.Boolean r11 = O3.s.f14498a
            if (r11 != 0) goto Lc2
            r11 = 37
            if (r7 < r11) goto La3
        La0:
            r7 = r16
            goto Lb8
        La3:
            int r11 = O3.s.a.a(r13)
            r14 = 35
            if (r7 < r14) goto Laf
            if (r11 != r13) goto La0
        Lad:
            r7 = r13
            goto Lb8
        Laf:
            int r7 = O3.s.a.a(r16)
            if (r7 != r12) goto Lad
            if (r11 != r13) goto La0
            goto Lad
        Lb8:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r7)
            O3.s.f14498a = r11
            if (r7 == 0) goto Lc2
        Lc0:
            r5 = r16
        Lc2:
            if (r5 != r12) goto Lc6
            goto L13d
        Lc6:
            if (r5 != r13) goto Ld9
            java.lang.String r5 = "sizeAndRate.cover, "
            java.lang.StringBuilder r1 = A.e.d(r5, r1, r10, r2, r9)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.h(r1)
            return r16
        Ld9:
            boolean r5 = a(r6, r1, r2, r3)
            if (r5 != 0) goto L13d
            if (r1 >= r2) goto L12c
            java.lang.String r5 = "OMX.MTK.VIDEO.DECODER.HEVC"
            boolean r5 = r5.equals(r8)
            if (r5 == 0) goto Lf4
            java.lang.String r5 = "mcv5a"
            java.lang.String r7 = android.os.Build.DEVICE
            boolean r5 = r5.equals(r7)
            if (r5 == 0) goto Lf4
            goto L12c
        Lf4:
            boolean r5 = a(r6, r2, r1, r3)
            if (r5 != 0) goto Lfb
            goto L12c
        Lfb:
            java.lang.String r5 = "sizeAndRate.rotated, "
            java.lang.StringBuilder r1 = A.e.d(r5, r1, r10, r2, r9)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "AssumedSupport ["
            java.lang.String r3 = "] ["
            java.lang.String r4 = ", "
            java.lang.StringBuilder r1 = A6.m.b(r2, r1, r3, r8, r4)
            java.lang.String r0 = r0.f14488b
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = C3.d0.f1724e
            r1.append(r0)
            java.lang.String r0 = "]"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            C3.C1005x.b(r0)
            return r13
        L12c:
            java.lang.String r5 = "sizeAndRate.support, "
            java.lang.StringBuilder r1 = A.e.d(r5, r1, r10, r2, r9)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.h(r1)
            return r16
        L13d:
            return r13
    }

    public final void h(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "NoSupport ["
            java.lang.String r1 = "] ["
            java.lang.StringBuilder r3 = H.C1151a.h(r0, r3, r1)
            java.lang.String r0 = r2.f14487a
            r3.append(r0)
            java.lang.String r0 = ", "
            r3.append(r0)
            java.lang.String r2 = r2.f14488b
            r3.append(r2)
            r3.append(r1)
            java.lang.String r2 = C3.d0.f1724e
            r3.append(r2)
            java.lang.String r2 = "]"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            C3.C1005x.b(r2)
            return
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f14487a
            return r0
    }
}
