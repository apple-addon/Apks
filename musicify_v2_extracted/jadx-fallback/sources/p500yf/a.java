package p500yf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f85261a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f85262b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f85263c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f85264d = null;

    static {
            r0 = 16842919(0x10100a7, float:2.3694026E-38)
            int[] r1 = new int[]{r0}
            p500yf.a.f85261a = r1
            r1 = 16842908(0x101009c, float:2.3693995E-38)
            int[] r1 = new int[]{r1}
            p500yf.a.f85262b = r1
            r1 = 16842913(0x10100a1, float:2.369401E-38)
            int[] r0 = new int[]{r1, r0}
            p500yf.a.f85263c = r0
            int[] r0 = new int[]{r1}
            p500yf.a.f85264d = r0
            return
    }

    public static android.content.res.ColorStateList a(android.content.res.ColorStateList r4) {
            r0 = 3
            int[][] r1 = new int[r0][]
            int[] r0 = new int[r0]
            int[] r2 = p500yf.a.f85264d
            r3 = 0
            r1[r3] = r2
            int[] r2 = p500yf.a.f85263c
            int r2 = b(r4, r2)
            r0[r3] = r2
            int[] r2 = p500yf.a.f85262b
            r3 = 1
            r1[r3] = r2
            int r2 = b(r4, r2)
            r0[r3] = r2
            int[] r2 = android.util.StateSet.NOTHING
            r3 = 2
            r1[r3] = r2
            int[] r2 = p500yf.a.f85261a
            int r4 = b(r4, r2)
            r0[r3] = r4
            android.content.res.ColorStateList r4 = new android.content.res.ColorStateList
            r4.<init>(r1, r0)
            return r4
    }

    public static int b(android.content.res.ColorStateList r1, int[] r2) {
            if (r1 == 0) goto Lb
            int r0 = r1.getDefaultColor()
            int r1 = r1.getColorForState(r2, r0)
            goto Lc
        Lb:
            r1 = 0
        Lc:
            int r2 = android.graphics.Color.alpha(r1)
            int r2 = r2 * 2
            r0 = 255(0xff, float:3.57E-43)
            int r2 = java.lang.Math.min(r2, r0)
            int r1 = p272n2.a.i(r1, r2)
            return r1
    }

    public static android.content.res.ColorStateList c(android.content.res.ColorStateList r0) {
            if (r0 == 0) goto L3
            return r0
        L3:
            r0 = 0
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            return r0
    }
}
