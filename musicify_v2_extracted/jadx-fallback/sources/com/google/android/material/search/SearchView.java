package com.google.android.material.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SearchView extends android.widget.FrameLayout implements androidx.coordinatorlayout.widget.CoordinatorLayout.b, p404tf.b {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final /* synthetic */ int f54946i0 = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f54947H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final com.google.android.material.search.e f54948L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final p404tf.d f54949M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final boolean f54950Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final p305of.a f54951T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final java.util.LinkedHashSet f54952U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public com.google.android.material.search.SearchBar f54953V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f54954W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.View f54955a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f54956a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.material.internal.ClippableRoundedCornerLayout f54957b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f54958b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.view.View f54959c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f54960c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.view.View f54961d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f54962d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.widget.FrameLayout f54963e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f54964e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.widget.FrameLayout f54965f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f54966f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.material.appbar.MaterialToolbar f54967g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public com.google.android.material.search.SearchView.c f54968g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.appcompat.widget.Toolbar f54969h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public java.util.HashMap f54970h0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.widget.TextView f54971j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final android.widget.EditText f54972k;
    public final android.widget.ImageButton l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final android.view.View f54973x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final com.google.android.material.internal.TouchObserverFrameLayout f54974y;

    /* JADX INFO: compiled from: MusicApp */
    public static class Behavior extends androidx.coordinatorlayout.widget.CoordinatorLayout.c<com.google.android.material.search.SearchView> {
        public Behavior() {
                r0 = this;
                r0.<init>()
                return
        }

        public Behavior(android.content.Context r1, android.util.AttributeSet r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean i(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, android.view.View r3) {
                r0 = this;
                com.google.android.material.search.SearchView r2 = (com.google.android.material.search.SearchView) r2
                com.google.android.material.search.SearchBar r0 = r2.f54953V
                if (r0 == 0) goto L7
                goto L10
            L7:
                boolean r0 = r3 instanceof com.google.android.material.search.SearchBar
                if (r0 == 0) goto L10
                com.google.android.material.search.SearchBar r3 = (com.google.android.material.search.SearchBar) r3
                r2.setupWithSearchBar(r3)
            L10:
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends G2.a {
        public static final android.os.Parcelable.Creator<com.google.android.material.search.SearchView.a> CREATOR = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f54975c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f54976d;

        /* JADX INFO: renamed from: com.google.android.material.search.SearchView$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0638a implements android.os.Parcelable.ClassLoaderCreator<com.google.android.material.search.SearchView.a> {
            @Override // android.os.Parcelable.Creator
            public final java.lang.Object createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    com.google.android.material.search.SearchView$a r1 = new com.google.android.material.search.SearchView$a
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final com.google.android.material.search.SearchView.a createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                    r0 = this;
                    com.google.android.material.search.SearchView$a r0 = new com.google.android.material.search.SearchView$a
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final java.lang.Object[] newArray(int r1) {
                    r0 = this;
                    com.google.android.material.search.SearchView$a[] r0 = new com.google.android.material.search.SearchView.a[r1]
                    return r0
            }
        }

        static {
                com.google.android.material.search.SearchView$a$a r0 = new com.google.android.material.search.SearchView$a$a
                r0.<init>()
                com.google.android.material.search.SearchView.a.CREATOR = r0
                return
        }

        public a(android.os.Parcel r1, java.lang.ClassLoader r2) {
                r0 = this;
                r0.<init>(r1, r2)
                java.lang.String r2 = r1.readString()
                r0.f54975c = r2
                int r1 = r1.readInt()
                r0.f54976d = r1
                return
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                java.lang.String r2 = r0.f54975c
                r1.writeString(r2)
                int r0 = r0.f54976d
                r1.writeInt(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<com.google.android.material.search.SearchView.c> {
        private static final /* synthetic */ com.google.android.material.search.SearchView.c[] $VALUES = null;
        public static final com.google.android.material.search.SearchView.c HIDDEN = null;
        public static final com.google.android.material.search.SearchView.c HIDING = null;
        public static final com.google.android.material.search.SearchView.c SHOWING = null;
        public static final com.google.android.material.search.SearchView.c SHOWN = null;

        static {
                com.google.android.material.search.SearchView$c r0 = new com.google.android.material.search.SearchView$c
                java.lang.String r1 = "HIDING"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.android.material.search.SearchView.c.HIDING = r0
                com.google.android.material.search.SearchView$c r1 = new com.google.android.material.search.SearchView$c
                java.lang.String r2 = "HIDDEN"
                r3 = 1
                r1.<init>(r2, r3)
                com.google.android.material.search.SearchView.c.HIDDEN = r1
                com.google.android.material.search.SearchView$c r2 = new com.google.android.material.search.SearchView$c
                java.lang.String r3 = "SHOWING"
                r4 = 2
                r2.<init>(r3, r4)
                com.google.android.material.search.SearchView.c.SHOWING = r2
                com.google.android.material.search.SearchView$c r3 = new com.google.android.material.search.SearchView$c
                java.lang.String r4 = "SHOWN"
                r5 = 3
                r3.<init>(r4, r5)
                com.google.android.material.search.SearchView.c.SHOWN = r3
                com.google.android.material.search.SearchView$c[] r0 = new com.google.android.material.search.SearchView.c[]{r0, r1, r2, r3}
                com.google.android.material.search.SearchView.c.$VALUES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.google.android.material.search.SearchView.c valueOf(java.lang.String r1) {
                java.lang.Class<com.google.android.material.search.SearchView$c> r0 = com.google.android.material.search.SearchView.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.android.material.search.SearchView$c r1 = (com.google.android.material.search.SearchView.c) r1
                return r1
        }

        public static com.google.android.material.search.SearchView.c[] values() {
                com.google.android.material.search.SearchView$c[] r0 = com.google.android.material.search.SearchView.c.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.android.material.search.SearchView$c[] r0 = (com.google.android.material.search.SearchView.c[]) r0
                return r0
        }
    }

    public SearchView(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public SearchView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969538(0x7f0403c2, float:1.754776E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public SearchView(android.content.Context r17, android.util.AttributeSet r18, int r19) {
            r16 = this;
            r0 = r16
            r2 = r18
            r4 = r19
            r7 = 7
            r1 = 2132084067(0x7f150563, float:1.9808294E38)
            r3 = r17
            android.content.Context r1 = If.a.a(r3, r2, r4, r1)
            r0.<init>(r1, r2, r4)
            tf.d r1 = new tf.d
            r1.<init>(r0, r0)
            r0.f54949M = r1
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            r0.f54952U = r1
            r8 = 16
            r0.f54954W = r8
            com.google.android.material.search.SearchView$c r1 = com.google.android.material.search.SearchView.c.HIDDEN
            r0.f54968g0 = r1
            android.content.Context r1 = r0.getContext()
            int[] r3 = We.a.f25021Q
            r9 = 0
            int[] r6 = new int[r9]
            r5 = 2132084067(0x7f150563, float:1.9808294E38)
            android.content.res.TypedArray r2 = p365rf.x.d(r1, r2, r3, r4, r5, r6)
            r3 = 11
            int r3 = r2.getColor(r3, r9)
            r0.f54962d0 = r3
            r3 = -1
            int r4 = r2.getResourceId(r8, r3)
            int r5 = r2.getResourceId(r9, r3)
            r6 = 3
            java.lang.String r6 = r2.getString(r6)
            r8 = 4
            java.lang.String r8 = r2.getString(r8)
            r10 = 24
            java.lang.String r10 = r2.getString(r10)
            r11 = 27
            boolean r11 = r2.getBoolean(r11, r9)
            r12 = 8
            r13 = 1
            boolean r12 = r2.getBoolean(r12, r13)
            r0.f54956a0 = r12
            boolean r12 = r2.getBoolean(r7, r13)
            r0.f54958b0 = r12
            r12 = 17
            boolean r9 = r2.getBoolean(r12, r9)
            r12 = 9
            boolean r12 = r2.getBoolean(r12, r13)
            r0.f54960c0 = r12
            r12 = 10
            boolean r12 = r2.getBoolean(r12, r13)
            r0.f54950Q = r12
            r2.recycle()
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r1)
            r12 = 2131559542(0x7f0d0476, float:1.874443E38)
            r2.inflate(r12, r0)
            r0.f54947H = r13
            r2 = 2131363964(0x7f0a087c, float:1.8347752E38)
            android.view.View r2 = r0.findViewById(r2)
            r0.f54955a = r2
            r2 = 2131363963(0x7f0a087b, float:1.834775E38)
            android.view.View r2 = r0.findViewById(r2)
            com.google.android.material.internal.ClippableRoundedCornerLayout r2 = (com.google.android.material.internal.ClippableRoundedCornerLayout) r2
            r0.f54957b = r2
            r12 = 2131363956(0x7f0a0874, float:1.8347735E38)
            android.view.View r12 = r0.findViewById(r12)
            r0.f54959c = r12
            r12 = 2131363966(0x7f0a087e, float:1.8347756E38)
            android.view.View r12 = r0.findViewById(r12)
            r0.f54961d = r12
            r13 = 2131363962(0x7f0a087a, float:1.8347748E38)
            android.view.View r13 = r0.findViewById(r13)
            android.widget.FrameLayout r13 = (android.widget.FrameLayout) r13
            r0.f54963e = r13
            r13 = 2131363968(0x7f0a0880, float:1.834776E38)
            android.view.View r13 = r0.findViewById(r13)
            android.widget.FrameLayout r13 = (android.widget.FrameLayout) r13
            r0.f54965f = r13
            r13 = 2131363967(0x7f0a087f, float:1.8347758E38)
            android.view.View r13 = r0.findViewById(r13)
            com.google.android.material.appbar.MaterialToolbar r13 = (com.google.android.material.appbar.MaterialToolbar) r13
            r0.f54967g = r13
            r14 = 2131363960(0x7f0a0878, float:1.8347744E38)
            android.view.View r14 = r0.findViewById(r14)
            androidx.appcompat.widget.Toolbar r14 = (androidx.appcompat.widget.Toolbar) r14
            r0.f54969h = r14
            r14 = 2131363965(0x7f0a087d, float:1.8347754E38)
            android.view.View r14 = r0.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r0.f54971j = r14
            r14 = 2131363961(0x7f0a0879, float:1.8347746E38)
            android.view.View r14 = r0.findViewById(r14)
            android.widget.EditText r14 = (android.widget.EditText) r14
            r0.f54972k = r14
            r15 = 2131363957(0x7f0a0875, float:1.8347737E38)
            android.view.View r15 = r0.findViewById(r15)
            android.widget.ImageButton r15 = (android.widget.ImageButton) r15
            r0.l = r15
            r7 = 2131363959(0x7f0a0877, float:1.8347742E38)
            android.view.View r7 = r0.findViewById(r7)
            r0.f54973x = r7
            r3 = 2131363958(0x7f0a0876, float:1.834774E38)
            android.view.View r3 = r0.findViewById(r3)
            com.google.android.material.internal.TouchObserverFrameLayout r3 = (com.google.android.material.internal.TouchObserverFrameLayout) r3
            r0.f54974y = r3
            r18 = r9
            com.google.android.material.search.e r9 = new com.google.android.material.search.e
            r9.<init>(r0)
            r0.f54948L = r9
            of.a r9 = new of.a
            r9.<init>(r1)
            r0.f54951T = r9
            zf.d r1 = new zf.d
            r1.<init>()
            r2.setOnTouchListener(r1)
            float r1 = r0.getOverlayElevation()
            r0.setUpBackgroundViewElevationOverlay(r1)
            r0.setUpHeaderLayout(r4)
            r0.setSearchPrefixText(r10)
            r1 = -1
            if (r5 == r1) goto L146
            r14.setTextAppearance(r5)
        L146:
            r14.setText(r6)
            r14.setHint(r8)
            if (r18 == 0) goto L153
            r1 = 0
            r13.setNavigationIcon(r1)
            goto L17f
        L153:
            D9.b r1 = new D9.b
            r2 = 6
            r1.<init>(r0, r2)
            r13.setNavigationOnClickListener(r1)
            if (r11 == 0) goto L17f
            m.b r1 = new m.b
            android.content.Context r2 = r0.getContext()
            r1.<init>(r2)
            r2 = 2130968932(0x7f040164, float:1.7546532E38)
            int r2 = F2.a.g(r0, r2)
            android.graphics.Paint r4 = r1.f64607a
            int r5 = r4.getColor()
            if (r2 == r5) goto L17c
            r4.setColor(r2)
            r1.invalidateSelf()
        L17c:
            r13.setNavigationIcon(r1)
        L17f:
            com.apple.android.music.library2.w r1 = new com.apple.android.music.library2.w
            r2 = 2
            r1.<init>(r0, r2)
            r15.setOnClickListener(r1)
            zf.f r1 = new zf.f
            r1.<init>(r0)
            r14.addTextChangedListener(r1)
            zf.e r1 = new zf.e
            r1.<init>(r0)
            r3.setOnTouchListener(r1)
            A6.k r1 = new A6.k
            r1.<init>(r0)
            p365rf.A.b(r13, r1)
            android.view.ViewGroup$LayoutParams r1 = r7.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            int r2 = r1.leftMargin
            int r3 = r1.rightMargin
            zf.c r4 = new zf.c
            r4.<init>(r1, r2, r3)
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            x2.E.d.m(r7, r4)
            int r1 = r0.getStatusBarHeight()
            r0.setUpStatusBarSpacer(r1)
            G4.E r1 = new G4.E
            r2 = 7
            r1.<init>(r0, r2)
            x2.E.d.m(r12, r1)
            return
    }

    public static /* synthetic */ void e(com.google.android.material.search.SearchView r1, p468x2.V r2) {
            int r2 = r2.d()
            r1.setUpStatusBarSpacer(r2)
            boolean r0 = r1.f54966f0
            if (r0 != 0) goto L13
            if (r2 <= 0) goto Lf
            r2 = 1
            goto L10
        Lf:
            r2 = 0
        L10:
            r1.setStatusBarSpacerEnabledInternal(r2)
        L13:
            return
    }

    private android.view.Window getActivityWindow() {
            r2 = this;
            android.content.Context r2 = r2.getContext()
        L4:
            boolean r0 = r2 instanceof android.content.ContextWrapper
            r1 = 0
            if (r0 == 0) goto L17
            boolean r0 = r2 instanceof android.app.Activity
            if (r0 == 0) goto L10
            android.app.Activity r2 = (android.app.Activity) r2
            goto L18
        L10:
            android.content.ContextWrapper r2 = (android.content.ContextWrapper) r2
            android.content.Context r2 = r2.getBaseContext()
            goto L4
        L17:
            r2 = r1
        L18:
            if (r2 != 0) goto L1b
            return r1
        L1b:
            android.view.Window r2 = r2.getWindow()
            return r2
    }

    private float getOverlayElevation() {
            r1 = this;
            com.google.android.material.search.SearchBar r0 = r1.f54953V
            if (r0 == 0) goto L9
            float r1 = r0.getCompatElevation()
            return r1
        L9:
            android.content.res.Resources r1 = r1.getResources()
            r0 = 2131166082(0x7f070382, float:1.79464E38)
            float r1 = r1.getDimension(r0)
            return r1
    }

    private int getStatusBarHeight() {
            r4 = this;
            android.content.res.Resources r0 = r4.getResources()
            java.lang.String r1 = "dimen"
            java.lang.String r2 = "android"
            java.lang.String r3 = "status_bar_height"
            int r0 = r0.getIdentifier(r3, r1, r2)
            if (r0 <= 0) goto L19
            android.content.res.Resources r4 = r4.getResources()
            int r4 = r4.getDimensionPixelSize(r0)
            return r4
        L19:
            r4 = 0
            return r4
    }

    private void setStatusBarSpacerEnabledInternal(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L4
            r1 = 0
            goto L6
        L4:
            r1 = 8
        L6:
            android.view.View r0 = r0.f54961d
            r0.setVisibility(r1)
            return
    }

    private void setUpBackgroundViewElevationOverlay(float r3) {
            r2 = this;
            of.a r0 = r2.f54951T
            if (r0 == 0) goto L12
            android.view.View r1 = r2.f54959c
            if (r1 != 0) goto L9
            goto L12
        L9:
            int r2 = r2.f54962d0
            int r2 = r0.a(r3, r2)
            r1.setBackgroundColor(r2)
        L12:
            return
    }

    private void setUpHeaderLayout(int r3) {
            r2 = this;
            r0 = -1
            if (r3 == r0) goto L18
            android.content.Context r0 = r2.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.widget.FrameLayout r2 = r2.f54963e
            r1 = 0
            android.view.View r3 = r0.inflate(r3, r2, r1)
            r2.addView(r3)
            r2.setVisibility(r1)
        L18:
            return
    }

    private void setUpStatusBarSpacer(int r2) {
            r1 = this;
            android.view.View r1 = r1.f54961d
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            int r0 = r0.height
            if (r0 == r2) goto L13
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            r0.height = r2
            r1.requestLayout()
        L13:
            return
    }

    @Override // p404tf.b
    public final void a(p089e.C4946b r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            boolean r2 = r0.h()
            if (r2 != 0) goto L116
            com.google.android.material.search.SearchBar r2 = r0.f54953V
            if (r2 == 0) goto L116
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 34
            if (r2 >= r3) goto L16
            goto L116
        L16:
            com.google.android.material.search.e r0 = r0.f54948L
            r0.getClass()
            float r2 = r1.f56990c
            r3 = 0
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 > 0) goto L24
            goto L116
        L24:
            com.google.android.material.search.SearchBar r4 = r0.f54994o
            float r5 = r4.getCornerSize()
            tf.h r6 = r0.f54992m
            e.b r7 = r6.f76255f
            r6.f76255f = r1
            r8 = 0
            if (r7 != 0) goto L35
            goto Ld7
        L35:
            int r7 = r4.getVisibility()
            r9 = 4
            if (r7 == r9) goto L3f
            r4.setVisibility(r9)
        L3f:
            int r4 = r1.f56991d
            r7 = 1
            if (r4 != 0) goto L46
            r4 = r7
            goto L47
        L46:
            r4 = r8
        L47:
            android.animation.TimeInterpolator r9 = r6.f76250a
            float r9 = r9.getInterpolation(r2)
            V extends android.view.View r10 = r6.f76251b
            int r11 = r10.getWidth()
            float r11 = (float) r11
            int r12 = r10.getHeight()
            float r12 = (float) r12
            int r13 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r13 <= 0) goto Ld7
            int r13 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r13 > 0) goto L62
            goto Ld7
        L62:
            r13 = 1065353216(0x3f800000, float:1.0)
            r14 = 1063675494(0x3f666666, float:0.9)
            float r13 = Xe.b.a(r13, r14, r9)
            float r14 = r14 * r11
            float r11 = r11 - r14
            r14 = 1073741824(0x40000000, float:2.0)
            float r11 = r11 / r14
            float r15 = r6.f76267g
            float r11 = r11 - r15
            float r11 = java.lang.Math.max(r3, r11)
            float r11 = Xe.b.a(r3, r11, r9)
            if (r4 == 0) goto L7e
            goto L7f
        L7e:
            r7 = -1
        L7f:
            float r4 = (float) r7
            float r11 = r11 * r4
            float r4 = r13 * r12
            float r4 = r12 - r4
            float r4 = r4 / r14
            float r4 = r4 - r15
            float r4 = java.lang.Math.max(r3, r4)
            float r7 = r6.f76268h
            float r4 = java.lang.Math.min(r4, r7)
            float r7 = r6.f76269i
            float r1 = r1.f56989b
            float r1 = r1 - r7
            float r7 = java.lang.Math.abs(r1)
            float r7 = r7 / r12
            float r1 = java.lang.Math.signum(r1)
            float r3 = Xe.b.a(r3, r4, r7)
            float r3 = r3 * r1
            r10.setScaleX(r13)
            r10.setScaleY(r13)
            r10.setTranslationX(r11)
            r10.setTranslationY(r3)
            boolean r1 = r10 instanceof com.google.android.material.internal.ClippableRoundedCornerLayout
            if (r1 == 0) goto Ld7
            r11 = r10
            com.google.android.material.internal.ClippableRoundedCornerLayout r11 = (com.google.android.material.internal.ClippableRoundedCornerLayout) r11
            int r1 = r6.b()
            float r1 = (float) r1
            float r16 = Xe.b.a(r1, r5, r9)
            int r1 = r11.getLeft()
            float r12 = (float) r1
            int r1 = r11.getTop()
            float r13 = (float) r1
            int r1 = r11.getRight()
            float r14 = (float) r1
            int r1 = r11.getBottom()
            float r15 = (float) r1
            r11.a(r12, r13, r14, r15, r16)
        Ld7:
            android.animation.AnimatorSet r1 = r0.f54993n
            if (r1 != 0) goto L10c
            com.google.android.material.search.SearchView r1 = r0.f54981a
            boolean r2 = r1.g()
            if (r2 == 0) goto Le6
            r1.f()
        Le6:
            boolean r1 = r1.f54956a0
            if (r1 != 0) goto Leb
            goto L116
        Leb:
            android.animation.AnimatorSet r1 = new android.animation.AnimatorSet
            r1.<init>()
            r0.b(r1)
            r2 = 250(0xfa, double:1.235E-321)
            r1.setDuration(r2)
            o3.b r2 = Xe.b.f26356b
            android.animation.TimeInterpolator r2 = p365rf.q.a(r8, r2)
            r1.setInterpolator(r2)
            r0.f54993n = r1
            r1.start()
            android.animation.AnimatorSet r0 = r0.f54993n
            r0.pause()
            return
        L10c:
            long r3 = r1.getDuration()
            float r0 = (float) r3
            float r2 = r2 * r0
            long r2 = (long) r2
            r1.setCurrentPlayTime(r2)
        L116:
            return
    }

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r2, int r3, android.view.ViewGroup.LayoutParams r4) {
            r1 = this;
            boolean r0 = r1.f54947H
            if (r0 == 0) goto La
            com.google.android.material.internal.TouchObserverFrameLayout r1 = r1.f54974y
            r1.addView(r2, r3, r4)
            return
        La:
            super.addView(r2, r3, r4)
            return
    }

    @Override // p404tf.b
    public final void b() {
            r9 = this;
            r0 = 1
            r1 = 0
            boolean r2 = r9.h()
            if (r2 != 0) goto L69
            com.google.android.material.search.SearchBar r2 = r9.f54953V
            if (r2 == 0) goto L69
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 34
            if (r2 >= r3) goto L13
            goto L69
        L13:
            com.google.android.material.search.e r9 = r9.f54948L
            com.google.android.material.search.SearchBar r2 = r9.f54994o
            tf.h r3 = r9.f54992m
            e.b r4 = r3.f76255f
            r5 = 0
            r3.f76255f = r5
            if (r4 != 0) goto L21
            goto L60
        L21:
            android.animation.AnimatorSet r2 = r3.a(r2)
            V extends android.view.View r4 = r3.f76251b
            boolean r6 = r4 instanceof com.google.android.material.internal.ClippableRoundedCornerLayout
            if (r6 == 0) goto L50
            com.google.android.material.internal.ClippableRoundedCornerLayout r4 = (com.google.android.material.internal.ClippableRoundedCornerLayout) r4
            float r6 = r4.getCornerRadius()
            int r7 = r3.b()
            float r7 = (float) r7
            r8 = 2
            float[] r8 = new float[r8]
            r8[r1] = r6
            r8[r0] = r7
            android.animation.ValueAnimator r6 = android.animation.ValueAnimator.ofFloat(r8)
            tf.g r7 = new tf.g
            r7.<init>(r4)
            r6.addUpdateListener(r7)
            android.animation.Animator[] r0 = new android.animation.Animator[r0]
            r0[r1] = r6
            r2.playTogether(r0)
        L50:
            int r0 = r3.f76254e
            long r0 = (long) r0
            r2.setDuration(r0)
            r2.start()
            r0 = 0
            r3.f76269i = r0
            r3.f76270j = r5
            r3.f76271k = r5
        L60:
            android.animation.AnimatorSet r0 = r9.f54993n
            if (r0 == 0) goto L67
            r0.reverse()
        L67:
            r9.f54993n = r5
        L69:
            return
    }

    @Override // p404tf.b
    public final void c(p089e.C4946b r8) {
            r7 = this;
            boolean r0 = r7.h()
            if (r0 != 0) goto L38
            com.google.android.material.search.SearchBar r0 = r7.f54953V
            if (r0 != 0) goto Lb
            goto L38
        Lb:
            com.google.android.material.search.e r7 = r7.f54948L
            com.google.android.material.search.SearchBar r0 = r7.f54994o
            tf.h r7 = r7.f54992m
            r7.f76255f = r8
            android.graphics.Rect r1 = new android.graphics.Rect
            V extends android.view.View r2 = r7.f76251b
            int r3 = r2.getLeft()
            int r4 = r2.getTop()
            int r5 = r2.getRight()
            int r6 = r2.getBottom()
            r1.<init>(r3, r4, r5, r6)
            r7.f76270j = r1
            if (r0 == 0) goto L34
            android.graphics.Rect r0 = p365rf.A.a(r2, r0)
            r7.f76271k = r0
        L34:
            float r8 = r8.f56989b
            r7.f76269i = r8
        L38:
            return
    }

    @Override // p404tf.b
    public final void d() {
            r5 = this;
            boolean r0 = r5.h()
            if (r0 == 0) goto L7
            goto L65
        L7:
            com.google.android.material.search.e r0 = r5.f54948L
            tf.h r1 = r0.f54992m
            e.b r2 = r1.f76255f
            r3 = 0
            r1.f76255f = r3
            int r1 = android.os.Build.VERSION.SDK_INT
            r4 = 34
            if (r1 < r4) goto L4d
            com.google.android.material.search.SearchBar r1 = r5.f54953V
            if (r1 == 0) goto L4d
            if (r2 == 0) goto L4d
            android.animation.AnimatorSet r5 = r0.j()
            long r1 = r5.getTotalDuration()
            com.google.android.material.search.SearchBar r5 = r0.f54994o
            tf.h r4 = r0.f54992m
            android.animation.AnimatorSet r5 = r4.a(r5)
            r5.setDuration(r1)
            r5.start()
            r5 = 0
            r4.f76269i = r5
            r4.f76270j = r3
            r4.f76271k = r3
            android.animation.AnimatorSet r5 = r0.f54993n
            if (r5 == 0) goto L4a
            r5 = 0
            android.animation.AnimatorSet r5 = r0.c(r5)
            r5.start()
            android.animation.AnimatorSet r5 = r0.f54993n
            r5.resume()
        L4a:
            r0.f54993n = r3
            return
        L4d:
            com.google.android.material.search.SearchView$c r1 = r5.f54968g0
            com.google.android.material.search.SearchView$c r2 = com.google.android.material.search.SearchView.c.HIDDEN
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L65
            com.google.android.material.search.SearchView$c r5 = r5.f54968g0
            com.google.android.material.search.SearchView$c r1 = com.google.android.material.search.SearchView.c.HIDING
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L62
            goto L65
        L62:
            r0.j()
        L65:
            return
    }

    public final void f() {
            r2 = this;
            Cf.h r0 = new Cf.h
            r1 = 4
            r0.<init>(r2, r1)
            android.widget.EditText r2 = r2.f54972k
            r2.post(r0)
            return
    }

    public final boolean g() {
            r1 = this;
            int r1 = r1.f54954W
            r0 = 48
            if (r1 != r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    public p404tf.h getBackHelper() {
            r0 = this;
            com.google.android.material.search.e r0 = r0.f54948L
            tf.h r0 = r0.f54992m
            return r0
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public androidx.coordinatorlayout.widget.CoordinatorLayout.c<com.google.android.material.search.SearchView> getBehavior() {
            r0 = this;
            com.google.android.material.search.SearchView$Behavior r0 = new com.google.android.material.search.SearchView$Behavior
            r0.<init>()
            return r0
    }

    public com.google.android.material.search.SearchView.c getCurrentTransitionState() {
            r0 = this;
            com.google.android.material.search.SearchView$c r0 = r0.f54968g0
            return r0
    }

    public int getDefaultNavigationIconResource() {
            r0 = this;
            r0 = 2131231964(0x7f0804dc, float:1.8080024E38)
            return r0
    }

    public android.widget.EditText getEditText() {
            r0 = this;
            android.widget.EditText r0 = r0.f54972k
            return r0
    }

    public java.lang.CharSequence getHint() {
            r0 = this;
            android.widget.EditText r0 = r0.f54972k
            java.lang.CharSequence r0 = r0.getHint()
            return r0
    }

    public android.widget.TextView getSearchPrefix() {
            r0 = this;
            android.widget.TextView r0 = r0.f54971j
            return r0
    }

    public java.lang.CharSequence getSearchPrefixText() {
            r0 = this;
            android.widget.TextView r0 = r0.f54971j
            java.lang.CharSequence r0 = r0.getText()
            return r0
    }

    @android.annotation.SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
            r0 = this;
            int r0 = r0.f54954W
            return r0
    }

    @android.annotation.SuppressLint({"KotlinPropertyAccess"})
    public android.text.Editable getText() {
            r0 = this;
            android.widget.EditText r0 = r0.f54972k
            android.text.Editable r0 = r0.getText()
            return r0
    }

    public androidx.appcompat.widget.Toolbar getToolbar() {
            r0 = this;
            com.google.android.material.appbar.MaterialToolbar r0 = r0.f54967g
            return r0
    }

    public final boolean h() {
            r2 = this;
            com.google.android.material.search.SearchView$c r0 = r2.f54968g0
            com.google.android.material.search.SearchView$c r1 = com.google.android.material.search.SearchView.c.HIDDEN
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L17
            com.google.android.material.search.SearchView$c r2 = r2.f54968g0
            com.google.android.material.search.SearchView$c r0 = com.google.android.material.search.SearchView.c.HIDING
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L15
            goto L17
        L15:
            r2 = 0
            return r2
        L17:
            r2 = 1
            return r2
    }

    public final void i() {
            r3 = this;
            boolean r0 = r3.f54960c0
            if (r0 == 0) goto L11
            R3.D r0 = new R3.D
            r1 = 3
            r0.<init>(r3, r1)
            r1 = 100
            android.widget.EditText r3 = r3.f54972k
            r3.postDelayed(r0, r1)
        L11:
            return
    }

    public final void j(com.google.android.material.search.SearchView.c r2, boolean r3) {
            r1 = this;
            com.google.android.material.search.SearchView$c r0 = r1.f54968g0
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L9
            return
        L9:
            if (r3 == 0) goto L1c
            com.google.android.material.search.SearchView$c r3 = com.google.android.material.search.SearchView.c.SHOWN
            if (r2 != r3) goto L14
            r3 = 1
            r1.setModalForAccessibility(r3)
            goto L1c
        L14:
            com.google.android.material.search.SearchView$c r3 = com.google.android.material.search.SearchView.c.HIDDEN
            if (r2 != r3) goto L1c
            r3 = 0
            r1.setModalForAccessibility(r3)
        L1c:
            r1.f54968g0 = r2
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            java.util.LinkedHashSet r0 = r1.f54952U
            r3.<init>(r0)
            java.util.Iterator r3 = r3.iterator()
        L29:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L39
            java.lang.Object r0 = r3.next()
            com.google.android.material.search.SearchView$b r0 = (com.google.android.material.search.SearchView.b) r0
            r0.a()
            goto L29
        L39:
            r1.m(r2)
            return
    }

    public final void k() {
            r7 = this;
            com.google.android.material.search.SearchView$c r0 = r7.f54968g0
            com.google.android.material.search.SearchView$c r1 = com.google.android.material.search.SearchView.c.SHOWN
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lb5
            com.google.android.material.search.SearchView$c r0 = r7.f54968g0
            com.google.android.material.search.SearchView$c r1 = com.google.android.material.search.SearchView.c.SHOWING
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L16
            goto Lb5
        L16:
            com.google.android.material.search.e r7 = r7.f54948L
            com.google.android.material.search.SearchBar r0 = r7.f54994o
            com.google.android.material.search.SearchView r2 = r7.f54981a
            com.google.android.material.internal.ClippableRoundedCornerLayout r3 = r7.f54983c
            r4 = 4
            if (r0 == 0) goto L98
            boolean r0 = r2.g()
            if (r0 == 0) goto L2a
            r2.i()
        L2a:
            r2.setTransitionState(r1)
            androidx.appcompat.widget.Toolbar r0 = r7.f54987g
            android.view.Menu r1 = r0.getMenu()
            if (r1 == 0) goto L38
            r1.clear()
        L38:
            com.google.android.material.search.SearchBar r1 = r7.f54994o
            int r1 = r1.getMenuResId()
            r5 = -1
            if (r1 == r5) goto L70
            boolean r1 = r2.f54958b0
            if (r1 == 0) goto L70
            com.google.android.material.search.SearchBar r1 = r7.f54994o
            int r1 = r1.getMenuResId()
            r0.m(r1)
            androidx.appcompat.widget.ActionMenuView r1 = p365rf.y.a(r0)
            r2 = 0
            if (r1 == 0) goto L6c
            r5 = r2
        L56:
            int r6 = r1.getChildCount()
            if (r5 >= r6) goto L6c
            android.view.View r6 = r1.getChildAt(r5)
            r6.setClickable(r2)
            r6.setFocusable(r2)
            r6.setFocusableInTouchMode(r2)
            int r5 = r5 + 1
            goto L56
        L6c:
            r0.setVisibility(r2)
            goto L75
        L70:
            r1 = 8
            r0.setVisibility(r1)
        L75:
            com.google.android.material.search.SearchBar r0 = r7.f54994o
            java.lang.CharSequence r0 = r0.getText()
            android.widget.EditText r1 = r7.f54989i
            r1.setText(r0)
            android.text.Editable r0 = r1.getText()
            int r0 = r0.length()
            r1.setSelection(r0)
            r3.setVisibility(r4)
            J4.k1 r0 = new J4.k1
            r1 = 2
            r0.<init>(r7, r1)
            r3.post(r0)
            return
        L98:
            boolean r0 = r2.g()
            if (r0 == 0) goto La9
            p1.q r0 = new p1.q
            r1 = 1
            r0.<init>(r2, r1)
            r5 = 150(0x96, double:7.4E-322)
            r2.postDelayed(r0, r5)
        La9:
            r3.setVisibility(r4)
            Gf.A r0 = new Gf.A
            r1 = 3
            r0.<init>(r7, r1)
            r3.post(r0)
        Lb5:
            return
    }

    @android.annotation.SuppressLint({"InlinedApi"})
    public final void l(android.view.ViewGroup r5, boolean r6) {
            r4 = this;
            r0 = 0
        L1:
            int r1 = r5.getChildCount()
            if (r0 >= r1) goto L54
            android.view.View r1 = r5.getChildAt(r0)
            if (r1 != r4) goto Le
            goto L51
        Le:
            com.google.android.material.internal.ClippableRoundedCornerLayout r2 = r4.f54957b
            int r2 = r2.getId()
            android.view.View r2 = r1.findViewById(r2)
            if (r2 == 0) goto L20
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r4.l(r1, r6)
            goto L51
        L20:
            if (r6 != 0) goto L3e
            java.util.HashMap r2 = r4.f54970h0
            if (r2 == 0) goto L51
            boolean r2 = r2.containsKey(r1)
            if (r2 == 0) goto L51
            java.util.HashMap r2 = r4.f54970h0
            java.lang.Object r2 = r2.get(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            r1.setImportantForAccessibility(r2)
            goto L51
        L3e:
            java.util.HashMap r2 = r4.f54970h0
            int r3 = r1.getImportantForAccessibility()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.put(r1, r3)
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            r2 = 4
            r1.setImportantForAccessibility(r2)
        L51:
            int r0 = r0 + 1
            goto L1
        L54:
            return
    }

    public final void m(com.google.android.material.search.SearchView.c r2) {
            r1 = this;
            com.google.android.material.search.SearchBar r0 = r1.f54953V
            if (r0 == 0) goto L28
            boolean r0 = r1.f54950Q
            if (r0 == 0) goto L28
            com.google.android.material.search.SearchView$c r0 = com.google.android.material.search.SearchView.c.SHOWN
            boolean r0 = r2.equals(r0)
            tf.d r1 = r1.f54949M
            if (r0 == 0) goto L17
            r2 = 0
            r1.a(r2)
            return
        L17:
            com.google.android.material.search.SearchView$c r0 = com.google.android.material.search.SearchView.c.HIDDEN
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L28
            tf.d$a r2 = r1.f76257a
            if (r2 == 0) goto L28
            android.view.View r1 = r1.f76259c
            r2.c(r1)
        L28:
            return
    }

    public final void n() {
            r3 = this;
            com.google.android.material.appbar.MaterialToolbar r0 = r3.f54967g
            android.widget.ImageButton r0 = p365rf.y.b(r0)
            if (r0 != 0) goto L9
            goto L31
        L9:
            com.google.android.material.internal.ClippableRoundedCornerLayout r3 = r3.f54957b
            int r3 = r3.getVisibility()
            if (r3 != 0) goto L13
            r3 = 1
            goto L14
        L13:
            r3 = 0
        L14:
            android.graphics.drawable.Drawable r0 = r0.getDrawable()
            android.graphics.drawable.Drawable r0 = p292o2.a.b(r0)
            boolean r1 = r0 instanceof p250m.b
            if (r1 == 0) goto L27
            r1 = r0
            m.b r1 = (p250m.b) r1
            float r2 = (float) r3
            r1.setProgress(r2)
        L27:
            boolean r1 = r0 instanceof p365rf.e
            if (r1 == 0) goto L31
            rf.e r0 = (p365rf.e) r0
            float r3 = (float) r3
            r0.a(r3)
        L31:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r0 = this;
            super.onAttachedToWindow()
            N5.b0.l(r0)
            return
    }

    @Override // android.view.View
    public final void onFinishInflate() {
            r1 = this;
            super.onFinishInflate()
            android.view.Window r0 = r1.getActivityWindow()
            if (r0 == 0) goto L11
            android.view.WindowManager$LayoutParams r0 = r0.getAttributes()
            int r0 = r0.softInputMode
            r1.f54954W = r0
        L11:
            return
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(android.os.Parcelable r2) {
            r1 = this;
            boolean r0 = r2 instanceof com.google.android.material.search.SearchView.a
            if (r0 != 0) goto L8
            super.onRestoreInstanceState(r2)
            return
        L8:
            com.google.android.material.search.SearchView$a r2 = (com.google.android.material.search.SearchView.a) r2
            android.os.Parcelable r0 = r2.f4542a
            super.onRestoreInstanceState(r0)
            java.lang.String r0 = r2.f54975c
            r1.setText(r0)
            int r2 = r2.f54976d
            if (r2 != 0) goto L1a
            r2 = 1
            goto L1b
        L1a:
            r2 = 0
        L1b:
            r1.setVisible(r2)
            return
    }

    @Override // android.view.View
    public final android.os.Parcelable onSaveInstanceState() {
            r2 = this;
            com.google.android.material.search.SearchView$a r0 = new com.google.android.material.search.SearchView$a
            android.os.Parcelable r1 = super.onSaveInstanceState()
            r0.<init>(r1)
            android.text.Editable r1 = r2.getText()
            if (r1 != 0) goto L11
            r1 = 0
            goto L15
        L11:
            java.lang.String r1 = r1.toString()
        L15:
            r0.f54975c = r1
            com.google.android.material.internal.ClippableRoundedCornerLayout r2 = r2.f54957b
            int r2 = r2.getVisibility()
            r0.f54976d = r2
            return r0
    }

    public void setAnimatedNavigationIcon(boolean r1) {
            r0 = this;
            r0.f54956a0 = r1
            return
    }

    public void setAutoShowKeyboard(boolean r1) {
            r0 = this;
            r0.f54960c0 = r1
            return
    }

    @Override // android.view.View
    public void setElevation(float r1) {
            r0 = this;
            super.setElevation(r1)
            r0.setUpBackgroundViewElevationOverlay(r1)
            return
    }

    public void setHint(int r1) {
            r0 = this;
            android.widget.EditText r0 = r0.f54972k
            r0.setHint(r1)
            return
    }

    public void setHint(java.lang.CharSequence r1) {
            r0 = this;
            android.widget.EditText r0 = r0.f54972k
            r0.setHint(r1)
            return
    }

    public void setMenuItemsAnimated(boolean r1) {
            r0 = this;
            r0.f54958b0 = r1
            return
    }

    public void setModalForAccessibility(boolean r4) {
            r3 = this;
            android.view.View r0 = r3.getRootView()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            if (r4 == 0) goto L13
            java.util.HashMap r1 = new java.util.HashMap
            int r2 = r0.getChildCount()
            r1.<init>(r2)
            r3.f54970h0 = r1
        L13:
            r3.l(r0, r4)
            if (r4 != 0) goto L1b
            r4 = 0
            r3.f54970h0 = r4
        L1b:
            return
    }

    public void setOnMenuItemClickListener(androidx.appcompat.widget.Toolbar.h r1) {
            r0 = this;
            com.google.android.material.appbar.MaterialToolbar r0 = r0.f54967g
            r0.setOnMenuItemClickListener(r1)
            return
    }

    public void setSearchPrefixText(java.lang.CharSequence r1) {
            r0 = this;
            android.widget.TextView r0 = r0.f54971j
            r0.setText(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto Le
            r1 = 8
            goto Lf
        Le:
            r1 = 0
        Lf:
            r0.setVisibility(r1)
            return
    }

    public void setStatusBarSpacerEnabled(boolean r2) {
            r1 = this;
            r0 = 1
            r1.f54966f0 = r0
            r1.setStatusBarSpacerEnabledInternal(r2)
            return
    }

    public void setText(int r1) {
            r0 = this;
            android.widget.EditText r0 = r0.f54972k
            r0.setText(r1)
            return
    }

    @android.annotation.SuppressLint({"KotlinPropertyAccess"})
    public void setText(java.lang.CharSequence r1) {
            r0 = this;
            android.widget.EditText r0 = r0.f54972k
            r0.setText(r1)
            return
    }

    public void setToolbarTouchscreenBlocksFocus(boolean r1) {
            r0 = this;
            com.google.android.material.appbar.MaterialToolbar r0 = r0.f54967g
            r0.setTouchscreenBlocksFocus(r1)
            return
    }

    public void setTransitionState(com.google.android.material.search.SearchView.c r2) {
            r1 = this;
            r0 = 1
            r1.j(r2, r0)
            return
    }

    public void setUseWindowInsetsController(boolean r1) {
            r0 = this;
            r0.f54964e0 = r1
            return
    }

    public void setVisible(boolean r6) {
            r5 = this;
            com.google.android.material.internal.ClippableRoundedCornerLayout r0 = r5.f54957b
            int r1 = r0.getVisibility()
            r2 = 1
            r3 = 0
            if (r1 != 0) goto Lc
            r1 = r2
            goto Ld
        Lc:
            r1 = r3
        Ld:
            if (r6 == 0) goto L11
            r4 = r3
            goto L13
        L11:
            r4 = 8
        L13:
            r0.setVisibility(r4)
            r5.n()
            if (r6 == 0) goto L1e
            com.google.android.material.search.SearchView$c r0 = com.google.android.material.search.SearchView.c.SHOWN
            goto L20
        L1e:
            com.google.android.material.search.SearchView$c r0 = com.google.android.material.search.SearchView.c.HIDDEN
        L20:
            if (r1 == r6) goto L23
            goto L24
        L23:
            r2 = r3
        L24:
            r5.j(r0, r2)
            return
    }

    public void setupWithSearchBar(com.google.android.material.search.SearchBar r4) {
            r3 = this;
            r3.f54953V = r4
            com.google.android.material.search.e r0 = r3.f54948L
            r0.f54994o = r4
            if (r4 == 0) goto L25
            Wa.c r0 = new Wa.c
            r1 = 2
            r0.<init>(r3, r1)
            r4.setOnClickListener(r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L25
            com.apple.android.music.search.fragments.viewpager.g r0 = new com.apple.android.music.search.fragments.viewpager.g     // Catch: java.lang.LinkageError -> L25
            r1 = 2
            r0.<init>(r3, r1)     // Catch: java.lang.LinkageError -> L25
            p233l0.C5273c0.a(r4, r0)     // Catch: java.lang.LinkageError -> L25
            android.widget.EditText r4 = r3.f54972k     // Catch: java.lang.LinkageError -> L25
            p233l0.C5275d0.b(r4)     // Catch: java.lang.LinkageError -> L25
        L25:
            com.google.android.material.appbar.MaterialToolbar r4 = r3.f54967g
            if (r4 != 0) goto L2a
            goto L71
        L2a:
            android.graphics.drawable.Drawable r0 = r4.getNavigationIcon()
            android.graphics.drawable.Drawable r0 = p292o2.a.b(r0)
            boolean r0 = r0 instanceof p250m.b
            if (r0 == 0) goto L37
            goto L71
        L37:
            int r0 = r3.getDefaultNavigationIconResource()
            com.google.android.material.search.SearchBar r1 = r3.f54953V
            if (r1 != 0) goto L43
            r4.setNavigationIcon(r0)
            goto L71
        L43:
            android.content.Context r1 = r3.getContext()
            android.graphics.drawable.Drawable r0 = Bj.a.f(r1, r0)
            android.graphics.drawable.Drawable r0 = r0.mutate()
            java.lang.Integer r1 = r4.getNavigationIconTint()
            if (r1 == 0) goto L60
            java.lang.Integer r1 = r4.getNavigationIconTint()
            int r1 = r1.intValue()
            r0.setTint(r1)
        L60:
            rf.e r1 = new rf.e
            com.google.android.material.search.SearchBar r2 = r3.f54953V
            android.graphics.drawable.Drawable r2 = r2.getNavigationIcon()
            r1.<init>(r2, r0)
            r4.setNavigationIcon(r1)
            r3.n()
        L71:
            float r4 = r3.getOverlayElevation()
            r3.setUpBackgroundViewElevationOverlay(r4)
            com.google.android.material.search.SearchView$c r4 = r3.getCurrentTransitionState()
            r3.m(r4)
            return
    }
}
