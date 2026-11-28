package com.google.android.material.sidesheet;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SideSheetBehavior<V extends android.view.View> extends androidx.coordinatorlayout.widget.CoordinatorLayout.c<V> implements p404tf.b {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f54997H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f54998L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.ref.WeakReference<V> f54999M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.lang.ref.WeakReference<android.view.View> f55000Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final int f55001T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public android.view.VelocityTracker f55002U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public p404tf.j f55003V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f55004W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final java.util.LinkedHashSet f55005X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final com.google.android.material.sidesheet.SideSheetBehavior.a f55006Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Cf.d f55007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bf.g f55008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.res.ColorStateList f55009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bf.j f55010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.material.sidesheet.SideSheetBehavior<V>.d f55011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f55012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f55013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f55014h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public H2.d f55015j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f55016k;
    public final float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f55017x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f55018y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends H2.d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.sidesheet.SideSheetBehavior f55019a;

        public a(com.google.android.material.sidesheet.SideSheetBehavior r1) {
                r0 = this;
                r0.<init>()
                r0.f55019a = r1
                return
        }

        @Override // H2.d.c
        public final int a(android.view.View r1, int r2) {
                r0 = this;
                com.google.android.material.sidesheet.SideSheetBehavior r0 = r0.f55019a
                Cf.d r1 = r0.f55007a
                int r1 = r1.g()
                Cf.d r0 = r0.f55007a
                int r0 = r0.f()
                int r0 = Bd.c.f(r2, r1, r0)
                return r0
        }

        @Override // H2.d.c
        public final int b(android.view.View r1, int r2) {
                r0 = this;
                int r0 = r1.getTop()
                return r0
        }

        @Override // H2.d.c
        public final int c(android.view.View r1) {
                r0 = this;
                com.google.android.material.sidesheet.SideSheetBehavior r0 = r0.f55019a
                int r1 = r0.f55017x
                int r0 = r0.f54998L
                int r1 = r1 + r0
                return r1
        }

        @Override // H2.d.c
        public final void h(int r2) {
                r1 = this;
                r0 = 1
                if (r2 != r0) goto Lc
                com.google.android.material.sidesheet.SideSheetBehavior r1 = r1.f55019a
                boolean r2 = r1.f55013g
                if (r2 == 0) goto Lc
                r1.y(r0)
            Lc:
                return
        }

        @Override // H2.d.c
        public final void i(android.view.View r4, int r5, int r6) {
                r3 = this;
                com.google.android.material.sidesheet.SideSheetBehavior r3 = r3.f55019a
                java.lang.ref.WeakReference<android.view.View> r6 = r3.f55000Q
                if (r6 == 0) goto Ld
                java.lang.Object r6 = r6.get()
                android.view.View r6 = (android.view.View) r6
                goto Le
            Ld:
                r6 = 0
            Le:
                if (r6 == 0) goto L28
                android.view.ViewGroup$LayoutParams r0 = r6.getLayoutParams()
                android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
                if (r0 == 0) goto L28
                Cf.d r1 = r3.f55007a
                int r2 = r4.getLeft()
                int r4 = r4.getRight()
                r1.p(r0, r2, r4)
                r6.setLayoutParams(r0)
            L28:
                java.util.LinkedHashSet r4 = r3.f55005X
                boolean r6 = r4.isEmpty()
                if (r6 != 0) goto L49
                Cf.d r3 = r3.f55007a
                r3.b(r5)
                java.util.Iterator r3 = r4.iterator()
            L39:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto L49
                java.lang.Object r4 = r3.next()
                Cf.c r4 = (Cf.c) r4
                r4.b()
                goto L39
            L49:
                return
        }

        @Override // H2.d.c
        public final void j(android.view.View r2, float r3, float r4) {
                r1 = this;
                com.google.android.material.sidesheet.SideSheetBehavior r1 = r1.f55019a
                Cf.d r0 = r1.f55007a
                boolean r0 = r0.k(r3)
                if (r0 == 0) goto Lb
                goto L53
            Lb:
                Cf.d r0 = r1.f55007a
                boolean r0 = r0.n(r2, r3)
                if (r0 == 0) goto L24
                Cf.d r0 = r1.f55007a
                boolean r3 = r0.m(r3, r4)
                if (r3 != 0) goto L55
                Cf.d r3 = r1.f55007a
                boolean r3 = r3.l(r2)
                if (r3 == 0) goto L53
                goto L55
            L24:
                r0 = 0
                int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r0 == 0) goto L36
                float r3 = java.lang.Math.abs(r3)
                float r4 = java.lang.Math.abs(r4)
                int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                if (r3 <= 0) goto L36
                goto L55
            L36:
                int r3 = r2.getLeft()
                Cf.d r4 = r1.f55007a
                int r4 = r4.d()
                int r4 = r3 - r4
                int r4 = java.lang.Math.abs(r4)
                Cf.d r0 = r1.f55007a
                int r0 = r0.e()
                int r3 = r3 - r0
                int r3 = java.lang.Math.abs(r3)
                if (r4 >= r3) goto L55
            L53:
                r3 = 3
                goto L56
            L55:
                r3 = 5
            L56:
                r4 = 1
                r1.A(r2, r3, r4)
                return
        }

        @Override // H2.d.c
        public final boolean k(android.view.View r3, int r4) {
                r2 = this;
                com.google.android.material.sidesheet.SideSheetBehavior r2 = r2.f55019a
                int r4 = r2.f55014h
                r0 = 0
                r1 = 1
                if (r4 != r1) goto L9
                return r0
            L9:
                java.lang.ref.WeakReference<V extends android.view.View> r2 = r2.f54999M
                if (r2 == 0) goto L14
                java.lang.Object r2 = r2.get()
                if (r2 != r3) goto L14
                return r1
            L14:
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.sidesheet.SideSheetBehavior f55020a;

        public b(com.google.android.material.sidesheet.SideSheetBehavior r1) {
                r0 = this;
                r0.f55020a = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1) {
                r0 = this;
                r1 = 5
                com.google.android.material.sidesheet.SideSheetBehavior r0 = r0.f55020a
                r0.y(r1)
                java.lang.ref.WeakReference<V extends android.view.View> r1 = r0.f54999M
                if (r1 == 0) goto L1b
                java.lang.Object r1 = r1.get()
                if (r1 == 0) goto L1b
                java.lang.ref.WeakReference<V extends android.view.View> r0 = r0.f54999M
                java.lang.Object r0 = r0.get()
                android.view.View r0 = (android.view.View) r0
                r0.requestLayout()
            L1b:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends G2.a {
        public static final android.os.Parcelable.Creator<com.google.android.material.sidesheet.SideSheetBehavior.c> CREATOR = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f55021c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.ClassLoaderCreator<com.google.android.material.sidesheet.SideSheetBehavior.c> {
            @Override // android.os.Parcelable.Creator
            public final java.lang.Object createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    com.google.android.material.sidesheet.SideSheetBehavior$c r1 = new com.google.android.material.sidesheet.SideSheetBehavior$c
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final com.google.android.material.sidesheet.SideSheetBehavior.c createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                    r0 = this;
                    com.google.android.material.sidesheet.SideSheetBehavior$c r0 = new com.google.android.material.sidesheet.SideSheetBehavior$c
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final java.lang.Object[] newArray(int r1) {
                    r0 = this;
                    com.google.android.material.sidesheet.SideSheetBehavior$c[] r0 = new com.google.android.material.sidesheet.SideSheetBehavior.c[r1]
                    return r0
            }
        }

        static {
                com.google.android.material.sidesheet.SideSheetBehavior$c$a r0 = new com.google.android.material.sidesheet.SideSheetBehavior$c$a
                r0.<init>()
                com.google.android.material.sidesheet.SideSheetBehavior.c.CREATOR = r0
                return
        }

        public c(android.os.Parcel r1, java.lang.ClassLoader r2) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r1.readInt()
                r0.f55021c = r1
                return
        }

        public c(com.google.android.material.sidesheet.SideSheetBehavior r2) {
                r1 = this;
                android.view.AbsSavedState r0 = android.view.AbsSavedState.EMPTY_STATE
                r1.<init>(r0)
                int r2 = r2.f55014h
                r1.f55021c = r2
                return
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                int r0 = r0.f55021c
                r1.writeInt(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f55023b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Cf.h f55024c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.sidesheet.SideSheetBehavior f55025d;

        public d(com.google.android.material.sidesheet.SideSheetBehavior r2) {
                r1 = this;
                r1.<init>()
                r1.f55025d = r2
                Cf.h r2 = new Cf.h
                r0 = 0
                r2.<init>(r1, r0)
                r1.f55024c = r2
                return
        }

        public final void a(int r3) {
                r2 = this;
                com.google.android.material.sidesheet.SideSheetBehavior r0 = r2.f55025d
                java.lang.ref.WeakReference<V extends android.view.View> r1 = r0.f54999M
                if (r1 == 0) goto L25
                java.lang.Object r1 = r1.get()
                if (r1 != 0) goto Ld
                goto L25
            Ld:
                r2.f55022a = r3
                boolean r3 = r2.f55023b
                if (r3 != 0) goto L25
                java.lang.ref.WeakReference<V extends android.view.View> r3 = r0.f54999M
                java.lang.Object r3 = r3.get()
                android.view.View r3 = (android.view.View) r3
                Cf.h r0 = r2.f55024c
                java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
                r3.postOnAnimation(r0)
                r3 = 1
                r2.f55023b = r3
            L25:
                return
        }
    }

    public SideSheetBehavior() {
            r1 = this;
            r1.<init>()
            com.google.android.material.sidesheet.SideSheetBehavior$d r0 = new com.google.android.material.sidesheet.SideSheetBehavior$d
            r0.<init>(r1)
            r1.f55011e = r0
            r0 = 1
            r1.f55013g = r0
            r0 = 5
            r1.f55014h = r0
            r0 = 1036831949(0x3dcccccd, float:0.1)
            r1.l = r0
            r0 = -1
            r1.f55001T = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1.f55005X = r0
            com.google.android.material.sidesheet.SideSheetBehavior$a r0 = new com.google.android.material.sidesheet.SideSheetBehavior$a
            r0.<init>(r1)
            r1.f55006Y = r0
            return
    }

    public SideSheetBehavior(android.content.Context r7, android.util.AttributeSet r8) {
            r6 = this;
            r6.<init>(r7, r8)
            com.google.android.material.sidesheet.SideSheetBehavior$d r0 = new com.google.android.material.sidesheet.SideSheetBehavior$d
            r0.<init>(r6)
            r6.f55011e = r0
            r0 = 1
            r6.f55013g = r0
            r1 = 5
            r6.f55014h = r1
            r2 = 1036831949(0x3dcccccd, float:0.1)
            r6.l = r2
            r2 = -1
            r6.f55001T = r2
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            r6.f55005X = r3
            com.google.android.material.sidesheet.SideSheetBehavior$a r3 = new com.google.android.material.sidesheet.SideSheetBehavior$a
            r3.<init>(r6)
            r6.f55006Y = r3
            int[] r3 = We.a.f25024T
            android.content.res.TypedArray r3 = r7.obtainStyledAttributes(r8, r3)
            r4 = 3
            boolean r5 = r3.hasValue(r4)
            if (r5 == 0) goto L39
            android.content.res.ColorStateList r4 = p480xf.c.a(r7, r3, r4)
            r6.f55009c = r4
        L39:
            r4 = 6
            boolean r4 = r3.hasValue(r4)
            if (r4 == 0) goto L4e
            r4 = 0
            r5 = 2132084070(0x7f150566, float:1.98083E38)
            Bf.j$a r8 = Bf.j.c(r7, r8, r4, r5)
            Bf.j r8 = r8.a()
            r6.f55010d = r8
        L4e:
            boolean r8 = r3.hasValue(r1)
            if (r8 == 0) goto L7b
            int r8 = r3.getResourceId(r1, r2)
            r6.f55001T = r8
            java.lang.ref.WeakReference<android.view.View> r1 = r6.f55000Q
            if (r1 == 0) goto L61
            r1.clear()
        L61:
            r1 = 0
            r6.f55000Q = r1
            java.lang.ref.WeakReference<V extends android.view.View> r1 = r6.f54999M
            if (r1 == 0) goto L7b
            java.lang.Object r1 = r1.get()
            android.view.View r1 = (android.view.View) r1
            if (r8 == r2) goto L7b
            java.util.WeakHashMap<android.view.View, x2.Q> r8 = p468x2.E.f82782a
            boolean r8 = r1.isLaidOut()
            if (r8 == 0) goto L7b
            r1.requestLayout()
        L7b:
            Bf.j r8 = r6.f55010d
            if (r8 != 0) goto L80
            goto Laa
        L80:
            Bf.g r1 = new Bf.g
            r1.<init>(r8)
            r6.f55008b = r1
            r1.k(r7)
            android.content.res.ColorStateList r8 = r6.f55009c
            if (r8 == 0) goto L94
            Bf.g r1 = r6.f55008b
            r1.m(r8)
            goto Laa
        L94:
            android.util.TypedValue r8 = new android.util.TypedValue
            r8.<init>()
            android.content.res.Resources$Theme r1 = r7.getTheme()
            r2 = 16842801(0x1010031, float:2.3693695E-38)
            r1.resolveAttribute(r2, r8, r0)
            Bf.g r1 = r6.f55008b
            int r8 = r8.data
            r1.setTint(r8)
        Laa:
            r8 = 2
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r8 = r3.getDimension(r8, r1)
            r6.f55012f = r8
            r8 = 4
            boolean r8 = r3.getBoolean(r8, r0)
            r6.f55013g = r8
            r3.recycle()
            android.view.ViewConfiguration r6 = android.view.ViewConfiguration.get(r7)
            r6.getScaledMaximumFlingVelocity()
            return
    }

    public final void A(android.view.View r3, int r4, boolean r5) {
            r2 = this;
            r0 = 3
            if (r4 == r0) goto L19
            r0 = 5
            if (r4 != r0) goto Ld
            Cf.d r0 = r2.f55007a
            int r0 = r0.e()
            goto L1f
        Ld:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Invalid state to get outer edge offset: "
            java.lang.String r3 = F9.c.a(r4, r3)
            r2.<init>(r3)
            throw r2
        L19:
            Cf.d r0 = r2.f55007a
            int r0 = r0.d()
        L1f:
            H2.d r1 = r2.f55015j
            if (r1 == 0) goto L44
            if (r5 == 0) goto L30
            int r3 = r3.getTop()
            boolean r3 = r1.p(r0, r3)
            if (r3 == 0) goto L44
            goto L3a
        L30:
            int r5 = r3.getTop()
            boolean r3 = r1.r(r3, r0, r5)
            if (r3 == 0) goto L44
        L3a:
            r3 = 2
            r2.y(r3)
            com.google.android.material.sidesheet.SideSheetBehavior<V>$d r2 = r2.f55011e
            r2.a(r4)
            return
        L44:
            r2.y(r4)
            return
    }

    public final void B() {
            r4 = this;
            java.lang.ref.WeakReference<V extends android.view.View> r0 = r4.f54999M
            if (r0 != 0) goto L5
            goto L3d
        L5:
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            if (r0 != 0) goto Le
            goto L3d
        Le:
            r1 = 262144(0x40000, float:3.67342E-40)
            p468x2.E.i(r0, r1)
            r1 = 0
            p468x2.E.f(r0, r1)
            r2 = 1048576(0x100000, float:1.469368E-39)
            p468x2.E.i(r0, r2)
            p468x2.E.f(r0, r1)
            int r1 = r4.f55014h
            r2 = 5
            if (r1 == r2) goto L2e
            y2.j$a r1 = y2.j.a.f84809n
            Cf.e r3 = new Cf.e
            r3.<init>(r4, r2)
            p468x2.E.j(r0, r1, r3)
        L2e:
            int r1 = r4.f55014h
            r2 = 3
            if (r1 == r2) goto L3d
            y2.j$a r1 = y2.j.a.l
            Cf.e r3 = new Cf.e
            r3.<init>(r4, r2)
            p468x2.E.j(r0, r1, r3)
        L3d:
            return
    }

    @Override // p404tf.b
    public final void a(p089e.C4946b r4) {
            r3 = this;
            tf.j r0 = r3.f55003V
            if (r0 != 0) goto L5
            goto L66
        L5:
            Cf.d r1 = r3.f55007a
            if (r1 == 0) goto L12
            int r1 = r1.j()
            if (r1 != 0) goto L10
            goto L12
        L10:
            r1 = 3
            goto L13
        L12:
            r1 = 5
        L13:
            e.b r2 = r0.f76255f
            r0.f76255f = r4
            if (r2 != 0) goto L1a
            goto L26
        L1a:
            int r2 = r4.f56991d
            if (r2 != 0) goto L20
            r2 = 1
            goto L21
        L20:
            r2 = 0
        L21:
            float r4 = r4.f56990c
            r0.c(r4, r1, r2)
        L26:
            java.lang.ref.WeakReference<V extends android.view.View> r4 = r3.f54999M
            if (r4 == 0) goto L66
            java.lang.Object r4 = r4.get()
            if (r4 != 0) goto L31
            goto L66
        L31:
            java.lang.ref.WeakReference<V extends android.view.View> r4 = r3.f54999M
            java.lang.Object r4 = r4.get()
            android.view.View r4 = (android.view.View) r4
            java.lang.ref.WeakReference<android.view.View> r0 = r3.f55000Q
            if (r0 == 0) goto L44
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            goto L45
        L44:
            r0 = 0
        L45:
            if (r0 != 0) goto L48
            goto L66
        L48:
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            if (r1 != 0) goto L51
            goto L66
        L51:
            int r2 = r3.f55017x
            float r2 = (float) r2
            float r4 = r4.getScaleX()
            float r4 = r4 * r2
            int r2 = r3.f54998L
            float r2 = (float) r2
            float r4 = r4 + r2
            int r4 = (int) r4
            Cf.d r3 = r3.f55007a
            r3.o(r1, r4)
            r0.requestLayout()
        L66:
            return
    }

    @Override // p404tf.b
    public final void b() {
            r0 = this;
            tf.j r0 = r0.f55003V
            if (r0 != 0) goto L5
            return
        L5:
            r0.a()
            return
    }

    @Override // p404tf.b
    public final void c(p089e.C4946b r1) {
            r0 = this;
            tf.j r0 = r0.f55003V
            if (r0 != 0) goto L5
            return
        L5:
            r0.f76255f = r1
            return
    }

    @Override // p404tf.b
    public final void d() {
            r8 = this;
            tf.j r0 = r8.f55003V
            if (r0 != 0) goto L5
            return
        L5:
            e.b r1 = r0.f76255f
            r2 = 0
            r0.f76255f = r2
            r3 = 5
            if (r1 == 0) goto L4d
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 34
            if (r4 >= r5) goto L14
            goto L4d
        L14:
            Cf.d r4 = r8.f55007a
            if (r4 == 0) goto L20
            int r4 = r4.j()
            if (r4 != 0) goto L1f
            goto L20
        L1f:
            r3 = 3
        L20:
            com.google.android.material.sidesheet.SideSheetBehavior$b r4 = new com.google.android.material.sidesheet.SideSheetBehavior$b
            r4.<init>(r8)
            java.lang.ref.WeakReference<android.view.View> r5 = r8.f55000Q
            if (r5 == 0) goto L30
            java.lang.Object r5 = r5.get()
            android.view.View r5 = (android.view.View) r5
            goto L31
        L30:
            r5 = r2
        L31:
            if (r5 != 0) goto L34
            goto L49
        L34:
            android.view.ViewGroup$LayoutParams r6 = r5.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r6 = (android.view.ViewGroup.MarginLayoutParams) r6
            if (r6 != 0) goto L3d
            goto L49
        L3d:
            Cf.d r2 = r8.f55007a
            int r2 = r2.c(r6)
            Cf.g r7 = new Cf.g
            r7.<init>(r8, r6, r2, r5)
            r2 = r7
        L49:
            r0.b(r1, r3, r4, r2)
            return
        L4d:
            r8.x(r3)
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void h(androidx.coordinatorlayout.widget.CoordinatorLayout.f r1) {
            r0 = this;
            r1 = 0
            r0.f54999M = r1
            r0.f55015j = r1
            r0.f55003V = r1
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void k() {
            r1 = this;
            r0 = 0
            r1.f54999M = r0
            r1.f55015j = r0
            r1.f55003V = r0
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean l(androidx.coordinatorlayout.widget.CoordinatorLayout r3, V r4, android.view.MotionEvent r5) {
            r2 = this;
            boolean r3 = r4.isShown()
            r0 = 1
            r1 = 0
            if (r3 != 0) goto L10
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            java.lang.CharSequence r3 = x2.E.h.a(r4)
            if (r3 == 0) goto L59
        L10:
            boolean r3 = r2.f55013g
            if (r3 == 0) goto L59
            int r3 = r5.getActionMasked()
            if (r3 != 0) goto L24
            android.view.VelocityTracker r4 = r2.f55002U
            if (r4 == 0) goto L24
            r4.recycle()
            r4 = 0
            r2.f55002U = r4
        L24:
            android.view.VelocityTracker r4 = r2.f55002U
            if (r4 != 0) goto L2e
            android.view.VelocityTracker r4 = android.view.VelocityTracker.obtain()
            r2.f55002U = r4
        L2e:
            android.view.VelocityTracker r4 = r2.f55002U
            r4.addMovement(r5)
            if (r3 == 0) goto L42
            if (r3 == r0) goto L3b
            r4 = 3
            if (r3 == r4) goto L3b
            goto L49
        L3b:
            boolean r3 = r2.f55016k
            if (r3 == 0) goto L49
            r2.f55016k = r1
            return r1
        L42:
            float r3 = r5.getX()
            int r3 = (int) r3
            r2.f55004W = r3
        L49:
            boolean r3 = r2.f55016k
            if (r3 != 0) goto L58
            H2.d r2 = r2.f55015j
            if (r2 == 0) goto L58
            boolean r2 = r2.q(r5)
            if (r2 == 0) goto L58
            return r0
        L58:
            return r1
        L59:
            r2.f55016k = r0
            return r1
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean m(androidx.coordinatorlayout.widget.CoordinatorLayout r11, V r12, int r13) {
            r10 = this;
            Bf.g r0 = r10.f55008b
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            boolean r1 = r11.getFitsSystemWindows()
            r2 = 1
            if (r1 == 0) goto L14
            boolean r1 = r12.getFitsSystemWindows()
            if (r1 != 0) goto L14
            r12.setFitsSystemWindows(r2)
        L14:
            java.lang.ref.WeakReference<V extends android.view.View> r1 = r10.f54999M
            r3 = 0
            r4 = 5
            if (r1 != 0) goto L74
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r12)
            r10.f54999M = r1
            tf.j r1 = new tf.j
            r1.<init>(r12)
            r10.f55003V = r1
            if (r0 == 0) goto L3d
            r12.setBackground(r0)
            float r1 = r10.f55012f
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 != 0) goto L39
            float r1 = x2.E.d.d(r12)
        L39:
            r0.l(r1)
            goto L44
        L3d:
            android.content.res.ColorStateList r1 = r10.f55009c
            if (r1 == 0) goto L44
            x2.E.d.i(r12, r1)
        L44:
            int r1 = r10.f55014h
            if (r1 != r4) goto L4a
            r1 = 4
            goto L4b
        L4a:
            r1 = r3
        L4b:
            int r5 = r12.getVisibility()
            if (r5 == r1) goto L54
            r12.setVisibility(r1)
        L54:
            r10.B()
            int r1 = r12.getImportantForAccessibility()
            if (r1 != 0) goto L60
            r12.setImportantForAccessibility(r2)
        L60:
            java.lang.CharSequence r1 = x2.E.h.a(r12)
            if (r1 != 0) goto L74
            android.content.res.Resources r1 = r12.getResources()
            r5 = 2132019731(0x7f140a13, float:1.9677805E38)
            java.lang.String r1 = r1.getString(r5)
            p468x2.E.l(r12, r1)
        L74:
            android.view.ViewGroup$LayoutParams r1 = r12.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r1 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r1
            int r1 = r1.f30461c
            int r1 = android.view.Gravity.getAbsoluteGravity(r1, r13)
            r5 = 3
            if (r1 != r5) goto L85
            r1 = r2
            goto L86
        L85:
            r1 = r3
        L86:
            Cf.d r6 = r10.f55007a
            if (r6 == 0) goto L90
            int r6 = r6.j()
            if (r6 == r1) goto L115
        L90:
            Bf.j r6 = r10.f55010d
            r7 = 0
            r8 = 0
            if (r1 != 0) goto Ld5
            Cf.b r1 = new Cf.b
            r1.<init>(r10)
            r10.f55007a = r1
            if (r6 == 0) goto L115
            java.lang.ref.WeakReference<V extends android.view.View> r1 = r10.f54999M
            if (r1 == 0) goto Lba
            java.lang.Object r1 = r1.get()
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto Lba
            android.view.ViewGroup$LayoutParams r9 = r1.getLayoutParams()
            boolean r9 = r9 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
            if (r9 == 0) goto Lba
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            r7 = r1
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r7 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r7
        Lba:
            if (r7 == 0) goto Lc1
            int r1 = r7.rightMargin
            if (r1 <= 0) goto Lc1
            goto L115
        Lc1:
            Bf.j$a r1 = r6.g()
            r1.g(r8)
            r1.e(r8)
            Bf.j r1 = r1.a()
            if (r0 == 0) goto L115
            r0.setShapeAppearanceModel(r1)
            goto L115
        Ld5:
            if (r1 != r2) goto L1bb
            Cf.a r1 = new Cf.a
            r1.<init>(r10)
            r10.f55007a = r1
            if (r6 == 0) goto L115
            java.lang.ref.WeakReference<V extends android.view.View> r1 = r10.f54999M
            if (r1 == 0) goto Lfb
            java.lang.Object r1 = r1.get()
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto Lfb
            android.view.ViewGroup$LayoutParams r9 = r1.getLayoutParams()
            boolean r9 = r9 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
            if (r9 == 0) goto Lfb
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            r7 = r1
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r7 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r7
        Lfb:
            if (r7 == 0) goto L102
            int r1 = r7.leftMargin
            if (r1 <= 0) goto L102
            goto L115
        L102:
            Bf.j$a r1 = r6.g()
            r1.f(r8)
            r1.d(r8)
            Bf.j r1 = r1.a()
            if (r0 == 0) goto L115
            r0.setShapeAppearanceModel(r1)
        L115:
            H2.d r0 = r10.f55015j
            if (r0 != 0) goto L126
            H2.d r0 = new H2.d
            android.content.Context r1 = r11.getContext()
            com.google.android.material.sidesheet.SideSheetBehavior$a r6 = r10.f55006Y
            r0.<init>(r1, r11, r6)
            r10.f55015j = r0
        L126:
            Cf.d r0 = r10.f55007a
            int r0 = r0.h(r12)
            r11.q(r12, r13)
            int r13 = r11.getWidth()
            r10.f55018y = r13
            Cf.d r13 = r10.f55007a
            int r13 = r13.i(r11)
            r10.f54997H = r13
            int r13 = r12.getWidth()
            r10.f55017x = r13
            android.view.ViewGroup$LayoutParams r13 = r12.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r13 = (android.view.ViewGroup.MarginLayoutParams) r13
            if (r13 == 0) goto L152
            Cf.d r1 = r10.f55007a
            int r13 = r1.a(r13)
            goto L153
        L152:
            r13 = r3
        L153:
            r10.f54998L = r13
            int r13 = r10.f55014h
            if (r13 == r2) goto L17d
            r1 = 2
            if (r13 == r1) goto L17d
            if (r13 == r5) goto L185
            if (r13 != r4) goto L167
            Cf.d r13 = r10.f55007a
            int r3 = r13.e()
            goto L185
        L167:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Unexpected value: "
            r12.<init>(r13)
            int r10 = r10.f55014h
            r12.append(r10)
            java.lang.String r10 = r12.toString()
            r11.<init>(r10)
            throw r11
        L17d:
            Cf.d r13 = r10.f55007a
            int r13 = r13.h(r12)
            int r3 = r0 - r13
        L185:
            r12.offsetLeftAndRight(r3)
            java.lang.ref.WeakReference<android.view.View> r12 = r10.f55000Q
            if (r12 != 0) goto L19e
            int r12 = r10.f55001T
            r13 = -1
            if (r12 == r13) goto L19e
            android.view.View r11 = r11.findViewById(r12)
            if (r11 == 0) goto L19e
            java.lang.ref.WeakReference r12 = new java.lang.ref.WeakReference
            r12.<init>(r11)
            r10.f55000Q = r12
        L19e:
            java.util.LinkedHashSet r10 = r10.f55005X
            java.util.Iterator r10 = r10.iterator()
        L1a4:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L1ba
            java.lang.Object r11 = r10.next()
            Cf.c r11 = (Cf.c) r11
            boolean r12 = r11 instanceof Cf.i
            if (r12 == 0) goto L1a4
            Cf.i r11 = (Cf.i) r11
            r11.getClass()
            goto L1a4
        L1ba:
            return r2
        L1bb:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Invalid sheet edge position value: "
            java.lang.String r12 = ". Must be 0 or 1."
            java.lang.String r11 = J3.C1358q.d(r1, r11, r12)
            r10.<init>(r11)
            throw r10
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean n(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, int r5, int r6, int r7) {
            r2 = this;
            android.view.ViewGroup$LayoutParams r2 = r4.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            int r0 = r3.getPaddingLeft()
            int r1 = r3.getPaddingRight()
            int r1 = r1 + r0
            int r0 = r2.leftMargin
            int r1 = r1 + r0
            int r0 = r2.rightMargin
            int r1 = r1 + r0
            int r1 = r1 + r6
            int r6 = r2.width
            int r5 = android.view.ViewGroup.getChildMeasureSpec(r5, r1, r6)
            int r6 = r3.getPaddingTop()
            int r3 = r3.getPaddingBottom()
            int r3 = r3 + r6
            int r6 = r2.topMargin
            int r3 = r3 + r6
            int r6 = r2.bottomMargin
            int r3 = r3 + r6
            int r2 = r2.height
            int r2 = android.view.ViewGroup.getChildMeasureSpec(r7, r3, r2)
            r4.measure(r5, r2)
            r2 = 1
            return r2
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void s(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2, android.os.Parcelable r3) {
            r0 = this;
            com.google.android.material.sidesheet.SideSheetBehavior$c r3 = (com.google.android.material.sidesheet.SideSheetBehavior.c) r3
            r1 = 1
            int r2 = r3.f55021c
            if (r2 == r1) goto La
            r1 = 2
            if (r2 != r1) goto Lb
        La:
            r2 = 5
        Lb:
            r0.f55014h = r2
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final android.os.Parcelable t(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2) {
            r0 = this;
            com.google.android.material.sidesheet.SideSheetBehavior$c r1 = new com.google.android.material.sidesheet.SideSheetBehavior$c
            android.view.AbsSavedState r2 = android.view.View.BaseSavedState.EMPTY_STATE
            r1.<init>(r0)
            return r1
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean w(androidx.coordinatorlayout.widget.CoordinatorLayout r4, V r5, android.view.MotionEvent r6) {
            r3 = this;
            boolean r4 = r5.isShown()
            if (r4 != 0) goto L8
            r3 = 0
            return r3
        L8:
            int r4 = r6.getActionMasked()
            int r0 = r3.f55014h
            r1 = 1
            if (r0 != r1) goto L14
            if (r4 != 0) goto L14
            return r1
        L14:
            boolean r0 = r3.z()
            if (r0 == 0) goto L1f
            H2.d r0 = r3.f55015j
            r0.j(r6)
        L1f:
            if (r4 != 0) goto L2b
            android.view.VelocityTracker r0 = r3.f55002U
            if (r0 == 0) goto L2b
            r0.recycle()
            r0 = 0
            r3.f55002U = r0
        L2b:
            android.view.VelocityTracker r0 = r3.f55002U
            if (r0 != 0) goto L35
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r3.f55002U = r0
        L35:
            android.view.VelocityTracker r0 = r3.f55002U
            r0.addMovement(r6)
            boolean r0 = r3.z()
            if (r0 == 0) goto L6e
            r0 = 2
            if (r4 != r0) goto L6e
            boolean r4 = r3.f55016k
            if (r4 != 0) goto L6e
            boolean r4 = r3.z()
            if (r4 != 0) goto L4e
            goto L6e
        L4e:
            int r4 = r3.f55004W
            float r4 = (float) r4
            float r0 = r6.getX()
            float r4 = r4 - r0
            float r4 = java.lang.Math.abs(r4)
            H2.d r0 = r3.f55015j
            int r2 = r0.f6032b
            float r2 = (float) r2
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 <= 0) goto L6e
            int r4 = r6.getActionIndex()
            int r4 = r6.getPointerId(r4)
            r0.b(r5, r4)
        L6e:
            boolean r3 = r3.f55016k
            r3 = r3 ^ r1
            return r3
    }

    public final void x(int r4) {
            r3 = this;
            r0 = 1
            if (r4 == r0) goto L3f
            r1 = 2
            if (r4 != r1) goto L7
            goto L3f
        L7:
            java.lang.ref.WeakReference<V extends android.view.View> r0 = r3.f54999M
            if (r0 == 0) goto L3b
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto L12
            goto L3b
        L12:
            java.lang.ref.WeakReference<V extends android.view.View> r0 = r3.f54999M
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            Cf.f r1 = new Cf.f
            r1.<init>(r3, r4)
            android.view.ViewParent r3 = r0.getParent()
            if (r3 == 0) goto L37
            boolean r3 = r3.isLayoutRequested()
            if (r3 == 0) goto L37
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            boolean r3 = r0.isAttachedToWindow()
            if (r3 == 0) goto L37
            r0.post(r1)
            return
        L37:
            r1.run()
            return
        L3b:
            r3.y(r4)
            return
        L3f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "STATE_"
            r1.<init>(r2)
            if (r4 != r0) goto L4d
            java.lang.String r4 = "DRAGGING"
            goto L4f
        L4d:
            java.lang.String r4 = "SETTLING"
        L4f:
            java.lang.String r0 = " should not be set externally."
            java.lang.String r4 = J3.B.a(r1, r4, r0)
            r3.<init>(r4)
            throw r3
    }

    public final void y(int r3) {
            r2 = this;
            int r0 = r2.f55014h
            if (r0 != r3) goto L5
            goto L16
        L5:
            r2.f55014h = r3
            r0 = 3
            r1 = 5
            java.lang.ref.WeakReference<V extends android.view.View> r3 = r2.f54999M
            if (r3 != 0) goto Le
            goto L16
        Le:
            java.lang.Object r3 = r3.get()
            android.view.View r3 = (android.view.View) r3
            if (r3 != 0) goto L17
        L16:
            return
        L17:
            int r0 = r2.f55014h
            if (r0 != r1) goto L1d
            r0 = 4
            goto L1e
        L1d:
            r0 = 0
        L1e:
            int r1 = r3.getVisibility()
            if (r1 == r0) goto L27
            r3.setVisibility(r0)
        L27:
            java.util.LinkedHashSet r3 = r2.f55005X
            java.util.Iterator r3 = r3.iterator()
        L2d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L3d
            java.lang.Object r0 = r3.next()
            Cf.c r0 = (Cf.c) r0
            r0.a()
            goto L2d
        L3d:
            r2.B()
            return
    }

    public final boolean z() {
            r2 = this;
            H2.d r0 = r2.f55015j
            if (r0 == 0) goto Le
            boolean r0 = r2.f55013g
            r1 = 1
            if (r0 != 0) goto Ld
            int r2 = r2.f55014h
            if (r2 != r1) goto Le
        Ld:
            return r1
        Le:
            r2 = 0
            return r2
    }
}
