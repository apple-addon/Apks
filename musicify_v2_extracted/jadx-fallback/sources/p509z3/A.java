package p509z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.ArrayList<z3.A.a> f86434a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.regex.Pattern f86435b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f86436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f86437b;

        public b(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f86436a = r1
                r0.f86437b = r2
                return
        }

        public final int a() {
                r1 = this;
                r0 = 2
                int r1 = r1.f86437b
                if (r1 == r0) goto L29
                r0 = 5
                if (r1 == r0) goto L26
                r0 = 29
                if (r1 == r0) goto L23
                r0 = 42
                if (r1 == r0) goto L20
                r0 = 22
                if (r1 == r0) goto L1d
                r0 = 23
                if (r1 == r0) goto L1a
                r1 = 0
                return r1
            L1a:
                r1 = 15
                return r1
            L1d:
                r1 = 1073741824(0x40000000, float:2.0)
                return r1
            L20:
                r1 = 16
                return r1
            L23:
                r1 = 12
                return r1
            L26:
                r1 = 11
                return r1
            L29:
                r1 = 10
                return r1
        }
    }

    static {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            p509z3.A.f86434a = r0
            java.lang.String r0 = "^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            p509z3.A.f86435b = r0
            return
    }

    public static boolean a(java.lang.String r5, java.lang.String r6) {
            r0 = 16
            r1 = 1
            r2 = 0
            if (r5 != 0) goto L7
            return r2
        L7:
            r3 = -1
            int r4 = r5.hashCode()
            switch(r4) {
                case -2123537834: goto L113;
                case -1354451219: goto L108;
                case -1348231605: goto Lfd;
                case -1265048566: goto Lf2;
                case -1248341703: goto Le7;
                case -432837260: goto Ldc;
                case -432837259: goto Ld1;
                case -53558318: goto Lc6;
                case -43764892: goto Lb8;
                case 187078296: goto Laa;
                case 187094639: goto L9c;
                case 469933706: goto L8e;
                case 1054472807: goto L80;
                case 1154383568: goto L72;
                case 1331836563: goto L64;
                case 1504578661: goto L56;
                case 1504619009: goto L49;
                case 1504831518: goto L3b;
                case 1652648887: goto L2d;
                case 1903231877: goto L1f;
                case 1903589369: goto L11;
                default: goto Lf;
            }
        Lf:
            goto L11d
        L11:
            java.lang.String r4 = "audio/g711-mlaw"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L1b
            goto L11d
        L1b:
            r3 = 20
            goto L11d
        L1f:
            java.lang.String r4 = "audio/g711-alaw"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L29
            goto L11d
        L29:
            r3 = 19
            goto L11d
        L2d:
            java.lang.String r4 = "application/x-scte35"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L37
            goto L11d
        L37:
            r3 = 18
            goto L11d
        L3b:
            java.lang.String r4 = "audio/mpeg"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L45
            goto L11d
        L45:
            r3 = 17
            goto L11d
        L49:
            java.lang.String r4 = "audio/flac"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L53
            goto L11d
        L53:
            r3 = r0
            goto L11d
        L56:
            java.lang.String r4 = "audio/eac3"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L60
            goto L11d
        L60:
            r3 = 15
            goto L11d
        L64:
            java.lang.String r4 = "video/apv"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L6e
            goto L11d
        L6e:
            r3 = 14
            goto L11d
        L72:
            java.lang.String r4 = "application/x-emsg"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L7c
            goto L11d
        L7c:
            r3 = 13
            goto L11d
        L80:
            java.lang.String r4 = "application/x-itut-t35"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L8a
            goto L11d
        L8a:
            r3 = 12
            goto L11d
        L8e:
            java.lang.String r4 = "application/x-media3-cues"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L98
            goto L11d
        L98:
            r3 = 11
            goto L11d
        L9c:
            java.lang.String r4 = "audio/raw"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto La6
            goto L11d
        La6:
            r3 = 10
            goto L11d
        Laa:
            java.lang.String r4 = "audio/ac3"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto Lb4
            goto L11d
        Lb4:
            r3 = 9
            goto L11d
        Lb8:
            java.lang.String r4 = "application/meta"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto Lc2
            goto L11d
        Lc2:
            r3 = 8
            goto L11d
        Lc6:
            java.lang.String r4 = "audio/mp4a-latm"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto Lcf
            goto L11d
        Lcf:
            r3 = 7
            goto L11d
        Ld1:
            java.lang.String r4 = "audio/mpeg-L2"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto Lda
            goto L11d
        Lda:
            r3 = 6
            goto L11d
        Ldc:
            java.lang.String r4 = "audio/mpeg-L1"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto Le5
            goto L11d
        Le5:
            r3 = 5
            goto L11d
        Le7:
            java.lang.String r4 = "application/id3"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto Lf0
            goto L11d
        Lf0:
            r3 = 4
            goto L11d
        Lf2:
            java.lang.String r4 = "application/x-camera-motion"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto Lfb
            goto L11d
        Lfb:
            r3 = 3
            goto L11d
        Lfd:
            java.lang.String r4 = "application/x-icy"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L106
            goto L11d
        L106:
            r3 = 2
            goto L11d
        L108:
            java.lang.String r4 = "application/vnd.dvb.ait"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L111
            goto L11d
        L111:
            r3 = r1
            goto L11d
        L113:
            java.lang.String r4 = "audio/eac3-joc"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L11c
            goto L11d
        L11c:
            r3 = r2
        L11d:
            switch(r3) {
                case 0: goto L135;
                case 1: goto L135;
                case 2: goto L135;
                case 3: goto L135;
                case 4: goto L135;
                case 5: goto L135;
                case 6: goto L135;
                case 7: goto L121;
                case 8: goto L135;
                case 9: goto L135;
                case 10: goto L135;
                case 11: goto L135;
                case 12: goto L135;
                case 13: goto L135;
                case 14: goto L135;
                case 15: goto L135;
                case 16: goto L135;
                case 17: goto L135;
                case 18: goto L135;
                case 19: goto L135;
                case 20: goto L135;
                default: goto L120;
            }
        L120:
            return r2
        L121:
            if (r6 != 0) goto L124
            return r2
        L124:
            z3.A$b r5 = f(r6)
            if (r5 != 0) goto L12b
            return r2
        L12b:
            int r5 = r5.a()
            if (r5 == 0) goto L134
            if (r5 == r0) goto L134
            return r1
        L134:
            return r2
        L135:
            return r1
    }

    public static java.lang.String b(java.lang.String r6, java.lang.String r7) {
            r0 = 0
            if (r6 == 0) goto L3b
            if (r7 != 0) goto L6
            goto L3b
        L6:
            java.lang.String[] r6 = C3.d0.Z(r6)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r2 = r6.length
            r3 = 0
        L11:
            if (r3 >= r2) goto L30
            r4 = r6[r3]
            java.lang.String r5 = d(r4)
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L2d
            int r5 = r1.length()
            if (r5 <= 0) goto L2a
            java.lang.String r5 = ","
            r1.append(r5)
        L2a:
            r1.append(r4)
        L2d:
            int r3 = r3 + 1
            goto L11
        L30:
            int r6 = r1.length()
            if (r6 <= 0) goto L3b
            java.lang.String r6 = r1.toString()
            return r6
        L3b:
            return r0
    }

    public static int c(java.lang.String r8, java.lang.String r9) {
            r0 = 9
            r1 = 7
            r2 = 6
            r3 = 5
            r8.getClass()
            r4 = 8
            r5 = 0
            r6 = -1
            int r7 = r8.hashCode()
            switch(r7) {
                case -2123537834: goto La6;
                case -1365340241: goto L9b;
                case -1095064472: goto L90;
                case -53558318: goto L85;
                case 187078296: goto L7a;
                case 187078297: goto L6f;
                case 187081724: goto L64;
                case 550520934: goto L59;
                case 1504578661: goto L4c;
                case 1504831518: goto L3f;
                case 1504891608: goto L31;
                case 1505942594: goto L23;
                case 1556697186: goto L15;
                default: goto L13;
            }
        L13:
            goto Lb0
        L15:
            java.lang.String r7 = "audio/true-hd"
            boolean r8 = r8.equals(r7)
            if (r8 != 0) goto L1f
            goto Lb0
        L1f:
            r6 = 12
            goto Lb0
        L23:
            java.lang.String r7 = "audio/vnd.dts.hd"
            boolean r8 = r8.equals(r7)
            if (r8 != 0) goto L2d
            goto Lb0
        L2d:
            r6 = 11
            goto Lb0
        L31:
            java.lang.String r7 = "audio/opus"
            boolean r8 = r8.equals(r7)
            if (r8 != 0) goto L3b
            goto Lb0
        L3b:
            r6 = 10
            goto Lb0
        L3f:
            java.lang.String r7 = "audio/mpeg"
            boolean r8 = r8.equals(r7)
            if (r8 != 0) goto L49
            goto Lb0
        L49:
            r6 = r0
            goto Lb0
        L4c:
            java.lang.String r7 = "audio/eac3"
            boolean r8 = r8.equals(r7)
            if (r8 != 0) goto L56
            goto Lb0
        L56:
            r6 = r4
            goto Lb0
        L59:
            java.lang.String r7 = "audio/vnd.dts.uhd;profile=p2"
            boolean r8 = r8.equals(r7)
            if (r8 != 0) goto L62
            goto Lb0
        L62:
            r6 = r1
            goto Lb0
        L64:
            java.lang.String r7 = "audio/dsd"
            boolean r8 = r8.equals(r7)
            if (r8 != 0) goto L6d
            goto Lb0
        L6d:
            r6 = r2
            goto Lb0
        L6f:
            java.lang.String r7 = "audio/ac4"
            boolean r8 = r8.equals(r7)
            if (r8 != 0) goto L78
            goto Lb0
        L78:
            r6 = r3
            goto Lb0
        L7a:
            java.lang.String r7 = "audio/ac3"
            boolean r8 = r8.equals(r7)
            if (r8 != 0) goto L83
            goto Lb0
        L83:
            r6 = 4
            goto Lb0
        L85:
            java.lang.String r7 = "audio/mp4a-latm"
            boolean r8 = r8.equals(r7)
            if (r8 != 0) goto L8e
            goto Lb0
        L8e:
            r6 = 3
            goto Lb0
        L90:
            java.lang.String r7 = "audio/vnd.dts"
            boolean r8 = r8.equals(r7)
            if (r8 != 0) goto L99
            goto Lb0
        L99:
            r6 = 2
            goto Lb0
        L9b:
            java.lang.String r7 = "audio/vnd.dts.hd;profile=lbr"
            boolean r8 = r8.equals(r7)
            if (r8 != 0) goto La4
            goto Lb0
        La4:
            r6 = 1
            goto Lb0
        La6:
            java.lang.String r7 = "audio/eac3-joc"
            boolean r8 = r8.equals(r7)
            if (r8 != 0) goto Laf
            goto Lb0
        Laf:
            r6 = r5
        Lb0:
            switch(r6) {
                case 0: goto Ld8;
                case 1: goto Ld7;
                case 2: goto Ld6;
                case 3: goto Lc7;
                case 4: goto Lc6;
                case 5: goto Lc3;
                case 6: goto Lc0;
                case 7: goto Lbd;
                case 8: goto Lbc;
                case 9: goto Lbb;
                case 10: goto Lb8;
                case 11: goto Lb7;
                case 12: goto Lb4;
                default: goto Lb3;
            }
        Lb3:
            return r5
        Lb4:
            r8 = 14
            return r8
        Lb7:
            return r4
        Lb8:
            r8 = 20
            return r8
        Lbb:
            return r0
        Lbc:
            return r2
        Lbd:
            r8 = 30
            return r8
        Lc0:
            r8 = 31
            return r8
        Lc3:
            r8 = 17
            return r8
        Lc6:
            return r3
        Lc7:
            if (r9 != 0) goto Lca
            return r5
        Lca:
            z3.A$b r8 = f(r9)
            if (r8 != 0) goto Ld1
            return r5
        Ld1:
            int r8 = r8.a()
            return r8
        Ld6:
            return r1
        Ld7:
            return r4
        Ld8:
            r8 = 18
            return r8
    }

    public static java.lang.String d(java.lang.String r5) {
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            java.lang.String r5 = r5.trim()
            java.lang.String r5 = Fi.i.l(r5)
            java.lang.String r1 = "avc1"
            boolean r1 = r5.startsWith(r1)
            if (r1 != 0) goto L1d5
            java.lang.String r1 = "avc3"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto L1e
            goto L1d5
        L1e:
            java.lang.String r1 = "hev1"
            boolean r1 = r5.startsWith(r1)
            if (r1 != 0) goto L1d2
            java.lang.String r1 = "hvc1"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto L30
            goto L1d2
        L30:
            java.lang.String r1 = "vvc1"
            boolean r1 = r5.startsWith(r1)
            if (r1 != 0) goto L1cf
            java.lang.String r1 = "vvi1"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto L42
            goto L1cf
        L42:
            java.lang.String r1 = "dvav"
            boolean r1 = r5.startsWith(r1)
            if (r1 != 0) goto L1cc
            java.lang.String r1 = "dva1"
            boolean r1 = r5.startsWith(r1)
            if (r1 != 0) goto L1cc
            java.lang.String r1 = "dvhe"
            boolean r1 = r5.startsWith(r1)
            if (r1 != 0) goto L1cc
            java.lang.String r1 = "dvh1"
            boolean r1 = r5.startsWith(r1)
            if (r1 != 0) goto L1cc
            java.lang.String r1 = "dav1"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto L6c
            goto L1cc
        L6c:
            java.lang.String r1 = "av01"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto L77
            java.lang.String r5 = "video/av01"
            return r5
        L77:
            java.lang.String r1 = "vp9"
            boolean r1 = r5.startsWith(r1)
            if (r1 != 0) goto L1c9
            java.lang.String r1 = "vp09"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto L89
            goto L1c9
        L89:
            java.lang.String r1 = "vp8"
            boolean r1 = r5.startsWith(r1)
            if (r1 != 0) goto L1c6
            java.lang.String r1 = "vp08"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto L9b
            goto L1c6
        L9b:
            java.lang.String r1 = "mp4a"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto Lbd
            java.lang.String r1 = "mp4a."
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto Lb7
            z3.A$b r5 = f(r5)
            if (r5 == 0) goto Lb7
            int r5 = r5.f86436a
            java.lang.String r0 = e(r5)
        Lb7:
            if (r0 != 0) goto Lbc
            java.lang.String r5 = "audio/mp4a-latm"
            return r5
        Lbc:
            return r0
        Lbd:
            java.lang.String r1 = "mha1"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto Lc8
            java.lang.String r5 = "audio/mha1"
            return r5
        Lc8:
            java.lang.String r1 = "mhm1"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto Ld3
            java.lang.String r5 = "audio/mhm1"
            return r5
        Ld3:
            java.lang.String r1 = "ac-3"
            boolean r1 = r5.startsWith(r1)
            if (r1 != 0) goto L1c3
            java.lang.String r1 = "dac3"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto Le5
            goto L1c3
        Le5:
            java.lang.String r1 = "ec-3"
            boolean r1 = r5.startsWith(r1)
            if (r1 != 0) goto L1c0
            java.lang.String r1 = "dec3"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto Lf7
            goto L1c0
        Lf7:
            java.lang.String r1 = "ec+3"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto L102
            java.lang.String r5 = "audio/eac3-joc"
            return r5
        L102:
            java.lang.String r1 = "ac-4"
            boolean r1 = r5.startsWith(r1)
            if (r1 != 0) goto L1bd
            java.lang.String r1 = "dac4"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto L114
            goto L1bd
        L114:
            java.lang.String r1 = "dtsc"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto L11f
            java.lang.String r5 = "audio/vnd.dts"
            return r5
        L11f:
            java.lang.String r1 = "dtse"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto L12a
            java.lang.String r5 = "audio/vnd.dts.hd;profile=lbr"
            return r5
        L12a:
            java.lang.String r1 = "dtsh"
            boolean r1 = r5.startsWith(r1)
            if (r1 != 0) goto L1ba
            java.lang.String r1 = "dtsl"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto L13c
            goto L1ba
        L13c:
            java.lang.String r1 = "dtsx"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto L147
            java.lang.String r5 = "audio/vnd.dts.uhd;profile=p2"
            return r5
        L147:
            java.lang.String r1 = "opus"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto L152
            java.lang.String r5 = "audio/opus"
            return r5
        L152:
            java.lang.String r1 = "vorbis"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto L15d
            java.lang.String r5 = "audio/vorbis"
            return r5
        L15d:
            java.lang.String r1 = "flac"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto L168
            java.lang.String r5 = "audio/flac"
            return r5
        L168:
            java.lang.String r1 = "stpp"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto L173
            java.lang.String r5 = "application/ttml+xml"
            return r5
        L173:
            java.lang.String r1 = "wvtt"
            boolean r1 = r5.startsWith(r1)
            if (r1 == 0) goto L17e
            java.lang.String r5 = "text/vtt"
            return r5
        L17e:
            java.lang.String r1 = "cea708"
            boolean r1 = r5.contains(r1)
            if (r1 == 0) goto L189
            java.lang.String r5 = "application/cea-708"
            return r5
        L189:
            java.lang.String r1 = "eia608"
            boolean r1 = r5.contains(r1)
            if (r1 != 0) goto L1b7
            java.lang.String r1 = "cea608"
            boolean r1 = r5.contains(r1)
            if (r1 == 0) goto L19a
            goto L1b7
        L19a:
            java.util.ArrayList<z3.A$a> r1 = p509z3.A.f86434a
            int r2 = r1.size()
            r3 = 0
        L1a1:
            if (r3 >= r2) goto L1b6
            java.lang.Object r4 = r1.get(r3)
            z3.A$a r4 = (z3.A.a) r4
            r4.getClass()
            boolean r4 = r5.startsWith(r0)
            if (r4 == 0) goto L1b3
            goto L1b6
        L1b3:
            int r3 = r3 + 1
            goto L1a1
        L1b6:
            return r0
        L1b7:
            java.lang.String r5 = "application/cea-608"
            return r5
        L1ba:
            java.lang.String r5 = "audio/vnd.dts.hd"
            return r5
        L1bd:
            java.lang.String r5 = "audio/ac4"
            return r5
        L1c0:
            java.lang.String r5 = "audio/eac3"
            return r5
        L1c3:
            java.lang.String r5 = "audio/ac3"
            return r5
        L1c6:
            java.lang.String r5 = "video/x-vnd.on2.vp8"
            return r5
        L1c9:
            java.lang.String r5 = "video/x-vnd.on2.vp9"
            return r5
        L1cc:
            java.lang.String r5 = "video/dolby-vision"
            return r5
        L1cf:
            java.lang.String r5 = "video/vvc"
            return r5
        L1d2:
            java.lang.String r5 = "video/hevc"
            return r5
        L1d5:
            java.lang.String r5 = "video/avc"
            return r5
    }

    public static java.lang.String e(int r1) {
            r0 = 32
            if (r1 == r0) goto L5c
            r0 = 33
            if (r1 == r0) goto L59
            r0 = 35
            if (r1 == r0) goto L56
            r0 = 64
            if (r1 == r0) goto L53
            r0 = 163(0xa3, float:2.28E-43)
            if (r1 == r0) goto L50
            r0 = 177(0xb1, float:2.48E-43)
            if (r1 == r0) goto L4d
            r0 = 221(0xdd, float:3.1E-43)
            if (r1 == r0) goto L4a
            r0 = 165(0xa5, float:2.31E-43)
            if (r1 == r0) goto L47
            r0 = 166(0xa6, float:2.33E-43)
            if (r1 == r0) goto L44
            switch(r1) {
                case 96: goto L41;
                case 97: goto L41;
                case 98: goto L41;
                case 99: goto L41;
                case 100: goto L41;
                case 101: goto L41;
                case 102: goto L53;
                case 103: goto L53;
                case 104: goto L53;
                case 105: goto L3e;
                case 106: goto L3b;
                case 107: goto L3e;
                case 108: goto L38;
                default: goto L27;
            }
        L27:
            switch(r1) {
                case 169: goto L35;
                case 170: goto L32;
                case 171: goto L32;
                case 172: goto L35;
                case 173: goto L2f;
                case 174: goto L2c;
                default: goto L2a;
            }
        L2a:
            r1 = 0
            return r1
        L2c:
            java.lang.String r1 = "audio/ac4"
            return r1
        L2f:
            java.lang.String r1 = "audio/opus"
            return r1
        L32:
            java.lang.String r1 = "audio/vnd.dts.hd"
            return r1
        L35:
            java.lang.String r1 = "audio/vnd.dts"
            return r1
        L38:
            java.lang.String r1 = "image/jpeg"
            return r1
        L3b:
            java.lang.String r1 = "video/mpeg"
            return r1
        L3e:
            java.lang.String r1 = "audio/mpeg"
            return r1
        L41:
            java.lang.String r1 = "video/mpeg2"
            return r1
        L44:
            java.lang.String r1 = "audio/eac3"
            return r1
        L47:
            java.lang.String r1 = "audio/ac3"
            return r1
        L4a:
            java.lang.String r1 = "audio/vorbis"
            return r1
        L4d:
            java.lang.String r1 = "video/x-vnd.on2.vp9"
            return r1
        L50:
            java.lang.String r1 = "video/wvc1"
            return r1
        L53:
            java.lang.String r1 = "audio/mp4a-latm"
            return r1
        L56:
            java.lang.String r1 = "video/hevc"
            return r1
        L59:
            java.lang.String r1 = "video/avc"
            return r1
        L5c:
            java.lang.String r1 = "video/mp4v-es"
            return r1
    }

    public static z3.A.b f(java.lang.String r2) {
            java.util.regex.Pattern r0 = p509z3.A.f86435b
            java.util.regex.Matcher r2 = r0.matcher(r2)
            boolean r0 = r2.matches()
            if (r0 != 0) goto Ld
            goto L2e
        Ld:
            r0 = 1
            java.lang.String r0 = r2.group(r0)
            r0.getClass()
            r1 = 2
            java.lang.String r2 = r2.group(r1)
            r1 = 16
            int r0 = java.lang.Integer.parseInt(r0, r1)     // Catch: java.lang.NumberFormatException -> L2e
            if (r2 == 0) goto L27
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> L2e
            goto L28
        L27:
            r2 = 0
        L28:
            z3.A$b r1 = new z3.A$b
            r1.<init>(r0, r2)
            return r1
        L2e:
            r2 = 0
            return r2
    }

    public static java.lang.String g(java.lang.String r3) {
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            r1 = 47
            int r1 = r3.indexOf(r1)
            r2 = -1
            if (r1 != r2) goto Le
            return r0
        Le:
            r0 = 0
            java.lang.String r3 = r3.substring(r0, r1)
            return r3
    }

    public static int h(java.lang.String r6) {
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            r1 = -1
            if (r0 == 0) goto L8
            return r1
        L8:
            boolean r0 = i(r6)
            if (r0 == 0) goto L10
            r6 = 1
            return r6
        L10:
            boolean r0 = m(r6)
            if (r0 == 0) goto L18
            r6 = 2
            return r6
        L18:
            boolean r0 = l(r6)
            if (r0 == 0) goto L20
            r6 = 3
            return r6
        L20:
            boolean r0 = k(r6)
            if (r0 == 0) goto L28
            r6 = 4
            return r6
        L28:
            java.lang.String r0 = "application/id3"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L8a
            java.lang.String r0 = "application/x-emsg"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L8a
            java.lang.String r0 = "application/x-scte35"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L8a
            java.lang.String r0 = "application/x-icy"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L8a
            java.lang.String r0 = "application/vnd.dvb.ait"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L8a
            java.lang.String r0 = "application/meta"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L8a
            java.lang.String r0 = "application/x-itut-t35"
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L61
            goto L8a
        L61:
            java.lang.String r0 = "application/x-camera-motion"
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L6b
            r6 = 6
            return r6
        L6b:
            java.util.ArrayList<z3.A$a> r0 = p509z3.A.f86434a
            int r2 = r0.size()
            r3 = 0
            r4 = r3
        L73:
            if (r4 >= r2) goto L89
            java.lang.Object r5 = r0.get(r4)
            z3.A$a r5 = (z3.A.a) r5
            r5.getClass()
            r5 = 0
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L86
            return r3
        L86:
            int r4 = r4 + 1
            goto L73
        L89:
            return r1
        L8a:
            r6 = 5
            return r6
    }

    public static boolean i(java.lang.String r1) {
            java.lang.String r0 = "audio"
            java.lang.String r1 = g(r1)
            boolean r1 = r0.equals(r1)
            return r1
    }

    public static boolean j(java.lang.String r6, java.lang.String r7) {
            r0 = 0
            if (r6 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "dvhe"
            boolean r2 = r6.startsWith(r1)
            r3 = 1
            if (r2 != 0) goto L6d
            java.lang.String r2 = "dvh1"
            boolean r4 = r6.startsWith(r2)
            if (r4 != 0) goto L6d
            java.lang.String r4 = "dav1"
            boolean r5 = r6.startsWith(r4)
            if (r5 == 0) goto L1e
            goto L6d
        L1e:
            if (r7 != 0) goto L21
            return r0
        L21:
            boolean r1 = r7.startsWith(r1)
            if (r1 == 0) goto L2f
            java.lang.String r1 = "hev1"
            boolean r1 = r6.startsWith(r1)
            if (r1 != 0) goto L6b
        L2f:
            boolean r1 = r7.startsWith(r2)
            if (r1 == 0) goto L3d
            java.lang.String r1 = "hvc1"
            boolean r1 = r6.startsWith(r1)
            if (r1 != 0) goto L6b
        L3d:
            java.lang.String r1 = "dvav"
            boolean r1 = r7.startsWith(r1)
            if (r1 == 0) goto L4d
            java.lang.String r1 = "avc3"
            boolean r1 = r6.startsWith(r1)
            if (r1 != 0) goto L6b
        L4d:
            java.lang.String r1 = "dva1"
            boolean r1 = r7.startsWith(r1)
            if (r1 == 0) goto L5d
            java.lang.String r1 = "avc1"
            boolean r1 = r6.startsWith(r1)
            if (r1 != 0) goto L6b
        L5d:
            boolean r7 = r7.startsWith(r4)
            if (r7 == 0) goto L6c
            java.lang.String r7 = "av01"
            boolean r6 = r6.startsWith(r7)
            if (r6 == 0) goto L6c
        L6b:
            return r3
        L6c:
            return r0
        L6d:
            return r3
    }

    public static boolean k(java.lang.String r2) {
            java.lang.String r0 = "image"
            java.lang.String r1 = g(r2)
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L17
            java.lang.String r0 = "application/x-image-uri"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L15
            goto L17
        L15:
            r2 = 0
            return r2
        L17:
            r2 = 1
            return r2
    }

    public static boolean l(java.lang.String r2) {
            java.lang.String r0 = "text"
            java.lang.String r1 = g(r2)
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6f
            java.lang.String r0 = "application/x-media3-cues"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L6f
            java.lang.String r0 = "application/cea-608"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L6f
            java.lang.String r0 = "application/cea-708"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L6f
            java.lang.String r0 = "application/x-mp4-cea-608"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L6f
            java.lang.String r0 = "application/x-subrip"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L6f
            java.lang.String r0 = "application/ttml+xml"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L6f
            java.lang.String r0 = "application/x-quicktime-tx3g"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L6f
            java.lang.String r0 = "application/x-mp4-vtt"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L6f
            java.lang.String r0 = "application/x-rawcc"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L6f
            java.lang.String r0 = "application/vobsub"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L6f
            java.lang.String r0 = "application/pgs"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L6f
            java.lang.String r0 = "application/dvbsubs"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L6d
            goto L6f
        L6d:
            r2 = 0
            return r2
        L6f:
            r2 = 1
            return r2
    }

    public static boolean m(java.lang.String r1) {
            java.lang.String r0 = "video"
            java.lang.String r1 = g(r1)
            boolean r1 = r0.equals(r1)
            return r1
    }

    public static java.lang.String n(java.lang.String r2) {
            if (r2 != 0) goto L4
            r2 = 0
            return r2
        L4:
            java.lang.String r2 = Fi.i.l(r2)
            r2.getClass()
            r0 = -1
            int r1 = r2.hashCode()
            switch(r1) {
                case -1833600100: goto L56;
                case -1007807498: goto L4b;
                case -979095690: goto L40;
                case -586683234: goto L35;
                case -432836268: goto L2a;
                case -432836267: goto L1f;
                case 187090231: goto L14;
                default: goto L13;
            }
        L13:
            goto L60
        L14:
            java.lang.String r1 = "audio/mp3"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L1d
            goto L60
        L1d:
            r0 = 6
            goto L60
        L1f:
            java.lang.String r1 = "audio/mpeg-l2"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L28
            goto L60
        L28:
            r0 = 5
            goto L60
        L2a:
            java.lang.String r1 = "audio/mpeg-l1"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L33
            goto L60
        L33:
            r0 = 4
            goto L60
        L35:
            java.lang.String r1 = "audio/x-wav"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L3e
            goto L60
        L3e:
            r0 = 3
            goto L60
        L40:
            java.lang.String r1 = "application/x-mpegurl"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L49
            goto L60
        L49:
            r0 = 2
            goto L60
        L4b:
            java.lang.String r1 = "audio/x-flac"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L54
            goto L60
        L54:
            r0 = 1
            goto L60
        L56:
            java.lang.String r1 = "video/x-mvhevc"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L5f
            goto L60
        L5f:
            r0 = 0
        L60:
            switch(r0) {
                case 0: goto L76;
                case 1: goto L73;
                case 2: goto L70;
                case 3: goto L6d;
                case 4: goto L6a;
                case 5: goto L67;
                case 6: goto L64;
                default: goto L63;
            }
        L63:
            return r2
        L64:
            java.lang.String r2 = "audio/mpeg"
            return r2
        L67:
            java.lang.String r2 = "audio/mpeg-L2"
            return r2
        L6a:
            java.lang.String r2 = "audio/mpeg-L1"
            return r2
        L6d:
            java.lang.String r2 = "audio/wav"
            return r2
        L70:
            java.lang.String r2 = "application/x-mpegURL"
            return r2
        L73:
            java.lang.String r2 = "audio/flac"
            return r2
        L76:
            java.lang.String r2 = "video/mv-hevc"
            return r2
    }
}
