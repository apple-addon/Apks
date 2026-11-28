package com.google.android.material.appbar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class AppBarLayout extends android.widget.LinearLayout implements androidx.coordinatorlayout.widget.CoordinatorLayout.b {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ int f54220e0 = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.ref.WeakReference<android.view.View> f54221H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final boolean f54222L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public android.animation.ValueAnimator f54223M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final android.animation.ValueAnimator.AnimatorUpdateListener f54224Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final java.util.ArrayList f54225T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final long f54226U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final android.animation.TimeInterpolator f54227V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int[] f54228W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54229a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public android.graphics.drawable.Drawable f54230a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f54231b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public java.lang.Integer f54232b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f54233c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final float f54234c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f54235d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public com.google.android.material.appbar.AppBarLayout.Behavior f54236d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f54237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f54238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p468x2.V f54239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.util.ArrayList f54240h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f54241j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f54242k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f54243x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f54244y;

    /* JADX INFO: compiled from: MusicApp */
    public static class BaseBehavior<T extends com.google.android.material.appbar.AppBarLayout> extends Ye.d<T> {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public java.lang.ref.WeakReference<android.view.View> f54245H;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f54246k;
        public int l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public android.animation.ValueAnimator f54247x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public com.google.android.material.appbar.AppBarLayout.BaseBehavior.a f54248y;

        /* JADX INFO: compiled from: MusicApp */
        public static class a extends G2.a {
            public static final android.os.Parcelable.Creator<com.google.android.material.appbar.AppBarLayout.BaseBehavior.a> CREATOR = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f54249c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f54250d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f54251e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public float f54252f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public boolean f54253g;

            /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public class C0631a implements android.os.Parcelable.ClassLoaderCreator<com.google.android.material.appbar.AppBarLayout.BaseBehavior.a> {
                @Override // android.os.Parcelable.Creator
                public final java.lang.Object createFromParcel(android.os.Parcel r2) {
                        r1 = this;
                        com.google.android.material.appbar.AppBarLayout$BaseBehavior$a r1 = new com.google.android.material.appbar.AppBarLayout$BaseBehavior$a
                        r0 = 0
                        r1.<init>(r2, r0)
                        return r1
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                public final com.google.android.material.appbar.AppBarLayout.BaseBehavior.a createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                        r0 = this;
                        com.google.android.material.appbar.AppBarLayout$BaseBehavior$a r0 = new com.google.android.material.appbar.AppBarLayout$BaseBehavior$a
                        r0.<init>(r1, r2)
                        return r0
                }

                @Override // android.os.Parcelable.Creator
                public final java.lang.Object[] newArray(int r1) {
                        r0 = this;
                        com.google.android.material.appbar.AppBarLayout$BaseBehavior$a[] r0 = new com.google.android.material.appbar.AppBarLayout.BaseBehavior.a[r1]
                        return r0
                }
            }

            static {
                    com.google.android.material.appbar.AppBarLayout$BaseBehavior$a$a r0 = new com.google.android.material.appbar.AppBarLayout$BaseBehavior$a$a
                    r0.<init>()
                    com.google.android.material.appbar.AppBarLayout.BaseBehavior.a.CREATOR = r0
                    return
            }

            public a(android.os.Parcel r3, java.lang.ClassLoader r4) {
                    r2 = this;
                    r2.<init>(r3, r4)
                    byte r4 = r3.readByte()
                    r0 = 0
                    r1 = 1
                    if (r4 == 0) goto Ld
                    r4 = r1
                    goto Le
                Ld:
                    r4 = r0
                Le:
                    r2.f54249c = r4
                    byte r4 = r3.readByte()
                    if (r4 == 0) goto L18
                    r4 = r1
                    goto L19
                L18:
                    r4 = r0
                L19:
                    r2.f54250d = r4
                    int r4 = r3.readInt()
                    r2.f54251e = r4
                    float r4 = r3.readFloat()
                    r2.f54252f = r4
                    byte r3 = r3.readByte()
                    if (r3 == 0) goto L2e
                    r0 = r1
                L2e:
                    r2.f54253g = r0
                    return
            }

            @Override // G2.a, android.os.Parcelable
            public final void writeToParcel(android.os.Parcel r1, int r2) {
                    r0 = this;
                    super.writeToParcel(r1, r2)
                    boolean r2 = r0.f54249c
                    byte r2 = (byte) r2
                    r1.writeByte(r2)
                    boolean r2 = r0.f54250d
                    byte r2 = (byte) r2
                    r1.writeByte(r2)
                    int r2 = r0.f54251e
                    r1.writeInt(r2)
                    float r2 = r0.f54252f
                    r1.writeFloat(r2)
                    boolean r0 = r0.f54253g
                    byte r0 = (byte) r0
                    r1.writeByte(r0)
                    return
            }
        }

        public BaseBehavior() {
                r0 = this;
                r0.<init>()
                return
        }

        public BaseBehavior(android.content.Context r1, android.util.AttributeSet r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static android.view.View G(com.google.android.material.appbar.AppBarLayout.BaseBehavior r3, androidx.coordinatorlayout.widget.CoordinatorLayout r4) {
                r3.getClass()
                int r3 = r4.getChildCount()
                r0 = 0
            L8:
                if (r0 >= r3) goto L1e
                android.view.View r1 = r4.getChildAt(r0)
                android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r2 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r2
                androidx.coordinatorlayout.widget.CoordinatorLayout$c r2 = r2.f30459a
                boolean r2 = r2 instanceof com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior
                if (r2 == 0) goto L1b
                return r1
            L1b:
                int r0 = r0 + 1
                goto L8
            L1e:
                r3 = 0
                return r3
        }

        public static android.view.View I(androidx.coordinatorlayout.widget.CoordinatorLayout r4) {
                int r0 = r4.getChildCount()
                r1 = 0
            L5:
                if (r1 >= r0) goto L1c
                android.view.View r2 = r4.getChildAt(r1)
                boolean r3 = r2 instanceof p468x2.InterfaceC6768l
                if (r3 != 0) goto L1b
                boolean r3 = r2 instanceof android.widget.AbsListView
                if (r3 != 0) goto L1b
                boolean r3 = r2 instanceof android.widget.ScrollView
                if (r3 == 0) goto L18
                goto L1b
            L18:
                int r1 = r1 + 1
                goto L5
            L1b:
                return r2
            L1c:
                r4 = 0
                return r4
        }

        public static void N(androidx.coordinatorlayout.widget.CoordinatorLayout r8, com.google.android.material.appbar.AppBarLayout r9, int r10, int r11, boolean r12) {
                r0 = 1
                int r1 = java.lang.Math.abs(r10)
                int r2 = r9.getChildCount()
                r3 = 0
                r4 = r3
            Lb:
                r5 = 0
                if (r4 >= r2) goto L21
                android.view.View r6 = r9.getChildAt(r4)
                int r7 = r6.getTop()
                if (r1 < r7) goto L1f
                int r7 = r6.getBottom()
                if (r1 > r7) goto L1f
                goto L22
            L1f:
                int r4 = r4 + r0
                goto Lb
            L21:
                r6 = r5
            L22:
                if (r6 == 0) goto L5d
                android.view.ViewGroup$LayoutParams r1 = r6.getLayoutParams()
                com.google.android.material.appbar.AppBarLayout$e r1 = (com.google.android.material.appbar.AppBarLayout.e) r1
                int r1 = r1.f54257a
                r2 = r1 & 1
                if (r2 == 0) goto L5d
                java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
                int r2 = r6.getMinimumHeight()
                if (r11 <= 0) goto L4b
                r11 = r1 & 12
                if (r11 == 0) goto L4b
                int r10 = -r10
                int r11 = r6.getBottom()
                int r11 = r11 - r2
                int r1 = r9.getTopInset()
                int r11 = r11 - r1
                if (r10 < r11) goto L5d
            L49:
                r10 = r0
                goto L5e
            L4b:
                r11 = r1 & 2
                if (r11 == 0) goto L5d
                int r10 = -r10
                int r11 = r6.getBottom()
                int r11 = r11 - r2
                int r1 = r9.getTopInset()
                int r11 = r11 - r1
                if (r10 < r11) goto L5d
                goto L49
            L5d:
                r10 = r3
            L5e:
                boolean r11 = r9.f54243x
                if (r11 == 0) goto L6a
                android.view.View r10 = I(r8)
                boolean r10 = r9.h(r10)
            L6a:
                boolean r10 = r9.g(r10)
                if (r12 != 0) goto Lab
                if (r10 == 0) goto Ld2
                i2.a r8 = r8.f30446b
                java.lang.Object r8 = r8.f59552b
                F.b0 r8 = (F.b0) r8
                java.lang.Object r8 = r8.get(r9)
                java.util.ArrayList r8 = (java.util.ArrayList) r8
                if (r8 != 0) goto L81
                goto L86
            L81:
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>(r8)
            L86:
                if (r5 != 0) goto L8a
                java.util.List r5 = java.util.Collections.EMPTY_LIST
            L8a:
                int r8 = r5.size()
            L8e:
                if (r3 >= r8) goto Ld2
                java.lang.Object r10 = r5.get(r3)
                android.view.View r10 = (android.view.View) r10
                android.view.ViewGroup$LayoutParams r10 = r10.getLayoutParams()
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r10 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r10
                androidx.coordinatorlayout.widget.CoordinatorLayout$c r10 = r10.f30459a
                boolean r11 = r10 instanceof com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior
                if (r11 == 0) goto La9
                com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior r10 = (com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior) r10
                int r8 = r10.f26967f
                if (r8 == 0) goto Ld2
                goto Lab
            La9:
                int r3 = r3 + r0
                goto L8e
            Lab:
                android.graphics.drawable.Drawable r8 = r9.getBackground()
                if (r8 == 0) goto Lb8
                android.graphics.drawable.Drawable r8 = r9.getBackground()
                r8.jumpToCurrentState()
            Lb8:
                android.graphics.drawable.Drawable r8 = r9.getForeground()
                if (r8 == 0) goto Lc5
                android.graphics.drawable.Drawable r8 = r9.getForeground()
                r8.jumpToCurrentState()
            Lc5:
                android.animation.StateListAnimator r8 = r9.getStateListAnimator()
                if (r8 == 0) goto Ld2
                android.animation.StateListAnimator r8 = r9.getStateListAnimator()
                r8.jumpToCurrentState()
            Ld2:
                return
        }

        @Override // Ye.d
        public final boolean A(android.view.View r1) {
                r0 = this;
                com.google.android.material.appbar.AppBarLayout r1 = (com.google.android.material.appbar.AppBarLayout) r1
                java.lang.ref.WeakReference<android.view.View> r0 = r0.f54245H
                if (r0 == 0) goto L1e
                java.lang.Object r0 = r0.get()
                android.view.View r0 = (android.view.View) r0
                if (r0 == 0) goto L1c
                boolean r1 = r0.isShown()
                if (r1 == 0) goto L1c
                r1 = -1
                boolean r0 = r0.canScrollVertically(r1)
                if (r0 != 0) goto L1c
                goto L1e
            L1c:
                r0 = 0
                return r0
            L1e:
                r0 = 1
                return r0
        }

        @Override // Ye.d
        public final int B(android.view.View r1) {
                r0 = this;
                com.google.android.material.appbar.AppBarLayout r1 = (com.google.android.material.appbar.AppBarLayout) r1
                int r0 = r1.getDownNestedScrollRange()
                int r0 = -r0
                int r1 = r1.getTopInset()
                int r1 = r1 + r0
                return r1
        }

        @Override // Ye.d
        public final int C(android.view.View r1) {
                r0 = this;
                com.google.android.material.appbar.AppBarLayout r1 = (com.google.android.material.appbar.AppBarLayout) r1
                int r0 = r1.getTotalScrollRange()
                return r0
        }

        @Override // Ye.d
        public final void D(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2) {
                r0 = this;
                com.google.android.material.appbar.AppBarLayout r2 = (com.google.android.material.appbar.AppBarLayout) r2
                r0.M(r1, r2)
                boolean r0 = r2.f54243x
                if (r0 == 0) goto L14
                android.view.View r0 = I(r1)
                boolean r0 = r2.h(r0)
                r2.g(r0)
            L14:
                return
        }

        @Override // Ye.d
        public final int E(androidx.coordinatorlayout.widget.CoordinatorLayout r18, android.view.View r19, int r20, int r21, int r22) {
                r17 = this;
                r0 = r17
                r1 = r18
                r2 = r21
                r3 = 1
                r4 = r19
                com.google.android.material.appbar.AppBarLayout r4 = (com.google.android.material.appbar.AppBarLayout) r4
                int r5 = r0.y()
                r6 = 0
                if (r2 == 0) goto L161
                if (r5 < r2) goto L161
                r7 = r22
                if (r5 > r7) goto L161
                int r2 = Bd.c.f(r20, r21, r22)
                if (r5 == r2) goto L163
                boolean r7 = r4.f54237e
                if (r7 == 0) goto L91
                int r7 = java.lang.Math.abs(r2)
                int r8 = r4.getChildCount()
                r9 = r6
            L2b:
                if (r9 >= r8) goto L91
                android.view.View r10 = r4.getChildAt(r9)
                android.view.ViewGroup$LayoutParams r11 = r10.getLayoutParams()
                com.google.android.material.appbar.AppBarLayout$e r11 = (com.google.android.material.appbar.AppBarLayout.e) r11
                android.view.animation.Interpolator r12 = r11.f54259c
                int r13 = r10.getTop()
                if (r7 < r13) goto L8f
                int r13 = r10.getBottom()
                if (r7 > r13) goto L8f
                if (r12 == 0) goto L91
                int r8 = r11.f54257a
                r9 = r8 & 1
                if (r9 == 0) goto L63
                int r9 = r10.getHeight()
                int r13 = r11.topMargin
                int r9 = r9 + r13
                int r11 = r11.bottomMargin
                int r9 = r9 + r11
                r8 = r8 & 2
                if (r8 == 0) goto L64
                java.util.WeakHashMap<android.view.View, x2.Q> r8 = p468x2.E.f82782a
                int r8 = r10.getMinimumHeight()
                int r9 = r9 - r8
                goto L64
            L63:
                r9 = r6
            L64:
                java.util.WeakHashMap<android.view.View, x2.Q> r8 = p468x2.E.f82782a
                boolean r8 = r10.getFitsSystemWindows()
                if (r8 == 0) goto L71
                int r8 = r4.getTopInset()
                int r9 = r9 - r8
            L71:
                if (r9 <= 0) goto L91
                int r8 = r10.getTop()
                int r7 = r7 - r8
                float r8 = (float) r9
                float r7 = (float) r7
                float r7 = r7 / r8
                float r7 = r12.getInterpolation(r7)
                float r7 = r7 * r8
                int r7 = java.lang.Math.round(r7)
                int r8 = java.lang.Integer.signum(r2)
                int r9 = r10.getTop()
                int r9 = r9 + r7
                int r9 = r9 * r8
                goto L92
            L8f:
                int r9 = r9 + r3
                goto L2b
            L91:
                r9 = r2
            L92:
                Ye.g r7 = r0.f26968a
                if (r7 == 0) goto L9b
                boolean r7 = r7.b(r9)
                goto L9e
            L9b:
                r0.f26969b = r9
                r7 = r6
            L9e:
                int r8 = r5 - r2
                int r9 = r2 - r9
                r0.f54246k = r9
                if (r7 == 0) goto L144
                r9 = r6
            La7:
                int r10 = r4.getChildCount()
                if (r9 >= r10) goto L144
                android.view.View r10 = r4.getChildAt(r9)
                android.view.ViewGroup$LayoutParams r10 = r10.getLayoutParams()
                com.google.android.material.appbar.AppBarLayout$e r10 = (com.google.android.material.appbar.AppBarLayout.e) r10
                com.google.android.material.appbar.AppBarLayout$d r11 = r10.f54258b
                if (r11 == 0) goto L13c
                int r10 = r10.f54257a
                r10 = r10 & r3
                if (r10 == 0) goto L13c
                android.view.View r10 = r4.getChildAt(r9)
                int r12 = r0.x()
                float r12 = (float) r12
                android.graphics.Rect r13 = r11.f54255a
                r10.getDrawingRect(r13)
                r4.offsetDescendantRectToMyCoords(r10, r13)
                int r14 = r4.getTopInset()
                int r14 = -r14
                r13.offset(r6, r14)
                int r14 = r13.top
                float r14 = (float) r14
                float r12 = java.lang.Math.abs(r12)
                float r14 = r14 - r12
                r12 = 0
                int r15 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
                if (r15 > 0) goto L12d
                int r15 = r13.height()
                float r15 = (float) r15
                float r15 = r14 / r15
                float r15 = java.lang.Math.abs(r15)
                r16 = r3
                r3 = 1065353216(0x3f800000, float:1.0)
                float r12 = Bd.c.e(r15, r12, r3)
                float r14 = -r14
                float r12 = r3 - r12
                float r12 = r12 * r12
                float r3 = r3 - r12
                int r12 = r13.height()
                float r12 = (float) r12
                r13 = 1050253722(0x3e99999a, float:0.3)
                float r12 = r12 * r13
                float r12 = r12 * r3
                float r14 = r14 - r12
                r10.setTranslationY(r14)
                android.graphics.Rect r3 = r11.f54256b
                r10.getDrawingRect(r3)
                float r11 = -r14
                int r11 = (int) r11
                r3.offset(r6, r11)
                int r11 = r3.height()
                float r11 = (float) r11
                int r11 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
                if (r11 < 0) goto L124
                r11 = 4
                r10.setVisibility(r11)
                goto L127
            L124:
                r10.setVisibility(r6)
            L127:
                java.util.WeakHashMap<android.view.View, x2.Q> r11 = p468x2.E.f82782a
                r10.setClipBounds(r3)
                goto L13e
            L12d:
                r16 = r3
                java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
                r3 = 0
                r10.setClipBounds(r3)
                r10.setTranslationY(r12)
                r10.setVisibility(r6)
                goto L13e
            L13c:
                r16 = r3
            L13e:
                int r9 = r9 + 1
                r3 = r16
                goto La7
            L144:
                r16 = r3
                if (r7 != 0) goto L14f
                boolean r3 = r4.f54237e
                if (r3 == 0) goto L14f
                r1.c(r4)
            L14f:
                int r3 = r0.x()
                r4.e(r3)
                if (r2 >= r5) goto L15a
                r3 = -1
                goto L15c
            L15a:
                r3 = r16
            L15c:
                N(r1, r4, r2, r3, r6)
                r6 = r8
                goto L163
            L161:
                r0.f54246k = r6
            L163:
                java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
                android.view.View$AccessibilityDelegate r2 = x2.E.i.a(r1)
                if (r2 == 0) goto L16c
                return r6
            L16c:
                com.google.android.material.appbar.b r2 = new com.google.android.material.appbar.b
                r2.<init>(r1, r0, r4)
                p468x2.E.k(r1, r2)
                return r6
        }

        public final void H(androidx.coordinatorlayout.widget.CoordinatorLayout r5, com.google.android.material.appbar.AppBarLayout r6, int r7) {
                r4 = this;
                int r0 = r4.y()
                int r0 = r0 - r7
                int r0 = java.lang.Math.abs(r0)
                r1 = 0
                float r2 = java.lang.Math.abs(r1)
                int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                if (r1 <= 0) goto L1e
                float r0 = (float) r0
                float r0 = r0 / r2
                r1 = 1148846080(0x447a0000, float:1000.0)
                float r0 = r0 * r1
                int r0 = java.lang.Math.round(r0)
                int r0 = r0 * 3
                goto L2c
            L1e:
                float r0 = (float) r0
                int r1 = r6.getHeight()
                float r1 = (float) r1
                float r0 = r0 / r1
                r1 = 1065353216(0x3f800000, float:1.0)
                float r0 = r0 + r1
                r1 = 1125515264(0x43160000, float:150.0)
                float r0 = r0 * r1
                int r0 = (int) r0
            L2c:
                int r1 = r4.y()
                if (r1 != r7) goto L42
                android.animation.ValueAnimator r5 = r4.f54247x
                if (r5 == 0) goto L41
                boolean r5 = r5.isRunning()
                if (r5 == 0) goto L41
                android.animation.ValueAnimator r4 = r4.f54247x
                r4.cancel()
            L41:
                return
            L42:
                android.animation.ValueAnimator r2 = r4.f54247x
                if (r2 != 0) goto L5d
                android.animation.ValueAnimator r2 = new android.animation.ValueAnimator
                r2.<init>()
                r4.f54247x = r2
                android.view.animation.DecelerateInterpolator r3 = Xe.b.f26359e
                r2.setInterpolator(r3)
                android.animation.ValueAnimator r2 = r4.f54247x
                com.google.android.material.appbar.a r3 = new com.google.android.material.appbar.a
                r3.<init>(r5, r4, r6)
                r2.addUpdateListener(r3)
                goto L60
            L5d:
                r2.cancel()
            L60:
                android.animation.ValueAnimator r5 = r4.f54247x
                r6 = 600(0x258, float:8.41E-43)
                int r6 = java.lang.Math.min(r0, r6)
                long r2 = (long) r6
                r5.setDuration(r2)
                android.animation.ValueAnimator r5 = r4.f54247x
                int[] r6 = new int[]{r1, r7}
                r5.setIntValues(r6)
                android.animation.ValueAnimator r4 = r4.f54247x
                r4.start()
                return
        }

        public final void J(androidx.coordinatorlayout.widget.CoordinatorLayout r9, com.google.android.material.appbar.AppBarLayout r10, android.view.View r11, int r12, int[] r13) {
                r8 = this;
                if (r12 == 0) goto L2b
                if (r12 >= 0) goto L11
                int r0 = r10.getTotalScrollRange()
                int r0 = -r0
                int r1 = r10.getDownNestedPreScrollRange()
                int r1 = r1 + r0
            Le:
                r6 = r0
                r7 = r1
                goto L18
            L11:
                int r0 = r10.getUpNestedPreScrollRange()
                int r0 = -r0
                r1 = 0
                goto Le
            L18:
                if (r6 == r7) goto L2b
                int r0 = r8.y()
                int r5 = r0 - r12
                r2 = r8
                r3 = r9
                r4 = r10
                int r8 = r2.E(r3, r4, r5, r6, r7)
                r9 = 1
                r13[r9] = r8
                goto L2c
            L2b:
                r4 = r10
            L2c:
                boolean r8 = r4.f54243x
                if (r8 == 0) goto L37
                boolean r8 = r4.h(r11)
                r4.g(r8)
            L37:
                return
        }

        public boolean K(androidx.coordinatorlayout.widget.CoordinatorLayout r1, T r2, android.view.View r3, android.view.View r4, int r5, int r6) {
                r0 = this;
                r4 = r5 & 2
                if (r4 == 0) goto L1f
                boolean r4 = r2.f54243x
                if (r4 != 0) goto L1d
                int r4 = r2.getTotalScrollRange()
                if (r4 == 0) goto L1f
                int r1 = r1.getHeight()
                int r3 = r3.getHeight()
                int r1 = r1 - r3
                int r2 = r2.getHeight()
                if (r1 > r2) goto L1f
            L1d:
                r1 = 1
                goto L20
            L1f:
                r1 = 0
            L20:
                if (r1 == 0) goto L29
                android.animation.ValueAnimator r2 = r0.f54247x
                if (r2 == 0) goto L29
                r2.cancel()
            L29:
                r2 = 0
                r0.f54245H = r2
                r0.l = r6
                return r1
        }

        public final com.google.android.material.appbar.AppBarLayout.BaseBehavior.a L(android.os.Parcelable r8, T r9) {
                r7 = this;
                r0 = 1
                int r7 = r7.x()
                int r1 = r9.getChildCount()
                r2 = 0
                r3 = r2
            Lb:
                if (r3 >= r1) goto L5c
                android.view.View r4 = r9.getChildAt(r3)
                int r5 = r4.getBottom()
                int r5 = r5 + r7
                int r6 = r4.getTop()
                int r6 = r6 + r7
                if (r6 > 0) goto L5a
                if (r5 < 0) goto L5a
                com.google.android.material.appbar.AppBarLayout$BaseBehavior$a r1 = new com.google.android.material.appbar.AppBarLayout$BaseBehavior$a
                if (r8 != 0) goto L25
                G2.a$a r8 = G2.a.f4541b
            L25:
                r1.<init>(r8)
                if (r7 != 0) goto L2c
                r8 = r0
                goto L2d
            L2c:
                r8 = r2
            L2d:
                r1.f54250d = r8
                if (r8 != 0) goto L3a
                int r7 = -r7
                int r8 = r9.getTotalScrollRange()
                if (r7 < r8) goto L3a
                r7 = r0
                goto L3b
            L3a:
                r7 = r2
            L3b:
                r1.f54249c = r7
                r1.f54251e = r3
                java.util.WeakHashMap<android.view.View, x2.Q> r7 = p468x2.E.f82782a
                int r7 = r4.getMinimumHeight()
                int r8 = r9.getTopInset()
                int r8 = r8 + r7
                if (r5 != r8) goto L4d
                goto L4e
            L4d:
                r0 = r2
            L4e:
                r1.f54253g = r0
                float r7 = (float) r5
                int r8 = r4.getHeight()
                float r8 = (float) r8
                float r7 = r7 / r8
                r1.f54252f = r7
                return r1
            L5a:
                int r3 = r3 + r0
                goto Lb
            L5c:
                r7 = 0
                return r7
        }

        public final void M(androidx.coordinatorlayout.widget.CoordinatorLayout r14, T r15) {
                r13 = this;
                r0 = 5
                r1 = 2
                r2 = 17
                int r3 = r15.getTopInset()
                int r4 = r15.getPaddingTop()
                int r4 = r4 + r3
                int r3 = r13.y()
                int r3 = r3 - r4
                int r5 = r15.getChildCount()
                r6 = 0
                r7 = r6
            L18:
                r8 = 32
                if (r7 >= r5) goto L42
                android.view.View r9 = r15.getChildAt(r7)
                int r10 = r9.getTop()
                int r11 = r9.getBottom()
                android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
                com.google.android.material.appbar.AppBarLayout$e r9 = (com.google.android.material.appbar.AppBarLayout.e) r9
                int r12 = r9.f54257a
                r12 = r12 & r8
                if (r12 != r8) goto L39
                int r12 = r9.topMargin
                int r10 = r10 - r12
                int r9 = r9.bottomMargin
                int r11 = r11 + r9
            L39:
                int r9 = -r3
                if (r10 > r9) goto L3f
                if (r11 < r9) goto L3f
                goto L43
            L3f:
                int r7 = r7 + 1
                goto L18
            L42:
                r7 = -1
            L43:
                if (r7 < 0) goto Lad
                android.view.View r5 = r15.getChildAt(r7)
                android.view.ViewGroup$LayoutParams r9 = r5.getLayoutParams()
                com.google.android.material.appbar.AppBarLayout$e r9 = (com.google.android.material.appbar.AppBarLayout.e) r9
                int r10 = r9.f54257a
                r11 = r10 & 17
                if (r11 != r2) goto Lad
                int r2 = r5.getTop()
                int r2 = -r2
                int r11 = r5.getBottom()
                int r11 = -r11
                if (r7 != 0) goto L74
                java.util.WeakHashMap<android.view.View, x2.Q> r7 = p468x2.E.f82782a
                boolean r7 = r15.getFitsSystemWindows()
                if (r7 == 0) goto L74
                boolean r7 = r5.getFitsSystemWindows()
                if (r7 == 0) goto L74
                int r7 = r15.getTopInset()
                int r2 = r2 - r7
            L74:
                r7 = r10 & 2
                if (r7 != r1) goto L80
                java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
                int r0 = r5.getMinimumHeight()
                int r11 = r11 + r0
                goto L90
            L80:
                r7 = r10 & 5
                if (r7 != r0) goto L90
                java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
                int r0 = r5.getMinimumHeight()
                int r0 = r0 + r11
                if (r3 >= r0) goto L8f
                r2 = r0
                goto L90
            L8f:
                r11 = r0
            L90:
                r0 = r10 & 32
                if (r0 != r8) goto L9a
                int r0 = r9.topMargin
                int r2 = r2 + r0
                int r0 = r9.bottomMargin
                int r11 = r11 - r0
            L9a:
                int r0 = r11 + r2
                int r0 = r0 / r1
                if (r3 >= r0) goto La0
                r2 = r11
            La0:
                int r2 = r2 + r4
                int r0 = r15.getTotalScrollRange()
                int r0 = -r0
                int r0 = Bd.c.f(r2, r0, r6)
                r13.H(r14, r15, r0)
            Lad:
                return
        }

        @Override // Ye.f, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean m(androidx.coordinatorlayout.widget.CoordinatorLayout r5, android.view.View r6, int r7) {
                r4 = this;
                com.google.android.material.appbar.AppBarLayout r6 = (com.google.android.material.appbar.AppBarLayout) r6
                super.m(r5, r6, r7)
                int r7 = r6.getPendingAction()
                com.google.android.material.appbar.AppBarLayout$BaseBehavior$a r0 = r4.f54248y
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L5a
                r3 = r7 & 8
                if (r3 != 0) goto L5a
                boolean r7 = r0.f54249c
                if (r7 == 0) goto L20
                int r7 = r6.getTotalScrollRange()
                int r7 = -r7
                r4.F(r5, r6, r7)
                goto L82
            L20:
                boolean r7 = r0.f54250d
                if (r7 == 0) goto L28
                r4.F(r5, r6, r1)
                goto L82
            L28:
                int r7 = r0.f54251e
                android.view.View r7 = r6.getChildAt(r7)
                int r0 = r7.getBottom()
                int r0 = -r0
                com.google.android.material.appbar.AppBarLayout$BaseBehavior$a r3 = r4.f54248y
                boolean r3 = r3.f54253g
                if (r3 == 0) goto L46
                java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
                int r7 = r7.getMinimumHeight()
                int r3 = r6.getTopInset()
                int r3 = r3 + r7
                int r3 = r3 + r0
                goto L56
            L46:
                int r7 = r7.getHeight()
                float r7 = (float) r7
                com.google.android.material.appbar.AppBarLayout$BaseBehavior$a r3 = r4.f54248y
                float r3 = r3.f54252f
                float r7 = r7 * r3
                int r7 = java.lang.Math.round(r7)
                int r3 = r7 + r0
            L56:
                r4.F(r5, r6, r3)
                goto L82
            L5a:
                if (r7 == 0) goto L82
                r0 = r7 & 4
                if (r0 == 0) goto L62
                r0 = r2
                goto L63
            L62:
                r0 = r1
            L63:
                r3 = r7 & 2
                if (r3 == 0) goto L76
                int r7 = r6.getUpNestedPreScrollRange()
                int r7 = -r7
                if (r0 == 0) goto L72
                r4.H(r5, r6, r7)
                goto L82
            L72:
                r4.F(r5, r6, r7)
                goto L82
            L76:
                r7 = r7 & r2
                if (r7 == 0) goto L82
                if (r0 == 0) goto L7f
                r4.H(r5, r6, r1)
                goto L82
            L7f:
                r4.F(r5, r6, r1)
            L82:
                r6.f54238f = r1
                r7 = 0
                r4.f54248y = r7
                int r7 = r4.x()
                int r0 = r6.getTotalScrollRange()
                int r0 = -r0
                int r7 = Bd.c.f(r7, r0, r1)
                Ye.g r0 = r4.f26968a
                if (r0 == 0) goto L9c
                r0.b(r7)
                goto L9e
            L9c:
                r4.f26969b = r7
            L9e:
                int r7 = r4.x()
                N(r5, r6, r7, r1, r2)
                int r7 = r4.x()
                r6.e(r7)
                java.util.WeakHashMap<android.view.View, x2.Q> r7 = p468x2.E.f82782a
                android.view.View$AccessibilityDelegate r7 = x2.E.i.a(r5)
                if (r7 == 0) goto Lb5
                return r2
            Lb5:
                com.google.android.material.appbar.b r7 = new com.google.android.material.appbar.b
                r7.<init>(r5, r4, r6)
                p468x2.E.k(r5, r7)
                return r2
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean n(androidx.coordinatorlayout.widget.CoordinatorLayout r2, android.view.View r3, int r4, int r5, int r6) {
                r1 = this;
                com.google.android.material.appbar.AppBarLayout r3 = (com.google.android.material.appbar.AppBarLayout) r3
                android.view.ViewGroup$LayoutParams r1 = r3.getLayoutParams()
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r1 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r1
                int r1 = r1.height
                r6 = -2
                r0 = 0
                if (r1 != r6) goto L17
                int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r0)
                r2.r(r4, r5, r1, r3)
                r1 = 1
                return r1
            L17:
                return r0
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final /* bridge */ /* synthetic */ void p(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, android.view.View r3, int r4, int r5, int[] r6, int r7) {
                r0 = this;
                com.google.android.material.appbar.AppBarLayout r2 = (com.google.android.material.appbar.AppBarLayout) r2
                r4 = r5
                r5 = r6
                r0.J(r1, r2, r3, r4, r5)
                return
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void q(androidx.coordinatorlayout.widget.CoordinatorLayout r7, android.view.View r8, int r9, int r10, int r11, int[] r12) {
                r6 = this;
                r2 = r8
                com.google.android.material.appbar.AppBarLayout r2 = (com.google.android.material.appbar.AppBarLayout) r2
                if (r11 >= 0) goto L1b
                int r8 = r2.getDownNestedScrollRange()
                int r4 = -r8
                int r8 = r6.y()
                int r3 = r8 - r11
                r5 = 0
                r0 = r6
                r1 = r7
                int r6 = r0.E(r1, r2, r3, r4, r5)
                r7 = 1
                r12[r7] = r6
                goto L1d
            L1b:
                r0 = r6
                r1 = r7
            L1d:
                if (r11 != 0) goto L30
                java.util.WeakHashMap<android.view.View, x2.Q> r6 = p468x2.E.f82782a
                android.view.View$AccessibilityDelegate r6 = x2.E.i.a(r1)
                if (r6 == 0) goto L28
                goto L30
            L28:
                com.google.android.material.appbar.b r6 = new com.google.android.material.appbar.b
                r6.<init>(r1, r0, r2)
                p468x2.E.k(r1, r6)
            L30:
                return
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void s(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, android.os.Parcelable r3) {
                r0 = this;
                com.google.android.material.appbar.AppBarLayout r2 = (com.google.android.material.appbar.AppBarLayout) r2
                boolean r1 = r3 instanceof com.google.android.material.appbar.AppBarLayout.BaseBehavior.a
                if (r1 == 0) goto Lb
                com.google.android.material.appbar.AppBarLayout$BaseBehavior$a r3 = (com.google.android.material.appbar.AppBarLayout.BaseBehavior.a) r3
                r0.f54248y = r3
                return
            Lb:
                r1 = 0
                r0.f54248y = r1
                return
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final android.os.Parcelable t(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2) {
                r0 = this;
                com.google.android.material.appbar.AppBarLayout r2 = (com.google.android.material.appbar.AppBarLayout) r2
                android.view.AbsSavedState r1 = android.view.View.BaseSavedState.EMPTY_STATE
                com.google.android.material.appbar.AppBarLayout$BaseBehavior$a r0 = r0.L(r1, r2)
                if (r0 != 0) goto Lb
                return r1
            Lb:
                return r0
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean u(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, android.view.View r3, android.view.View r4, int r5, int r6) {
                r0 = this;
                com.google.android.material.appbar.AppBarLayout r2 = (com.google.android.material.appbar.AppBarLayout) r2
                boolean r0 = r0.K(r1, r2, r3, r4, r5, r6)
                return r0
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void v(androidx.coordinatorlayout.widget.CoordinatorLayout r2, android.view.View r3, android.view.View r4, int r5) {
                r1 = this;
                com.google.android.material.appbar.AppBarLayout r3 = (com.google.android.material.appbar.AppBarLayout) r3
                int r0 = r1.l
                if (r0 == 0) goto L9
                r0 = 1
                if (r5 != r0) goto L17
            L9:
                r1.M(r2, r3)
                boolean r2 = r3.f54243x
                if (r2 == 0) goto L17
                boolean r2 = r3.h(r4)
                r3.g(r2)
            L17:
                java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
                r2.<init>(r4)
                r1.f54245H = r2
                return
        }

        @Override // Ye.f
        public final int y() {
                r1 = this;
                int r0 = r1.x()
                int r1 = r1.f54246k
                int r0 = r0 + r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Behavior extends com.google.android.material.appbar.AppBarLayout.BaseBehavior<com.google.android.material.appbar.AppBarLayout> {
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
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class ScrollingViewBehavior extends Ye.e {
        public ScrollingViewBehavior() {
                r0 = this;
                r0.<init>()
                return
        }

        public ScrollingViewBehavior(android.content.Context r2, android.util.AttributeSet r3) {
                r1 = this;
                r1.<init>(r2, r3)
                int[] r0 = We.a.f25019O
                android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r3, r0)
                r3 = 0
                int r3 = r2.getDimensionPixelSize(r3, r3)
                r1.f26967f = r3
                r2.recycle()
                return
        }

        @Override // Ye.e
        public final com.google.android.material.appbar.AppBarLayout A(java.util.List r4) {
                r3 = this;
                int r3 = r4.size()
                r0 = 0
            L5:
                if (r0 >= r3) goto L17
                java.lang.Object r1 = r4.get(r0)
                android.view.View r1 = (android.view.View) r1
                boolean r2 = r1 instanceof com.google.android.material.appbar.AppBarLayout
                if (r2 == 0) goto L14
                com.google.android.material.appbar.AppBarLayout r1 = (com.google.android.material.appbar.AppBarLayout) r1
                return r1
            L14:
                int r0 = r0 + 1
                goto L5
            L17:
                r3 = 0
                return r3
        }

        @Override // Ye.e
        public final float B(android.view.View r4) {
                r3 = this;
                boolean r3 = r4 instanceof com.google.android.material.appbar.AppBarLayout
                r0 = 0
                if (r3 == 0) goto L34
                com.google.android.material.appbar.AppBarLayout r4 = (com.google.android.material.appbar.AppBarLayout) r4
                int r3 = r4.getTotalScrollRange()
                int r1 = r4.getDownNestedPreScrollRange()
                android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r4
                androidx.coordinatorlayout.widget.CoordinatorLayout$c r4 = r4.f30459a
                boolean r2 = r4 instanceof com.google.android.material.appbar.AppBarLayout.BaseBehavior
                if (r2 == 0) goto L22
                com.google.android.material.appbar.AppBarLayout$BaseBehavior r4 = (com.google.android.material.appbar.AppBarLayout.BaseBehavior) r4
                int r4 = r4.y()
                goto L23
            L22:
                r4 = 0
            L23:
                if (r1 == 0) goto L2a
                int r2 = r3 + r4
                if (r2 > r1) goto L2a
                return r0
            L2a:
                int r3 = r3 - r1
                if (r3 == 0) goto L34
                float r4 = (float) r4
                float r3 = (float) r3
                float r4 = r4 / r3
                r3 = 1065353216(0x3f800000, float:1.0)
                float r4 = r4 + r3
                return r4
            L34:
                return r0
        }

        @Override // Ye.e
        public final int C(android.view.View r1) {
                r0 = this;
                boolean r0 = r1 instanceof com.google.android.material.appbar.AppBarLayout
                if (r0 == 0) goto Lb
                com.google.android.material.appbar.AppBarLayout r1 = (com.google.android.material.appbar.AppBarLayout) r1
                int r0 = r1.getTotalScrollRange()
                return r0
            Lb:
                int r0 = r1.getMeasuredHeight()
                return r0
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean g(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, android.view.View r3) {
                r0 = this;
                boolean r0 = r3 instanceof com.google.android.material.appbar.AppBarLayout
                return r0
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean i(androidx.coordinatorlayout.widget.CoordinatorLayout r4, android.view.View r5, android.view.View r6) {
                r3 = this;
                android.view.ViewGroup$LayoutParams r4 = r6.getLayoutParams()
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r4
                androidx.coordinatorlayout.widget.CoordinatorLayout$c r4 = r4.f30459a
                boolean r0 = r4 instanceof com.google.android.material.appbar.AppBarLayout.BaseBehavior
                r1 = 0
                if (r0 == 0) goto L37
                com.google.android.material.appbar.AppBarLayout$BaseBehavior r4 = (com.google.android.material.appbar.AppBarLayout.BaseBehavior) r4
                int r0 = r6.getBottom()
                int r2 = r5.getTop()
                int r0 = r0 - r2
                int r4 = r4.f54246k
                int r0 = r0 + r4
                int r4 = r3.f26966e
                int r0 = r0 + r4
                int r4 = r3.f26967f
                if (r4 != 0) goto L24
                r3 = r1
                goto L31
            L24:
                float r4 = r3.B(r6)
                int r3 = r3.f26967f
                float r2 = (float) r3
                float r4 = r4 * r2
                int r4 = (int) r4
                int r3 = Bd.c.f(r4, r1, r3)
            L31:
                int r0 = r0 - r3
                java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
                r5.offsetTopAndBottom(r0)
            L37:
                boolean r3 = r6 instanceof com.google.android.material.appbar.AppBarLayout
                if (r3 == 0) goto L48
                com.google.android.material.appbar.AppBarLayout r6 = (com.google.android.material.appbar.AppBarLayout) r6
                boolean r3 = r6.f54243x
                if (r3 == 0) goto L48
                boolean r3 = r6.h(r5)
                r6.g(r3)
            L48:
                return r1
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void j(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2) {
                r0 = this;
                boolean r0 = r2 instanceof com.google.android.material.appbar.AppBarLayout
                if (r0 == 0) goto L8
                r0 = 0
                p468x2.E.k(r1, r0)
            L8:
                return
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean r(androidx.coordinatorlayout.widget.CoordinatorLayout r7, android.view.View r8, android.graphics.Rect r9, boolean r10) {
                r6 = this;
                java.util.List r0 = r7.e(r8)
                int r1 = r0.size()
                r2 = 0
                r3 = r2
            La:
                if (r3 >= r1) goto L1c
                java.lang.Object r4 = r0.get(r3)
                android.view.View r4 = (android.view.View) r4
                boolean r5 = r4 instanceof com.google.android.material.appbar.AppBarLayout
                if (r5 == 0) goto L19
                com.google.android.material.appbar.AppBarLayout r4 = (com.google.android.material.appbar.AppBarLayout) r4
                goto L1d
            L19:
                int r3 = r3 + 1
                goto La
            L1c:
                r4 = 0
            L1d:
                if (r4 == 0) goto L49
                android.graphics.Rect r0 = new android.graphics.Rect
                r0.<init>(r9)
                int r9 = r8.getLeft()
                int r8 = r8.getTop()
                r0.offset(r9, r8)
                int r8 = r7.getWidth()
                int r7 = r7.getHeight()
                android.graphics.Rect r6 = r6.f26964c
                r6.set(r2, r2, r8, r7)
                boolean r6 = r6.contains(r0)
                if (r6 != 0) goto L49
                r6 = 1
                r7 = r10 ^ 1
                r4.f(r2, r7, r6)
                return r6
            L49:
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements p468x2.InterfaceC6773q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.appbar.AppBarLayout f54254a;

        public a(com.google.android.material.appbar.AppBarLayout r1) {
                r0 = this;
                r0.<init>()
                r0.f54254a = r1
                return
        }

        @Override // p468x2.InterfaceC6773q
        public final p468x2.V f(android.view.View r2, p468x2.V r3) {
                r1 = this;
                com.google.android.material.appbar.AppBarLayout r1 = r1.f54254a
                java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
                boolean r2 = r1.getFitsSystemWindows()
                if (r2 == 0) goto Lc
                r2 = r3
                goto Ld
            Lc:
                r2 = 0
            Ld:
                x2.V r0 = r1.f54239g
                boolean r0 = java.util.Objects.equals(r0, r2)
                if (r0 != 0) goto L2c
                r1.f54239g = r2
                android.graphics.drawable.Drawable r2 = r1.f54230a0
                r0 = 1
                if (r2 == 0) goto L24
                int r2 = r1.getTopInset()
                if (r2 <= 0) goto L24
                r2 = r0
                goto L25
            L24:
                r2 = 0
            L25:
                r2 = r2 ^ r0
                r1.setWillNotDraw(r2)
                r1.requestLayout()
            L2c:
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<T extends com.google.android.material.appbar.AppBarLayout> {
        void p(T r1, int r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends com.google.android.material.appbar.AppBarLayout.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.Rect f54255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.graphics.Rect f54256b;

        public d() {
                r1 = this;
                r1.<init>()
                android.graphics.Rect r0 = new android.graphics.Rect
                r0.<init>()
                r1.f54255a = r0
                android.graphics.Rect r0 = new android.graphics.Rect
                r0.<init>()
                r1.f54256b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends android.widget.LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f54257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.google.android.material.appbar.AppBarLayout.d f54258b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.view.animation.Interpolator f54259c;
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f {
        void a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface g extends com.google.android.material.appbar.AppBarLayout.b<com.google.android.material.appbar.AppBarLayout> {
    }

    public AppBarLayout(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public AppBarLayout(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130968649(0x7f040049, float:1.7545958E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public AppBarLayout(android.content.Context r11, android.util.AttributeSet r12, int r13) {
            r10 = this;
            r0 = 2132083917(0x7f1504cd, float:1.980799E38)
            android.content.Context r11 = If.a.a(r11, r12, r13, r0)
            r10.<init>(r11, r12, r13)
            r11 = -1
            r10.f54231b = r11
            r10.f54233c = r11
            r10.f54235d = r11
            r0 = 0
            r10.f54238f = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r10.f54225T = r1
            android.content.Context r2 = r10.getContext()
            r1 = 1
            r10.setOrientation(r1)
            android.view.ViewOutlineProvider r3 = r10.getOutlineProvider()
            android.view.ViewOutlineProvider r4 = android.view.ViewOutlineProvider.BACKGROUND
            if (r3 != r4) goto L30
            android.view.ViewOutlineProvider r3 = android.view.ViewOutlineProvider.BOUNDS
            r10.setOutlineProvider(r3)
        L30:
            android.content.Context r4 = r10.getContext()
            int[] r6 = Ye.h.f26974a
            int[] r9 = new int[r0]
            r8 = 2132083917(0x7f1504cd, float:1.980799E38)
            r5 = r12
            r7 = r13
            android.content.res.TypedArray r12 = p365rf.x.d(r4, r5, r6, r7, r8, r9)
            r3 = r5
            r5 = r7
            boolean r13 = r12.hasValue(r0)     // Catch: java.lang.Throwable -> L55
            if (r13 == 0) goto L59
            int r13 = r12.getResourceId(r0, r0)     // Catch: java.lang.Throwable -> L55
            android.animation.StateListAnimator r13 = android.animation.AnimatorInflater.loadStateListAnimator(r4, r13)     // Catch: java.lang.Throwable -> L55
            r10.setStateListAnimator(r13)     // Catch: java.lang.Throwable -> L55
            goto L59
        L55:
            r0 = move-exception
            r10 = r0
            goto L154
        L59:
            r12.recycle()
            int[] r4 = We.a.f25031a
            r6 = 2132083917(0x7f1504cd, float:1.980799E38)
            int[] r7 = new int[r0]
            android.content.res.TypedArray r12 = p365rf.x.d(r2, r3, r4, r5, r6, r7)
            android.graphics.drawable.Drawable r13 = r12.getDrawable(r0)
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            r10.setBackground(r13)
            r13 = 6
            android.content.res.ColorStateList r6 = p480xf.c.a(r2, r12, r13)
            if (r6 == 0) goto L79
            r13 = r1
            goto L7a
        L79:
            r13 = r0
        L7a:
            r10.f54222L = r13
            android.graphics.drawable.Drawable r13 = r10.getBackground()
            android.content.res.ColorStateList r5 = p284nf.a.a(r13)
            if (r5 == 0) goto Lcb
            Bf.g r7 = new Bf.g
            r7.<init>()
            r7.m(r5)
            if (r6 == 0) goto Lbc
            android.content.Context r13 = r10.getContext()
            r3 = 2130968955(0x7f04017b, float:1.7546578E38)
            android.util.TypedValue r3 = p480xf.b.a(r13, r3)
            if (r3 == 0) goto Lae
            int r4 = r3.resourceId
            if (r4 == 0) goto La6
            int r13 = r13.getColor(r4)
            goto La8
        La6:
            int r13 = r3.data
        La8:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
        Lac:
            r8 = r13
            goto Lb0
        Lae:
            r13 = 0
            goto Lac
        Lb0:
            Ye.a r3 = new Ye.a
            r4 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            r4.f54224Q = r3
            r4.setBackground(r7)
            goto Lcc
        Lbc:
            r4 = r10
            r7.k(r2)
            Ye.b r10 = new Ye.b
            r10.<init>(r4, r7)
            r4.f54224Q = r10
            r4.setBackground(r7)
            goto Lcc
        Lcb:
            r4 = r10
        Lcc:
            android.content.res.Resources r10 = r4.getResources()
            r13 = 2131427330(0x7f0b0002, float:1.8476273E38)
            int r10 = r10.getInteger(r13)
            r13 = 2130969608(0x7f040408, float:1.7547903E38)
            int r10 = p404tf.k.c(r2, r13, r10)
            long r5 = (long) r10
            r4.f54226U = r5
            android.view.animation.LinearInterpolator r10 = Xe.b.f26355a
            r13 = 2130969626(0x7f04041a, float:1.754794E38)
            android.animation.TimeInterpolator r10 = p404tf.k.d(r2, r13, r10)
            r4.f54227V = r10
            r10 = 4
            boolean r13 = r12.hasValue(r10)
            if (r13 == 0) goto Lfa
            boolean r10 = r12.getBoolean(r10, r0)
            r4.f(r10, r0, r0)
        Lfa:
            r10 = 3
            boolean r13 = r12.hasValue(r10)
            if (r13 == 0) goto L109
            int r10 = r12.getDimensionPixelSize(r10, r0)
            float r10 = (float) r10
            Ye.h.a(r4, r10)
        L109:
            r10 = 2
            boolean r13 = r12.hasValue(r10)
            if (r13 == 0) goto L117
            boolean r10 = r12.getBoolean(r10, r0)
            r4.setKeyboardNavigationCluster(r10)
        L117:
            boolean r10 = r12.hasValue(r1)
            if (r10 == 0) goto L124
            boolean r10 = r12.getBoolean(r1, r0)
            r4.setTouchscreenBlocksFocus(r10)
        L124:
            android.content.res.Resources r10 = r4.getResources()
            r13 = 2131165417(0x7f0700e9, float:1.794505E38)
            float r10 = r10.getDimension(r13)
            r4.f54234c0 = r10
            r10 = 5
            boolean r10 = r12.getBoolean(r10, r0)
            r4.f54243x = r10
            r10 = 7
            int r10 = r12.getResourceId(r10, r11)
            r4.f54244y = r10
            r10 = 8
            android.graphics.drawable.Drawable r10 = r12.getDrawable(r10)
            r4.setStatusBarForeground(r10)
            r12.recycle()
            com.google.android.material.appbar.AppBarLayout$a r10 = new com.google.android.material.appbar.AppBarLayout$a
            r10.<init>(r4)
            x2.E.d.m(r4, r10)
            return
        L154:
            r12.recycle()
            throw r10
    }

    public static com.google.android.material.appbar.AppBarLayout.e c(android.view.ViewGroup.LayoutParams r2) {
            boolean r0 = r2 instanceof android.widget.LinearLayout.LayoutParams
            r1 = 1
            if (r0 == 0) goto Lf
            com.google.android.material.appbar.AppBarLayout$e r0 = new com.google.android.material.appbar.AppBarLayout$e
            android.widget.LinearLayout$LayoutParams r2 = (android.widget.LinearLayout.LayoutParams) r2
            r0.<init>(r2)
            r0.f54257a = r1
            return r0
        Lf:
            boolean r0 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L1d
            com.google.android.material.appbar.AppBarLayout$e r0 = new com.google.android.material.appbar.AppBarLayout$e
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            r0.<init>(r2)
            r0.f54257a = r1
            return r0
        L1d:
            com.google.android.material.appbar.AppBarLayout$e r0 = new com.google.android.material.appbar.AppBarLayout$e
            r0.<init>(r2)
            r0.f54257a = r1
            return r0
    }

    public final void a(com.google.android.material.appbar.AppBarLayout.g r2) {
            r1 = this;
            java.util.ArrayList r0 = r1.f54240h
            if (r0 != 0) goto Lb
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f54240h = r0
        Lb:
            if (r2 == 0) goto L1a
            java.util.ArrayList r0 = r1.f54240h
            boolean r0 = r0.contains(r2)
            if (r0 != 0) goto L1a
            java.util.ArrayList r1 = r1.f54240h
            r1.add(r2)
        L1a:
            return
    }

    public final com.google.android.material.appbar.AppBarLayout.e b(android.util.AttributeSet r5) {
            r4 = this;
            com.google.android.material.appbar.AppBarLayout$e r0 = new com.google.android.material.appbar.AppBarLayout$e
            android.content.Context r4 = r4.getContext()
            r0.<init>(r4, r5)
            r1 = 1
            r0.f54257a = r1
            int[] r2 = We.a.f25033b
            android.content.res.TypedArray r5 = r4.obtainStyledAttributes(r5, r2)
            r2 = 0
            int r3 = r5.getInt(r1, r2)
            r0.f54257a = r3
            int r3 = r5.getInt(r2, r2)
            if (r3 == r1) goto L21
            r1 = 0
            goto L26
        L21:
            com.google.android.material.appbar.AppBarLayout$d r1 = new com.google.android.material.appbar.AppBarLayout$d
            r1.<init>()
        L26:
            r0.f54258b = r1
            r1 = 2
            boolean r3 = r5.hasValue(r1)
            if (r3 == 0) goto L39
            int r1 = r5.getResourceId(r1, r2)
            android.view.animation.Interpolator r4 = android.view.animation.AnimationUtils.loadInterpolator(r4, r1)
            r0.f54259c = r4
        L39:
            r5.recycle()
            return r0
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(android.view.ViewGroup.LayoutParams r1) {
            r0 = this;
            boolean r0 = r1 instanceof com.google.android.material.appbar.AppBarLayout.e
            return r0
    }

    public final void d() {
            r3 = this;
            com.google.android.material.appbar.AppBarLayout$Behavior r0 = r3.f54236d0
            r1 = -1
            if (r0 == 0) goto L15
            int r2 = r3.f54231b
            if (r2 == r1) goto L15
            int r2 = r3.f54238f
            if (r2 == 0) goto Le
            goto L15
        Le:
            G2.a$a r2 = G2.a.f4541b
            com.google.android.material.appbar.AppBarLayout$BaseBehavior$a r0 = r0.L(r2, r3)
            goto L16
        L15:
            r0 = 0
        L16:
            r3.f54231b = r1
            r3.f54233c = r1
            r3.f54235d = r1
            if (r0 == 0) goto L27
            com.google.android.material.appbar.AppBarLayout$Behavior r3 = r3.f54236d0
            com.google.android.material.appbar.AppBarLayout$BaseBehavior$a r1 = r3.f54248y
            if (r1 == 0) goto L25
            goto L27
        L25:
            r3.f54248y = r0
        L27:
            return
    }

    @Override // android.view.View
    public final void draw(android.graphics.Canvas r4) {
            r3 = this;
            super.draw(r4)
            android.graphics.drawable.Drawable r0 = r3.f54230a0
            if (r0 == 0) goto L21
            int r0 = r3.getTopInset()
            if (r0 <= 0) goto L21
            int r0 = r4.save()
            int r1 = r3.f54229a
            int r1 = -r1
            float r1 = (float) r1
            r2 = 0
            r4.translate(r2, r1)
            android.graphics.drawable.Drawable r3 = r3.f54230a0
            r3.draw(r4)
            r4.restoreToCount(r0)
        L21:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
            r3 = this;
            super.drawableStateChanged()
            int[] r0 = r3.getDrawableState()
            android.graphics.drawable.Drawable r1 = r3.f54230a0
            if (r1 == 0) goto L1a
            boolean r2 = r1.isStateful()
            if (r2 == 0) goto L1a
            boolean r0 = r1.setState(r0)
            if (r0 == 0) goto L1a
            r3.invalidateDrawable(r1)
        L1a:
            return
    }

    public final void e(int r4) {
            r3 = this;
            r3.f54229a = r4
            boolean r0 = r3.willNotDraw()
            if (r0 != 0) goto Ld
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            r3.postInvalidateOnAnimation()
        Ld:
            java.util.ArrayList r0 = r3.f54240h
            if (r0 == 0) goto L28
            int r0 = r0.size()
            r1 = 0
        L16:
            if (r1 >= r0) goto L28
            java.util.ArrayList r2 = r3.f54240h
            java.lang.Object r2 = r2.get(r1)
            com.google.android.material.appbar.AppBarLayout$b r2 = (com.google.android.material.appbar.AppBarLayout.b) r2
            if (r2 == 0) goto L25
            r2.p(r3, r4)
        L25:
            int r1 = r1 + 1
            goto L16
        L28:
            return
    }

    public final void f(boolean r2, boolean r3, boolean r4) {
            r1 = this;
            if (r2 == 0) goto L4
            r2 = 1
            goto L5
        L4:
            r2 = 2
        L5:
            r0 = 0
            if (r3 == 0) goto La
            r3 = 4
            goto Lb
        La:
            r3 = r0
        Lb:
            r2 = r2 | r3
            if (r4 == 0) goto L10
            r0 = 8
        L10:
            r2 = r2 | r0
            r1.f54238f = r2
            r1.requestLayout()
            return
    }

    public final boolean g(boolean r4) {
            r3 = this;
            boolean r0 = r3.f54241j
            if (r0 != 0) goto L3b
            boolean r0 = r3.l
            if (r0 == r4) goto L3b
            r3.l = r4
            r3.refreshDrawableState()
            android.graphics.drawable.Drawable r0 = r3.getBackground()
            boolean r0 = r0 instanceof Bf.g
            if (r0 == 0) goto L39
            boolean r0 = r3.f54222L
            r1 = 0
            if (r0 == 0) goto L28
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r4 == 0) goto L20
            r2 = r1
            goto L21
        L20:
            r2 = r0
        L21:
            if (r4 == 0) goto L24
            r1 = r0
        L24:
            r3.i(r2, r1)
            goto L39
        L28:
            boolean r0 = r3.f54243x
            if (r0 == 0) goto L39
            float r0 = r3.f54234c0
            if (r4 == 0) goto L32
            r2 = r1
            goto L33
        L32:
            r2 = r0
        L33:
            if (r4 == 0) goto L36
            r1 = r0
        L36:
            r3.i(r2, r1)
        L39:
            r3 = 1
            return r3
        L3b:
            r3 = 0
            return r3
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateDefaultLayoutParams() {
            r2 = this;
            com.google.android.material.appbar.AppBarLayout$e r2 = new com.google.android.material.appbar.AppBarLayout$e
            r0 = -1
            r1 = -2
            r2.<init>(r0, r1)
            r0 = 1
            r2.f54257a = r0
            return r2
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final android.widget.LinearLayout.LayoutParams generateDefaultLayoutParams() {
            r2 = this;
            com.google.android.material.appbar.AppBarLayout$e r2 = new com.google.android.material.appbar.AppBarLayout$e
            r0 = -1
            r1 = -2
            r2.<init>(r0, r1)
            r0 = 1
            r2.f54257a = r0
            return r2
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ android.view.ViewGroup.LayoutParams generateLayoutParams(android.util.AttributeSet r1) {
            r0 = this;
            com.google.android.material.appbar.AppBarLayout$e r0 = r0.b(r1)
            return r0
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams r1) {
            r0 = this;
            com.google.android.material.appbar.AppBarLayout$e r0 = c(r1)
            return r0
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ android.widget.LinearLayout.LayoutParams generateLayoutParams(android.util.AttributeSet r1) {
            r0 = this;
            com.google.android.material.appbar.AppBarLayout$e r0 = r0.b(r1)
            return r0
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ android.widget.LinearLayout.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams r1) {
            r0 = this;
            com.google.android.material.appbar.AppBarLayout$e r0 = c(r1)
            return r0
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public androidx.coordinatorlayout.widget.CoordinatorLayout.c<com.google.android.material.appbar.AppBarLayout> getBehavior() {
            r1 = this;
            com.google.android.material.appbar.AppBarLayout$Behavior r0 = new com.google.android.material.appbar.AppBarLayout$Behavior
            r0.<init>()
            r1.f54236d0 = r0
            return r0
    }

    public int getDownNestedPreScrollRange() {
            r11 = this;
            r0 = 5
            r1 = 8
            int r2 = r11.f54233c
            r3 = -1
            if (r2 == r3) goto L9
            return r2
        L9:
            int r2 = r11.getChildCount()
            int r2 = r2 + (-1)
            r4 = 0
            r5 = r4
        L11:
            if (r2 < 0) goto L68
            android.view.View r6 = r11.getChildAt(r2)
            int r7 = r6.getVisibility()
            if (r7 != r1) goto L1e
            goto L66
        L1e:
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            com.google.android.material.appbar.AppBarLayout$e r7 = (com.google.android.material.appbar.AppBarLayout.e) r7
            int r8 = r6.getMeasuredHeight()
            int r9 = r7.f54257a
            r10 = r9 & 5
            if (r10 != r0) goto L63
            int r10 = r7.topMargin
            int r7 = r7.bottomMargin
            int r10 = r10 + r7
            r7 = r9 & 8
            if (r7 == 0) goto L3f
            java.util.WeakHashMap<android.view.View, x2.Q> r7 = p468x2.E.f82782a
            int r7 = r6.getMinimumHeight()
        L3d:
            int r7 = r7 + r10
            goto L4e
        L3f:
            r7 = r9 & 2
            if (r7 == 0) goto L4c
            java.util.WeakHashMap<android.view.View, x2.Q> r7 = p468x2.E.f82782a
            int r7 = r6.getMinimumHeight()
            int r7 = r8 - r7
            goto L3d
        L4c:
            int r7 = r10 + r8
        L4e:
            if (r2 != 0) goto L61
            java.util.WeakHashMap<android.view.View, x2.Q> r9 = p468x2.E.f82782a
            boolean r6 = r6.getFitsSystemWindows()
            if (r6 == 0) goto L61
            int r6 = r11.getTopInset()
            int r8 = r8 - r6
            int r7 = java.lang.Math.min(r7, r8)
        L61:
            int r5 = r5 + r7
            goto L66
        L63:
            if (r5 <= 0) goto L66
            goto L68
        L66:
            int r2 = r2 + r3
            goto L11
        L68:
            int r0 = java.lang.Math.max(r4, r5)
            r11.f54233c = r0
            return r0
    }

    public int getDownNestedScrollRange() {
            r9 = this;
            int r0 = r9.f54235d
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r9.getChildCount()
            r1 = 0
            r2 = r1
            r3 = r2
        Ld:
            if (r2 >= r0) goto L42
            android.view.View r4 = r9.getChildAt(r2)
            int r5 = r4.getVisibility()
            r6 = 8
            if (r5 != r6) goto L1c
            goto L3f
        L1c:
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            com.google.android.material.appbar.AppBarLayout$e r5 = (com.google.android.material.appbar.AppBarLayout.e) r5
            int r6 = r4.getMeasuredHeight()
            int r7 = r5.topMargin
            int r8 = r5.bottomMargin
            int r7 = r7 + r8
            int r7 = r7 + r6
            int r5 = r5.f54257a
            r6 = r5 & 1
            if (r6 == 0) goto L42
            int r3 = r3 + r7
            r5 = r5 & 2
            if (r5 == 0) goto L3f
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            int r0 = r4.getMinimumHeight()
            int r3 = r3 - r0
            goto L42
        L3f:
            int r2 = r2 + 1
            goto Ld
        L42:
            int r0 = java.lang.Math.max(r1, r3)
            r9.f54235d = r0
            return r0
    }

    public int getLiftOnScrollTargetViewId() {
            r0 = this;
            int r0 = r0.f54244y
            return r0
    }

    public Bf.g getMaterialShapeBackground() {
            r1 = this;
            android.graphics.drawable.Drawable r1 = r1.getBackground()
            boolean r0 = r1 instanceof Bf.g
            if (r0 == 0) goto Lb
            Bf.g r1 = (Bf.g) r1
            return r1
        Lb:
            r1 = 0
            return r1
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
            r3 = this;
            int r0 = r3.getTopInset()
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            int r1 = r3.getMinimumHeight()
            if (r1 == 0) goto L10
        Lc:
            int r1 = r1 * 2
            int r1 = r1 + r0
            return r1
        L10:
            int r1 = r3.getChildCount()
            r2 = 1
            if (r1 < r2) goto L21
            int r1 = r1 - r2
            android.view.View r1 = r3.getChildAt(r1)
            int r1 = r1.getMinimumHeight()
            goto L22
        L21:
            r1 = 0
        L22:
            if (r1 == 0) goto L25
            goto Lc
        L25:
            int r3 = r3.getHeight()
            int r3 = r3 / 3
            return r3
    }

    public int getPendingAction() {
            r0 = this;
            int r0 = r0.f54238f
            return r0
    }

    public android.graphics.drawable.Drawable getStatusBarForeground() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f54230a0
            return r0
    }

    @java.lang.Deprecated
    public float getTargetElevation() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final int getTopInset() {
            r0 = this;
            x2.V r0 = r0.f54239g
            if (r0 == 0) goto L9
            int r0 = r0.d()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final int getTotalScrollRange() {
            r9 = this;
            int r0 = r9.f54231b
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r9.getChildCount()
            r1 = 0
            r2 = r1
            r3 = r2
        Ld:
            if (r2 >= r0) goto L52
            android.view.View r4 = r9.getChildAt(r2)
            int r5 = r4.getVisibility()
            r6 = 8
            if (r5 != r6) goto L1c
            goto L4f
        L1c:
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            com.google.android.material.appbar.AppBarLayout$e r5 = (com.google.android.material.appbar.AppBarLayout.e) r5
            int r6 = r4.getMeasuredHeight()
            int r7 = r5.f54257a
            r8 = r7 & 1
            if (r8 == 0) goto L52
            int r8 = r5.topMargin
            int r6 = r6 + r8
            int r5 = r5.bottomMargin
            int r6 = r6 + r5
            int r6 = r6 + r3
            if (r2 != 0) goto L42
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            boolean r3 = r4.getFitsSystemWindows()
            if (r3 == 0) goto L42
            int r3 = r9.getTopInset()
            int r6 = r6 - r3
        L42:
            r3 = r6
            r5 = r7 & 2
            if (r5 == 0) goto L4f
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            int r0 = r4.getMinimumHeight()
            int r3 = r3 - r0
            goto L52
        L4f:
            int r2 = r2 + 1
            goto Ld
        L52:
            int r0 = java.lang.Math.max(r1, r3)
            r9.f54231b = r0
            return r0
    }

    public int getUpNestedPreScrollRange() {
            r0 = this;
            int r0 = r0.getTotalScrollRange()
            return r0
    }

    public final boolean h(android.view.View r5) {
            r4 = this;
            java.lang.ref.WeakReference<android.view.View> r0 = r4.f54221H
            r1 = -1
            r2 = 0
            if (r0 != 0) goto L31
            int r0 = r4.f54244y
            if (r0 == r1) goto L31
            if (r5 == 0) goto L11
            android.view.View r0 = r5.findViewById(r0)
            goto L12
        L11:
            r0 = r2
        L12:
            if (r0 != 0) goto L28
            android.view.ViewParent r3 = r4.getParent()
            boolean r3 = r3 instanceof android.view.ViewGroup
            if (r3 == 0) goto L28
            android.view.ViewParent r0 = r4.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r3 = r4.f54244y
            android.view.View r0 = r0.findViewById(r3)
        L28:
            if (r0 == 0) goto L31
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r0)
            r4.f54221H = r3
        L31:
            java.lang.ref.WeakReference<android.view.View> r4 = r4.f54221H
            if (r4 == 0) goto L3c
            java.lang.Object r4 = r4.get()
            r2 = r4
            android.view.View r2 = (android.view.View) r2
        L3c:
            if (r2 != 0) goto L3f
            goto L40
        L3f:
            r5 = r2
        L40:
            if (r5 == 0) goto L50
            boolean r4 = r5.canScrollVertically(r1)
            if (r4 != 0) goto L4e
            int r4 = r5.getScrollY()
            if (r4 <= 0) goto L50
        L4e:
            r4 = 1
            return r4
        L50:
            r4 = 0
            return r4
    }

    public final void i(float r3, float r4) {
            r2 = this;
            android.animation.ValueAnimator r0 = r2.f54223M
            if (r0 == 0) goto L7
            r0.cancel()
        L7:
            r0 = 2
            float[] r0 = new float[r0]
            r1 = 0
            r0[r1] = r3
            r3 = 1
            r0[r3] = r4
            android.animation.ValueAnimator r3 = android.animation.ValueAnimator.ofFloat(r0)
            r2.f54223M = r3
            long r0 = r2.f54226U
            r3.setDuration(r0)
            android.animation.ValueAnimator r3 = r2.f54223M
            android.animation.TimeInterpolator r4 = r2.f54227V
            r3.setInterpolator(r4)
            android.animation.ValueAnimator$AnimatorUpdateListener r3 = r2.f54224Q
            if (r3 == 0) goto L2b
            android.animation.ValueAnimator r4 = r2.f54223M
            r4.addUpdateListener(r3)
        L2b:
            android.animation.ValueAnimator r2 = r2.f54223M
            r2.start()
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r0 = this;
            super.onAttachedToWindow()
            N5.b0.l(r0)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int r5) {
            r4 = this;
            int[] r0 = r4.f54228W
            if (r0 != 0) goto L9
            r0 = 4
            int[] r0 = new int[r0]
            r4.f54228W = r0
        L9:
            int[] r0 = r4.f54228W
            int r1 = r0.length
            int r5 = r5 + r1
            int[] r5 = super.onCreateDrawableState(r5)
            boolean r1 = r4.f54242k
            if (r1 == 0) goto L19
            r2 = 2130969910(0x7f040536, float:1.7548515E38)
            goto L1c
        L19:
            r2 = -2130969910(0xffffffff80fbfaca, float:-2.3140676E-38)
        L1c:
            r3 = 0
            r0[r3] = r2
            if (r1 == 0) goto L29
            boolean r2 = r4.l
            if (r2 == 0) goto L29
            r2 = 2130969911(0x7f040537, float:1.7548517E38)
            goto L2c
        L29:
            r2 = -2130969911(0xffffffff80fbfac9, float:-2.3140674E-38)
        L2c:
            r3 = 1
            r0[r3] = r2
            if (r1 == 0) goto L35
            r2 = 2130969905(0x7f040531, float:1.7548505E38)
            goto L38
        L35:
            r2 = -2130969905(0xffffffff80fbfacf, float:-2.3140683E-38)
        L38:
            r3 = 2
            r0[r3] = r2
            if (r1 == 0) goto L45
            boolean r4 = r4.l
            if (r4 == 0) goto L45
            r4 = 2130969904(0x7f040530, float:1.7548503E38)
            goto L48
        L45:
            r4 = -2130969904(0xffffffff80fbfad0, float:-2.3140684E-38)
        L48:
            r1 = 3
            r0[r1] = r4
            int[] r4 = android.view.View.mergeDrawableStates(r5, r0)
            return r4
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r1 = this;
            super.onDetachedFromWindow()
            java.lang.ref.WeakReference<android.view.View> r0 = r1.f54221H
            if (r0 == 0) goto La
            r0.clear()
        La:
            r0 = 0
            r1.f54221H = r0
            return
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
            r1 = this;
            r0 = 1
            super.onLayout(r2, r3, r4, r5, r6)
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            boolean r2 = r1.getFitsSystemWindows()
            r3 = 0
            if (r2 == 0) goto L3a
            int r2 = r1.getChildCount()
            if (r2 <= 0) goto L3a
            android.view.View r2 = r1.getChildAt(r3)
            int r4 = r2.getVisibility()
            r5 = 8
            if (r4 == r5) goto L3a
            boolean r2 = r2.getFitsSystemWindows()
            if (r2 != 0) goto L3a
            int r2 = r1.getTopInset()
            int r4 = r1.getChildCount()
            int r4 = r4 - r0
        L2e:
            if (r4 < 0) goto L3a
            android.view.View r5 = r1.getChildAt(r4)
            r5.offsetTopAndBottom(r2)
            int r4 = r4 + (-1)
            goto L2e
        L3a:
            r1.d()
            r1.f54237e = r3
            int r2 = r1.getChildCount()
            r4 = r3
        L44:
            if (r4 >= r2) goto L59
            android.view.View r5 = r1.getChildAt(r4)
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            com.google.android.material.appbar.AppBarLayout$e r5 = (com.google.android.material.appbar.AppBarLayout.e) r5
            android.view.animation.Interpolator r5 = r5.f54259c
            if (r5 == 0) goto L57
            r1.f54237e = r0
            goto L59
        L57:
            int r4 = r4 + r0
            goto L44
        L59:
            android.graphics.drawable.Drawable r2 = r1.f54230a0
            if (r2 == 0) goto L68
            int r4 = r1.getWidth()
            int r5 = r1.getTopInset()
            r2.setBounds(r3, r3, r4, r5)
        L68:
            boolean r2 = r1.f54241j
            if (r2 != 0) goto L98
            boolean r2 = r1.f54243x
            if (r2 != 0) goto L8f
            int r2 = r1.getChildCount()
            r4 = r3
        L75:
            if (r4 >= r2) goto L8e
            android.view.View r5 = r1.getChildAt(r4)
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            com.google.android.material.appbar.AppBarLayout$e r5 = (com.google.android.material.appbar.AppBarLayout.e) r5
            int r5 = r5.f54257a
            r6 = r5 & 1
            if (r6 != r0) goto L8c
            r5 = r5 & 10
            if (r5 == 0) goto L8c
            goto L8f
        L8c:
            int r4 = r4 + r0
            goto L75
        L8e:
            r0 = r3
        L8f:
            boolean r2 = r1.f54242k
            if (r2 == r0) goto L98
            r1.f54242k = r0
            r1.refreshDrawableState()
        L98:
            return
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int r5, int r6) {
            r4 = this;
            super.onMeasure(r5, r6)
            int r5 = android.view.View.MeasureSpec.getMode(r6)
            r0 = 1073741824(0x40000000, float:2.0)
            if (r5 == r0) goto L55
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            boolean r0 = r4.getFitsSystemWindows()
            if (r0 == 0) goto L55
            int r0 = r4.getChildCount()
            if (r0 <= 0) goto L55
            r0 = 0
            android.view.View r1 = r4.getChildAt(r0)
            int r2 = r1.getVisibility()
            r3 = 8
            if (r2 == r3) goto L55
            boolean r1 = r1.getFitsSystemWindows()
            if (r1 != 0) goto L55
            int r1 = r4.getMeasuredHeight()
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r5 == r2) goto L3d
            if (r5 == 0) goto L37
            goto L4e
        L37:
            int r5 = r4.getTopInset()
            int r1 = r1 + r5
            goto L4e
        L3d:
            int r5 = r4.getMeasuredHeight()
            int r1 = r4.getTopInset()
            int r1 = r1 + r5
            int r5 = android.view.View.MeasureSpec.getSize(r6)
            int r1 = Bd.c.f(r1, r0, r5)
        L4e:
            int r5 = r4.getMeasuredWidth()
            r4.setMeasuredDimension(r5, r1)
        L55:
            r4.d()
            return
    }

    @Override // android.view.View
    public void setElevation(float r1) {
            r0 = this;
            super.setElevation(r1)
            N5.b0.j(r0, r1)
            return
    }

    public void setExpanded(boolean r3) {
            r2 = this;
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            boolean r0 = r2.isLaidOut()
            r1 = 1
            r2.f(r3, r0, r1)
            return
    }

    public void setLiftOnScroll(boolean r1) {
            r0 = this;
            r0.f54243x = r1
            return
    }

    public void setLiftOnScrollTargetView(android.view.View r2) {
            r1 = this;
            r0 = -1
            r1.f54244y = r0
            if (r2 != 0) goto L10
            java.lang.ref.WeakReference<android.view.View> r2 = r1.f54221H
            if (r2 == 0) goto Lc
            r2.clear()
        Lc:
            r2 = 0
            r1.f54221H = r2
            return
        L10:
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.f54221H = r0
            return
    }

    public void setLiftOnScrollTargetViewId(int r1) {
            r0 = this;
            r0.f54244y = r1
            java.lang.ref.WeakReference<android.view.View> r1 = r0.f54221H
            if (r1 == 0) goto L9
            r1.clear()
        L9:
            r1 = 0
            r0.f54221H = r1
            return
    }

    public void setLiftableOverrideEnabled(boolean r1) {
            r0 = this;
            r0.f54241j = r1
            return
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int r2) {
            r1 = this;
            r0 = 1
            if (r2 != r0) goto L7
            super.setOrientation(r2)
            return
        L7:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "AppBarLayout is always vertical and does not support horizontal orientation"
            r1.<init>(r2)
            throw r1
    }

    public void setStatusBarForeground(android.graphics.drawable.Drawable r4) {
            r3 = this;
            android.graphics.drawable.Drawable r0 = r3.f54230a0
            if (r0 == r4) goto L79
            r1 = 0
            if (r0 == 0) goto La
            r0.setCallback(r1)
        La:
            if (r4 == 0) goto L11
            android.graphics.drawable.Drawable r4 = r4.mutate()
            goto L12
        L11:
            r4 = r1
        L12:
            r3.f54230a0 = r4
            boolean r0 = r4 instanceof Bf.g
            if (r0 == 0) goto L21
            Bf.g r4 = (Bf.g) r4
            int r4 = r4.f1313W
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            goto L2f
        L21:
            android.content.res.ColorStateList r4 = p284nf.a.a(r4)
            if (r4 == 0) goto L2f
            int r4 = r4.getDefaultColor()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
        L2f:
            r3.f54232b0 = r1
            android.graphics.drawable.Drawable r4 = r3.f54230a0
            r0 = 1
            r1 = 0
            if (r4 == 0) goto L64
            boolean r4 = r4.isStateful()
            if (r4 == 0) goto L46
            android.graphics.drawable.Drawable r4 = r3.f54230a0
            int[] r2 = r3.getDrawableState()
            r4.setState(r2)
        L46:
            android.graphics.drawable.Drawable r4 = r3.f54230a0
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            int r2 = r3.getLayoutDirection()
            r4.setLayoutDirection(r2)
            android.graphics.drawable.Drawable r4 = r3.f54230a0
            int r2 = r3.getVisibility()
            if (r2 != 0) goto L5b
            r2 = r0
            goto L5c
        L5b:
            r2 = r1
        L5c:
            r4.setVisible(r2, r1)
            android.graphics.drawable.Drawable r4 = r3.f54230a0
            r4.setCallback(r3)
        L64:
            android.graphics.drawable.Drawable r4 = r3.f54230a0
            if (r4 == 0) goto L6f
            int r4 = r3.getTopInset()
            if (r4 <= 0) goto L6f
            r1 = r0
        L6f:
            r4 = r1 ^ 1
            r3.setWillNotDraw(r4)
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            r3.postInvalidateOnAnimation()
        L79:
            return
    }

    public void setStatusBarForegroundColor(int r2) {
            r1 = this;
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
            r0.<init>(r2)
            r1.setStatusBarForeground(r0)
            return
    }

    public void setStatusBarForegroundResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            r1.setStatusBarForeground(r2)
            return
    }

    @java.lang.Deprecated
    public void setTargetElevation(float r1) {
            r0 = this;
            Ye.h.a(r0, r1)
            return
    }

    @Override // android.view.View
    public void setVisibility(int r2) {
            r1 = this;
            super.setVisibility(r2)
            r0 = 0
            if (r2 != 0) goto L8
            r2 = 1
            goto L9
        L8:
            r2 = r0
        L9:
            android.graphics.drawable.Drawable r1 = r1.f54230a0
            if (r1 == 0) goto L10
            r1.setVisible(r2, r0)
        L10:
            return
    }

    @Override // android.view.View
    public final boolean verifyDrawable(android.graphics.drawable.Drawable r2) {
            r1 = this;
            boolean r0 = super.verifyDrawable(r2)
            if (r0 != 0) goto Ld
            android.graphics.drawable.Drawable r1 = r1.f54230a0
            if (r2 != r1) goto Lb
            goto Ld
        Lb:
            r1 = 0
            return r1
        Ld:
            r1 = 1
            return r1
    }
}
