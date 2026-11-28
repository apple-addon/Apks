package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class q0 extends android.widget.HorizontalScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f42635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f42636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f42639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.viewpager.widget.ViewPager f42640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.viewpager.widget.ViewPager.j f42641g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.apple.android.music.common.views.r0 f42642h;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.viewpager.widget.ViewPager.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.q0 f42644b;

        public a(com.apple.android.music.common.views.q0 r1) {
                r0 = this;
                r0.<init>()
                r0.f42644b = r1
                return
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void a(float r5, int r6, int r7) {
                r4 = this;
                com.apple.android.music.common.views.q0 r4 = r4.f42644b
                com.apple.android.music.common.views.r0 r0 = r4.f42642h
                int r1 = r0.getChildCount()
                if (r1 == 0) goto L91
                if (r6 < 0) goto L91
                if (r6 < r1) goto L10
                goto L91
            L10:
                r0.f42654g = r6
                r0.f42655h = r5
                r0.invalidate()
                android.view.View r1 = r0.getChildAt(r6)
                r2 = 0
                if (r1 == 0) goto L26
                int r1 = r1.getWidth()
                float r1 = (float) r1
                float r1 = r1 * r5
                int r1 = (int) r1
                goto L27
            L26:
                r1 = r2
            L27:
                r4.a(r6, r1)
                r4.b(r6)
                androidx.viewpager.widget.ViewPager$j r1 = r4.f42641g
                if (r1 == 0) goto L34
                r1.a(r5, r6, r7)
            L34:
                int r5 = r0.getChildCount()
                if (r2 >= r5) goto L91
                android.view.View r5 = r0.getChildAt(r2)
                boolean r5 = r5 instanceof android.widget.TextView
                if (r5 != 0) goto L43
                goto L8e
            L43:
                android.view.View r5 = r0.getChildAt(r2)
                android.widget.TextView r5 = (android.widget.TextView) r5
                if (r2 != r6) goto L6d
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                r7.<init>()
                java.lang.CharSequence r1 = r5.getText()
                r7.append(r1)
                android.content.Context r1 = r4.getContext()
                r3 = 2132019472(0x7f140910, float:1.967728E38)
                java.lang.String r1 = r1.getString(r3)
                r7.append(r1)
                java.lang.String r7 = r7.toString()
                r5.setContentDescription(r7)
                goto L8e
            L6d:
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                r7.<init>()
                java.lang.CharSequence r1 = r5.getText()
                r7.append(r1)
                android.content.Context r1 = r4.getContext()
                r3 = 2132020095(0x7f140b7f, float:1.9678543E38)
                java.lang.String r1 = r1.getString(r3)
                r7.append(r1)
                java.lang.String r7 = r7.toString()
                r5.setContentDescription(r7)
            L8e:
                int r2 = r2 + 1
                goto L34
            L91:
                return
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void b(int r1) {
                r0 = this;
                r0.f42643a = r1
                com.apple.android.music.common.views.q0 r0 = r0.f42644b
                androidx.viewpager.widget.ViewPager$j r0 = r0.f42641g
                if (r0 == 0) goto Lb
                r0.b(r1)
            Lb:
                return
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void c(int r3) {
                r2 = this;
                int r0 = r2.f42643a
                com.apple.android.music.common.views.q0 r2 = r2.f42644b
                if (r0 != 0) goto L14
                com.apple.android.music.common.views.r0 r0 = r2.f42642h
                r0.f42654g = r3
                r1 = 0
                r0.f42655h = r1
                r0.invalidate()
                r0 = 0
                r2.a(r3, r0)
            L14:
                androidx.viewpager.widget.ViewPager$j r2 = r2.f42641g
                if (r2 == 0) goto L1b
                r2.c(r3)
            L1b:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.q0 f42645a;

        public b(com.apple.android.music.common.views.q0 r1) {
                r0 = this;
                r0.<init>()
                r0.f42645a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r4) {
                r3 = this;
                r0 = 0
            L1:
                com.apple.android.music.common.views.q0 r1 = r3.f42645a
                com.apple.android.music.common.views.r0 r2 = r1.f42642h
                int r2 = r2.getChildCount()
                if (r0 >= r2) goto L1c
                com.apple.android.music.common.views.r0 r2 = r1.f42642h
                android.view.View r2 = r2.getChildAt(r0)
                if (r4 != r2) goto L19
                androidx.viewpager.widget.ViewPager r3 = r1.f42640f
                r3.setCurrentItem(r0)
                return
            L19:
                int r0 = r0 + 1
                goto L1
            L1c:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        int a(int r1);

        int b(int r1);
    }

    public q0(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public q0(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public q0(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r1.<init>(r2, r3, r4)
            r4 = 0
            r1.setHorizontalScrollBarEnabled(r4)
            r4 = 1
            r1.setFillViewport(r4)
            android.content.res.Resources r4 = r1.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            float r4 = r4.density
            r0 = 1103101952(0x41c00000, float:24.0)
            float r4 = r4 * r0
            int r4 = (int) r4
            r1.f42636b = r4
            com.apple.android.music.common.views.r0 r4 = new com.apple.android.music.common.views.r0
            r4.<init>(r2, r3)
            r1.f42642h = r4
            int r2 = r4.getId()
            r3 = -1
            if (r2 != r3) goto L2a
            goto L35
        L2a:
            android.content.res.Resources r4 = r1.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L32
            r4.getResourceEntryName(r2)     // Catch: android.content.res.Resources.NotFoundException -> L32
            goto L35
        L32:
            java.lang.Integer.toHexString(r2)
        L35:
            com.apple.android.music.common.views.r0 r2 = r1.f42642h
            int r4 = android.view.View.generateViewId()
            r2.setId(r4)
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            r2.<init>(r3, r3)
            r3 = 5
            r2.gravity = r3
            android.content.res.Resources r3 = r1.getResources()
            r4 = 2131099777(0x7f060081, float:1.7811917E38)
            int r3 = r3.getColor(r4)
            r1.f42637c = r3
            com.apple.android.music.common.views.r0 r3 = r1.f42642h
            r1.addView(r3, r2)
            return
    }

    public final void a(int r3, int r4) {
            r2 = this;
            com.apple.android.music.common.views.r0 r0 = r2.f42642h
            int r1 = r0.getChildCount()
            if (r1 == 0) goto L23
            if (r3 < 0) goto L23
            if (r3 < r1) goto Ld
            goto L23
        Ld:
            android.view.View r0 = r0.getChildAt(r3)
            if (r0 == 0) goto L23
            int r0 = r0.getLeft()
            int r0 = r0 + r4
            if (r3 > 0) goto L1c
            if (r4 <= 0) goto L1f
        L1c:
            int r3 = r2.f42636b
            int r0 = r0 - r3
        L1f:
            r3 = 0
            r2.scrollTo(r0, r3)
        L23:
            return
    }

    public final void b(int r5) {
            r4 = this;
            r0 = 0
        L1:
            com.apple.android.music.common.views.r0 r1 = r4.f42642h
            int r2 = r1.getChildCount()
            if (r0 >= r2) goto L45
            if (r0 != r5) goto L17
            android.view.View r1 = r1.getChildAt(r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            int r2 = r4.f42637c
            r1.setTextColor(r2)
            goto L42
        L17:
            boolean r2 = r4.f42635a
            if (r2 == 0) goto L30
            android.view.View r1 = r1.getChildAt(r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            android.content.res.Resources r2 = r4.getResources()
            r3 = 2131100716(0x7f06042c, float:1.7813821E38)
            int r2 = r2.getColor(r3)
            r1.setTextColor(r2)
            goto L42
        L30:
            android.view.View r1 = r1.getChildAt(r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            int r2 = r4.f42637c
            r3 = 1053609165(0x3ecccccd, float:0.4)
            int r2 = com.apple.android.music.utils.F.e(r3, r2)
            r1.setTextColor(r2)
        L42:
            int r0 = r0 + 1
            goto L1
        L45:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r2 = this;
            super.onAttachedToWindow()
            androidx.viewpager.widget.ViewPager r0 = r2.f42640f
            if (r0 == 0) goto Lf
            int r0 = r0.getCurrentItem()
            r1 = 0
            r2.a(r0, r1)
        Lf:
            return
    }

    public void setCustomTabColorizer(com.apple.android.music.common.views.q0.c r1) {
            r0 = this;
            com.apple.android.music.common.views.r0 r0 = r0.f42642h
            r0.f42656j = r1
            r0.invalidate()
            return
    }

    public void setDividerColors(int... r2) {
            r1 = this;
            r0 = 0
            com.apple.android.music.common.views.r0 r1 = r1.f42642h
            r1.f42656j = r0
            com.apple.android.music.common.views.r0$a r0 = r1.f42657k
            r0.f42659b = r2
            r1.invalidate()
            return
    }

    public void setNonAlphaUnselectedTab(boolean r1) {
            r0 = this;
            r0.f42635a = r1
            return
    }

    public void setOnPageChangeListener(androidx.viewpager.widget.ViewPager.j r1) {
            r0 = this;
            r0.f42641g = r1
            return
    }

    public void setSelectedIndicatorColors(int... r2) {
            r1 = this;
            r0 = 0
            com.apple.android.music.common.views.r0 r1 = r1.f42642h
            r1.f42656j = r0
            com.apple.android.music.common.views.r0$a r0 = r1.f42657k
            r0.f42658a = r2
            r1.invalidate()
            return
    }

    public void setSlidingTabColor(int r1) {
            r0 = this;
            r0.f42637c = r1
            r1 = 0
            r0.b(r1)
            com.apple.android.music.common.views.r0 r0 = r0.f42642h
            r0.postInvalidate()
            return
    }

    public void setViewPager(androidx.viewpager.widget.ViewPager r11) {
            r10 = this;
            r10.f42640f = r11
            if (r11 == 0) goto Lbe
            com.apple.android.music.common.views.q0$a r0 = new com.apple.android.music.common.views.q0$a
            r0.<init>(r10)
            r11.setOnPageChangeListener(r0)
            com.apple.android.music.common.views.r0 r11 = r10.f42642h
            r11.removeAllViews()
            androidx.viewpager.widget.ViewPager r0 = r10.f42640f
            y5.a r0 = r0.getAdapter()
            com.apple.android.music.common.views.q0$b r1 = new com.apple.android.music.common.views.q0$b
            r1.<init>(r10)
            r2 = 0
            r3 = r2
        L1e:
            int r4 = r0.c()
            if (r3 >= r4) goto Lbe
            int r4 = r10.f42638d
            if (r4 == 0) goto L3f
            android.content.Context r4 = r10.getContext()
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            int r5 = r10.f42638d
            android.view.View r4 = r4.inflate(r5, r11, r2)
            int r5 = r10.f42639e
            android.view.View r5 = r4.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            goto L41
        L3f:
            r4 = 0
            r5 = r4
        L41:
            if (r4 != 0) goto L8a
            android.content.Context r4 = r10.getContext()
            android.widget.TextView r6 = new android.widget.TextView
            r6.<init>(r4)
            r4 = 17
            r6.setGravity(r4)
            r4 = 2
            r7 = 1094713344(0x41400000, float:12.0)
            r6.setTextSize(r4, r7)
            android.graphics.Typeface r4 = android.graphics.Typeface.DEFAULT_BOLD
            r6.setTypeface(r4)
            android.util.TypedValue r4 = new android.util.TypedValue
            r4.<init>()
            android.content.Context r7 = r10.getContext()
            android.content.res.Resources$Theme r7 = r7.getTheme()
            r8 = 16843534(0x101030e, float:2.369575E-38)
            r9 = 1
            r7.resolveAttribute(r8, r4, r9)
            int r4 = r4.resourceId
            r6.setBackgroundResource(r4)
            r6.setAllCaps(r9)
            android.content.res.Resources r4 = r10.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            float r4 = r4.density
            r7 = 1098907648(0x41800000, float:16.0)
            float r4 = r4 * r7
            int r4 = (int) r4
            r6.setPadding(r4, r4, r4, r4)
            r4 = r6
        L8a:
            if (r5 != 0) goto L97
            java.lang.Class<android.widget.TextView> r6 = android.widget.TextView.class
            boolean r6 = r6.isInstance(r4)
            if (r6 == 0) goto L97
            r5 = r4
            android.widget.TextView r5 = (android.widget.TextView) r5
        L97:
            java.lang.String r6 = r0.e(r3)
            r5.setText(r6)
            r4.setOnClickListener(r1)
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r5 = (android.widget.LinearLayout.LayoutParams) r5
            androidx.viewpager.widget.ViewPager r6 = r10.f42640f
            y5.a r6 = r6.getAdapter()
            int r6 = r6.c()
            float r6 = (float) r6
            r5.weight = r6
            r6 = -1
            r5.height = r6
            r11.addView(r4, r5)
            int r3 = r3 + 1
            goto L1e
        Lbe:
            return
    }
}
