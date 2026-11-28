package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s {
    public static android.view.ContextThemeWrapper a(int r0, android.content.Context r1, boolean r2) {
            if (r0 != 0) goto Lf
            if (r2 != 0) goto L8
            r0 = 2130969065(0x7f0401e9, float:1.7546801E38)
            goto Lb
        L8:
            r0 = 2130968629(0x7f040035, float:1.7545917E38)
        Lb:
            int r0 = g(r1, r0)
        Lf:
            android.view.ContextThemeWrapper r2 = new android.view.ContextThemeWrapper
            r2.<init>(r1, r0)
            r0 = 2130969576(0x7f0403e8, float:1.7547838E38)
            int r0 = g(r2, r0)
            if (r0 == 0) goto L27
            android.view.ContextThemeWrapper r0 = new android.view.ContextThemeWrapper
            int r1 = e(r2)
            r0.<init>(r2, r1)
            return r0
        L27:
            return r2
    }

    public static int b(android.content.Context r5) {
            r0 = 2130968941(0x7f04016d, float:1.754655E38)
            int r5 = f(r5, r0)
            r0 = -1
            double r1 = p272n2.a.d(r0, r5)
            r3 = 4613937818241073152(0x4008000000000000, double:3.0)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 < 0) goto L13
            return r0
        L13:
            r5 = -570425344(0xffffffffde000000, float:-2.305843E18)
            return r5
    }

    public static float c(android.content.Context r3) {
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            android.content.res.Resources$Theme r3 = r3.getTheme()
            r1 = 16842803(0x1010033, float:2.36937E-38)
            r2 = 1
            boolean r3 = r3.resolveAttribute(r1, r0, r2)
            if (r3 == 0) goto L18
            float r3 = r0.getFloat()
            return r3
        L18:
            r3 = 1056964608(0x3f000000, float:0.5)
            return r3
    }

    public static android.graphics.drawable.Drawable d(android.content.Context r2, int r3) {
            int[] r3 = new int[]{r3}
            android.content.res.TypedArray r3 = r2.obtainStyledAttributes(r3)
            r0 = 0
            int r0 = r3.getResourceId(r0, r0)
            android.graphics.drawable.Drawable r0 = Bj.a.f(r2, r0)
            boolean r1 = h(r2)
            if (r1 == 0) goto L21
            r1 = 2131100544(0x7f060380, float:1.7813472E38)
            int r2 = r2.getColor(r1)
            r0.setTint(r2)
        L21:
            r3.recycle()
            return r0
    }

    public static int e(android.content.Context r2) {
            boolean r0 = h(r2)
            r1 = -570425344(0xffffffffde000000, float:-2.305843E18)
            if (r0 == 0) goto L16
            int r2 = b(r2)
            if (r2 != r1) goto L12
            r2 = 2132083686(0x7f1503e6, float:1.9807521E38)
            return r2
        L12:
            r2 = 2132083687(0x7f1503e7, float:1.9807523E38)
            return r2
        L16:
            int r2 = b(r2)
            if (r2 != r1) goto L20
            r2 = 2132083688(0x7f1503e8, float:1.9807525E38)
            return r2
        L20:
            r2 = 2132083685(0x7f1503e5, float:1.980752E38)
            return r2
    }

    public static int f(android.content.Context r3, int r4) {
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            android.content.res.Resources$Theme r1 = r3.getTheme()
            r2 = 1
            r1.resolveAttribute(r4, r0, r2)
            int r4 = r0.resourceId
            if (r4 == 0) goto L1c
            android.content.res.Resources r3 = r3.getResources()
            int r4 = r0.resourceId
            int r3 = r3.getColor(r4)
            return r3
        L1c:
            int r3 = r0.data
            return r3
    }

    public static int g(android.content.Context r2, int r3) {
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            android.content.res.Resources$Theme r2 = r2.getTheme()
            r1 = 1
            boolean r2 = r2.resolveAttribute(r3, r0, r1)
            if (r2 == 0) goto L13
            int r2 = r0.resourceId
            return r2
        L13:
            r2 = 0
            return r2
    }

    public static boolean h(android.content.Context r3) {
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            android.content.res.Resources$Theme r3 = r3.getTheme()
            r1 = 2130969321(0x7f0402e9, float:1.754732E38)
            r2 = 1
            boolean r3 = r3.resolveAttribute(r1, r0, r2)
            if (r3 == 0) goto L18
            int r3 = r0.data
            if (r3 == 0) goto L18
            return r2
        L18:
            r3 = 0
            return r3
    }

    public static void i(android.content.Context r1, android.widget.ProgressBar r2) {
            boolean r0 = r2.isIndeterminate()
            if (r0 != 0) goto L7
            return
        L7:
            boolean r0 = h(r1)
            if (r0 == 0) goto L11
            r0 = 2131100536(0x7f060378, float:1.7813456E38)
            goto L14
        L11:
            r0 = 2131100535(0x7f060377, float:1.7813454E38)
        L14:
            int r1 = r1.getColor(r0)
            android.graphics.drawable.Drawable r2 = r2.getIndeterminateDrawable()
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.SRC_IN
            r2.setColorFilter(r1, r0)
            return
    }
}
