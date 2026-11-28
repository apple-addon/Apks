package p330q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.ThreadLocal<android.util.TypedValue> f68773a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f68774b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f68775c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f68776d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f68777e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f68778f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f68779g = null;

    static {
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            p330q.S.f68773a = r0
            r0 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            int[] r0 = new int[]{r0}
            p330q.S.f68774b = r0
            r0 = 16842908(0x101009c, float:2.3693995E-38)
            int[] r0 = new int[]{r0}
            p330q.S.f68775c = r0
            r0 = 16842919(0x10100a7, float:2.3694026E-38)
            int[] r0 = new int[]{r0}
            p330q.S.f68776d = r0
            r0 = 16842912(0x10100a0, float:2.3694006E-38)
            int[] r0 = new int[]{r0}
            p330q.S.f68777e = r0
            r0 = 0
            int[] r0 = new int[r0]
            p330q.S.f68778f = r0
            r0 = 1
            int[] r0 = new int[r0]
            p330q.S.f68779g = r0
            return
    }

    public static void a(android.view.View r1, android.content.Context r2) {
            int[] r0 = p191j.a.f59953j
            android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r0)
            r0 = 117(0x75, float:1.64E-43)
            boolean r0 = r2.hasValue(r0)     // Catch: java.lang.Throwable -> L16
            if (r0 != 0) goto L18
            java.lang.Class r1 = r1.getClass()     // Catch: java.lang.Throwable -> L16
            r1.toString()     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r1 = move-exception
            goto L1c
        L18:
            r2.recycle()
            return
        L1c:
            r2.recycle()
            throw r1
    }

    public static int b(android.content.Context r4, int r5) {
            android.content.res.ColorStateList r0 = d(r4, r5)
            if (r0 == 0) goto L17
            boolean r1 = r0.isStateful()
            if (r1 == 0) goto L17
            int[] r4 = p330q.S.f68774b
            int r5 = r0.getDefaultColor()
            int r4 = r0.getColorForState(r4, r5)
            return r4
        L17:
            java.lang.ThreadLocal<android.util.TypedValue> r0 = p330q.S.f68773a
            java.lang.Object r1 = r0.get()
            android.util.TypedValue r1 = (android.util.TypedValue) r1
            if (r1 != 0) goto L29
            android.util.TypedValue r1 = new android.util.TypedValue
            r1.<init>()
            r0.set(r1)
        L29:
            android.content.res.Resources$Theme r0 = r4.getTheme()
            r2 = 16842803(0x1010033, float:2.36937E-38)
            r3 = 1
            r0.resolveAttribute(r2, r1, r3)
            float r0 = r1.getFloat()
            int r4 = c(r4, r5)
            int r5 = android.graphics.Color.alpha(r4)
            float r5 = (float) r5
            float r5 = r5 * r0
            int r5 = java.lang.Math.round(r5)
            int r4 = p272n2.a.i(r4, r5)
            return r4
    }

    public static int c(android.content.Context r2, int r3) {
            int[] r0 = p330q.S.f68779g
            r1 = 0
            r0[r1] = r3
            r3 = 0
            q.X r2 = p330q.X.e(r2, r3, r0)
            android.content.res.TypedArray r3 = r2.f68786b     // Catch: java.lang.Throwable -> L14
            int r3 = r3.getColor(r1, r1)     // Catch: java.lang.Throwable -> L14
            r2.g()
            return r3
        L14:
            r3 = move-exception
            r2.g()
            throw r3
    }

    public static android.content.res.ColorStateList d(android.content.Context r2, int r3) {
            int[] r0 = p330q.S.f68779g
            r1 = 0
            r0[r1] = r3
            r3 = 0
            q.X r2 = p330q.X.e(r2, r3, r0)
            android.content.res.ColorStateList r3 = r2.a(r1)     // Catch: java.lang.Throwable -> L12
            r2.g()
            return r3
        L12:
            r3 = move-exception
            r2.g()
            throw r3
    }
}
