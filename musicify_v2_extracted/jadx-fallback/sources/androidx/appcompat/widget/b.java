package androidx.appcompat.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b extends android.widget.HorizontalScrollView implements android.widget.AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Re.T1 f29812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.appcompat.widget.LinearLayoutCompat f29813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p330q.C5744x f29814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f29815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29818g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f29819h;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.widget.BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.b f29820a;

        public a(androidx.appcompat.widget.b r1) {
                r0 = this;
                r0.f29820a = r1
                r0.<init>()
                return
        }

        @Override // android.widget.Adapter
        public final int getCount() {
                r0 = this;
                androidx.appcompat.widget.b r0 = r0.f29820a
                androidx.appcompat.widget.LinearLayoutCompat r0 = r0.f29813b
                int r0 = r0.getChildCount()
                return r0
        }

        @Override // android.widget.Adapter
        public final java.lang.Object getItem(int r1) {
                r0 = this;
                androidx.appcompat.widget.b r0 = r0.f29820a
                androidx.appcompat.widget.LinearLayoutCompat r0 = r0.f29813b
                android.view.View r0 = r0.getChildAt(r1)
                androidx.appcompat.widget.b$b r0 = (androidx.appcompat.widget.b.C0346b) r0
                k.a$c r0 = r0.f29821a
                return r0
        }

        @Override // android.widget.Adapter
        public final long getItemId(int r1) {
                r0 = this;
                long r0 = (long) r1
                return r0
        }

        @Override // android.widget.Adapter
        public final android.view.View getView(int r1, android.view.View r2, android.view.ViewGroup r3) {
                r0 = this;
                if (r2 != 0) goto L23
                java.lang.Object r1 = r0.getItem(r1)
                k.a$c r1 = (k.a.c) r1
                androidx.appcompat.widget.b r0 = r0.f29820a
                androidx.appcompat.widget.b$b r2 = new androidx.appcompat.widget.b$b
                android.content.Context r3 = r0.getContext()
                r2.<init>(r0, r3, r1)
                r1 = 0
                r2.setBackgroundDrawable(r1)
                android.widget.AbsListView$LayoutParams r1 = new android.widget.AbsListView$LayoutParams
                r3 = -1
                int r0 = r0.f29818g
                r1.<init>(r3, r0)
                r2.setLayoutParams(r1)
                return r2
            L23:
                r3 = r2
                androidx.appcompat.widget.b$b r3 = (androidx.appcompat.widget.b.C0346b) r3
                java.lang.Object r0 = r0.getItem(r1)
                k.a$c r0 = (k.a.c) r0
                r3.f29821a = r0
                r3.a()
                return r2
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0346b extends android.widget.LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public k.a.c f29821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p330q.A f29822b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p330q.C5736o f29823c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public android.view.View f29824d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.b f29825e;

        public C0346b(androidx.appcompat.widget.b r3, android.content.Context r4, k.a.c r5) {
                r2 = this;
                r2.f29825e = r3
                r3 = 0
                r0 = 2130968588(0x7f04000c, float:1.7545834E38)
                r2.<init>(r4, r3, r0)
                r1 = 16842964(0x10100d4, float:2.3694152E-38)
                int[] r1 = new int[]{r1}
                r2.f29821a = r5
                q.X r3 = p330q.X.f(r4, r3, r1, r0)
                android.content.res.TypedArray r4 = r3.f68786b
                r5 = 0
                boolean r4 = r4.hasValue(r5)
                if (r4 == 0) goto L26
                android.graphics.drawable.Drawable r4 = r3.b(r5)
                r2.setBackgroundDrawable(r4)
            L26:
                r3.g()
                r3 = 8388627(0x800013, float:1.175497E-38)
                r2.setGravity(r3)
                r2.a()
                return
        }

        public final void a() {
                r10 = this;
                k.a$c r0 = r10.f29821a
                android.view.View r1 = r0.b()
                r2 = 8
                r3 = 0
                if (r1 == 0) goto L31
                android.view.ViewParent r0 = r1.getParent()
                if (r0 == r10) goto L1b
                if (r0 == 0) goto L18
                android.view.ViewGroup r0 = (android.view.ViewGroup) r0
                r0.removeView(r1)
            L18:
                r10.addView(r1)
            L1b:
                r10.f29824d = r1
                q.A r0 = r10.f29822b
                if (r0 == 0) goto L24
                r0.setVisibility(r2)
            L24:
                q.o r0 = r10.f29823c
                if (r0 == 0) goto L30
                r0.setVisibility(r2)
                q.o r10 = r10.f29823c
                r10.setImageDrawable(r3)
            L30:
                return
            L31:
                android.view.View r1 = r10.f29824d
                if (r1 == 0) goto L3a
                r10.removeView(r1)
                r10.f29824d = r3
            L3a:
                android.graphics.drawable.Drawable r1 = r0.c()
                java.lang.CharSequence r4 = r0.d()
                r5 = 16
                r6 = 0
                r7 = -2
                if (r1 == 0) goto L6f
                q.o r8 = r10.f29823c
                if (r8 != 0) goto L64
                q.o r8 = new q.o
                android.content.Context r9 = r10.getContext()
                r8.<init>(r9)
                android.widget.LinearLayout$LayoutParams r9 = new android.widget.LinearLayout$LayoutParams
                r9.<init>(r7, r7)
                r9.gravity = r5
                r8.setLayoutParams(r9)
                r10.addView(r8, r6)
                r10.f29823c = r8
            L64:
                q.o r8 = r10.f29823c
                r8.setImageDrawable(r1)
                q.o r1 = r10.f29823c
                r1.setVisibility(r6)
                goto L7b
            L6f:
                q.o r1 = r10.f29823c
                if (r1 == 0) goto L7b
                r1.setVisibility(r2)
                q.o r1 = r10.f29823c
                r1.setImageDrawable(r3)
            L7b:
                boolean r1 = android.text.TextUtils.isEmpty(r4)
                if (r1 != 0) goto Lb0
                q.A r2 = r10.f29822b
                if (r2 != 0) goto La5
                q.A r2 = new q.A
                android.content.Context r8 = r10.getContext()
                r9 = 2130968589(0x7f04000d, float:1.7545836E38)
                r2.<init>(r8, r3, r9)
                android.text.TextUtils$TruncateAt r8 = android.text.TextUtils.TruncateAt.END
                r2.setEllipsize(r8)
                android.widget.LinearLayout$LayoutParams r8 = new android.widget.LinearLayout$LayoutParams
                r8.<init>(r7, r7)
                r8.gravity = r5
                r2.setLayoutParams(r8)
                r10.addView(r2)
                r10.f29822b = r2
            La5:
                q.A r2 = r10.f29822b
                r2.setText(r4)
                q.A r2 = r10.f29822b
                r2.setVisibility(r6)
                goto Lbc
            Lb0:
                q.A r4 = r10.f29822b
                if (r4 == 0) goto Lbc
                r4.setVisibility(r2)
                q.A r2 = r10.f29822b
                r2.setText(r3)
            Lbc:
                q.o r2 = r10.f29823c
                if (r2 == 0) goto Lc7
                java.lang.CharSequence r4 = r0.a()
                r2.setContentDescription(r4)
            Lc7:
                if (r1 != 0) goto Lca
                goto Lce
            Lca:
                java.lang.CharSequence r3 = r0.a()
            Lce:
                p330q.b0.a(r10, r3)
                return
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityEvent(android.view.accessibility.AccessibilityEvent r1) {
                r0 = this;
                super.onInitializeAccessibilityEvent(r1)
                java.lang.String r0 = "androidx.appcompat.app.ActionBar$Tab"
                r1.setClassName(r0)
                return
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r1) {
                r0 = this;
                super.onInitializeAccessibilityNodeInfo(r1)
                java.lang.String r0 = "androidx.appcompat.app.ActionBar$Tab"
                r1.setClassName(r0)
                return
        }

        @Override // android.widget.LinearLayout, android.view.View
        public final void onMeasure(int r2, int r3) {
                r1 = this;
                super.onMeasure(r2, r3)
                androidx.appcompat.widget.b r2 = r1.f29825e
                int r0 = r2.f29816e
                if (r0 <= 0) goto L1a
                int r0 = r1.getMeasuredWidth()
                int r2 = r2.f29816e
                if (r0 <= r2) goto L1a
                r0 = 1073741824(0x40000000, float:2.0)
                int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
                super.onMeasure(r2, r3)
            L1a:
                return
        }

        @Override // android.view.View
        public final void setSelected(boolean r2) {
                r1 = this;
                boolean r0 = r1.isSelected()
                if (r0 == r2) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = 0
            L9:
                super.setSelected(r2)
                if (r0 == 0) goto L14
                if (r2 == 0) goto L14
                r2 = 4
                r1.sendAccessibilityEvent(r2)
            L14:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f29826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.b f29827b;

        public c(androidx.appcompat.widget.b r1) {
                r0 = this;
                r0.f29827b = r1
                r0.<init>()
                r1 = 0
                r0.f29826a = r1
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                r1 = 1
                r0.f29826a = r1
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1) {
                r0 = this;
                boolean r1 = r0.f29826a
                if (r1 == 0) goto L5
                return
            L5:
                androidx.appcompat.widget.b r0 = r0.f29827b
                r1 = 0
                r0.setVisibility(r1)
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r2) {
                r1 = this;
                androidx.appcompat.widget.b r2 = r1.f29827b
                r0 = 0
                r2.setVisibility(r0)
                r1.f29826a = r0
                return
        }
    }

    static {
            android.view.animation.DecelerateInterpolator r0 = new android.view.animation.DecelerateInterpolator
            r0.<init>()
            return
    }

    public b(android.content.Context r4) {
            r3 = this;
            r3.<init>(r4)
            androidx.appcompat.widget.b$c r0 = new androidx.appcompat.widget.b$c
            r0.<init>(r3)
            r0 = 0
            r3.setHorizontalScrollBarEnabled(r0)
            o.a r4 = p289o.a.a(r4)
            int r0 = r4.c()
            r3.setContentHeight(r0)
            android.content.Context r4 = r4.f66242a
            android.content.res.Resources r4 = r4.getResources()
            r0 = 2131165194(0x7f07000a, float:1.7944598E38)
            int r4 = r4.getDimensionPixelSize(r0)
            r3.f29817f = r4
            androidx.appcompat.widget.LinearLayoutCompat r4 = new androidx.appcompat.widget.LinearLayoutCompat
            android.content.Context r0 = r3.getContext()
            r1 = 0
            r2 = 2130968587(0x7f04000b, float:1.7545832E38)
            r4.<init>(r0, r1, r2)
            r0 = 1
            r4.setMeasureWithLargestChildEnabled(r0)
            r0 = 17
            r4.setGravity(r0)
            androidx.appcompat.widget.LinearLayoutCompat$a r0 = new androidx.appcompat.widget.LinearLayoutCompat$a
            r1 = -2
            r2 = -1
            r0.<init>(r1, r2)
            r4.setLayoutParams(r0)
            r3.f29813b = r4
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r0.<init>(r1, r2)
            r3.addView(r4, r0)
            return
    }

    public final void a() {
            r4 = this;
            q.x r0 = r4.f29814c
            if (r0 == 0) goto Lc
            android.view.ViewParent r0 = r0.getParent()
            if (r0 != r4) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            if (r0 != 0) goto L10
            return
        L10:
            q.x r0 = r4.f29814c
            r4.removeView(r0)
            androidx.appcompat.widget.LinearLayoutCompat r0 = r4.f29813b
            android.view.ViewGroup$LayoutParams r1 = new android.view.ViewGroup$LayoutParams
            r2 = -2
            r3 = -1
            r1.<init>(r2, r3)
            r4.addView(r0, r1)
            q.x r0 = r4.f29814c
            int r0 = r0.getSelectedItemPosition()
            r4.setTabSelected(r0)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r1 = this;
            super.onAttachedToWindow()
            Re.T1 r0 = r1.f29812a
            if (r0 == 0) goto La
            r1.post(r0)
        La:
            return
    }

    @Override // android.view.View
    public final void onConfigurationChanged(android.content.res.Configuration r2) {
            r1 = this;
            super.onConfigurationChanged(r2)
            android.content.Context r2 = r1.getContext()
            o.a r2 = p289o.a.a(r2)
            int r0 = r2.c()
            r1.setContentHeight(r0)
            android.content.Context r2 = r2.f66242a
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2131165194(0x7f07000a, float:1.7944598E38)
            int r2 = r2.getDimensionPixelSize(r0)
            r1.f29817f = r2
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r1 = this;
            super.onDetachedFromWindow()
            Re.T1 r0 = r1.f29812a
            if (r0 == 0) goto La
            r1.removeCallbacks(r0)
        La:
            return
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(android.widget.AdapterView<?> r1, android.view.View r2, int r3, long r4) {
            r0 = this;
            androidx.appcompat.widget.b$b r2 = (androidx.appcompat.widget.b.C0346b) r2
            k.a$c r0 = r2.f29821a
            r0.e()
            return
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r9, int r10) {
            r8 = this;
            int r10 = android.view.View.MeasureSpec.getMode(r9)
            r0 = 0
            r1 = 1
            r2 = 1073741824(0x40000000, float:2.0)
            if (r10 != r2) goto Lc
            r3 = r1
            goto Ld
        Lc:
            r3 = r0
        Ld:
            r8.setFillViewport(r3)
            androidx.appcompat.widget.LinearLayoutCompat r4 = r8.f29813b
            int r5 = r4.getChildCount()
            r6 = -1
            if (r5 <= r1) goto L41
            if (r10 == r2) goto L1f
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r10 != r1) goto L41
        L1f:
            r10 = 2
            if (r5 <= r10) goto L2f
            int r10 = android.view.View.MeasureSpec.getSize(r9)
            float r10 = (float) r10
            r1 = 1053609165(0x3ecccccd, float:0.4)
            float r10 = r10 * r1
            int r10 = (int) r10
            r8.f29816e = r10
            goto L36
        L2f:
            int r1 = android.view.View.MeasureSpec.getSize(r9)
            int r1 = r1 / r10
            r8.f29816e = r1
        L36:
            int r10 = r8.f29816e
            int r1 = r8.f29817f
            int r10 = java.lang.Math.min(r10, r1)
            r8.f29816e = r10
            goto L43
        L41:
            r8.f29816e = r6
        L43:
            int r10 = r8.f29818g
            int r10 = android.view.View.MeasureSpec.makeMeasureSpec(r10, r2)
            if (r3 != 0) goto Lba
            boolean r1 = r8.f29815d
            if (r1 == 0) goto Lba
            r4.measure(r0, r10)
            int r0 = r4.getMeasuredWidth()
            int r1 = android.view.View.MeasureSpec.getSize(r9)
            if (r0 <= r1) goto Lb6
            q.x r0 = r8.f29814c
            if (r0 == 0) goto L67
            android.view.ViewParent r0 = r0.getParent()
            if (r0 != r8) goto L67
            goto Lbd
        L67:
            q.x r0 = r8.f29814c
            r1 = -2
            r2 = 0
            if (r0 != 0) goto L86
            q.x r0 = new q.x
            android.content.Context r5 = r8.getContext()
            r7 = 2130968593(0x7f040011, float:1.7545844E38)
            r0.<init>(r5, r2, r7)
            androidx.appcompat.widget.LinearLayoutCompat$a r5 = new androidx.appcompat.widget.LinearLayoutCompat$a
            r5.<init>(r1, r6)
            r0.setLayoutParams(r5)
            r0.setOnItemSelectedListener(r8)
            r8.f29814c = r0
        L86:
            r8.removeView(r4)
            q.x r0 = r8.f29814c
            android.view.ViewGroup$LayoutParams r4 = new android.view.ViewGroup$LayoutParams
            r4.<init>(r1, r6)
            r8.addView(r0, r4)
            q.x r0 = r8.f29814c
            android.widget.SpinnerAdapter r0 = r0.getAdapter()
            if (r0 != 0) goto La5
            q.x r0 = r8.f29814c
            androidx.appcompat.widget.b$a r1 = new androidx.appcompat.widget.b$a
            r1.<init>(r8)
            r0.setAdapter(r1)
        La5:
            Re.T1 r0 = r8.f29812a
            if (r0 == 0) goto Lae
            r8.removeCallbacks(r0)
            r8.f29812a = r2
        Lae:
            q.x r0 = r8.f29814c
            int r1 = r8.f29819h
            r0.setSelection(r1)
            goto Lbd
        Lb6:
            r8.a()
            goto Lbd
        Lba:
            r8.a()
        Lbd:
            int r0 = r8.getMeasuredWidth()
            super.onMeasure(r9, r10)
            int r9 = r8.getMeasuredWidth()
            if (r3 == 0) goto Ld1
            if (r0 == r9) goto Ld1
            int r9 = r8.f29819h
            r8.setTabSelected(r9)
        Ld1:
            return
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(android.widget.AdapterView<?> r1) {
            r0 = this;
            return
    }

    public void setAllowCollapse(boolean r1) {
            r0 = this;
            r0.f29815d = r1
            return
    }

    public void setContentHeight(int r1) {
            r0 = this;
            r0.f29818g = r1
            r0.requestLayout()
            return
    }

    public void setTabSelected(int r8) {
            r7 = this;
            r7.f29819h = r8
            androidx.appcompat.widget.LinearLayoutCompat r0 = r7.f29813b
            int r1 = r0.getChildCount()
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r1) goto L33
            android.view.View r4 = r0.getChildAt(r3)
            if (r3 != r8) goto L14
            r5 = 1
            goto L15
        L14:
            r5 = r2
        L15:
            r4.setSelected(r5)
            if (r5 == 0) goto L30
            android.view.View r4 = r0.getChildAt(r8)
            Re.T1 r5 = r7.f29812a
            if (r5 == 0) goto L25
            r7.removeCallbacks(r5)
        L25:
            Re.T1 r5 = new Re.T1
            r6 = 2
            r5.<init>(r7, r6, r4)
            r7.f29812a = r5
            r7.post(r5)
        L30:
            int r3 = r3 + 1
            goto La
        L33:
            q.x r7 = r7.f29814c
            if (r7 == 0) goto L3c
            if (r8 < 0) goto L3c
            r7.setSelection(r8)
        L3c:
            return
    }
}
