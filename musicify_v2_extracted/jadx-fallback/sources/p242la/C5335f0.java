package p242la;

/* JADX INFO: renamed from: la.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C5335f0 implements Re.Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f63941b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63942a;

    public /* synthetic */ C5335f0(int r1) {
            r0 = this;
            r0.f63942a = r1
            r0.<init>()
            return
    }

    public static final boolean A(com.apple.android.music.mediaapi.models.internals.Relationship r1) {
            if (r1 == 0) goto L7
            java.lang.String r1 = r1.getNext()
            goto L8
        L7:
            r1 = 0
        L8:
            r0 = 1
            if (r1 == 0) goto L14
            int r1 = r1.length()
            if (r1 != 0) goto L12
            goto L14
        L12:
            r1 = 0
            goto L15
        L14:
            r1 = r0
        L15:
            r1 = r1 ^ r0
            return r1
    }

    public static final java.lang.String B(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r0 = 0
            if (r2 == 0) goto Le
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto Le
            java.lang.String r2 = r2.getSeeMoreUrl()
            goto Lf
        Le:
            r2 = r0
        Lf:
            if (r2 == 0) goto L18
            boolean r1 = Gj.A.Q(r2)
            if (r1 != 0) goto L18
            return r2
        L18:
            return r0
    }

    public static final boolean C(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = c(r2)
            r0 = 0
            if (r2 == 0) goto L21
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto L21
            java.lang.String r2 = r2.getText()
            if (r2 == 0) goto L21
            boolean r2 = Gj.A.Q(r2)
            r1 = 1
            r2 = r2 ^ r1
            if (r2 != r1) goto L21
            return r1
        L21:
            return r0
    }

    public static float D(float r1, float r2, float r3) {
            r0 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 - r3
            float r0 = r0 * r1
            float r3 = r3 * r2
            float r3 = r3 + r0
            return r3
    }

    public static int[] E(int[] r3, int[] r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r3.length
            int r1 = r4.length
            int r2 = r0 + r1
            int[] r3 = java.util.Arrays.copyOf(r3, r2)
            r2 = 0
            java.lang.System.arraycopy(r4, r2, r3, r0, r1)
            kotlin.jvm.internal.l.d(r3)
            return r3
    }

    public static java.lang.Object[] F(java.lang.Object[] r3, java.lang.Object[] r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.length
            int r1 = r4.length
            int r2 = r0 + r1
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r2)
            r2 = 0
            java.lang.System.arraycopy(r4, r2, r3, r0, r1)
            kotlin.jvm.internal.l.d(r3)
            return r3
    }

    public static final O0.i G(O0.i r9, float r10) {
            r0 = 0
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r0 != 0) goto L6
            return r9
        L6:
            r6 = 0
            r7 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r8 = 524031(0x7feff, float:7.34324E-40)
            r1 = r9
            r5 = r10
            O0.i r9 = V0.L.c(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    public static void H(java.lang.Object[] r2, java.util.Comparator r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "comparator"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r2.length
            r1 = 1
            if (r0 <= r1) goto L11
            java.util.Arrays.sort(r2, r3)
        L11:
            return
    }

    public static void I(java.lang.Object[] r1, java.util.Comparator r2, int r3, int r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "comparator"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Arrays.sort(r1, r3, r4, r2)
            return
    }

    public static java.lang.String J(com.google.android.gms.internal.measurement.X2 r5) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r5.r()
            r0.<init>(r1)
            r1 = 0
        La:
            int r2 = r5.r()
            if (r1 >= r2) goto L8f
            byte r2 = r5.d(r1)
            r3 = 34
            if (r2 == r3) goto L86
            r3 = 39
            if (r2 == r3) goto L80
            r3 = 92
            if (r2 == r3) goto L7a
            switch(r2) {
                case 7: goto L74;
                case 8: goto L6e;
                case 9: goto L68;
                case 10: goto L62;
                case 11: goto L5c;
                case 12: goto L56;
                case 13: goto L50;
                default: goto L23;
            }
        L23:
            r4 = 32
            if (r2 < r4) goto L30
            r4 = 126(0x7e, float:1.77E-43)
            if (r2 > r4) goto L30
            char r2 = (char) r2
            r0.append(r2)
            goto L8b
        L30:
            r0.append(r3)
            int r3 = r2 >>> 6
            r3 = r3 & 3
            int r3 = r3 + 48
            char r3 = (char) r3
            r0.append(r3)
            int r3 = r2 >>> 3
            r3 = r3 & 7
            int r3 = r3 + 48
            char r3 = (char) r3
            r0.append(r3)
            r2 = r2 & 7
            int r2 = r2 + 48
            char r2 = (char) r2
            r0.append(r2)
            goto L8b
        L50:
            java.lang.String r2 = "\\r"
            r0.append(r2)
            goto L8b
        L56:
            java.lang.String r2 = "\\f"
            r0.append(r2)
            goto L8b
        L5c:
            java.lang.String r2 = "\\v"
            r0.append(r2)
            goto L8b
        L62:
            java.lang.String r2 = "\\n"
            r0.append(r2)
            goto L8b
        L68:
            java.lang.String r2 = "\\t"
            r0.append(r2)
            goto L8b
        L6e:
            java.lang.String r2 = "\\b"
            r0.append(r2)
            goto L8b
        L74:
            java.lang.String r2 = "\\a"
            r0.append(r2)
            goto L8b
        L7a:
            java.lang.String r2 = "\\\\"
            r0.append(r2)
            goto L8b
        L80:
            java.lang.String r2 = "\\'"
            r0.append(r2)
            goto L8b
        L86:
            java.lang.String r2 = "\\\""
            r0.append(r2)
        L8b:
            int r1 = r1 + 1
            goto La
        L8f:
            java.lang.String r5 = r0.toString()
            return r5
    }

    public static final V0.C2536b b(V0.C2541g r2) {
            android.graphics.Canvas r0 = V0.C2537c.f23218a
            V0.b r0 = new V0.b
            r0.<init>()
            android.graphics.Canvas r1 = new android.graphics.Canvas
            android.graphics.Bitmap r2 = V0.C2542h.a(r2)
            r1.<init>(r2)
            r0.f23214a = r1
            return r0
    }

    public static final com.apple.android.music.mediaapi.models.MediaEntity c(com.apple.android.music.mediaapi.models.MediaEntity r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            java.util.Map r6 = r6.getViews()
            r0 = 0
            if (r6 == 0) goto L3a
            java.lang.String r1 = "artist-biography-canvas"
            java.lang.Object r6 = r6.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = (com.apple.android.music.mediaapi.models.internals.Relationship) r6
            if (r6 == 0) goto L3a
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getEntities()
            if (r6 == 0) goto L3a
            int r1 = r6.length
            r2 = 0
        L1e:
            if (r2 >= r1) goto L3a
            r3 = r6[r2]
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            if (r4 == 0) goto L2d
            java.lang.String r4 = r4.getKind()
            goto L2e
        L2d:
            r4 = r0
        L2e:
            java.lang.String r5 = "ARTIST_BIOGRAPHY"
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L37
            return r3
        L37:
            int r2 = r2 + 1
            goto L1e
        L3a:
            return r0
    }

    public static java.util.List d(java.lang.Object[] r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.List r1 = java.util.Arrays.asList(r1)
            java.lang.String r0 = "asList(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public static boolean e(java.lang.Object[] r8, java.lang.Object[] r9) {
            r0 = 1
            if (r8 != r9) goto L4
            return r0
        L4:
            r1 = 0
            if (r8 == 0) goto L152
            if (r9 == 0) goto L152
            int r2 = r8.length
            int r3 = r9.length
            if (r2 == r3) goto Lf
            goto L152
        Lf:
            int r2 = r8.length
            r3 = r1
        L11:
            if (r3 >= r2) goto L151
            r4 = r8[r3]
            r5 = r9[r3]
            if (r4 != r5) goto L1b
            goto L14c
        L1b:
            if (r4 == 0) goto L150
            if (r5 != 0) goto L21
            goto L150
        L21:
            boolean r6 = r4 instanceof java.lang.Object[]
            if (r6 == 0) goto L34
            boolean r6 = r5 instanceof java.lang.Object[]
            if (r6 == 0) goto L34
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            boolean r4 = e(r4, r5)
            if (r4 != 0) goto L14c
            return r1
        L34:
            boolean r6 = r4 instanceof byte[]
            if (r6 == 0) goto L47
            boolean r6 = r5 instanceof byte[]
            if (r6 == 0) goto L47
            byte[] r4 = (byte[]) r4
            byte[] r5 = (byte[]) r5
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 != 0) goto L14c
            return r1
        L47:
            boolean r6 = r4 instanceof short[]
            if (r6 == 0) goto L5a
            boolean r6 = r5 instanceof short[]
            if (r6 == 0) goto L5a
            short[] r4 = (short[]) r4
            short[] r5 = (short[]) r5
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 != 0) goto L14c
            return r1
        L5a:
            boolean r6 = r4 instanceof int[]
            if (r6 == 0) goto L6d
            boolean r6 = r5 instanceof int[]
            if (r6 == 0) goto L6d
            int[] r4 = (int[]) r4
            int[] r5 = (int[]) r5
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 != 0) goto L14c
            return r1
        L6d:
            boolean r6 = r4 instanceof long[]
            if (r6 == 0) goto L80
            boolean r6 = r5 instanceof long[]
            if (r6 == 0) goto L80
            long[] r4 = (long[]) r4
            long[] r5 = (long[]) r5
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 != 0) goto L14c
            return r1
        L80:
            boolean r6 = r4 instanceof float[]
            if (r6 == 0) goto L93
            boolean r6 = r5 instanceof float[]
            if (r6 == 0) goto L93
            float[] r4 = (float[]) r4
            float[] r5 = (float[]) r5
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 != 0) goto L14c
            return r1
        L93:
            boolean r6 = r4 instanceof double[]
            if (r6 == 0) goto La6
            boolean r6 = r5 instanceof double[]
            if (r6 == 0) goto La6
            double[] r4 = (double[]) r4
            double[] r5 = (double[]) r5
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 != 0) goto L14c
            return r1
        La6:
            boolean r6 = r4 instanceof char[]
            if (r6 == 0) goto Lb9
            boolean r6 = r5 instanceof char[]
            if (r6 == 0) goto Lb9
            char[] r4 = (char[]) r4
            char[] r5 = (char[]) r5
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 != 0) goto L14c
            return r1
        Lb9:
            boolean r6 = r4 instanceof boolean[]
            if (r6 == 0) goto Lcc
            boolean r6 = r5 instanceof boolean[]
            if (r6 == 0) goto Lcc
            boolean[] r4 = (boolean[]) r4
            boolean[] r5 = (boolean[]) r5
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 != 0) goto L14c
            return r1
        Lcc:
            boolean r6 = r4 instanceof p020ai.w
            r7 = 0
            if (r6 == 0) goto Leb
            boolean r6 = r5 instanceof p020ai.w
            if (r6 == 0) goto Leb
            ai.w r4 = (p020ai.w) r4
            ai.w r5 = (p020ai.w) r5
            byte[] r4 = r4.f29123a
            if (r4 != 0) goto Lde
            r4 = r7
        Lde:
            byte[] r5 = r5.f29123a
            if (r5 != 0) goto Le3
            goto Le4
        Le3:
            r7 = r5
        Le4:
            boolean r4 = java.util.Arrays.equals(r4, r7)
            if (r4 != 0) goto L14c
            return r1
        Leb:
            boolean r6 = r4 instanceof p020ai.D
            if (r6 == 0) goto L109
            boolean r6 = r5 instanceof p020ai.D
            if (r6 == 0) goto L109
            ai.D r4 = (p020ai.D) r4
            ai.D r5 = (p020ai.D) r5
            short[] r4 = r4.f29094a
            if (r4 != 0) goto Lfc
            r4 = r7
        Lfc:
            short[] r5 = r5.f29094a
            if (r5 != 0) goto L101
            goto L102
        L101:
            r7 = r5
        L102:
            boolean r4 = java.util.Arrays.equals(r4, r7)
            if (r4 != 0) goto L14c
            return r1
        L109:
            boolean r6 = r4 instanceof p020ai.y
            if (r6 == 0) goto L127
            boolean r6 = r5 instanceof p020ai.y
            if (r6 == 0) goto L127
            ai.y r4 = (p020ai.y) r4
            ai.y r5 = (p020ai.y) r5
            int[] r4 = r4.f29127a
            if (r4 != 0) goto L11a
            r4 = r7
        L11a:
            int[] r5 = r5.f29127a
            if (r5 != 0) goto L11f
            goto L120
        L11f:
            r7 = r5
        L120:
            boolean r4 = java.util.Arrays.equals(r4, r7)
            if (r4 != 0) goto L14c
            return r1
        L127:
            boolean r6 = r4 instanceof p020ai.A
            if (r6 == 0) goto L145
            boolean r6 = r5 instanceof p020ai.A
            if (r6 == 0) goto L145
            ai.A r4 = (p020ai.A) r4
            ai.A r5 = (p020ai.A) r5
            long[] r4 = r4.f29089a
            if (r4 != 0) goto L138
            r4 = r7
        L138:
            long[] r5 = r5.f29089a
            if (r5 != 0) goto L13d
            goto L13e
        L13d:
            r7 = r5
        L13e:
            boolean r4 = java.util.Arrays.equals(r4, r7)
            if (r4 != 0) goto L14c
            return r1
        L145:
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L14c
            return r1
        L14c:
            int r3 = r3 + 1
            goto L11
        L150:
            return r1
        L151:
            return r0
        L152:
            return r1
    }

    public static void f(int r1, int r2, int r3, int[] r4, int[] r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "destination"
            kotlin.jvm.internal.l.g(r5, r0)
            int r3 = r3 - r2
            java.lang.System.arraycopy(r4, r2, r5, r1, r3)
            return
    }

    public static void g(int r1, int r2, int r3, java.lang.Object[] r4, java.lang.Object[] r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "destination"
            kotlin.jvm.internal.l.g(r5, r0)
            int r3 = r3 - r2
            java.lang.System.arraycopy(r4, r2, r5, r1, r3)
            return
    }

    public static void h(int r1, byte[] r2, int r3, byte[] r4, int r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "destination"
            kotlin.jvm.internal.l.g(r4, r0)
            int r5 = r5 - r3
            java.lang.System.arraycopy(r2, r3, r4, r1, r5)
            return
    }

    public static void i(char[] r1, char[] r2, int r3, int r4, int r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "destination"
            kotlin.jvm.internal.l.g(r2, r0)
            int r5 = r5 - r4
            java.lang.System.arraycopy(r1, r4, r2, r3, r5)
            return
    }

    public static void j(long[] r1, long[] r2, int r3, int r4, int r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "destination"
            kotlin.jvm.internal.l.g(r2, r0)
            int r5 = r5 - r4
            java.lang.System.arraycopy(r1, r4, r2, r3, r5)
            return
    }

    public static /* synthetic */ void k(int r2, int r3, int r4, int[] r5, int[] r6) {
            r0 = r4 & 2
            r1 = 0
            if (r0 == 0) goto L6
            r2 = r1
        L6:
            r4 = r4 & 8
            if (r4 == 0) goto Lb
            int r3 = r5.length
        Lb:
            f(r2, r1, r3, r5, r6)
            return
    }

    public static /* synthetic */ void l(int r2, int r3, int r4, java.lang.Object[] r5, java.lang.Object[] r6) {
            r0 = r4 & 4
            r1 = 0
            if (r0 == 0) goto L6
            r2 = r1
        L6:
            r4 = r4 & 8
            if (r4 == 0) goto Lb
            int r3 = r5.length
        Lb:
            g(r1, r2, r3, r5, r6)
            return
    }

    public static byte[] m(byte[] r1, int r2, int r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length
            o(r3, r0)
            byte[] r1 = java.util.Arrays.copyOfRange(r1, r2, r3)
            java.lang.String r2 = "copyOfRange(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
    }

    public static java.lang.Object[] n(java.lang.Object[] r1, int r2, int r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length
            o(r3, r0)
            java.lang.Object[] r1 = java.util.Arrays.copyOfRange(r1, r2, r3)
            java.lang.String r2 = "copyOfRange(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
    }

    public static final void o(int r4, int r5) {
            if (r4 > r5) goto L3
            return
        L3:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "toIndex ("
            java.lang.String r2 = ") is greater than size ("
            java.lang.String r3 = ")."
            java.lang.String r4 = B3.b.a(r1, r4, r2, r5, r3)
            r0.<init>(r4)
            throw r0
    }

    public static float p(float r0, float r1, float r2, float r3) {
            float r2 = r2 - r0
            float r3 = r3 - r1
            double r0 = (double) r2
            double r2 = (double) r3
            double r0 = java.lang.Math.hypot(r0, r2)
            float r0 = (float) r0
            return r0
    }

    public static float q(float r3, float r4, float r5, float r6) {
            r0 = 0
            float r1 = p(r3, r4, r0, r0)
            float r2 = p(r3, r4, r5, r0)
            float r5 = p(r3, r4, r5, r6)
            float r3 = p(r3, r4, r0, r6)
            int r4 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r4 <= 0) goto L1e
            int r4 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r4 <= 0) goto L1e
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 <= 0) goto L1e
            return r1
        L1e:
            int r4 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r4 <= 0) goto L27
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 <= 0) goto L27
            return r2
        L27:
            int r4 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r4 <= 0) goto L2c
            return r5
        L2c:
            return r3
    }

    public static boolean r(java.lang.Object r0, java.lang.Object r1) {
            if (r0 == r1) goto Ld
            if (r0 == 0) goto Lb
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lb
            goto Ld
        Lb:
            r0 = 0
            return r0
        Ld:
            r0 = 1
            return r0
    }

    public static final com.apple.android.music.mediaapi.models.MediaEntity[] s(com.apple.android.music.mediaapi.models.MediaEntity r6, p308oi.l r7) {
            java.util.Map r6 = r6.getViews()
            r0 = 0
            if (r6 == 0) goto L5b
            java.lang.String r1 = "canvas"
            java.lang.Object r6 = r6.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = (com.apple.android.music.mediaapi.models.internals.Relationship) r6
            if (r6 == 0) goto L5b
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getEntities()
            if (r6 == 0) goto L5b
            int r1 = r6.length
            r2 = 0
        L19:
            if (r2 >= r1) goto L3b
            r3 = r6[r2]
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            if (r4 == 0) goto L2e
            com.apple.android.music.mediaapi.models.internals.Display r4 = r4.getDisplay()
            if (r4 == 0) goto L2e
            java.lang.String r4 = r4.getStyle()
            goto L2f
        L2e:
            r4 = r0
        L2f:
            java.lang.String r5 = "artist-featured-content-and-tracks"
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L38
            goto L3c
        L38:
            int r2 = r2 + 1
            goto L19
        L3b:
            r3 = r0
        L3c:
            if (r3 == 0) goto L5b
            java.lang.Object r6 = r7.invoke(r3)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            if (r6 == 0) goto L5b
            java.util.Map r6 = r6.getRelationships()
            if (r6 == 0) goto L5b
            java.lang.String r7 = "contents"
            java.lang.Object r6 = r6.get(r7)
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = (com.apple.android.music.mediaapi.models.internals.Relationship) r6
            if (r6 == 0) goto L5b
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getEntities()
            return r6
        L5b:
            return r0
    }

    public static final com.apple.android.music.mediaapi.models.MediaEntity t(com.apple.android.music.mediaapi.models.MediaEntity r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            java.util.Map r6 = r6.getRelationships()
            r0 = 0
            if (r6 == 0) goto L1b
            java.lang.String r1 = "children"
            java.lang.Object r6 = r6.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = (com.apple.android.music.mediaapi.models.internals.Relationship) r6
            if (r6 == 0) goto L1b
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getEntities()
            goto L1c
        L1b:
            r6 = r0
        L1c:
            if (r6 == 0) goto L3c
            int r1 = r6.length
            r2 = 0
        L20:
            if (r2 >= r1) goto L3c
            r3 = r6[r2]
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            if (r4 == 0) goto L2f
            java.lang.String r4 = r4.getKind()
            goto L30
        L2f:
            r4 = r0
        L30:
            java.lang.String r5 = "TOP_SONGS"
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L39
            return r3
        L39:
            int r2 = r2 + 1
            goto L20
        L3c:
            return r0
    }

    public static final com.apple.android.music.mediaapi.models.MediaEntity u(com.apple.android.music.mediaapi.models.MediaEntity r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            java.util.Map r6 = r6.getRelationships()
            r0 = 0
            if (r6 == 0) goto L1b
            java.lang.String r1 = "children"
            java.lang.Object r6 = r6.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = (com.apple.android.music.mediaapi.models.internals.Relationship) r6
            if (r6 == 0) goto L1b
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getEntities()
            goto L1c
        L1b:
            r6 = r0
        L1c:
            if (r6 == 0) goto L3c
            int r1 = r6.length
            r2 = 0
        L20:
            if (r2 >= r1) goto L3c
            r3 = r6[r2]
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            if (r4 == 0) goto L2f
            java.lang.String r4 = r4.getKind()
            goto L30
        L2f:
            r4 = r0
        L30:
            java.lang.String r5 = "TOP_SONGS"
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L39
            return r3
        L39:
            int r2 = r2 + 1
            goto L20
        L3c:
            return r0
    }

    public static void v(java.lang.Object[] r1, Uj.y r2, int r3, int r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.Arrays.fill(r1, r3, r4, r2)
            return
    }

    public static void w(int r2, int[] r3) {
            int r0 = r3.length
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r3, r1)
            r1 = 0
            java.util.Arrays.fill(r3, r1, r0, r2)
            return
    }

    public static void x(long[] r2, long r3) {
            int r0 = r2.length
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r2, r1)
            r1 = 0
            java.util.Arrays.fill(r2, r1, r0, r3)
            return
    }

    public static /* synthetic */ void y(java.lang.Object[] r2, Uj.y r3) {
            int r0 = r2.length
            r1 = 0
            v(r2, r3, r1, r0)
            return
    }

    public static final P8.a z() {
            java.lang.Class<P8.a> r0 = P8.a.class
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r1.b(r0)
            monitor-enter(r0)
            P8.a r1 = P8.a.f15323f     // Catch: java.lang.Throwable -> L2a
            r2 = 0
            if (r1 != 0) goto L2c
            P8.a r1 = new P8.a     // Catch: java.lang.Throwable -> L2a
            g7.d r3 = P8.a.f15321d     // Catch: java.lang.Throwable -> L2a
            if (r3 == 0) goto L24
            ee.j r4 = P8.a.f15322e     // Catch: java.lang.Throwable -> L2a
            if (r4 == 0) goto L1e
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L2a
            P8.a.f15323f = r1     // Catch: java.lang.Throwable -> L2a
            goto L2c
        L1e:
            java.lang.String r1 = "sFpdiConnector"
            kotlin.jvm.internal.l.m(r1)     // Catch: java.lang.Throwable -> L2a
            throw r2     // Catch: java.lang.Throwable -> L2a
        L24:
            java.lang.String r1 = "sAppBundleInfoConnector"
            kotlin.jvm.internal.l.m(r1)     // Catch: java.lang.Throwable -> L2a
            throw r2     // Catch: java.lang.Throwable -> L2a
        L2a:
            r1 = move-exception
            goto L3a
        L2c:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r0)
            P8.a r0 = P8.a.f15323f
            if (r0 == 0) goto L34
            return r0
        L34:
            java.lang.String r0 = "sFootHillApiInstance"
            kotlin.jvm.internal.l.m(r0)
            throw r2
        L3a:
            monitor-exit(r0)
            throw r1
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f63942a
            switch(r2) {
                case 2: goto L17;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.c()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L17:
            com.google.android.gms.internal.measurement.t5 r2 = com.google.android.gms.internal.measurement.C4697t5.f53887b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.w5 r2 = (com.google.android.gms.internal.measurement.InterfaceC4718w5) r2
            boolean r2 = r2.h()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
