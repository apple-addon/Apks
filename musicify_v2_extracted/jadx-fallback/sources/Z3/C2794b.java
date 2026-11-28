package Z3;

/* JADX INFO: renamed from: Z3.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2794b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f28024a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f28025b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f28026c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f28027d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f28028e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f28029f = null;

    static {
            r0 = 3
            r1 = 6
            r2 = 1
            r3 = 2
            int[] r0 = new int[]{r2, r3, r0, r1}
            Z3.C2794b.f28024a = r0
            r0 = 44100(0xac44, float:6.1797E-41)
            r1 = 32000(0x7d00, float:4.4842E-41)
            r2 = 48000(0xbb80, float:6.7262E-41)
            int[] r0 = new int[]{r2, r0, r1}
            Z3.C2794b.f28025b = r0
            r0 = 22050(0x5622, float:3.0899E-41)
            r1 = 16000(0x3e80, float:2.2421E-41)
            r2 = 24000(0x5dc0, float:3.3631E-41)
            int[] r0 = new int[]{r2, r0, r1}
            Z3.C2794b.f28026c = r0
            r0 = 8
            int[] r0 = new int[r0]
            r0 = {x003e: FILL_ARRAY_DATA , data: [2, 1, 2, 3, 3, 4, 4, 5} // fill-array
            Z3.C2794b.f28027d = r0
            r0 = 19
            int[] r1 = new int[r0]
            r1 = {x0052: FILL_ARRAY_DATA , data: [32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640} // fill-array
            Z3.C2794b.f28028e = r1
            int[] r0 = new int[r0]
            r0 = {x007c: FILL_ARRAY_DATA , data: [69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393} // fill-array
            Z3.C2794b.f28029f = r0
            return
    }

    public static int a(int r2, int r3) {
            int r0 = r3 / 2
            if (r2 < 0) goto L2f
            r1 = 3
            if (r2 >= r1) goto L2f
            if (r3 < 0) goto L2f
            r1 = 19
            if (r0 < r1) goto Le
            goto L2f
        Le:
            int[] r1 = Z3.C2794b.f28025b
            r2 = r1[r2]
            r1 = 44100(0xac44, float:6.1797E-41)
            if (r2 != r1) goto L21
            int[] r2 = Z3.C2794b.f28029f
            r2 = r2[r0]
            int r3 = r3 % 2
            int r3 = r3 + r2
            int r3 = r3 * 2
            return r3
        L21:
            int[] r3 = Z3.C2794b.f28028e
            r3 = r3[r0]
            r0 = 32000(0x7d00, float:4.4842E-41)
            if (r2 != r0) goto L2c
            int r3 = r3 * 6
            return r3
        L2c:
            int r3 = r3 * 4
            return r3
        L2f:
            r2 = -1
            return r2
    }
}
