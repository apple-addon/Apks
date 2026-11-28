package androidx.databinding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.databinding.DataBinderMapperImpl f30584a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static p338q8.W2 f30585b;

    static {
            androidx.databinding.DataBinderMapperImpl r0 = new androidx.databinding.DataBinderMapperImpl
            r0.<init>()
            androidx.databinding.g.f30584a = r0
            r0 = 0
            androidx.databinding.g.f30585b = r0
            return
    }

    public static <T extends androidx.databinding.ViewDataBinding> T a(android.view.View r4) {
            q8.W2 r0 = androidx.databinding.g.f30585b
            androidx.databinding.ViewDataBinding r1 = androidx.databinding.ViewDataBinding.o(r4)
            if (r1 == 0) goto L9
            return r1
        L9:
            java.lang.Object r1 = r4.getTag()
            boolean r2 = r1 instanceof java.lang.String
            if (r2 == 0) goto L2d
            r2 = r1
            java.lang.String r2 = (java.lang.String) r2
            androidx.databinding.DataBinderMapperImpl r3 = androidx.databinding.g.f30584a
            int r2 = r3.getLayoutId(r2)
            if (r2 == 0) goto L21
            androidx.databinding.ViewDataBinding r4 = r3.getDataBinder(r0, r4, r2)
            return r4
        L21:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "View is not a binding layout. Tag: "
            java.lang.String r0 = G4.A.b(r1, r0)
            r4.<init>(r0)
            throw r4
        L2d:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "View is not a binding layout"
            r4.<init>(r0)
            throw r4
    }

    public static <T extends androidx.databinding.ViewDataBinding> T b(androidx.databinding.f r5, android.view.ViewGroup r6, int r7, int r8) {
            int r0 = r6.getChildCount()
            int r1 = r0 - r7
            androidx.databinding.DataBinderMapperImpl r2 = androidx.databinding.g.f30584a
            r3 = 1
            if (r1 != r3) goto L15
            int r0 = r0 - r3
            android.view.View r6 = r6.getChildAt(r0)
            androidx.databinding.ViewDataBinding r5 = r2.getDataBinder(r5, r6, r8)
            return r5
        L15:
            android.view.View[] r0 = new android.view.View[r1]
            r3 = 0
        L18:
            if (r3 >= r1) goto L25
            int r4 = r3 + r7
            android.view.View r4 = r6.getChildAt(r4)
            r0[r3] = r4
            int r3 = r3 + 1
            goto L18
        L25:
            androidx.databinding.ViewDataBinding r5 = r2.getDataBinder(r5, r0, r8)
            return r5
    }

    public static <T extends androidx.databinding.ViewDataBinding> T c(android.view.View r7) {
        L0:
            r0 = 0
            if (r7 == 0) goto L52
            androidx.databinding.ViewDataBinding r1 = androidx.databinding.ViewDataBinding.o(r7)
            if (r1 == 0) goto La
            return r1
        La:
            java.lang.Object r1 = r7.getTag()
            boolean r2 = r1 instanceof java.lang.String
            if (r2 == 0) goto L45
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "layout"
            boolean r2 = r1.startsWith(r2)
            if (r2 == 0) goto L45
            java.lang.String r2 = "_0"
            boolean r2 = r1.endsWith(r2)
            if (r2 == 0) goto L45
            r2 = 6
            char r2 = r1.charAt(r2)
            r3 = 7
            r4 = 47
            int r3 = r1.indexOf(r4, r3)
            r5 = -1
            if (r2 != r4) goto L36
            if (r3 != r5) goto L45
            goto L44
        L36:
            r6 = 45
            if (r2 != r6) goto L45
            if (r3 == r5) goto L45
            int r3 = r3 + 1
            int r1 = r1.indexOf(r4, r3)
            if (r1 != r5) goto L45
        L44:
            return r0
        L45:
            android.view.ViewParent r7 = r7.getParent()
            boolean r1 = r7 instanceof android.view.View
            if (r1 == 0) goto L50
            android.view.View r7 = (android.view.View) r7
            goto L0
        L50:
            r7 = r0
            goto L0
        L52:
            return r0
    }

    public static <T extends androidx.databinding.ViewDataBinding> T d(android.view.LayoutInflater r2, int r3, android.view.ViewGroup r4, boolean r5, androidx.databinding.f r6) {
            r0 = 0
            if (r4 == 0) goto L7
            if (r5 == 0) goto L7
            r1 = 1
            goto L8
        L7:
            r1 = r0
        L8:
            if (r1 == 0) goto Le
            int r0 = r4.getChildCount()
        Le:
            android.view.View r2 = r2.inflate(r3, r4, r5)
            if (r1 == 0) goto L19
            androidx.databinding.ViewDataBinding r2 = b(r6, r4, r0, r3)
            return r2
        L19:
            androidx.databinding.DataBinderMapperImpl r4 = androidx.databinding.g.f30584a
            androidx.databinding.ViewDataBinding r2 = r4.getDataBinder(r6, r2, r3)
            return r2
    }

    public static androidx.databinding.ViewDataBinding e(p212k.d r2, int r3) {
            q8.W2 r0 = androidx.databinding.g.f30585b
            r2.setContentView(r3)
            android.view.Window r2 = r2.getWindow()
            android.view.View r2 = r2.getDecorView()
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r2 = r2.findViewById(r1)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r1 = 0
            androidx.databinding.ViewDataBinding r2 = b(r0, r2, r1, r3)
            return r2
    }
}
