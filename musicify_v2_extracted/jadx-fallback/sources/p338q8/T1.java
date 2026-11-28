package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final android.view.animation.PathInterpolator f71163a = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f71164a = null;

        static {
                com.apple.android.music.collection.mediaapi.viewmodel.a[] r0 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.collection.mediaapi.viewmodel.a r1 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.ADD     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.collection.mediaapi.viewmodel.a r1 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOAD     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.collection.mediaapi.viewmodel.a r1 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOADED     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.collection.mediaapi.viewmodel.a r1 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOADING     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.collection.mediaapi.viewmodel.a r1 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.LOADING     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                q8.T1.a.f71164a = r0
                return
        }
    }

    static {
            android.view.animation.PathInterpolator r0 = new android.view.animation.PathInterpolator
            r1 = 1059481190(0x3f266666, float:0.65)
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1056629064(0x3efae148, float:0.49)
            r4 = 0
            r0.<init>(r3, r4, r1, r2)
            p338q8.T1.f71163a = r0
            return
    }

    public static final void a(com.apple.android.music.common.views.CustomTextView r1, boolean r2, boolean r3, java.lang.CharSequence r4) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r1, r0)
            b(r1, r2, r4)
            c(r1, r3, r4)
            return
    }

    public static final void b(com.apple.android.music.common.views.CustomTextView r1, boolean r2, java.lang.CharSequence r3) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r1, r0)
            if (r3 != 0) goto L9
            java.lang.String r3 = ""
        L9:
            r1.f42247j = r2
            r1.f42245g = r3
            android.text.Layout r2 = r1.getLayout()
            if (r2 == 0) goto L17
            r1.i()
            return
        L17:
            Sb.w r2 = new Sb.w
            r3 = 1
            r2.<init>(r1, r3)
            Ve.p r3 = new Ve.p
            r3.<init>(r2, r1)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r1, r3)
            return
    }

    public static final void c(com.apple.android.music.common.views.CustomTextView r1, boolean r2, java.lang.CharSequence r3) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r1, r0)
            if (r3 != 0) goto L9
            java.lang.String r3 = ""
        L9:
            r1.f42242L = r2
            r1.f42245g = r3
            android.text.Layout r2 = r1.getLayout()
            if (r2 == 0) goto L17
            r1.i()
            return
        L17:
            I.E0 r2 = new I.E0
            r3 = 4
            r2.<init>(r1, r3)
            Ve.p r3 = new Ve.p
            r3.<init>(r2, r1)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r1, r3)
            return
    }

    public static final int[] d(int r6, int r7) {
            r0 = 20
            int[] r1 = new int[r0]
            r2 = 0
        L5:
            if (r2 >= r0) goto L1a
            android.view.animation.PathInterpolator r3 = p338q8.T1.f71163a
            float r4 = (float) r2
            r5 = 1100480512(0x41980000, float:19.0)
            float r4 = r4 / r5
            float r3 = r3.getInterpolation(r4)
            int r3 = p272n2.a.c(r3, r6, r7)
            r1[r2] = r3
            int r2 = r2 + 1
            goto L5
        L1a:
            return r1
    }

    public static int e(android.content.Context r0, java.lang.Boolean r1, int r2, java.lang.Integer r3, p308oi.l r4, int r5) {
            r5 = r5 & 8
            if (r5 == 0) goto L5
            r3 = 0
        L5:
            if (r1 != 0) goto Lc
            int r0 = r0.getColor(r2)
            goto L2e
        Lc:
            int[][] r0 = p258m7.d.l
            boolean r0 = r1.booleanValue()
            m7.d r0 = m7.d.b.a(r0)
            java.lang.Object r0 = r4.invoke(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r3 == 0) goto L2e
            int r2 = r3.intValue()
            boolean r1 = r1.booleanValue()
            int r0 = com.apple.android.music.utils.F.a(r2, r0, r1)
        L2e:
            return r0
    }

    public static final void f(android.view.View r7, java.lang.Boolean r8, java.lang.Integer r9) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r7, r0)
            android.content.Context r1 = r7.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            U.x r5 = new U.x
            r0 = 2
            r5.<init>(r0)
            r6 = 16
            r3 = 2131100644(0x7f0603e4, float:1.7813675E38)
            r2 = r8
            r4 = r9
            int r8 = e(r1, r2, r3, r4, r5, r6)
            android.content.res.ColorStateList r8 = android.content.res.ColorStateList.valueOf(r8)
            r7.setBackgroundTintList(r8)
            return
    }

    public static final void g(android.view.View r7, java.lang.Boolean r8) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r7, r0)
            if (r8 != 0) goto L8
            return
        L8:
            android.content.Context r1 = r7.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            O.p0 r5 = new O.p0
            r0 = 6
            r5.<init>(r0)
            r6 = 16
            r3 = 2131100645(0x7f0603e5, float:1.7813677E38)
            r4 = 0
            r2 = r8
            int r8 = e(r1, r2, r3, r4, r5, r6)
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            android.content.Context r1 = r7.getContext()
            android.content.res.Resources$Theme r1 = r1.getTheme()
            r2 = 16843534(0x101030e, float:2.369575E-38)
            r3 = 1
            r1.resolveAttribute(r2, r0, r3)
            android.content.Context r1 = r7.getContext()
            int r0 = r0.resourceId
            android.graphics.drawable.Drawable r0 = r1.getDrawable(r0)
            if (r0 == 0) goto L47
            android.graphics.drawable.Drawable r0 = r0.mutate()
            goto L48
        L47:
            r0 = 0
        L48:
            boolean r1 = r0 instanceof android.graphics.drawable.RippleDrawable
            if (r1 == 0) goto L57
            r1 = r0
            android.graphics.drawable.RippleDrawable r1 = (android.graphics.drawable.RippleDrawable) r1
            android.content.res.ColorStateList r8 = android.content.res.ColorStateList.valueOf(r8)
            r1.setColor(r8)
            goto L5c
        L57:
            if (r0 == 0) goto L5c
            r0.setTint(r8)
        L5c:
            r7.setBackground(r0)
            return
    }

    public static final void h(android.widget.TextView r7, java.lang.Boolean r8, java.lang.Integer r9) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r7, r0)
            android.content.Context r1 = r7.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            U5.D r5 = new U5.D
            r0 = 3
            r5.<init>(r0)
            r6 = 16
            r3 = 2131100658(0x7f0603f2, float:1.7813704E38)
            r2 = r8
            r4 = r9
            int r8 = e(r1, r2, r3, r4, r5, r6)
            int[][] r9 = p258m7.d.l
            r9 = 1050253722(0x3e99999a, float:0.3)
            int r9 = com.apple.android.music.utils.F.e(r9, r8)
            android.content.res.ColorStateList r0 = new android.content.res.ColorStateList
            int[][] r1 = p258m7.d.l
            int[] r8 = new int[]{r9, r8}
            r0.<init>(r1, r8)
            r7.setCompoundDrawableTintList(r0)
            return
    }

    public static final void i(android.view.View r7, java.lang.Boolean r8) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r7, r0)
            android.content.Context r1 = r7.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            C9.d r5 = new C9.d
            r0 = 4
            r5.<init>(r0)
            r6 = 16
            r3 = 2131100748(0x7f06044c, float:1.7813886E38)
            r4 = 0
            r2 = r8
            int r8 = e(r1, r2, r3, r4, r5, r6)
            r7.setBackgroundColor(r8)
            return
    }

    public static final void j(android.widget.TextView r2, java.lang.Boolean r3) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            android.content.Context r0 = r2.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            if (r3 != 0) goto L18
            r3 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r3 = r0.getColor(r3)
            goto L29
        L18:
            int[][] r0 = p258m7.d.l
            boolean r3 = r3.booleanValue()
            m7.d r3 = m7.d.b.a(r3)
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r3, r0)
            int r3 = r3.f65124a
        L29:
            r2.setTextColor(r3)
            return
    }

    public static final void k(android.widget.TextView r2, java.lang.Boolean r3, java.lang.Integer r4) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            android.content.Context r0 = r2.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            if (r3 != 0) goto L18
            r3 = 2131100658(0x7f0603f2, float:1.7813704E38)
            int r3 = r0.getColor(r3)
            goto L39
        L18:
            int[][] r0 = p258m7.d.l
            boolean r0 = r3.booleanValue()
            m7.d r0 = m7.d.b.a(r0)
            java.lang.String r1 = "it"
            kotlin.jvm.internal.l.g(r0, r1)
            int r0 = r0.f65125b
            if (r4 == 0) goto L38
            int r4 = r4.intValue()
            boolean r3 = r3.booleanValue()
            int r3 = com.apple.android.music.utils.F.a(r4, r0, r3)
            goto L39
        L38:
            r3 = r0
        L39:
            r2.setTextColor(r3)
            return
    }

    public static final void l(com.google.android.material.card.MaterialCardView r2, java.lang.Integer r3, java.lang.Boolean r4) {
            java.lang.String r0 = "cardView"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 == 0) goto L27
            r0 = 1
            float r0 = (float) r0
            android.content.res.Resources r1 = r2.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r1 = r1.density
            float r0 = r0 * r1
            int r0 = (int) r0
            int r3 = r3.intValue()
            boolean r4 = r4.booleanValue()
            int r3 = p258m7.g.a(r3, r4)
            r2.setStrokeColor(r3)
            r2.setStrokeWidth(r0)
        L27:
            return
    }

    public static final void m(android.view.View r12, java.lang.Integer r13) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r12, r0)
            r0 = 0
            if (r13 != 0) goto Lc
            r12.setBackground(r0)
            return
        Lc:
            int r13 = r13.intValue()
            com.apple.android.music.utils.F r1 = com.apple.android.music.utils.F.f51085a
            r1.getClass()
            com.apple.android.music.utils.F$e r1 = new com.apple.android.music.utils.F$e
            int r2 = android.graphics.Color.red(r13)
            int r3 = android.graphics.Color.green(r13)
            int r13 = android.graphics.Color.blue(r13)
            r1.<init>(r2, r3, r13)
            com.apple.android.music.utils.F$d r13 = com.apple.android.music.utils.F.m(r1)
            float r13 = r13.f51094a
            ui.a r1 = new ui.a
            r2 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            r1.<init>(r2, r3)
            m7.i$b r4 = new m7.i$b
            r4.<init>()
            r5 = 0
            float r13 = com.apple.android.music.library3.librarypin.p.l(r13, r1, r4, r5)
            float r3 = r3 - r13
            ui.a r13 = new ui.a
            r1 = 1041865114(0x3e19999a, float:0.15)
            r4 = 1060823368(0x3f3ae148, float:0.73)
            r13.<init>(r1, r4)
            m7.i$a r1 = m7.i.a.f65156a
            float r13 = com.apple.android.music.library3.librarypin.p.l(r3, r13, r1, r5)
            float r13 = r13 - r2
            r1 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            int r11 = com.apple.android.music.utils.F.e(r13, r1)
            android.content.Context r13 = r12.getContext()
            android.content.res.Resources r13 = r13.getResources()
            android.util.DisplayMetrics r13 = r13.getDisplayMetrics()
            float r7 = r13.density
            r13 = 1090519040(0x41000000, float:8.0)
            float r8 = r7 * r13
            r1 = 1077936128(0x40400000, float:3.0)
            float r9 = r7 * r1
            float r10 = r13 * r7
            android.view.ViewParent r13 = r12.getParent()
            boolean r1 = r13 instanceof android.view.ViewGroup
            if (r1 == 0) goto L7a
            android.view.ViewGroup r13 = (android.view.ViewGroup) r13
            goto L7b
        L7a:
            r13 = r0
        L7b:
            if (r13 == 0) goto L80
            r13.setClipChildren(r5)
        L80:
            r13 = 1
            r12.setLayerType(r13, r0)
            q8.U1 r6 = new q8.U1
            r6.<init>(r7, r8, r9, r10, r11)
            r12.setBackground(r6)
            return
    }

    public static final void n(android.view.View r4, java.lang.Float r5) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r4, r0)
            if (r5 == 0) goto L38
            android.view.ViewGroup$LayoutParams r0 = r4.getLayoutParams()
            if (r0 == 0) goto L30
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = (androidx.constraintlayout.widget.ConstraintLayout.b) r0
            r1 = 0
            r0.height = r1
            r1 = 2
            r0.f30208M = r1
            float r1 = r5.floatValue()
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 >= 0) goto L1f
            r1 = r2
        L1f:
            r2 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 <= 0) goto L26
            r1 = r2
        L26:
            r0.f30214S = r1
            boolean r5 = kotlin.jvm.internal.l.a(r1, r5)
            r4.setLayoutParams(r0)
            return
        L30:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r5 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
            r4.<init>(r5)
            throw r4
        L38:
            return
    }

    public static final void o(com.apple.android.music.common.views.CustomTextView r2, java.lang.Boolean r3, java.lang.Integer r4) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            android.content.Context r0 = r2.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            if (r3 != 0) goto L18
            r3 = 2131100716(0x7f06042c, float:1.7813821E38)
            int r3 = r0.getColor(r3)
            goto L39
        L18:
            int[][] r0 = p258m7.d.l
            boolean r0 = r3.booleanValue()
            m7.d r0 = m7.d.b.a(r0)
            java.lang.String r1 = "it"
            kotlin.jvm.internal.l.g(r0, r1)
            int r0 = r0.f65125b
            if (r4 == 0) goto L38
            int r4 = r4.intValue()
            boolean r3 = r3.booleanValue()
            int r3 = com.apple.android.music.utils.F.a(r4, r0, r3)
            goto L39
        L38:
            r3 = r0
        L39:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.setExplicitBadgeColor(r3)
            return
    }

    public static final void p(com.apple.android.music.common.views.CustomTextView r2, java.lang.Boolean r3, java.lang.Integer r4, java.lang.Integer r5) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            android.content.Context r0 = r2.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            if (r5 == 0) goto L15
            int r3 = r5.intValue()
            goto L40
        L15:
            if (r3 != 0) goto L1f
            r3 = 2131099777(0x7f060081, float:1.7811917E38)
            int r3 = r0.getColor(r3)
            goto L40
        L1f:
            int[][] r5 = p258m7.d.l
            boolean r5 = r3.booleanValue()
            m7.d r5 = m7.d.b.a(r5)
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r5, r0)
            int r5 = r5.f65125b
            if (r4 == 0) goto L3f
            int r4 = r4.intValue()
            boolean r3 = r3.booleanValue()
            int r3 = com.apple.android.music.utils.F.a(r4, r5, r3)
            goto L40
        L3f:
            r3 = r5
        L40:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.setFavoriteTintColor(r3)
            return
    }

    public static final void q(android.view.View r2, java.lang.Integer r3, java.lang.Integer r4) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 == 0) goto L25
            if (r4 == 0) goto L25
            android.graphics.drawable.GradientDrawable r0 = new android.graphics.drawable.GradientDrawable
            r0.<init>()
            android.graphics.drawable.GradientDrawable$Orientation r1 = android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM
            r0.setOrientation(r1)
            int r3 = r3.intValue()
            int r4 = r4.intValue()
            int[] r3 = new int[]{r3, r4}
            r0.setColors(r3)
            r2.setBackground(r0)
        L25:
            return
    }

    public static final void r(android.view.View r1, float r2) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r1, r0)
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            boolean r0 = r0 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r0 == 0) goto L23
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            if (r0 == 0) goto L1b
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = (androidx.constraintlayout.widget.ConstraintLayout.b) r0
            r0.f30201F = r2
            r1.setLayoutParams(r0)
            return
        L1b:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
            r1.<init>(r2)
            throw r1
        L23:
            return
    }

    public static final void s(android.view.View r4, java.util.List<? extends android.view.View> r5) {
            java.lang.String r0 = "linearLayout"
            kotlin.jvm.internal.l.g(r4, r0)
            if (r5 == 0) goto L43
            boolean r0 = r4 instanceof android.widget.LinearLayout
            r1 = 0
            if (r0 == 0) goto Lf
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            goto L10
        Lf:
            r4 = r1
        L10:
            if (r4 == 0) goto L43
            r4.removeAllViews()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L1b:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L43
            java.lang.Object r0 = r5.next()
            android.view.View r0 = (android.view.View) r0
            android.view.ViewParent r2 = r0.getParent()
            boolean r3 = r2 instanceof android.view.ViewManager
            if (r3 == 0) goto L32
            android.view.ViewManager r2 = (android.view.ViewManager) r2
            goto L33
        L32:
            r2 = r1
        L33:
            if (r2 == 0) goto L38
            r2.removeView(r0)
        L38:
            int r2 = android.view.View.generateViewId()
            r0.setId(r2)
            r4.addView(r0)
            goto L1b
        L43:
            return
    }
}
