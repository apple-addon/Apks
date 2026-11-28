package com.google.android.material.bottomappbar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BottomAppBar extends androidx.appcompat.widget.Toolbar implements androidx.coordinatorlayout.widget.CoordinatorLayout.b {

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public static final /* synthetic */ int f54330W0 = 0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final Bf.g f54331A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public android.animation.AnimatorSet f54332B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public android.animation.AnimatorSet f54333C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public int f54334D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public int f54335E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public int f54336F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public final int f54337G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public int f54338H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public int f54339I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public final boolean f54340J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public boolean f54341K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public final boolean f54342L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public final boolean f54343M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public final boolean f54344N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public boolean f54345O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public boolean f54346P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public com.google.android.material.bottomappbar.BottomAppBar.Behavior f54347Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public int f54348R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public int f54349S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public int f54350T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public final com.google.android.material.bottomappbar.BottomAppBar.a f54351U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public final com.google.android.material.bottomappbar.BottomAppBar.b f54352V0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public java.lang.Integer f54353z0;

    /* JADX INFO: compiled from: MusicApp */
    public static class Behavior extends com.google.android.material.behavior.HideBottomViewOnScrollBehavior<com.google.android.material.bottomappbar.BottomAppBar> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final android.graphics.Rect f54354k;
        public java.lang.ref.WeakReference<com.google.android.material.bottomappbar.BottomAppBar> l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f54355x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final com.google.android.material.bottomappbar.BottomAppBar.Behavior.a f54356y;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.view.View.OnLayoutChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.google.android.material.bottomappbar.BottomAppBar.Behavior f54357a;

            public a(com.google.android.material.bottomappbar.BottomAppBar.Behavior r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f54357a = r1
                    return
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                    r0 = this;
                    com.google.android.material.bottomappbar.BottomAppBar$Behavior r2 = r0.f54357a
                    java.lang.ref.WeakReference<com.google.android.material.bottomappbar.BottomAppBar> r3 = r2.l
                    java.lang.Object r3 = r3.get()
                    com.google.android.material.bottomappbar.BottomAppBar r3 = (com.google.android.material.bottomappbar.BottomAppBar) r3
                    if (r3 == 0) goto L9a
                    boolean r4 = r1 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton
                    if (r4 != 0) goto L16
                    boolean r4 = r1 instanceof com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
                    if (r4 != 0) goto L16
                    goto L9a
                L16:
                    int r0 = r1.getHeight()
                    boolean r4 = r1 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton
                    if (r4 == 0) goto L4c
                    r0 = r1
                    com.google.android.material.floatingactionbutton.FloatingActionButton r0 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r0
                    int r4 = r0.getMeasuredWidth()
                    int r5 = r0.getMeasuredHeight()
                    r6 = 0
                    android.graphics.Rect r7 = r2.f54354k
                    r7.set(r6, r6, r4, r5)
                    r0.k(r7)
                    int r4 = r7.height()
                    r3.K(r4)
                    Bf.j r0 = r0.getShapeAppearanceModel()
                    Bf.c r0 = r0.f1352e
                    android.graphics.RectF r5 = new android.graphics.RectF
                    r5.<init>(r7)
                    float r0 = r0.a(r5)
                    r3.setFabCornerSize(r0)
                    r0 = r4
                L4c:
                    android.view.ViewGroup$LayoutParams r4 = r1.getLayoutParams()
                    androidx.coordinatorlayout.widget.CoordinatorLayout$f r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r4
                    int r2 = r2.f54355x
                    if (r2 != 0) goto L94
                    int r2 = r3.f54336F0
                    r5 = 1
                    if (r2 != r5) goto L75
                    int r2 = r1.getMeasuredHeight()
                    int r2 = r2 - r0
                    int r2 = r2 / 2
                    android.content.res.Resources r0 = r3.getResources()
                    r5 = 2131166249(0x7f070429, float:1.7946738E38)
                    int r0 = r0.getDimensionPixelOffset(r5)
                    int r0 = r0 - r2
                    int r2 = com.google.android.material.bottomappbar.BottomAppBar.y(r3)
                    int r2 = r2 + r0
                    r4.bottomMargin = r2
                L75:
                    int r0 = com.google.android.material.bottomappbar.BottomAppBar.A(r3)
                    r4.leftMargin = r0
                    int r0 = com.google.android.material.bottomappbar.BottomAppBar.B(r3)
                    r4.rightMargin = r0
                    boolean r0 = p365rf.A.d(r1)
                    int r1 = r3.f54337G0
                    if (r0 == 0) goto L8f
                    int r0 = r4.leftMargin
                    int r0 = r0 + r1
                    r4.leftMargin = r0
                    goto L94
                L8f:
                    int r0 = r4.rightMargin
                    int r0 = r0 + r1
                    r4.rightMargin = r0
                L94:
                    int r0 = com.google.android.material.bottomappbar.BottomAppBar.f54330W0
                    r3.J()
                    return
                L9a:
                    r1.removeOnLayoutChangeListener(r0)
                    return
            }
        }

        public Behavior() {
                r1 = this;
                r1.<init>()
                com.google.android.material.bottomappbar.BottomAppBar$Behavior$a r0 = new com.google.android.material.bottomappbar.BottomAppBar$Behavior$a
                r0.<init>(r1)
                r1.f54356y = r0
                android.graphics.Rect r0 = new android.graphics.Rect
                r0.<init>()
                r1.f54354k = r0
                return
        }

        public Behavior(android.content.Context r1, android.util.AttributeSet r2) {
                r0 = this;
                r0.<init>(r1, r2)
                com.google.android.material.bottomappbar.BottomAppBar$Behavior$a r1 = new com.google.android.material.bottomappbar.BottomAppBar$Behavior$a
                r1.<init>(r0)
                r0.f54356y = r1
                android.graphics.Rect r1 = new android.graphics.Rect
                r1.<init>()
                r0.f54354k = r1
                return
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean m(androidx.coordinatorlayout.widget.CoordinatorLayout r5, android.view.View r6, int r7) {
                r4 = this;
                r0 = 0
                com.google.android.material.bottomappbar.BottomAppBar r6 = (com.google.android.material.bottomappbar.BottomAppBar) r6
                java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
                r1.<init>(r6)
                r4.l = r1
                int r1 = com.google.android.material.bottomappbar.BottomAppBar.f54330W0
                android.view.View r1 = r6.D()
                if (r1 == 0) goto L6f
                java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
                boolean r2 = r1.isLaidOut()
                if (r2 != 0) goto L6f
                com.google.android.material.bottomappbar.BottomAppBar.M(r6, r1)
                android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r2 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r2
                int r2 = r2.bottomMargin
                r4.f54355x = r2
                boolean r2 = r1 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton
                if (r2 == 0) goto L67
                r2 = r1
                com.google.android.material.floatingactionbutton.FloatingActionButton r2 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r2
                int r3 = r6.f54336F0
                if (r3 != 0) goto L3d
                boolean r3 = r6.f54340J0
                if (r3 == 0) goto L3d
                r3 = 0
                x2.E.d.k(r2, r3)
                r2.setCompatElevation(r3)
            L3d:
                Xe.h r3 = r2.getShowMotionSpec()
                if (r3 != 0) goto L49
                r3 = 2130837535(0x7f02001f, float:1.7280027E38)
                r2.setShowMotionSpecResource(r3)
            L49:
                Xe.h r3 = r2.getHideMotionSpec()
                if (r3 != 0) goto L55
                r3 = 2130837534(0x7f02001e, float:1.7280025E38)
                r2.setHideMotionSpecResource(r3)
            L55:
                com.google.android.material.bottomappbar.BottomAppBar$a r3 = r6.f54351U0
                r2.d(r3)
                bf.d r3 = new bf.d
                r3.<init>(r6, r0)
                r2.e(r3)
                com.google.android.material.bottomappbar.BottomAppBar$b r3 = r6.f54352V0
                r2.f(r3)
            L67:
                com.google.android.material.bottomappbar.BottomAppBar$Behavior$a r2 = r4.f54356y
                r1.addOnLayoutChangeListener(r2)
                r6.J()
            L6f:
                r5.q(r6, r7)
                super.m(r5, r6, r7)
                return r0
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean u(androidx.coordinatorlayout.widget.CoordinatorLayout r2, android.view.View r3, android.view.View r4, android.view.View r5, int r6, int r7) {
                r1 = this;
                com.google.android.material.bottomappbar.BottomAppBar r3 = (com.google.android.material.bottomappbar.BottomAppBar) r3
                boolean r0 = r3.getHideOnScroll()
                if (r0 == 0) goto L10
                boolean r1 = super.u(r2, r3, r4, r5, r6, r7)
                if (r1 == 0) goto L10
                r1 = 1
                return r1
            L10:
                r1 = 0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.bottomappbar.BottomAppBar f54358a;

        public a(com.google.android.material.bottomappbar.BottomAppBar r1) {
                r0 = this;
                r0.f54358a = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r2) {
                r1 = this;
                com.google.android.material.bottomappbar.BottomAppBar r1 = r1.f54358a
                boolean r2 = r1.f54345O0
                if (r2 != 0) goto Ld
                int r2 = r1.f54334D0
                boolean r0 = r1.f54346P0
                r1.H(r2, r0)
            Ld:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.bottomappbar.BottomAppBar f54359a;

        public b(com.google.android.material.bottomappbar.BottomAppBar r1) {
                r0 = this;
                r0.<init>()
                r0.f54359a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements rf.A.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.bottomappbar.BottomAppBar f54360a;

        public c(com.google.android.material.bottomappbar.BottomAppBar r1) {
                r0 = this;
                r0.<init>()
                r0.f54360a = r1
                return
        }

        @Override // rf.A.b
        public final p468x2.V b(android.view.View r4, p468x2.V r5, rf.A.c r6) {
                r3 = this;
                com.google.android.material.bottomappbar.BottomAppBar r3 = r3.f54360a
                boolean r4 = r3.f54342L0
                if (r4 == 0) goto Lc
                int r4 = r5.a()
                r3.f54348R0 = r4
            Lc:
                boolean r4 = r3.f54343M0
                r6 = 1
                r0 = 0
                if (r4 == 0) goto L24
                int r4 = r3.f54350T0
                int r1 = r5.b()
                if (r4 == r1) goto L1c
                r4 = r6
                goto L1d
            L1c:
                r4 = r0
            L1d:
                int r1 = r5.b()
                r3.f54350T0 = r1
                goto L25
            L24:
                r4 = r0
            L25:
                boolean r1 = r3.f54344N0
                if (r1 == 0) goto L3a
                int r1 = r3.f54349S0
                int r2 = r5.c()
                if (r1 == r2) goto L32
                goto L33
            L32:
                r6 = r0
            L33:
                int r0 = r5.c()
                r3.f54349S0 = r0
                r0 = r6
            L3a:
                if (r4 != 0) goto L40
                if (r0 == 0) goto L3f
                goto L40
            L3f:
                return r5
            L40:
                android.animation.AnimatorSet r4 = r3.f54333C0
                if (r4 == 0) goto L47
                r4.cancel()
            L47:
                android.animation.AnimatorSet r4 = r3.f54332B0
                if (r4 == 0) goto L4e
                r4.cancel()
            L4e:
                r3.J()
                r3.I()
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.bottomappbar.BottomAppBar f54361a;

        public d(com.google.android.material.bottomappbar.BottomAppBar r1) {
                r0 = this;
                r0.f54361a = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1) {
                r0 = this;
                int r1 = com.google.android.material.bottomappbar.BottomAppBar.f54330W0
                com.google.android.material.bottomappbar.BottomAppBar r0 = r0.f54361a
                r0.getClass()
                r1 = 0
                r0.f54345O0 = r1
                r1 = 0
                r0.f54333C0 = r1
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r1) {
                r0 = this;
                int r1 = com.google.android.material.bottomappbar.BottomAppBar.f54330W0
                com.google.android.material.bottomappbar.BottomAppBar r0 = r0.f54361a
                r0.getClass()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.ActionMenuView f54362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f54363b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f54364c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.bottomappbar.BottomAppBar f54365d;

        public e(com.google.android.material.bottomappbar.BottomAppBar r1, androidx.appcompat.widget.ActionMenuView r2, int r3, boolean r4) {
                r0 = this;
                r0.<init>()
                r0.f54365d = r1
                r0.f54362a = r2
                r0.f54363b = r3
                r0.f54364c = r4
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r3 = this;
                int r0 = r3.f54363b
                boolean r1 = r3.f54364c
                com.google.android.material.bottomappbar.BottomAppBar r2 = r3.f54365d
                androidx.appcompat.widget.ActionMenuView r3 = r3.f54362a
                int r0 = r2.E(r3, r0, r1)
                float r0 = (float) r0
                r3.setTranslationX(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends G2.a {
        public static final android.os.Parcelable.Creator<com.google.android.material.bottomappbar.BottomAppBar.f> CREATOR = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f54366c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f54367d;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.ClassLoaderCreator<com.google.android.material.bottomappbar.BottomAppBar.f> {
            @Override // android.os.Parcelable.Creator
            public final java.lang.Object createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    com.google.android.material.bottomappbar.BottomAppBar$f r1 = new com.google.android.material.bottomappbar.BottomAppBar$f
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final com.google.android.material.bottomappbar.BottomAppBar.f createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                    r0 = this;
                    com.google.android.material.bottomappbar.BottomAppBar$f r0 = new com.google.android.material.bottomappbar.BottomAppBar$f
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final java.lang.Object[] newArray(int r1) {
                    r0 = this;
                    com.google.android.material.bottomappbar.BottomAppBar$f[] r0 = new com.google.android.material.bottomappbar.BottomAppBar.f[r1]
                    return r0
            }
        }

        static {
                com.google.android.material.bottomappbar.BottomAppBar$f$a r0 = new com.google.android.material.bottomappbar.BottomAppBar$f$a
                r0.<init>()
                com.google.android.material.bottomappbar.BottomAppBar.f.CREATOR = r0
                return
        }

        public f(android.os.Parcel r1, java.lang.ClassLoader r2) {
                r0 = this;
                r0.<init>(r1, r2)
                int r2 = r1.readInt()
                r0.f54366c = r2
                int r1 = r1.readInt()
                if (r1 == 0) goto L11
                r1 = 1
                goto L12
            L11:
                r1 = 0
            L12:
                r0.f54367d = r1
                return
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                int r2 = r0.f54366c
                r1.writeInt(r2)
                boolean r0 = r0.f54367d
                r1.writeInt(r0)
                return
        }
    }

    public BottomAppBar(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public BottomAppBar(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130968725(0x7f040095, float:1.7546112E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public BottomAppBar(android.content.Context r20, android.util.AttributeSet r21, int r22) {
            r19 = this;
            r0 = r19
            r2 = r21
            r4 = r22
            r7 = 2132084113(0x7f150591, float:1.9808387E38)
            r1 = r20
            android.content.Context r1 = If.a.a(r1, r2, r4, r7)
            r0.<init>(r1, r2, r4)
            Bf.g r8 = new Bf.g
            r8.<init>()
            r0.f54331A0 = r8
            r9 = 0
            r0.f54345O0 = r9
            r10 = 1
            r0.f54346P0 = r10
            com.google.android.material.bottomappbar.BottomAppBar$a r1 = new com.google.android.material.bottomappbar.BottomAppBar$a
            r1.<init>(r0)
            r0.f54351U0 = r1
            com.google.android.material.bottomappbar.BottomAppBar$b r1 = new com.google.android.material.bottomappbar.BottomAppBar$b
            r1.<init>(r0)
            r0.f54352V0 = r1
            android.content.Context r1 = r0.getContext()
            int[] r3 = We.a.f25036e
            r5 = 2132084113(0x7f150591, float:1.9808387E38)
            int[] r6 = new int[r9]
            android.content.res.TypedArray r3 = p365rf.x.d(r1, r2, r3, r4, r5, r6)
            android.content.res.ColorStateList r5 = p480xf.c.a(r1, r3, r10)
            r6 = 12
            boolean r11 = r3.hasValue(r6)
            r12 = -1
            if (r11 == 0) goto L50
            int r6 = r3.getColor(r6, r12)
            r0.setNavigationIconTint(r6)
        L50:
            r6 = 2
            int r11 = r3.getDimensionPixelSize(r6, r9)
            r13 = 7
            int r13 = r3.getDimensionPixelOffset(r13, r9)
            float r13 = (float) r13
            r14 = 8
            int r14 = r3.getDimensionPixelOffset(r14, r9)
            float r14 = (float) r14
            r15 = 9
            int r15 = r3.getDimensionPixelOffset(r15, r9)
            float r15 = (float) r15
            r7 = 3
            int r6 = r3.getInt(r7, r9)
            r0.f54334D0 = r6
            r6 = 6
            int r6 = r3.getInt(r6, r9)
            r0.f54335E0 = r6
            r6 = 5
            int r7 = r3.getInt(r6, r10)
            r0.f54336F0 = r7
            r7 = 16
            boolean r7 = r3.getBoolean(r7, r10)
            r0.f54340J0 = r7
            r7 = 11
            int r7 = r3.getInt(r7, r9)
            r0.f54339I0 = r7
            r7 = 10
            boolean r7 = r3.getBoolean(r7, r9)
            r0.f54341K0 = r7
            r7 = 13
            boolean r7 = r3.getBoolean(r7, r9)
            r0.f54342L0 = r7
            r7 = 14
            boolean r7 = r3.getBoolean(r7, r9)
            r0.f54343M0 = r7
            r7 = 15
            boolean r7 = r3.getBoolean(r7, r9)
            r0.f54344N0 = r7
            r7 = 4
            int r12 = r3.getDimensionPixelOffset(r7, r12)
            r0.f54338H0 = r12
            boolean r12 = r3.getBoolean(r9, r10)
            r3.recycle()
            android.content.res.Resources r3 = r0.getResources()
            r6 = 2131166248(0x7f070428, float:1.7946736E38)
            int r3 = r3.getDimensionPixelOffset(r6)
            r0.f54337G0 = r3
            bf.e r3 = new bf.e
            r3.<init>()
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3.f36119f = r6
            r3.f36115b = r13
            r3.f36114a = r14
            r3.b(r15)
            r6 = 0
            r3.f36118e = r6
            Bf.i r13 = new Bf.i
            r13.<init>()
            Bf.i r14 = new Bf.i
            r14.<init>()
            Bf.i r15 = new Bf.i
            r15.<init>()
            Bf.i r7 = new Bf.i
            r7.<init>()
            Bf.a r9 = new Bf.a
            r9.<init>(r6)
            Bf.a r10 = new Bf.a
            r10.<init>(r6)
            r16 = r12
            Bf.a r12 = new Bf.a
            r12.<init>(r6)
            Bf.a r2 = new Bf.a
            r2.<init>(r6)
            Bf.f r6 = new Bf.f
            r6.<init>()
            Bf.f r6 = new Bf.f
            r6.<init>()
            Bf.f r4 = new Bf.f
            r4.<init>()
            r17 = r5
            Bf.f r5 = new Bf.f
            r5.<init>()
            r18 = r11
            Bf.j r11 = new Bf.j
            r11.<init>()
            r11.f1348a = r13
            r11.f1349b = r14
            r11.f1350c = r15
            r11.f1351d = r7
            r11.f1352e = r9
            r11.f1353f = r10
            r11.f1354g = r12
            r11.f1355h = r2
            r11.f1356i = r3
            r11.f1357j = r6
            r11.f1358k = r4
            r11.l = r5
            r8.setShapeAppearanceModel(r11)
            if (r16 == 0) goto L145
            r2 = 2
            r8.q(r2)
            goto L150
        L145:
            r2 = 1
            r8.q(r2)
            r2 = 0
            r0.setOutlineAmbientShadowColor(r2)
            r0.setOutlineSpotShadowColor(r2)
        L150:
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.FILL
            r8.o()
            r8.k(r1)
            r1 = r18
            float r1 = (float) r1
            r0.setElevation(r1)
            r1 = r17
            r8.setTintList(r1)
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            r0.setBackground(r8)
            com.google.android.material.bottomappbar.BottomAppBar$c r1 = new com.google.android.material.bottomappbar.BottomAppBar$c
            r1.<init>(r0)
            android.content.Context r2 = r0.getContext()
            int[] r3 = We.a.f25052v
            r4 = r21
            r5 = r22
            r6 = 2132084113(0x7f150591, float:1.9808387E38)
            android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r4, r3, r5, r6)
            r3 = 0
            r4 = 3
            boolean r4 = r2.getBoolean(r4, r3)
            r5 = 4
            boolean r5 = r2.getBoolean(r5, r3)
            r6 = 5
            boolean r3 = r2.getBoolean(r6, r3)
            r2.recycle()
            rf.z r2 = new rf.z
            r2.<init>(r4, r5, r3, r1)
            p365rf.A.b(r0, r2)
            return
    }

    public static /* synthetic */ int A(com.google.android.material.bottomappbar.BottomAppBar r0) {
            int r0 = r0.getLeftInset()
            return r0
    }

    public static /* synthetic */ int B(com.google.android.material.bottomappbar.BottomAppBar r0) {
            int r0 = r0.getRightInset()
            return r0
    }

    public static /* synthetic */ p039bf.e C(com.google.android.material.bottomappbar.BottomAppBar r0) {
            bf.e r0 = r0.getTopEdgeTreatment()
            return r0
    }

    public static void M(com.google.android.material.bottomappbar.BottomAppBar r1, android.view.View r2) {
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r2 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r2
            r0 = 17
            r2.f30462d = r0
            int r1 = r1.f54336F0
            r0 = 1
            if (r1 != r0) goto L13
            r0 = 49
            r2.f30462d = r0
        L13:
            if (r1 != 0) goto L1b
            int r1 = r2.f30462d
            r1 = r1 | 80
            r2.f30462d = r1
        L1b:
            return
    }

    private androidx.appcompat.widget.ActionMenuView getActionMenuView() {
            r3 = this;
            r0 = 0
        L1:
            int r1 = r3.getChildCount()
            if (r0 >= r1) goto L15
            android.view.View r1 = r3.getChildAt(r0)
            boolean r2 = r1 instanceof androidx.appcompat.widget.ActionMenuView
            if (r2 == 0) goto L12
            androidx.appcompat.widget.ActionMenuView r1 = (androidx.appcompat.widget.ActionMenuView) r1
            return r1
        L12:
            int r0 = r0 + 1
            goto L1
        L15:
            r3 = 0
            return r3
    }

    private int getBottomInset() {
            r0 = this;
            int r0 = r0.f54348R0
            return r0
    }

    private int getFabAlignmentAnimationDuration() {
            r2 = this;
            android.content.Context r2 = r2.getContext()
            r0 = 2130969604(0x7f040404, float:1.7547895E38)
            r1 = 300(0x12c, float:4.2E-43)
            int r2 = p404tf.k.c(r2, r0, r1)
            return r2
    }

    private float getFabTranslationX() {
            r1 = this;
            int r0 = r1.f54334D0
            float r1 = r1.F(r0)
            return r1
    }

    private float getFabTranslationY() {
            r2 = this;
            int r0 = r2.f54336F0
            r1 = 1
            if (r0 != r1) goto Ld
            bf.e r2 = r2.getTopEdgeTreatment()
            float r2 = r2.f36117d
            float r2 = -r2
            return r2
        Ld:
            android.view.View r0 = r2.D()
            if (r0 == 0) goto L25
            int r1 = r2.getMeasuredHeight()
            int r2 = r2.getBottomInset()
            int r1 = r1 + r2
            int r2 = r0.getMeasuredHeight()
            int r1 = r1 - r2
            int r2 = -r1
            int r2 = r2 / 2
            goto L26
        L25:
            r2 = 0
        L26:
            float r2 = (float) r2
            return r2
    }

    private int getLeftInset() {
            r0 = this;
            int r0 = r0.f54350T0
            return r0
    }

    private int getRightInset() {
            r0 = this;
            int r0 = r0.f54349S0
            return r0
    }

    private p039bf.e getTopEdgeTreatment() {
            r0 = this;
            Bf.g r0 = r0.f54331A0
            Bf.g$b r0 = r0.f1316a
            Bf.j r0 = r0.f1329a
            Bf.f r0 = r0.f1356i
            bf.e r0 = (p039bf.e) r0
            return r0
    }

    public static /* synthetic */ float x(com.google.android.material.bottomappbar.BottomAppBar r0) {
            float r0 = r0.getFabTranslationX()
            return r0
    }

    public static /* synthetic */ int y(com.google.android.material.bottomappbar.BottomAppBar r0) {
            int r0 = r0.getBottomInset()
            return r0
    }

    public final android.view.View D() {
            r3 = this;
            android.view.ViewParent r0 = r3.getParent()
            boolean r0 = r0 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout
            r1 = 0
            if (r0 != 0) goto La
            goto L42
        La:
            android.view.ViewParent r0 = r3.getParent()
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r0
            i2.a r0 = r0.f30446b
            java.lang.Object r0 = r0.f59552b
            F.b0 r0 = (F.b0) r0
            java.lang.Object r3 = r0.get(r3)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            if (r3 != 0) goto L20
            r0 = r1
            goto L25
        L20:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r3)
        L25:
            if (r0 != 0) goto L29
            java.util.List r0 = java.util.Collections.EMPTY_LIST
        L29:
            java.util.Iterator r3 = r0.iterator()
        L2d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r0 = r3.next()
            android.view.View r0 = (android.view.View) r0
            boolean r2 = r0 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton
            if (r2 != 0) goto L41
            boolean r2 = r0 instanceof com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
            if (r2 == 0) goto L2d
        L41:
            return r0
        L42:
            return r1
    }

    public final int E(androidx.appcompat.widget.ActionMenuView r6, int r7, boolean r8) {
            r5 = this;
            int r0 = r5.f54339I0
            r1 = 0
            r2 = 1
            if (r0 == r2) goto Lb
            if (r7 != r2) goto La
            if (r8 != 0) goto Lb
        La:
            return r1
        Lb:
            boolean r7 = p365rf.A.d(r5)
            if (r7 == 0) goto L16
            int r8 = r5.getMeasuredWidth()
            goto L17
        L16:
            r8 = r1
        L17:
            r0 = r1
        L18:
            int r2 = r5.getChildCount()
            if (r0 >= r2) goto L51
            android.view.View r2 = r5.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            boolean r3 = r3 instanceof androidx.appcompat.widget.Toolbar.g
            if (r3 == 0) goto L4e
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            androidx.appcompat.widget.Toolbar$g r3 = (androidx.appcompat.widget.Toolbar.g) r3
            int r3 = r3.f61547a
            r4 = 8388615(0x800007, float:1.1754953E-38)
            r3 = r3 & r4
            r4 = 8388611(0x800003, float:1.1754948E-38)
            if (r3 != r4) goto L4e
            if (r7 == 0) goto L46
            int r2 = r2.getLeft()
            int r8 = java.lang.Math.min(r8, r2)
            goto L4e
        L46:
            int r2 = r2.getRight()
            int r8 = java.lang.Math.max(r8, r2)
        L4e:
            int r0 = r0 + 1
            goto L18
        L51:
            if (r7 == 0) goto L58
            int r6 = r6.getRight()
            goto L5c
        L58:
            int r6 = r6.getLeft()
        L5c:
            if (r7 == 0) goto L61
            int r0 = r5.f54349S0
            goto L64
        L61:
            int r0 = r5.f54350T0
            int r0 = -r0
        L64:
            android.graphics.drawable.Drawable r2 = r5.getNavigationIcon()
            if (r2 != 0) goto L7b
            android.content.res.Resources r5 = r5.getResources()
            r1 = 2131165801(0x7f070269, float:1.794583E38)
            int r5 = r5.getDimensionPixelOffset(r1)
            if (r7 == 0) goto L79
        L77:
            r1 = r5
            goto L7b
        L79:
            int r5 = -r5
            goto L77
        L7b:
            int r6 = r6 + r0
            int r6 = r6 + r1
            int r8 = r8 - r6
            return r8
    }

    public final float F(int r6) {
            r5 = this;
            boolean r0 = p365rf.A.d(r5)
            r1 = 1
            if (r6 != r1) goto L34
            android.view.View r6 = r5.D()
            if (r0 == 0) goto L10
            int r2 = r5.f54350T0
            goto L12
        L10:
            int r2 = r5.f54349S0
        L12:
            int r3 = r5.f54338H0
            r4 = -1
            if (r3 == r4) goto L24
            if (r6 == 0) goto L24
            int r6 = r6.getMeasuredWidth()
            int r6 = r6 / 2
            int r3 = r5.f54338H0
            int r6 = r6 + r3
            int r6 = r6 + r2
            goto L27
        L24:
            int r6 = r5.f54337G0
            int r6 = r6 + r2
        L27:
            int r5 = r5.getMeasuredWidth()
            int r5 = r5 / 2
            int r5 = r5 - r6
            if (r0 == 0) goto L31
            r1 = r4
        L31:
            int r5 = r5 * r1
            float r5 = (float) r5
            return r5
        L34:
            r5 = 0
            return r5
    }

    public final boolean G() {
            r1 = this;
            android.view.View r1 = r1.D()
            boolean r0 = r1 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton
            if (r0 == 0) goto Lb
            com.google.android.material.floatingactionbutton.FloatingActionButton r1 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            if (r1 == 0) goto L16
            boolean r1 = r1.j()
            if (r1 == 0) goto L16
            r1 = 1
            return r1
        L16:
            r1 = 0
            return r1
    }

    public final void H(int r11, boolean r12) {
            r10 = this;
            r0 = 1
            r1 = 0
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            boolean r2 = r10.isLaidOut()
            if (r2 != 0) goto Ld
            r10.f54345O0 = r1
            return
        Ld:
            android.animation.AnimatorSet r2 = r10.f54333C0
            if (r2 == 0) goto L14
            r2.cancel()
        L14:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            boolean r3 = r10.G()
            if (r3 != 0) goto L21
            r11 = r1
            r12 = r11
        L21:
            androidx.appcompat.widget.ActionMenuView r3 = r10.getActionMenuView()
            if (r3 != 0) goto L28
            goto L8a
        L28:
            int r4 = r10.getFabAlignmentAnimationDuration()
            float r4 = (float) r4
            r5 = 1065353216(0x3f800000, float:1.0)
            float[] r6 = new float[r0]
            r6[r1] = r5
            java.lang.String r7 = "alpha"
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofFloat(r3, r7, r6)
            r8 = 1061997773(0x3f4ccccd, float:0.8)
            float r8 = r8 * r4
            long r8 = (long) r8
            r6.setDuration(r8)
            float r8 = r3.getTranslationX()
            int r9 = r10.E(r3, r11, r12)
            float r9 = (float) r9
            float r8 = r8 - r9
            float r8 = java.lang.Math.abs(r8)
            int r8 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r8 <= 0) goto L7f
            float[] r5 = new float[r0]
            r8 = 0
            r5[r1] = r8
            android.animation.ObjectAnimator r5 = android.animation.ObjectAnimator.ofFloat(r3, r7, r5)
            r7 = 1045220557(0x3e4ccccd, float:0.2)
            float r4 = r4 * r7
            long r7 = (long) r4
            r5.setDuration(r7)
            bf.c r4 = new bf.c
            r4.<init>(r10, r3, r11, r12)
            r5.addListener(r4)
            android.animation.AnimatorSet r11 = new android.animation.AnimatorSet
            r11.<init>()
            r12 = 2
            android.animation.Animator[] r12 = new android.animation.Animator[r12]
            r12[r1] = r5
            r12[r0] = r6
            r11.playSequentially(r12)
            r2.add(r11)
            goto L8a
        L7f:
            float r11 = r3.getAlpha()
            int r11 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r11 >= 0) goto L8a
            r2.add(r6)
        L8a:
            android.animation.AnimatorSet r11 = new android.animation.AnimatorSet
            r11.<init>()
            r11.playTogether(r2)
            r10.f54333C0 = r11
            com.google.android.material.bottomappbar.BottomAppBar$d r12 = new com.google.android.material.bottomappbar.BottomAppBar$d
            r12.<init>(r10)
            r11.addListener(r12)
            android.animation.AnimatorSet r10 = r10.f54333C0
            r10.start()
            return
    }

    public final void I() {
            r4 = this;
            androidx.appcompat.widget.ActionMenuView r0 = r4.getActionMenuView()
            if (r0 == 0) goto L21
            android.animation.AnimatorSet r1 = r4.f54333C0
            if (r1 != 0) goto L21
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.setAlpha(r1)
            boolean r1 = r4.G()
            r2 = 0
            if (r1 != 0) goto L1a
            r4.L(r0, r2, r2, r2)
            return
        L1a:
            int r1 = r4.f54334D0
            boolean r3 = r4.f54346P0
            r4.L(r0, r1, r3, r2)
        L21:
            return
    }

    public final void J() {
            r3 = this;
            bf.e r0 = r3.getTopEdgeTreatment()
            float r1 = r3.getFabTranslationX()
            r0.f36118e = r1
            Bf.g r0 = r3.f54331A0
            boolean r1 = r3.f54346P0
            if (r1 == 0) goto L1e
            boolean r1 = r3.G()
            if (r1 == 0) goto L1e
            int r1 = r3.f54336F0
            r2 = 1
            if (r1 != r2) goto L1e
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L1f
        L1e:
            r1 = 0
        L1f:
            r0.n(r1)
            android.view.View r0 = r3.D()
            if (r0 == 0) goto L36
            float r1 = r3.getFabTranslationY()
            r0.setTranslationY(r1)
            float r3 = r3.getFabTranslationX()
            r0.setTranslationX(r3)
        L36:
            return
    }

    public final void K(int r2) {
            r1 = this;
            float r2 = (float) r2
            bf.e r0 = r1.getTopEdgeTreatment()
            float r0 = r0.f36116c
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L16
            bf.e r0 = r1.getTopEdgeTreatment()
            r0.f36116c = r2
            Bf.g r1 = r1.f54331A0
            r1.invalidateSelf()
        L16:
            return
    }

    public final void L(androidx.appcompat.widget.ActionMenuView r2, int r3, boolean r4, boolean r5) {
            r1 = this;
            com.google.android.material.bottomappbar.BottomAppBar$e r0 = new com.google.android.material.bottomappbar.BottomAppBar$e
            r0.<init>(r1, r2, r3, r4)
            if (r5 == 0) goto Lb
            r2.post(r0)
            return
        Lb:
            r0.run()
            return
    }

    public android.content.res.ColorStateList getBackgroundTint() {
            r0 = this;
            Bf.g r0 = r0.f54331A0
            Bf.g$b r0 = r0.f1316a
            android.content.res.ColorStateList r0 = r0.f1333e
            return r0
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public /* bridge */ /* synthetic */ androidx.coordinatorlayout.widget.CoordinatorLayout.c getBehavior() {
            r0 = this;
            com.google.android.material.bottomappbar.BottomAppBar$Behavior r0 = r0.getBehavior()
            return r0
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public com.google.android.material.bottomappbar.BottomAppBar.Behavior getBehavior() {
            r1 = this;
            com.google.android.material.bottomappbar.BottomAppBar$Behavior r0 = r1.f54347Q0
            if (r0 != 0) goto Lb
            com.google.android.material.bottomappbar.BottomAppBar$Behavior r0 = new com.google.android.material.bottomappbar.BottomAppBar$Behavior
            r0.<init>()
            r1.f54347Q0 = r0
        Lb:
            com.google.android.material.bottomappbar.BottomAppBar$Behavior r1 = r1.f54347Q0
            return r1
    }

    public float getCradleVerticalOffset() {
            r0 = this;
            bf.e r0 = r0.getTopEdgeTreatment()
            float r0 = r0.f36117d
            return r0
    }

    public int getFabAlignmentMode() {
            r0 = this;
            int r0 = r0.f54334D0
            return r0
    }

    public int getFabAlignmentModeEndMargin() {
            r0 = this;
            int r0 = r0.f54338H0
            return r0
    }

    public int getFabAnchorMode() {
            r0 = this;
            int r0 = r0.f54336F0
            return r0
    }

    public int getFabAnimationMode() {
            r0 = this;
            int r0 = r0.f54335E0
            return r0
    }

    public float getFabCradleMargin() {
            r0 = this;
            bf.e r0 = r0.getTopEdgeTreatment()
            float r0 = r0.f36115b
            return r0
    }

    public float getFabCradleRoundedCornerRadius() {
            r0 = this;
            bf.e r0 = r0.getTopEdgeTreatment()
            float r0 = r0.f36114a
            return r0
    }

    public boolean getHideOnScroll() {
            r0 = this;
            boolean r0 = r0.f54341K0
            return r0
    }

    public int getMenuAlignmentMode() {
            r0 = this;
            int r0 = r0.f54339I0
            return r0
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r1 = this;
            super.onAttachedToWindow()
            Bf.g r0 = r1.f54331A0
            N5.b0.k(r1, r0)
            android.view.ViewParent r0 = r1.getParent()
            boolean r0 = r0 instanceof android.view.ViewGroup
            if (r0 == 0) goto L1a
            android.view.ViewParent r1 = r1.getParent()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r0 = 0
            r1.setClipChildren(r0)
        L1a:
            return
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            super.onLayout(r1, r2, r3, r4, r5)
            if (r1 == 0) goto L2d
            android.animation.AnimatorSet r1 = r0.f54333C0
            if (r1 == 0) goto Lc
            r1.cancel()
        Lc:
            android.animation.AnimatorSet r1 = r0.f54332B0
            if (r1 == 0) goto L13
            r1.cancel()
        L13:
            r0.J()
            android.view.View r1 = r0.D()
            if (r1 == 0) goto L2d
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            boolean r2 = r1.isLaidOut()
            if (r2 == 0) goto L2d
            J4.z2 r2 = new J4.z2
            r3 = 1
            r2.<init>(r1, r3)
            r1.post(r2)
        L2d:
            r0.I()
            return
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(android.os.Parcelable r2) {
            r1 = this;
            boolean r0 = r2 instanceof com.google.android.material.bottomappbar.BottomAppBar.f
            if (r0 != 0) goto L8
            super.onRestoreInstanceState(r2)
            return
        L8:
            com.google.android.material.bottomappbar.BottomAppBar$f r2 = (com.google.android.material.bottomappbar.BottomAppBar.f) r2
            android.os.Parcelable r0 = r2.f4542a
            super.onRestoreInstanceState(r0)
            int r0 = r2.f54366c
            r1.f54334D0 = r0
            boolean r2 = r2.f54367d
            r1.f54346P0 = r2
            return
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final android.os.Parcelable onSaveInstanceState() {
            r2 = this;
            android.os.Parcelable r0 = super.onSaveInstanceState()
            com.google.android.material.bottomappbar.BottomAppBar$f r1 = new com.google.android.material.bottomappbar.BottomAppBar$f
            r1.<init>(r0)
            int r0 = r2.f54334D0
            r1.f54366c = r0
            boolean r2 = r2.f54346P0
            r1.f54367d = r2
            return r1
    }

    public void setBackgroundTint(android.content.res.ColorStateList r1) {
            r0 = this;
            Bf.g r0 = r0.f54331A0
            r0.setTintList(r1)
            return
    }

    public void setCradleVerticalOffset(float r2) {
            r1 = this;
            float r0 = r1.getCradleVerticalOffset()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L17
            bf.e r0 = r1.getTopEdgeTreatment()
            r0.b(r2)
            Bf.g r2 = r1.f54331A0
            r2.invalidateSelf()
            r1.J()
        L17:
            return
    }

    @Override // android.view.View
    public void setElevation(float r4) {
            r3 = this;
            Bf.g r0 = r3.f54331A0
            r0.l(r4)
            Bf.g$b r4 = r0.f1316a
            int r4 = r4.f1342o
            int r0 = r0.h()
            int r4 = r4 - r0
            com.google.android.material.bottomappbar.BottomAppBar$Behavior r0 = r3.getBehavior()
            r0.f54313h = r4
            int r1 = r0.f54312g
            r2 = 1
            if (r1 != r2) goto L20
            int r0 = r0.f54311f
            int r0 = r0 + r4
            float r4 = (float) r0
            r3.setTranslationY(r4)
        L20:
            return
    }

    public void setFabAlignmentMode(int r6) {
            r5 = this;
            r0 = 1
            r5.f54345O0 = r0
            boolean r1 = r5.f54346P0
            r5.H(r6, r1)
            int r1 = r5.f54334D0
            if (r1 == r6) goto L90
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            boolean r1 = r5.isLaidOut()
            if (r1 != 0) goto L16
            goto L90
        L16:
            android.animation.AnimatorSet r1 = r5.f54332B0
            if (r1 == 0) goto L1d
            r1.cancel()
        L1d:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            int r2 = r5.f54335E0
            r3 = 0
            if (r2 != r0) goto L4d
            android.view.View r2 = r5.D()
            boolean r4 = r2 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton
            if (r4 == 0) goto L32
            r3 = r2
            com.google.android.material.floatingactionbutton.FloatingActionButton r3 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r3
        L32:
            float r2 = r5.F(r6)
            float[] r0 = new float[r0]
            r4 = 0
            r0[r4] = r2
            java.lang.String r2 = "translationX"
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r3, r2, r0)
            int r2 = r5.getFabAlignmentAnimationDuration()
            long r2 = (long) r2
            r0.setDuration(r2)
            r1.add(r0)
            goto L69
        L4d:
            android.view.View r2 = r5.D()
            boolean r4 = r2 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton
            if (r4 == 0) goto L58
            r3 = r2
            com.google.android.material.floatingactionbutton.FloatingActionButton r3 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r3
        L58:
            if (r3 == 0) goto L69
            boolean r2 = r3.i()
            if (r2 == 0) goto L61
            goto L69
        L61:
            bf.b r2 = new bf.b
            r2.<init>(r5, r6)
            r3.h(r2, r0)
        L69:
            android.animation.AnimatorSet r0 = new android.animation.AnimatorSet
            r0.<init>()
            r0.playTogether(r1)
            android.content.Context r1 = r5.getContext()
            android.view.animation.LinearInterpolator r2 = Xe.b.f26355a
            r3 = 2130969620(0x7f040414, float:1.7547927E38)
            android.animation.TimeInterpolator r1 = p404tf.k.d(r1, r3, r2)
            r0.setInterpolator(r1)
            r5.f54332B0 = r0
            bf.a r1 = new bf.a
            r1.<init>(r5)
            r0.addListener(r1)
            android.animation.AnimatorSet r0 = r5.f54332B0
            r0.start()
        L90:
            r5.f54334D0 = r6
            return
    }

    public void setFabAlignmentModeEndMargin(int r2) {
            r1 = this;
            int r0 = r1.f54338H0
            if (r0 == r2) goto L9
            r1.f54338H0 = r2
            r1.J()
        L9:
            return
    }

    public void setFabAnchorMode(int r1) {
            r0 = this;
            r0.f54336F0 = r1
            r0.J()
            android.view.View r1 = r0.D()
            if (r1 == 0) goto L16
            M(r0, r1)
            r1.requestLayout()
            Bf.g r0 = r0.f54331A0
            r0.invalidateSelf()
        L16:
            return
    }

    public void setFabAnimationMode(int r1) {
            r0 = this;
            r0.f54335E0 = r1
            return
    }

    public void setFabCornerSize(float r2) {
            r1 = this;
            bf.e r0 = r1.getTopEdgeTreatment()
            float r0 = r0.f36119f
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L15
            bf.e r0 = r1.getTopEdgeTreatment()
            r0.f36119f = r2
            Bf.g r1 = r1.f54331A0
            r1.invalidateSelf()
        L15:
            return
    }

    public void setFabCradleMargin(float r2) {
            r1 = this;
            float r0 = r1.getFabCradleMargin()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L13
            bf.e r0 = r1.getTopEdgeTreatment()
            r0.f36115b = r2
            Bf.g r1 = r1.f54331A0
            r1.invalidateSelf()
        L13:
            return
    }

    public void setFabCradleRoundedCornerRadius(float r2) {
            r1 = this;
            float r0 = r1.getFabCradleRoundedCornerRadius()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L13
            bf.e r0 = r1.getTopEdgeTreatment()
            r0.f36114a = r2
            Bf.g r1 = r1.f54331A0
            r1.invalidateSelf()
        L13:
            return
    }

    public void setHideOnScroll(boolean r1) {
            r0 = this;
            r0.f54341K0 = r1
            return
    }

    public void setMenuAlignmentMode(int r4) {
            r3 = this;
            int r0 = r3.f54339I0
            if (r0 == r4) goto L16
            r3.f54339I0 = r4
            androidx.appcompat.widget.ActionMenuView r4 = r3.getActionMenuView()
            if (r4 == 0) goto L16
            int r0 = r3.f54334D0
            boolean r1 = r3.G()
            r2 = 0
            r3.L(r4, r0, r1, r2)
        L16:
            return
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(android.graphics.drawable.Drawable r2) {
            r1 = this;
            if (r2 == 0) goto L13
            java.lang.Integer r0 = r1.f54353z0
            if (r0 == 0) goto L13
            android.graphics.drawable.Drawable r2 = r2.mutate()
            java.lang.Integer r0 = r1.f54353z0
            int r0 = r0.intValue()
            r2.setTint(r0)
        L13:
            super.setNavigationIcon(r2)
            return
    }

    public void setNavigationIconTint(int r1) {
            r0 = this;
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.f54353z0 = r1
            android.graphics.drawable.Drawable r1 = r0.getNavigationIcon()
            if (r1 == 0) goto Lf
            r0.setNavigationIcon(r1)
        Lf:
            return
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(java.lang.CharSequence r1) {
            r0 = this;
            return
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(java.lang.CharSequence r1) {
            r0 = this;
            return
    }
}
