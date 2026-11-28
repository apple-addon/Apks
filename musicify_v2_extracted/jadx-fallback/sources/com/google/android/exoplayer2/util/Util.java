package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Util {
    private static final int[] CRC32_BYTES_MSBF = null;
    private static final int[] CRC8_BYTES_MSBF = null;
    public static final java.lang.String DEVICE = null;
    public static final java.lang.String DEVICE_DEBUG_INFO = null;
    public static final byte[] EMPTY_BYTE_ARRAY = null;
    private static final java.util.regex.Pattern ESCAPED_CHARACTER_PATTERN = null;
    public static final java.lang.String MANUFACTURER = null;
    public static final java.lang.String MODEL = null;
    public static final int SDK_INT = 0;
    private static final java.lang.String TAG = "Util";
    private static final java.util.regex.Pattern XS_DATE_TIME_PATTERN = null;
    private static final java.util.regex.Pattern XS_DURATION_PATTERN = null;
    private static final java.lang.String[] additionalIsoLanguageReplacements = null;
    private static final java.lang.String[] isoGrandfatheredTagReplacements = null;
    private static java.util.HashMap<java.lang.String, java.lang.String> languageTagReplacementMap;



    static {
            int r0 = android.os.Build.VERSION.SDK_INT
            com.google.android.exoplayer2.util.Util.SDK_INT = r0
            java.lang.String r1 = android.os.Build.DEVICE
            com.google.android.exoplayer2.util.Util.DEVICE = r1
            java.lang.String r2 = android.os.Build.MANUFACTURER
            com.google.android.exoplayer2.util.Util.MANUFACTURER = r2
            java.lang.String r3 = android.os.Build.MODEL
            com.google.android.exoplayer2.util.Util.MODEL = r3
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r1)
            java.lang.String r1 = ", "
            r4.append(r1)
            r4.append(r3)
            r4.append(r1)
            r4.append(r2)
            java.lang.String r0 = C3.c0.a(r0, r1, r4)
            com.google.android.exoplayer2.util.Util.DEVICE_DEBUG_INFO = r0
            r0 = 0
            byte[] r0 = new byte[r0]
            com.google.android.exoplayer2.util.Util.EMPTY_BYTE_ARRAY = r0
            java.lang.String r0 = "(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.util.Util.XS_DATE_TIME_PATTERN = r0
            java.lang.String r0 = "^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.util.Util.XS_DURATION_PATTERN = r0
            java.lang.String r0 = "%([A-Fa-f0-9]{2})"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.util.Util.ESCAPED_CHARACTER_PATTERN = r0
            java.lang.String r85 = "hsn"
            java.lang.String r86 = "zh-hsn"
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
            java.lang.String r51 = "in"
            java.lang.String r52 = "ms-ind"
            java.lang.String r53 = "ind"
            java.lang.String r54 = "ms-ind"
            java.lang.String r55 = "nb"
            java.lang.String r56 = "no-nob"
            java.lang.String r57 = "nob"
            java.lang.String r58 = "no-nob"
            java.lang.String r59 = "nn"
            java.lang.String r60 = "no-nno"
            java.lang.String r61 = "nno"
            java.lang.String r62 = "no-nno"
            java.lang.String r63 = "tw"
            java.lang.String r64 = "ak-twi"
            java.lang.String r65 = "twi"
            java.lang.String r66 = "ak-twi"
            java.lang.String r67 = "bs"
            java.lang.String r68 = "hbs-bos"
            java.lang.String r69 = "bos"
            java.lang.String r70 = "hbs-bos"
            java.lang.String r71 = "hr"
            java.lang.String r72 = "hbs-hrv"
            java.lang.String r73 = "hrv"
            java.lang.String r74 = "hbs-hrv"
            java.lang.String r75 = "sr"
            java.lang.String r76 = "hbs-srp"
            java.lang.String r77 = "srp"
            java.lang.String r78 = "hbs-srp"
            java.lang.String r79 = "cmn"
            java.lang.String r80 = "zh-cmn"
            java.lang.String r81 = "hak"
            java.lang.String r82 = "zh-hak"
            java.lang.String r83 = "nan"
            java.lang.String r84 = "zh-nan"
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86}
            com.google.android.exoplayer2.util.Util.additionalIsoLanguageReplacements = r0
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
            com.google.android.exoplayer2.util.Util.isoGrandfatheredTagReplacements = r0
            r0 = 256(0x100, float:3.59E-43)
            int[] r1 = new int[r0]
            r1 = {x0136: FILL_ARRAY_DATA , data: [0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108} // fill-array
            com.google.android.exoplayer2.util.Util.CRC32_BYTES_MSBF = r1
            int[] r0 = new int[r0]
            r0 = {x033a: FILL_ARRAY_DATA , data: [0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243} // fill-array
            com.google.android.exoplayer2.util.Util.CRC8_BYTES_MSBF = r0
            return
    }

    private Util() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ void a(java.util.List r0) {
            lambda$getRendererCapabilities$1(r0)
            return
    }

    public static long addWithOverflowDefault(long r2, long r4, long r6) {
            long r0 = r2 + r4
            long r2 = r2 ^ r0
            long r4 = r4 ^ r0
            long r2 = r2 & r4
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto Lc
            return r6
        Lc:
            return r0
    }

    public static boolean areEqual(java.lang.Object r0, java.lang.Object r1) {
            if (r0 != 0) goto L8
            if (r1 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
        L8:
            boolean r0 = r0.equals(r1)
            return r0
    }

    public static /* synthetic */ void b(com.google.android.exoplayer2.metadata.Metadata r0) {
            lambda$getRendererCapabilities$2(r0)
            return
    }

    public static <T extends java.lang.Comparable<? super T>> int binarySearchCeil(java.util.List<? extends java.lang.Comparable<? super T>> r4, T r5, boolean r6, boolean r7) {
            int r0 = java.util.Collections.binarySearch(r4, r5)
            if (r0 >= 0) goto L8
            int r5 = ~r0
            goto L23
        L8:
            int r1 = r4.size()
        Lc:
            int r2 = r0 + 1
            if (r2 >= r1) goto L1e
            java.lang.Object r3 = r4.get(r2)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            int r3 = r3.compareTo(r5)
            if (r3 != 0) goto L1e
            r0 = r2
            goto Lc
        L1e:
            if (r6 == 0) goto L22
            r5 = r0
            goto L23
        L22:
            r5 = r2
        L23:
            if (r7 == 0) goto L30
            int r4 = r4.size()
            int r4 = r4 + (-1)
            int r4 = java.lang.Math.min(r4, r5)
            return r4
        L30:
            return r5
    }

    public static int binarySearchCeil(int[] r3, int r4, boolean r5, boolean r6) {
            int r0 = java.util.Arrays.binarySearch(r3, r4)
            if (r0 >= 0) goto L8
            int r4 = ~r0
            goto L18
        L8:
            int r1 = r0 + 1
            int r2 = r3.length
            if (r1 >= r2) goto L13
            r2 = r3[r1]
            if (r2 != r4) goto L13
            r0 = r1
            goto L8
        L13:
            if (r5 == 0) goto L17
            r4 = r0
            goto L18
        L17:
            r4 = r1
        L18:
            if (r6 == 0) goto L22
            int r3 = r3.length
            int r3 = r3 + (-1)
            int r3 = java.lang.Math.min(r3, r4)
            return r3
        L22:
            return r4
    }

    public static int binarySearchCeil(long[] r4, long r5, boolean r7, boolean r8) {
            int r0 = java.util.Arrays.binarySearch(r4, r5)
            if (r0 >= 0) goto L8
            int r5 = ~r0
            goto L1a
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
            if (r7 == 0) goto L19
            r5 = r0
            goto L1a
        L19:
            r5 = r1
        L1a:
            if (r8 == 0) goto L24
            int r4 = r4.length
            int r4 = r4 + (-1)
            int r4 = java.lang.Math.min(r4, r5)
            return r4
        L24:
            return r5
    }

    public static <T extends java.lang.Comparable<? super T>> int binarySearchFloor(java.util.List<? extends java.lang.Comparable<? super T>> r3, T r4, boolean r5, boolean r6) {
            int r0 = java.util.Collections.binarySearch(r3, r4)
            if (r0 >= 0) goto La
            int r0 = r0 + 2
            int r3 = -r0
            goto L21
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
            if (r5 == 0) goto L20
            r3 = r0
            goto L21
        L20:
            r3 = r1
        L21:
            if (r6 == 0) goto L28
            r4 = 0
            int r3 = java.lang.Math.max(r4, r3)
        L28:
            return r3
    }

    public static int binarySearchFloor(int[] r3, int r4, boolean r5, boolean r6) {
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

    public static int binarySearchFloor(long[] r4, long r5, boolean r7, boolean r8) {
            int r0 = java.util.Arrays.binarySearch(r4, r5)
            if (r0 >= 0) goto La
            int r0 = r0 + 2
            int r4 = -r0
            goto L1b
        La:
            int r1 = r0 + (-1)
            if (r1 < 0) goto L16
            r2 = r4[r1]
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto L16
            r0 = r1
            goto La
        L16:
            if (r7 == 0) goto L1a
            r4 = r0
            goto L1b
        L1a:
            r4 = r1
        L1b:
            if (r8 == 0) goto L22
            r5 = 0
            int r4 = java.lang.Math.max(r5, r4)
        L22:
            return r4
    }

    public static /* synthetic */ java.lang.Thread c(java.lang.String r0, java.lang.Runnable r1) {
            java.lang.Thread r0 = lambda$newSingleThreadExecutor$0(r0, r1)
            return r0
    }

    public static <T> T castNonNull(T r0) {
            return r0
    }

    public static <T> T[] castNonNullTypeArray(T[] r0) {
            return r0
    }

    public static int ceilDivide(int r0, int r1) {
            int r0 = r0 + r1
            int r0 = r0 + (-1)
            int r0 = r0 / r1
            return r0
    }

    public static long ceilDivide(long r2, long r4) {
            long r2 = r2 + r4
            r0 = 1
            long r2 = r2 - r0
            long r2 = r2 / r4
            return r2
    }

    @android.annotation.TargetApi(24)
    public static boolean checkCleartextTrafficPermitted(android.net.Uri... r7) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 24
            r2 = 1
            if (r0 >= r1) goto L8
            return r2
        L8:
            int r0 = r7.length
            r1 = 0
            r3 = r1
        Lb:
            if (r3 >= r0) goto L33
            r4 = r7[r3]
            java.lang.String r5 = r4.getScheme()
            java.lang.String r6 = "http"
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L30
            android.security.NetworkSecurityPolicy r5 = android.security.NetworkSecurityPolicy.getInstance()
            java.lang.String r4 = r4.getHost()
            java.lang.Object r4 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r4)
            java.lang.String r4 = (java.lang.String) r4
            boolean r4 = r5.isCleartextTrafficPermitted(r4)
            if (r4 != 0) goto L30
            return r1
        L30:
            int r3 = r3 + 1
            goto Lb
        L33:
            return r2
    }

    public static void closeQuietly(com.google.android.exoplayer2.upstream.DataSource r0) {
            if (r0 == 0) goto L5
            r0.close()     // Catch: java.io.IOException -> L5
        L5:
            return
    }

    public static void closeQuietly(java.io.Closeable r0) {
            if (r0 == 0) goto L5
            r0.close()     // Catch: java.io.IOException -> L5
        L5:
            return
    }

    public static int compareLong(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L6
            r0 = -1
            return r0
        L6:
            if (r0 != 0) goto La
            r0 = 0
            return r0
        La:
            r0 = 1
            return r0
    }

    public static float constrainValue(float r0, float r1, float r2) {
            float r0 = java.lang.Math.min(r0, r2)
            float r0 = java.lang.Math.max(r1, r0)
            return r0
    }

    public static int constrainValue(int r0, int r1, int r2) {
            int r0 = java.lang.Math.min(r0, r2)
            int r0 = java.lang.Math.max(r1, r0)
            return r0
    }

    public static long constrainValue(long r0, long r2, long r4) {
            long r0 = java.lang.Math.min(r0, r4)
            long r0 = java.lang.Math.max(r2, r0)
            return r0
    }

    public static boolean contains(java.lang.Object[] r4, java.lang.Object r5) {
            int r0 = r4.length
            r1 = 0
            r2 = r1
        L3:
            if (r2 >= r0) goto L12
            r3 = r4[r2]
            boolean r3 = areEqual(r3, r5)
            if (r3 == 0) goto Lf
            r4 = 1
            return r4
        Lf:
            int r2 = r2 + 1
            goto L3
        L12:
            return r1
    }

    public static int crc32(byte[] r3, int r4, int r5, int r6) {
        L0:
            if (r4 >= r5) goto L15
            int r0 = r6 << 8
            int[] r1 = com.google.android.exoplayer2.util.Util.CRC32_BYTES_MSBF
            int r6 = r6 >>> 24
            r2 = r3[r4]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r6 = r6 ^ r2
            r6 = r6 & 255(0xff, float:3.57E-43)
            r6 = r1[r6]
            r6 = r6 ^ r0
            int r4 = r4 + 1
            goto L0
        L15:
            return r6
    }

    public static int crc8(byte[] r2, int r3, int r4, int r5) {
        L0:
            if (r3 >= r4) goto Le
            int[] r0 = com.google.android.exoplayer2.util.Util.CRC8_BYTES_MSBF
            r1 = r2[r3]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r5 = r5 ^ r1
            r5 = r0[r5]
            int r3 = r3 + 1
            goto L0
        Le:
            return r5
    }

    public static android.os.Handler createHandler(android.os.Handler.Callback r1) {
            android.os.Looper r0 = getLooper()
            android.os.Handler r1 = createHandler(r0, r1)
            return r1
    }

    public static android.os.Handler createHandler(android.os.Looper r1, android.os.Handler.Callback r2) {
            android.os.Handler r0 = new android.os.Handler
            r0.<init>(r1, r2)
            return r0
    }

    private static java.util.HashMap<java.lang.String, java.lang.String> createIsoLanguageReplacementMap() {
            java.lang.String[] r0 = java.util.Locale.getISOLanguages()
            java.util.HashMap r1 = new java.util.HashMap
            int r2 = r0.length
            java.lang.String[] r3 = com.google.android.exoplayer2.util.Util.additionalIsoLanguageReplacements
            int r3 = r3.length
            int r2 = r2 + r3
            r1.<init>(r2)
            int r2 = r0.length
            r3 = 0
            r4 = r3
        L11:
            if (r4 >= r2) goto L2a
            r5 = r0[r4]
            java.util.Locale r6 = new java.util.Locale     // Catch: java.util.MissingResourceException -> L27
            r6.<init>(r5)     // Catch: java.util.MissingResourceException -> L27
            java.lang.String r6 = r6.getISO3Language()     // Catch: java.util.MissingResourceException -> L27
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch: java.util.MissingResourceException -> L27
            if (r7 != 0) goto L27
            r1.put(r6, r5)     // Catch: java.util.MissingResourceException -> L27
        L27:
            int r4 = r4 + 1
            goto L11
        L2a:
            java.lang.String[] r0 = com.google.android.exoplayer2.util.Util.additionalIsoLanguageReplacements
            int r2 = r0.length
            if (r3 >= r2) goto L3b
            r2 = r0[r3]
            int r4 = r3 + 1
            r0 = r0[r4]
            r1.put(r2, r0)
            int r3 = r3 + 2
            goto L2a
        L3b:
            return r1
    }

    public static java.io.File createTempDirectory(android.content.Context r0, java.lang.String r1) throws java.io.IOException {
            java.io.File r0 = createTempFile(r0, r1)
            r0.delete()
            r0.mkdir()
            return r0
    }

    public static java.io.File createTempFile(android.content.Context r1, java.lang.String r2) throws java.io.IOException {
            r0 = 0
            java.io.File r1 = r1.getCacheDir()
            java.io.File r1 = java.io.File.createTempFile(r2, r0, r1)
            return r1
    }

    public static java.lang.String escapeFileName(java.lang.String r6) {
            int r0 = r6.length()
            r1 = 0
            r2 = r1
            r3 = r2
        L7:
            if (r2 >= r0) goto L18
            char r4 = r6.charAt(r2)
            boolean r4 = shouldEscapeCharacter(r4)
            if (r4 == 0) goto L15
            int r3 = r3 + 1
        L15:
            int r2 = r2 + 1
            goto L7
        L18:
            if (r3 != 0) goto L1b
            return r6
        L1b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r4 = r3 * 2
            int r4 = r4 + r0
            r2.<init>(r4)
        L23:
            if (r3 <= 0) goto L45
            int r4 = r1 + 1
            char r1 = r6.charAt(r1)
            boolean r5 = shouldEscapeCharacter(r1)
            if (r5 == 0) goto L40
            r5 = 37
            r2.append(r5)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r2.append(r1)
            int r3 = r3 + (-1)
            goto L43
        L40:
            r2.append(r1)
        L43:
            r1 = r4
            goto L23
        L45:
            if (r1 >= r0) goto L4a
            r2.append(r6, r1, r0)
        L4a:
            java.lang.String r6 = r2.toString()
            return r6
    }

    public static java.lang.String formatInvariant(java.lang.String r1, java.lang.Object... r2) {
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r1 = java.lang.String.format(r0, r1, r2)
            return r1
    }

    public static java.lang.String fromUtf8Bytes(byte[] r2) {
            java.lang.String r0 = new java.lang.String
            java.lang.String r1 = "UTF-8"
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r1)
            r0.<init>(r2, r1)
            return r0
    }

    public static java.lang.String fromUtf8Bytes(byte[] r2, int r3, int r4) {
            java.lang.String r0 = new java.lang.String
            java.lang.String r1 = "UTF-8"
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r1)
            r0.<init>(r2, r3, r4, r1)
            return r0
    }

    public static int getAudioContentTypeForStreamType(int r3) {
            r0 = 1
            if (r3 == 0) goto L14
            r1 = 4
            if (r3 == r0) goto L13
            r0 = 2
            if (r3 == r0) goto L13
            if (r3 == r1) goto L13
            r2 = 5
            if (r3 == r2) goto L13
            r2 = 8
            if (r3 == r2) goto L13
            return r0
        L13:
            return r1
        L14:
            return r0
    }

    public static int getAudioTrackChannelConfig(int r5) {
            r0 = 10
            r1 = 6396(0x18fc, float:8.963E-42)
            r2 = 32
            if (r5 == r0) goto L35
            r0 = 12
            if (r5 == r0) goto L31
            r3 = 24
            r4 = 0
            if (r5 == r3) goto L28
            switch(r5) {
                case 1: goto L26;
                case 2: goto L25;
                case 3: goto L22;
                case 4: goto L1f;
                case 5: goto L1c;
                case 6: goto L19;
                case 7: goto L16;
                case 8: goto L15;
                default: goto L14;
            }
        L14:
            return r4
        L15:
            return r1
        L16:
            r5 = 1276(0x4fc, float:1.788E-42)
            return r5
        L19:
            r5 = 252(0xfc, float:3.53E-43)
            return r5
        L1c:
            r5 = 220(0xdc, float:3.08E-43)
            return r5
        L1f:
            r5 = 204(0xcc, float:2.86E-43)
            return r5
        L22:
            r5 = 28
            return r5
        L25:
            return r0
        L26:
            r5 = 4
            return r5
        L28:
            int r5 = android.os.Build.VERSION.SDK_INT
            if (r5 < r2) goto L30
            r5 = 67108860(0x3fffffc, float:1.5046324E-36)
            return r5
        L30:
            return r4
        L31:
            r5 = 743676(0xb58fc, float:1.042112E-39)
            return r5
        L35:
            int r5 = android.os.Build.VERSION.SDK_INT
            if (r5 < r2) goto L3d
            r5 = 737532(0xb40fc, float:1.033502E-39)
            return r5
        L3d:
            return r1
    }

    public static int getAudioUsageForStreamType(int r2) {
            r0 = 2
            if (r2 == 0) goto L1b
            r1 = 1
            if (r2 == r1) goto L18
            if (r2 == r0) goto L16
            r0 = 4
            if (r2 == r0) goto L15
            r0 = 5
            if (r2 == r0) goto L15
            r0 = 8
            if (r2 == r0) goto L13
            return r1
        L13:
            r2 = 3
            return r2
        L15:
            return r0
        L16:
            r2 = 6
            return r2
        L18:
            r2 = 13
            return r2
        L1b:
            return r0
    }

    public static byte[] getBytesFromHexString(java.lang.String r6) {
            int r0 = r6.length()
            int r0 = r0 / 2
            byte[] r1 = new byte[r0]
            r2 = 0
        L9:
            if (r2 >= r0) goto L2a
            int r3 = r2 * 2
            char r4 = r6.charAt(r3)
            r5 = 16
            int r4 = java.lang.Character.digit(r4, r5)
            int r4 = r4 << 4
            int r3 = r3 + 1
            char r3 = r6.charAt(r3)
            int r3 = java.lang.Character.digit(r3, r5)
            int r3 = r3 + r4
            byte r3 = (byte) r3
            r1[r2] = r3
            int r2 = r2 + 1
            goto L9
        L2a:
            return r1
    }

    public static java.lang.String getCodecsOfType(java.lang.String r6, int r7) {
            java.lang.String[] r6 = splitCodecs(r6)
            int r0 = r6.length
            r1 = 0
            if (r0 != 0) goto L9
            return r1
        L9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r2 = r6.length
            r3 = 0
        L10:
            if (r3 >= r2) goto L2b
            r4 = r6[r3]
            int r5 = com.google.android.exoplayer2.util.MimeTypes.getTrackTypeOfCodec(r4)
            if (r7 != r5) goto L28
            int r5 = r0.length()
            if (r5 <= 0) goto L25
            java.lang.String r5 = ","
            r0.append(r5)
        L25:
            r0.append(r4)
        L28:
            int r3 = r3 + 1
            goto L10
        L2b:
            int r6 = r0.length()
            if (r6 <= 0) goto L36
            java.lang.String r6 = r0.toString()
            return r6
        L36:
            return r1
    }

    public static java.lang.String getCommaDelimitedSimpleClassNames(java.lang.Object[] r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
        L6:
            int r2 = r3.length
            if (r1 >= r2) goto L23
            r2 = r3[r1]
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getSimpleName()
            r0.append(r2)
            int r2 = r3.length
            int r2 = r2 + (-1)
            if (r1 >= r2) goto L20
            java.lang.String r2 = ", "
            r0.append(r2)
        L20:
            int r1 = r1 + 1
            goto L6
        L23:
            java.lang.String r3 = r0.toString()
            return r3
    }

    public static java.lang.String getCountryCode(android.content.Context r1) {
            if (r1 == 0) goto L1b
            java.lang.String r0 = "phone"
            java.lang.Object r1 = r1.getSystemService(r0)
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1
            if (r1 == 0) goto L1b
            java.lang.String r1 = r1.getNetworkCountryIso()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L1b
            java.lang.String r1 = toUpperInvariant(r1)
            return r1
        L1b:
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r1 = r1.getCountry()
            java.lang.String r1 = toUpperInvariant(r1)
            return r1
    }

    public static android.graphics.Point getCurrentDisplayModeSize(android.content.Context r1) {
            java.lang.String r0 = "window"
            java.lang.Object r0 = r1.getSystemService(r0)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            android.view.Display r0 = r0.getDefaultDisplay()
            android.graphics.Point r1 = getCurrentDisplayModeSize(r1, r0)
            return r1
    }

    public static android.graphics.Point getCurrentDisplayModeSize(android.content.Context r3, android.view.Display r4) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 29
            if (r0 > r1) goto L8c
            int r1 = r4.getDisplayId()
            if (r1 != 0) goto L8c
            boolean r1 = isTv(r3)
            if (r1 == 0) goto L8c
            java.lang.String r1 = "Sony"
            java.lang.String r2 = com.google.android.exoplayer2.util.Util.MANUFACTURER
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L3c
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.MODEL
            java.lang.String r2 = "BRAVIA"
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L3c
            android.content.pm.PackageManager r3 = r3.getPackageManager()
            java.lang.String r1 = "com.sony.dtv.hardware.panel.qfhd"
            boolean r3 = r3.hasSystemFeature(r1)
            if (r3 == 0) goto L3c
            android.graphics.Point r3 = new android.graphics.Point
            r4 = 3840(0xf00, float:5.381E-42)
            r0 = 2160(0x870, float:3.027E-42)
            r3.<init>(r4, r0)
            return r3
        L3c:
            r3 = 28
            if (r0 >= r3) goto L47
            java.lang.String r3 = "sys.display-size"
            java.lang.String r3 = getSystemProperty(r3)
            goto L4d
        L47:
            java.lang.String r3 = "vendor.display-size"
            java.lang.String r3 = getSystemProperty(r3)
        L4d:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L8c
            java.lang.String r0 = r3.trim()     // Catch: java.lang.NumberFormatException -> L79
            java.lang.String r1 = "x"
            java.lang.String[] r0 = split(r0, r1)     // Catch: java.lang.NumberFormatException -> L79
            int r1 = r0.length     // Catch: java.lang.NumberFormatException -> L79
            r2 = 2
            if (r1 != r2) goto L79
            r1 = 0
            r1 = r0[r1]     // Catch: java.lang.NumberFormatException -> L79
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L79
            r2 = 1
            r0 = r0[r2]     // Catch: java.lang.NumberFormatException -> L79
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L79
            if (r1 <= 0) goto L79
            if (r0 <= 0) goto L79
            android.graphics.Point r2 = new android.graphics.Point     // Catch: java.lang.NumberFormatException -> L79
            r2.<init>(r1, r0)     // Catch: java.lang.NumberFormatException -> L79
            return r2
        L79:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid display size: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "Util"
            com.google.android.exoplayer2.util.Log.e(r0, r3)
        L8c:
            android.graphics.Point r3 = new android.graphics.Point
            r3.<init>()
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 23
            if (r0 < r1) goto L9b
            getDisplaySizeV23(r4, r3)
            goto La6
        L9b:
            r1 = 17
            if (r0 < r1) goto La3
            getDisplaySizeV17(r4, r3)
            goto La6
        La3:
            getDisplaySizeV16(r4, r3)
        La6:
            return r3
    }

    private static void getDisplaySizeV16(android.view.Display r0, android.graphics.Point r1) {
            r0.getSize(r1)
            return
    }

    @android.annotation.TargetApi(17)
    private static void getDisplaySizeV17(android.view.Display r0, android.graphics.Point r1) {
            r0.getRealSize(r1)
            return
    }

    @android.annotation.TargetApi(23)
    private static void getDisplaySizeV23(android.view.Display r1, android.graphics.Point r2) {
            android.view.Display$Mode r1 = r1.getMode()
            int r0 = r1.getPhysicalWidth()
            r2.x = r0
            int r1 = r1.getPhysicalHeight()
            r2.y = r1
            return
    }

    public static java.util.UUID getDrmUuid(java.lang.String r3) {
            java.lang.String r0 = toLowerInvariant(r3)
            r0.getClass()
            r1 = -1
            int r2 = r0.hashCode()
            switch(r2) {
                case -1860423953: goto L26;
                case -1400551171: goto L1b;
                case 790309106: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L30
        L10:
            java.lang.String r2 = "clearkey"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L19
            goto L30
        L19:
            r1 = 2
            goto L30
        L1b:
            java.lang.String r2 = "widevine"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L24
            goto L30
        L24:
            r1 = 1
            goto L30
        L26:
            java.lang.String r2 = "playready"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L2f
            goto L30
        L2f:
            r1 = 0
        L30:
            switch(r1) {
                case 0: goto L40;
                case 1: goto L3d;
                case 2: goto L3a;
                default: goto L33;
            }
        L33:
            java.util.UUID r3 = java.util.UUID.fromString(r3)     // Catch: java.lang.RuntimeException -> L38
            return r3
        L38:
            r3 = 0
            return r3
        L3a:
            java.util.UUID r3 = com.google.android.exoplayer2.C.CLEARKEY_UUID
            return r3
        L3d:
            java.util.UUID r3 = com.google.android.exoplayer2.C.WIDEVINE_UUID
            return r3
        L40:
            java.util.UUID r3 = com.google.android.exoplayer2.C.PLAYREADY_UUID
            return r3
    }

    public static int getIntegerCodeForString(java.lang.String r4) {
            int r0 = r4.length()
            r1 = 4
            r2 = 0
            if (r0 > r1) goto La
            r1 = 1
            goto Lb
        La:
            r1 = r2
        Lb:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r1)
            r1 = r2
        Lf:
            if (r2 >= r0) goto L1b
            int r1 = r1 << 8
            char r3 = r4.charAt(r2)
            r1 = r1 | r3
            int r2 = r2 + 1
            goto Lf
        L1b:
            return r1
    }

    public static java.lang.String getLocaleLanguageTag(java.util.Locale r2) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 21
            if (r0 < r1) goto Lb
            java.lang.String r2 = getLocaleLanguageTagV21(r2)
            return r2
        Lb:
            java.lang.String r2 = r2.toString()
            return r2
    }

    @android.annotation.TargetApi(21)
    private static java.lang.String getLocaleLanguageTagV21(java.util.Locale r0) {
            java.lang.String r0 = r0.toLanguageTag()
            return r0
    }

    public static android.os.Looper getLooper() {
            android.os.Looper r0 = android.os.Looper.myLooper()
            if (r0 == 0) goto L7
            return r0
        L7:
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            return r0
    }

    public static long getMediaDurationForPlayoutDuration(long r2, float r4) {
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

    private static int getMobileNetworkType(android.net.NetworkInfo r0) {
            int r0 = r0.getSubtype()
            switch(r0) {
                case 1: goto L12;
                case 2: goto L12;
                case 3: goto L10;
                case 4: goto L10;
                case 5: goto L10;
                case 6: goto L10;
                case 7: goto L10;
                case 8: goto L10;
                case 9: goto L10;
                case 10: goto L10;
                case 11: goto L10;
                case 12: goto L10;
                case 13: goto Le;
                case 14: goto L10;
                case 15: goto L10;
                case 16: goto L7;
                case 17: goto L10;
                case 18: goto Lc;
                case 19: goto L7;
                case 20: goto L9;
                default: goto L7;
            }
        L7:
            r0 = 6
            return r0
        L9:
            r0 = 9
            return r0
        Lc:
            r0 = 2
            return r0
        Le:
            r0 = 5
            return r0
        L10:
            r0 = 4
            return r0
        L12:
            r0 = 3
            return r0
    }

    public static int getNetworkType(android.content.Context r2) {
            r0 = 0
            if (r2 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "connectivity"
            java.lang.Object r2 = r2.getSystemService(r1)
            android.net.ConnectivityManager r2 = (android.net.ConnectivityManager) r2
            if (r2 != 0) goto Lf
            return r0
        Lf:
            android.net.NetworkInfo r2 = r2.getActiveNetworkInfo()     // Catch: java.lang.SecurityException -> L3f
            r0 = 1
            if (r2 == 0) goto L3f
            boolean r1 = r2.isConnected()
            if (r1 != 0) goto L1d
            goto L3f
        L1d:
            int r1 = r2.getType()
            if (r1 == 0) goto L3a
            if (r1 == r0) goto L38
            r0 = 4
            if (r1 == r0) goto L3a
            r0 = 5
            if (r1 == r0) goto L3a
            r2 = 6
            if (r1 == r2) goto L37
            r2 = 9
            if (r1 == r2) goto L35
            r2 = 8
            return r2
        L35:
            r2 = 7
            return r2
        L37:
            return r0
        L38:
            r2 = 2
            return r2
        L3a:
            int r2 = getMobileNetworkType(r2)
            return r2
        L3f:
            return r0
    }

    public static int getPcmEncoding(int r1) {
            r0 = 8
            if (r1 == r0) goto L1a
            r0 = 16
            if (r1 == r0) goto L18
            r0 = 24
            if (r1 == r0) goto L15
            r0 = 32
            if (r1 == r0) goto L12
            r1 = 0
            return r1
        L12:
            r1 = 805306368(0x30000000, float:4.656613E-10)
            return r1
        L15:
            r1 = 536870912(0x20000000, float:1.0842022E-19)
            return r1
        L18:
            r1 = 2
            return r1
        L1a:
            r1 = 3
            return r1
    }

    public static int getPcmFrameSize(int r4, int r5) {
            r0 = 2
            if (r4 == r0) goto L20
            r1 = 3
            if (r4 == r1) goto L1f
            r2 = 4
            if (r4 == r2) goto L1e
            r3 = 268435456(0x10000000, float:2.524355E-29)
            if (r4 == r3) goto L20
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            if (r4 == r0) goto L1c
            r0 = 805306368(0x30000000, float:4.656613E-10)
            if (r4 != r0) goto L16
            goto L1e
        L16:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            r4.<init>()
            throw r4
        L1c:
            int r5 = r5 * r1
            return r5
        L1e:
            int r5 = r5 * r2
        L1f:
            return r5
        L20:
            int r5 = r5 * r0
            return r5
    }

    public static long getPlayoutDurationForMediaDuration(long r2, float r4) {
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

    public static com.google.android.exoplayer2.RendererCapabilities[] getRendererCapabilities(com.google.android.exoplayer2.RenderersFactory r7) {
            android.os.Handler r1 = new android.os.Handler
            r1.<init>()
            com.google.android.exoplayer2.util.Util$1 r2 = new com.google.android.exoplayer2.util.Util$1
            r2.<init>()
            com.google.android.exoplayer2.util.Util$2 r3 = new com.google.android.exoplayer2.util.Util$2
            r3.<init>()
            com.google.android.exoplayer2.util.d r4 = new com.google.android.exoplayer2.util.d
            r4.<init>()
            com.google.android.exoplayer2.util.e r5 = new com.google.android.exoplayer2.util.e
            r5.<init>()
            r6 = 0
            r0 = r7
            com.google.android.exoplayer2.Renderer[] r7 = r0.createRenderers(r1, r2, r3, r4, r5, r6)
            int r0 = r7.length
            com.google.android.exoplayer2.RendererCapabilities[] r0 = new com.google.android.exoplayer2.RendererCapabilities[r0]
            r1 = 0
        L23:
            int r2 = r7.length
            if (r1 >= r2) goto L31
            r2 = r7[r1]
            com.google.android.exoplayer2.RendererCapabilities r2 = r2.getCapabilities()
            r0[r1] = r2
            int r1 = r1 + 1
            goto L23
        L31:
            return r0
    }

    public static int getStreamTypeForAudioUsage(int r1) {
            r0 = 13
            if (r1 == r0) goto L14
            switch(r1) {
                case 2: goto L12;
                case 3: goto Lf;
                case 4: goto Ld;
                case 5: goto Lb;
                case 6: goto L9;
                case 7: goto Lb;
                case 8: goto Lb;
                case 9: goto Lb;
                case 10: goto Lb;
                default: goto L7;
            }
        L7:
            r1 = 3
            return r1
        L9:
            r1 = 2
            return r1
        Lb:
            r1 = 5
            return r1
        Ld:
            r1 = 4
            return r1
        Lf:
            r1 = 8
            return r1
        L12:
            r1 = 0
            return r1
        L14:
            r1 = 1
            return r1
    }

    public static java.lang.String getStringForTime(java.lang.StringBuilder r9, java.util.Formatter r10, long r11) {
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            r1 = 0
            if (r0 != 0) goto Lc
            r11 = r1
        Lc:
            r3 = 500(0x1f4, double:2.47E-321)
            long r11 = r11 + r3
            r3 = 1000(0x3e8, double:4.94E-321)
            long r11 = r11 / r3
            r3 = 60
            long r5 = r11 % r3
            long r7 = r11 / r3
            long r7 = r7 % r3
            r3 = 3600(0xe10, double:1.7786E-320)
            long r11 = r11 / r3
            r0 = 0
            r9.setLength(r0)
            int r9 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r9 <= 0) goto L3f
            java.lang.Long r9 = java.lang.Long.valueOf(r11)
            java.lang.Long r11 = java.lang.Long.valueOf(r7)
            java.lang.Long r12 = java.lang.Long.valueOf(r5)
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r11, r12}
            java.lang.String r11 = "%d:%02d:%02d"
            java.util.Formatter r9 = r10.format(r11, r9)
            java.lang.String r9 = r9.toString()
            return r9
        L3f:
            java.lang.Long r9 = java.lang.Long.valueOf(r7)
            java.lang.Long r11 = java.lang.Long.valueOf(r5)
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r11}
            java.lang.String r11 = "%02d:%02d"
            java.util.Formatter r9 = r10.format(r11, r9)
            java.lang.String r9 = r9.toString()
            return r9
    }

    public static java.lang.String[] getSystemLanguageCodes() {
            java.lang.String[] r0 = getSystemLocales()
            r1 = 0
        L5:
            int r2 = r0.length
            if (r1 >= r2) goto L13
            r2 = r0[r1]
            java.lang.String r2 = normalizeLanguageCode(r2)
            r0[r1] = r2
            int r1 = r1 + 1
            goto L5
        L13:
            return r0
    }

    private static java.lang.String[] getSystemLocales() {
            android.content.res.Resources r0 = android.content.res.Resources.getSystem()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r1 = com.google.android.exoplayer2.util.Util.SDK_INT
            r2 = 24
            if (r1 < r2) goto L13
            java.lang.String[] r0 = getSystemLocalesV24(r0)
            return r0
        L13:
            r1 = 1
            java.lang.String[] r1 = new java.lang.String[r1]
            java.util.Locale r0 = r0.locale
            java.lang.String r0 = getLocaleLanguageTag(r0)
            r2 = 0
            r1[r2] = r0
            return r1
    }

    @android.annotation.TargetApi(24)
    private static java.lang.String[] getSystemLocalesV24(android.content.res.Configuration r1) {
            android.os.LocaleList r1 = r1.getLocales()
            java.lang.String r1 = r1.toLanguageTags()
            java.lang.String r0 = ","
            java.lang.String[] r1 = split(r1, r0)
            return r1
    }

    private static java.lang.String getSystemProperty(java.lang.String r3) {
            java.lang.String r0 = "android.os.SystemProperties"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Exception -> L1d
            java.lang.String r1 = "get"
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch: java.lang.Exception -> L1d
            java.lang.reflect.Method r1 = r0.getMethod(r1, r2)     // Catch: java.lang.Exception -> L1d
            java.lang.Object[] r2 = new java.lang.Object[]{r3}     // Catch: java.lang.Exception -> L1d
            java.lang.Object r0 = r1.invoke(r0, r2)     // Catch: java.lang.Exception -> L1d
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L1d
            return r0
        L1d:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to read system property "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.lang.String r1 = "Util"
            com.google.android.exoplayer2.util.Log.e(r1, r3, r0)
            r3 = 0
            return r3
    }

    public static java.lang.String getTrackTypeString(int r2) {
            switch(r2) {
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
            java.lang.String r2 = "none"
            return r2
        L16:
            java.lang.String r2 = "camera motion"
            return r2
        L19:
            java.lang.String r2 = "metadata"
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
    }

    public static java.lang.String getUserAgent(android.content.Context r2, java.lang.String r3) {
            java.lang.String r0 = r2.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L10
            android.content.pm.PackageManager r2 = r2.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L10
            r1 = 0
            android.content.pm.PackageInfo r2 = r2.getPackageInfo(r0, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L10
            java.lang.String r2 = r2.versionName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L10
            goto L12
        L10:
            java.lang.String r2 = "?"
        L12:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r3)
            java.lang.String r3 = "/"
            r0.append(r3)
            r0.append(r2)
            java.lang.String r2 = " (Linux;Android "
            r0.append(r2)
            java.lang.String r2 = android.os.Build.VERSION.RELEASE
            java.lang.String r3 = ") ExoPlayerLib/2.11.2"
            java.lang.String r2 = J3.B.a(r0, r2, r3)
            return r2
    }

    public static byte[] getUtf8Bytes(java.lang.String r1) {
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            byte[] r1 = r1.getBytes(r0)
            return r1
    }

    public static int inferContentType(android.net.Uri r0) {
            java.lang.String r0 = r0.getPath()
            if (r0 != 0) goto L8
            r0 = 3
            return r0
        L8:
            int r0 = inferContentType(r0)
            return r0
    }

    public static int inferContentType(android.net.Uri r1, java.lang.String r2) {
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto Lb
            int r1 = inferContentType(r1)
            return r1
        Lb:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "."
            r1.<init>(r0)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            int r1 = inferContentType(r1)
            return r1
    }

    public static int inferContentType(java.lang.String r1) {
            java.lang.String r1 = toLowerInvariant(r1)
            java.lang.String r0 = ".mpd"
            boolean r0 = r1.endsWith(r0)
            if (r0 == 0) goto Le
            r1 = 0
            return r1
        Le:
            java.lang.String r0 = ".m3u8"
            boolean r0 = r1.endsWith(r0)
            if (r0 == 0) goto L18
            r1 = 2
            return r1
        L18:
            java.lang.String r0 = ".*\\.ism(l)?(/manifest(\\(.+\\))?)?"
            boolean r1 = r1.matches(r0)
            if (r1 == 0) goto L22
            r1 = 1
            return r1
        L22:
            r1 = 3
            return r1
    }

    public static boolean inflate(com.google.android.exoplayer2.util.ParsableByteArray r4, com.google.android.exoplayer2.util.ParsableByteArray r5, java.util.zip.Inflater r6) {
            int r0 = r4.bytesLeft()
            r1 = 0
            if (r0 > 0) goto L8
            return r1
        L8:
            byte[] r0 = r5.data
            int r2 = r0.length
            int r3 = r4.bytesLeft()
            if (r2 >= r3) goto L19
            int r0 = r4.bytesLeft()
            int r0 = r0 * 2
            byte[] r0 = new byte[r0]
        L19:
            if (r6 != 0) goto L20
            java.util.zip.Inflater r6 = new java.util.zip.Inflater
            r6.<init>()
        L20:
            byte[] r2 = r4.data
            int r3 = r4.getPosition()
            int r4 = r4.bytesLeft()
            r6.setInput(r2, r3, r4)
            r4 = r1
        L2e:
            int r2 = r0.length     // Catch: java.lang.Throwable -> L43 java.util.zip.DataFormatException -> L65
            int r2 = r2 - r4
            int r2 = r6.inflate(r0, r4, r2)     // Catch: java.lang.Throwable -> L43 java.util.zip.DataFormatException -> L65
            int r4 = r4 + r2
            boolean r2 = r6.finished()     // Catch: java.lang.Throwable -> L43 java.util.zip.DataFormatException -> L65
            if (r2 == 0) goto L45
            r5.reset(r0, r4)     // Catch: java.lang.Throwable -> L43 java.util.zip.DataFormatException -> L65
            r6.reset()
            r4 = 1
            return r4
        L43:
            r4 = move-exception
            goto L61
        L45:
            boolean r2 = r6.needsDictionary()     // Catch: java.lang.Throwable -> L43 java.util.zip.DataFormatException -> L65
            if (r2 != 0) goto L5d
            boolean r2 = r6.needsInput()     // Catch: java.lang.Throwable -> L43 java.util.zip.DataFormatException -> L65
            if (r2 == 0) goto L52
            goto L5d
        L52:
            int r2 = r0.length     // Catch: java.lang.Throwable -> L43 java.util.zip.DataFormatException -> L65
            if (r4 != r2) goto L2e
            int r2 = r0.length     // Catch: java.lang.Throwable -> L43 java.util.zip.DataFormatException -> L65
            int r2 = r2 * 2
            byte[] r0 = java.util.Arrays.copyOf(r0, r2)     // Catch: java.lang.Throwable -> L43 java.util.zip.DataFormatException -> L65
            goto L2e
        L5d:
            r6.reset()
            return r1
        L61:
            r6.reset()
            throw r4
        L65:
            r6.reset()
            return r1
    }

    public static boolean isAutomotive(android.content.Context r2) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 23
            if (r0 < r1) goto L14
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            java.lang.String r0 = "android.hardware.type.automotive"
            boolean r2 = r2.hasSystemFeature(r0)
            if (r2 == 0) goto L14
            r2 = 1
            return r2
        L14:
            r2 = 0
            return r2
    }

    public static boolean isEncodingHighResolutionIntegerPcm(int r1) {
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            if (r1 == r0) goto Lb
            r0 = 805306368(0x30000000, float:4.656613E-10)
            if (r1 != r0) goto L9
            goto Lb
        L9:
            r1 = 0
            return r1
        Lb:
            r1 = 1
            return r1
    }

    public static boolean isEncodingLinearPcm(int r1) {
            r0 = 3
            if (r1 == r0) goto L18
            r0 = 2
            if (r1 == r0) goto L18
            r0 = 268435456(0x10000000, float:2.524355E-29)
            if (r1 == r0) goto L18
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            if (r1 == r0) goto L18
            r0 = 805306368(0x30000000, float:4.656613E-10)
            if (r1 == r0) goto L18
            r0 = 4
            if (r1 != r0) goto L16
            goto L18
        L16:
            r1 = 0
            return r1
        L18:
            r1 = 1
            return r1
    }

    public static boolean isLinebreak(int r1) {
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

    public static boolean isLocalFileUri(android.net.Uri r1) {
            java.lang.String r1 = r1.getScheme()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L15
            java.lang.String r0 = "file"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L13
            goto L15
        L13:
            r1 = 0
            return r1
        L15:
            r1 = 1
            return r1
    }

    public static boolean isTv(android.content.Context r1) {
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

    private static /* synthetic */ void lambda$getRendererCapabilities$1(java.util.List r0) {
            return
    }

    private static /* synthetic */ void lambda$getRendererCapabilities$2(com.google.android.exoplayer2.metadata.Metadata r0) {
            return
    }

    private static /* synthetic */ java.lang.Thread lambda$newSingleThreadExecutor$0(java.lang.String r1, java.lang.Runnable r2) {
            java.lang.Thread r0 = new java.lang.Thread
            r0.<init>(r2, r1)
            return r0
    }

    public static int linearSearch(int[] r2, int r3) {
            r0 = 0
        L1:
            int r1 = r2.length
            if (r0 >= r1) goto Lc
            r1 = r2[r0]
            if (r1 != r3) goto L9
            return r0
        L9:
            int r0 = r0 + 1
            goto L1
        Lc:
            r2 = -1
            return r2
    }

    private static java.lang.String maybeReplaceGrandfatheredLanguageTags(java.lang.String r4) {
            r0 = 0
        L1:
            java.lang.String[] r1 = com.google.android.exoplayer2.util.Util.isoGrandfatheredTagReplacements
            int r2 = r1.length
            if (r0 >= r2) goto L2f
            r2 = r1[r0]
            boolean r2 = r4.startsWith(r2)
            if (r2 == 0) goto L2c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r3 = r0 + 1
            r3 = r1[r3]
            r2.append(r3)
            r0 = r1[r0]
            int r0 = r0.length()
            java.lang.String r4 = r4.substring(r0)
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            return r4
        L2c:
            int r0 = r0 + 2
            goto L1
        L2f:
            return r4
    }

    @android.annotation.TargetApi(23)
    public static boolean maybeRequestReadExternalStoragePermission(android.app.Activity r4, android.net.Uri... r5) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 23
            r2 = 0
            if (r0 >= r1) goto L8
            return r2
        L8:
            int r0 = r5.length
            r1 = r2
        La:
            if (r1 >= r0) goto L28
            r3 = r5[r1]
            boolean r3 = isLocalFileUri(r3)
            if (r3 == 0) goto L25
            java.lang.String r5 = "android.permission.READ_EXTERNAL_STORAGE"
            int r0 = r4.checkSelfPermission(r5)
            if (r0 == 0) goto L28
            java.lang.String[] r5 = new java.lang.String[]{r5}
            r4.requestPermissions(r5, r2)
            r4 = 1
            return r4
        L25:
            int r1 = r1 + 1
            goto La
        L28:
            return r2
    }

    public static java.util.concurrent.ExecutorService newSingleThreadExecutor(java.lang.String r1) {
            com.google.android.exoplayer2.util.f r0 = new com.google.android.exoplayer2.util.f
            r0.<init>(r1)
            java.util.concurrent.ExecutorService r1 = java.util.concurrent.Executors.newSingleThreadExecutor(r0)
            return r1
    }

    public static java.lang.String normalizeLanguageCode(java.lang.String r3) {
            if (r3 != 0) goto L4
            r3 = 0
            return r3
        L4:
            r0 = 95
            r1 = 45
            java.lang.String r0 = r3.replace(r0, r1)
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L1c
            java.lang.String r1 = "und"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L1b
            goto L1c
        L1b:
            r3 = r0
        L1c:
            java.lang.String r3 = toLowerInvariant(r3)
            java.lang.String r0 = "-"
            java.lang.String[] r0 = splitAtFirst(r3, r0)
            r1 = 0
            r0 = r0[r1]
            java.util.HashMap<java.lang.String, java.lang.String> r1 = com.google.android.exoplayer2.util.Util.languageTagReplacementMap
            if (r1 != 0) goto L33
            java.util.HashMap r1 = createIsoLanguageReplacementMap()
            com.google.android.exoplayer2.util.Util.languageTagReplacementMap = r1
        L33:
            java.util.HashMap<java.lang.String, java.lang.String> r1 = com.google.android.exoplayer2.util.Util.languageTagReplacementMap
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L51
            java.lang.StringBuilder r2 = G3.f.c(r1)
            int r0 = r0.length()
            java.lang.String r3 = r3.substring(r0)
            r2.append(r3)
            java.lang.String r3 = r2.toString()
            r0 = r1
        L51:
            java.lang.String r1 = "no"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L6b
            java.lang.String r1 = "i"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L6b
            java.lang.String r1 = "zh"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L6a
            goto L6b
        L6a:
            return r3
        L6b:
            java.lang.String r3 = maybeReplaceGrandfatheredLanguageTags(r3)
            return r3
    }

    public static <T> T[] nullSafeArrayAppend(T[] r1, T r2) {
            int r0 = r1.length
            int r0 = r0 + 1
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            int r1 = r1.length
            r0[r1] = r2
            java.lang.Object[] r1 = castNonNullTypeArray(r0)
            return r1
    }

    public static <T> T[] nullSafeArrayConcatenation(T[] r3, T[] r4) {
            int r0 = r3.length
            int r1 = r4.length
            int r0 = r0 + r1
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r3, r0)
            int r3 = r3.length
            int r1 = r4.length
            r2 = 0
            java.lang.System.arraycopy(r4, r2, r0, r3, r1)
            return r0
    }

    public static <T> T[] nullSafeArrayCopy(T[] r1, int r2) {
            int r0 = r1.length
            if (r2 > r0) goto L5
            r0 = 1
            goto L6
        L5:
            r0 = 0
        L6:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            return r1
    }

    public static <T> T[] nullSafeArrayCopyOfRange(T[] r3, int r4, int r5) {
            r0 = 0
            r1 = 1
            if (r4 < 0) goto L6
            r2 = r1
            goto L7
        L6:
            r2 = r0
        L7:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r2)
            int r2 = r3.length
            if (r5 > r2) goto Le
            r0 = r1
        Le:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            java.lang.Object[] r3 = java.util.Arrays.copyOfRange(r3, r4, r5)
            return r3
    }

    public static long parseXsDateTime(java.lang.String r10) throws com.google.android.exoplayer2.ParserException {
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.util.Util.XS_DATE_TIME_PATTERN
            java.util.regex.Matcher r0 = r0.matcher(r10)
            boolean r1 = r0.matches()
            if (r1 == 0) goto Ld1
            r10 = 9
            java.lang.String r1 = r0.group(r10)
            r2 = 0
            if (r1 != 0) goto L16
            goto L4b
        L16:
            java.lang.String r10 = r0.group(r10)
            java.lang.String r1 = "Z"
            boolean r10 = r10.equalsIgnoreCase(r1)
            if (r10 == 0) goto L23
            goto L4b
        L23:
            r10 = 12
            java.lang.String r10 = r0.group(r10)
            int r10 = java.lang.Integer.parseInt(r10)
            int r10 = r10 * 60
            r1 = 13
            java.lang.String r1 = r0.group(r1)
            int r1 = java.lang.Integer.parseInt(r1)
            int r2 = r1 + r10
            r10 = 11
            java.lang.String r10 = r0.group(r10)
            java.lang.String r1 = "-"
            boolean r10 = r1.equals(r10)
            if (r10 == 0) goto L4b
            int r2 = r2 * (-1)
        L4b:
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
            if (r4 != 0) goto Lc4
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
        Lc4:
            long r0 = r3.getTimeInMillis()
            if (r2 == 0) goto Ld0
            r10 = 60000(0xea60, float:8.4078E-41)
            int r2 = r2 * r10
            long r2 = (long) r2
            long r0 = r0 - r2
        Ld0:
            return r0
        Ld1:
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            java.lang.String r1 = "Invalid date/time format: "
            java.lang.String r10 = A.b.e(r1, r10)
            r0.<init>(r10)
            throw r0
    }

    public static long parseXsDuration(java.lang.String r14) {
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.util.Util.XS_DURATION_PATTERN
            java.util.regex.Matcher r0 = r0.matcher(r14)
            boolean r1 = r0.matches()
            r2 = 4652007308841189376(0x408f400000000000, double:1000.0)
            r4 = 4660134898793709568(0x40ac200000000000, double:3600.0)
            if (r1 == 0) goto L91
            r14 = 1
            java.lang.String r14 = r0.group(r14)
            boolean r14 = android.text.TextUtils.isEmpty(r14)
            r1 = 3
            java.lang.String r1 = r0.group(r1)
            r6 = 0
            if (r1 == 0) goto L33
            double r8 = java.lang.Double.parseDouble(r1)
            r10 = 4719236203218468864(0x417e1852c0000000, double:3.1556908E7)
            double r8 = r8 * r10
            goto L34
        L33:
            r8 = r6
        L34:
            r1 = 5
            java.lang.String r1 = r0.group(r1)
            if (r1 == 0) goto L46
            double r10 = java.lang.Double.parseDouble(r1)
            r12 = 4702901732848435200(0x4144103580000000, double:2629739.0)
            double r10 = r10 * r12
            goto L47
        L46:
            r10 = r6
        L47:
            double r8 = r8 + r10
            r1 = 7
            java.lang.String r1 = r0.group(r1)
            if (r1 == 0) goto L5a
            double r10 = java.lang.Double.parseDouble(r1)
            r12 = 4680673776000565248(0x40f5180000000000, double:86400.0)
            double r10 = r10 * r12
            goto L5b
        L5a:
            r10 = r6
        L5b:
            double r8 = r8 + r10
            r1 = 10
            java.lang.String r1 = r0.group(r1)
            if (r1 == 0) goto L6a
            double r10 = java.lang.Double.parseDouble(r1)
            double r10 = r10 * r4
            goto L6b
        L6a:
            r10 = r6
        L6b:
            double r8 = r8 + r10
            r1 = 12
            java.lang.String r1 = r0.group(r1)
            if (r1 == 0) goto L7c
            double r4 = java.lang.Double.parseDouble(r1)
            r10 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r4 = r4 * r10
            goto L7d
        L7c:
            r4 = r6
        L7d:
            double r8 = r8 + r4
            r1 = 14
            java.lang.String r0 = r0.group(r1)
            if (r0 == 0) goto L8a
            double r6 = java.lang.Double.parseDouble(r0)
        L8a:
            double r8 = r8 + r6
            double r8 = r8 * r2
            long r0 = (long) r8
            if (r14 != 0) goto L90
            long r0 = -r0
        L90:
            return r0
        L91:
            double r0 = java.lang.Double.parseDouble(r14)
            double r0 = r0 * r4
            double r0 = r0 * r2
            long r0 = (long) r0
            return r0
    }

    public static boolean readBoolean(android.os.Parcel r0) {
            int r0 = r0.readInt()
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public static void recursiveDelete(java.io.File r4) {
            java.io.File[] r0 = r4.listFiles()
            if (r0 == 0) goto L12
            int r1 = r0.length
            r2 = 0
        L8:
            if (r2 >= r1) goto L12
            r3 = r0[r2]
            recursiveDelete(r3)
            int r2 = r2 + 1
            goto L8
        L12:
            r4.delete()
            return
    }

    public static <T> void removeRange(java.util.List<T> r1, int r2, int r3) {
            if (r2 < 0) goto L14
            int r0 = r1.size()
            if (r3 > r0) goto L14
            if (r2 > r3) goto L14
            if (r2 == r3) goto L13
            java.util.List r1 = r1.subList(r2, r3)
            r1.clear()
        L13:
            return
        L14:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>()
            throw r1
    }

    public static long resolveSeekPositionUs(long r7, com.google.android.exoplayer2.SeekParameters r9, long r10, long r12) {
            com.google.android.exoplayer2.SeekParameters r0 = com.google.android.exoplayer2.SeekParameters.EXACT
            boolean r0 = r0.equals(r9)
            if (r0 == 0) goto L9
            return r7
        L9:
            long r3 = r9.toleranceBeforeUs
            r5 = -9223372036854775808
            r1 = r7
            long r7 = subtractWithOverflowDefault(r1, r3, r5)
            r0 = r1
            long r2 = r9.toleranceAfterUs
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r2 = addWithOverflowDefault(r0, r2, r4)
            int r9 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            r4 = 0
            r5 = 1
            if (r9 > 0) goto L2a
            int r9 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r9 > 0) goto L2a
            r9 = r5
            goto L2b
        L2a:
            r9 = r4
        L2b:
            int r6 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r6 > 0) goto L34
            int r2 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r2 > 0) goto L34
            r4 = r5
        L34:
            if (r9 == 0) goto L49
            if (r4 == 0) goto L49
            long r7 = r10 - r0
            long r7 = java.lang.Math.abs(r7)
            long r0 = r12 - r0
            long r0 = java.lang.Math.abs(r0)
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 > 0) goto L4e
            goto L4b
        L49:
            if (r9 == 0) goto L4c
        L4b:
            return r10
        L4c:
            if (r4 == 0) goto L4f
        L4e:
            return r12
        L4f:
            return r7
    }

    public static long scaleLargeTimestamp(long r5, long r7, long r9) {
            int r0 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            r1 = 0
            if (r0 < 0) goto Lf
            long r3 = r9 % r7
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto Lf
            long r9 = r9 / r7
            long r5 = r5 / r9
            return r5
        Lf:
            if (r0 >= 0) goto L1a
            long r3 = r7 % r9
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L1a
            long r7 = r7 / r9
            long r7 = r7 * r5
            return r7
        L1a:
            double r7 = (double) r7
            double r9 = (double) r9
            double r7 = r7 / r9
            double r5 = (double) r5
            double r5 = r5 * r7
            long r5 = (long) r5
            return r5
    }

    public static long[] scaleLargeTimestamps(java.util.List<java.lang.Long> r8, long r9, long r11) {
            int r0 = r8.size()
            long[] r1 = new long[r0]
            int r2 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            r3 = 0
            r5 = 0
            if (r2 < 0) goto L26
            long r6 = r11 % r9
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 != 0) goto L26
            long r11 = r11 / r9
        L14:
            if (r5 >= r0) goto L58
            java.lang.Object r9 = r8.get(r5)
            java.lang.Long r9 = (java.lang.Long) r9
            long r9 = r9.longValue()
            long r9 = r9 / r11
            r1[r5] = r9
            int r5 = r5 + 1
            goto L14
        L26:
            if (r2 >= 0) goto L41
            long r6 = r9 % r11
            int r2 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r2 != 0) goto L41
            long r9 = r9 / r11
        L2f:
            if (r5 >= r0) goto L58
            java.lang.Object r11 = r8.get(r5)
            java.lang.Long r11 = (java.lang.Long) r11
            long r11 = r11.longValue()
            long r11 = r11 * r9
            r1[r5] = r11
            int r5 = r5 + 1
            goto L2f
        L41:
            double r9 = (double) r9
            double r11 = (double) r11
            double r9 = r9 / r11
        L44:
            if (r5 >= r0) goto L58
            java.lang.Object r11 = r8.get(r5)
            java.lang.Long r11 = (java.lang.Long) r11
            long r11 = r11.longValue()
            double r11 = (double) r11
            double r11 = r11 * r9
            long r11 = (long) r11
            r1[r5] = r11
            int r5 = r5 + 1
            goto L44
        L58:
            return r1
    }

    public static void scaleLargeTimestampsInPlace(long[] r6, long r7, long r9) {
            int r0 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            r1 = 0
            r3 = 0
            if (r0 < 0) goto L19
            long r4 = r9 % r7
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L19
            long r9 = r9 / r7
        Le:
            int r7 = r6.length
            if (r3 >= r7) goto L3d
            r7 = r6[r3]
            long r7 = r7 / r9
            r6[r3] = r7
            int r3 = r3 + 1
            goto Le
        L19:
            if (r0 >= 0) goto L2d
            long r4 = r7 % r9
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 != 0) goto L2d
            long r7 = r7 / r9
        L22:
            int r9 = r6.length
            if (r3 >= r9) goto L3d
            r9 = r6[r3]
            long r9 = r9 * r7
            r6[r3] = r9
            int r3 = r3 + 1
            goto L22
        L2d:
            double r7 = (double) r7
            double r9 = (double) r9
            double r7 = r7 / r9
        L30:
            int r9 = r6.length
            if (r3 >= r9) goto L3d
            r9 = r6[r3]
            double r9 = (double) r9
            double r9 = r9 * r7
            long r9 = (long) r9
            r6[r3] = r9
            int r3 = r3 + 1
            goto L30
        L3d:
            return
    }

    private static boolean shouldEscapeCharacter(char r1) {
            r0 = 34
            if (r1 == r0) goto L2a
            r0 = 37
            if (r1 == r0) goto L2a
            r0 = 42
            if (r1 == r0) goto L2a
            r0 = 47
            if (r1 == r0) goto L2a
            r0 = 58
            if (r1 == r0) goto L2a
            r0 = 60
            if (r1 == r0) goto L2a
            r0 = 92
            if (r1 == r0) goto L2a
            r0 = 124(0x7c, float:1.74E-43)
            if (r1 == r0) goto L2a
            r0 = 62
            if (r1 == r0) goto L2a
            r0 = 63
            if (r1 == r0) goto L2a
            r1 = 0
            return r1
        L2a:
            r1 = 1
            return r1
    }

    public static void sneakyThrow(java.lang.Throwable r0) {
            sneakyThrowInternal(r0)
            return
    }

    private static <T extends java.lang.Throwable> void sneakyThrowInternal(java.lang.Throwable r0) throws java.lang.Throwable {
            throw r0
    }

    public static java.lang.String[] split(java.lang.String r1, java.lang.String r2) {
            r0 = -1
            java.lang.String[] r1 = r1.split(r2, r0)
            return r1
    }

    public static java.lang.String[] splitAtFirst(java.lang.String r1, java.lang.String r2) {
            r0 = 2
            java.lang.String[] r1 = r1.split(r2, r0)
            return r1
    }

    public static java.lang.String[] splitCodecs(java.lang.String r1) {
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto La
            r1 = 0
            java.lang.String[] r1 = new java.lang.String[r1]
            return r1
        La:
            java.lang.String r1 = r1.trim()
            java.lang.String r0 = "(\\s*,\\s*)"
            java.lang.String[] r1 = split(r1, r0)
            return r1
    }

    public static android.content.ComponentName startForegroundService(android.content.Context r2, android.content.Intent r3) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 26
            if (r0 < r1) goto Lb
            android.content.ComponentName r2 = r2.startForegroundService(r3)
            return r2
        Lb:
            android.content.ComponentName r2 = r2.startService(r3)
            return r2
    }

    public static long subtractWithOverflowDefault(long r2, long r4, long r6) {
            long r0 = r2 - r4
            long r4 = r4 ^ r2
            long r2 = r2 ^ r0
            long r2 = r2 & r4
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto Lc
            return r6
        Lc:
            return r0
    }

    public static int[] toArray(java.util.List<java.lang.Integer> r4) {
            if (r4 != 0) goto L4
            r4 = 0
            return r4
        L4:
            int r0 = r4.size()
            int[] r1 = new int[r0]
            r2 = 0
        Lb:
            if (r2 >= r0) goto L1c
            java.lang.Object r3 = r4.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r1[r2] = r3
            int r2 = r2 + 1
            goto Lb
        L1c:
            return r1
    }

    public static byte[] toByteArray(java.io.InputStream r4) throws java.io.IOException {
            r0 = 4096(0x1000, float:5.74E-42)
            byte[] r0 = new byte[r0]
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
            r1.<init>()
        L9:
            int r2 = r4.read(r0)
            r3 = -1
            if (r2 == r3) goto L15
            r3 = 0
            r1.write(r0, r3, r2)
            goto L9
        L15:
            byte[] r4 = r1.toByteArray()
            return r4
    }

    public static long toLong(int r2, int r3) {
            long r0 = toUnsignedLong(r2)
            r2 = 32
            long r0 = r0 << r2
            long r2 = toUnsignedLong(r3)
            long r2 = r2 | r0
            return r2
    }

    public static java.lang.String toLowerInvariant(java.lang.String r1) {
            if (r1 != 0) goto L3
            return r1
        L3:
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r1 = r1.toLowerCase(r0)
            return r1
    }

    public static long toUnsignedLong(int r4) {
            long r0 = (long) r4
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            return r0
    }

    public static java.lang.String toUpperInvariant(java.lang.String r1) {
            if (r1 != 0) goto L3
            return r1
        L3:
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r1 = r1.toUpperCase(r0)
            return r1
    }

    public static java.lang.String unescapeFileName(java.lang.String r8) {
            int r0 = r8.length()
            r1 = 0
            r2 = r1
            r3 = r2
        L7:
            if (r2 >= r0) goto L16
            char r4 = r8.charAt(r2)
            r5 = 37
            if (r4 != r5) goto L13
            int r3 = r3 + 1
        L13:
            int r2 = r2 + 1
            goto L7
        L16:
            if (r3 != 0) goto L19
            return r8
        L19:
            int r2 = r3 * 2
            int r2 = r0 - r2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r2)
            java.util.regex.Pattern r5 = com.google.android.exoplayer2.util.Util.ESCAPED_CHARACTER_PATTERN
            java.util.regex.Matcher r5 = r5.matcher(r8)
        L28:
            if (r3 <= 0) goto L4d
            boolean r6 = r5.find()
            if (r6 == 0) goto L4d
            r6 = 1
            java.lang.String r6 = r5.group(r6)
            r7 = 16
            int r6 = java.lang.Integer.parseInt(r6, r7)
            char r6 = (char) r6
            int r7 = r5.start()
            r4.append(r8, r1, r7)
            r4.append(r6)
            int r1 = r5.end()
            int r3 = r3 + (-1)
            goto L28
        L4d:
            if (r1 >= r0) goto L52
            r4.append(r8, r1, r0)
        L52:
            int r8 = r4.length()
            if (r8 == r2) goto L5a
            r8 = 0
            return r8
        L5a:
            java.lang.String r8 = r4.toString()
            return r8
    }

    public static void writeBoolean(android.os.Parcel r0, boolean r1) {
            r0.writeInt(r1)
            return
    }
}
