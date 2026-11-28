package p330q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f68671a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f68672b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final android.graphics.Rect f68673c = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static android.graphics.Insets a(android.graphics.drawable.Drawable r0) {
                android.graphics.Insets r0 = r0.getOpticalInsets()
                return r0
        }
    }

    static {
            r0 = 16842912(0x10100a0, float:2.3694006E-38)
            int[] r0 = new int[]{r0}
            p330q.F.f68671a = r0
            r0 = 0
            int[] r0 = new int[r0]
            p330q.F.f68672b = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            p330q.F.f68673c = r0
            return
    }

    public static void a(android.graphics.drawable.Drawable r3) {
            java.lang.Class r0 = r3.getClass()
            java.lang.String r0 = r0.getName()
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r1 >= r2) goto L2e
            java.lang.String r1 = "android.graphics.drawable.ColorStateListDrawable"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2e
            int[] r0 = r3.getState()
            if (r0 == 0) goto L26
            int r1 = r0.length
            if (r1 != 0) goto L20
            goto L26
        L20:
            int[] r1 = p330q.F.f68672b
            r3.setState(r1)
            goto L2b
        L26:
            int[] r1 = p330q.F.f68671a
            r3.setState(r1)
        L2b:
            r3.setState(r0)
        L2e:
            return
    }

    public static android.graphics.Rect b(android.graphics.drawable.Drawable r4) {
            android.graphics.Insets r4 = q.F.a.a(r4)
            android.graphics.Rect r0 = new android.graphics.Rect
            int r1 = r4.left
            int r2 = r4.top
            int r3 = r4.right
            int r4 = r4.bottom
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static android.graphics.PorterDuff.Mode c(int r1, android.graphics.PorterDuff.Mode r2) {
            r0 = 3
            if (r1 == r0) goto L1d
            r0 = 5
            if (r1 == r0) goto L1a
            r0 = 9
            if (r1 == r0) goto L17
            switch(r1) {
                case 14: goto L14;
                case 15: goto L11;
                case 16: goto Le;
                default: goto Ld;
            }
        Ld:
            return r2
        Le:
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.ADD
            return r1
        L11:
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SCREEN
            return r1
        L14:
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.MULTIPLY
            return r1
        L17:
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_ATOP
            return r1
        L1a:
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_IN
            return r1
        L1d:
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_OVER
            return r1
    }
}
