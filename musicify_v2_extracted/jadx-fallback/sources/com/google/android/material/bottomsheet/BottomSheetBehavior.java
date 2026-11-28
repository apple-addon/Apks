package com.google.android.material.bottomsheet;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BottomSheetBehavior<V extends android.view.View> extends androidx.coordinatorlayout.widget.CoordinatorLayout.c<V> implements p404tf.b {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public p404tf.f f54368A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public int f54369B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public int f54370C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public boolean f54371D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public java.util.HashMap f54372E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public final android.util.SparseIntArray f54373F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public final com.google.android.material.bottomsheet.BottomSheetBehavior.b f54374G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f54375H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final boolean f54376L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final boolean f54377M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final boolean f54378Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final boolean f54379T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final boolean f54380U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final boolean f54381V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final boolean f54382W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f54383X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f54384Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final boolean f54385Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f54386a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Bf.j f54387a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f54388b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f54389b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f54390c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.google.android.material.bottomsheet.BottomSheetBehavior<V>.e f54391c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f54392d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final android.animation.ValueAnimator f54393d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f54394e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final int f54395e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f54396f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f54397f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f54398g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f54399g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f54400h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final float f54401h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f54402i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Bf.g f54403j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final float f54404j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final android.content.res.ColorStateList f54405k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f54406k0;
    public final int l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f54407l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final boolean f54408m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f54409n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public H2.d f54410o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f54411p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f54412q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f54413r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final float f54414s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f54415t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f54416u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f54417v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public java.lang.ref.WeakReference<V> f54418w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f54419x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public java.lang.ref.WeakReference<android.view.View> f54420x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f54421y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final java.util.ArrayList<com.google.android.material.bottomsheet.BottomSheetBehavior.c> f54422y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public android.view.VelocityTracker f54423z0;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.bottomsheet.BottomSheetBehavior f54424a;

        public a(com.google.android.material.bottomsheet.BottomSheetBehavior r1) {
                r0 = this;
                r0.f54424a = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1) {
                r0 = this;
                r1 = 5
                com.google.android.material.bottomsheet.BottomSheetBehavior r0 = r0.f54424a
                r0.N(r1)
                java.lang.ref.WeakReference<V extends android.view.View> r1 = r0.f54418w0
                if (r1 == 0) goto L1b
                java.lang.Object r1 = r1.get()
                if (r1 == 0) goto L1b
                java.lang.ref.WeakReference<V extends android.view.View> r0 = r0.f54418w0
                java.lang.Object r0 = r0.get()
                android.view.View r0 = (android.view.View) r0
                r0.requestLayout()
            L1b:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends H2.d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.bottomsheet.BottomSheetBehavior f54425a;

        public b(com.google.android.material.bottomsheet.BottomSheetBehavior r1) {
                r0 = this;
                r0.<init>()
                r0.f54425a = r1
                return
        }

        @Override // H2.d.c
        public final int a(android.view.View r1, int r2) {
                r0 = this;
                int r0 = r1.getLeft()
                return r0
        }

        @Override // H2.d.c
        public final int b(android.view.View r1, int r2) {
                r0 = this;
                com.google.android.material.bottomsheet.BottomSheetBehavior r1 = r0.f54425a
                int r1 = r1.F()
                int r0 = r0.d()
                int r0 = Bd.c.f(r2, r1, r0)
                return r0
        }

        @Override // H2.d.c
        public final int d() {
                r1 = this;
                com.google.android.material.bottomsheet.BottomSheetBehavior r1 = r1.f54425a
                boolean r0 = r1.f54406k0
                if (r0 == 0) goto L9
                int r1 = r1.f54417v0
                return r1
            L9:
                int r1 = r1.f54402i0
                return r1
        }

        @Override // H2.d.c
        public final void h(int r2) {
                r1 = this;
                r0 = 1
                if (r2 != r0) goto Lc
                com.google.android.material.bottomsheet.BottomSheetBehavior r1 = r1.f54425a
                boolean r2 = r1.f54408m0
                if (r2 == 0) goto Lc
                r1.N(r0)
            Lc:
                return
        }

        @Override // H2.d.c
        public final void i(android.view.View r1, int r2, int r3) {
                r0 = this;
                com.google.android.material.bottomsheet.BottomSheetBehavior r0 = r0.f54425a
                r0.B(r3)
                return
        }

        @Override // H2.d.c
        public final void j(android.view.View r5, float r6, float r7) {
                r4 = this;
                r0 = 0
                int r1 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                r2 = 6
                r3 = 3
                com.google.android.material.bottomsheet.BottomSheetBehavior r4 = r4.f54425a
                if (r1 >= 0) goto L20
                boolean r6 = r4.f54388b
                if (r6 == 0) goto L10
            Ld:
                r2 = r3
                goto Le1
            L10:
                int r6 = r5.getTop()
                java.lang.System.currentTimeMillis()
                r4.getClass()
                int r7 = r4.f54399g0
                if (r6 <= r7) goto Ld
                goto Le1
            L20:
                boolean r1 = r4.f54406k0
                if (r1 == 0) goto L6f
                boolean r1 = r4.O(r5, r7)
                if (r1 == 0) goto L6f
                float r6 = java.lang.Math.abs(r6)
                float r0 = java.lang.Math.abs(r7)
                int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                if (r6 >= 0) goto L3d
                int r6 = r4.f54392d
                float r6 = (float) r6
                int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
                if (r6 > 0) goto L4c
            L3d:
                int r6 = r5.getTop()
                int r7 = r4.f54417v0
                int r0 = r4.F()
                int r0 = r0 + r7
                int r0 = r0 / 2
                if (r6 <= r0) goto L4f
            L4c:
                r2 = 5
                goto Le1
            L4f:
                boolean r6 = r4.f54388b
                if (r6 == 0) goto L54
                goto Ld
            L54:
                int r6 = r5.getTop()
                int r7 = r4.F()
                int r6 = r6 - r7
                int r6 = java.lang.Math.abs(r6)
                int r7 = r5.getTop()
                int r0 = r4.f54399g0
                int r7 = r7 - r0
                int r7 = java.lang.Math.abs(r7)
                if (r6 >= r7) goto Le1
                goto Ld
            L6f:
                int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                r1 = 4
                if (r0 == 0) goto La0
                float r6 = java.lang.Math.abs(r6)
                float r7 = java.lang.Math.abs(r7)
                int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
                if (r6 <= 0) goto L81
                goto La0
            L81:
                boolean r6 = r4.f54388b
                if (r6 == 0) goto L87
            L85:
                r2 = r1
                goto Le1
            L87:
                int r6 = r5.getTop()
                int r7 = r4.f54399g0
                int r7 = r6 - r7
                int r7 = java.lang.Math.abs(r7)
                int r0 = r4.f54402i0
                int r6 = r6 - r0
                int r6 = java.lang.Math.abs(r6)
                if (r7 >= r6) goto L85
                r4.getClass()
                goto Le1
            La0:
                int r6 = r5.getTop()
                boolean r7 = r4.f54388b
                if (r7 == 0) goto Lbb
                int r7 = r4.f54397f0
                int r7 = r6 - r7
                int r7 = java.lang.Math.abs(r7)
                int r0 = r4.f54402i0
                int r6 = r6 - r0
                int r6 = java.lang.Math.abs(r6)
                if (r7 >= r6) goto L85
                goto Ld
            Lbb:
                int r7 = r4.f54399g0
                if (r6 >= r7) goto Lcf
                int r7 = r4.f54402i0
                int r7 = r6 - r7
                int r7 = java.lang.Math.abs(r7)
                if (r6 >= r7) goto Lcb
                goto Ld
            Lcb:
                r4.getClass()
                goto Le1
            Lcf:
                int r7 = r6 - r7
                int r7 = java.lang.Math.abs(r7)
                int r0 = r4.f54402i0
                int r6 = r6 - r0
                int r6 = java.lang.Math.abs(r6)
                if (r7 >= r6) goto L85
                r4.getClass()
            Le1:
                r4.getClass()
                r6 = 1
                r4.P(r5, r2, r6)
                return
        }

        @Override // H2.d.c
        public final boolean k(android.view.View r4, int r5) {
                r3 = this;
                com.google.android.material.bottomsheet.BottomSheetBehavior r3 = r3.f54425a
                int r0 = r3.f54409n0
                r1 = 1
                if (r0 != r1) goto L8
                goto L38
            L8:
                boolean r2 = r3.f54371D0
                if (r2 == 0) goto Ld
                goto L38
            Ld:
                r2 = 3
                if (r0 != r2) goto L2a
                int r0 = r3.f54369B0
                if (r0 != r5) goto L2a
                java.lang.ref.WeakReference<android.view.View> r5 = r3.f54420x0
                if (r5 == 0) goto L1f
                java.lang.Object r5 = r5.get()
                android.view.View r5 = (android.view.View) r5
                goto L20
            L1f:
                r5 = 0
            L20:
                if (r5 == 0) goto L2a
                r0 = -1
                boolean r5 = r5.canScrollVertically(r0)
                if (r5 == 0) goto L2a
                goto L38
            L2a:
                java.lang.System.currentTimeMillis()
                java.lang.ref.WeakReference<V extends android.view.View> r3 = r3.f54418w0
                if (r3 == 0) goto L38
                java.lang.Object r3 = r3.get()
                if (r3 != r4) goto L38
                return r1
            L38:
                r3 = 0
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
        public c() {
                r0 = this;
                r0.<init>()
                return
        }

        public void a(android.view.View r1) {
                r0 = this;
                return
        }

        public abstract void b(android.view.View r1, float r2);

        public abstract void c(android.view.View r1, int r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends G2.a {
        public static final android.os.Parcelable.Creator<com.google.android.material.bottomsheet.BottomSheetBehavior.d> CREATOR = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f54426c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f54427d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f54428e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f54429f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f54430g;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.ClassLoaderCreator<com.google.android.material.bottomsheet.BottomSheetBehavior.d> {
            @Override // android.os.Parcelable.Creator
            public final java.lang.Object createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    com.google.android.material.bottomsheet.BottomSheetBehavior$d r1 = new com.google.android.material.bottomsheet.BottomSheetBehavior$d
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final com.google.android.material.bottomsheet.BottomSheetBehavior.d createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                    r0 = this;
                    com.google.android.material.bottomsheet.BottomSheetBehavior$d r0 = new com.google.android.material.bottomsheet.BottomSheetBehavior$d
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final java.lang.Object[] newArray(int r1) {
                    r0 = this;
                    com.google.android.material.bottomsheet.BottomSheetBehavior$d[] r0 = new com.google.android.material.bottomsheet.BottomSheetBehavior.d[r1]
                    return r0
            }
        }

        static {
                com.google.android.material.bottomsheet.BottomSheetBehavior$d$a r0 = new com.google.android.material.bottomsheet.BottomSheetBehavior$d$a
                r0.<init>()
                com.google.android.material.bottomsheet.BottomSheetBehavior.d.CREATOR = r0
                return
        }

        public d(android.os.Parcel r3, java.lang.ClassLoader r4) {
                r2 = this;
                r2.<init>(r3, r4)
                int r4 = r3.readInt()
                r2.f54426c = r4
                int r4 = r3.readInt()
                r2.f54427d = r4
                int r4 = r3.readInt()
                r0 = 0
                r1 = 1
                if (r4 != r1) goto L19
                r4 = r1
                goto L1a
            L19:
                r4 = r0
            L1a:
                r2.f54428e = r4
                int r4 = r3.readInt()
                if (r4 != r1) goto L24
                r4 = r1
                goto L25
            L24:
                r4 = r0
            L25:
                r2.f54429f = r4
                int r3 = r3.readInt()
                if (r3 != r1) goto L2e
                r0 = r1
            L2e:
                r2.f54430g = r0
                return
        }

        public d(com.google.android.material.bottomsheet.BottomSheetBehavior r2) {
                r1 = this;
                android.view.AbsSavedState r0 = android.view.AbsSavedState.EMPTY_STATE
                r1.<init>(r0)
                int r0 = r2.f54409n0
                r1.f54426c = r0
                int r0 = r2.f54394e
                r1.f54427d = r0
                boolean r0 = r2.f54388b
                r1.f54428e = r0
                boolean r0 = r2.f54406k0
                r1.f54429f = r0
                boolean r2 = r2.f54407l0
                r1.f54430g = r2
                return
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                int r2 = r0.f54426c
                r1.writeInt(r2)
                int r2 = r0.f54427d
                r1.writeInt(r2)
                boolean r2 = r0.f54428e
                r1.writeInt(r2)
                boolean r2 = r0.f54429f
                r1.writeInt(r2)
                boolean r0 = r0.f54430g
                r1.writeInt(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f54431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f54432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.google.android.material.bottomsheet.BottomSheetBehavior.e.a f54433c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.bottomsheet.BottomSheetBehavior f54434d;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.google.android.material.bottomsheet.BottomSheetBehavior.e f54435a;

            public a(com.google.android.material.bottomsheet.BottomSheetBehavior.e r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f54435a = r1
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r3 = this;
                    r0 = 0
                    com.google.android.material.bottomsheet.BottomSheetBehavior$e r3 = r3.f54435a
                    r3.f54432b = r0
                    com.google.android.material.bottomsheet.BottomSheetBehavior r0 = r3.f54434d
                    H2.d r1 = r0.f54410o0
                    if (r1 == 0) goto L17
                    boolean r1 = r1.g()
                    if (r1 == 0) goto L17
                    int r0 = r3.f54431a
                    r3.a(r0)
                    return
                L17:
                    int r1 = r0.f54409n0
                    r2 = 2
                    if (r1 != r2) goto L21
                    int r3 = r3.f54431a
                    r0.N(r3)
                L21:
                    return
            }
        }

        public e(com.google.android.material.bottomsheet.BottomSheetBehavior r1) {
                r0 = this;
                r0.<init>()
                r0.f54434d = r1
                com.google.android.material.bottomsheet.BottomSheetBehavior$e$a r1 = new com.google.android.material.bottomsheet.BottomSheetBehavior$e$a
                r1.<init>(r0)
                r0.f54433c = r1
                return
        }

        public final void a(int r3) {
                r2 = this;
                com.google.android.material.bottomsheet.BottomSheetBehavior r0 = r2.f54434d
                java.lang.ref.WeakReference<V extends android.view.View> r1 = r0.f54418w0
                if (r1 == 0) goto L25
                java.lang.Object r1 = r1.get()
                if (r1 != 0) goto Ld
                goto L25
            Ld:
                r2.f54431a = r3
                boolean r3 = r2.f54432b
                if (r3 != 0) goto L25
                java.lang.ref.WeakReference<V extends android.view.View> r3 = r0.f54418w0
                java.lang.Object r3 = r3.get()
                android.view.View r3 = (android.view.View) r3
                com.google.android.material.bottomsheet.BottomSheetBehavior$e$a r0 = r2.f54433c
                java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
                r3.postOnAnimation(r0)
                r3 = 1
                r2.f54432b = r3
            L25:
                return
        }
    }

    public BottomSheetBehavior() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.f54386a = r0
            r0 = 1
            r3.f54388b = r0
            r1 = -1
            r3.l = r1
            r3.f54419x = r1
            com.google.android.material.bottomsheet.BottomSheetBehavior$e r2 = new com.google.android.material.bottomsheet.BottomSheetBehavior$e
            r2.<init>(r3)
            r3.f54391c0 = r2
            r2 = 1056964608(0x3f000000, float:0.5)
            r3.f54401h0 = r2
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3.f54404j0 = r2
            r3.f54408m0 = r0
            r0 = 4
            r3.f54409n0 = r0
            r0 = 1036831949(0x3dcccccd, float:0.1)
            r3.f54414s0 = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.f54422y0 = r0
            r3.f54370C0 = r1
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            r3.f54373F0 = r0
            com.google.android.material.bottomsheet.BottomSheetBehavior$b r0 = new com.google.android.material.bottomsheet.BottomSheetBehavior$b
            r0.<init>(r3)
            r3.f54374G0 = r0
            return
    }

    public BottomSheetBehavior(android.content.Context r12, android.util.AttributeSet r13) {
            r11 = this;
            r0 = 2
            r11.<init>(r12, r13)
            r1 = 0
            r11.f54386a = r1
            r2 = 1
            r11.f54388b = r2
            r3 = -1
            r11.l = r3
            r11.f54419x = r3
            com.google.android.material.bottomsheet.BottomSheetBehavior$e r4 = new com.google.android.material.bottomsheet.BottomSheetBehavior$e
            r4.<init>(r11)
            r11.f54391c0 = r4
            r4 = 1056964608(0x3f000000, float:0.5)
            r11.f54401h0 = r4
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r11.f54404j0 = r5
            r11.f54408m0 = r2
            r6 = 4
            r11.f54409n0 = r6
            r7 = 1036831949(0x3dcccccd, float:0.1)
            r11.f54414s0 = r7
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r11.f54422y0 = r7
            r11.f54370C0 = r3
            android.util.SparseIntArray r7 = new android.util.SparseIntArray
            r7.<init>()
            r11.f54373F0 = r7
            com.google.android.material.bottomsheet.BottomSheetBehavior$b r7 = new com.google.android.material.bottomsheet.BottomSheetBehavior$b
            r7.<init>(r11)
            r11.f54374G0 = r7
            android.content.res.Resources r7 = r12.getResources()
            r8 = 2131166359(0x7f070497, float:1.7946961E38)
            int r7 = r7.getDimensionPixelSize(r8)
            r11.f54400h = r7
            int[] r7 = We.a.f25038g
            android.content.res.TypedArray r7 = r12.obtainStyledAttributes(r13, r7)
            r8 = 3
            boolean r9 = r7.hasValue(r8)
            if (r9 == 0) goto L5f
            android.content.res.ColorStateList r8 = p480xf.c.a(r12, r7, r8)
            r11.f54405k = r8
        L5f:
            r8 = 21
            boolean r8 = r7.hasValue(r8)
            if (r8 == 0) goto L77
            r8 = 2130968731(0x7f04009b, float:1.7546124E38)
            r9 = 2132083919(0x7f1504cf, float:1.9807994E38)
            Bf.j$a r13 = Bf.j.c(r12, r13, r8, r9)
            Bf.j r13 = r13.a()
            r11.f54387a0 = r13
        L77:
            Bf.j r13 = r11.f54387a0
            if (r13 != 0) goto L7c
            goto La6
        L7c:
            Bf.g r8 = new Bf.g
            r8.<init>(r13)
            r11.f54403j = r8
            r8.k(r12)
            android.content.res.ColorStateList r13 = r11.f54405k
            if (r13 == 0) goto L90
            Bf.g r8 = r11.f54403j
            r8.m(r13)
            goto La6
        L90:
            android.util.TypedValue r13 = new android.util.TypedValue
            r13.<init>()
            android.content.res.Resources$Theme r8 = r12.getTheme()
            r9 = 16842801(0x1010031, float:2.3693695E-38)
            r8.resolveAttribute(r9, r13, r2)
            Bf.g r8 = r11.f54403j
            int r13 = r13.data
            r8.setTint(r13)
        La6:
            float r13 = r11.z()
            r8 = 1065353216(0x3f800000, float:1.0)
            float[] r9 = new float[r0]
            r9[r1] = r13
            r9[r2] = r8
            android.animation.ValueAnimator r13 = android.animation.ValueAnimator.ofFloat(r9)
            r11.f54393d0 = r13
            r9 = 500(0x1f4, double:2.47E-321)
            r13.setDuration(r9)
            android.animation.ValueAnimator r13 = r11.f54393d0
            df.b r9 = new df.b
            r9.<init>(r11)
            r13.addUpdateListener(r9)
            float r13 = r7.getDimension(r0, r5)
            r11.f54404j0 = r13
            boolean r13 = r7.hasValue(r1)
            if (r13 == 0) goto Ld9
            int r13 = r7.getDimensionPixelSize(r1, r3)
            r11.l = r13
        Ld9:
            boolean r13 = r7.hasValue(r2)
            if (r13 == 0) goto Le5
            int r13 = r7.getDimensionPixelSize(r2, r3)
            r11.f54419x = r13
        Le5:
            r13 = 9
            android.util.TypedValue r0 = r7.peekValue(r13)
            if (r0 == 0) goto Lf5
            int r0 = r0.data
            if (r0 != r3) goto Lf5
            r11.L(r0, r1)
            goto Lfc
        Lf5:
            int r13 = r7.getDimensionPixelSize(r13, r3)
            r11.L(r13, r1)
        Lfc:
            r13 = 8
            boolean r13 = r7.getBoolean(r13, r1)
            r11.K(r13)
            r13 = 13
            boolean r13 = r7.getBoolean(r13, r1)
            r11.f54375H = r13
            r13 = 6
            boolean r13 = r7.getBoolean(r13, r2)
            r11.J(r13)
            r13 = 12
            boolean r13 = r7.getBoolean(r13, r1)
            r11.f54407l0 = r13
            boolean r13 = r7.getBoolean(r6, r2)
            r11.f54408m0 = r13
            r13 = 10
            int r13 = r7.getInt(r13, r1)
            r11.f54386a = r13
            r13 = 7
            float r13 = r7.getFloat(r13, r4)
            r0 = 0
            int r0 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r0 <= 0) goto L1d2
            int r0 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r0 >= 0) goto L1d2
            r11.f54401h0 = r13
            java.lang.ref.WeakReference<V extends android.view.View> r0 = r11.f54418w0
            if (r0 == 0) goto L147
            int r0 = r11.f54417v0
            float r0 = (float) r0
            float r8 = r8 - r13
            float r8 = r8 * r0
            int r13 = (int) r8
            r11.f54399g0 = r13
        L147:
            r13 = 5
            android.util.TypedValue r0 = r7.peekValue(r13)
            java.lang.String r3 = "offset must be greater than or equal to 0"
            r4 = 16
            if (r0 == 0) goto L168
            int r5 = r0.type
            if (r5 != r4) goto L168
            int r13 = r0.data
            if (r13 < 0) goto L162
            r11.f54395e0 = r13
            int r13 = r11.f54409n0
            r11.R(r13, r2)
            goto L175
        L162:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            r11.<init>(r3)
            throw r11
        L168:
            int r13 = r7.getDimensionPixelOffset(r13, r1)
            if (r13 < 0) goto L1cc
            r11.f54395e0 = r13
            int r13 = r11.f54409n0
            r11.R(r13, r2)
        L175:
            r13 = 11
            r0 = 500(0x1f4, float:7.0E-43)
            int r13 = r7.getInt(r13, r0)
            r11.f54392d = r13
            r13 = 17
            boolean r13 = r7.getBoolean(r13, r1)
            r11.f54376L = r13
            r13 = 18
            boolean r13 = r7.getBoolean(r13, r1)
            r11.f54377M = r13
            r13 = 19
            boolean r13 = r7.getBoolean(r13, r1)
            r11.f54378Q = r13
            r13 = 20
            boolean r13 = r7.getBoolean(r13, r2)
            r11.f54379T = r13
            r13 = 14
            boolean r13 = r7.getBoolean(r13, r1)
            r11.f54380U = r13
            r13 = 15
            boolean r13 = r7.getBoolean(r13, r1)
            r11.f54381V = r13
            boolean r13 = r7.getBoolean(r4, r1)
            r11.f54382W = r13
            r13 = 23
            boolean r13 = r7.getBoolean(r13, r2)
            r11.f54385Z = r13
            r7.recycle()
            android.view.ViewConfiguration r12 = android.view.ViewConfiguration.get(r12)
            int r12 = r12.getScaledMaximumFlingVelocity()
            float r12 = (float) r12
            r11.f54390c = r12
            return
        L1cc:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            r11.<init>(r3)
            throw r11
        L1d2:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "ratio must be a float value between 0 and 1"
            r11.<init>(r12)
            throw r11
    }

    public static android.view.View C(android.view.View r3) {
            int r0 = r3.getVisibility()
            if (r0 == 0) goto L7
            goto L2b
        L7:
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            boolean r0 = x2.E.d.h(r3)
            if (r0 == 0) goto L10
            return r3
        L10:
            boolean r0 = r3 instanceof android.view.ViewGroup
            if (r0 == 0) goto L2b
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            int r0 = r3.getChildCount()
            r1 = 0
        L1b:
            if (r1 >= r0) goto L2b
            android.view.View r2 = r3.getChildAt(r1)
            android.view.View r2 = C(r2)
            if (r2 == 0) goto L28
            return r2
        L28:
            int r1 = r1 + 1
            goto L1b
        L2b:
            r3 = 0
            return r3
    }

    public static <V extends android.view.View> com.google.android.material.bottomsheet.BottomSheetBehavior<V> D(V r1) {
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            boolean r0 = r1 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
            if (r0 == 0) goto L1b
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r1 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r1
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r1 = r1.f30459a
            boolean r0 = r1 instanceof com.google.android.material.bottomsheet.BottomSheetBehavior
            if (r0 == 0) goto L13
            com.google.android.material.bottomsheet.BottomSheetBehavior r1 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r1
            return r1
        L13:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "The view is not associated with BottomSheetBehavior"
            r1.<init>(r0)
            throw r1
        L1b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "The view is not a child of CoordinatorLayout"
            r1.<init>(r0)
            throw r1
    }

    public static int E(int r0, int r1, int r2, int r3) {
            int r0 = android.view.ViewGroup.getChildMeasureSpec(r0, r1, r3)
            r1 = -1
            if (r2 != r1) goto L8
            return r0
        L8:
            int r1 = android.view.View.MeasureSpec.getMode(r0)
            int r0 = android.view.View.MeasureSpec.getSize(r0)
            r3 = 1073741824(0x40000000, float:2.0)
            if (r1 == r3) goto L22
            if (r0 != 0) goto L17
            goto L1b
        L17:
            int r2 = java.lang.Math.min(r0, r2)
        L1b:
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            return r0
        L22:
            int r0 = java.lang.Math.min(r0, r2)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            return r0
    }

    public final int A() {
            r3 = this;
            boolean r0 = r3.f54396f
            if (r0 == 0) goto L1d
            int r0 = r3.f54398g
            int r1 = r3.f54417v0
            int r2 = r3.f54416u0
            int r2 = r2 * 9
            int r2 = r2 / 16
            int r1 = r1 - r2
            int r0 = java.lang.Math.max(r0, r1)
            int r1 = r3.f54415t0
            int r0 = java.lang.Math.min(r0, r1)
            int r3 = r3.f54383X
        L1b:
            int r0 = r0 + r3
            return r0
        L1d:
            boolean r0 = r3.f54375H
            if (r0 != 0) goto L33
            boolean r0 = r3.f54376L
            if (r0 != 0) goto L33
            int r0 = r3.f54421y
            if (r0 <= 0) goto L33
            int r1 = r3.f54394e
            int r3 = r3.f54400h
            int r0 = r0 + r3
            int r3 = java.lang.Math.max(r1, r0)
            return r3
        L33:
            int r0 = r3.f54394e
            int r3 = r3.f54383X
            goto L1b
    }

    public final void B(int r5) {
            r4 = this;
            java.lang.ref.WeakReference<V extends android.view.View> r0 = r4.f54418w0
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L47
            java.util.ArrayList<com.google.android.material.bottomsheet.BottomSheetBehavior$c> r1 = r4.f54422y0
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L47
            int r2 = r4.f54402i0
            if (r5 > r2) goto L2a
            int r3 = r4.F()
            if (r2 != r3) goto L1d
            goto L2a
        L1d:
            int r2 = r4.f54402i0
            int r5 = r2 - r5
            float r5 = (float) r5
            int r4 = r4.F()
            int r2 = r2 - r4
            float r4 = (float) r2
        L28:
            float r5 = r5 / r4
            goto L34
        L2a:
            int r2 = r4.f54402i0
            int r5 = r2 - r5
            float r5 = (float) r5
            int r4 = r4.f54417v0
            int r4 = r4 - r2
            float r4 = (float) r4
            goto L28
        L34:
            r4 = 0
        L35:
            int r2 = r1.size()
            if (r4 >= r2) goto L47
            java.lang.Object r2 = r1.get(r4)
            com.google.android.material.bottomsheet.BottomSheetBehavior$c r2 = (com.google.android.material.bottomsheet.BottomSheetBehavior.c) r2
            r2.b(r0, r5)
            int r4 = r4 + 1
            goto L35
        L47:
            return
    }

    public final int F() {
            r2 = this;
            boolean r0 = r2.f54388b
            if (r0 == 0) goto L7
            int r2 = r2.f54397f0
            return r2
        L7:
            int r0 = r2.f54395e0
            boolean r1 = r2.f54379T
            if (r1 == 0) goto Lf
            r2 = 0
            goto L11
        Lf:
            int r2 = r2.f54384Y
        L11:
            int r2 = java.lang.Math.max(r0, r2)
            return r2
    }

    public final int G(int r2) {
            r1 = this;
            r0 = 3
            if (r2 == r0) goto L21
            r0 = 4
            if (r2 == r0) goto L1e
            r0 = 5
            if (r2 == r0) goto L1b
            r0 = 6
            if (r2 != r0) goto Lf
            int r1 = r1.f54399g0
            return r1
        Lf:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Invalid state to get top offset: "
            java.lang.String r2 = F9.c.a(r2, r0)
            r1.<init>(r2)
            throw r1
        L1b:
            int r1 = r1.f54417v0
            return r1
        L1e:
            int r1 = r1.f54402i0
            return r1
        L21:
            int r1 = r1.F()
            return r1
    }

    public final boolean H() {
            r2 = this;
            java.lang.ref.WeakReference<V extends android.view.View> r0 = r2.f54418w0
            r1 = 0
            if (r0 == 0) goto L20
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto Lc
            goto L20
        Lc:
            r0 = 2
            int[] r0 = new int[r0]
            java.lang.ref.WeakReference<V extends android.view.View> r2 = r2.f54418w0
            java.lang.Object r2 = r2.get()
            android.view.View r2 = (android.view.View) r2
            r2.getLocationOnScreen(r0)
            r2 = 1
            r0 = r0[r2]
            if (r0 != 0) goto L20
            return r2
        L20:
            return r1
    }

    public final void I(com.google.android.material.bottomsheet.BottomSheetBehavior.c r1) {
            r0 = this;
            java.util.ArrayList<com.google.android.material.bottomsheet.BottomSheetBehavior$c> r0 = r0.f54422y0
            r0.remove(r1)
            return
    }

    public final void J(boolean r2) {
            r1 = this;
            boolean r0 = r1.f54388b
            if (r0 != r2) goto L5
            return
        L5:
            r1.f54388b = r2
            java.lang.ref.WeakReference<V extends android.view.View> r2 = r1.f54418w0
            if (r2 == 0) goto Le
            r1.y()
        Le:
            boolean r2 = r1.f54388b
            if (r2 == 0) goto L19
            int r2 = r1.f54409n0
            r0 = 6
            if (r2 != r0) goto L19
            r2 = 3
            goto L1b
        L19:
            int r2 = r1.f54409n0
        L1b:
            r1.N(r2)
            int r2 = r1.f54409n0
            r0 = 1
            r1.R(r2, r0)
            r1.Q()
            return
    }

    public final void K(boolean r2) {
            r1 = this;
            boolean r0 = r1.f54406k0
            if (r0 == r2) goto L14
            r1.f54406k0 = r2
            if (r2 != 0) goto L11
            int r2 = r1.f54409n0
            r0 = 5
            if (r2 != r0) goto L11
            r2 = 4
            r1.M(r2)
        L11:
            r1.Q()
        L14:
            return
    }

    public final void L(int r2, boolean r3) {
            r1 = this;
            r0 = -1
            if (r2 != r0) goto Lb
            boolean r2 = r1.f54396f
            if (r2 != 0) goto L14
            r2 = 1
            r1.f54396f = r2
            goto L1e
        Lb:
            boolean r0 = r1.f54396f
            if (r0 != 0) goto L15
            int r0 = r1.f54394e
            if (r0 == r2) goto L14
            goto L15
        L14:
            return
        L15:
            r0 = 0
            r1.f54396f = r0
            int r2 = java.lang.Math.max(r0, r2)
            r1.f54394e = r2
        L1e:
            r1.T(r3)
            return
    }

    public final void M(int r4) {
            r3 = this;
            r0 = 1
            if (r4 == r0) goto L59
            r1 = 2
            if (r4 != r1) goto L7
            goto L59
        L7:
            boolean r0 = r3.f54406k0
            if (r0 != 0) goto Lf
            r0 = 5
            if (r4 != r0) goto Lf
            return
        Lf:
            r0 = 6
            if (r4 != r0) goto L20
            boolean r0 = r3.f54388b
            if (r0 == 0) goto L20
            int r0 = r3.G(r4)
            int r1 = r3.f54397f0
            if (r0 > r1) goto L20
            r0 = 3
            goto L21
        L20:
            r0 = r4
        L21:
            java.lang.ref.WeakReference<V extends android.view.View> r1 = r3.f54418w0
            if (r1 == 0) goto L55
            java.lang.Object r1 = r1.get()
            if (r1 != 0) goto L2c
            goto L55
        L2c:
            java.lang.ref.WeakReference<V extends android.view.View> r4 = r3.f54418w0
            java.lang.Object r4 = r4.get()
            android.view.View r4 = (android.view.View) r4
            df.a r1 = new df.a
            r1.<init>(r3, r4, r0)
            android.view.ViewParent r3 = r4.getParent()
            if (r3 == 0) goto L51
            boolean r3 = r3.isLayoutRequested()
            if (r3 == 0) goto L51
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            boolean r3 = r4.isAttachedToWindow()
            if (r3 == 0) goto L51
            r4.post(r1)
            return
        L51:
            r1.run()
            return
        L55:
            r3.N(r4)
            return
        L59:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "STATE_"
            r1.<init>(r2)
            if (r4 != r0) goto L67
            java.lang.String r4 = "DRAGGING"
            goto L69
        L67:
            java.lang.String r4 = "SETTLING"
        L69:
            java.lang.String r0 = " should not be set externally."
            java.lang.String r4 = J3.B.a(r1, r4, r0)
            r3.<init>(r4)
            throw r3
    }

    public final void N(int r8) {
            r7 = this;
            int r0 = r7.f54409n0
            if (r0 != r8) goto L5
            goto L20
        L5:
            r7.f54409n0 = r8
            r0 = 5
            r1 = 6
            r2 = 3
            r3 = 4
            if (r8 == r3) goto L13
            if (r8 == r2) goto L13
            if (r8 == r1) goto L13
            boolean r4 = r7.f54406k0
        L13:
            java.lang.ref.WeakReference<V extends android.view.View> r4 = r7.f54418w0
            if (r4 != 0) goto L18
            goto L20
        L18:
            java.lang.Object r4 = r4.get()
            android.view.View r4 = (android.view.View) r4
            if (r4 != 0) goto L21
        L20:
            return
        L21:
            r5 = 1
            r6 = 0
            if (r8 != r2) goto L29
            r7.S(r5)
            goto L32
        L29:
            if (r8 == r1) goto L2f
            if (r8 == r0) goto L2f
            if (r8 != r3) goto L32
        L2f:
            r7.S(r6)
        L32:
            r7.R(r8, r5)
        L35:
            java.util.ArrayList<com.google.android.material.bottomsheet.BottomSheetBehavior$c> r0 = r7.f54422y0
            int r1 = r0.size()
            if (r6 >= r1) goto L49
            java.lang.Object r0 = r0.get(r6)
            com.google.android.material.bottomsheet.BottomSheetBehavior$c r0 = (com.google.android.material.bottomsheet.BottomSheetBehavior.c) r0
            r0.c(r4, r8)
            int r6 = r6 + 1
            goto L35
        L49:
            r7.Q()
            return
    }

    public final boolean O(android.view.View r5, float r6) {
            r4 = this;
            boolean r0 = r4.f54407l0
            r1 = 1
            if (r0 == 0) goto L6
            return r1
        L6:
            int r0 = r5.getTop()
            int r2 = r4.f54402i0
            r3 = 0
            if (r0 >= r2) goto L10
            return r3
        L10:
            int r0 = r4.A()
            int r5 = r5.getTop()
            float r5 = (float) r5
            float r2 = r4.f54414s0
            float r6 = r6 * r2
            float r6 = r6 + r5
            int r4 = r4.f54402i0
            float r4 = (float) r4
            float r6 = r6 - r4
            float r4 = java.lang.Math.abs(r6)
            float r5 = (float) r0
            float r4 = r4 / r5
            r5 = 1056964608(0x3f000000, float:0.5)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L2e
            return r1
        L2e:
            return r3
    }

    public final void P(android.view.View r3, int r4, boolean r5) {
            r2 = this;
            int r0 = r2.G(r4)
            H2.d r1 = r2.f54410o0
            if (r1 == 0) goto L2d
            if (r5 == 0) goto L15
            int r3 = r3.getLeft()
            boolean r3 = r1.p(r3, r0)
            if (r3 == 0) goto L2d
            goto L1f
        L15:
            int r5 = r3.getLeft()
            boolean r3 = r1.r(r3, r5, r0)
            if (r3 == 0) goto L2d
        L1f:
            r3 = 2
            r2.N(r3)
            r3 = 1
            r2.R(r4, r3)
            com.google.android.material.bottomsheet.BottomSheetBehavior<V>$e r2 = r2.f54391c0
            r2.a(r4)
            return
        L2d:
            r2.N(r4)
            return
    }

    public final void Q() {
            r15 = this;
            java.lang.ref.WeakReference<V extends android.view.View> r0 = r15.f54418w0
            if (r0 == 0) goto L13f
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            if (r0 != 0) goto Le
            goto L13f
        Le:
            r1 = 524288(0x80000, float:7.34684E-40)
            p468x2.E.i(r0, r1)
            r1 = 0
            p468x2.E.f(r0, r1)
            r2 = 262144(0x40000, float:3.67342E-40)
            p468x2.E.i(r0, r2)
            p468x2.E.f(r0, r1)
            r2 = 1048576(0x100000, float:1.469368E-39)
            p468x2.E.i(r0, r2)
            p468x2.E.f(r0, r1)
            android.util.SparseIntArray r2 = r15.f54373F0
            r3 = -1
            int r4 = r2.get(r1, r3)
            if (r4 == r3) goto L39
            p468x2.E.i(r0, r4)
            p468x2.E.f(r0, r1)
            r2.delete(r1)
        L39:
            boolean r4 = r15.f54388b
            r5 = 6
            if (r4 != 0) goto Led
            int r4 = r15.f54409n0
            if (r4 == r5) goto Led
            android.content.res.Resources r4 = r0.getResources()
            r6 = 2132017777(0x7f140271, float:1.9673842E38)
            java.lang.String r10 = r4.getString(r6)
            df.d r11 = new df.d
            r11.<init>(r15, r5)
            java.util.ArrayList r4 = p468x2.E.d(r0)
            r6 = r1
        L57:
            int r7 = r4.size()
            if (r6 >= r7) goto L80
            java.lang.Object r7 = r4.get(r6)
            y2.j$a r7 = (y2.j.a) r7
            java.lang.Object r7 = r7.f84814a
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r7 = (android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction) r7
            java.lang.CharSequence r7 = r7.getLabel()
            boolean r7 = android.text.TextUtils.equals(r10, r7)
            if (r7 == 0) goto L7d
            java.lang.Object r4 = r4.get(r6)
            y2.j$a r4 = (y2.j.a) r4
            int r4 = r4.a()
            r9 = r4
            goto Laf
        L7d:
            int r6 = r6 + 1
            goto L57
        L80:
            r7 = r1
            r6 = r3
        L82:
            r8 = 32
            if (r7 >= r8) goto Lae
            if (r6 != r3) goto Lae
            int[] r8 = p468x2.E.f82783b
            r8 = r8[r7]
            r9 = 1
            r12 = r1
            r13 = r9
        L8f:
            int r14 = r4.size()
            if (r12 >= r14) goto La8
            java.lang.Object r14 = r4.get(r12)
            y2.j$a r14 = (y2.j.a) r14
            int r14 = r14.a()
            if (r14 == r8) goto La3
            r14 = r9
            goto La4
        La3:
            r14 = r1
        La4:
            r13 = r13 & r14
            int r12 = r12 + 1
            goto L8f
        La8:
            if (r13 == 0) goto Lab
            r6 = r8
        Lab:
            int r7 = r7 + 1
            goto L82
        Lae:
            r9 = r6
        Laf:
            if (r9 == r3) goto Lea
            y2.j$a r7 = new y2.j$a
            r8 = 0
            r12 = 0
            r7.<init>(r8, r9, r10, r11, r12)
            android.view.View$AccessibilityDelegate r3 = x2.E.i.a(r0)
            if (r3 != 0) goto Lc0
            r3 = 0
            goto Lcf
        Lc0:
            boolean r4 = r3 instanceof p468x2.C6757a.C0881a
            if (r4 == 0) goto Lc9
            x2.a$a r3 = (p468x2.C6757a.C0881a) r3
            x2.a r3 = r3.f82841a
            goto Lcf
        Lc9:
            x2.a r4 = new x2.a
            r4.<init>(r3)
            r3 = r4
        Lcf:
            if (r3 != 0) goto Ld6
            x2.a r3 = new x2.a
            r3.<init>()
        Ld6:
            p468x2.E.k(r0, r3)
            int r3 = r7.a()
            p468x2.E.i(r0, r3)
            java.util.ArrayList r3 = p468x2.E.d(r0)
            r3.add(r7)
            p468x2.E.f(r0, r1)
        Lea:
            r2.put(r1, r9)
        Led:
            boolean r1 = r15.f54406k0
            if (r1 == 0) goto L100
            int r1 = r15.f54409n0
            r2 = 5
            if (r1 == r2) goto L100
            y2.j$a r1 = y2.j.a.f84809n
            df.d r3 = new df.d
            r3.<init>(r15, r2)
            p468x2.E.j(r0, r1, r3)
        L100:
            int r1 = r15.f54409n0
            r2 = 4
            r3 = 3
            if (r1 == r3) goto L130
            if (r1 == r2) goto L120
            if (r1 == r5) goto L10b
            goto L13f
        L10b:
            y2.j$a r1 = y2.j.a.f84808m
            df.d r4 = new df.d
            r4.<init>(r15, r2)
            p468x2.E.j(r0, r1, r4)
            y2.j$a r1 = y2.j.a.l
            df.d r2 = new df.d
            r2.<init>(r15, r3)
            p468x2.E.j(r0, r1, r2)
            return
        L120:
            boolean r1 = r15.f54388b
            if (r1 == 0) goto L125
            r5 = r3
        L125:
            y2.j$a r1 = y2.j.a.l
            df.d r2 = new df.d
            r2.<init>(r15, r5)
            p468x2.E.j(r0, r1, r2)
            return
        L130:
            boolean r1 = r15.f54388b
            if (r1 == 0) goto L135
            r5 = r2
        L135:
            y2.j$a r1 = y2.j.a.f84808m
            df.d r2 = new df.d
            r2.<init>(r15, r5)
            p468x2.E.j(r0, r1, r2)
        L13f:
            return
    }

    public final void R(int r7, boolean r8) {
            r6 = this;
            r0 = 0
            r1 = 1
            Bf.g r2 = r6.f54403j
            android.animation.ValueAnimator r3 = r6.f54393d0
            r4 = 2
            if (r7 != r4) goto La
            goto L62
        La:
            int r7 = r6.f54409n0
            r5 = 3
            if (r7 != r5) goto L1b
            boolean r7 = r6.f54385Z
            if (r7 != 0) goto L19
            boolean r7 = r6.H()
            if (r7 == 0) goto L1b
        L19:
            r7 = r1
            goto L1c
        L1b:
            r7 = r0
        L1c:
            boolean r5 = r6.f54389b0
            if (r5 == r7) goto L62
            if (r2 != 0) goto L23
            goto L62
        L23:
            r6.f54389b0 = r7
            r5 = 1065353216(0x3f800000, float:1.0)
            if (r8 == 0) goto L4c
            if (r3 == 0) goto L4c
            boolean r8 = r3.isRunning()
            if (r8 == 0) goto L35
            r3.reverse()
            return
        L35:
            Bf.g$b r8 = r2.f1316a
            float r8 = r8.f1337i
            if (r7 == 0) goto L3f
            float r5 = r6.z()
        L3f:
            float[] r6 = new float[r4]
            r6[r0] = r8
            r6[r1] = r5
            r3.setFloatValues(r6)
            r3.start()
            return
        L4c:
            if (r3 == 0) goto L57
            boolean r7 = r3.isRunning()
            if (r7 == 0) goto L57
            r3.cancel()
        L57:
            boolean r7 = r6.f54389b0
            if (r7 == 0) goto L5f
            float r5 = r6.z()
        L5f:
            r2.n(r5)
        L62:
            return
    }

    public final void S(boolean r7) {
            r6 = this;
            java.lang.ref.WeakReference<V extends android.view.View> r0 = r6.f54418w0
            if (r0 != 0) goto L5
            goto L4e
        L5:
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            android.view.ViewParent r0 = r0.getParent()
            boolean r1 = r0 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout
            if (r1 != 0) goto L14
            goto L4e
        L14:
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r0
            int r1 = r0.getChildCount()
            if (r7 == 0) goto L27
            java.util.HashMap r2 = r6.f54372E0
            if (r2 != 0) goto L4e
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>(r1)
            r6.f54372E0 = r2
        L27:
            r2 = 0
        L28:
            if (r2 >= r1) goto L49
            android.view.View r3 = r0.getChildAt(r2)
            java.lang.ref.WeakReference<V extends android.view.View> r4 = r6.f54418w0
            java.lang.Object r4 = r4.get()
            if (r3 != r4) goto L37
            goto L46
        L37:
            if (r7 == 0) goto L46
            java.util.HashMap r4 = r6.f54372E0
            int r5 = r3.getImportantForAccessibility()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.put(r3, r5)
        L46:
            int r2 = r2 + 1
            goto L28
        L49:
            if (r7 != 0) goto L4e
            r7 = 0
            r6.f54372E0 = r7
        L4e:
            return
    }

    public final void T(boolean r3) {
            r2 = this;
            java.lang.ref.WeakReference<V extends android.view.View> r0 = r2.f54418w0
            if (r0 == 0) goto L1f
            r2.y()
            int r0 = r2.f54409n0
            r1 = 4
            if (r0 != r1) goto L1f
            java.lang.ref.WeakReference<V extends android.view.View> r0 = r2.f54418w0
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L1f
            if (r3 == 0) goto L1c
            r2.M(r1)
            return
        L1c:
            r0.requestLayout()
        L1f:
            return
    }

    @Override // p404tf.b
    public final void a(p089e.C4946b r2) {
            r1 = this;
            tf.f r1 = r1.f54368A0
            if (r1 != 0) goto L5
            goto Lb
        L5:
            e.b r0 = r1.f76255f
            r1.f76255f = r2
            if (r0 != 0) goto Lc
        Lb:
            return
        Lc:
            float r2 = r2.f56990c
            r1.b(r2)
            return
    }

    @Override // p404tf.b
    public final void b() {
            r3 = this;
            tf.f r3 = r3.f54368A0
            if (r3 != 0) goto L5
            goto Lc
        L5:
            e.b r0 = r3.f76255f
            r1 = 0
            r3.f76255f = r1
            if (r0 != 0) goto Ld
        Lc:
            return
        Ld:
            android.animation.AnimatorSet r0 = r3.a()
            int r3 = r3.f76254e
            long r1 = (long) r3
            r0.setDuration(r1)
            r0.start()
            return
    }

    @Override // p404tf.b
    public final void c(p089e.C4946b r1) {
            r0 = this;
            tf.f r0 = r0.f54368A0
            if (r0 != 0) goto L5
            return
        L5:
            r0.f76255f = r1
            return
    }

    @Override // p404tf.b
    public final void d() {
            r9 = this;
            tf.f r0 = r9.f54368A0
            if (r0 != 0) goto L5
            return
        L5:
            e.b r1 = r0.f76255f
            r2 = 0
            r0.f76255f = r2
            r2 = 4
            if (r1 == 0) goto L6d
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 34
            if (r3 >= r4) goto L14
            goto L6d
        L14:
            boolean r3 = r9.f54406k0
            int r4 = r0.f76253d
            int r5 = r0.f76252c
            float r1 = r1.f56990c
            if (r3 == 0) goto L5a
            com.google.android.material.bottomsheet.BottomSheetBehavior$a r2 = new com.google.android.material.bottomsheet.BottomSheetBehavior$a
            r2.<init>(r9)
            V extends android.view.View r9 = r0.f76251b
            int r3 = r9.getHeight()
            float r3 = (float) r3
            float r6 = r9.getScaleY()
            float r6 = r6 * r3
            android.util.Property r3 = android.view.View.TRANSLATION_Y
            r7 = 1
            float[] r7 = new float[r7]
            r8 = 0
            r7[r8] = r6
            android.animation.ObjectAnimator r9 = android.animation.ObjectAnimator.ofFloat(r9, r3, r7)
            o3.b r3 = new o3.b
            r3.<init>()
            r9.setInterpolator(r3)
            int r1 = Xe.b.c(r1, r5, r4)
            long r3 = (long) r1
            r9.setDuration(r3)
            tf.e r1 = new tf.e
            r1.<init>(r0)
            r9.addListener(r1)
            r9.addListener(r2)
            r9.start()
            return
        L5a:
            android.animation.AnimatorSet r0 = r0.a()
            int r1 = Xe.b.c(r1, r5, r4)
            long r3 = (long) r1
            r0.setDuration(r3)
            r0.start()
            r9.M(r2)
            return
        L6d:
            boolean r0 = r9.f54406k0
            if (r0 == 0) goto L72
            r2 = 5
        L72:
            r9.M(r2)
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void h(androidx.coordinatorlayout.widget.CoordinatorLayout.f r1) {
            r0 = this;
            r1 = 0
            r0.f54418w0 = r1
            r0.f54410o0 = r1
            r0.f54368A0 = r1
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void k() {
            r1 = this;
            r0 = 0
            r1.f54418w0 = r0
            r1.f54410o0 = r0
            r1.f54368A0 = r0
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(androidx.coordinatorlayout.widget.CoordinatorLayout r10, V r11, android.view.MotionEvent r12) {
            r9 = this;
            boolean r0 = r11.isShown()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Ldc
            boolean r0 = r9.f54408m0
            if (r0 != 0) goto Le
            goto Ldc
        Le:
            int r0 = r12.getActionMasked()
            r3 = 0
            r4 = -1
            if (r0 != 0) goto L23
            r9.f54369B0 = r4
            r9.f54370C0 = r4
            android.view.VelocityTracker r5 = r9.f54423z0
            if (r5 == 0) goto L23
            r5.recycle()
            r9.f54423z0 = r3
        L23:
            android.view.VelocityTracker r5 = r9.f54423z0
            if (r5 != 0) goto L2d
            android.view.VelocityTracker r5 = android.view.VelocityTracker.obtain()
            r9.f54423z0 = r5
        L2d:
            android.view.VelocityTracker r5 = r9.f54423z0
            r5.addMovement(r12)
            r5 = 2
            if (r0 == 0) goto L46
            if (r0 == r2) goto L3b
            r11 = 3
            if (r0 == r11) goto L3b
            goto L89
        L3b:
            r9.f54371D0 = r1
            r9.f54369B0 = r4
            boolean r11 = r9.f54411p0
            if (r11 == 0) goto L89
            r9.f54411p0 = r1
            return r1
        L46:
            float r6 = r12.getX()
            int r6 = (int) r6
            float r7 = r12.getY()
            int r7 = (int) r7
            r9.f54370C0 = r7
            int r7 = r9.f54409n0
            if (r7 == r5) goto L78
            java.lang.ref.WeakReference<android.view.View> r7 = r9.f54420x0
            if (r7 == 0) goto L61
            java.lang.Object r7 = r7.get()
            android.view.View r7 = (android.view.View) r7
            goto L62
        L61:
            r7 = r3
        L62:
            if (r7 == 0) goto L78
            int r8 = r9.f54370C0
            boolean r7 = r10.l(r7, r6, r8)
            if (r7 == 0) goto L78
            int r7 = r12.getActionIndex()
            int r7 = r12.getPointerId(r7)
            r9.f54369B0 = r7
            r9.f54371D0 = r2
        L78:
            int r7 = r9.f54369B0
            if (r7 != r4) goto L86
            int r7 = r9.f54370C0
            boolean r11 = r10.l(r11, r6, r7)
            if (r11 != 0) goto L86
            r11 = r2
            goto L87
        L86:
            r11 = r1
        L87:
            r9.f54411p0 = r11
        L89:
            boolean r11 = r9.f54411p0
            if (r11 != 0) goto L98
            H2.d r11 = r9.f54410o0
            if (r11 == 0) goto L98
            boolean r11 = r11.q(r12)
            if (r11 == 0) goto L98
            goto Lda
        L98:
            java.lang.ref.WeakReference<android.view.View> r11 = r9.f54420x0
            if (r11 == 0) goto La3
            java.lang.Object r11 = r11.get()
            r3 = r11
            android.view.View r3 = (android.view.View) r3
        La3:
            if (r0 != r5) goto Ldb
            if (r3 == 0) goto Ldb
            boolean r11 = r9.f54411p0
            if (r11 != 0) goto Ldb
            int r11 = r9.f54409n0
            if (r11 == r2) goto Ldb
            float r11 = r12.getX()
            int r11 = (int) r11
            float r0 = r12.getY()
            int r0 = (int) r0
            boolean r10 = r10.l(r3, r11, r0)
            if (r10 != 0) goto Ldb
            H2.d r10 = r9.f54410o0
            if (r10 == 0) goto Ldb
            int r10 = r9.f54370C0
            if (r10 == r4) goto Ldb
            float r10 = (float) r10
            float r11 = r12.getY()
            float r10 = r10 - r11
            float r10 = java.lang.Math.abs(r10)
            H2.d r9 = r9.f54410o0
            int r9 = r9.f6032b
            float r9 = (float) r9
            int r9 = (r10 > r9 ? 1 : (r10 == r9 ? 0 : -1))
            if (r9 <= 0) goto Ldb
        Lda:
            return r2
        Ldb:
            return r1
        Ldc:
            r9.f54411p0 = r2
            return r1
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(androidx.coordinatorlayout.widget.CoordinatorLayout r7, V r8, int r9) {
            r6 = this;
            int r0 = r6.f54419x
            Bf.g r1 = r6.f54403j
            r2 = 1
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            boolean r3 = r7.getFitsSystemWindows()
            if (r3 == 0) goto L16
            boolean r3 = r8.getFitsSystemWindows()
            if (r3 != 0) goto L16
            r8.setFitsSystemWindows(r2)
        L16:
            java.lang.ref.WeakReference<V extends android.view.View> r3 = r6.f54418w0
            r4 = 0
            if (r3 != 0) goto L94
            android.content.res.Resources r3 = r7.getResources()
            r5 = 2131165432(0x7f0700f8, float:1.794508E38)
            int r3 = r3.getDimensionPixelSize(r5)
            r6.f54398g = r3
            boolean r3 = r6.f54375H
            if (r3 != 0) goto L32
            boolean r3 = r6.f54396f
            if (r3 != 0) goto L32
            r3 = r2
            goto L33
        L32:
            r3 = r4
        L33:
            boolean r5 = r6.f54376L
            if (r5 != 0) goto L4e
            boolean r5 = r6.f54377M
            if (r5 != 0) goto L4e
            boolean r5 = r6.f54378Q
            if (r5 != 0) goto L4e
            boolean r5 = r6.f54380U
            if (r5 != 0) goto L4e
            boolean r5 = r6.f54381V
            if (r5 != 0) goto L4e
            boolean r5 = r6.f54382W
            if (r5 != 0) goto L4e
            if (r3 != 0) goto L4e
            goto L56
        L4e:
            df.c r5 = new df.c
            r5.<init>(r6, r3)
            p365rf.A.b(r8, r5)
        L56:
            df.h r3 = new df.h
            r3.<init>(r8)
            p468x2.E.m(r8, r3)
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r8)
            r6.f54418w0 = r3
            tf.f r3 = new tf.f
            r3.<init>(r8)
            r6.f54368A0 = r3
            if (r1 == 0) goto L81
            r8.setBackground(r1)
            float r3 = r6.f54404j0
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 != 0) goto L7d
            float r3 = x2.E.d.d(r8)
        L7d:
            r1.l(r3)
            goto L88
        L81:
            android.content.res.ColorStateList r1 = r6.f54405k
            if (r1 == 0) goto L88
            x2.E.d.i(r8, r1)
        L88:
            r6.Q()
            int r1 = r8.getImportantForAccessibility()
            if (r1 != 0) goto L94
            r8.setImportantForAccessibility(r2)
        L94:
            H2.d r1 = r6.f54410o0
            if (r1 != 0) goto La5
            H2.d r1 = new H2.d
            android.content.Context r3 = r7.getContext()
            com.google.android.material.bottomsheet.BottomSheetBehavior$b r5 = r6.f54374G0
            r1.<init>(r3, r7, r5)
            r6.f54410o0 = r1
        La5:
            int r1 = r8.getTop()
            r7.q(r8, r9)
            int r9 = r7.getWidth()
            r6.f54416u0 = r9
            int r7 = r7.getHeight()
            r6.f54417v0 = r7
            int r7 = r8.getHeight()
            r6.f54415t0 = r7
            int r9 = r6.f54417v0
            int r7 = r9 - r7
            int r3 = r6.f54384Y
            if (r7 >= r3) goto Ldf
            boolean r7 = r6.f54379T
            r5 = -1
            if (r7 == 0) goto Ld5
            if (r0 != r5) goto Lce
            goto Ld2
        Lce:
            int r9 = java.lang.Math.min(r9, r0)
        Ld2:
            r6.f54415t0 = r9
            goto Ldf
        Ld5:
            int r9 = r9 - r3
            if (r0 != r5) goto Ld9
            goto Ldd
        Ld9:
            int r9 = java.lang.Math.min(r9, r0)
        Ldd:
            r6.f54415t0 = r9
        Ldf:
            int r7 = r6.f54417v0
            int r9 = r6.f54415t0
            int r7 = r7 - r9
            int r7 = java.lang.Math.max(r4, r7)
            r6.f54397f0 = r7
            int r7 = r6.f54417v0
            float r7 = (float) r7
            r9 = 1065353216(0x3f800000, float:1.0)
            float r0 = r6.f54401h0
            float r9 = r9 - r0
            float r9 = r9 * r7
            int r7 = (int) r9
            r6.f54399g0 = r7
            r6.y()
            int r7 = r6.f54409n0
            r9 = 3
            if (r7 != r9) goto L106
            int r7 = r6.F()
            r8.offsetTopAndBottom(r7)
            goto L132
        L106:
            r9 = 6
            if (r7 != r9) goto L10f
            int r7 = r6.f54399g0
            r8.offsetTopAndBottom(r7)
            goto L132
        L10f:
            boolean r9 = r6.f54406k0
            if (r9 == 0) goto L11c
            r9 = 5
            if (r7 != r9) goto L11c
            int r7 = r6.f54417v0
            r8.offsetTopAndBottom(r7)
            goto L132
        L11c:
            r9 = 4
            if (r7 != r9) goto L125
            int r7 = r6.f54402i0
            r8.offsetTopAndBottom(r7)
            goto L132
        L125:
            if (r7 == r2) goto L12a
            r9 = 2
            if (r7 != r9) goto L132
        L12a:
            int r7 = r8.getTop()
            int r1 = r1 - r7
            r8.offsetTopAndBottom(r1)
        L132:
            int r7 = r6.f54409n0
            r6.R(r7, r4)
            java.lang.ref.WeakReference r7 = new java.lang.ref.WeakReference
            android.view.View r9 = C(r8)
            r7.<init>(r9)
            r6.f54420x0 = r7
        L142:
            java.util.ArrayList<com.google.android.material.bottomsheet.BottomSheetBehavior$c> r7 = r6.f54422y0
            int r9 = r7.size()
            if (r4 >= r9) goto L155
            java.lang.Object r7 = r7.get(r4)
            com.google.android.material.bottomsheet.BottomSheetBehavior$c r7 = (com.google.android.material.bottomsheet.BottomSheetBehavior.c) r7
            r7.a(r8)
            int r4 = r4 + r2
            goto L142
        L155:
            return r2
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean n(androidx.coordinatorlayout.widget.CoordinatorLayout r4, android.view.View r5, int r6, int r7, int r8) {
            r3 = this;
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r1 = r4.getPaddingLeft()
            int r2 = r4.getPaddingRight()
            int r2 = r2 + r1
            int r1 = r0.leftMargin
            int r2 = r2 + r1
            int r1 = r0.rightMargin
            int r2 = r2 + r1
            int r2 = r2 + r7
            int r7 = r3.l
            int r1 = r0.width
            int r6 = E(r6, r2, r7, r1)
            int r7 = r4.getPaddingTop()
            int r4 = r4.getPaddingBottom()
            int r4 = r4 + r7
            int r7 = r0.topMargin
            int r4 = r4 + r7
            int r7 = r0.bottomMargin
            int r4 = r4 + r7
            int r3 = r3.f54419x
            int r7 = r0.height
            int r3 = E(r8, r4, r3, r7)
            r5.measure(r6, r3)
            r3 = 1
            return r3
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean o(android.view.View r2) {
            r1 = this;
            java.lang.ref.WeakReference<android.view.View> r0 = r1.f54420x0
            if (r0 == 0) goto L12
            java.lang.Object r0 = r0.get()
            if (r2 != r0) goto L12
            int r1 = r1.f54409n0
            r2 = 3
            if (r1 != r2) goto L10
            goto L12
        L10:
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void p(androidx.coordinatorlayout.widget.CoordinatorLayout r3, V r4, android.view.View r5, int r6, int r7, int[] r8, int r9) {
            r2 = this;
            boolean r3 = r2.f54408m0
            r6 = 1
            if (r9 != r6) goto L6
            goto L66
        L6:
            java.lang.ref.WeakReference<android.view.View> r9 = r2.f54420x0
            if (r9 == 0) goto L11
            java.lang.Object r9 = r9.get()
            android.view.View r9 = (android.view.View) r9
            goto L12
        L11:
            r9 = 0
        L12:
            if (r5 == r9) goto L15
            goto L66
        L15:
            int r9 = r4.getTop()
            int r0 = r9 - r7
            if (r7 <= 0) goto L44
            int r5 = r2.F()
            if (r0 >= r5) goto L35
            int r3 = r2.F()
            int r9 = r9 - r3
            r8[r6] = r9
            int r3 = -r9
            java.util.WeakHashMap<android.view.View, x2.Q> r5 = p468x2.E.f82782a
            r4.offsetTopAndBottom(r3)
            r3 = 3
            r2.N(r3)
            goto L72
        L35:
            if (r3 != 0) goto L38
            goto L66
        L38:
            r8[r6] = r7
            int r3 = -r7
            java.util.WeakHashMap<android.view.View, x2.Q> r5 = p468x2.E.f82782a
            r4.offsetTopAndBottom(r3)
            r2.N(r6)
            goto L72
        L44:
            if (r7 >= 0) goto L72
            r1 = -1
            boolean r5 = r5.canScrollVertically(r1)
            if (r5 != 0) goto L72
            int r5 = r2.f54402i0
            if (r0 <= r5) goto L64
            boolean r0 = r2.f54406k0
            if (r0 == 0) goto L56
            goto L64
        L56:
            int r9 = r9 - r5
            r8[r6] = r9
            int r3 = -r9
            java.util.WeakHashMap<android.view.View, x2.Q> r5 = p468x2.E.f82782a
            r4.offsetTopAndBottom(r3)
            r3 = 4
            r2.N(r3)
            goto L72
        L64:
            if (r3 != 0) goto L67
        L66:
            return
        L67:
            r8[r6] = r7
            int r3 = -r7
            java.util.WeakHashMap<android.view.View, x2.Q> r5 = p468x2.E.f82782a
            r4.offsetTopAndBottom(r3)
            r2.N(r6)
        L72:
            int r3 = r4.getTop()
            r2.B(r3)
            r2.f54412q0 = r7
            r2.f54413r0 = r6
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void q(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, int r3, int r4, int r5, int[] r6) {
            r0 = this;
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void s(androidx.coordinatorlayout.widget.CoordinatorLayout r5, V r6, android.os.Parcelable r7) {
            r4 = this;
            com.google.android.material.bottomsheet.BottomSheetBehavior$d r7 = (com.google.android.material.bottomsheet.BottomSheetBehavior.d) r7
            android.os.Parcelable r5 = r7.f4542a
            int r5 = r4.f54386a
            r6 = 1
            r0 = 2
            r1 = 4
            if (r5 != 0) goto Lc
            goto L36
        Lc:
            r2 = -1
            if (r5 == r2) goto L13
            r3 = r5 & 1
            if (r3 != r6) goto L17
        L13:
            int r3 = r7.f54427d
            r4.f54394e = r3
        L17:
            if (r5 == r2) goto L1d
            r3 = r5 & 2
            if (r3 != r0) goto L21
        L1d:
            boolean r3 = r7.f54428e
            r4.f54388b = r3
        L21:
            if (r5 == r2) goto L27
            r3 = r5 & 4
            if (r3 != r1) goto L2b
        L27:
            boolean r3 = r7.f54429f
            r4.f54406k0 = r3
        L2b:
            if (r5 == r2) goto L32
            r2 = 8
            r5 = r5 & r2
            if (r5 != r2) goto L36
        L32:
            boolean r5 = r7.f54430g
            r4.f54407l0 = r5
        L36:
            int r5 = r7.f54426c
            if (r5 == r6) goto L40
            if (r5 != r0) goto L3d
            goto L40
        L3d:
            r4.f54409n0 = r5
            return
        L40:
            r4.f54409n0 = r1
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public android.os.Parcelable t(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2) {
            r0 = this;
            com.google.android.material.bottomsheet.BottomSheetBehavior$d r1 = new com.google.android.material.bottomsheet.BottomSheetBehavior$d
            android.view.AbsSavedState r2 = android.view.View.BaseSavedState.EMPTY_STATE
            r1.<init>(r0)
            return r1
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean u(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2, android.view.View r3, android.view.View r4, int r5, int r6) {
            r0 = this;
            r1 = 0
            r0.f54412q0 = r1
            r0.f54413r0 = r1
            r0 = r5 & 2
            if (r0 == 0) goto Lb
            r0 = 1
            return r0
        Lb:
            return r1
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void v(androidx.coordinatorlayout.widget.CoordinatorLayout r3, V r4, android.view.View r5, int r6) {
            r2 = this;
            int r3 = r4.getTop()
            int r6 = r2.F()
            r0 = 3
            if (r3 != r6) goto Lf
            r2.N(r0)
            return
        Lf:
            java.lang.ref.WeakReference<android.view.View> r3 = r2.f54420x0
            if (r3 == 0) goto Lb5
            java.lang.Object r3 = r3.get()
            if (r5 != r3) goto Lb5
            boolean r3 = r2.f54413r0
            if (r3 != 0) goto L1f
            goto Lb5
        L1f:
            int r3 = r2.f54412q0
            r5 = 6
            if (r3 <= 0) goto L34
            boolean r3 = r2.f54388b
            if (r3 == 0) goto L2a
            goto Laf
        L2a:
            int r3 = r4.getTop()
            int r6 = r2.f54399g0
            if (r3 <= r6) goto Laf
            goto Lae
        L34:
            boolean r3 = r2.f54406k0
            if (r3 == 0) goto L55
            android.view.VelocityTracker r3 = r2.f54423z0
            if (r3 != 0) goto L3e
            r3 = 0
            goto L4d
        L3e:
            r6 = 1000(0x3e8, float:1.401E-42)
            float r1 = r2.f54390c
            r3.computeCurrentVelocity(r6, r1)
            android.view.VelocityTracker r3 = r2.f54423z0
            int r6 = r2.f54369B0
            float r3 = r3.getYVelocity(r6)
        L4d:
            boolean r3 = r2.O(r4, r3)
            if (r3 == 0) goto L55
            r0 = 5
            goto Laf
        L55:
            int r3 = r2.f54412q0
            r6 = 4
            if (r3 != 0) goto L93
            int r3 = r4.getTop()
            boolean r1 = r2.f54388b
            if (r1 == 0) goto L74
            int r5 = r2.f54397f0
            int r5 = r3 - r5
            int r5 = java.lang.Math.abs(r5)
            int r1 = r2.f54402i0
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r5 >= r3) goto L97
            goto Laf
        L74:
            int r1 = r2.f54399g0
            if (r3 >= r1) goto L83
            int r6 = r2.f54402i0
            int r6 = r3 - r6
            int r6 = java.lang.Math.abs(r6)
            if (r3 >= r6) goto Lae
            goto Laf
        L83:
            int r0 = r3 - r1
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f54402i0
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L97
            goto Lae
        L93:
            boolean r3 = r2.f54388b
            if (r3 == 0) goto L99
        L97:
            r0 = r6
            goto Laf
        L99:
            int r3 = r4.getTop()
            int r0 = r2.f54399g0
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f54402i0
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L97
        Lae:
            r0 = r5
        Laf:
            r3 = 0
            r2.P(r4, r0, r3)
            r2.f54413r0 = r3
        Lb5:
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean w(androidx.coordinatorlayout.widget.CoordinatorLayout r5, V r6, android.view.MotionEvent r7) {
            r4 = this;
            boolean r5 = r6.isShown()
            if (r5 != 0) goto L8
            r4 = 0
            return r4
        L8:
            int r5 = r7.getActionMasked()
            int r0 = r4.f54409n0
            r1 = 1
            if (r0 != r1) goto L14
            if (r5 != 0) goto L14
            return r1
        L14:
            H2.d r2 = r4.f54410o0
            if (r2 == 0) goto L21
            boolean r3 = r4.f54408m0
            if (r3 != 0) goto L1e
            if (r0 != r1) goto L21
        L1e:
            r2.j(r7)
        L21:
            if (r5 != 0) goto L32
            r0 = -1
            r4.f54369B0 = r0
            r4.f54370C0 = r0
            android.view.VelocityTracker r0 = r4.f54423z0
            if (r0 == 0) goto L32
            r0.recycle()
            r0 = 0
            r4.f54423z0 = r0
        L32:
            android.view.VelocityTracker r0 = r4.f54423z0
            if (r0 != 0) goto L3c
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r4.f54423z0 = r0
        L3c:
            android.view.VelocityTracker r0 = r4.f54423z0
            r0.addMovement(r7)
            H2.d r0 = r4.f54410o0
            if (r0 == 0) goto L74
            boolean r0 = r4.f54408m0
            if (r0 != 0) goto L4d
            int r0 = r4.f54409n0
            if (r0 != r1) goto L74
        L4d:
            r0 = 2
            if (r5 != r0) goto L74
            boolean r5 = r4.f54411p0
            if (r5 != 0) goto L74
            int r5 = r4.f54370C0
            float r5 = (float) r5
            float r0 = r7.getY()
            float r5 = r5 - r0
            float r5 = java.lang.Math.abs(r5)
            H2.d r0 = r4.f54410o0
            int r2 = r0.f6032b
            float r2 = (float) r2
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 <= 0) goto L74
            int r5 = r7.getActionIndex()
            int r5 = r7.getPointerId(r5)
            r0.b(r6, r5)
        L74:
            boolean r4 = r4.f54411p0
            r4 = r4 ^ r1
            return r4
    }

    public final void x(com.google.android.material.bottomsheet.BottomSheetBehavior.c r2) {
            r1 = this;
            java.util.ArrayList<com.google.android.material.bottomsheet.BottomSheetBehavior$c> r1 = r1.f54422y0
            boolean r0 = r1.contains(r2)
            if (r0 != 0) goto Lb
            r1.add(r2)
        Lb:
            return
    }

    public final void y() {
            r2 = this;
            int r0 = r2.A()
            boolean r1 = r2.f54388b
            if (r1 == 0) goto L14
            int r1 = r2.f54417v0
            int r1 = r1 - r0
            int r0 = r2.f54397f0
            int r0 = java.lang.Math.max(r1, r0)
            r2.f54402i0 = r0
            return
        L14:
            int r1 = r2.f54417v0
            int r1 = r1 - r0
            r2.f54402i0 = r1
            return
    }

    public final float z() {
            r5 = this;
            Bf.g r0 = r5.f54403j
            r1 = 0
            if (r0 == 0) goto L6f
            java.lang.ref.WeakReference<V extends android.view.View> r0 = r5.f54418w0
            if (r0 == 0) goto L6f
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto L6f
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r0 < r2) goto L6f
            java.lang.ref.WeakReference<V extends android.view.View> r0 = r5.f54418w0
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            boolean r2 = r5.H()
            if (r2 == 0) goto L6f
            android.view.WindowInsets r0 = r0.getRootWindowInsets()
            if (r0 == 0) goto L6f
            Bf.g r2 = r5.f54403j
            float r2 = r2.i()
            android.view.RoundedCorner r3 = J3.C1345j0.d(r0)
            if (r3 == 0) goto L44
            int r3 = A1.j.b(r3)
            float r3 = (float) r3
            int r4 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r4 <= 0) goto L44
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L44
            float r3 = r3 / r2
            goto L45
        L44:
            r3 = r1
        L45:
            Bf.g r5 = r5.f54403j
            Bf.g$b r2 = r5.f1316a
            Bf.j r2 = r2.f1329a
            Bf.c r2 = r2.f1353f
            android.graphics.RectF r5 = r5.g()
            float r5 = r2.a(r5)
            android.view.RoundedCorner r0 = A1.i.c(r0)
            if (r0 == 0) goto L6a
            int r0 = A1.j.b(r0)
            float r0 = (float) r0
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 <= 0) goto L6a
            int r2 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r2 <= 0) goto L6a
            float r1 = r0 / r5
        L6a:
            float r5 = java.lang.Math.max(r3, r1)
            return r5
        L6f:
            return r1
    }
}
