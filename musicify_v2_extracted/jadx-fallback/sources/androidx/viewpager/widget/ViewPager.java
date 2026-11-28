package androidx.viewpager.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ViewPager extends android.view.ViewGroup {

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final int[] f33888B0 = null;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final androidx.viewpager.widget.ViewPager.a f33889C0 = null;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final androidx.viewpager.widget.ViewPager.b f33890D0 = null;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f33891A0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public android.graphics.drawable.Drawable f33892H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f33893L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f33894M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f33895Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f33896T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f33897U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f33898V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f33899W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33900a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f33901a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList<androidx.viewpager.widget.ViewPager.f> f33902b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f33903b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.viewpager.widget.ViewPager.f f33904c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f33905c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.graphics.Rect f33906d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f33907d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p491y5.a f33908e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f33909e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33910f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f33911f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33912g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f33913g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.os.Parcelable f33914h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f33915h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f33916i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.ClassLoader f33917j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public float f33918j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.widget.Scroller f33919k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public float f33920k0;
    public boolean l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f33921l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public android.view.VelocityTracker f33922m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f33923n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f33924o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f33925p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f33926q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public android.widget.EdgeEffect f33927r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public android.widget.EdgeEffect f33928s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f33929t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f33930u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f33931v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public java.util.ArrayList f33932w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public androidx.viewpager.widget.ViewPager.k f33933x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public androidx.viewpager.widget.ViewPager.j f33934x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f33935y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public java.util.ArrayList f33936y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final androidx.viewpager.widget.ViewPager.c f33937z0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements java.util.Comparator<androidx.viewpager.widget.ViewPager.f> {
        @Override // java.util.Comparator
        public final int compare(androidx.viewpager.widget.ViewPager.f r1, androidx.viewpager.widget.ViewPager.f r2) {
                r0 = this;
                androidx.viewpager.widget.ViewPager$f r1 = (androidx.viewpager.widget.ViewPager.f) r1
                androidx.viewpager.widget.ViewPager$f r2 = (androidx.viewpager.widget.ViewPager.f) r2
                int r0 = r1.f33942b
                int r1 = r2.f33942b
                int r0 = r0 - r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements android.view.animation.Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float r2) {
                r1 = this;
                r1 = 1065353216(0x3f800000, float:1.0)
                float r2 = r2 - r1
                float r0 = r2 * r2
                float r0 = r0 * r2
                float r0 = r0 * r2
                float r0 = r0 * r2
                float r0 = r0 + r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.viewpager.widget.ViewPager f33938a;

        public c(androidx.viewpager.widget.ViewPager r1) {
                r0 = this;
                r0.<init>()
                r0.f33938a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                r0 = 0
                androidx.viewpager.widget.ViewPager r1 = r1.f33938a
                r1.setScrollState(r0)
                r1.r()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements p468x2.InterfaceC6773q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.Rect f33939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.viewpager.widget.ViewPager f33940b;

        public d(androidx.viewpager.widget.ViewPager r1) {
                r0 = this;
                r0.<init>()
                r0.f33940b = r1
                android.graphics.Rect r1 = new android.graphics.Rect
                r1.<init>()
                r0.f33939a = r1
                return
        }

        @Override // p468x2.InterfaceC6773q
        public final p468x2.V f(android.view.View r6, p468x2.V r7) {
                r5 = this;
                x2.V r6 = p468x2.E.g(r6, r7)
                x2.V$k r7 = r6.f82818a
                boolean r7 = r7.o()
                if (r7 == 0) goto Ld
                return r6
            Ld:
                int r7 = r6.b()
                android.graphics.Rect r0 = r5.f33939a
                r0.left = r7
                int r7 = r6.d()
                r0.top = r7
                int r7 = r6.c()
                r0.right = r7
                int r7 = r6.a()
                r0.bottom = r7
                androidx.viewpager.widget.ViewPager r5 = r5.f33940b
                int r7 = r5.getChildCount()
                r1 = 0
            L2e:
                if (r1 >= r7) goto L6b
                android.view.View r2 = r5.getChildAt(r1)
                x2.V r2 = p468x2.E.c(r2, r6)
                int r3 = r2.b()
                int r4 = r0.left
                int r3 = java.lang.Math.min(r3, r4)
                r0.left = r3
                int r3 = r2.d()
                int r4 = r0.top
                int r3 = java.lang.Math.min(r3, r4)
                r0.top = r3
                int r3 = r2.c()
                int r4 = r0.right
                int r3 = java.lang.Math.min(r3, r4)
                r0.right = r3
                int r2 = r2.a()
                int r3 = r0.bottom
                int r2 = java.lang.Math.min(r2, r3)
                r0.bottom = r2
                int r1 = r1 + 1
                goto L2e
            L6b:
                int r5 = r0.left
                int r7 = r0.top
                int r1 = r0.right
                int r0 = r0.bottom
                x2.V r5 = r6.f(r5, r7, r1, r0)
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE})
    @java.lang.annotation.Inherited
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    public @interface e {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f33941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33942b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f33943c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f33944d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f33945e;

        public f() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends android.view.ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f33948c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f33949d;

        public g() {
                r1 = this;
                r0 = -1
                r1.<init>(r0, r0)
                r0 = 0
                r1.f33948c = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h extends p468x2.C6757a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.viewpager.widget.ViewPager f33950d;

        public h(androidx.viewpager.widget.ViewPager r1) {
                r0 = this;
                r0.f33950d = r1
                r0.<init>()
                return
        }

        @Override // p468x2.C6757a
        public final void c(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
                r1 = this;
                super.c(r2, r3)
                java.lang.Class<androidx.viewpager.widget.ViewPager> r2 = androidx.viewpager.widget.ViewPager.class
                java.lang.String r2 = r2.getName()
                r3.setClassName(r2)
                androidx.viewpager.widget.ViewPager r1 = r1.f33950d
                y5.a r2 = r1.f33908e
                if (r2 == 0) goto L1a
                int r2 = r2.c()
                r0 = 1
                if (r2 <= r0) goto L1a
                goto L1b
            L1a:
                r0 = 0
            L1b:
                r3.setScrollable(r0)
                int r2 = r3.getEventType()
                r0 = 4096(0x1000, float:5.74E-42)
                if (r2 != r0) goto L3b
                y5.a r2 = r1.f33908e
                if (r2 == 0) goto L3b
                int r2 = r2.c()
                r3.setItemCount(r2)
                int r2 = r1.f33910f
                r3.setFromIndex(r2)
                int r1 = r1.f33910f
                r3.setToIndex(r1)
            L3b:
                return
        }

        @Override // p468x2.C6757a
        public final void d(android.view.View r3, p488y2.j r4) {
                r2 = this;
                android.view.View$AccessibilityDelegate r0 = r2.f82839a
                android.view.accessibility.AccessibilityNodeInfo r1 = r4.f84798a
                r0.onInitializeAccessibilityNodeInfo(r3, r1)
                java.lang.Class<androidx.viewpager.widget.ViewPager> r3 = androidx.viewpager.widget.ViewPager.class
                java.lang.String r3 = r3.getName()
                r4.h(r3)
                androidx.viewpager.widget.ViewPager r2 = r2.f33950d
                y5.a r3 = r2.f33908e
                r0 = 1
                if (r3 == 0) goto L1f
                int r3 = r3.c()
                if (r3 <= r0) goto L1f
                r3 = r0
                goto L20
            L1f:
                r3 = 0
            L20:
                r4.k(r3)
                boolean r3 = r2.canScrollHorizontally(r0)
                if (r3 == 0) goto L2e
                r3 = 4096(0x1000, float:5.74E-42)
                r4.a(r3)
            L2e:
                r3 = -1
                boolean r2 = r2.canScrollHorizontally(r3)
                if (r2 == 0) goto L3a
                r2 = 8192(0x2000, float:1.148E-41)
                r4.a(r2)
            L3a:
                return
        }

        @Override // p468x2.C6757a
        public final boolean g(android.view.View r2, int r3, android.os.Bundle r4) {
                r1 = this;
                boolean r2 = super.g(r2, r3, r4)
                r4 = 1
                if (r2 == 0) goto L8
                return r4
            L8:
                r2 = 4096(0x1000, float:5.74E-42)
                r0 = 0
                androidx.viewpager.widget.ViewPager r1 = r1.f33950d
                if (r3 == r2) goto L23
                r2 = 8192(0x2000, float:1.148E-41)
                if (r3 == r2) goto L14
                return r0
            L14:
                r2 = -1
                boolean r2 = r1.canScrollHorizontally(r2)
                if (r2 == 0) goto L22
                int r2 = r1.f33910f
                int r2 = r2 - r4
                r1.setCurrentItem(r2)
                return r4
            L22:
                return r0
            L23:
                boolean r2 = r1.canScrollHorizontally(r4)
                if (r2 == 0) goto L30
                int r2 = r1.f33910f
                int r2 = r2 + r4
                r1.setCurrentItem(r2)
                return r4
            L30:
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface i {
        void a(androidx.viewpager.widget.ViewPager r1, p491y5.a r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface j {
        void a(float r1, int r2, int r3);

        void b(int r1);

        void c(int r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public class k extends android.database.DataSetObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.viewpager.widget.ViewPager f33951a;

        public k(androidx.viewpager.widget.ViewPager r1) {
                r0 = this;
                r0.f33951a = r1
                r0.<init>()
                return
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
                r0 = this;
                androidx.viewpager.widget.ViewPager r0 = r0.f33951a
                r0.f()
                return
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
                r0 = this;
                androidx.viewpager.widget.ViewPager r0 = r0.f33951a
                r0.f()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class l extends G2.a {
        public static final android.os.Parcelable.Creator<androidx.viewpager.widget.ViewPager.l> CREATOR = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33952c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public android.os.Parcelable f33953d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.ClassLoader f33954e;

        /* JADX INFO: compiled from: MusicApp */
        public static class a implements android.os.Parcelable.ClassLoaderCreator<androidx.viewpager.widget.ViewPager.l> {
            @Override // android.os.Parcelable.Creator
            public final java.lang.Object createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    androidx.viewpager.widget.ViewPager$l r1 = new androidx.viewpager.widget.ViewPager$l
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final androidx.viewpager.widget.ViewPager.l createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                    r0 = this;
                    androidx.viewpager.widget.ViewPager$l r0 = new androidx.viewpager.widget.ViewPager$l
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final java.lang.Object[] newArray(int r1) {
                    r0 = this;
                    androidx.viewpager.widget.ViewPager$l[] r0 = new androidx.viewpager.widget.ViewPager.l[r1]
                    return r0
            }
        }

        static {
                androidx.viewpager.widget.ViewPager$l$a r0 = new androidx.viewpager.widget.ViewPager$l$a
                r0.<init>()
                androidx.viewpager.widget.ViewPager.l.CREATOR = r0
                return
        }

        public l(android.os.Parcel r2, java.lang.ClassLoader r3) {
                r1 = this;
                r1.<init>(r2, r3)
                if (r3 != 0) goto Lb
                java.lang.Class<androidx.viewpager.widget.ViewPager$l> r3 = androidx.viewpager.widget.ViewPager.l.class
                java.lang.ClassLoader r3 = r3.getClassLoader()
            Lb:
                int r0 = r2.readInt()
                r1.f33952c = r0
                android.os.Parcelable r2 = r2.readParcelable(r3)
                r1.f33953d = r2
                r1.f33954e = r3
                return
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "FragmentPager.SavedState{"
                r0.<init>(r1)
                int r1 = java.lang.System.identityHashCode(r2)
                java.lang.String r1 = java.lang.Integer.toHexString(r1)
                r0.append(r1)
                java.lang.String r1 = " position="
                r0.append(r1)
                int r2 = r2.f33952c
                java.lang.String r1 = "}"
                java.lang.String r2 = G8.m.b(r2, r1, r0)
                return r2
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r2, int r3) {
                r1 = this;
                super.writeToParcel(r2, r3)
                int r0 = r1.f33952c
                r2.writeInt(r0)
                android.os.Parcelable r1 = r1.f33953d
                r2.writeParcelable(r1, r3)
                return
        }
    }

    static {
            r0 = 16842931(0x10100b3, float:2.369406E-38)
            int[] r0 = new int[]{r0}
            androidx.viewpager.widget.ViewPager.f33888B0 = r0
            androidx.viewpager.widget.ViewPager$a r0 = new androidx.viewpager.widget.ViewPager$a
            r0.<init>()
            androidx.viewpager.widget.ViewPager.f33889C0 = r0
            androidx.viewpager.widget.ViewPager$b r0 = new androidx.viewpager.widget.ViewPager$b
            r0.<init>()
            androidx.viewpager.widget.ViewPager.f33890D0 = r0
            return
    }

    public ViewPager(android.content.Context r2) {
            r1 = this;
            r1.<init>(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f33902b = r2
            androidx.viewpager.widget.ViewPager$f r2 = new androidx.viewpager.widget.ViewPager$f
            r2.<init>()
            r1.f33904c = r2
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            r1.f33906d = r2
            r2 = -1
            r1.f33912g = r2
            r0 = 0
            r1.f33914h = r0
            r1.f33917j = r0
            r0 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r1.f33895Q = r0
            r0 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r1.f33896T = r0
            r0 = 1
            r1.f33903b0 = r0
            r1.f33921l0 = r2
            r1.f33929t0 = r0
            androidx.viewpager.widget.ViewPager$c r2 = new androidx.viewpager.widget.ViewPager$c
            r2.<init>(r1)
            r1.f33937z0 = r2
            r2 = 0
            r1.f33891A0 = r2
            r1.l()
            return
    }

    public ViewPager(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f33902b = r1
            androidx.viewpager.widget.ViewPager$f r1 = new androidx.viewpager.widget.ViewPager$f
            r1.<init>()
            r0.f33904c = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f33906d = r1
            r1 = -1
            r0.f33912g = r1
            r2 = 0
            r0.f33914h = r2
            r0.f33917j = r2
            r2 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r0.f33895Q = r2
            r2 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r0.f33896T = r2
            r2 = 1
            r0.f33903b0 = r2
            r0.f33921l0 = r1
            r0.f33929t0 = r2
            androidx.viewpager.widget.ViewPager$c r1 = new androidx.viewpager.widget.ViewPager$c
            r1.<init>(r0)
            r0.f33937z0 = r1
            r1 = 0
            r0.f33891A0 = r1
            r0.l()
            return
    }

    public static boolean d(int r9, int r10, int r11, android.view.View r12, boolean r13) {
            boolean r0 = r12 instanceof android.view.ViewGroup
            r1 = 1
            if (r0 == 0) goto L4b
            r0 = r12
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r2 = r12.getScrollX()
            int r3 = r12.getScrollY()
            int r4 = r0.getChildCount()
            int r4 = r4 - r1
        L15:
            if (r4 < 0) goto L4b
            android.view.View r5 = r0.getChildAt(r4)
            int r6 = r10 + r2
            int r7 = r5.getLeft()
            if (r6 < r7) goto L48
            int r7 = r5.getRight()
            if (r6 >= r7) goto L48
            int r7 = r11 + r3
            int r8 = r5.getTop()
            if (r7 < r8) goto L48
            int r8 = r5.getBottom()
            if (r7 >= r8) goto L48
            int r8 = r5.getLeft()
            int r6 = r6 - r8
            int r8 = r5.getTop()
            int r7 = r7 - r8
            boolean r5 = d(r9, r6, r7, r5, r1)
            if (r5 == 0) goto L48
            goto L54
        L48:
            int r4 = r4 + (-1)
            goto L15
        L4b:
            if (r13 == 0) goto L55
            int r9 = -r9
            boolean r9 = r12.canScrollHorizontally(r9)
            if (r9 == 0) goto L55
        L54:
            return r1
        L55:
            r9 = 0
            return r9
    }

    private int getClientWidth() {
            r2 = this;
            int r0 = r2.getMeasuredWidth()
            int r1 = r2.getPaddingLeft()
            int r0 = r0 - r1
            int r2 = r2.getPaddingRight()
            int r0 = r0 - r2
            return r0
    }

    private void setScrollingCacheEnabled(boolean r2) {
            r1 = this;
            boolean r0 = r1.f33899W
            if (r0 == r2) goto L6
            r1.f33899W = r2
        L6:
            return
    }

    public final androidx.viewpager.widget.ViewPager.f a(int r3, int r4) {
            r2 = this;
            androidx.viewpager.widget.ViewPager$f r0 = new androidx.viewpager.widget.ViewPager$f
            r0.<init>()
            r0.f33942b = r3
            y5.a r1 = r2.f33908e
            androidx.fragment.app.o r3 = r1.f(r2, r3)
            r0.f33941a = r3
            y5.a r3 = r2.f33908e
            r3.getClass()
            r3 = 1065353216(0x3f800000, float:1.0)
            r0.f33944d = r3
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r2 = r2.f33902b
            if (r4 < 0) goto L27
            int r3 = r2.size()
            if (r4 < r3) goto L23
            goto L27
        L23:
            r2.add(r4, r0)
            return r0
        L27:
            r2.add(r0)
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(java.util.ArrayList<android.view.View> r7, int r8, int r9) {
            r6 = this;
            int r0 = r7.size()
            int r1 = r6.getDescendantFocusability()
            r2 = 393216(0x60000, float:5.51013E-40)
            if (r1 == r2) goto L2f
            r2 = 0
        Ld:
            int r3 = r6.getChildCount()
            if (r2 >= r3) goto L2f
            android.view.View r3 = r6.getChildAt(r2)
            int r4 = r3.getVisibility()
            if (r4 != 0) goto L2c
            androidx.viewpager.widget.ViewPager$f r4 = r6.i(r3)
            if (r4 == 0) goto L2c
            int r4 = r4.f33942b
            int r5 = r6.f33910f
            if (r4 != r5) goto L2c
            r3.addFocusables(r7, r8, r9)
        L2c:
            int r2 = r2 + 1
            goto Ld
        L2f:
            r8 = 262144(0x40000, float:3.67342E-40)
            if (r1 != r8) goto L39
            int r8 = r7.size()
            if (r0 != r8) goto L50
        L39:
            boolean r8 = r6.isFocusable()
            if (r8 != 0) goto L40
            goto L50
        L40:
            r8 = 1
            r9 = r9 & r8
            if (r9 != r8) goto L51
            boolean r8 = r6.isInTouchMode()
            if (r8 == 0) goto L51
            boolean r8 = r6.isFocusableInTouchMode()
            if (r8 != 0) goto L51
        L50:
            return
        L51:
            r7.add(r6)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(java.util.ArrayList<android.view.View> r5) {
            r4 = this;
            r0 = 0
        L1:
            int r1 = r4.getChildCount()
            if (r0 >= r1) goto L23
            android.view.View r1 = r4.getChildAt(r0)
            int r2 = r1.getVisibility()
            if (r2 != 0) goto L20
            androidx.viewpager.widget.ViewPager$f r2 = r4.i(r1)
            if (r2 == 0) goto L20
            int r2 = r2.f33942b
            int r3 = r4.f33910f
            if (r2 != r3) goto L20
            r1.addTouchables(r5)
        L20:
            int r0 = r0 + 1
            goto L1
        L23:
            return
    }

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r5, int r6, android.view.ViewGroup.LayoutParams r7) {
            r4 = this;
            boolean r0 = r4.checkLayoutParams(r7)
            if (r0 != 0) goto Lb
            androidx.viewpager.widget.ViewPager$g r7 = new androidx.viewpager.widget.ViewPager$g
            r7.<init>()
        Lb:
            r0 = r7
            androidx.viewpager.widget.ViewPager$g r0 = (androidx.viewpager.widget.ViewPager.g) r0
            boolean r1 = r0.f33946a
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<androidx.viewpager.widget.ViewPager$e> r3 = androidx.viewpager.widget.ViewPager.e.class
            java.lang.annotation.Annotation r2 = r2.getAnnotation(r3)
            r3 = 1
            if (r2 == 0) goto L1f
            r2 = r3
            goto L20
        L1f:
            r2 = 0
        L20:
            r1 = r1 | r2
            r0.f33946a = r1
            boolean r2 = r4.f33898V
            if (r2 == 0) goto L37
            if (r1 != 0) goto L2f
            r0.f33949d = r3
            r4.addViewInLayout(r5, r6, r7)
            return
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Cannot add pager decor view during layout"
            r4.<init>(r5)
            throw r4
        L37:
            super.addView(r5, r6, r7)
            return
    }

    public final void b(androidx.viewpager.widget.ViewPager.j r2) {
            r1 = this;
            java.util.ArrayList r0 = r1.f33932w0
            if (r0 != 0) goto Lb
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f33932w0 = r0
        Lb:
            java.util.ArrayList r1 = r1.f33932w0
            r1.add(r2)
            return
    }

    public final boolean c(int r8) {
            r7 = this;
            android.view.View r0 = r7.findFocus()
            r1 = 0
            if (r0 != r7) goto L9
        L7:
            r0 = r1
            goto L2b
        L9:
            if (r0 == 0) goto L2b
            android.view.ViewParent r2 = r0.getParent()
        Lf:
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L1b
            if (r2 != r7) goto L16
            goto L2b
        L16:
            android.view.ViewParent r2 = r2.getParent()
            goto Lf
        L1b:
            android.view.ViewParent r0 = r0.getParent()
        L1f:
            boolean r2 = r0 instanceof android.view.ViewGroup
            if (r2 == 0) goto L7
            r0.getClass()
            android.view.ViewParent r0 = r0.getParent()
            goto L1f
        L2b:
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            android.view.View r1 = r1.findNextFocus(r7, r0, r8)
            r2 = 0
            r3 = 1
            r4 = 66
            r5 = 17
            if (r1 == 0) goto L7d
            if (r1 == r0) goto L7d
            android.graphics.Rect r6 = r7.f33906d
            if (r8 != r5) goto L61
            android.graphics.Rect r4 = r7.h(r6, r1)
            int r4 = r4.left
            android.graphics.Rect r5 = r7.h(r6, r0)
            int r5 = r5.left
            if (r0 == 0) goto L5b
            if (r4 < r5) goto L5b
            int r0 = r7.f33910f
            if (r0 <= 0) goto L95
            int r0 = r0 - r3
            r7.w(r0, r3)
        L59:
            r2 = r3
            goto L95
        L5b:
            boolean r0 = r1.requestFocus()
        L5f:
            r2 = r0
            goto L95
        L61:
            if (r8 != r4) goto L95
            android.graphics.Rect r2 = r7.h(r6, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r7.h(r6, r0)
            int r3 = r3.left
            if (r0 == 0) goto L78
            if (r2 > r3) goto L78
            boolean r0 = r7.o()
            goto L5f
        L78:
            boolean r0 = r1.requestFocus()
            goto L5f
        L7d:
            if (r8 == r5) goto L8c
            if (r8 != r3) goto L82
            goto L8c
        L82:
            if (r8 == r4) goto L87
            r0 = 2
            if (r8 != r0) goto L95
        L87:
            boolean r2 = r7.o()
            goto L95
        L8c:
            int r0 = r7.f33910f
            if (r0 <= 0) goto L95
            int r0 = r0 - r3
            r7.w(r0, r3)
            goto L59
        L95:
            if (r2 == 0) goto L9e
            int r8 = android.view.SoundEffectConstants.getContantForFocusDirection(r8)
            r7.playSoundEffect(r8)
        L9e:
            return r2
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int r5) {
            r4 = this;
            y5.a r0 = r4.f33908e
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r4.getClientWidth()
            int r2 = r4.getScrollX()
            r3 = 1
            if (r5 >= 0) goto L1a
            float r5 = (float) r0
            float r4 = r4.f33895Q
            float r5 = r5 * r4
            int r4 = (int) r5
            if (r2 <= r4) goto L19
            return r3
        L19:
            return r1
        L1a:
            if (r5 <= 0) goto L24
            float r5 = (float) r0
            float r4 = r4.f33896T
            float r5 = r5 * r4
            int r4 = (int) r5
            if (r2 >= r4) goto L24
            return r3
        L24:
            return r1
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(android.view.ViewGroup.LayoutParams r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.viewpager.widget.ViewPager.g
            if (r0 == 0) goto Lc
            boolean r1 = super.checkLayoutParams(r2)
            if (r1 == 0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    @Override // android.view.View
    public final void computeScroll() {
            r4 = this;
            r0 = 1
            r4.l = r0
            android.widget.Scroller r1 = r4.f33919k
            boolean r1 = r1.isFinished()
            if (r1 != 0) goto L43
            android.widget.Scroller r1 = r4.f33919k
            boolean r1 = r1.computeScrollOffset()
            if (r1 == 0) goto L43
            int r0 = r4.getScrollX()
            int r1 = r4.getScrollY()
            android.widget.Scroller r2 = r4.f33919k
            int r2 = r2.getCurrX()
            android.widget.Scroller r3 = r4.f33919k
            int r3 = r3.getCurrY()
            if (r0 != r2) goto L2b
            if (r1 == r3) goto L3d
        L2b:
            r4.scrollTo(r2, r3)
            boolean r0 = r4.p(r2)
            if (r0 != 0) goto L3d
            android.widget.Scroller r0 = r4.f33919k
            r0.abortAnimation()
            r0 = 0
            r4.scrollTo(r0, r3)
        L3d:
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            r4.postInvalidateOnAnimation()
            return
        L43:
            r4.e(r0)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(android.view.KeyEvent r6) {
            r5 = this;
            boolean r0 = super.dispatchKeyEvent(r6)
            r1 = 1
            if (r0 != 0) goto L64
            int r0 = r6.getAction()
            r2 = 0
            if (r0 != 0) goto L5f
            int r0 = r6.getKeyCode()
            r3 = 21
            r4 = 2
            if (r0 == r3) goto L48
            r3 = 22
            if (r0 == r3) goto L36
            r3 = 61
            if (r0 == r3) goto L20
            goto L5f
        L20:
            boolean r0 = r6.hasNoModifiers()
            if (r0 == 0) goto L2b
            boolean r5 = r5.c(r4)
            goto L60
        L2b:
            boolean r6 = r6.hasModifiers(r1)
            if (r6 == 0) goto L5f
            boolean r5 = r5.c(r1)
            goto L60
        L36:
            boolean r6 = r6.hasModifiers(r4)
            if (r6 == 0) goto L41
            boolean r5 = r5.o()
            goto L60
        L41:
            r6 = 66
            boolean r5 = r5.c(r6)
            goto L60
        L48:
            boolean r6 = r6.hasModifiers(r4)
            if (r6 == 0) goto L58
            int r6 = r5.f33910f
            if (r6 <= 0) goto L5f
            int r6 = r6 - r1
            r5.w(r6, r1)
            r5 = r1
            goto L60
        L58:
            r6 = 17
            boolean r5 = r5.c(r6)
            goto L60
        L5f:
            r5 = r2
        L60:
            if (r5 == 0) goto L63
            goto L64
        L63:
            return r2
        L64:
            return r1
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent r7) {
            r6 = this;
            int r0 = r7.getEventType()
            r1 = 4096(0x1000, float:5.74E-42)
            if (r0 != r1) goto Ld
            boolean r6 = super.dispatchPopulateAccessibilityEvent(r7)
            return r6
        Ld:
            int r0 = r6.getChildCount()
            r1 = 0
            r2 = r1
        L13:
            if (r2 >= r0) goto L36
            android.view.View r3 = r6.getChildAt(r2)
            int r4 = r3.getVisibility()
            if (r4 != 0) goto L33
            androidx.viewpager.widget.ViewPager$f r4 = r6.i(r3)
            if (r4 == 0) goto L33
            int r4 = r4.f33942b
            int r5 = r6.f33910f
            if (r4 != r5) goto L33
            boolean r3 = r3.dispatchPopulateAccessibilityEvent(r7)
            if (r3 == 0) goto L33
            r6 = 1
            return r6
        L33:
            int r2 = r2 + 1
            goto L13
        L36:
            return r1
    }

    @Override // android.view.View
    public final void draw(android.graphics.Canvas r8) {
            r7 = this;
            super.draw(r8)
            int r0 = r7.getOverScrollMode()
            r1 = 0
            if (r0 == 0) goto L24
            r2 = 1
            if (r0 != r2) goto L18
            y5.a r0 = r7.f33908e
            if (r0 == 0) goto L18
            int r0 = r0.c()
            if (r0 <= r2) goto L18
            goto L24
        L18:
            android.widget.EdgeEffect r8 = r7.f33927r0
            r8.finish()
            android.widget.EdgeEffect r8 = r7.f33928s0
            r8.finish()
            goto La6
        L24:
            android.widget.EdgeEffect r0 = r7.f33927r0
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto L63
            int r0 = r8.save()
            int r1 = r7.getHeight()
            int r2 = r7.getPaddingTop()
            int r1 = r1 - r2
            int r2 = r7.getPaddingBottom()
            int r1 = r1 - r2
            int r2 = r7.getWidth()
            r3 = 1132920832(0x43870000, float:270.0)
            r8.rotate(r3)
            int r3 = -r1
            int r4 = r7.getPaddingTop()
            int r4 = r4 + r3
            float r3 = (float) r4
            float r4 = r7.f33895Q
            float r5 = (float) r2
            float r4 = r4 * r5
            r8.translate(r3, r4)
            android.widget.EdgeEffect r3 = r7.f33927r0
            r3.setSize(r1, r2)
            android.widget.EdgeEffect r1 = r7.f33927r0
            boolean r1 = r1.draw(r8)
            r8.restoreToCount(r0)
        L63:
            android.widget.EdgeEffect r0 = r7.f33928s0
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto La6
            int r0 = r8.save()
            int r2 = r7.getWidth()
            int r3 = r7.getHeight()
            int r4 = r7.getPaddingTop()
            int r3 = r3 - r4
            int r4 = r7.getPaddingBottom()
            int r3 = r3 - r4
            r4 = 1119092736(0x42b40000, float:90.0)
            r8.rotate(r4)
            int r4 = r7.getPaddingTop()
            int r4 = -r4
            float r4 = (float) r4
            float r5 = r7.f33896T
            r6 = 1065353216(0x3f800000, float:1.0)
            float r5 = r5 + r6
            float r5 = -r5
            float r6 = (float) r2
            float r5 = r5 * r6
            r8.translate(r4, r5)
            android.widget.EdgeEffect r4 = r7.f33928s0
            r4.setSize(r3, r2)
            android.widget.EdgeEffect r2 = r7.f33928s0
            boolean r2 = r2.draw(r8)
            r1 = r1 | r2
            r8.restoreToCount(r0)
        La6:
            if (r1 == 0) goto Lad
            java.util.WeakHashMap<android.view.View, x2.Q> r8 = p468x2.E.f82782a
            r7.postInvalidateOnAnimation()
        Lad:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
            r2 = this;
            super.drawableStateChanged()
            android.graphics.drawable.Drawable r0 = r2.f33892H
            if (r0 == 0) goto L14
            boolean r1 = r0.isStateful()
            if (r1 == 0) goto L14
            int[] r2 = r2.getDrawableState()
            r0.setState(r2)
        L14:
            return
    }

    public final void e(boolean r8) {
            r7 = this;
            int r0 = r7.f33891A0
            r1 = 2
            r2 = 1
            r3 = 0
            if (r0 != r1) goto L9
            r0 = r2
            goto La
        L9:
            r0 = r3
        La:
            if (r0 == 0) goto L3c
            r7.setScrollingCacheEnabled(r3)
            android.widget.Scroller r1 = r7.f33919k
            boolean r1 = r1.isFinished()
            if (r1 != 0) goto L3c
            android.widget.Scroller r1 = r7.f33919k
            r1.abortAnimation()
            int r1 = r7.getScrollX()
            int r4 = r7.getScrollY()
            android.widget.Scroller r5 = r7.f33919k
            int r5 = r5.getCurrX()
            android.widget.Scroller r6 = r7.f33919k
            int r6 = r6.getCurrY()
            if (r1 != r5) goto L34
            if (r4 == r6) goto L3c
        L34:
            r7.scrollTo(r5, r6)
            if (r5 == r1) goto L3c
            r7.p(r5)
        L3c:
            r7.f33901a0 = r3
            r1 = r3
        L3f:
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r4 = r7.f33902b
            int r5 = r4.size()
            if (r1 >= r5) goto L56
            java.lang.Object r4 = r4.get(r1)
            androidx.viewpager.widget.ViewPager$f r4 = (androidx.viewpager.widget.ViewPager.f) r4
            boolean r5 = r4.f33943c
            if (r5 == 0) goto L54
            r4.f33943c = r3
            r0 = r2
        L54:
            int r1 = r1 + r2
            goto L3f
        L56:
            if (r0 == 0) goto L65
            androidx.viewpager.widget.ViewPager$c r0 = r7.f33937z0
            if (r8 == 0) goto L62
            java.util.WeakHashMap<android.view.View, x2.Q> r8 = p468x2.E.f82782a
            r7.postOnAnimation(r0)
            return
        L62:
            r0.run()
        L65:
            return
    }

    public final void f() {
            r11 = this;
            y5.a r0 = r11.f33908e
            int r0 = r0.c()
            r11.f33900a = r0
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r1 = r11.f33902b
            int r2 = r1.size()
            int r3 = r11.f33903b0
            int r3 = r3 * 2
            r4 = 1
            int r3 = r3 + r4
            r5 = 0
            if (r2 >= r3) goto L1f
            int r2 = r1.size()
            if (r2 >= r0) goto L1f
            r2 = r4
            goto L20
        L1f:
            r2 = r5
        L20:
            int r3 = r11.f33910f
            r6 = r5
            r7 = r6
        L24:
            int r8 = r1.size()
            if (r6 >= r8) goto L76
            java.lang.Object r8 = r1.get(r6)
            androidx.viewpager.widget.ViewPager$f r8 = (androidx.viewpager.widget.ViewPager.f) r8
            y5.a r9 = r11.f33908e
            java.lang.Object r10 = r8.f33941a
            int r9 = r9.d(r10)
            r10 = -1
            if (r9 != r10) goto L3c
            goto L74
        L3c:
            r10 = -2
            if (r9 != r10) goto L68
            r1.remove(r6)
            int r6 = r6 + (-1)
            if (r7 != 0) goto L4c
            y5.a r2 = r11.f33908e
            r2.k(r11)
            r7 = r4
        L4c:
            y5.a r2 = r11.f33908e
            int r9 = r8.f33942b
            java.lang.Object r10 = r8.f33941a
            r2.a(r9, r10)
            int r2 = r11.f33910f
            int r8 = r8.f33942b
            if (r2 != r8) goto L66
            int r3 = r0 + (-1)
            int r2 = java.lang.Math.min(r2, r3)
            int r2 = java.lang.Math.max(r5, r2)
            r3 = r2
        L66:
            r2 = r4
            goto L74
        L68:
            int r10 = r8.f33942b
            if (r10 == r9) goto L74
            int r2 = r11.f33910f
            if (r10 != r2) goto L71
            r3 = r9
        L71:
            r8.f33942b = r9
            goto L66
        L74:
            int r6 = r6 + r4
            goto L24
        L76:
            if (r7 == 0) goto L7d
            y5.a r0 = r11.f33908e
            r0.b()
        L7d:
            androidx.viewpager.widget.ViewPager$a r0 = androidx.viewpager.widget.ViewPager.f33889C0
            java.util.Collections.sort(r1, r0)
            if (r2 == 0) goto La5
            int r0 = r11.getChildCount()
            r1 = r5
        L89:
            if (r1 >= r0) goto L9f
            android.view.View r2 = r11.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r2 = (androidx.viewpager.widget.ViewPager.g) r2
            boolean r6 = r2.f33946a
            if (r6 != 0) goto L9c
            r6 = 0
            r2.f33948c = r6
        L9c:
            int r1 = r1 + 1
            goto L89
        L9f:
            r11.x(r3, r5, r5, r4)
            r11.requestLayout()
        La5:
            return
    }

    public final void g(int r4) {
            r3 = this;
            androidx.viewpager.widget.ViewPager$j r0 = r3.f33934x0
            if (r0 == 0) goto L7
            r0.c(r4)
        L7:
            java.util.ArrayList r0 = r3.f33932w0
            if (r0 == 0) goto L22
            int r0 = r0.size()
            r1 = 0
        L10:
            if (r1 >= r0) goto L22
            java.util.ArrayList r2 = r3.f33932w0
            java.lang.Object r2 = r2.get(r1)
            androidx.viewpager.widget.ViewPager$j r2 = (androidx.viewpager.widget.ViewPager.j) r2
            if (r2 == 0) goto L1f
            r2.c(r4)
        L1f:
            int r1 = r1 + 1
            goto L10
        L22:
            return
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateDefaultLayoutParams() {
            r0 = this;
            androidx.viewpager.widget.ViewPager$g r0 = new androidx.viewpager.widget.ViewPager$g
            r0.<init>()
            return r0
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.util.AttributeSet r3) {
            r2 = this;
            androidx.viewpager.widget.ViewPager$g r0 = new androidx.viewpager.widget.ViewPager$g
            android.content.Context r2 = r2.getContext()
            r0.<init>(r2, r3)
            r1 = 0
            r0.f33948c = r1
            int[] r1 = androidx.viewpager.widget.ViewPager.f33888B0
            android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r3, r1)
            r3 = 0
            r1 = 48
            int r3 = r2.getInteger(r3, r1)
            r0.f33947b = r3
            r2.recycle()
            return r0
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams r1) {
            r0 = this;
            androidx.viewpager.widget.ViewPager$g r0 = new androidx.viewpager.widget.ViewPager$g
            r0.<init>()
            return r0
    }

    public p491y5.a getAdapter() {
            r0 = this;
            y5.a r0 = r0.f33908e
            return r0
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int r1, int r2) {
            r0 = this;
            r0 = 0
            throw r0
    }

    public int getCurrentItem() {
            r0 = this;
            int r0 = r0.f33910f
            return r0
    }

    public int getOffscreenPageLimit() {
            r0 = this;
            int r0 = r0.f33903b0
            return r0
    }

    public int getPageMargin() {
            r0 = this;
            int r0 = r0.f33935y
            return r0
    }

    public final android.graphics.Rect h(android.graphics.Rect r3, android.view.View r4) {
            r2 = this;
            if (r3 != 0) goto L7
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
        L7:
            if (r4 != 0) goto Le
            r2 = 0
            r3.set(r2, r2, r2, r2)
            return r3
        Le:
            int r0 = r4.getLeft()
            r3.left = r0
            int r0 = r4.getRight()
            r3.right = r0
            int r0 = r4.getTop()
            r3.top = r0
            int r0 = r4.getBottom()
            r3.bottom = r0
            android.view.ViewParent r4 = r4.getParent()
        L2a:
            boolean r0 = r4 instanceof android.view.ViewGroup
            if (r0 == 0) goto L5b
            if (r4 == r2) goto L5b
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            int r0 = r3.left
            int r1 = r4.getLeft()
            int r1 = r1 + r0
            r3.left = r1
            int r0 = r3.right
            int r1 = r4.getRight()
            int r1 = r1 + r0
            r3.right = r1
            int r0 = r3.top
            int r1 = r4.getTop()
            int r1 = r1 + r0
            r3.top = r1
            int r0 = r3.bottom
            int r1 = r4.getBottom()
            int r1 = r1 + r0
            r3.bottom = r1
            android.view.ViewParent r4 = r4.getParent()
            goto L2a
        L5b:
            return r3
    }

    public final androidx.viewpager.widget.ViewPager.f i(android.view.View r5) {
            r4 = this;
            r0 = 0
        L1:
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r1 = r4.f33902b
            int r2 = r1.size()
            if (r0 >= r2) goto L1d
            java.lang.Object r1 = r1.get(r0)
            androidx.viewpager.widget.ViewPager$f r1 = (androidx.viewpager.widget.ViewPager.f) r1
            y5.a r2 = r4.f33908e
            java.lang.Object r3 = r1.f33941a
            boolean r2 = r2.g(r5, r3)
            if (r2 == 0) goto L1a
            return r1
        L1a:
            int r0 = r0 + 1
            goto L1
        L1d:
            r4 = 0
            return r4
    }

    public final androidx.viewpager.widget.ViewPager.f j() {
            r13 = this;
            int r0 = r13.getClientWidth()
            r1 = 0
            if (r0 <= 0) goto Lf
            int r2 = r13.getScrollX()
            float r2 = (float) r2
            float r3 = (float) r0
            float r2 = r2 / r3
            goto L10
        Lf:
            r2 = r1
        L10:
            if (r0 <= 0) goto L18
            int r3 = r13.f33935y
            float r3 = (float) r3
            float r0 = (float) r0
            float r3 = r3 / r0
            goto L19
        L18:
            r3 = r1
        L19:
            r0 = 0
            r4 = -1
            r5 = 1
            r6 = 0
            r8 = r0
            r9 = r5
            r7 = r6
            r6 = r4
            r4 = r1
        L22:
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r10 = r13.f33902b
            int r11 = r10.size()
            if (r8 >= r11) goto L72
            java.lang.Object r11 = r10.get(r8)
            androidx.viewpager.widget.ViewPager$f r11 = (androidx.viewpager.widget.ViewPager.f) r11
            if (r9 != 0) goto L4c
            int r12 = r11.f33942b
            int r6 = r6 + r5
            if (r12 == r6) goto L4c
            float r1 = r1 + r4
            float r1 = r1 + r3
            androidx.viewpager.widget.ViewPager$f r4 = r13.f33904c
            r4.f33945e = r1
            r4.f33942b = r6
            y5.a r1 = r13.f33908e
            r1.getClass()
            r1 = 1065353216(0x3f800000, float:1.0)
            r4.f33944d = r1
            int r8 = r8 + (-1)
            r6 = r4
            goto L4d
        L4c:
            r6 = r11
        L4d:
            float r1 = r6.f33945e
            float r4 = r6.f33944d
            float r4 = r4 + r1
            float r4 = r4 + r3
            if (r9 != 0) goto L59
            int r9 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r9 < 0) goto L72
        L59:
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 < 0) goto L71
            int r4 = r10.size()
            int r4 = r4 - r5
            if (r8 != r4) goto L65
            goto L71
        L65:
            int r4 = r6.f33942b
            float r7 = r6.f33944d
            int r8 = r8 + 1
            r9 = r6
            r6 = r4
            r4 = r7
            r7 = r9
            r9 = r0
            goto L22
        L71:
            return r6
        L72:
            return r7
    }

    public final androidx.viewpager.widget.ViewPager.f k(int r4) {
            r3 = this;
            r0 = 0
        L1:
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r1 = r3.f33902b
            int r2 = r1.size()
            if (r0 >= r2) goto L17
            java.lang.Object r1 = r1.get(r0)
            androidx.viewpager.widget.ViewPager$f r1 = (androidx.viewpager.widget.ViewPager.f) r1
            int r2 = r1.f33942b
            if (r2 != r4) goto L14
            return r1
        L14:
            int r0 = r0 + 1
            goto L1
        L17:
            r3 = 0
            return r3
    }

    public final void l() {
            r5 = this;
            r0 = 0
            r5.setWillNotDraw(r0)
            r0 = 262144(0x40000, float:3.67342E-40)
            r5.setDescendantFocusability(r0)
            r0 = 1
            r5.setFocusable(r0)
            android.content.Context r1 = r5.getContext()
            android.widget.Scroller r2 = new android.widget.Scroller
            androidx.viewpager.widget.ViewPager$b r3 = androidx.viewpager.widget.ViewPager.f33890D0
            r2.<init>(r1, r3)
            r5.f33919k = r2
            android.view.ViewConfiguration r2 = android.view.ViewConfiguration.get(r1)
            android.content.res.Resources r3 = r1.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            float r3 = r3.density
            int r4 = r2.getScaledPagingTouchSlop()
            r5.f33913g0 = r4
            r4 = 1137180672(0x43c80000, float:400.0)
            float r4 = r4 * r3
            int r4 = (int) r4
            r5.f33923n0 = r4
            int r2 = r2.getScaledMaximumFlingVelocity()
            r5.f33924o0 = r2
            android.widget.EdgeEffect r2 = new android.widget.EdgeEffect
            r2.<init>(r1)
            r5.f33927r0 = r2
            android.widget.EdgeEffect r2 = new android.widget.EdgeEffect
            r2.<init>(r1)
            r5.f33928s0 = r2
            r1 = 1103626240(0x41c80000, float:25.0)
            float r1 = r1 * r3
            int r1 = (int) r1
            r5.f33925p0 = r1
            r1 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 * r3
            int r1 = (int) r1
            r5.f33926q0 = r1
            r1 = 1098907648(0x41800000, float:16.0)
            float r3 = r3 * r1
            int r1 = (int) r3
            r5.f33909e0 = r1
            androidx.viewpager.widget.ViewPager$h r1 = new androidx.viewpager.widget.ViewPager$h
            r1.<init>(r5)
            p468x2.E.k(r5, r1)
            int r1 = r5.getImportantForAccessibility()
            if (r1 != 0) goto L6b
            r5.setImportantForAccessibility(r0)
        L6b:
            androidx.viewpager.widget.ViewPager$d r0 = new androidx.viewpager.widget.ViewPager$d
            r0.<init>(r5)
            x2.E.d.m(r5, r0)
            return
    }

    public final void m(float r13, int r14, int r15) {
            r12 = this;
            int r0 = r12.f33931v0
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L6c
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = r1
        L1b:
            if (r7 >= r6) goto L6c
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r9 = (androidx.viewpager.widget.ViewPager.g) r9
            boolean r10 = r9.f33946a
            if (r10 != 0) goto L2c
            goto L69
        L2c:
            int r9 = r9.f33947b
            r9 = r9 & 7
            if (r9 == r2) goto L50
            r10 = 3
            if (r9 == r10) goto L4a
            r10 = 5
            if (r9 == r10) goto L3a
            r9 = r3
            goto L5d
        L3a:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
        L46:
            r11 = r9
            r9 = r3
            r3 = r11
            goto L5d
        L4a:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L5d
        L50:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
            goto L46
        L5d:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L68
            r8.offsetLeftAndRight(r3)
        L68:
            r3 = r9
        L69:
            int r7 = r7 + 1
            goto L1b
        L6c:
            androidx.viewpager.widget.ViewPager$j r0 = r12.f33934x0
            if (r0 == 0) goto L73
            r0.a(r13, r14, r15)
        L73:
            java.util.ArrayList r0 = r12.f33932w0
            if (r0 == 0) goto L8d
            int r0 = r0.size()
        L7b:
            if (r1 >= r0) goto L8d
            java.util.ArrayList r3 = r12.f33932w0
            java.lang.Object r3 = r3.get(r1)
            androidx.viewpager.widget.ViewPager$j r3 = (androidx.viewpager.widget.ViewPager.j) r3
            if (r3 == 0) goto L8a
            r3.a(r13, r14, r15)
        L8a:
            int r1 = r1 + 1
            goto L7b
        L8d:
            r12.f33930u0 = r2
            return
    }

    public final void n(android.view.MotionEvent r4) {
            r3 = this;
            int r0 = r4.getActionIndex()
            int r1 = r4.getPointerId(r0)
            int r2 = r3.f33921l0
            if (r1 != r2) goto L24
            if (r0 != 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            float r1 = r4.getX(r0)
            r3.f33915h0 = r1
            int r4 = r4.getPointerId(r0)
            r3.f33921l0 = r4
            android.view.VelocityTracker r3 = r3.f33922m0
            if (r3 == 0) goto L24
            r3.clear()
        L24:
            return
    }

    public final boolean o() {
            r3 = this;
            y5.a r0 = r3.f33908e
            if (r0 == 0) goto L15
            int r1 = r3.f33910f
            int r0 = r0.c()
            r2 = 1
            int r0 = r0 - r2
            if (r1 >= r0) goto L15
            int r0 = r3.f33910f
            int r0 = r0 + r2
            r3.w(r0, r2)
            return r2
        L15:
            r3 = 0
            return r3
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r1 = this;
            super.onAttachedToWindow()
            r0 = 1
            r1.f33929t0 = r0
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r1 = this;
            androidx.viewpager.widget.ViewPager$c r0 = r1.f33937z0
            r1.removeCallbacks(r0)
            android.widget.Scroller r0 = r1.f33919k
            if (r0 == 0) goto L14
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto L14
            android.widget.Scroller r0 = r1.f33919k
            r0.abortAnimation()
        L14:
            super.onDetachedFromWindow()
            return
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r19) {
            r18 = this;
            r0 = r18
            super.onDraw(r19)
            int r1 = r0.f33935y
            if (r1 <= 0) goto La8
            android.graphics.drawable.Drawable r1 = r0.f33892H
            if (r1 == 0) goto La8
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r1 = r0.f33902b
            int r2 = r1.size()
            if (r2 <= 0) goto La8
            y5.a r2 = r0.f33908e
            if (r2 == 0) goto La8
            int r2 = r0.getScrollX()
            int r3 = r0.getWidth()
            int r4 = r0.f33935y
            float r4 = (float) r4
            float r5 = (float) r3
            float r4 = r4 / r5
            r6 = 0
            java.lang.Object r7 = r1.get(r6)
            androidx.viewpager.widget.ViewPager$f r7 = (androidx.viewpager.widget.ViewPager.f) r7
            float r8 = r7.f33945e
            int r9 = r1.size()
            int r10 = r7.f33942b
            int r11 = r9 + (-1)
            java.lang.Object r11 = r1.get(r11)
            androidx.viewpager.widget.ViewPager$f r11 = (androidx.viewpager.widget.ViewPager.f) r11
            int r11 = r11.f33942b
        L3f:
            if (r10 >= r11) goto La8
        L41:
            int r12 = r7.f33942b
            if (r10 <= r12) goto L50
            if (r6 >= r9) goto L50
            int r6 = r6 + 1
            java.lang.Object r7 = r1.get(r6)
            androidx.viewpager.widget.ViewPager$f r7 = (androidx.viewpager.widget.ViewPager.f) r7
            goto L41
        L50:
            if (r10 != r12) goto L5c
            float r8 = r7.f33945e
            float r12 = r7.f33944d
            float r13 = r8 + r12
            float r13 = r13 * r5
            float r8 = r8 + r12
            float r8 = r8 + r4
            goto L69
        L5c:
            y5.a r12 = r0.f33908e
            r12.getClass()
            r12 = 1065353216(0x3f800000, float:1.0)
            float r13 = r8 + r12
            float r13 = r13 * r5
            float r12 = r12 + r4
            float r12 = r12 + r8
            r8 = r12
        L69:
            int r12 = r0.f33935y
            float r12 = (float) r12
            float r12 = r12 + r13
            float r14 = (float) r2
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 <= 0) goto L93
            android.graphics.drawable.Drawable r12 = r0.f33892H
            int r14 = java.lang.Math.round(r13)
            int r15 = r0.f33893L
            r16 = r1
            int r1 = r0.f33935y
            float r1 = (float) r1
            float r1 = r1 + r13
            int r1 = java.lang.Math.round(r1)
            r17 = r2
            int r2 = r0.f33894M
            r12.setBounds(r14, r15, r1, r2)
            android.graphics.drawable.Drawable r1 = r0.f33892H
            r2 = r19
            r1.draw(r2)
            goto L99
        L93:
            r16 = r1
            r17 = r2
            r2 = r19
        L99:
            int r1 = r17 + r3
            float r1 = (float) r1
            int r1 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r1 <= 0) goto La1
            goto La8
        La1:
            int r10 = r10 + 1
            r1 = r16
            r2 = r17
            goto L3f
        La8:
            return
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(android.view.MotionEvent r13) {
            r12 = this;
            int r0 = r13.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 3
            r2 = 0
            if (r0 == r1) goto L12a
            r1 = 1
            if (r0 != r1) goto Lf
            goto L12a
        Lf:
            if (r0 == 0) goto L1b
            boolean r3 = r12.f33905c0
            if (r3 == 0) goto L16
            return r1
        L16:
            boolean r3 = r12.f33907d0
            if (r3 == 0) goto L1b
            return r2
        L1b:
            r3 = 2
            if (r0 == 0) goto Lc2
            if (r0 == r3) goto L2a
            r1 = 6
            if (r0 == r1) goto L25
            goto L118
        L25:
            r12.n(r13)
            goto L118
        L2a:
            int r0 = r12.f33921l0
            r3 = -1
            if (r0 != r3) goto L31
            goto L118
        L31:
            int r0 = r13.findPointerIndex(r0)
            float r3 = r13.getX(r0)
            float r4 = r12.f33915h0
            float r4 = r3 - r4
            float r5 = java.lang.Math.abs(r4)
            float r0 = r13.getY(r0)
            float r6 = r12.f33920k0
            float r6 = r0 - r6
            float r6 = java.lang.Math.abs(r6)
            r7 = 0
            int r8 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r8 == 0) goto L7e
            float r9 = r12.f33915h0
            int r10 = r12.f33911f0
            float r10 = (float) r10
            int r10 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r10 >= 0) goto L5d
            if (r8 > 0) goto L7e
        L5d:
            int r10 = r12.getWidth()
            int r11 = r12.f33911f0
            int r10 = r10 - r11
            float r10 = (float) r10
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 <= 0) goto L6e
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 >= 0) goto L6e
            goto L7e
        L6e:
            int r4 = (int) r4
            int r7 = (int) r3
            int r9 = (int) r0
            boolean r4 = d(r4, r7, r9, r12, r2)
            if (r4 == 0) goto L7e
            r12.f33915h0 = r3
            r12.f33916i0 = r0
            r12.f33907d0 = r1
            return r2
        L7e:
            int r2 = r12.f33913g0
            float r2 = (float) r2
            int r4 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r4 <= 0) goto Lac
            r4 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 * r4
            int r4 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r4 <= 0) goto Lac
            r12.f33905c0 = r1
            android.view.ViewParent r2 = r12.getParent()
            if (r2 == 0) goto L97
            r2.requestDisallowInterceptTouchEvent(r1)
        L97:
            r12.setScrollState(r1)
            float r2 = r12.f33918j0
            int r4 = r12.f33913g0
            float r4 = (float) r4
            if (r8 <= 0) goto La3
            float r2 = r2 + r4
            goto La4
        La3:
            float r2 = r2 - r4
        La4:
            r12.f33915h0 = r2
            r12.f33916i0 = r0
            r12.setScrollingCacheEnabled(r1)
            goto Lb2
        Lac:
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 <= 0) goto Lb2
            r12.f33907d0 = r1
        Lb2:
            boolean r0 = r12.f33905c0
            if (r0 == 0) goto L118
            boolean r0 = r12.q(r3)
            if (r0 == 0) goto L118
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            r12.postInvalidateOnAnimation()
            goto L118
        Lc2:
            float r0 = r13.getX()
            r12.f33918j0 = r0
            r12.f33915h0 = r0
            float r0 = r13.getY()
            r12.f33920k0 = r0
            r12.f33916i0 = r0
            int r0 = r13.getPointerId(r2)
            r12.f33921l0 = r0
            r12.f33907d0 = r2
            r12.l = r1
            android.widget.Scroller r0 = r12.f33919k
            r0.computeScrollOffset()
            int r0 = r12.f33891A0
            if (r0 != r3) goto L113
            android.widget.Scroller r0 = r12.f33919k
            int r0 = r0.getFinalX()
            android.widget.Scroller r3 = r12.f33919k
            int r3 = r3.getCurrX()
            int r0 = r0 - r3
            int r0 = java.lang.Math.abs(r0)
            int r3 = r12.f33926q0
            if (r0 <= r3) goto L113
            android.widget.Scroller r0 = r12.f33919k
            r0.abortAnimation()
            r12.f33901a0 = r2
            r12.r()
            r12.f33905c0 = r1
            android.view.ViewParent r0 = r12.getParent()
            if (r0 == 0) goto L10f
            r0.requestDisallowInterceptTouchEvent(r1)
        L10f:
            r12.setScrollState(r1)
            goto L118
        L113:
            r12.e(r2)
            r12.f33905c0 = r2
        L118:
            android.view.VelocityTracker r0 = r12.f33922m0
            if (r0 != 0) goto L122
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r12.f33922m0 = r0
        L122:
            android.view.VelocityTracker r0 = r12.f33922m0
            r0.addMovement(r13)
            boolean r12 = r12.f33905c0
            return r12
        L12a:
            r12.u()
            return r2
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
            r18 = this;
            r0 = r18
            int r1 = r0.getChildCount()
            int r2 = r22 - r20
            int r3 = r23 - r21
            int r4 = r0.getPaddingLeft()
            int r5 = r0.getPaddingTop()
            int r6 = r0.getPaddingRight()
            int r7 = r0.getPaddingBottom()
            int r8 = r0.getScrollX()
            r10 = 0
            r11 = 0
        L20:
            r12 = 8
            if (r10 >= r1) goto Lb8
            android.view.View r13 = r0.getChildAt(r10)
            int r14 = r13.getVisibility()
            if (r14 == r12) goto Lb4
            android.view.ViewGroup$LayoutParams r12 = r13.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r12 = (androidx.viewpager.widget.ViewPager.g) r12
            boolean r14 = r12.f33946a
            if (r14 == 0) goto Lb4
            int r12 = r12.f33947b
            r14 = r12 & 7
            r12 = r12 & 112(0x70, float:1.57E-43)
            r15 = 1
            if (r14 == r15) goto L61
            r15 = 3
            if (r14 == r15) goto L5b
            r15 = 5
            if (r14 == r15) goto L49
            r14 = r4
            goto L6e
        L49:
            int r14 = r2 - r6
            int r15 = r13.getMeasuredWidth()
            int r14 = r14 - r15
            int r15 = r13.getMeasuredWidth()
            int r6 = r6 + r15
        L55:
            r17 = r14
            r14 = r4
            r4 = r17
            goto L6e
        L5b:
            int r14 = r13.getMeasuredWidth()
            int r14 = r14 + r4
            goto L6e
        L61:
            int r14 = r13.getMeasuredWidth()
            int r14 = r2 - r14
            int r14 = r14 / 2
            int r14 = java.lang.Math.max(r14, r4)
            goto L55
        L6e:
            r15 = 16
            if (r12 == r15) goto L94
            r15 = 48
            if (r12 == r15) goto L8e
            r15 = 80
            if (r12 == r15) goto L7c
            r12 = r5
            goto La1
        L7c:
            int r12 = r3 - r7
            int r15 = r13.getMeasuredHeight()
            int r12 = r12 - r15
            int r15 = r13.getMeasuredHeight()
            int r7 = r7 + r15
        L88:
            r17 = r12
            r12 = r5
            r5 = r17
            goto La1
        L8e:
            int r12 = r13.getMeasuredHeight()
            int r12 = r12 + r5
            goto La1
        L94:
            int r12 = r13.getMeasuredHeight()
            int r12 = r3 - r12
            int r12 = r12 / 2
            int r12 = java.lang.Math.max(r12, r5)
            goto L88
        La1:
            int r4 = r4 + r8
            int r15 = r13.getMeasuredWidth()
            int r15 = r15 + r4
            int r16 = r13.getMeasuredHeight()
            int r9 = r16 + r5
            r13.layout(r4, r5, r15, r9)
            int r11 = r11 + 1
            r5 = r12
            r4 = r14
        Lb4:
            int r10 = r10 + 1
            goto L20
        Lb8:
            int r2 = r2 - r4
            int r2 = r2 - r6
            r6 = 0
        Lbb:
            if (r6 >= r1) goto L108
            android.view.View r8 = r0.getChildAt(r6)
            int r9 = r8.getVisibility()
            if (r9 == r12) goto L105
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r9 = (androidx.viewpager.widget.ViewPager.g) r9
            boolean r10 = r9.f33946a
            if (r10 != 0) goto L105
            androidx.viewpager.widget.ViewPager$f r10 = r0.i(r8)
            if (r10 == 0) goto L105
            float r13 = (float) r2
            float r10 = r10.f33945e
            float r10 = r10 * r13
            int r10 = (int) r10
            int r10 = r10 + r4
            boolean r14 = r9.f33949d
            if (r14 == 0) goto Lf8
            r14 = 0
            r9.f33949d = r14
            float r9 = r9.f33948c
            float r13 = r13 * r9
            int r9 = (int) r13
            r13 = 1073741824(0x40000000, float:2.0)
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r13)
            int r14 = r3 - r5
            int r14 = r14 - r7
            int r13 = android.view.View.MeasureSpec.makeMeasureSpec(r14, r13)
            r8.measure(r9, r13)
        Lf8:
            int r9 = r8.getMeasuredWidth()
            int r9 = r9 + r10
            int r13 = r8.getMeasuredHeight()
            int r13 = r13 + r5
            r8.layout(r10, r5, r9, r13)
        L105:
            int r6 = r6 + 1
            goto Lbb
        L108:
            r0.f33893L = r5
            int r3 = r3 - r7
            r0.f33894M = r3
            r0.f33931v0 = r11
            boolean r1 = r0.f33929t0
            if (r1 == 0) goto L11a
            int r1 = r0.f33910f
            r14 = 0
            r0.v(r1, r14, r14, r14)
            goto L11b
        L11a:
            r14 = 0
        L11b:
            r0.f33929t0 = r14
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r14, int r15) {
            r13 = this;
            r0 = 0
            int r14 = android.view.View.getDefaultSize(r0, r14)
            int r15 = android.view.View.getDefaultSize(r0, r15)
            r13.setMeasuredDimension(r14, r15)
            int r14 = r13.getMeasuredWidth()
            int r15 = r14 / 10
            int r1 = r13.f33909e0
            int r15 = java.lang.Math.min(r15, r1)
            r13.f33911f0 = r15
            int r15 = r13.getPaddingLeft()
            int r14 = r14 - r15
            int r15 = r13.getPaddingRight()
            int r14 = r14 - r15
            int r15 = r13.getMeasuredHeight()
            int r1 = r13.getPaddingTop()
            int r15 = r15 - r1
            int r1 = r13.getPaddingBottom()
            int r15 = r15 - r1
            int r1 = r13.getChildCount()
            r2 = r0
        L37:
            r3 = 8
            r4 = 1
            r5 = 1073741824(0x40000000, float:2.0)
            if (r2 >= r1) goto Laf
            android.view.View r6 = r13.getChildAt(r2)
            int r7 = r6.getVisibility()
            if (r7 == r3) goto Lac
            android.view.ViewGroup$LayoutParams r3 = r6.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r3 = (androidx.viewpager.widget.ViewPager.g) r3
            if (r3 == 0) goto Lac
            boolean r7 = r3.f33946a
            if (r7 == 0) goto Lac
            int r7 = r3.f33947b
            r8 = r7 & 7
            r7 = r7 & 112(0x70, float:1.57E-43)
            r9 = 48
            if (r7 == r9) goto L65
            r9 = 80
            if (r7 != r9) goto L63
            goto L65
        L63:
            r7 = r0
            goto L66
        L65:
            r7 = r4
        L66:
            r9 = 3
            if (r8 == r9) goto L6e
            r9 = 5
            if (r8 != r9) goto L6d
            goto L6e
        L6d:
            r4 = r0
        L6e:
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r7 == 0) goto L75
            r9 = r8
            r8 = r5
            goto L7a
        L75:
            if (r4 == 0) goto L79
            r9 = r5
            goto L7a
        L79:
            r9 = r8
        L7a:
            int r10 = r3.width
            r11 = -1
            r12 = -2
            if (r10 == r12) goto L86
            if (r10 == r11) goto L84
        L82:
            r8 = r5
            goto L87
        L84:
            r10 = r14
            goto L82
        L86:
            r10 = r14
        L87:
            int r3 = r3.height
            if (r3 == r12) goto L90
            if (r3 == r11) goto L8e
            goto L92
        L8e:
            r3 = r15
            goto L92
        L90:
            r3 = r15
            r5 = r9
        L92:
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r10, r8)
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r5)
            r6.measure(r8, r3)
            if (r7 == 0) goto La5
            int r3 = r6.getMeasuredHeight()
            int r15 = r15 - r3
            goto Lac
        La5:
            if (r4 == 0) goto Lac
            int r3 = r6.getMeasuredWidth()
            int r14 = r14 - r3
        Lac:
            int r2 = r2 + 1
            goto L37
        Laf:
            android.view.View.MeasureSpec.makeMeasureSpec(r14, r5)
            int r15 = android.view.View.MeasureSpec.makeMeasureSpec(r15, r5)
            r13.f33897U = r15
            r13.f33898V = r4
            r13.r()
            r13.f33898V = r0
            int r15 = r13.getChildCount()
        Lc3:
            if (r0 >= r15) goto Lec
            android.view.View r1 = r13.getChildAt(r0)
            int r2 = r1.getVisibility()
            if (r2 == r3) goto Le9
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r2 = (androidx.viewpager.widget.ViewPager.g) r2
            if (r2 == 0) goto Ldb
            boolean r4 = r2.f33946a
            if (r4 != 0) goto Le9
        Ldb:
            float r4 = (float) r14
            float r2 = r2.f33948c
            float r4 = r4 * r2
            int r2 = (int) r4
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r5)
            int r4 = r13.f33897U
            r1.measure(r2, r4)
        Le9:
            int r0 = r0 + 1
            goto Lc3
        Lec:
            return
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int r9, android.graphics.Rect r10) {
            r8 = this;
            int r0 = r8.getChildCount()
            r1 = r9 & 2
            r2 = 0
            r3 = 1
            if (r1 == 0) goto Le
            r1 = r0
            r0 = r2
            r4 = r3
            goto L12
        Le:
            int r0 = r0 + (-1)
            r1 = -1
            r4 = r1
        L12:
            if (r0 == r1) goto L33
            android.view.View r5 = r8.getChildAt(r0)
            int r6 = r5.getVisibility()
            if (r6 != 0) goto L31
            androidx.viewpager.widget.ViewPager$f r6 = r8.i(r5)
            if (r6 == 0) goto L31
            int r6 = r6.f33942b
            int r7 = r8.f33910f
            if (r6 != r7) goto L31
            boolean r5 = r5.requestFocus(r9, r10)
            if (r5 == 0) goto L31
            return r3
        L31:
            int r0 = r0 + r4
            goto L12
        L33:
            return r2
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(android.os.Parcelable r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.viewpager.widget.ViewPager.l
            if (r0 != 0) goto L8
            super.onRestoreInstanceState(r4)
            return
        L8:
            androidx.viewpager.widget.ViewPager$l r4 = (androidx.viewpager.widget.ViewPager.l) r4
            android.os.Parcelable r0 = r4.f4542a
            super.onRestoreInstanceState(r0)
            y5.a r0 = r3.f33908e
            java.lang.ClassLoader r1 = r4.f33954e
            if (r0 == 0) goto L22
            android.os.Parcelable r2 = r4.f33953d
            r0.h(r2, r1)
            int r4 = r4.f33952c
            r0 = 0
            r1 = 1
            r3.x(r4, r0, r0, r1)
            return
        L22:
            int r0 = r4.f33952c
            r3.f33912g = r0
            android.os.Parcelable r4 = r4.f33953d
            r3.f33914h = r4
            r3.f33917j = r1
            return
    }

    @Override // android.view.View
    public final android.os.Parcelable onSaveInstanceState() {
            r2 = this;
            android.os.Parcelable r0 = super.onSaveInstanceState()
            androidx.viewpager.widget.ViewPager$l r1 = new androidx.viewpager.widget.ViewPager$l
            r1.<init>(r0)
            int r0 = r2.f33910f
            r1.f33952c = r0
            y5.a r2 = r2.f33908e
            if (r2 == 0) goto L17
            android.os.Parcelable r2 = r2.i()
            r1.f33953d = r2
        L17:
            return r1
    }

    @Override // android.view.View
    public final void onSizeChanged(int r1, int r2, int r3, int r4) {
            r0 = this;
            super.onSizeChanged(r1, r2, r3, r4)
            if (r1 == r3) goto La
            int r2 = r0.f33935y
            r0.t(r1, r3, r2, r2)
        La:
            return
    }

    @Override // android.view.View
    public boolean onTouchEvent(android.view.MotionEvent r9) {
            r8 = this;
            r0 = 1
            int r1 = r9.getAction()
            r2 = 0
            if (r1 != 0) goto L10
            int r1 = r9.getEdgeFlags()
            if (r1 == 0) goto L10
            goto L1a2
        L10:
            y5.a r1 = r8.f33908e
            if (r1 == 0) goto L1a2
            int r1 = r1.c()
            if (r1 != 0) goto L1c
            goto L1a2
        L1c:
            android.view.VelocityTracker r1 = r8.f33922m0
            if (r1 != 0) goto L26
            android.view.VelocityTracker r1 = android.view.VelocityTracker.obtain()
            r8.f33922m0 = r1
        L26:
            android.view.VelocityTracker r1 = r8.f33922m0
            r1.addMovement(r9)
            int r1 = r9.getAction()
            r1 = r1 & 255(0xff, float:3.57E-43)
            if (r1 == 0) goto L17a
            if (r1 == r0) goto Lee
            r3 = 2
            if (r1 == r3) goto L75
            r3 = 3
            if (r1 == r3) goto L66
            r3 = 5
            if (r1 == r3) goto L54
            r3 = 6
            if (r1 == r3) goto L43
            goto L19a
        L43:
            r8.n(r9)
            int r1 = r8.f33921l0
            int r1 = r9.findPointerIndex(r1)
            float r9 = r9.getX(r1)
            r8.f33915h0 = r9
            goto L19a
        L54:
            int r1 = r9.getActionIndex()
            float r3 = r9.getX(r1)
            r8.f33915h0 = r3
            int r9 = r9.getPointerId(r1)
            r8.f33921l0 = r9
            goto L19a
        L66:
            boolean r9 = r8.f33905c0
            if (r9 == 0) goto L19a
            int r9 = r8.f33910f
            r8.v(r9, r2, r0, r2)
            boolean r2 = r8.u()
            goto L19a
        L75:
            boolean r1 = r8.f33905c0
            if (r1 != 0) goto Lda
            int r1 = r8.f33921l0
            int r1 = r9.findPointerIndex(r1)
            r3 = -1
            if (r1 != r3) goto L88
            boolean r2 = r8.u()
            goto L19a
        L88:
            float r3 = r9.getX(r1)
            float r4 = r8.f33915h0
            float r4 = r3 - r4
            float r4 = java.lang.Math.abs(r4)
            float r1 = r9.getY(r1)
            float r5 = r8.f33916i0
            float r5 = r1 - r5
            float r5 = java.lang.Math.abs(r5)
            int r6 = r8.f33913g0
            float r6 = (float) r6
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 <= 0) goto Lda
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto Lda
            r8.f33905c0 = r0
            android.view.ViewParent r4 = r8.getParent()
            if (r4 == 0) goto Lb6
            r4.requestDisallowInterceptTouchEvent(r0)
        Lb6:
            float r4 = r8.f33918j0
            float r3 = r3 - r4
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto Lc3
            int r3 = r8.f33913g0
            float r3 = (float) r3
            float r4 = r4 + r3
            goto Lc7
        Lc3:
            int r3 = r8.f33913g0
            float r3 = (float) r3
            float r4 = r4 - r3
        Lc7:
            r8.f33915h0 = r4
            r8.f33916i0 = r1
            r8.setScrollState(r0)
            r8.setScrollingCacheEnabled(r0)
            android.view.ViewParent r1 = r8.getParent()
            if (r1 == 0) goto Lda
            r1.requestDisallowInterceptTouchEvent(r0)
        Lda:
            boolean r1 = r8.f33905c0
            if (r1 == 0) goto L19a
            int r1 = r8.f33921l0
            int r1 = r9.findPointerIndex(r1)
            float r9 = r9.getX(r1)
            boolean r2 = r8.q(r9)
            goto L19a
        Lee:
            boolean r1 = r8.f33905c0
            if (r1 == 0) goto L19a
            android.view.VelocityTracker r1 = r8.f33922m0
            int r3 = r8.f33924o0
            float r3 = (float) r3
            r4 = 1000(0x3e8, float:1.401E-42)
            r1.computeCurrentVelocity(r4, r3)
            int r3 = r8.f33921l0
            float r1 = r1.getXVelocity(r3)
            int r1 = (int) r1
            r8.f33901a0 = r0
            int r3 = r8.getClientWidth()
            int r4 = r8.getScrollX()
            androidx.viewpager.widget.ViewPager$f r5 = r8.j()
            int r6 = r8.f33935y
            float r6 = (float) r6
            float r3 = (float) r3
            float r6 = r6 / r3
            int r7 = r5.f33942b
            float r4 = (float) r4
            float r4 = r4 / r3
            float r3 = r5.f33945e
            float r4 = r4 - r3
            float r3 = r5.f33944d
            float r3 = r3 + r6
            float r4 = r4 / r3
            int r3 = r8.f33921l0
            int r3 = r9.findPointerIndex(r3)
            float r9 = r9.getX(r3)
            float r3 = r8.f33918j0
            float r9 = r9 - r3
            int r9 = (int) r9
            int r9 = java.lang.Math.abs(r9)
            int r3 = r8.f33925p0
            if (r9 <= r3) goto L144
            int r9 = java.lang.Math.abs(r1)
            int r3 = r8.f33923n0
            if (r9 <= r3) goto L144
            if (r1 <= 0) goto L142
            goto L152
        L142:
            int r7 = r7 + r0
            goto L152
        L144:
            int r9 = r8.f33910f
            if (r7 < r9) goto L14c
            r9 = 1053609165(0x3ecccccd, float:0.4)
            goto L14f
        L14c:
            r9 = 1058642330(0x3f19999a, float:0.6)
        L14f:
            float r4 = r4 + r9
            int r9 = (int) r4
            int r7 = r7 + r9
        L152:
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r9 = r8.f33902b
            int r3 = r9.size()
            if (r3 <= 0) goto L172
            java.lang.Object r2 = r9.get(r2)
            androidx.viewpager.widget.ViewPager$f r2 = (androidx.viewpager.widget.ViewPager.f) r2
            java.lang.Object r9 = J3.C1330c.b(r0, r9)
            androidx.viewpager.widget.ViewPager$f r9 = (androidx.viewpager.widget.ViewPager.f) r9
            int r2 = r2.f33942b
            int r9 = r9.f33942b
            int r9 = java.lang.Math.min(r7, r9)
            int r7 = java.lang.Math.max(r2, r9)
        L172:
            r8.x(r7, r1, r0, r0)
            boolean r2 = r8.u()
            goto L19a
        L17a:
            android.widget.Scroller r1 = r8.f33919k
            r1.abortAnimation()
            r8.f33901a0 = r2
            r8.r()
            float r1 = r9.getX()
            r8.f33918j0 = r1
            r8.f33915h0 = r1
            float r1 = r9.getY()
            r8.f33920k0 = r1
            r8.f33916i0 = r1
            int r9 = r9.getPointerId(r2)
            r8.f33921l0 = r9
        L19a:
            if (r2 == 0) goto L1a1
            java.util.WeakHashMap<android.view.View, x2.Q> r9 = p468x2.E.f82782a
            r8.postInvalidateOnAnimation()
        L1a1:
            return r0
        L1a2:
            return r2
    }

    public final boolean p(int r8) {
            r7 = this;
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r0 = r7.f33902b
            int r0 = r0.size()
            java.lang.String r1 = "onPageScrolled did not call superclass implementation"
            r2 = 0
            if (r0 != 0) goto L21
            boolean r8 = r7.f33929t0
            if (r8 == 0) goto L10
            goto L1a
        L10:
            r7.f33930u0 = r2
            r8 = 0
            r7.m(r8, r2, r2)
            boolean r7 = r7.f33930u0
            if (r7 == 0) goto L1b
        L1a:
            return r2
        L1b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r1)
            throw r7
        L21:
            androidx.viewpager.widget.ViewPager$f r0 = r7.j()
            int r3 = r7.getClientWidth()
            int r4 = r7.f33935y
            int r5 = r3 + r4
            float r4 = (float) r4
            float r3 = (float) r3
            float r4 = r4 / r3
            int r6 = r0.f33942b
            float r8 = (float) r8
            float r8 = r8 / r3
            float r3 = r0.f33945e
            float r8 = r8 - r3
            float r0 = r0.f33944d
            float r0 = r0 + r4
            float r8 = r8 / r0
            float r0 = (float) r5
            float r0 = r0 * r8
            int r0 = (int) r0
            r7.f33930u0 = r2
            r7.m(r8, r6, r0)
            boolean r7 = r7.f33930u0
            if (r7 == 0) goto L49
            r7 = 1
            return r7
        L49:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r1)
            throw r7
    }

    public final boolean q(float r10) {
            r9 = this;
            float r0 = r9.f33915h0
            float r0 = r0 - r10
            r9.f33915h0 = r10
            int r10 = r9.getScrollX()
            float r10 = (float) r10
            float r10 = r10 + r0
            int r0 = r9.getClientWidth()
            float r0 = (float) r0
            float r1 = r9.f33895Q
            float r1 = r1 * r0
            float r2 = r9.f33896T
            float r2 = r2 * r0
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r3 = r9.f33902b
            r4 = 0
            java.lang.Object r5 = r3.get(r4)
            androidx.viewpager.widget.ViewPager$f r5 = (androidx.viewpager.widget.ViewPager.f) r5
            r6 = 1
            java.lang.Object r3 = J3.C1330c.b(r6, r3)
            androidx.viewpager.widget.ViewPager$f r3 = (androidx.viewpager.widget.ViewPager.f) r3
            int r7 = r5.f33942b
            if (r7 == 0) goto L2f
            float r1 = r5.f33945e
            float r1 = r1 * r0
            r5 = r4
            goto L30
        L2f:
            r5 = r6
        L30:
            int r7 = r3.f33942b
            y5.a r8 = r9.f33908e
            int r8 = r8.c()
            int r8 = r8 - r6
            if (r7 == r8) goto L40
            float r2 = r3.f33945e
            float r2 = r2 * r0
            r3 = r4
            goto L41
        L40:
            r3 = r6
        L41:
            int r7 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r7 >= 0) goto L56
            if (r5 == 0) goto L54
            float r10 = r1 - r10
            android.widget.EdgeEffect r2 = r9.f33927r0
            float r10 = java.lang.Math.abs(r10)
            float r10 = r10 / r0
            r2.onPull(r10)
            r4 = r6
        L54:
            r10 = r1
            goto L69
        L56:
            int r1 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r1 <= 0) goto L69
            if (r3 == 0) goto L68
            float r10 = r10 - r2
            android.widget.EdgeEffect r1 = r9.f33928s0
            float r10 = java.lang.Math.abs(r10)
            float r10 = r10 / r0
            r1.onPull(r10)
            r4 = r6
        L68:
            r10 = r2
        L69:
            float r0 = r9.f33915h0
            int r1 = (int) r10
            float r2 = (float) r1
            float r10 = r10 - r2
            float r10 = r10 + r0
            r9.f33915h0 = r10
            int r10 = r9.getScrollY()
            r9.scrollTo(r1, r10)
            r9.p(r1)
            return r4
    }

    public final void r() {
            r1 = this;
            int r0 = r1.f33910f
            r1.s(r0)
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(android.view.View r2) {
            r1 = this;
            boolean r0 = r1.f33898V
            if (r0 == 0) goto L8
            r1.removeViewInLayout(r2)
            return
        L8:
            super.removeView(r2)
            return
    }

    public final void s(int r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r0.f33910f
            if (r2 == r1) goto Lf
            androidx.viewpager.widget.ViewPager$f r2 = r0.k(r2)
            r0.f33910f = r1
            goto L10
        Lf:
            r2 = 0
        L10:
            y5.a r1 = r0.f33908e
            if (r1 != 0) goto L16
            goto L31c
        L16:
            boolean r1 = r0.f33901a0
            if (r1 == 0) goto L1c
            goto L31c
        L1c:
            android.os.IBinder r1 = r0.getWindowToken()
            if (r1 != 0) goto L24
            goto L31c
        L24:
            y5.a r1 = r0.f33908e
            r1.k(r0)
            int r1 = r0.f33903b0
            int r4 = r0.f33910f
            int r4 = r4 - r1
            r5 = 0
            int r4 = java.lang.Math.max(r5, r4)
            y5.a r6 = r0.f33908e
            int r6 = r6.c()
            int r7 = r6 + (-1)
            int r8 = r0.f33910f
            int r8 = r8 + r1
            int r1 = java.lang.Math.min(r7, r8)
            int r7 = r0.f33900a
            if (r6 != r7) goto L31d
            r7 = r5
        L47:
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r8 = r0.f33902b
            int r9 = r8.size()
            if (r7 >= r9) goto L61
            java.lang.Object r9 = r8.get(r7)
            androidx.viewpager.widget.ViewPager$f r9 = (androidx.viewpager.widget.ViewPager.f) r9
            int r10 = r9.f33942b
            int r11 = r0.f33910f
            if (r10 < r11) goto L5e
            if (r10 != r11) goto L61
            goto L62
        L5e:
            int r7 = r7 + 1
            goto L47
        L61:
            r9 = 0
        L62:
            if (r9 != 0) goto L6c
            if (r6 <= 0) goto L6c
            int r9 = r0.f33910f
            androidx.viewpager.widget.ViewPager$f r9 = r0.a(r9, r7)
        L6c:
            if (r9 == 0) goto L29d
            int r11 = r7 + (-1)
            if (r11 < 0) goto L79
            java.lang.Object r12 = r8.get(r11)
            androidx.viewpager.widget.ViewPager$f r12 = (androidx.viewpager.widget.ViewPager.f) r12
            goto L7a
        L79:
            r12 = 0
        L7a:
            int r13 = r0.getClientWidth()
            r14 = 1073741824(0x40000000, float:2.0)
            if (r13 > 0) goto L84
            r3 = 0
            goto L90
        L84:
            float r15 = r9.f33944d
            float r15 = r14 - r15
            int r3 = r0.getPaddingLeft()
            float r3 = (float) r3
            float r5 = (float) r13
            float r3 = r3 / r5
            float r3 = r3 + r15
        L90:
            int r5 = r0.f33910f
            int r5 = r5 + (-1)
            r15 = 0
        L95:
            if (r5 < 0) goto L9f
            int r16 = (r15 > r3 ? 1 : (r15 == r3 ? 0 : -1))
            if (r16 < 0) goto Lc6
            if (r5 >= r4) goto Lc6
            if (r12 != 0) goto La2
        L9f:
            r16 = 0
            goto Lf3
        La2:
            r16 = 0
            int r10 = r12.f33942b
            if (r5 != r10) goto Lf0
            boolean r10 = r12.f33943c
            if (r10 != 0) goto Lf0
            r8.remove(r11)
            y5.a r10 = r0.f33908e
            java.lang.Object r12 = r12.f33941a
            r10.a(r5, r12)
            int r11 = r11 + (-1)
            int r7 = r7 + (-1)
            if (r11 < 0) goto Lc3
            java.lang.Object r10 = r8.get(r11)
            androidx.viewpager.widget.ViewPager$f r10 = (androidx.viewpager.widget.ViewPager.f) r10
            goto Lc4
        Lc3:
            r10 = 0
        Lc4:
            r12 = r10
            goto Lf0
        Lc6:
            r16 = 0
            if (r12 == 0) goto Ldc
            int r10 = r12.f33942b
            if (r5 != r10) goto Ldc
            float r10 = r12.f33944d
            float r15 = r15 + r10
            int r11 = r11 + (-1)
            if (r11 < 0) goto Lc3
            java.lang.Object r10 = r8.get(r11)
            androidx.viewpager.widget.ViewPager$f r10 = (androidx.viewpager.widget.ViewPager.f) r10
            goto Lc4
        Ldc:
            int r10 = r11 + 1
            androidx.viewpager.widget.ViewPager$f r10 = r0.a(r5, r10)
            float r10 = r10.f33944d
            float r15 = r15 + r10
            int r7 = r7 + 1
            if (r11 < 0) goto Lc3
            java.lang.Object r10 = r8.get(r11)
            androidx.viewpager.widget.ViewPager$f r10 = (androidx.viewpager.widget.ViewPager.f) r10
            goto Lc4
        Lf0:
            int r5 = r5 + (-1)
            goto L95
        Lf3:
            float r3 = r9.f33944d
            int r4 = r7 + 1
            int r5 = (r3 > r14 ? 1 : (r3 == r14 ? 0 : -1))
            if (r5 >= 0) goto L177
            int r5 = r8.size()
            if (r4 >= r5) goto L108
            java.lang.Object r5 = r8.get(r4)
            androidx.viewpager.widget.ViewPager$f r5 = (androidx.viewpager.widget.ViewPager.f) r5
            goto L109
        L108:
            r5 = 0
        L109:
            if (r13 > 0) goto L10e
            r10 = r16
            goto L116
        L10e:
            int r10 = r0.getPaddingRight()
            float r10 = (float) r10
            float r11 = (float) r13
            float r10 = r10 / r11
            float r10 = r10 + r14
        L116:
            int r11 = r0.f33910f
            int r11 = r11 + 1
            r12 = r4
        L11b:
            if (r11 >= r6) goto L177
            int r13 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r13 < 0) goto L147
            if (r11 <= r1) goto L147
            if (r5 != 0) goto L126
            goto L177
        L126:
            int r13 = r5.f33942b
            if (r11 != r13) goto L174
            boolean r13 = r5.f33943c
            if (r13 != 0) goto L174
            r8.remove(r12)
            y5.a r13 = r0.f33908e
            java.lang.Object r5 = r5.f33941a
            r13.a(r11, r5)
            int r5 = r8.size()
            if (r12 >= r5) goto L145
            java.lang.Object r5 = r8.get(r12)
            androidx.viewpager.widget.ViewPager$f r5 = (androidx.viewpager.widget.ViewPager.f) r5
            goto L174
        L145:
            r5 = 0
            goto L174
        L147:
            if (r5 == 0) goto L15f
            int r13 = r5.f33942b
            if (r11 != r13) goto L15f
            float r5 = r5.f33944d
            float r3 = r3 + r5
            int r12 = r12 + 1
            int r5 = r8.size()
            if (r12 >= r5) goto L145
            java.lang.Object r5 = r8.get(r12)
            androidx.viewpager.widget.ViewPager$f r5 = (androidx.viewpager.widget.ViewPager.f) r5
            goto L174
        L15f:
            androidx.viewpager.widget.ViewPager$f r5 = r0.a(r11, r12)
            int r12 = r12 + 1
            float r5 = r5.f33944d
            float r3 = r3 + r5
            int r5 = r8.size()
            if (r12 >= r5) goto L145
            java.lang.Object r5 = r8.get(r12)
            androidx.viewpager.widget.ViewPager$f r5 = (androidx.viewpager.widget.ViewPager.f) r5
        L174:
            int r11 = r11 + 1
            goto L11b
        L177:
            y5.a r1 = r0.f33908e
            int r1 = r1.c()
            int r3 = r0.getClientWidth()
            if (r3 <= 0) goto L189
            int r5 = r0.f33935y
            float r5 = (float) r5
            float r3 = (float) r3
            float r5 = r5 / r3
            goto L18b
        L189:
            r5 = r16
        L18b:
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r2 == 0) goto L21a
            int r6 = r2.f33942b
            int r10 = r9.f33942b
            if (r6 >= r10) goto L1db
            float r10 = r2.f33945e
            float r2 = r2.f33944d
            float r10 = r10 + r2
            float r10 = r10 + r5
            int r6 = r6 + 1
            r2 = 0
        L19e:
            int r11 = r9.f33942b
            if (r6 > r11) goto L21a
            int r11 = r8.size()
            if (r2 >= r11) goto L21a
            java.lang.Object r11 = r8.get(r2)
            androidx.viewpager.widget.ViewPager$f r11 = (androidx.viewpager.widget.ViewPager.f) r11
        L1ae:
            int r12 = r11.f33942b
            if (r6 <= r12) goto L1c3
            int r12 = r8.size()
            int r12 = r12 + (-1)
            if (r2 >= r12) goto L1c3
            int r2 = r2 + 1
            java.lang.Object r11 = r8.get(r2)
            androidx.viewpager.widget.ViewPager$f r11 = (androidx.viewpager.widget.ViewPager.f) r11
            goto L1ae
        L1c3:
            int r12 = r11.f33942b
            if (r6 >= r12) goto L1d2
            y5.a r12 = r0.f33908e
            r12.getClass()
            float r12 = r3 + r5
            float r10 = r10 + r12
            int r6 = r6 + 1
            goto L1c3
        L1d2:
            r11.f33945e = r10
            float r11 = r11.f33944d
            float r11 = r11 + r5
            float r10 = r10 + r11
            int r6 = r6 + 1
            goto L19e
        L1db:
            if (r6 <= r10) goto L21a
            int r10 = r8.size()
            int r10 = r10 + (-1)
            float r2 = r2.f33945e
            int r6 = r6 + (-1)
        L1e7:
            int r11 = r9.f33942b
            if (r6 < r11) goto L21a
            if (r10 < 0) goto L21a
            java.lang.Object r11 = r8.get(r10)
            androidx.viewpager.widget.ViewPager$f r11 = (androidx.viewpager.widget.ViewPager.f) r11
        L1f3:
            int r12 = r11.f33942b
            if (r6 >= r12) goto L202
            if (r10 <= 0) goto L202
            int r10 = r10 + (-1)
            java.lang.Object r11 = r8.get(r10)
            androidx.viewpager.widget.ViewPager$f r11 = (androidx.viewpager.widget.ViewPager.f) r11
            goto L1f3
        L202:
            int r12 = r11.f33942b
            if (r6 <= r12) goto L211
            y5.a r12 = r0.f33908e
            r12.getClass()
            float r12 = r3 + r5
            float r2 = r2 - r12
            int r6 = r6 + (-1)
            goto L202
        L211:
            float r12 = r11.f33944d
            float r12 = r12 + r5
            float r2 = r2 - r12
            r11.f33945e = r2
            int r6 = r6 + (-1)
            goto L1e7
        L21a:
            int r2 = r8.size()
            float r6 = r9.f33945e
            int r10 = r9.f33942b
            int r11 = r10 + (-1)
            if (r10 != 0) goto L228
            r12 = r6
            goto L22b
        L228:
            r12 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
        L22b:
            r0.f33895Q = r12
            int r1 = r1 + (-1)
            if (r10 != r1) goto L236
            float r10 = r9.f33944d
            float r10 = r10 + r6
            float r10 = r10 - r3
            goto L239
        L236:
            r10 = 2139095039(0x7f7fffff, float:3.4028235E38)
        L239:
            r0.f33896T = r10
            int r7 = r7 + (-1)
        L23d:
            if (r7 < 0) goto L263
            java.lang.Object r10 = r8.get(r7)
            androidx.viewpager.widget.ViewPager$f r10 = (androidx.viewpager.widget.ViewPager.f) r10
        L245:
            int r12 = r10.f33942b
            if (r11 <= r12) goto L254
            y5.a r12 = r0.f33908e
            int r11 = r11 + (-1)
            r12.getClass()
            float r12 = r3 + r5
            float r6 = r6 - r12
            goto L245
        L254:
            float r13 = r10.f33944d
            float r13 = r13 + r5
            float r6 = r6 - r13
            r10.f33945e = r6
            if (r12 != 0) goto L25e
            r0.f33895Q = r6
        L25e:
            int r7 = r7 + (-1)
            int r11 = r11 + (-1)
            goto L23d
        L263:
            float r6 = r9.f33945e
            float r7 = r9.f33944d
            float r6 = r6 + r7
            float r6 = r6 + r5
            int r7 = r9.f33942b
        L26b:
            int r7 = r7 + 1
            if (r4 >= r2) goto L295
            java.lang.Object r10 = r8.get(r4)
            androidx.viewpager.widget.ViewPager$f r10 = (androidx.viewpager.widget.ViewPager.f) r10
        L275:
            int r11 = r10.f33942b
            if (r7 >= r11) goto L284
            y5.a r11 = r0.f33908e
            int r7 = r7 + 1
            r11.getClass()
            float r11 = r3 + r5
            float r6 = r6 + r11
            goto L275
        L284:
            if (r11 != r1) goto L28c
            float r11 = r10.f33944d
            float r11 = r11 + r6
            float r11 = r11 - r3
            r0.f33896T = r11
        L28c:
            r10.f33945e = r6
            float r10 = r10.f33944d
            float r10 = r10 + r5
            float r6 = r6 + r10
            int r4 = r4 + 1
            goto L26b
        L295:
            y5.a r1 = r0.f33908e
            java.lang.Object r2 = r9.f33941a
            r1.j(r2)
            goto L29f
        L29d:
            r16 = 0
        L29f:
            y5.a r1 = r0.f33908e
            r1.b()
            int r1 = r0.getChildCount()
            r2 = 0
        L2a9:
            if (r2 >= r1) goto L2cf
            android.view.View r3 = r0.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r4 = r3.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r4 = (androidx.viewpager.widget.ViewPager.g) r4
            r4.getClass()
            boolean r5 = r4.f33946a
            if (r5 != 0) goto L2cc
            float r5 = r4.f33948c
            int r5 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r5 != 0) goto L2cc
            androidx.viewpager.widget.ViewPager$f r3 = r0.i(r3)
            if (r3 == 0) goto L2cc
            float r3 = r3.f33944d
            r4.f33948c = r3
        L2cc:
            int r2 = r2 + 1
            goto L2a9
        L2cf:
            boolean r1 = r0.hasFocus()
            if (r1 == 0) goto L31c
            android.view.View r1 = r0.findFocus()
            if (r1 == 0) goto L2f1
        L2db:
            android.view.ViewParent r2 = r1.getParent()
            if (r2 == r0) goto L2ec
            if (r2 == 0) goto L2f1
            boolean r1 = r2 instanceof android.view.View
            if (r1 != 0) goto L2e8
            goto L2f1
        L2e8:
            r1 = r2
            android.view.View r1 = (android.view.View) r1
            goto L2db
        L2ec:
            androidx.viewpager.widget.ViewPager$f r3 = r0.i(r1)
            goto L2f2
        L2f1:
            r3 = 0
        L2f2:
            if (r3 == 0) goto L2fa
            int r1 = r3.f33942b
            int r2 = r0.f33910f
            if (r1 == r2) goto L31c
        L2fa:
            r5 = 0
        L2fb:
            int r1 = r0.getChildCount()
            if (r5 >= r1) goto L31c
            android.view.View r1 = r0.getChildAt(r5)
            androidx.viewpager.widget.ViewPager$f r2 = r0.i(r1)
            if (r2 == 0) goto L319
            int r2 = r2.f33942b
            int r3 = r0.f33910f
            if (r2 != r3) goto L319
            r2 = 2
            boolean r1 = r1.requestFocus(r2)
            if (r1 == 0) goto L319
            goto L31c
        L319:
            int r5 = r5 + 1
            goto L2fb
        L31c:
            return
        L31d:
            android.content.res.Resources r1 = r0.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L32a
            int r2 = r0.getId()     // Catch: android.content.res.Resources.NotFoundException -> L32a
            java.lang.String r1 = r1.getResourceName(r2)     // Catch: android.content.res.Resources.NotFoundException -> L32a
            goto L332
        L32a:
            int r1 = r0.getId()
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
        L332:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: "
            r3.<init>(r4)
            int r4 = r0.f33900a
            java.lang.String r5 = ", found: "
            java.lang.String r7 = " Pager id: "
            I3.C1283d.f(r3, r4, r5, r6, r7)
            r3.append(r1)
            java.lang.String r1 = " Pager class: "
            r3.append(r1)
            java.lang.Class r1 = r0.getClass()
            r3.append(r1)
            java.lang.String r1 = " Problematic adapter: "
            r3.append(r1)
            y5.a r0 = r0.f33908e
            java.lang.Class r0 = r0.getClass()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
    }

    public void setAdapter(p491y5.a r8) {
            r7 = this;
            y5.a r0 = r7.f33908e
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L58
            monitor-enter(r0)
            r0.f84875b = r1     // Catch: java.lang.Throwable -> L55
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L55
            y5.a r0 = r7.f33908e
            r0.k(r7)
            r0 = r3
        L11:
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r4 = r7.f33902b
            int r5 = r4.size()
            if (r0 >= r5) goto L2b
            java.lang.Object r4 = r4.get(r0)
            androidx.viewpager.widget.ViewPager$f r4 = (androidx.viewpager.widget.ViewPager.f) r4
            y5.a r5 = r7.f33908e
            int r6 = r4.f33942b
            java.lang.Object r4 = r4.f33941a
            r5.a(r6, r4)
            int r0 = r0 + 1
            goto L11
        L2b:
            y5.a r0 = r7.f33908e
            r0.b()
            r4.clear()
            r0 = r3
        L34:
            int r4 = r7.getChildCount()
            if (r0 >= r4) goto L4f
            android.view.View r4 = r7.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r4 = (androidx.viewpager.widget.ViewPager.g) r4
            boolean r4 = r4.f33946a
            if (r4 != 0) goto L4d
            r7.removeViewAt(r0)
            int r0 = r0 + (-1)
        L4d:
            int r0 = r0 + r2
            goto L34
        L4f:
            r7.f33910f = r3
            r7.scrollTo(r3, r3)
            goto L58
        L55:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L55
            throw r7
        L58:
            r7.f33908e = r8
            r7.f33900a = r3
            if (r8 == 0) goto La6
            androidx.viewpager.widget.ViewPager$k r0 = r7.f33933x
            if (r0 != 0) goto L69
            androidx.viewpager.widget.ViewPager$k r0 = new androidx.viewpager.widget.ViewPager$k
            r0.<init>(r7)
            r7.f33933x = r0
        L69:
            y5.a r0 = r7.f33908e
            androidx.viewpager.widget.ViewPager$k r4 = r7.f33933x
            monitor-enter(r0)
            r0.f84875b = r4     // Catch: java.lang.Throwable -> La3
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La3
            r7.f33901a0 = r3
            boolean r0 = r7.f33929t0
            r7.f33929t0 = r2
            y5.a r4 = r7.f33908e
            int r4 = r4.c()
            r7.f33900a = r4
            int r4 = r7.f33912g
            if (r4 < 0) goto L99
            y5.a r0 = r7.f33908e
            android.os.Parcelable r4 = r7.f33914h
            java.lang.ClassLoader r5 = r7.f33917j
            r0.h(r4, r5)
            int r0 = r7.f33912g
            r7.x(r0, r3, r3, r2)
            r0 = -1
            r7.f33912g = r0
            r7.f33914h = r1
            r7.f33917j = r1
            goto La6
        L99:
            if (r0 != 0) goto L9f
            r7.r()
            goto La6
        L9f:
            r7.requestLayout()
            goto La6
        La3:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La3
            throw r7
        La6:
            java.util.ArrayList r0 = r7.f33936y0
            if (r0 == 0) goto Lc6
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lc6
            java.util.ArrayList r0 = r7.f33936y0
            int r0 = r0.size()
        Lb6:
            if (r3 >= r0) goto Lc6
            java.util.ArrayList r1 = r7.f33936y0
            java.lang.Object r1 = r1.get(r3)
            androidx.viewpager.widget.ViewPager$i r1 = (androidx.viewpager.widget.ViewPager.i) r1
            r1.a(r7, r8)
            int r3 = r3 + 1
            goto Lb6
        Lc6:
            return
    }

    public void setCurrentItem(int r3) {
            r2 = this;
            r0 = 0
            r2.f33901a0 = r0
            boolean r1 = r2.f33929t0
            r1 = r1 ^ 1
            r2.x(r3, r0, r1, r0)
            return
    }

    public void setOffscreenPageLimit(int r2) {
            r1 = this;
            r0 = 1
            if (r2 >= r0) goto L4
            r2 = r0
        L4:
            int r0 = r1.f33903b0
            if (r2 == r0) goto Ld
            r1.f33903b0 = r2
            r1.r()
        Ld:
            return
    }

    @java.lang.Deprecated
    public void setOnPageChangeListener(androidx.viewpager.widget.ViewPager.j r1) {
            r0 = this;
            r0.f33934x0 = r1
            return
    }

    public void setPageMargin(int r3) {
            r2 = this;
            int r0 = r2.f33935y
            r2.f33935y = r3
            int r1 = r2.getWidth()
            r2.t(r1, r1, r3, r0)
            r2.requestLayout()
            return
    }

    public void setPageMarginDrawable(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = r0.getDrawable(r2)
            r1.setPageMarginDrawable(r2)
            return
    }

    public void setPageMarginDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            r0.f33892H = r1
            if (r1 == 0) goto L7
            r0.refreshDrawableState()
        L7:
            if (r1 != 0) goto Lb
            r1 = 1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            r0.setWillNotDraw(r1)
            r0.invalidate()
            return
    }

    public void setScrollState(int r4) {
            r3 = this;
            int r0 = r3.f33891A0
            if (r0 != r4) goto L5
            goto L29
        L5:
            r3.f33891A0 = r4
            androidx.viewpager.widget.ViewPager$j r0 = r3.f33934x0
            if (r0 == 0) goto Le
            r0.b(r4)
        Le:
            java.util.ArrayList r0 = r3.f33932w0
            if (r0 == 0) goto L29
            int r0 = r0.size()
            r1 = 0
        L17:
            if (r1 >= r0) goto L29
            java.util.ArrayList r2 = r3.f33932w0
            java.lang.Object r2 = r2.get(r1)
            androidx.viewpager.widget.ViewPager$j r2 = (androidx.viewpager.widget.ViewPager.j) r2
            if (r2 == 0) goto L26
            r2.b(r4)
        L26:
            int r1 = r1 + 1
            goto L17
        L29:
            return
    }

    public final void t(int r2, int r3, int r4, int r5) {
            r1 = this;
            if (r3 <= 0) goto L49
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r0 = r1.f33902b
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L49
            android.widget.Scroller r0 = r1.f33919k
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto L21
            android.widget.Scroller r2 = r1.f33919k
            int r3 = r1.getCurrentItem()
            int r1 = r1.getClientWidth()
            int r3 = r3 * r1
            r2.setFinalX(r3)
            return
        L21:
            int r0 = r1.getPaddingLeft()
            int r2 = r2 - r0
            int r0 = r1.getPaddingRight()
            int r2 = r2 - r0
            int r2 = r2 + r4
            int r4 = r1.getPaddingLeft()
            int r3 = r3 - r4
            int r4 = r1.getPaddingRight()
            int r3 = r3 - r4
            int r3 = r3 + r5
            int r4 = r1.getScrollX()
            float r4 = (float) r4
            float r3 = (float) r3
            float r4 = r4 / r3
            float r2 = (float) r2
            float r4 = r4 * r2
            int r2 = (int) r4
            int r3 = r1.getScrollY()
            r1.scrollTo(r2, r3)
            return
        L49:
            int r3 = r1.f33910f
            androidx.viewpager.widget.ViewPager$f r3 = r1.k(r3)
            if (r3 == 0) goto L5a
            float r3 = r3.f33945e
            float r4 = r1.f33896T
            float r3 = java.lang.Math.min(r3, r4)
            goto L5b
        L5a:
            r3 = 0
        L5b:
            int r4 = r1.getPaddingLeft()
            int r2 = r2 - r4
            int r4 = r1.getPaddingRight()
            int r2 = r2 - r4
            float r2 = (float) r2
            float r3 = r3 * r2
            int r2 = (int) r3
            int r3 = r1.getScrollX()
            if (r2 == r3) goto L79
            r3 = 0
            r1.e(r3)
            int r3 = r1.getScrollY()
            r1.scrollTo(r2, r3)
        L79:
            return
    }

    public final boolean u() {
            r2 = this;
            r0 = -1
            r2.f33921l0 = r0
            r0 = 0
            r2.f33905c0 = r0
            r2.f33907d0 = r0
            android.view.VelocityTracker r1 = r2.f33922m0
            if (r1 == 0) goto L12
            r1.recycle()
            r1 = 0
            r2.f33922m0 = r1
        L12:
            android.widget.EdgeEffect r1 = r2.f33927r0
            r1.onRelease()
            android.widget.EdgeEffect r1 = r2.f33928s0
            r1.onRelease()
            android.widget.EdgeEffect r1 = r2.f33927r0
            boolean r1 = r1.isFinished()
            if (r1 != 0) goto L2e
            android.widget.EdgeEffect r2 = r2.f33928s0
            boolean r2 = r2.isFinished()
            if (r2 == 0) goto L2d
            goto L2e
        L2d:
            return r0
        L2e:
            r2 = 1
            return r2
    }

    public final void v(int r11, int r12, boolean r13, boolean r14) {
            r10 = this;
            r0 = 2
            androidx.viewpager.widget.ViewPager$f r1 = r10.k(r11)
            r2 = 0
            if (r1 == 0) goto L1e
            int r3 = r10.getClientWidth()
            float r3 = (float) r3
            float r4 = r10.f33895Q
            float r1 = r1.f33945e
            float r5 = r10.f33896T
            float r1 = java.lang.Math.min(r1, r5)
            float r1 = java.lang.Math.max(r4, r1)
            float r1 = r1 * r3
            int r1 = (int) r1
            goto L1f
        L1e:
            r1 = r2
        L1f:
            if (r13 == 0) goto Lda
            int r13 = r10.getChildCount()
            if (r13 != 0) goto L2c
            r10.setScrollingCacheEnabled(r2)
            goto Ld4
        L2c:
            android.widget.Scroller r13 = r10.f33919k
            if (r13 == 0) goto L51
            boolean r13 = r13.isFinished()
            if (r13 != 0) goto L51
            boolean r13 = r10.l
            if (r13 == 0) goto L41
            android.widget.Scroller r13 = r10.f33919k
            int r13 = r13.getCurrX()
            goto L47
        L41:
            android.widget.Scroller r13 = r10.f33919k
            int r13 = r13.getStartX()
        L47:
            android.widget.Scroller r3 = r10.f33919k
            r3.abortAnimation()
            r10.setScrollingCacheEnabled(r2)
        L4f:
            r4 = r13
            goto L56
        L51:
            int r13 = r10.getScrollX()
            goto L4f
        L56:
            int r5 = r10.getScrollY()
            int r6 = r1 - r4
            int r7 = 0 - r5
            if (r6 != 0) goto L6c
            if (r7 != 0) goto L6c
            r10.e(r2)
            r10.r()
            r10.setScrollState(r2)
            goto Ld4
        L6c:
            r13 = 1
            r10.setScrollingCacheEnabled(r13)
            r10.setScrollState(r0)
            int r13 = r10.getClientWidth()
            int r0 = r13 / 2
            int r1 = java.lang.Math.abs(r6)
            float r1 = (float) r1
            r3 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 * r3
            float r13 = (float) r13
            float r1 = r1 / r13
            float r1 = java.lang.Math.min(r3, r1)
            float r0 = (float) r0
            r8 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 - r8
            r8 = 1055999547(0x3ef1463b, float:0.47123894)
            float r1 = r1 * r8
            double r8 = (double) r1
            double r8 = java.lang.Math.sin(r8)
            float r1 = (float) r8
            float r1 = r1 * r0
            float r1 = r1 + r0
            int r12 = java.lang.Math.abs(r12)
            if (r12 <= 0) goto Lad
            float r12 = (float) r12
            float r1 = r1 / r12
            float r12 = java.lang.Math.abs(r1)
            r13 = 1148846080(0x447a0000, float:1000.0)
            float r12 = r12 * r13
            int r12 = java.lang.Math.round(r12)
            int r12 = r12 * 4
            goto Lc2
        Lad:
            y5.a r12 = r10.f33908e
            r12.getClass()
            float r13 = r13 * r3
            int r12 = java.lang.Math.abs(r6)
            float r12 = (float) r12
            int r0 = r10.f33935y
            float r0 = (float) r0
            float r13 = r13 + r0
            float r12 = r12 / r13
            float r12 = r12 + r3
            r13 = 1120403456(0x42c80000, float:100.0)
            float r12 = r12 * r13
            int r12 = (int) r12
        Lc2:
            r13 = 600(0x258, float:8.41E-43)
            int r8 = java.lang.Math.min(r12, r13)
            r10.l = r2
            android.widget.Scroller r3 = r10.f33919k
            r3.startScroll(r4, r5, r6, r7, r8)
            java.util.WeakHashMap<android.view.View, x2.Q> r12 = p468x2.E.f82782a
            r10.postInvalidateOnAnimation()
        Ld4:
            if (r14 == 0) goto Ld9
            r10.g(r11)
        Ld9:
            return
        Lda:
            if (r14 == 0) goto Ldf
            r10.g(r11)
        Ldf:
            r10.e(r2)
            r10.scrollTo(r1, r2)
            r10.p(r1)
            return
    }

    @Override // android.view.View
    public final boolean verifyDrawable(android.graphics.drawable.Drawable r2) {
            r1 = this;
            boolean r0 = super.verifyDrawable(r2)
            if (r0 != 0) goto Ld
            android.graphics.drawable.Drawable r1 = r1.f33892H
            if (r2 != r1) goto Lb
            goto Ld
        Lb:
            r1 = 0
            return r1
        Ld:
            r1 = 1
            return r1
    }

    public void w(int r2, boolean r3) {
            r1 = this;
            r0 = 0
            r1.f33901a0 = r0
            r1.x(r2, r0, r3, r0)
            return
    }

    public final void x(int r6, int r7, boolean r8, boolean r9) {
            r5 = this;
            y5.a r0 = r5.f33908e
            r1 = 0
            if (r0 == 0) goto L6a
            int r0 = r0.c()
            if (r0 > 0) goto Lc
            goto L6a
        Lc:
            java.util.ArrayList<androidx.viewpager.widget.ViewPager$f> r0 = r5.f33902b
            if (r9 != 0) goto L1e
            int r9 = r5.f33910f
            if (r9 != r6) goto L1e
            int r9 = r0.size()
            if (r9 == 0) goto L1e
            r5.setScrollingCacheEnabled(r1)
            return
        L1e:
            r9 = 1
            if (r6 >= 0) goto L23
            r6 = r1
            goto L32
        L23:
            y5.a r2 = r5.f33908e
            int r2 = r2.c()
            if (r6 < r2) goto L32
            y5.a r6 = r5.f33908e
            int r6 = r6.c()
            int r6 = r6 - r9
        L32:
            int r2 = r5.f33903b0
            int r3 = r5.f33910f
            int r4 = r3 + r2
            if (r6 > r4) goto L3d
            int r3 = r3 - r2
            if (r6 >= r3) goto L4f
        L3d:
            r2 = r1
        L3e:
            int r3 = r0.size()
            if (r2 >= r3) goto L4f
            java.lang.Object r3 = r0.get(r2)
            androidx.viewpager.widget.ViewPager$f r3 = (androidx.viewpager.widget.ViewPager.f) r3
            r3.f33943c = r9
            int r2 = r2 + 1
            goto L3e
        L4f:
            int r0 = r5.f33910f
            if (r0 == r6) goto L54
            r1 = r9
        L54:
            boolean r9 = r5.f33929t0
            if (r9 == 0) goto L63
            r5.f33910f = r6
            if (r1 == 0) goto L5f
            r5.g(r6)
        L5f:
            r5.requestLayout()
            return
        L63:
            r5.s(r6)
            r5.v(r6, r7, r8, r1)
            return
        L6a:
            r5.setScrollingCacheEnabled(r1)
            return
    }
}
