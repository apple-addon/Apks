package p365rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f75128a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f75129b = null;

    static {
            r0 = 2130968941(0x7f04016d, float:1.754655E38)
            int[] r0 = new int[]{r0}
            p365rf.x.f75128a = r0
            r0 = 2130968948(0x7f040174, float:1.7546564E38)
            int[] r0 = new int[]{r0}
            p365rf.x.f75129b = r0
            return
    }

    public static void a(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4) {
            int[] r0 = We.a.f25032a0
            android.content.res.TypedArray r2 = r1.obtainStyledAttributes(r2, r0, r3, r4)
            r3 = 0
            r4 = 1
            boolean r3 = r2.getBoolean(r4, r3)
            r2.recycle()
            if (r3 == 0) goto L34
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources$Theme r3 = r1.getTheme()
            r0 = 2130969324(0x7f0402ec, float:1.7547327E38)
            boolean r3 = r3.resolveAttribute(r0, r2, r4)
            if (r3 == 0) goto L2d
            int r3 = r2.type
            r4 = 18
            if (r3 != r4) goto L34
            int r2 = r2.data
            if (r2 != 0) goto L34
        L2d:
            int[] r2 = p365rf.x.f75129b
            java.lang.String r3 = "Theme.MaterialComponents"
            c(r1, r2, r3)
        L34:
            int[] r2 = p365rf.x.f75128a
            java.lang.String r3 = "Theme.AppCompat"
            c(r1, r2, r3)
            return
    }

    public static void b(android.content.Context r5, android.util.AttributeSet r6, int[] r7, int r8, int r9, int... r10) {
            int[] r0 = We.a.f25032a0
            android.content.res.TypedArray r0 = r5.obtainStyledAttributes(r6, r0, r8, r9)
            r1 = 2
            r2 = 0
            boolean r1 = r0.getBoolean(r1, r2)
            if (r1 != 0) goto L12
            r0.recycle()
            return
        L12:
            int r1 = r10.length
            r3 = 1
            r4 = -1
            if (r1 != 0) goto L1f
            int r5 = r0.getResourceId(r2, r4)
            if (r5 == r4) goto L3a
        L1d:
            r2 = r3
            goto L3a
        L1f:
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r7, r8, r9)
            int r6 = r10.length
            r7 = r2
        L25:
            if (r7 >= r6) goto L36
            r8 = r10[r7]
            int r8 = r5.getResourceId(r8, r4)
            if (r8 != r4) goto L33
            r5.recycle()
            goto L3a
        L33:
            int r7 = r7 + 1
            goto L25
        L36:
            r5.recycle()
            goto L1d
        L3a:
            r0.recycle()
            if (r2 == 0) goto L40
            return
        L40:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant)."
            r5.<init>(r6)
            throw r5
    }

    public static void c(android.content.Context r2, int[] r3, java.lang.String r4) {
            android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r3)
            r0 = 0
        L5:
            int r1 = r3.length
            if (r0 >= r1) goto L22
            boolean r1 = r2.hasValue(r0)
            if (r1 == 0) goto L11
            int r0 = r0 + 1
            goto L5
        L11:
            r2.recycle()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "The style on this component requires your app theme to be "
            java.lang.String r0 = " (or a descendant)."
            java.lang.String r3 = F9.j.c(r3, r4, r0)
            r2.<init>(r3)
            throw r2
        L22:
            r2.recycle()
            return
    }

    public static android.content.res.TypedArray d(android.content.Context r0, android.util.AttributeSet r1, int[] r2, int r3, int r4, int... r5) {
            a(r0, r1, r3, r4)
            b(r0, r1, r2, r3, r4, r5)
            android.content.res.TypedArray r0 = r0.obtainStyledAttributes(r1, r2, r3, r4)
            return r0
    }

    public static p330q.X e(android.content.Context r0, android.util.AttributeSet r1, int[] r2, int r3, int r4, int... r5) {
            a(r0, r1, r3, r4)
            b(r0, r1, r2, r3, r4, r5)
            q.X r5 = new q.X
            android.content.res.TypedArray r1 = r0.obtainStyledAttributes(r1, r2, r3, r4)
            r5.<init>(r0, r1)
            return r5
    }
}
