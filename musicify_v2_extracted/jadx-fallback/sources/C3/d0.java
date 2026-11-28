package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @java.lang.Deprecated
    public static final int f1720a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @java.lang.Deprecated
    public static final java.lang.String f1721b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @java.lang.Deprecated
    public static final java.lang.String f1722c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @java.lang.Deprecated
    public static final java.lang.String f1723d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String f1724e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f1725f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long[] f1726g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.util.regex.Pattern f1727h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.util.regex.Pattern f1728i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.util.regex.Pattern f1729j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static java.util.HashMap<java.lang.String, java.lang.String> f1730k;
    public static final java.lang.String[] l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final java.lang.String[] f1731m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f1732n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f1733o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f1734p = null;

    static {
            int r0 = android.os.Build.VERSION.SDK_INT
            C3.d0.f1720a = r0
            java.lang.String r1 = android.os.Build.DEVICE
            C3.d0.f1721b = r1
            java.lang.String r2 = android.os.Build.MANUFACTURER
            C3.d0.f1722c = r2
            java.lang.String r3 = android.os.Build.MODEL
            C3.d0.f1723d = r3
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r1)
            java.lang.String r1 = ", "
            r4.append(r1)
            r4.append(r3)
            r4.append(r1)
            r4.append(r2)
            java.lang.String r0 = C3.c0.a(r0, r1, r4)
            C3.d0.f1724e = r0
            r0 = 0
            byte[] r1 = new byte[r0]
            C3.d0.f1725f = r1
            long[] r0 = new long[r0]
            C3.d0.f1726g = r0
            java.lang.String r0 = "(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt ](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)?))?"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            C3.d0.f1727h = r0
            java.lang.String r0 = "^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$"
            java.util.regex.Pattern.compile(r0)
            java.lang.String r0 = "%([A-Fa-f0-9]{2})"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            C3.d0.f1728i = r0
            java.lang.String r0 = "(?:.*\\.)?isml?(?:/(manifest(.*))?)?"
            r1 = 2
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0, r1)
            C3.d0.f1729j = r0
            java.lang.String r87 = "hsn"
            java.lang.String r88 = "zh-hsn"
            java.lang.String r1 = "alb"
            java.lang.String r2 = "sq"
            java.lang.String r3 = "arm"
            java.lang.String r4 = "hy"
            java.lang.String r5 = "baq"
            java.lang.String r6 = "eu"
            java.lang.String r7 = "bur"
            java.lang.String r8 = "my"
            java.lang.String r9 = "tib"
            java.lang.String r10 = "bo"
            java.lang.String r11 = "chi"
            java.lang.String r12 = "zh"
            java.lang.String r13 = "cze"
            java.lang.String r14 = "cs"
            java.lang.String r15 = "dut"
            java.lang.String r16 = "nl"
            java.lang.String r17 = "ger"
            java.lang.String r18 = "de"
            java.lang.String r19 = "gre"
            java.lang.String r20 = "el"
            java.lang.String r21 = "fre"
            java.lang.String r22 = "fr"
            java.lang.String r23 = "geo"
            java.lang.String r24 = "ka"
            java.lang.String r25 = "ice"
            java.lang.String r26 = "is"
            java.lang.String r27 = "mac"
            java.lang.String r28 = "mk"
            java.lang.String r29 = "mao"
            java.lang.String r30 = "mi"
            java.lang.String r31 = "may"
            java.lang.String r32 = "ms"
            java.lang.String r33 = "per"
            java.lang.String r34 = "fa"
            java.lang.String r35 = "rum"
            java.lang.String r36 = "ro"
            java.lang.String r37 = "scc"
            java.lang.String r38 = "hbs-srp"
            java.lang.String r39 = "slo"
            java.lang.String r40 = "sk"
            java.lang.String r41 = "wel"
            java.lang.String r42 = "cy"
            java.lang.String r43 = "id"
            java.lang.String r44 = "ms-ind"
            java.lang.String r45 = "iw"
            java.lang.String r46 = "he"
            java.lang.String r47 = "heb"
            java.lang.String r48 = "he"
            java.lang.String r49 = "ji"
            java.lang.String r50 = "yi"
            java.lang.String r51 = "arb"
            java.lang.String r52 = "ar-arb"
            java.lang.String r53 = "in"
            java.lang.String r54 = "ms-ind"
            java.lang.String r55 = "ind"
            java.lang.String r56 = "ms-ind"
            java.lang.String r57 = "nb"
            java.lang.String r58 = "no-nob"
            java.lang.String r59 = "nob"
            java.lang.String r60 = "no-nob"
            java.lang.String r61 = "nn"
            java.lang.String r62 = "no-nno"
            java.lang.String r63 = "nno"
            java.lang.String r64 = "no-nno"
            java.lang.String r65 = "tw"
            java.lang.String r66 = "ak-twi"
            java.lang.String r67 = "twi"
            java.lang.String r68 = "ak-twi"
            java.lang.String r69 = "bs"
            java.lang.String r70 = "hbs-bos"
            java.lang.String r71 = "bos"
            java.lang.String r72 = "hbs-bos"
            java.lang.String r73 = "hr"
            java.lang.String r74 = "hbs-hrv"
            java.lang.String r75 = "hrv"
            java.lang.String r76 = "hbs-hrv"
            java.lang.String r77 = "sr"
            java.lang.String r78 = "hbs-srp"
            java.lang.String r79 = "srp"
            java.lang.String r80 = "hbs-srp"
            java.lang.String r81 = "cmn"
            java.lang.String r82 = "zh-cmn"
            java.lang.String r83 = "hak"
            java.lang.String r84 = "zh-hak"
            java.lang.String r85 = "nan"
            java.lang.String r86 = "zh-nan"
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88}
            C3.d0.l = r0
            java.lang.String r17 = "zh-xiang"
            java.lang.String r18 = "zh-hsn"
            java.lang.String r1 = "i-lux"
            java.lang.String r2 = "lb"
            java.lang.String r3 = "i-hak"
            java.lang.String r4 = "zh-hak"
            java.lang.String r5 = "i-navajo"
            java.lang.String r6 = "nv"
            java.lang.String r7 = "no-bok"
            java.lang.String r8 = "no-nob"
            java.lang.String r9 = "no-nyn"
            java.lang.String r10 = "no-nno"
            java.lang.String r11 = "zh-guoyu"
            java.lang.String r12 = "zh-cmn"
            java.lang.String r13 = "zh-hakka"
            java.lang.String r14 = "zh-hak"
            java.lang.String r15 = "zh-min-nan"
            java.lang.String r16 = "zh-nan"
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18}
            C3.d0.f1731m = r0
            r0 = 256(0x100, float:3.59E-43)
            int[] r1 = new int[r0]
            r1 = {x014e: FILL_ARRAY_DATA , data: [0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108} // fill-array
            C3.d0.f1732n = r1
            r1 = 16
            int[] r1 = new int[r1]
            r1 = {x0352: FILL_ARRAY_DATA , data: [0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935} // fill-array
            C3.d0.f1733o = r1
            int[] r0 = new int[r0]
            r0 = {x0376: FILL_ARRAY_DATA , data: [0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243} // fill-array
            C3.d0.f1734p = r0
            return
    }

    public d0() {
            r0 = this;
            r0.<init>()
            return
    }

    public static int A(int r1, java.nio.ByteOrder r2) {
            r0 = 8
            if (r1 == r0) goto L3b
            r0 = 16
            if (r1 == r0) goto L2e
            r0 = 24
            if (r1 == r0) goto L20
            r0 = 32
            if (r1 == r0) goto L12
            r1 = 0
            return r1
        L12:
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L1d
            r1 = 22
            return r1
        L1d:
            r1 = 1610612736(0x60000000, float:3.689349E19)
            return r1
        L20:
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L2b
            r1 = 21
            return r1
        L2b:
            r1 = 1342177280(0x50000000, float:8.589935E9)
            return r1
        L2e:
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38
            r1 = 2
            return r1
        L38:
            r1 = 268435456(0x10000000, float:2.524355E-29)
            return r1
        L3b:
            r1 = 3
            return r1
    }

    public static long B(long r2, float r4) {
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto L7
            return r2
        L7:
            double r2 = (double) r2
            double r0 = (double) r4
            double r2 = r2 / r0
            long r2 = java.lang.Math.round(r2)
            return r2
    }

    public static java.util.ArrayList C(int r2) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = r2 & 1
            if (r1 == 0) goto Le
            java.lang.String r1 = "main"
            r0.add(r1)
        Le:
            r1 = r2 & 2
            if (r1 == 0) goto L17
            java.lang.String r1 = "alt"
            r0.add(r1)
        L17:
            r1 = r2 & 4
            if (r1 == 0) goto L20
            java.lang.String r1 = "supplementary"
            r0.add(r1)
        L20:
            r1 = r2 & 8
            if (r1 == 0) goto L29
            java.lang.String r1 = "commentary"
            r0.add(r1)
        L29:
            r1 = r2 & 16
            if (r1 == 0) goto L32
            java.lang.String r1 = "dub"
            r0.add(r1)
        L32:
            r1 = r2 & 32
            if (r1 == 0) goto L3b
            java.lang.String r1 = "emergency"
            r0.add(r1)
        L3b:
            r1 = r2 & 64
            if (r1 == 0) goto L44
            java.lang.String r1 = "caption"
            r0.add(r1)
        L44:
            r1 = r2 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L4d
            java.lang.String r1 = "subtitle"
            r0.add(r1)
        L4d:
            r1 = r2 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L56
            java.lang.String r1 = "sign"
            r0.add(r1)
        L56:
            r1 = r2 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L5f
            java.lang.String r1 = "describes-video"
            r0.add(r1)
        L5f:
            r1 = r2 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L68
            java.lang.String r1 = "describes-music"
            r0.add(r1)
        L68:
            r1 = r2 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L71
            java.lang.String r1 = "enhanced-intelligibility"
            r0.add(r1)
        L71:
            r1 = r2 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L7a
            java.lang.String r1 = "transcribes-dialog"
            r0.add(r1)
        L7a:
            r1 = r2 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L83
            java.lang.String r1 = "easy-read"
            r0.add(r1)
        L83:
            r1 = r2 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L8c
            java.lang.String r1 = "trick-play"
            r0.add(r1)
        L8c:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r2
            if (r1 == 0) goto L97
            java.lang.String r1 = "auxiliary"
            r0.add(r1)
        L97:
            r1 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r2
            if (r1 == 0) goto La1
            java.lang.String r1 = "original-content"
            r0.add(r1)
        La1:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r2
            if (r1 == 0) goto Lab
            java.lang.String r1 = "home-team-radio"
            r0.add(r1)
        Lab:
            r1 = 262144(0x40000, float:3.67342E-40)
            r2 = r2 & r1
            if (r2 == 0) goto Lb5
            java.lang.String r2 = "away-team-radio"
            r0.add(r2)
        Lb5:
            return r0
    }

    public static java.lang.String D(int r2) {
            switch(r2) {
                case -2: goto L2b;
                case -1: goto L28;
                case 0: goto L25;
                case 1: goto L22;
                case 2: goto L1f;
                case 3: goto L1c;
                case 4: goto L19;
                case 5: goto L16;
                case 6: goto L13;
                default: goto L3;
            }
        L3:
            r0 = 10000(0x2710, float:1.4013E-41)
            if (r2 < r0) goto L10
            java.lang.String r0 = "custom ("
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.C1358q.d(r2, r0, r1)
            return r2
        L10:
            java.lang.String r2 = "?"
            return r2
        L13:
            java.lang.String r2 = "camera motion"
            return r2
        L16:
            java.lang.String r2 = "metadata"
            return r2
        L19:
            java.lang.String r2 = "image"
            return r2
        L1c:
            java.lang.String r2 = "text"
            return r2
        L1f:
            java.lang.String r2 = "video"
            return r2
        L22:
            java.lang.String r2 = "audio"
            return r2
        L25:
            java.lang.String r2 = "default"
            return r2
        L28:
            java.lang.String r2 = "unknown"
            return r2
        L2b:
            java.lang.String r2 = "none"
            return r2
    }

    public static boolean E(p509z3.F r4) {
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            int r1 = r4.getPlaybackState()
            r2 = 1
            if (r1 != r2) goto L17
            r3 = 2
            boolean r3 = r4.h(r3)
            if (r3 == 0) goto L17
            r4.prepare()
        L15:
            r0 = r2
            goto L24
        L17:
            r3 = 4
            if (r1 != r3) goto L24
            boolean r1 = r4.h(r3)
            if (r1 == 0) goto L24
            r4.seekToDefaultPosition()
            goto L15
        L24:
            boolean r1 = r4.h(r2)
            if (r1 == 0) goto L2e
            r4.play()
            return r2
        L2e:
            return r0
    }

    public static int F(android.net.Uri r7, java.lang.String r8) {
            r0 = -1
            r1 = 3
            r2 = 1
            r3 = 2
            r4 = 0
            r5 = 4
            if (r8 != 0) goto La7
            java.lang.String r8 = r7.getScheme()
            if (r8 == 0) goto L20
            java.lang.String r6 = "rtsp"
            boolean r6 = Fi.i.f(r6, r8)
            if (r6 != 0) goto Lde
            java.lang.String r6 = "rtspt"
            boolean r8 = Fi.i.f(r6, r8)
            if (r8 == 0) goto L20
            goto Lde
        L20:
            java.lang.String r8 = r7.getLastPathSegment()
            if (r8 != 0) goto L28
            goto Ldd
        L28:
            r6 = 46
            int r6 = r8.lastIndexOf(r6)
            if (r6 < 0) goto L7c
            int r6 = r6 + r2
            java.lang.String r8 = r8.substring(r6)
            java.lang.String r8 = Fi.i.l(r8)
            r8.getClass()
            int r6 = r8.hashCode()
            switch(r6) {
                case 104579: goto L65;
                case 108321: goto L5a;
                case 3242057: goto L4f;
                case 3299913: goto L44;
                default: goto L43;
            }
        L43:
            goto L6f
        L44:
            java.lang.String r6 = "m3u8"
            boolean r8 = r8.equals(r6)
            if (r8 != 0) goto L4d
            goto L6f
        L4d:
            r0 = r1
            goto L6f
        L4f:
            java.lang.String r1 = "isml"
            boolean r8 = r8.equals(r1)
            if (r8 != 0) goto L58
            goto L6f
        L58:
            r0 = r3
            goto L6f
        L5a:
            java.lang.String r1 = "mpd"
            boolean r8 = r8.equals(r1)
            if (r8 != 0) goto L63
            goto L6f
        L63:
            r0 = r2
            goto L6f
        L65:
            java.lang.String r1 = "ism"
            boolean r8 = r8.equals(r1)
            if (r8 != 0) goto L6e
            goto L6f
        L6e:
            r0 = r4
        L6f:
            switch(r0) {
                case 0: goto L78;
                case 1: goto L76;
                case 2: goto L78;
                case 3: goto L74;
                default: goto L72;
            }
        L72:
            r8 = r5
            goto L79
        L74:
            r8 = r3
            goto L79
        L76:
            r8 = r4
            goto L79
        L78:
            r8 = r2
        L79:
            if (r8 == r5) goto L7c
            return r8
        L7c:
            java.lang.String r7 = r7.getPath()
            r7.getClass()
            java.util.regex.Pattern r8 = C3.d0.f1729j
            java.util.regex.Matcher r7 = r8.matcher(r7)
            boolean r8 = r7.matches()
            if (r8 == 0) goto Ldd
            java.lang.String r7 = r7.group(r3)
            if (r7 == 0) goto Le0
            java.lang.String r8 = "format=mpd-time-csf"
            boolean r8 = r7.contains(r8)
            if (r8 == 0) goto L9e
            goto Ldf
        L9e:
            java.lang.String r8 = "format=m3u8-aapl"
            boolean r7 = r7.contains(r8)
            if (r7 == 0) goto Le0
            goto Le1
        La7:
            int r7 = r8.hashCode()
            switch(r7) {
                case -979127466: goto Ld0;
                case -156749520: goto Lc5;
                case 64194685: goto Lba;
                case 1154777587: goto Laf;
                default: goto Lae;
            }
        Lae:
            goto Lda
        Laf:
            java.lang.String r7 = "application/x-rtsp"
            boolean r7 = r8.equals(r7)
            if (r7 != 0) goto Lb8
            goto Lda
        Lb8:
            r0 = r1
            goto Lda
        Lba:
            java.lang.String r7 = "application/dash+xml"
            boolean r7 = r8.equals(r7)
            if (r7 != 0) goto Lc3
            goto Lda
        Lc3:
            r0 = r3
            goto Lda
        Lc5:
            java.lang.String r7 = "application/vnd.ms-sstr+xml"
            boolean r7 = r8.equals(r7)
            if (r7 != 0) goto Lce
            goto Lda
        Lce:
            r0 = r2
            goto Lda
        Ld0:
            java.lang.String r7 = "application/x-mpegURL"
            boolean r7 = r8.equals(r7)
            if (r7 != 0) goto Ld9
            goto Lda
        Ld9:
            r0 = r4
        Lda:
            switch(r0) {
                case 0: goto Le1;
                case 1: goto Le0;
                case 2: goto Ldf;
                case 3: goto Lde;
                default: goto Ldd;
            }
        Ldd:
            return r5
        Lde:
            return r1
        Ldf:
            return r4
        Le0:
            return r2
        Le1:
            return r3
    }

    public static boolean G(C3.K r3, C3.K r4, java.util.zip.Inflater r5) {
            int r0 = r3.a()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            byte[] r0 = r4.f1638a
            int r0 = r0.length
            int r2 = r3.a()
            if (r0 >= r2) goto L1a
            int r0 = r3.a()
            int r0 = r0 * 2
            r4.c(r0)
        L1a:
            if (r5 != 0) goto L21
            java.util.zip.Inflater r5 = new java.util.zip.Inflater
            r5.<init>()
        L21:
            byte[] r0 = r3.f1638a
            int r2 = r3.f1639b
            int r3 = r3.a()
            r5.setInput(r0, r2, r3)
            r3 = r1
        L2d:
            byte[] r0 = r4.f1638a     // Catch: java.lang.Throwable -> L44 java.util.zip.DataFormatException -> L67
            int r2 = r0.length     // Catch: java.lang.Throwable -> L44 java.util.zip.DataFormatException -> L67
            int r2 = r2 - r3
            int r0 = r5.inflate(r0, r3, r2)     // Catch: java.lang.Throwable -> L44 java.util.zip.DataFormatException -> L67
            int r3 = r3 + r0
            boolean r0 = r5.finished()     // Catch: java.lang.Throwable -> L44 java.util.zip.DataFormatException -> L67
            if (r0 == 0) goto L46
            r4.M(r3)     // Catch: java.lang.Throwable -> L44 java.util.zip.DataFormatException -> L67
            r5.reset()
            r3 = 1
            return r3
        L44:
            r3 = move-exception
            goto L63
        L46:
            boolean r0 = r5.needsDictionary()     // Catch: java.lang.Throwable -> L44 java.util.zip.DataFormatException -> L67
            if (r0 != 0) goto L5f
            boolean r0 = r5.needsInput()     // Catch: java.lang.Throwable -> L44 java.util.zip.DataFormatException -> L67
            if (r0 == 0) goto L53
            goto L5f
        L53:
            byte[] r0 = r4.f1638a     // Catch: java.lang.Throwable -> L44 java.util.zip.DataFormatException -> L67
            int r2 = r0.length     // Catch: java.lang.Throwable -> L44 java.util.zip.DataFormatException -> L67
            if (r3 != r2) goto L2d
            int r0 = r0.length     // Catch: java.lang.Throwable -> L44 java.util.zip.DataFormatException -> L67
            int r0 = r0 * 2
            r4.c(r0)     // Catch: java.lang.Throwable -> L44 java.util.zip.DataFormatException -> L67
            goto L2d
        L5f:
            r5.reset()
            return r1
        L63:
            r5.reset()
            throw r3
        L67:
            r5.reset()
            return r1
    }

    public static boolean H(int r1) {
            r0 = 21
            if (r1 == r0) goto L1a
            r0 = 1342177280(0x50000000, float:8.589935E9)
            if (r1 == r0) goto L1a
            r0 = 22
            if (r1 == r0) goto L1a
            r0 = 1610612736(0x60000000, float:3.689349E19)
            if (r1 == r0) goto L1a
            r0 = 4
            if (r1 == r0) goto L1a
            r0 = 1879048192(0x70000000, float:1.5845633E29)
            if (r1 != r0) goto L18
            goto L1a
        L18:
            r1 = 0
            return r1
        L1a:
            r1 = 1
            return r1
    }

    public static boolean I(int r1) {
            r0 = 3
            if (r1 == r0) goto L24
            r0 = 2
            if (r1 == r0) goto L24
            r0 = 268435456(0x10000000, float:2.524355E-29)
            if (r1 == r0) goto L24
            r0 = 21
            if (r1 == r0) goto L24
            r0 = 1342177280(0x50000000, float:8.589935E9)
            if (r1 == r0) goto L24
            r0 = 22
            if (r1 == r0) goto L24
            r0 = 1610612736(0x60000000, float:3.689349E19)
            if (r1 == r0) goto L24
            r0 = 4
            if (r1 == r0) goto L24
            r0 = 1879048192(0x70000000, float:1.5845633E29)
            if (r1 != r0) goto L22
            goto L24
        L22:
            r1 = 0
            return r1
        L24:
            r1 = 1
            return r1
    }

    public static boolean J(android.content.Context r2) {
            int r0 = android.os.Build.VERSION.SDK_INT
            android.content.pm.ApplicationInfo r2 = r2.getApplicationInfo()
            int r2 = r2.targetSdkVersion
            r1 = 29
            if (r2 < r1) goto L33
            r2 = 30
            if (r0 != r2) goto L22
            java.lang.String r2 = android.os.Build.MODEL
            java.lang.String r1 = "moto g(20)"
            boolean r1 = Fi.i.f(r2, r1)
            if (r1 != 0) goto L33
            java.lang.String r1 = "rmx3231"
            boolean r2 = Fi.i.f(r2, r1)
            if (r2 != 0) goto L33
        L22:
            r2 = 34
            if (r0 != r2) goto L31
            java.lang.String r2 = android.os.Build.MODEL
            java.lang.String r0 = "sm-x200"
            boolean r2 = Fi.i.f(r2, r0)
            if (r2 == 0) goto L31
            goto L33
        L31:
            r2 = 0
            return r2
        L33:
            r2 = 1
            return r2
    }

    public static boolean K(int r1) {
            r0 = 10
            if (r1 == r0) goto Lb
            r0 = 13
            if (r1 != r0) goto L9
            goto Lb
        L9:
            r1 = 0
            return r1
        Lb:
            r1 = 1
            return r1
    }

    public static boolean L(android.content.Context r1) {
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r0 = "uimode"
            java.lang.Object r1 = r1.getSystemService(r0)
            android.app.UiModeManager r1 = (android.app.UiModeManager) r1
            if (r1 == 0) goto L17
            int r1 = r1.getCurrentModeType()
            r0 = 4
            if (r1 != r0) goto L17
            r1 = 1
            return r1
        L17:
            r1 = 0
            return r1
    }

    public static void M(int r2, int r3, int r4, java.util.ArrayList r5) {
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            int r3 = r3 - r2
            int r3 = r3 + (-1)
        L8:
            if (r3 < 0) goto L16
            int r1 = r2 + r3
            java.lang.Object r1 = r5.remove(r1)
            r0.addFirst(r1)
            int r3 = r3 + (-1)
            goto L8
        L16:
            int r2 = r5.size()
            int r2 = java.lang.Math.min(r4, r2)
            r5.addAll(r2, r0)
            return
    }

    public static long N(long r2) {
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L13
            r0 = -9223372036854775808
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L10
            goto L13
        L10:
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r0
        L13:
            return r2
    }

    public static java.lang.String O(java.lang.String r10) {
            if (r10 != 0) goto L4
            r10 = 0
            return r10
        L4:
            r0 = 95
            r1 = 45
            java.lang.String r0 = r10.replace(r0, r1)
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L1c
            java.lang.String r1 = "und"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L1b
            goto L1c
        L1b:
            r10 = r0
        L1c:
            java.lang.String r10 = Fi.i.l(r10)
            java.lang.String r0 = "-"
            r1 = 2
            java.lang.String[] r0 = r10.split(r0, r1)
            r1 = 0
            r0 = r0[r1]
            java.util.HashMap<java.lang.String, java.lang.String> r2 = C3.d0.f1730k
            if (r2 != 0) goto L69
            java.lang.String[] r2 = java.util.Locale.getISOLanguages()
            java.util.HashMap r3 = new java.util.HashMap
            int r4 = r2.length
            java.lang.String[] r5 = C3.d0.l
            int r6 = r5.length
            int r4 = r4 + r6
            r3.<init>(r4)
            int r4 = r2.length
            r6 = r1
        L3e:
            if (r6 >= r4) goto L57
            r7 = r2[r6]
            java.util.Locale r8 = new java.util.Locale     // Catch: java.util.MissingResourceException -> L54
            r8.<init>(r7)     // Catch: java.util.MissingResourceException -> L54
            java.lang.String r8 = r8.getISO3Language()     // Catch: java.util.MissingResourceException -> L54
            boolean r9 = android.text.TextUtils.isEmpty(r8)     // Catch: java.util.MissingResourceException -> L54
            if (r9 != 0) goto L54
            r3.put(r8, r7)     // Catch: java.util.MissingResourceException -> L54
        L54:
            int r6 = r6 + 1
            goto L3e
        L57:
            r2 = r1
        L58:
            int r4 = r5.length
            if (r2 >= r4) goto L67
            r4 = r5[r2]
            int r6 = r2 + 1
            r6 = r5[r6]
            r3.put(r4, r6)
            int r2 = r2 + 2
            goto L58
        L67:
            C3.d0.f1730k = r3
        L69:
            java.util.HashMap<java.lang.String, java.lang.String> r2 = C3.d0.f1730k
            java.lang.Object r2 = r2.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L87
            java.lang.StringBuilder r3 = G3.f.c(r2)
            int r0 = r0.length()
            java.lang.String r10 = r10.substring(r0)
            r3.append(r10)
            java.lang.String r10 = r3.toString()
            r0 = r2
        L87:
            java.lang.String r2 = "no"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L9f
            java.lang.String r2 = "i"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L9f
            java.lang.String r2 = "zh"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lcd
        L9f:
            java.lang.String[] r0 = C3.d0.f1731m
            int r2 = r0.length
            if (r1 >= r2) goto Lcd
            r2 = r0[r1]
            boolean r2 = r10.startsWith(r2)
            if (r2 == 0) goto Lca
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r3 = r1 + 1
            r3 = r0[r3]
            r2.append(r3)
            r0 = r0[r1]
            int r0 = r0.length()
            java.lang.String r10 = r10.substring(r0)
            r2.append(r10)
            java.lang.String r10 = r2.toString()
            goto Lcd
        Lca:
            int r1 = r1 + 2
            goto L9f
        Lcd:
            return r10
    }

    public static <T> T[] P(T[] r1, int r2) {
            int r0 = r1.length
            if (r2 > r0) goto L5
            r0 = 1
            goto L6
        L5:
            r0 = 0
        L6:
            F3.m.n(r0)
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            return r1
    }

    public static long Q(java.lang.String r10) throws p509z3.B {
            java.util.regex.Pattern r0 = C3.d0.f1727h
            java.util.regex.Matcher r0 = r0.matcher(r10)
            boolean r1 = r0.matches()
            if (r1 == 0) goto Ld5
            r10 = 9
            java.lang.String r1 = r0.group(r10)
            r2 = 0
            if (r1 != 0) goto L16
            goto L4f
        L16:
            java.lang.String r10 = r0.group(r10)
            java.lang.String r1 = "Z"
            boolean r10 = r10.equalsIgnoreCase(r1)
            if (r10 == 0) goto L23
            goto L4f
        L23:
            r10 = 12
            java.lang.String r10 = r0.group(r10)
            int r10 = java.lang.Integer.parseInt(r10)
            int r10 = r10 * 60
            r1 = 13
            java.lang.String r1 = r0.group(r1)
            if (r1 == 0) goto L3e
            int r1 = java.lang.Integer.parseInt(r1)
            int r1 = r1 + r10
            r2 = r1
            goto L3f
        L3e:
            r2 = r10
        L3f:
            r10 = 11
            java.lang.String r10 = r0.group(r10)
            java.lang.String r1 = "-"
            boolean r10 = r1.equals(r10)
            if (r10 == 0) goto L4f
            int r2 = r2 * (-1)
        L4f:
            java.util.GregorianCalendar r3 = new java.util.GregorianCalendar
            java.lang.String r10 = "GMT"
            java.util.TimeZone r10 = java.util.TimeZone.getTimeZone(r10)
            r3.<init>(r10)
            r3.clear()
            r10 = 1
            java.lang.String r1 = r0.group(r10)
            int r4 = java.lang.Integer.parseInt(r1)
            r1 = 2
            java.lang.String r1 = r0.group(r1)
            int r1 = java.lang.Integer.parseInt(r1)
            int r5 = r1 + (-1)
            r10 = 3
            java.lang.String r1 = r0.group(r10)
            int r6 = java.lang.Integer.parseInt(r1)
            r1 = 4
            java.lang.String r1 = r0.group(r1)
            int r7 = java.lang.Integer.parseInt(r1)
            r1 = 5
            java.lang.String r1 = r0.group(r1)
            int r8 = java.lang.Integer.parseInt(r1)
            r1 = 6
            java.lang.String r1 = r0.group(r1)
            int r9 = java.lang.Integer.parseInt(r1)
            r3.set(r4, r5, r6, r7, r8, r9)
            r1 = 8
            java.lang.String r4 = r0.group(r1)
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto Lc8
            java.math.BigDecimal r4 = new java.math.BigDecimal
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "0."
            r5.<init>(r6)
            java.lang.String r0 = r0.group(r1)
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            r4.<init>(r0)
            java.math.BigDecimal r10 = r4.movePointRight(r10)
            int r10 = r10.intValue()
            r0 = 14
            r3.set(r0, r10)
        Lc8:
            long r0 = r3.getTimeInMillis()
            if (r2 == 0) goto Ld4
            long r2 = (long) r2
            r4 = 60000(0xea60, double:2.9644E-319)
            long r2 = r2 * r4
            long r0 = r0 - r2
        Ld4:
            return r0
        Ld5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid date/time format: "
            r0.<init>(r1)
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            r0 = 0
            z3.B r10 = p509z3.B.a(r0, r10)
            throw r10
    }

    public static int R(long r6, long r8) {
            r0 = 100
            long r2 = Wf.c.d(r6, r0)
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L17
            r4 = -9223372036854775808
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L17
            long r2 = r2 / r8
            goto L1a
        L17:
            long r8 = r8 / r0
            long r2 = r6 / r8
        L1a:
            int r6 = Yf.b.m1(r2)
            return r6
    }

    public static void S(android.os.Handler r2, java.lang.Runnable r3) {
            android.os.Looper r0 = r2.getLooper()
            java.lang.Thread r1 = r0.getThread()
            boolean r1 = r1.isAlive()
            if (r1 != 0) goto Lf
            return
        Lf:
            android.os.Looper r1 = android.os.Looper.myLooper()
            if (r0 != r1) goto L19
            r3.run()
            return
        L19:
            r2.post(r3)
            return
    }

    public static long T(int r7, long r8) {
            long r4 = (long) r7
            java.math.RoundingMode r6 = java.math.RoundingMode.DOWN
            r2 = 1000000(0xf4240, double:4.940656E-318)
            r0 = r8
            long r7 = V(r0, r2, r4, r6)
            return r7
    }

    public static void U(long[] r12, long r13) {
            java.math.RoundingMode r6 = java.math.RoundingMode.DOWN
            r2 = 1000000(0xf4240, double:4.940656E-318)
            int r0 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            r7 = 0
            r1 = 0
            if (r0 < 0) goto L26
            long r4 = r13 % r2
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 != 0) goto L26
            java.math.RoundingMode r0 = java.math.RoundingMode.UNNECESSARY
            long r13 = Wf.c.b(r13, r2, r0)
        L18:
            int r0 = r12.length
            if (r1 >= r0) goto L85
            r2 = r12[r1]
            long r2 = Wf.c.b(r2, r13, r6)
            r12[r1] = r2
            int r1 = r1 + 1
            goto L18
        L26:
            if (r0 >= 0) goto L42
            long r4 = r2 % r13
            int r0 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r0 != 0) goto L42
            java.math.RoundingMode r0 = java.math.RoundingMode.UNNECESSARY
            long r13 = Wf.c.b(r2, r13, r0)
        L34:
            int r0 = r12.length
            if (r1 >= r0) goto L85
            r2 = r12[r1]
            long r2 = Wf.c.d(r2, r13)
            r12[r1] = r2
            int r1 = r1 + 1
            goto L34
        L42:
            r9 = r1
        L43:
            int r0 = r12.length
            if (r9 >= r0) goto L85
            r0 = r12[r9]
            int r4 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r4 != 0) goto L4e
        L4c:
            r4 = r13
            goto L81
        L4e:
            int r4 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r4 < 0) goto L65
            long r10 = r13 % r0
            int r5 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r5 != 0) goto L65
            java.math.RoundingMode r4 = java.math.RoundingMode.UNNECESSARY
            long r0 = Wf.c.b(r13, r0, r4)
            long r0 = Wf.c.b(r2, r0, r6)
            r12[r9] = r0
            goto L4c
        L65:
            if (r4 >= 0) goto L7a
            long r4 = r0 % r13
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 != 0) goto L7a
            java.math.RoundingMode r4 = java.math.RoundingMode.UNNECESSARY
            long r0 = Wf.c.b(r0, r13, r4)
            long r0 = Wf.c.d(r2, r0)
            r12[r9] = r0
            goto L4c
        L7a:
            r4 = r13
            long r13 = W(r0, r2, r4, r6)
            r12[r9] = r13
        L81:
            int r9 = r9 + 1
            r13 = r4
            goto L43
        L85:
            return
    }

    public static long V(long r7, long r9, long r11, java.math.RoundingMode r13) {
            r0 = 0
            int r2 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r2 == 0) goto L64
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 != 0) goto Lb
            goto L64
        Lb:
            int r2 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r2 < 0) goto L20
            long r3 = r11 % r9
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L20
            java.math.RoundingMode r0 = java.math.RoundingMode.UNNECESSARY
            long r9 = Wf.c.b(r11, r9, r0)
            long r7 = Wf.c.b(r7, r9, r13)
            return r7
        L20:
            if (r2 >= 0) goto L33
            long r2 = r9 % r11
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L33
            java.math.RoundingMode r13 = java.math.RoundingMode.UNNECESSARY
            long r9 = Wf.c.b(r9, r11, r13)
            long r7 = Wf.c.d(r7, r9)
            return r7
        L33:
            int r2 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r2 < 0) goto L48
            long r3 = r11 % r7
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L48
            java.math.RoundingMode r0 = java.math.RoundingMode.UNNECESSARY
            long r7 = Wf.c.b(r11, r7, r0)
            long r7 = Wf.c.b(r9, r7, r13)
            return r7
        L48:
            if (r2 >= 0) goto L5b
            long r2 = r7 % r11
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L5b
            java.math.RoundingMode r13 = java.math.RoundingMode.UNNECESSARY
            long r7 = Wf.c.b(r7, r11, r13)
            long r7 = Wf.c.d(r9, r7)
            return r7
        L5b:
            r0 = r7
            r2 = r9
            r4 = r11
            r6 = r13
            long r7 = W(r0, r2, r4, r6)
            return r7
        L64:
            return r0
    }

    public static long W(long r9, long r11, long r13, java.math.RoundingMode r15) {
            long r0 = Wf.c.d(r9, r11)
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = -9223372036854775808
            if (r4 == 0) goto L18
            int r4 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r4 == 0) goto L18
            long r9 = Wf.c.b(r0, r13, r15)
            return r9
        L18:
            long r0 = java.lang.Math.abs(r11)
            long r7 = java.lang.Math.abs(r13)
            long r0 = Wf.c.c(r0, r7)
            java.math.RoundingMode r4 = java.math.RoundingMode.UNNECESSARY
            long r11 = Wf.c.b(r11, r0, r4)
            long r13 = Wf.c.b(r13, r0, r4)
            long r0 = java.lang.Math.abs(r9)
            long r7 = java.lang.Math.abs(r13)
            long r0 = Wf.c.c(r0, r7)
            long r9 = Wf.c.b(r9, r0, r4)
            long r13 = Wf.c.b(r13, r0, r4)
            long r0 = Wf.c.d(r9, r11)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L53
            int r4 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r4 == 0) goto L53
            long r9 = Wf.c.b(r0, r13, r15)
            return r9
        L53:
            double r11 = (double) r11
            double r13 = (double) r13
            double r11 = r11 / r13
            double r9 = (double) r9
            double r9 = r9 * r11
            r11 = 4890909195324358656(0x43e0000000000000, double:9.223372036854776E18)
            int r13 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r13 <= 0) goto L5f
            return r2
        L5f:
            r13 = -4332462841530417152(0xc3e0000000000000, double:-9.223372036854776E18)
            int r0 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r0 >= 0) goto L66
            return r5
        L66:
            int r0 = Wf.a.f25056a
            boolean r0 = Kf.f.i(r9)
            if (r0 == 0) goto L128
            int[] r0 = Wf.a.C0261a.f25057a
            int r1 = r15.ordinal()
            r0 = r0[r1]
            r1 = 1
            r2 = 1
            r4 = 0
            r6 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            switch(r0) {
                case 1: goto Le0;
                case 2: goto Ld0;
                case 3: goto Lc1;
                case 4: goto Lde;
                case 5: goto Lae;
                case 6: goto La9;
                case 7: goto L95;
                case 8: goto L86;
                default: goto L80;
            }
        L80:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            r9.<init>()
            throw r9
        L86:
            double r2 = java.lang.Math.rint(r9)
            double r4 = r9 - r2
            double r4 = java.lang.Math.abs(r4)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto Le8
            goto Lde
        L95:
            double r2 = java.lang.Math.rint(r9)
            double r4 = r9 - r2
            double r4 = java.lang.Math.abs(r4)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto Le8
            double r2 = java.lang.Math.copySign(r6, r9)
            double r2 = r2 + r9
            goto Le8
        La9:
            double r2 = java.lang.Math.rint(r9)
            goto Le8
        Lae:
            boolean r0 = Wf.a.a(r9)
            if (r0 == 0) goto Lb5
            goto Lde
        Lb5:
            long r2 = (long) r9
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 <= 0) goto Lbc
            r0 = r1
            goto Lbd
        Lbc:
            r0 = -1
        Lbd:
            long r4 = (long) r0
            long r2 = r2 + r4
            double r2 = (double) r2
            goto Le8
        Lc1:
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 <= 0) goto Lde
            boolean r0 = Wf.a.a(r9)
            if (r0 == 0) goto Lcc
            goto Lde
        Lcc:
            long r4 = (long) r9
            long r4 = r4 + r2
        Lce:
            double r2 = (double) r4
            goto Le8
        Ld0:
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 >= 0) goto Lde
            boolean r0 = Wf.a.a(r9)
            if (r0 == 0) goto Ldb
            goto Lde
        Ldb:
            long r4 = (long) r9
            long r4 = r4 - r2
            goto Lce
        Lde:
            r2 = r9
            goto Le8
        Le0:
            boolean r0 = Wf.a.a(r9)
            p287ni.a.c(r0)
            goto Lde
        Le8:
            double r13 = r13 - r2
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 0
            if (r13 >= 0) goto Lf2
            r13 = r1
            goto Lf3
        Lf2:
            r13 = r14
        Lf3:
            int r11 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r11 >= 0) goto Lf8
            goto Lf9
        Lf8:
            r1 = r14
        Lf9:
            r11 = r13 & r1
            if (r11 == 0) goto Lff
            long r9 = (long) r2
            return r9
        Lff:
            java.lang.ArithmeticException r11 = new java.lang.ArithmeticException
            java.lang.String r12 = java.lang.String.valueOf(r15)
            int r13 = r12.length()
            int r13 = r13 + 83
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>(r13)
            java.lang.String r13 = "rounded value is out of range for input "
            r14.append(r13)
            r14.append(r9)
            java.lang.String r9 = " and rounding mode "
            r14.append(r9)
            r14.append(r12)
            java.lang.String r9 = r14.toString()
            r11.<init>(r9)
            throw r11
        L128:
            java.lang.ArithmeticException r9 = new java.lang.ArithmeticException
            java.lang.String r10 = "input is infinite or NaN"
            r9.<init>(r10)
            throw r9
    }

    public static boolean X(p509z3.F r3, boolean r4) {
            r0 = 1
            if (r3 == 0) goto L27
            boolean r1 = r3.getPlayWhenReady()
            if (r1 == 0) goto L27
            int r1 = r3.getPlaybackState()
            if (r1 == r0) goto L27
            int r1 = r3.getPlaybackState()
            r2 = 4
            if (r1 == r2) goto L27
            if (r4 == 0) goto L25
            int r4 = r3.getPlaybackSuppressionReason()
            if (r4 == 0) goto L25
            int r3 = r3.getPlaybackSuppressionReason()
            if (r3 == r2) goto L25
            goto L27
        L25:
            r3 = 0
            return r3
        L27:
            return r0
    }

    public static java.lang.String[] Y(java.lang.String r2) {
            java.lang.String r0 = ","
            r1 = -1
            java.lang.String[] r2 = r2.split(r0, r1)
            return r2
    }

    public static java.lang.String[] Z(java.lang.String r2) {
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto La
            r2 = 0
            java.lang.String[] r2 = new java.lang.String[r2]
            return r2
        La:
            java.lang.String r2 = r2.trim()
            r0 = -1
            java.lang.String r1 = "(\\s*,\\s*)"
            java.lang.String[] r2 = r2.split(r1, r0)
            return r2
    }

    public static long a(long r6, long r8) {
            long r0 = r6 + r8
            long r8 = r8 ^ r6
            r2 = 0
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            r4 = 1
            if (r8 >= 0) goto Ld
            r8 = r4
            goto Le
        Ld:
            r8 = r9
        Le:
            long r6 = r6 ^ r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 < 0) goto L14
            r9 = r4
        L14:
            r6 = r8 | r9
            r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r6 == 0) goto L1f
            r2 = r0
            goto L27
        L1f:
            r6 = 63
            long r2 = r0 >>> r6
            r4 = 1
            long r2 = r2 ^ r4
            long r2 = r2 + r7
        L27:
            r4 = -9223372036854775808
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 != 0) goto L31
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 != 0) goto L39
        L31:
            int r6 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r6 != 0) goto L3a
            int r6 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r6 == 0) goto L3a
        L39:
            return r7
        L3a:
            return r2
    }

    public static java.lang.String a0(byte[] r1) {
            if (r1 == 0) goto L8
            r0 = 2
            java.lang.String r1 = android.util.Base64.encodeToString(r1, r0)
            return r1
        L8:
            java.lang.String r1 = "null"
            return r1
    }

    public static int b(long[] r4, long r5, boolean r7) {
            int r0 = java.util.Arrays.binarySearch(r4, r5)
            if (r0 >= 0) goto L8
            int r4 = ~r0
            return r4
        L8:
            int r1 = r0 + 1
            int r2 = r4.length
            if (r1 >= r2) goto L15
            r2 = r4[r1]
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto L15
            r0 = r1
            goto L8
        L15:
            if (r7 == 0) goto L18
            return r0
        L18:
            return r1
    }

    public static java.lang.String b0(int r6) {
            java.lang.String r0 = new java.lang.String
            int r1 = r6 >> 24
            byte r1 = (byte) r1
            int r2 = r6 >> 16
            byte r2 = (byte) r2
            int r3 = r6 >> 8
            byte r3 = (byte) r3
            byte r6 = (byte) r6
            r4 = 4
            byte[] r4 = new byte[r4]
            r5 = 0
            r4[r5] = r1
            r1 = 1
            r4[r1] = r2
            r1 = 2
            r4[r1] = r3
            r1 = 3
            r4[r1] = r6
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.US_ASCII
            r0.<init>(r4, r6)
            return r0
    }

    public static int c(C3.C1006y r6, long r7) {
            int r0 = r6.f1833a
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        L6:
            if (r2 > r0) goto L1b
            int r3 = r2 + r0
            int r3 = r3 >>> 1
            long r4 = r6.c(r3)
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 >= 0) goto L17
            int r2 = r3 + 1
            goto L6
        L17:
            int r3 = r3 + (-1)
            r0 = r3
            goto L6
        L1b:
            int r2 = r0 + 1
            int r3 = r6.f1833a
            if (r2 >= r3) goto L2a
            long r3 = r6.c(r2)
            int r6 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r6 != 0) goto L2a
            return r2
        L2a:
            r6 = -1
            if (r0 != r6) goto L2e
            return r1
        L2e:
            return r0
    }

    public static java.lang.String c0(byte[] r9) {
            Vf.a$b r0 = Vf.a.f24227a
            Vf.a r1 = r0.f24238d
            r2 = 0
            if (r1 != 0) goto L6b
            Vf.a$a r1 = r0.f24236b
            char[] r3 = r1.f24229b
            int r4 = r3.length
            r5 = r2
        Ld:
            if (r5 >= r4) goto L5e
            char r6 = r3[r5]
            boolean r6 = Fi.i.j(r6)
            if (r6 == 0) goto L5b
            int r4 = r3.length
            r5 = r2
        L19:
            r6 = 1
            if (r5 >= r4) goto L2b
            char r7 = r3[r5]
            r8 = 97
            if (r7 < r8) goto L28
            r8 = 122(0x7a, float:1.71E-43)
            if (r7 > r8) goto L28
            r4 = r6
            goto L2c
        L28:
            int r5 = r5 + 1
            goto L19
        L2b:
            r4 = r2
        L2c:
            r4 = r4 ^ r6
            java.lang.String r5 = "Cannot call lowerCase() on a mixed-case alphabet"
            F3.m.x(r5, r4)
            int r4 = r3.length
            char[] r4 = new char[r4]
            r5 = r2
        L36:
            int r6 = r3.length
            if (r5 >= r6) goto L49
            char r6 = r3[r5]
            boolean r7 = Fi.i.j(r6)
            if (r7 == 0) goto L44
            r6 = r6 ^ 32
            char r6 = (char) r6
        L44:
            r4[r5] = r6
            int r5 = r5 + 1
            goto L36
        L49:
            Vf.a$a r3 = new Vf.a$a
            java.lang.String r5 = r1.f24228a
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r6 = ".lowerCase()"
            java.lang.String r5 = r5.concat(r6)
            r3.<init>(r5, r4)
            goto L5f
        L5b:
            int r5 = r5 + 1
            goto Ld
        L5e:
            r3 = r1
        L5f:
            if (r3 != r1) goto L63
            r1 = r0
            goto L69
        L63:
            java.lang.Character r1 = r0.f24237c
            Vf.a r1 = r0.c(r3, r1)
        L69:
            r0.f24238d = r1
        L6b:
            int r0 = r9.length
            int r3 = r9.length
            F3.m.w(r2, r0, r3)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r3 = r1
            Vf.a$d r3 = (Vf.a.d) r3
            Vf.a$a r3 = r3.f24236b
            int r4 = r3.f24232e
            java.math.RoundingMode r5 = java.math.RoundingMode.CEILING
            int r3 = r3.f24233f
            int r3 = Wf.b.b(r0, r3)
            int r3 = r3 * r4
            r2.<init>(r3)
            r1.a(r2, r9, r0)     // Catch: java.io.IOException -> L8d
            java.lang.String r9 = r2.toString()
            return r9
        L8d:
            r9 = move-exception
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>(r9)
            throw r0
    }

    public static int d(Uf.E r3, java.lang.Long r4, boolean r5) {
            int r0 = java.util.Collections.binarySearch(r3, r4)
            if (r0 >= 0) goto La
            int r0 = r0 + 2
            int r3 = -r0
            goto L1d
        La:
            int r1 = r0 + (-1)
            if (r1 < 0) goto L1c
            java.lang.Object r2 = r3.get(r1)
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            int r2 = r2.compareTo(r4)
            if (r2 != 0) goto L1c
            r0 = r1
            goto La
        L1c:
            r3 = r0
        L1d:
            if (r5 == 0) goto L24
            r4 = 0
            int r3 = java.lang.Math.max(r4, r3)
        L24:
            return r3
    }

    public static Zf.v d0(Zf.q r3, Zf.g r4) {
            Zf.v r0 = new Zf.v
            r0.<init>()
            C3.X r1 = new C3.X
            r2 = 0
            r1.<init>(r0, r2, r3)
            Zf.h r2 = Zf.h.INSTANCE
            r0.o(r1, r2)
            C3.Y r1 = new C3.Y
            r1.<init>(r3, r0, r4)
            r3.o(r1, r2)
            return r0
    }

    public static int e(int[] r3, int r4, boolean r5, boolean r6) {
            int r0 = java.util.Arrays.binarySearch(r3, r4)
            if (r0 >= 0) goto La
            int r0 = r0 + 2
            int r3 = -r0
            goto L19
        La:
            int r1 = r0 + (-1)
            if (r1 < 0) goto L14
            r2 = r3[r1]
            if (r2 != r4) goto L14
            r0 = r1
            goto La
        L14:
            if (r5 == 0) goto L18
            r3 = r0
            goto L19
        L18:
            r3 = r1
        L19:
            if (r6 == 0) goto L20
            r4 = 0
            int r3 = java.lang.Math.max(r4, r3)
        L20:
            return r3
    }

    public static long e0(long r2) {
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L13
            r0 = -9223372036854775808
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L10
            goto L13
        L10:
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 / r0
        L13:
            return r2
    }

    public static int f(long[] r4, long r5, boolean r7) {
            int r0 = java.util.Arrays.binarySearch(r4, r5)
            if (r0 >= 0) goto La
            int r0 = r0 + 2
            int r4 = -r0
            goto L17
        La:
            int r1 = r0 + (-1)
            if (r1 < 0) goto L16
            r2 = r4[r1]
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto L16
            r0 = r1
            goto La
        L16:
            r4 = r0
        L17:
            if (r7 == 0) goto L1e
            r5 = 0
            int r4 = java.lang.Math.max(r5, r4)
        L1e:
            return r4
    }

    public static int g(int r0, int r1) {
            int r0 = r0 + r1
            int r0 = r0 + (-1)
            int r0 = r0 / r1
            return r0
    }

    public static void h(java.io.Closeable r0) {
            if (r0 == 0) goto L5
            r0.close()     // Catch: java.io.IOException -> L5
        L5:
            return
    }

    public static float i(float r0, float r1, float r2) {
            float r0 = java.lang.Math.min(r0, r2)
            float r0 = java.lang.Math.max(r1, r0)
            return r0
    }

    public static int j(int r0, int r1, int r2) {
            int r0 = java.lang.Math.min(r0, r2)
            int r0 = java.lang.Math.max(r1, r0)
            return r0
    }

    public static long k(long r0, long r2, long r4) {
            long r0 = java.lang.Math.min(r0, r4)
            long r0 = java.lang.Math.max(r2, r0)
            return r0
    }

    public static <T> boolean l(android.util.SparseArray<T> r0, int r1) {
            int r0 = r0.indexOfKey(r1)
            if (r0 < 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public static boolean m(java.lang.Object[] r4, java.lang.Object r5) {
            int r0 = r4.length
            r1 = 0
            r2 = r1
        L3:
            if (r2 >= r0) goto L12
            r3 = r4[r2]
            boolean r3 = java.util.Objects.equals(r3, r5)
            if (r3 == 0) goto Lf
            r4 = 1
            return r4
        Lf:
            int r2 = r2 + 1
            goto L3
        L12:
            return r1
    }

    public static android.os.Bundle n(android.os.Bundle r2) {
            r0 = 0
            if (r2 != 0) goto L4
            return r0
        L4:
            java.lang.Class<C3.d0> r1 = C3.d0.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            r1.getClass()
            r2.setClassLoader(r1)
            r2.isEmpty()     // Catch: java.lang.RuntimeException -> L14
            return r2
        L14:
            r2 = move-exception
            java.lang.String r1 = "Ignoring invalid bundle"
            C3.C1005x.e(r1, r2)
            return r0
    }

    public static int o(byte[] r2, int r3, int r4, int r5) {
        L0:
            if (r3 >= r4) goto L15
            int r0 = r5 << 8
            int r5 = r5 >>> 24
            r1 = r2[r3]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r5 = r5 ^ r1
            r5 = r5 & 255(0xff, float:3.57E-43)
            int[] r1 = C3.d0.f1732n
            r5 = r1[r5]
            r5 = r5 ^ r0
            int r3 = r3 + 1
            goto L0
        L15:
            return r5
    }

    public static android.os.Handler p(X3.C2715i.e r2) {
            android.os.Looper r0 = android.os.Looper.myLooper()
            r0.getClass()
            android.os.Handler r1 = new android.os.Handler
            r1.<init>(r0, r2)
            return r1
    }

    public static int q(int r0) {
            switch(r0) {
                case 2: goto L1c;
                case 3: goto L1c;
                case 4: goto L19;
                case 5: goto L19;
                case 6: goto L19;
                case 7: goto L16;
                case 8: goto L16;
                case 9: goto L13;
                case 10: goto L13;
                case 11: goto L13;
                case 12: goto L13;
                case 13: goto L3;
                case 14: goto L10;
                case 15: goto L13;
                case 16: goto L13;
                case 17: goto L13;
                case 18: goto L13;
                case 19: goto L3;
                case 20: goto Ld;
                case 21: goto La;
                case 22: goto La;
                case 23: goto L3;
                case 24: goto L3;
                case 25: goto L3;
                case 26: goto L3;
                case 27: goto L3;
                case 28: goto L3;
                case 29: goto L3;
                case 30: goto L7;
                case 31: goto L7;
                default: goto L3;
            }
        L3:
            r0 = 2147483647(0x7fffffff, float:NaN)
            return r0
        L7:
            r0 = 34
            return r0
        La:
            r0 = 31
            return r0
        Ld:
            r0 = 30
            return r0
        L10:
            r0 = 25
            return r0
        L13:
            r0 = 28
            return r0
        L16:
            r0 = 23
            return r0
        L19:
            r0 = 21
            return r0
        L1c:
            r0 = 3
            return r0
    }

    @android.annotation.SuppressLint({"InlinedApi"})
    public static int r(int r4) {
            r0 = 10
            r1 = 6396(0x18fc, float:8.963E-42)
            r2 = 32
            if (r4 == r0) goto L55
            r0 = 16
            r3 = 0
            if (r4 == r0) goto L4c
            r0 = 24
            if (r4 == r0) goto L43
            switch(r4) {
                case 1: goto L41;
                case 2: goto L3e;
                case 3: goto L3b;
                case 4: goto L38;
                case 5: goto L35;
                case 6: goto L32;
                case 7: goto L2f;
                case 8: goto L2e;
                default: goto L14;
            }
        L14:
            switch(r4) {
                case 12: goto L2a;
                case 13: goto L21;
                case 14: goto L18;
                default: goto L17;
            }
        L17:
            return r3
        L18:
            int r4 = android.os.Build.VERSION.SDK_INT
            if (r4 < r2) goto L20
            r4 = 202070268(0xc0b58fc, float:1.0734948E-31)
            return r4
        L20:
            return r3
        L21:
            int r4 = android.os.Build.VERSION.SDK_INT
            if (r4 < r2) goto L29
            r4 = 30136348(0x1cbd81c, float:7.4880525E-38)
            return r4
        L29:
            return r3
        L2a:
            r4 = 743676(0xb58fc, float:1.042112E-39)
            return r4
        L2e:
            return r1
        L2f:
            r4 = 1276(0x4fc, float:1.788E-42)
            return r4
        L32:
            r4 = 252(0xfc, float:3.53E-43)
            return r4
        L35:
            r4 = 220(0xdc, float:3.08E-43)
            return r4
        L38:
            r4 = 204(0xcc, float:2.86E-43)
            return r4
        L3b:
            r4 = 28
            return r4
        L3e:
            r4 = 12
            return r4
        L41:
            r4 = 4
            return r4
        L43:
            int r4 = android.os.Build.VERSION.SDK_INT
            if (r4 < r2) goto L4b
            r4 = 67108860(0x3fffffc, float:1.5046324E-36)
            return r4
        L4b:
            return r3
        L4c:
            int r4 = android.os.Build.VERSION.SDK_INT
            if (r4 < r2) goto L54
            r4 = 205215996(0xc3b58fc, float:1.4432734E-31)
            return r4
        L54:
            return r3
        L55:
            int r4 = android.os.Build.VERSION.SDK_INT
            if (r4 < r2) goto L5d
            r4 = 737532(0xb40fc, float:1.033502E-39)
            return r4
        L5d:
            return r1
    }

    public static int s(int r4) {
            r0 = 2
            if (r4 == r0) goto L2e
            r1 = 3
            if (r4 == r1) goto L2c
            r2 = 4
            if (r4 == r2) goto L2b
            r3 = 21
            if (r4 == r3) goto L2a
            r3 = 22
            if (r4 == r3) goto L2b
            r3 = 268435456(0x10000000, float:2.524355E-29)
            if (r4 == r3) goto L2e
            r0 = 1342177280(0x50000000, float:8.589935E9)
            if (r4 == r0) goto L2a
            r0 = 1610612736(0x60000000, float:3.689349E19)
            if (r4 == r0) goto L2b
            r0 = 1879048192(0x70000000, float:1.5845633E29)
            if (r4 != r0) goto L24
            r4 = 8
            return r4
        L24:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            r4.<init>()
            throw r4
        L2a:
            return r1
        L2b:
            return r2
        L2c:
            r4 = 1
            return r4
        L2e:
            return r0
    }

    public static int t(int r4, java.lang.String r5) {
            java.lang.String[] r5 = Z(r5)
            int r0 = r5.length
            r1 = 0
            r2 = r1
        L7:
            if (r1 >= r0) goto L1a
            r3 = r5[r1]
            java.lang.String r3 = p509z3.A.d(r3)
            int r3 = p509z3.A.h(r3)
            if (r4 != r3) goto L17
            int r2 = r2 + 1
        L17:
            int r1 = r1 + 1
            goto L7
        L1a:
            return r2
    }

    public static java.lang.String u(java.lang.String r5, int r6) {
            java.lang.String[] r5 = Z(r5)
            int r0 = r5.length
            if (r0 != 0) goto L8
            goto L39
        L8:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r5.length
            r2 = 0
        Lf:
            if (r2 >= r1) goto L2e
            r3 = r5[r2]
            java.lang.String r4 = p509z3.A.d(r3)
            int r4 = p509z3.A.h(r4)
            if (r6 != r4) goto L2b
            int r4 = r0.length()
            if (r4 <= 0) goto L28
            java.lang.String r4 = ","
            r0.append(r4)
        L28:
            r0.append(r3)
        L2b:
            int r2 = r2 + 1
            goto Lf
        L2e:
            int r5 = r0.length()
            if (r5 <= 0) goto L39
            java.lang.String r5 = r0.toString()
            return r5
        L39:
            r5 = 0
            return r5
    }

    public static android.graphics.Point v(android.content.Context r7) {
            java.lang.String r0 = "display"
            java.lang.Object r0 = r7.getSystemService(r0)
            android.hardware.display.DisplayManager r0 = (android.hardware.display.DisplayManager) r0
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L11
            android.view.Display r0 = r0.getDisplay(r2)
            goto L12
        L11:
            r0 = r1
        L12:
            if (r0 != 0) goto L23
            java.lang.String r0 = "window"
            java.lang.Object r0 = r7.getSystemService(r0)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            r0.getClass()
            android.view.Display r0 = r0.getDefaultDisplay()
        L23:
            int r3 = r0.getDisplayId()
            if (r3 != 0) goto Lbc
            boolean r3 = L(r7)
            if (r3 == 0) goto Lbc
            java.lang.String r3 = "vendor.display-size"
            java.lang.String r4 = "android.os.SystemProperties"
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch: java.lang.Exception -> L4f
            java.lang.String r5 = "get"
            java.lang.Class<java.lang.String> r6 = java.lang.String.class
            java.lang.Class[] r6 = new java.lang.Class[]{r6}     // Catch: java.lang.Exception -> L4f
            java.lang.reflect.Method r5 = r4.getMethod(r5, r6)     // Catch: java.lang.Exception -> L4f
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Exception -> L4f
            java.lang.Object r3 = r5.invoke(r4, r3)     // Catch: java.lang.Exception -> L4f
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L4f
            r1 = r3
            goto L55
        L4f:
            r3 = move-exception
            java.lang.String r4 = "Failed to read system property vendor.display-size"
            C3.C1005x.e(r4, r3)
        L55:
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 != 0) goto L92
            java.lang.String r3 = r1.trim()     // Catch: java.lang.NumberFormatException -> L81
            java.lang.String r4 = "x"
            r5 = -1
            java.lang.String[] r3 = r3.split(r4, r5)     // Catch: java.lang.NumberFormatException -> L81
            int r4 = r3.length     // Catch: java.lang.NumberFormatException -> L81
            r5 = 2
            if (r4 != r5) goto L81
            r2 = r3[r2]     // Catch: java.lang.NumberFormatException -> L81
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> L81
            r4 = 1
            r3 = r3[r4]     // Catch: java.lang.NumberFormatException -> L81
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L81
            if (r2 <= 0) goto L81
            if (r3 <= 0) goto L81
            android.graphics.Point r4 = new android.graphics.Point     // Catch: java.lang.NumberFormatException -> L81
            r4.<init>(r2, r3)     // Catch: java.lang.NumberFormatException -> L81
            return r4
        L81:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid display size: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            C3.C1005x.d(r1)
        L92:
            java.lang.String r1 = "Sony"
            java.lang.String r2 = android.os.Build.MANUFACTURER
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto Lbc
            java.lang.String r1 = android.os.Build.MODEL
            java.lang.String r2 = "BRAVIA"
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto Lbc
            android.content.pm.PackageManager r7 = r7.getPackageManager()
            java.lang.String r1 = "com.sony.dtv.hardware.panel.qfhd"
            boolean r7 = r7.hasSystemFeature(r1)
            if (r7 == 0) goto Lbc
            android.graphics.Point r7 = new android.graphics.Point
            r0 = 3840(0xf00, float:5.381E-42)
            r1 = 2160(0x870, float:3.027E-42)
            r7.<init>(r0, r1)
            goto Ld1
        Lbc:
            android.graphics.Point r7 = new android.graphics.Point
            r7.<init>()
            android.view.Display$Mode r0 = r0.getMode()
            int r1 = r0.getPhysicalWidth()
            r7.x = r1
            int r0 = r0.getPhysicalHeight()
            r7.y = r0
        Ld1:
            return r7
    }

    public static int w(int r1) {
            r0 = 2
            if (r1 == r0) goto L23
            r0 = 4
            if (r1 == r0) goto L23
            r0 = 10
            if (r1 == r0) goto L20
            r0 = 7
            if (r1 == r0) goto L23
            r0 = 8
            if (r1 == r0) goto L1d
            switch(r1) {
                case 15: goto L1d;
                case 16: goto L23;
                case 17: goto L20;
                case 18: goto L23;
                case 19: goto L20;
                case 20: goto L20;
                case 21: goto L20;
                case 22: goto L20;
                default: goto L14;
            }
        L14:
            switch(r1) {
                case 24: goto L1a;
                case 25: goto L1a;
                case 26: goto L1a;
                case 27: goto L1a;
                case 28: goto L1a;
                default: goto L17;
            }
        L17:
            r1 = 6006(0x1776, float:8.416E-42)
            return r1
        L1a:
            r1 = 6002(0x1772, float:8.41E-42)
            return r1
        L1d:
            r1 = 6003(0x1773, float:8.412E-42)
            return r1
        L20:
            r1 = 6004(0x1774, float:8.413E-42)
            return r1
        L23:
            r1 = 6005(0x1775, float:8.415E-42)
            return r1
    }

    public static int x(java.lang.String r5) {
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            r1 = -1
            java.lang.String r2 = "_"
            java.lang.String[] r5 = r5.split(r2, r1)
            int r1 = r5.length
            r2 = 2
            if (r1 >= r2) goto L10
            return r0
        L10:
            int r3 = r1 + (-1)
            r3 = r5[r3]
            r4 = 3
            if (r1 < r4) goto L24
            int r1 = r1 - r2
            r5 = r5[r1]
            java.lang.String r1 = "neg"
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L24
            r5 = 1
            goto L25
        L24:
            r5 = r0
        L25:
            r3.getClass()     // Catch: java.lang.NumberFormatException -> L30
            int r0 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L30
            if (r5 == 0) goto L30
            int r5 = -r0
            return r5
        L30:
            return r0
    }

    public static long y(long r2, float r4) {
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto L7
            return r2
        L7:
            double r2 = (double) r2
            double r0 = (double) r4
            double r2 = r2 * r0
            long r2 = java.lang.Math.round(r2)
            return r2
    }

    public static long z(long r2) {
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto Le
            long r2 = java.lang.System.currentTimeMillis()
            return r2
        Le:
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r0 = r0 + r2
            return r0
    }
}
