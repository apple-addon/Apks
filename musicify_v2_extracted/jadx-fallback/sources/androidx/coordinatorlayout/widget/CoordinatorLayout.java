package androidx.coordinatorlayout.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends android.view.ViewGroup implements p468x2.InterfaceC6770n, p468x2.InterfaceC6771o {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final java.lang.String f30434V = null;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final java.lang.Class<?>[] f30435W = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final java.lang.ThreadLocal<java.util.Map<java.lang.String, java.lang.reflect.Constructor<androidx.coordinatorlayout.widget.CoordinatorLayout.c>>> f30436a0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final androidx.coordinatorlayout.widget.CoordinatorLayout.i f30437b0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final p448w2.d f30438c0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public p468x2.V f30439H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f30440L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public android.graphics.drawable.Drawable f30441M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public android.view.ViewGroup.OnHierarchyChangeListener f30442Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public androidx.coordinatorlayout.widget.CoordinatorLayout.a f30443T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final p468x2.C6772p f30444U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f30445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p174i2.a f30446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f30447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.graphics.Paint f30448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f30449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f30450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f30451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f30452h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f30453j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.view.View f30454k;
    public android.view.View l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public androidx.coordinatorlayout.widget.CoordinatorLayout.g f30455x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f30456y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements p468x2.InterfaceC6773q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.coordinatorlayout.widget.CoordinatorLayout f30457a;

        public a(androidx.coordinatorlayout.widget.CoordinatorLayout r1) {
                r0 = this;
                r0.<init>()
                r0.f30457a = r1
                return
        }

        @Override // p468x2.InterfaceC6773q
        public final p468x2.V f(android.view.View r6, p468x2.V r7) {
                r5 = this;
                r6 = 1
                androidx.coordinatorlayout.widget.CoordinatorLayout r5 = r5.f30457a
                x2.V r0 = r5.f30439H
                boolean r0 = java.util.Objects.equals(r0, r7)
                if (r0 != 0) goto L58
                r5.f30439H = r7
                int r0 = r7.d()
                r1 = 0
                if (r0 <= 0) goto L16
                r0 = r6
                goto L17
            L16:
                r0 = r1
            L17:
                r5.f30440L = r0
                if (r0 != 0) goto L23
                android.graphics.drawable.Drawable r0 = r5.getBackground()
                if (r0 != 0) goto L23
                r0 = r6
                goto L24
            L23:
                r0 = r1
            L24:
                r5.setWillNotDraw(r0)
                x2.V$k r0 = r7.f82818a
                boolean r2 = r0.o()
                if (r2 == 0) goto L30
                goto L55
            L30:
                int r2 = r5.getChildCount()
            L34:
                if (r1 >= r2) goto L55
                android.view.View r3 = r5.getChildAt(r1)
                java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
                boolean r4 = r3.getFitsSystemWindows()
                if (r4 == 0) goto L53
                android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r3
                androidx.coordinatorlayout.widget.CoordinatorLayout$c r3 = r3.f30459a
                if (r3 == 0) goto L53
                boolean r3 = r0.o()
                if (r3 == 0) goto L53
                goto L55
            L53:
                int r1 = r1 + r6
                goto L34
            L55:
                r5.requestLayout()
            L58:
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        androidx.coordinatorlayout.widget.CoordinatorLayout.c getBehavior();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<V extends android.view.View> {
        public c() {
                r0 = this;
                r0.<init>()
                return
        }

        public c(android.content.Context r1, android.util.AttributeSet r2) {
                r0 = this;
                r0.<init>()
                return
        }

        public boolean e(android.graphics.Rect r1, android.view.View r2) {
                r0 = this;
                r0 = 0
                return r0
        }

        public float f(android.view.View r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        public boolean g(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2, android.view.View r3) {
                r0 = this;
                r0 = 0
                return r0
        }

        public void h(androidx.coordinatorlayout.widget.CoordinatorLayout.f r1) {
                r0 = this;
                return
        }

        public boolean i(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2, android.view.View r3) {
                r0 = this;
                r0 = 0
                return r0
        }

        public void j(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2) {
                r0 = this;
                return
        }

        public void k() {
                r0 = this;
                return
        }

        public boolean l(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2, android.view.MotionEvent r3) {
                r0 = this;
                r0 = 0
                return r0
        }

        public boolean m(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2, int r3) {
                r0 = this;
                r0 = 0
                return r0
        }

        public boolean n(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, int r3, int r4, int r5) {
                r0 = this;
                r0 = 0
                return r0
        }

        public boolean o(android.view.View r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        public void p(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2, android.view.View r3, int r4, int r5, int[] r6, int r7) {
                r0 = this;
                return
        }

        public void q(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, int r3, int r4, int r5, int[] r6) {
                r0 = this;
                r0 = 0
                r1 = r6[r0]
                int r1 = r1 + r4
                r6[r0] = r1
                r0 = 1
                r1 = r6[r0]
                int r1 = r1 + r5
                r6[r0] = r1
                return
        }

        public boolean r(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2, android.graphics.Rect r3, boolean r4) {
                r0 = this;
                r0 = 0
                return r0
        }

        public void s(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2, android.os.Parcelable r3) {
                r0 = this;
                return
        }

        public android.os.Parcelable t(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2) {
                r0 = this;
                android.view.AbsSavedState r0 = android.view.View.BaseSavedState.EMPTY_STATE
                return r0
        }

        public boolean u(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2, android.view.View r3, android.view.View r4, int r5, int r6) {
                r0 = this;
                r0 = 0
                return r0
        }

        public void v(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2, android.view.View r3, int r4) {
                r0 = this;
                return
        }

        public boolean w(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2, android.view.MotionEvent r3) {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    @java.lang.Deprecated
    public @interface d {
        java.lang.Class<? extends androidx.coordinatorlayout.widget.CoordinatorLayout.c> value();
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements android.view.ViewGroup.OnHierarchyChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.coordinatorlayout.widget.CoordinatorLayout f30458a;

        public e(androidx.coordinatorlayout.widget.CoordinatorLayout r1) {
                r0 = this;
                r0.<init>()
                r0.f30458a = r1
                return
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(android.view.View r1, android.view.View r2) {
                r0 = this;
                androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r0.f30458a
                android.view.ViewGroup$OnHierarchyChangeListener r0 = r0.f30442Q
                if (r0 == 0) goto L9
                r0.onChildViewAdded(r1, r2)
            L9:
                return
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(android.view.View r2, android.view.View r3) {
                r1 = this;
                r0 = 2
                androidx.coordinatorlayout.widget.CoordinatorLayout r1 = r1.f30458a
                r1.p(r0)
                android.view.ViewGroup$OnHierarchyChangeListener r1 = r1.f30442Q
                if (r1 == 0) goto Ld
                r1.onChildViewRemoved(r2, r3)
            Ld:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends android.view.ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.coordinatorlayout.widget.CoordinatorLayout.c f30459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f30460b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f30461c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f30462d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f30463e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f30464f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f30465g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f30466h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f30467i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f30468j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public android.view.View f30469k;
        public android.view.View l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f30470m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f30471n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f30472o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f30473p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final android.graphics.Rect f30474q;

        public f() {
                r2 = this;
                r0 = -2
                r2.<init>(r0, r0)
                r0 = 0
                r2.f30460b = r0
                r2.f30461c = r0
                r2.f30462d = r0
                r1 = -1
                r2.f30463e = r1
                r2.f30464f = r1
                r2.f30465g = r0
                r2.f30466h = r0
                android.graphics.Rect r0 = new android.graphics.Rect
                r0.<init>()
                r2.f30474q = r0
                return
        }

        public f(android.content.Context r8, android.util.AttributeSet r9) {
                r7 = this;
                r7.<init>(r8, r9)
                r0 = 0
                r7.f30460b = r0
                r7.f30461c = r0
                r7.f30462d = r0
                r1 = -1
                r7.f30463e = r1
                r7.f30464f = r1
                r7.f30465g = r0
                r7.f30466h = r0
                android.graphics.Rect r2 = new android.graphics.Rect
                r2.<init>()
                r7.f30474q = r2
                int[] r2 = p155h2.a.f59035b
                android.content.res.TypedArray r2 = r8.obtainStyledAttributes(r9, r2)
                int r3 = r2.getInteger(r0, r0)
                r7.f30461c = r3
                r3 = 1
                int r4 = r2.getResourceId(r3, r1)
                r7.f30464f = r4
                r4 = 2
                int r4 = r2.getInteger(r4, r0)
                r7.f30462d = r4
                r4 = 6
                int r1 = r2.getInteger(r4, r1)
                r7.f30463e = r1
                r1 = 5
                int r1 = r2.getInt(r1, r0)
                r7.f30465g = r1
                r1 = 4
                int r1 = r2.getInt(r1, r0)
                r7.f30466h = r1
                r1 = 3
                boolean r4 = r2.hasValue(r1)
                r7.f30460b = r4
                if (r4 == 0) goto Lea
                java.lang.String r1 = r2.getString(r1)
                java.lang.String r4 = androidx.coordinatorlayout.widget.CoordinatorLayout.f30434V
                boolean r4 = android.text.TextUtils.isEmpty(r1)
                if (r4 == 0) goto L61
                r8 = 0
                goto Ldb
            L61:
                java.lang.String r4 = "."
                boolean r4 = r1.startsWith(r4)
                if (r4 == 0) goto L7d
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r5 = r8.getPackageName()
                r4.append(r5)
                r4.append(r1)
                java.lang.String r1 = r4.toString()
                goto La0
            L7d:
                r4 = 46
                int r5 = r1.indexOf(r4)
                if (r5 < 0) goto L86
                goto La0
            L86:
                java.lang.String r5 = androidx.coordinatorlayout.widget.CoordinatorLayout.f30434V
                boolean r6 = android.text.TextUtils.isEmpty(r5)
                if (r6 != 0) goto La0
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
                r6.append(r5)
                r6.append(r4)
                r6.append(r1)
                java.lang.String r1 = r6.toString()
            La0:
                java.lang.ThreadLocal<java.util.Map<java.lang.String, java.lang.reflect.Constructor<androidx.coordinatorlayout.widget.CoordinatorLayout$c>>> r4 = androidx.coordinatorlayout.widget.CoordinatorLayout.f30436a0     // Catch: java.lang.Exception -> Lb3
                java.lang.Object r5 = r4.get()     // Catch: java.lang.Exception -> Lb3
                java.util.Map r5 = (java.util.Map) r5     // Catch: java.lang.Exception -> Lb3
                if (r5 != 0) goto Lb5
                java.util.HashMap r5 = new java.util.HashMap     // Catch: java.lang.Exception -> Lb3
                r5.<init>()     // Catch: java.lang.Exception -> Lb3
                r4.set(r5)     // Catch: java.lang.Exception -> Lb3
                goto Lb5
            Lb3:
                r7 = move-exception
                goto Lde
            Lb5:
                java.lang.Object r4 = r5.get(r1)     // Catch: java.lang.Exception -> Lb3
                java.lang.reflect.Constructor r4 = (java.lang.reflect.Constructor) r4     // Catch: java.lang.Exception -> Lb3
                if (r4 != 0) goto Ld1
                java.lang.ClassLoader r4 = r8.getClassLoader()     // Catch: java.lang.Exception -> Lb3
                java.lang.Class r0 = java.lang.Class.forName(r1, r0, r4)     // Catch: java.lang.Exception -> Lb3
                java.lang.Class<?>[] r4 = androidx.coordinatorlayout.widget.CoordinatorLayout.f30435W     // Catch: java.lang.Exception -> Lb3
                java.lang.reflect.Constructor r4 = r0.getConstructor(r4)     // Catch: java.lang.Exception -> Lb3
                r4.setAccessible(r3)     // Catch: java.lang.Exception -> Lb3
                r5.put(r1, r4)     // Catch: java.lang.Exception -> Lb3
            Ld1:
                java.lang.Object[] r8 = new java.lang.Object[]{r8, r9}     // Catch: java.lang.Exception -> Lb3
                java.lang.Object r8 = r4.newInstance(r8)     // Catch: java.lang.Exception -> Lb3
                androidx.coordinatorlayout.widget.CoordinatorLayout$c r8 = (androidx.coordinatorlayout.widget.CoordinatorLayout.c) r8     // Catch: java.lang.Exception -> Lb3
            Ldb:
                r7.f30459a = r8
                goto Lea
            Lde:
                java.lang.RuntimeException r8 = new java.lang.RuntimeException
                java.lang.String r9 = "Could not inflate Behavior subclass "
                java.lang.String r9 = A.b.e(r9, r1)
                r8.<init>(r9, r7)
                throw r8
            Lea:
                r2.recycle()
                androidx.coordinatorlayout.widget.CoordinatorLayout$c r8 = r7.f30459a
                if (r8 == 0) goto Lf4
                r8.h(r7)
            Lf4:
                return
        }

        public f(android.view.ViewGroup.LayoutParams r2) {
                r1 = this;
                r1.<init>(r2)
                r2 = 0
                r1.f30460b = r2
                r1.f30461c = r2
                r1.f30462d = r2
                r0 = -1
                r1.f30463e = r0
                r1.f30464f = r0
                r1.f30465g = r2
                r1.f30466h = r2
                android.graphics.Rect r2 = new android.graphics.Rect
                r2.<init>()
                r1.f30474q = r2
                return
        }

        public f(android.view.ViewGroup.MarginLayoutParams r2) {
                r1 = this;
                r1.<init>(r2)
                r2 = 0
                r1.f30460b = r2
                r1.f30461c = r2
                r1.f30462d = r2
                r0 = -1
                r1.f30463e = r0
                r1.f30464f = r0
                r1.f30465g = r2
                r1.f30466h = r2
                android.graphics.Rect r2 = new android.graphics.Rect
                r2.<init>()
                r1.f30474q = r2
                return
        }

        public f(androidx.coordinatorlayout.widget.CoordinatorLayout.f r2) {
                r1 = this;
                r1.<init>(r2)
                r2 = 0
                r1.f30460b = r2
                r1.f30461c = r2
                r1.f30462d = r2
                r0 = -1
                r1.f30463e = r0
                r1.f30464f = r0
                r1.f30465g = r2
                r1.f30466h = r2
                android.graphics.Rect r2 = new android.graphics.Rect
                r2.<init>()
                r1.f30474q = r2
                return
        }

        public final boolean a(int r2) {
                r1 = this;
                if (r2 == 0) goto La
                r0 = 1
                if (r2 == r0) goto L7
                r1 = 0
                return r1
            L7:
                boolean r1 = r1.f30472o
                return r1
            La:
                boolean r1 = r1.f30471n
                return r1
        }

        public final void b(androidx.coordinatorlayout.widget.CoordinatorLayout.c r2) {
                r1 = this;
                androidx.coordinatorlayout.widget.CoordinatorLayout$c r0 = r1.f30459a
                if (r0 == r2) goto L13
                if (r0 == 0) goto L9
                r0.k()
            L9:
                r1.f30459a = r2
                r0 = 1
                r1.f30460b = r0
                if (r2 == 0) goto L13
                r2.h(r1)
            L13:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g implements android.view.ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.coordinatorlayout.widget.CoordinatorLayout f30475a;

        public g(androidx.coordinatorlayout.widget.CoordinatorLayout r1) {
                r0 = this;
                r0.<init>()
                r0.f30475a = r1
                return
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
                r1 = this;
                androidx.coordinatorlayout.widget.CoordinatorLayout r1 = r1.f30475a
                r0 = 0
                r1.p(r0)
                r1 = 1
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h extends G2.a {
        public static final android.os.Parcelable.Creator<androidx.coordinatorlayout.widget.CoordinatorLayout.h> CREATOR = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.util.SparseArray<android.os.Parcelable> f30476c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.ClassLoaderCreator<androidx.coordinatorlayout.widget.CoordinatorLayout.h> {
            @Override // android.os.Parcelable.Creator
            public final java.lang.Object createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    androidx.coordinatorlayout.widget.CoordinatorLayout$h r1 = new androidx.coordinatorlayout.widget.CoordinatorLayout$h
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final androidx.coordinatorlayout.widget.CoordinatorLayout.h createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                    r0 = this;
                    androidx.coordinatorlayout.widget.CoordinatorLayout$h r0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$h
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final java.lang.Object[] newArray(int r1) {
                    r0 = this;
                    androidx.coordinatorlayout.widget.CoordinatorLayout$h[] r0 = new androidx.coordinatorlayout.widget.CoordinatorLayout.h[r1]
                    return r0
            }
        }

        static {
                androidx.coordinatorlayout.widget.CoordinatorLayout$h$a r0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$h$a
                r0.<init>()
                androidx.coordinatorlayout.widget.CoordinatorLayout.h.CREATOR = r0
                return
        }

        public h(android.os.Parcel r6, java.lang.ClassLoader r7) {
                r5 = this;
                r5.<init>(r6, r7)
                int r0 = r6.readInt()
                int[] r1 = new int[r0]
                r6.readIntArray(r1)
                android.os.Parcelable[] r6 = r6.readParcelableArray(r7)
                android.util.SparseArray r7 = new android.util.SparseArray
                r7.<init>(r0)
                r5.f30476c = r7
                r7 = 0
            L18:
                if (r7 >= r0) goto L26
                android.util.SparseArray<android.os.Parcelable> r2 = r5.f30476c
                r3 = r1[r7]
                r4 = r6[r7]
                r2.append(r3, r4)
                int r7 = r7 + 1
                goto L18
            L26:
                return
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r6, int r7) {
                r5 = this;
                super.writeToParcel(r6, r7)
                android.util.SparseArray<android.os.Parcelable> r0 = r5.f30476c
                r1 = 0
                if (r0 == 0) goto Ld
                int r0 = r0.size()
                goto Le
            Ld:
                r0 = r1
            Le:
                r6.writeInt(r0)
                int[] r2 = new int[r0]
                android.os.Parcelable[] r3 = new android.os.Parcelable[r0]
            L15:
                if (r1 >= r0) goto L2c
                android.util.SparseArray<android.os.Parcelable> r4 = r5.f30476c
                int r4 = r4.keyAt(r1)
                r2[r1] = r4
                android.util.SparseArray<android.os.Parcelable> r4 = r5.f30476c
                java.lang.Object r4 = r4.valueAt(r1)
                android.os.Parcelable r4 = (android.os.Parcelable) r4
                r3[r1] = r4
                int r1 = r1 + 1
                goto L15
            L2c:
                r6.writeIntArray(r2)
                r6.writeParcelableArray(r3, r7)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class i implements java.util.Comparator<android.view.View> {
        @Override // java.util.Comparator
        public final int compare(android.view.View r1, android.view.View r2) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                android.view.View r2 = (android.view.View) r2
                java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
                float r0 = x2.E.d.g(r1)
                float r1 = x2.E.d.g(r2)
                int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r2 <= 0) goto L14
                r0 = -1
                return r0
            L14:
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 >= 0) goto L1a
                r0 = 1
                return r0
            L1a:
                r0 = 0
                return r0
        }
    }

    static {
            java.lang.Class<androidx.coordinatorlayout.widget.CoordinatorLayout> r0 = androidx.coordinatorlayout.widget.CoordinatorLayout.class
            java.lang.Package r0 = r0.getPackage()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getName()
            goto Le
        Ld:
            r0 = 0
        Le:
            androidx.coordinatorlayout.widget.CoordinatorLayout.f30434V = r0
            androidx.coordinatorlayout.widget.CoordinatorLayout$i r0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$i
            r0.<init>()
            androidx.coordinatorlayout.widget.CoordinatorLayout.f30437b0 = r0
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Class<android.util.AttributeSet> r1 = android.util.AttributeSet.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0, r1}
            androidx.coordinatorlayout.widget.CoordinatorLayout.f30435W = r0
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            androidx.coordinatorlayout.widget.CoordinatorLayout.f30436a0 = r0
            w2.d r0 = new w2.d
            r1 = 12
            r0.<init>(r1)
            androidx.coordinatorlayout.widget.CoordinatorLayout.f30438c0 = r0
            return
    }

    public CoordinatorLayout(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public CoordinatorLayout(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130968999(0x7f0401a7, float:1.7546667E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public CoordinatorLayout(android.content.Context r10, android.util.AttributeSet r11, int r12) {
            r9 = this;
            r0 = 1
            r9.<init>(r10, r11, r12)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r9.f30445a = r1
            i2.a r1 = new i2.a
            r1.<init>()
            r9.f30446b = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r9.f30447c = r1
            r1 = 2
            int[] r2 = new int[r1]
            r9.f30449e = r2
            int[] r1 = new int[r1]
            r9.f30450f = r1
            x2.p r1 = new x2.p
            r1.<init>()
            r9.f30444U = r1
            int[] r4 = p155h2.a.f59034a
            r1 = 0
            if (r12 != 0) goto L37
            r2 = 2132084228(0x7f150604, float:1.980862E38)
            android.content.res.TypedArray r2 = r10.obtainStyledAttributes(r11, r4, r1, r2)
        L35:
            r6 = r2
            goto L3c
        L37:
            android.content.res.TypedArray r2 = r10.obtainStyledAttributes(r11, r4, r12, r1)
            goto L35
        L3c:
            if (r12 != 0) goto L4b
            java.util.WeakHashMap<android.view.View, x2.Q> r12 = p468x2.E.f82782a
            r7 = 0
            r8 = 2132084228(0x7f150604, float:1.980862E38)
            r2 = r9
            r3 = r10
            r5 = r11
            x2.E.i.b(r2, r3, r4, r5, r6, r7, r8)
            goto L55
        L4b:
            r2 = r9
            r3 = r10
            r5 = r11
            java.util.WeakHashMap<android.view.View, x2.Q> r9 = p468x2.E.f82782a
            r8 = 0
            r7 = r12
            x2.E.i.b(r2, r3, r4, r5, r6, r7, r8)
        L55:
            int r9 = r6.getResourceId(r1, r1)
            if (r9 == 0) goto L79
            android.content.res.Resources r10 = r3.getResources()
            int[] r9 = r10.getIntArray(r9)
            r2.f30453j = r9
            android.util.DisplayMetrics r10 = r10.getDisplayMetrics()
            float r10 = r10.density
            int r9 = r9.length
        L6c:
            if (r1 >= r9) goto L79
            int[] r11 = r2.f30453j
            r12 = r11[r1]
            float r12 = (float) r12
            float r12 = r12 * r10
            int r12 = (int) r12
            r11[r1] = r12
            int r1 = r1 + r0
            goto L6c
        L79:
            android.graphics.drawable.Drawable r9 = r6.getDrawable(r0)
            r2.f30441M = r9
            r6.recycle()
            r2.y()
            androidx.coordinatorlayout.widget.CoordinatorLayout$e r9 = new androidx.coordinatorlayout.widget.CoordinatorLayout$e
            r9.<init>(r2)
            super.setOnHierarchyChangeListener(r9)
            java.util.WeakHashMap<android.view.View, x2.Q> r9 = p468x2.E.f82782a
            int r9 = r2.getImportantForAccessibility()
            if (r9 != 0) goto L98
            r2.setImportantForAccessibility(r0)
        L98:
            return
    }

    public static android.graphics.Rect a() {
            w2.d r0 = androidx.coordinatorlayout.widget.CoordinatorLayout.f30438c0
            java.lang.Object r0 = r0.a()
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            if (r0 != 0) goto Lf
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
        Lf:
            return r0
    }

    public static void g(int r6, android.graphics.Rect r7, android.graphics.Rect r8, androidx.coordinatorlayout.widget.CoordinatorLayout.f r9, int r10, int r11) {
            int r0 = r9.f30461c
            if (r0 != 0) goto L6
            r0 = 17
        L6:
            int r0 = android.view.Gravity.getAbsoluteGravity(r0, r6)
            int r9 = r9.f30462d
            r1 = r9 & 7
            if (r1 != 0) goto L14
            r1 = 8388611(0x800003, float:1.1754948E-38)
            r9 = r9 | r1
        L14:
            r1 = r9 & 112(0x70, float:1.57E-43)
            if (r1 != 0) goto L1a
            r9 = r9 | 48
        L1a:
            int r6 = android.view.Gravity.getAbsoluteGravity(r9, r6)
            r9 = r0 & 7
            r0 = r0 & 112(0x70, float:1.57E-43)
            r1 = r6 & 7
            r6 = r6 & 112(0x70, float:1.57E-43)
            r2 = 5
            r3 = 1
            if (r1 == r3) goto L32
            if (r1 == r2) goto L2f
            int r1 = r7.left
            goto L3b
        L2f:
            int r1 = r7.right
            goto L3b
        L32:
            int r1 = r7.left
            int r4 = r7.width()
            int r4 = r4 / 2
            int r1 = r1 + r4
        L3b:
            r4 = 80
            r5 = 16
            if (r6 == r5) goto L49
            if (r6 == r4) goto L46
            int r6 = r7.top
            goto L52
        L46:
            int r6 = r7.bottom
            goto L52
        L49:
            int r6 = r7.top
            int r7 = r7.height()
            int r7 = r7 / 2
            int r6 = r6 + r7
        L52:
            if (r9 == r3) goto L58
            if (r9 == r2) goto L5b
            int r1 = r1 - r10
            goto L5b
        L58:
            int r7 = r10 / 2
            int r1 = r1 - r7
        L5b:
            if (r0 == r5) goto L61
            if (r0 == r4) goto L64
            int r6 = r6 - r11
            goto L64
        L61:
            int r7 = r11 / 2
            int r6 = r6 - r7
        L64:
            int r10 = r10 + r1
            int r11 = r11 + r6
            r8.set(r1, r6, r10, r11)
            return
    }

    public static androidx.coordinatorlayout.widget.CoordinatorLayout.f h(android.view.View r5) {
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r0
            boolean r1 = r0.f30460b
            if (r1 != 0) goto L53
            boolean r1 = r5 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.b
            r2 = 1
            if (r1 == 0) goto L1b
            androidx.coordinatorlayout.widget.CoordinatorLayout$b r5 = (androidx.coordinatorlayout.widget.CoordinatorLayout.b) r5
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r5 = r5.getBehavior()
            r0.b(r5)
            r0.f30460b = r2
            return r0
        L1b:
            java.lang.Class r5 = r5.getClass()
            r1 = 0
        L20:
            if (r5 == 0) goto L31
            java.lang.Class<androidx.coordinatorlayout.widget.CoordinatorLayout$d> r1 = androidx.coordinatorlayout.widget.CoordinatorLayout.d.class
            java.lang.annotation.Annotation r1 = r5.getAnnotation(r1)
            androidx.coordinatorlayout.widget.CoordinatorLayout$d r1 = (androidx.coordinatorlayout.widget.CoordinatorLayout.d) r1
            if (r1 != 0) goto L31
            java.lang.Class r5 = r5.getSuperclass()
            goto L20
        L31:
            if (r1 == 0) goto L51
            java.lang.Class r5 = r1.value()     // Catch: java.lang.Exception -> L4a
            r3 = 0
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> L4a
            java.lang.reflect.Constructor r5 = r5.getDeclaredConstructor(r4)     // Catch: java.lang.Exception -> L4a
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L4a
            java.lang.Object r5 = r5.newInstance(r3)     // Catch: java.lang.Exception -> L4a
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r5 = (androidx.coordinatorlayout.widget.CoordinatorLayout.c) r5     // Catch: java.lang.Exception -> L4a
            r0.b(r5)     // Catch: java.lang.Exception -> L4a
            goto L51
        L4a:
            java.lang.Class r5 = r1.value()
            r5.getClass()
        L51:
            r0.f30460b = r2
        L53:
            return r0
    }

    public static void w(android.view.View r3, int r4) {
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r0
            int r1 = r0.f30467i
            if (r1 == r4) goto L13
            int r1 = r4 - r1
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            r3.offsetLeftAndRight(r1)
            r0.f30467i = r4
        L13:
            return
    }

    public static void x(android.view.View r3, int r4) {
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r0
            int r1 = r0.f30468j
            if (r1 == r4) goto L13
            int r1 = r4 - r1
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            r3.offsetTopAndBottom(r1)
            r0.f30468j = r4
        L13:
            return
    }

    public final void b(androidx.coordinatorlayout.widget.CoordinatorLayout.f r6, android.graphics.Rect r7, int r8, int r9) {
            r5 = this;
            int r0 = r5.getWidth()
            int r1 = r5.getHeight()
            int r2 = r5.getPaddingLeft()
            int r3 = r6.leftMargin
            int r2 = r2 + r3
            int r3 = r7.left
            int r4 = r5.getPaddingRight()
            int r0 = r0 - r4
            int r0 = r0 - r8
            int r4 = r6.rightMargin
            int r0 = r0 - r4
            int r0 = java.lang.Math.min(r3, r0)
            int r0 = java.lang.Math.max(r2, r0)
            int r2 = r5.getPaddingTop()
            int r3 = r6.topMargin
            int r2 = r2 + r3
            int r3 = r7.top
            int r5 = r5.getPaddingBottom()
            int r1 = r1 - r5
            int r1 = r1 - r9
            int r5 = r6.bottomMargin
            int r1 = r1 - r5
            int r5 = java.lang.Math.min(r3, r1)
            int r5 = java.lang.Math.max(r2, r5)
            int r8 = r8 + r0
            int r9 = r9 + r5
            r7.set(r0, r5, r8, r9)
            return
    }

    public final void c(android.view.View r5) {
            r4 = this;
            i2.a r0 = r4.f30446b
            java.lang.Object r0 = r0.f59552b
            F.b0 r0 = (F.b0) r0
            java.lang.Object r0 = r0.get(r5)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L31
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L31
            r1 = 0
        L15:
            int r2 = r0.size()
            if (r1 >= r2) goto L31
            java.lang.Object r2 = r0.get(r1)
            android.view.View r2 = (android.view.View) r2
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r3
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r3 = r3.f30459a
            if (r3 == 0) goto L2e
            r3.i(r4, r2, r5)
        L2e:
            int r1 = r1 + 1
            goto L15
        L31:
            return
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(android.view.ViewGroup.LayoutParams r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
            if (r0 == 0) goto Lc
            boolean r1 = super.checkLayoutParams(r2)
            if (r1 == 0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    public final void d(android.view.View r3, android.graphics.Rect r4, boolean r5) {
            r2 = this;
            boolean r0 = r3.isLayoutRequested()
            if (r0 != 0) goto L29
            int r0 = r3.getVisibility()
            r1 = 8
            if (r0 != r1) goto Lf
            goto L29
        Lf:
            if (r5 == 0) goto L15
            r2.f(r4, r3)
            return
        L15:
            int r2 = r3.getLeft()
            int r5 = r3.getTop()
            int r0 = r3.getRight()
            int r3 = r3.getBottom()
            r4.set(r2, r5, r0, r3)
            return
        L29:
            r4.setEmpty()
            return
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(android.graphics.Canvas r17, android.view.View r18, long r19) {
            r16 = this;
            r0 = r16
            android.view.ViewGroup$LayoutParams r1 = r18.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r1 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r1
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r2 = r1.f30459a
            if (r2 == 0) goto L95
            r3 = r18
            float r2 = r2.f(r3)
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 <= 0) goto L92
            android.graphics.Paint r4 = r0.f30448d
            if (r4 != 0) goto L22
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>()
            r0.f30448d = r4
        L22:
            android.graphics.Paint r4 = r0.f30448d
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r1 = r1.f30459a
            r1.getClass()
            r1 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r4.setColor(r1)
            android.graphics.Paint r1 = r0.f30448d
            r4 = 1132396544(0x437f0000, float:255.0)
            float r2 = r2 * r4
            int r2 = java.lang.Math.round(r2)
            if (r2 >= 0) goto L3b
            r2 = 0
            goto L40
        L3b:
            r4 = 255(0xff, float:3.57E-43)
            if (r2 <= r4) goto L40
            r2 = r4
        L40:
            r1.setAlpha(r2)
            int r1 = r17.save()
            boolean r2 = r3.isOpaque()
            if (r2 == 0) goto L68
            int r2 = r3.getLeft()
            float r5 = (float) r2
            int r2 = r3.getTop()
            float r6 = (float) r2
            int r2 = r3.getRight()
            float r7 = (float) r2
            int r2 = r3.getBottom()
            float r8 = (float) r2
            android.graphics.Region$Op r9 = android.graphics.Region.Op.DIFFERENCE
            r4 = r17
            r4.clipRect(r5, r6, r7, r8, r9)
        L68:
            int r2 = r0.getPaddingLeft()
            float r11 = (float) r2
            int r2 = r0.getPaddingTop()
            float r12 = (float) r2
            int r2 = r0.getWidth()
            int r4 = r0.getPaddingRight()
            int r2 = r2 - r4
            float r13 = (float) r2
            int r2 = r0.getHeight()
            int r4 = r0.getPaddingBottom()
            int r2 = r2 - r4
            float r14 = (float) r2
            android.graphics.Paint r15 = r0.f30448d
            r10 = r17
            r10.drawRect(r11, r12, r13, r14, r15)
            r4 = r10
            r4.restoreToCount(r1)
            goto L99
        L92:
            r4 = r17
            goto L99
        L95:
            r4 = r17
            r3 = r18
        L99:
            boolean r0 = super.drawChild(r17, r18, r19)
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
            r3 = this;
            super.drawableStateChanged()
            int[] r0 = r3.getDrawableState()
            android.graphics.drawable.Drawable r1 = r3.f30441M
            if (r1 == 0) goto L16
            boolean r2 = r1.isStateful()
            if (r2 == 0) goto L16
            boolean r0 = r1.setState(r0)
            goto L17
        L16:
            r0 = 0
        L17:
            if (r0 == 0) goto L1c
            r3.invalidate()
        L1c:
            return
    }

    public final java.util.List<android.view.View> e(android.view.View r5) {
            r4 = this;
            i2.a r4 = r4.f30446b
            java.lang.Object r4 = r4.f59552b
            F.b0 r4 = (F.b0) r4
            int r0 = r4.f3590c
            r1 = 0
            r2 = 0
        La:
            if (r2 >= r0) goto L2b
            java.lang.Object r3 = r4.l(r2)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            if (r3 == 0) goto L28
            boolean r3 = r3.contains(r5)
            if (r3 == 0) goto L28
            if (r1 != 0) goto L21
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L21:
            java.lang.Object r3 = r4.h(r2)
            r1.add(r3)
        L28:
            int r2 = r2 + 1
            goto La
        L2b:
            if (r1 != 0) goto L30
            java.util.List r4 = java.util.Collections.EMPTY_LIST
            return r4
        L30:
            return r1
    }

    public final void f(android.graphics.Rect r4, android.view.View r5) {
            r3 = this;
            java.lang.ThreadLocal<android.graphics.Matrix> r0 = p174i2.b.f59555a
            int r0 = r5.getWidth()
            int r1 = r5.getHeight()
            r2 = 0
            r4.set(r2, r2, r0, r1)
            java.lang.ThreadLocal<android.graphics.Matrix> r0 = p174i2.b.f59555a
            java.lang.Object r1 = r0.get()
            android.graphics.Matrix r1 = (android.graphics.Matrix) r1
            if (r1 != 0) goto L21
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            r0.set(r1)
            goto L24
        L21:
            r1.reset()
        L24:
            p174i2.b.a(r3, r5, r1)
            java.lang.ThreadLocal<android.graphics.RectF> r3 = p174i2.b.f59556b
            java.lang.Object r5 = r3.get()
            android.graphics.RectF r5 = (android.graphics.RectF) r5
            if (r5 != 0) goto L39
            android.graphics.RectF r5 = new android.graphics.RectF
            r5.<init>()
            r3.set(r5)
        L39:
            r5.set(r4)
            r1.mapRect(r5)
            float r3 = r5.left
            r0 = 1056964608(0x3f000000, float:0.5)
            float r3 = r3 + r0
            int r3 = (int) r3
            float r1 = r5.top
            float r1 = r1 + r0
            int r1 = (int) r1
            float r2 = r5.right
            float r2 = r2 + r0
            int r2 = (int) r2
            float r5 = r5.bottom
            float r5 = r5 + r0
            int r5 = (int) r5
            r4.set(r3, r1, r2, r5)
            return
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateDefaultLayoutParams() {
            r0 = this;
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$f
            r0.<init>()
            return r0
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.util.AttributeSet r2) {
            r1 = this;
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$f
            android.content.Context r1 = r1.getContext()
            r0.<init>(r1, r2)
            return r0
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams r1) {
            r0 = this;
            boolean r0 = r1 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
            if (r0 == 0) goto Lc
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$f
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r1 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r1
            r0.<init>(r1)
            return r0
        Lc:
            boolean r0 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L18
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$f
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            r0.<init>(r1)
            return r0
        L18:
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$f
            r0.<init>(r1)
            return r0
    }

    public final java.util.List<android.view.View> getDependencySortedChildren() {
            r0 = this;
            r0.u()
            java.util.ArrayList r0 = r0.f30445a
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            return r0
    }

    public final p468x2.V getLastWindowInsets() {
            r0 = this;
            x2.V r0 = r0.f30439H
            return r0
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
            r1 = this;
            x2.p r1 = r1.f30444U
            int r0 = r1.f82877a
            int r1 = r1.f82878b
            r1 = r1 | r0
            return r1
    }

    public android.graphics.drawable.Drawable getStatusBarBackground() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f30441M
            return r0
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
            r2 = this;
            int r0 = super.getSuggestedMinimumHeight()
            int r1 = r2.getPaddingTop()
            int r2 = r2.getPaddingBottom()
            int r2 = r2 + r1
            int r2 = java.lang.Math.max(r0, r2)
            return r2
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
            r2 = this;
            int r0 = super.getSuggestedMinimumWidth()
            int r1 = r2.getPaddingLeft()
            int r2 = r2.getPaddingRight()
            int r2 = r2 + r1
            int r2 = java.lang.Math.max(r0, r2)
            return r2
    }

    @Override // p468x2.InterfaceC6770n
    public final void i(android.view.View r2, android.view.View r3, int r4, int r5) {
            r1 = this;
            r2 = 1
            x2.p r0 = r1.f30444U
            if (r5 != r2) goto L8
            r0.f82878b = r4
            goto La
        L8:
            r0.f82877a = r4
        La:
            r1.l = r3
            int r2 = r1.getChildCount()
            r3 = 0
        L11:
            if (r3 >= r2) goto L23
            android.view.View r4 = r1.getChildAt(r3)
            android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r4
            r4.getClass()
            int r3 = r3 + 1
            goto L11
        L23:
            return
    }

    @Override // p468x2.InterfaceC6770n
    public void j(android.view.View r8, int r9) {
            r7 = this;
            r0 = 0
            r1 = 1
            x2.p r2 = r7.f30444U
            if (r9 != r1) goto L9
            r2.f82878b = r0
            goto Lb
        L9:
            r2.f82877a = r0
        Lb:
            int r2 = r7.getChildCount()
            r3 = r0
        L10:
            if (r3 >= r2) goto L39
            android.view.View r4 = r7.getChildAt(r3)
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r5 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r5
            boolean r6 = r5.a(r9)
            if (r6 != 0) goto L23
            goto L36
        L23:
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r6 = r5.f30459a
            if (r6 == 0) goto L2a
            r6.v(r7, r4, r8, r9)
        L2a:
            if (r9 == 0) goto L32
            if (r9 == r1) goto L2f
            goto L34
        L2f:
            r5.f30472o = r0
            goto L34
        L32:
            r5.f30471n = r0
        L34:
            r5.f30473p = r0
        L36:
            int r3 = r3 + 1
            goto L10
        L39:
            r8 = 0
            r7.l = r8
            return
    }

    @Override // p468x2.InterfaceC6770n
    public void k(android.view.View r15, int r16, int r17, int[] r18, int r19) {
            r14 = this;
            int r8 = r14.getChildCount()
            r9 = 0
            r0 = r9
            r10 = r0
            r11 = r10
            r12 = r11
        L9:
            r13 = 1
            if (r10 >= r8) goto L62
            android.view.View r2 = r14.getChildAt(r10)
            int r3 = r2.getVisibility()
            r4 = 8
            if (r3 != r4) goto L19
            goto L5f
        L19:
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r3
            r7 = r19
            boolean r4 = r3.a(r7)
            if (r4 != 0) goto L28
            goto L5f
        L28:
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r3 = r3.f30459a
            if (r3 == 0) goto L5f
            int[] r6 = r14.f30449e
            r6[r9] = r9
            r6[r13] = r9
            r1 = r14
            r4 = r16
            r5 = r17
            r0 = r3
            r3 = r15
            r0.p(r1, r2, r3, r4, r5, r6, r7)
            if (r16 <= 0) goto L46
            r0 = r6[r9]
            int r0 = java.lang.Math.max(r11, r0)
        L44:
            r11 = r0
            goto L4d
        L46:
            r0 = r6[r9]
            int r0 = java.lang.Math.min(r11, r0)
            goto L44
        L4d:
            if (r17 <= 0) goto L57
            r0 = r6[r13]
            int r0 = java.lang.Math.max(r12, r0)
        L55:
            r12 = r0
            goto L5e
        L57:
            r0 = r6[r13]
            int r0 = java.lang.Math.min(r12, r0)
            goto L55
        L5e:
            r0 = r13
        L5f:
            int r10 = r10 + 1
            goto L9
        L62:
            r18[r9] = r11
            r18[r13] = r12
            if (r0 == 0) goto L6b
            r14.p(r13)
        L6b:
            return
    }

    public final boolean l(android.view.View r3, int r4, int r5) {
            r2 = this;
            w2.d r0 = androidx.coordinatorlayout.widget.CoordinatorLayout.f30438c0
            android.graphics.Rect r1 = a()
            r2.f(r1, r3)
            boolean r2 = r1.contains(r4, r5)     // Catch: java.lang.Throwable -> L14
            r1.setEmpty()
            r0.b(r1)
            return r2
        L14:
            r2 = move-exception
            r1.setEmpty()
            r0.b(r1)
            throw r2
    }

    @Override // p468x2.InterfaceC6771o
    public void m(android.view.View r15, int r16, int r17, int r18, int r19, int r20, int[] r21) {
            r14 = this;
            int r15 = r14.getChildCount()
            r0 = 0
            r1 = r0
            r2 = r1
            r3 = r2
            r4 = r3
        L9:
            r5 = 1
            if (r1 >= r15) goto L60
            android.view.View r8 = r14.getChildAt(r1)
            int r6 = r8.getVisibility()
            r7 = 8
            if (r6 != r7) goto L1b
            r13 = r20
            goto L5d
        L1b:
            android.view.ViewGroup$LayoutParams r6 = r8.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r6
            r13 = r20
            boolean r7 = r6.a(r13)
            if (r7 != 0) goto L2a
            goto L5d
        L2a:
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r6 = r6.f30459a
            if (r6 == 0) goto L5d
            int[] r12 = r14.f30449e
            r12[r0] = r0
            r12[r5] = r0
            r7 = r14
            r9 = r17
            r10 = r18
            r11 = r19
            r6.q(r7, r8, r9, r10, r11, r12)
            if (r18 <= 0) goto L47
            r4 = r12[r0]
            int r2 = java.lang.Math.max(r2, r4)
            goto L4d
        L47:
            r4 = r12[r0]
            int r2 = java.lang.Math.min(r2, r4)
        L4d:
            if (r19 <= 0) goto L56
            r4 = r12[r5]
            int r3 = java.lang.Math.max(r3, r4)
            goto L5c
        L56:
            r4 = r12[r5]
            int r3 = java.lang.Math.min(r3, r4)
        L5c:
            r4 = r5
        L5d:
            int r1 = r1 + 1
            goto L9
        L60:
            r15 = r21[r0]
            int r15 = r15 + r2
            r21[r0] = r15
            r15 = r21[r5]
            int r15 = r15 + r3
            r21[r5] = r15
            if (r4 == 0) goto L6f
            r14.p(r5)
        L6f:
            return
    }

    @Override // p468x2.InterfaceC6770n
    public void n(android.view.View r9, int r10, int r11, int r12, int r13, int r14) {
            r8 = this;
            r6 = 0
            int[] r7 = r8.f30450f
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r0.m(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    @Override // p468x2.InterfaceC6770n
    public boolean o(android.view.View r14, android.view.View r15, int r16, int r17) {
            r13 = this;
            int r7 = r13.getChildCount()
            r8 = 0
            r9 = r8
            r10 = r9
        L7:
            if (r9 >= r7) goto L4a
            android.view.View r2 = r13.getChildAt(r9)
            int r0 = r2.getVisibility()
            r1 = 8
            if (r0 != r1) goto L18
            r6 = r17
            goto L47
        L18:
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            r11 = r0
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r11 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r11
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r0 = r11.f30459a
            r12 = 1
            if (r0 == 0) goto L3b
            r1 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            boolean r0 = r0.u(r1, r2, r3, r4, r5, r6)
            r10 = r10 | r0
            if (r6 == 0) goto L38
            if (r6 == r12) goto L35
            goto L47
        L35:
            r11.f30472o = r0
            goto L47
        L38:
            r11.f30471n = r0
            goto L47
        L3b:
            r6 = r17
            if (r6 == 0) goto L45
            if (r6 == r12) goto L42
            goto L47
        L42:
            r11.f30472o = r8
            goto L47
        L45:
            r11.f30471n = r8
        L47:
            int r9 = r9 + 1
            goto L7
        L4a:
            return r10
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r2 = this;
            super.onAttachedToWindow()
            r2.v()
            boolean r0 = r2.f30456y
            if (r0 == 0) goto L1e
            androidx.coordinatorlayout.widget.CoordinatorLayout$g r0 = r2.f30455x
            if (r0 != 0) goto L15
            androidx.coordinatorlayout.widget.CoordinatorLayout$g r0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$g
            r0.<init>(r2)
            r2.f30455x = r0
        L15:
            android.view.ViewTreeObserver r0 = r2.getViewTreeObserver()
            androidx.coordinatorlayout.widget.CoordinatorLayout$g r1 = r2.f30455x
            r0.addOnPreDrawListener(r1)
        L1e:
            x2.V r0 = r2.f30439H
            if (r0 != 0) goto L2d
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            boolean r0 = r2.getFitsSystemWindows()
            if (r0 == 0) goto L2d
            x2.E.c.b(r2)
        L2d:
            r0 = 1
            r2.f30452h = r0
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r2 = this;
            super.onDetachedFromWindow()
            r2.v()
            boolean r0 = r2.f30456y
            if (r0 == 0) goto L17
            androidx.coordinatorlayout.widget.CoordinatorLayout$g r0 = r2.f30455x
            if (r0 == 0) goto L17
            android.view.ViewTreeObserver r0 = r2.getViewTreeObserver()
            androidx.coordinatorlayout.widget.CoordinatorLayout$g r1 = r2.f30455x
            r0.removeOnPreDrawListener(r1)
        L17:
            android.view.View r0 = r2.l
            if (r0 == 0) goto L1e
            r2.onStopNestedScroll(r0)
        L1e:
            r0 = 0
            r2.f30452h = r0
            return
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r5) {
            r4 = this;
            super.onDraw(r5)
            boolean r0 = r4.f30440L
            if (r0 == 0) goto L26
            android.graphics.drawable.Drawable r0 = r4.f30441M
            if (r0 == 0) goto L26
            x2.V r0 = r4.f30439H
            r1 = 0
            if (r0 == 0) goto L15
            int r0 = r0.d()
            goto L16
        L15:
            r0 = r1
        L16:
            if (r0 <= 0) goto L26
            android.graphics.drawable.Drawable r2 = r4.f30441M
            int r3 = r4.getWidth()
            r2.setBounds(r1, r1, r3, r0)
            android.graphics.drawable.Drawable r4 = r4.f30441M
            r4.draw(r5)
        L26:
            return
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r3) {
            r2 = this;
            int r0 = r3.getActionMasked()
            if (r0 != 0) goto L9
            r2.v()
        L9:
            r1 = 0
            boolean r3 = r2.t(r3, r1)
            r1 = 1
            if (r0 == r1) goto L16
            r1 = 3
            if (r0 != r1) goto L15
            goto L16
        L15:
            return r3
        L16:
            r0 = 0
            r2.f30454k = r0
            r2.v()
            return r3
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
            r2 = this;
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            int r3 = r2.getLayoutDirection()
            java.util.ArrayList r4 = r2.f30445a
            int r5 = r4.size()
            r6 = 0
        Ld:
            if (r6 >= r5) goto L34
            java.lang.Object r7 = r4.get(r6)
            android.view.View r7 = (android.view.View) r7
            int r0 = r7.getVisibility()
            r1 = 8
            if (r0 != r1) goto L1e
            goto L31
        L1e:
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r0
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r0 = r0.f30459a
            if (r0 == 0) goto L2e
            boolean r0 = r0.m(r2, r7, r3)
            if (r0 != 0) goto L31
        L2e:
            r2.q(r7, r3)
        L31:
            int r6 = r6 + 1
            goto Ld
        L34:
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r27, int r28) {
            r26 = this;
            r0 = r26
            r6 = 1
            r0.u()
            int r1 = r0.getChildCount()
            r7 = 0
            r2 = r7
        Lc:
            if (r2 >= r1) goto L31
            android.view.View r3 = r0.getChildAt(r2)
            i2.a r4 = r0.f30446b
            java.lang.Object r4 = r4.f59552b
            F.b0 r4 = (F.b0) r4
            int r5 = r4.f3590c
            r8 = r7
        L1b:
            if (r8 >= r5) goto L2f
            java.lang.Object r9 = r4.l(r8)
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            if (r9 == 0) goto L2d
            boolean r9 = r9.contains(r3)
            if (r9 == 0) goto L2d
            r1 = r6
            goto L32
        L2d:
            int r8 = r8 + r6
            goto L1b
        L2f:
            int r2 = r2 + r6
            goto Lc
        L31:
            r1 = r7
        L32:
            boolean r2 = r0.f30456y
            if (r1 == r2) goto L66
            if (r1 == 0) goto L53
            boolean r1 = r0.f30452h
            if (r1 == 0) goto L50
            androidx.coordinatorlayout.widget.CoordinatorLayout$g r1 = r0.f30455x
            if (r1 != 0) goto L47
            androidx.coordinatorlayout.widget.CoordinatorLayout$g r1 = new androidx.coordinatorlayout.widget.CoordinatorLayout$g
            r1.<init>(r0)
            r0.f30455x = r1
        L47:
            android.view.ViewTreeObserver r1 = r0.getViewTreeObserver()
            androidx.coordinatorlayout.widget.CoordinatorLayout$g r2 = r0.f30455x
            r1.addOnPreDrawListener(r2)
        L50:
            r0.f30456y = r6
            goto L66
        L53:
            boolean r1 = r0.f30452h
            if (r1 == 0) goto L64
            androidx.coordinatorlayout.widget.CoordinatorLayout$g r1 = r0.f30455x
            if (r1 == 0) goto L64
            android.view.ViewTreeObserver r1 = r0.getViewTreeObserver()
            androidx.coordinatorlayout.widget.CoordinatorLayout$g r2 = r0.f30455x
            r1.removeOnPreDrawListener(r2)
        L64:
            r0.f30456y = r7
        L66:
            int r8 = r0.getPaddingLeft()
            int r1 = r0.getPaddingTop()
            int r9 = r0.getPaddingRight()
            int r2 = r0.getPaddingBottom()
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            int r10 = r0.getLayoutDirection()
            if (r10 != r6) goto L80
            r11 = r6
            goto L81
        L80:
            r11 = r7
        L81:
            int r12 = android.view.View.MeasureSpec.getMode(r27)
            int r13 = android.view.View.MeasureSpec.getSize(r27)
            int r14 = android.view.View.MeasureSpec.getMode(r28)
            int r15 = android.view.View.MeasureSpec.getSize(r28)
            int r16 = r8 + r9
            int r17 = r1 + r2
            int r1 = r0.getSuggestedMinimumWidth()
            int r2 = r0.getSuggestedMinimumHeight()
            x2.V r3 = r0.f30439H
            if (r3 == 0) goto Laa
            boolean r3 = r0.getFitsSystemWindows()
            if (r3 == 0) goto Laa
            r18 = r6
            goto Lac
        Laa:
            r18 = r7
        Lac:
            java.util.ArrayList r3 = r0.f30445a
            int r4 = r3.size()
            r19 = r6
            r5 = r7
            r6 = r5
        Lb6:
            if (r5 >= r4) goto L1ed
            java.lang.Object r20 = r3.get(r5)
            android.view.View r20 = (android.view.View) r20
            int r7 = r20.getVisibility()
            r22 = r1
            r1 = 8
            if (r7 != r1) goto Ld8
            r24 = r3
            r20 = r4
            r23 = r8
            r25 = r9
            r1 = r22
            r21 = 0
            r22 = r5
            goto L1df
        Ld8:
            android.view.ViewGroup$LayoutParams r1 = r20.getLayoutParams()
            r7 = r1
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r7 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r7
            int r1 = r7.f30463e
            if (r1 < 0) goto L136
            if (r12 == 0) goto L136
            r23 = r2
            int[] r2 = r0.f30453j
            if (r2 != 0) goto Lf2
            r0.toString()
            r24 = r3
        Lf0:
            r1 = 0
            goto L101
        Lf2:
            r24 = r3
            if (r1 < 0) goto Lfd
            int r3 = r2.length
            if (r1 < r3) goto Lfa
            goto Lfd
        Lfa:
            r1 = r2[r1]
            goto L101
        Lfd:
            r0.toString()
            goto Lf0
        L101:
            int r2 = r7.f30461c
            if (r2 != 0) goto L108
            r2 = 8388661(0x800035, float:1.1755018E-38)
        L108:
            int r2 = android.view.Gravity.getAbsoluteGravity(r2, r10)
            r2 = r2 & 7
            r3 = 3
            if (r2 != r3) goto L113
            if (r11 == 0) goto L118
        L113:
            r3 = 5
            if (r2 != r3) goto L123
            if (r11 == 0) goto L123
        L118:
            int r2 = r13 - r9
            int r2 = r2 - r1
            r1 = 0
            int r2 = java.lang.Math.max(r1, r2)
            r3 = r2
            r2 = r1
            goto L13c
        L123:
            if (r2 != r3) goto L127
            if (r11 == 0) goto L12c
        L127:
            r3 = 3
            if (r2 != r3) goto L134
            if (r11 == 0) goto L134
        L12c:
            int r1 = r1 - r8
            r2 = 0
            int r1 = java.lang.Math.max(r2, r1)
            r3 = r1
            goto L13c
        L134:
            r2 = 0
            goto L13b
        L136:
            r23 = r2
            r24 = r3
            goto L134
        L13b:
            r3 = r2
        L13c:
            if (r18 == 0) goto L16e
            boolean r1 = r20.getFitsSystemWindows()
            if (r1 != 0) goto L16e
            x2.V r1 = r0.f30439H
            int r1 = r1.b()
            x2.V r2 = r0.f30439H
            int r2 = r2.c()
            int r2 = r2 + r1
            x2.V r1 = r0.f30439H
            int r1 = r1.d()
            r25 = r1
            x2.V r1 = r0.f30439H
            int r1 = r1.a()
            int r1 = r1 + r25
            int r2 = r13 - r2
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r12)
            int r1 = r15 - r1
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r14)
            goto L172
        L16e:
            r2 = r27
            r1 = r28
        L172:
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r0 = r7.f30459a
            if (r0 == 0) goto L19c
            r21 = r3
            r3 = r2
            r2 = r20
            r20 = r4
            r4 = r21
            r21 = 0
            r25 = r9
            r9 = r23
            r23 = r8
            r8 = r22
            r22 = r5
            r5 = r1
            r1 = r26
            boolean r0 = r0.n(r1, r2, r3, r4, r5)
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = r5
            if (r0 != 0) goto L199
            goto L1af
        L199:
            r0 = r26
            goto L1b5
        L19c:
            r21 = r4
            r4 = r1
            r1 = r20
            r20 = r21
            r25 = r9
            r9 = r23
            r21 = 0
            r23 = r8
            r8 = r22
            r22 = r5
        L1af:
            r5 = 0
            r0 = r26
            r0.measureChildWithMargins(r1, r2, r3, r4, r5)
        L1b5:
            int r2 = r1.getMeasuredWidth()
            int r2 = r2 + r16
            int r3 = r7.leftMargin
            int r2 = r2 + r3
            int r3 = r7.rightMargin
            int r2 = r2 + r3
            int r2 = java.lang.Math.max(r8, r2)
            int r3 = r1.getMeasuredHeight()
            int r3 = r3 + r17
            int r4 = r7.topMargin
            int r3 = r3 + r4
            int r4 = r7.bottomMargin
            int r3 = r3 + r4
            int r3 = java.lang.Math.max(r9, r3)
            int r1 = r1.getMeasuredState()
            int r6 = android.view.View.combineMeasuredStates(r6, r1)
            r1 = r2
            r2 = r3
        L1df:
            int r5 = r22 + 1
            r4 = r20
            r7 = r21
            r8 = r23
            r3 = r24
            r9 = r25
            goto Lb6
        L1ed:
            r8 = r1
            r9 = r2
            r1 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1 = r1 & r6
            r2 = r27
            int r1 = android.view.View.resolveSizeAndState(r8, r2, r1)
            int r2 = r6 << 16
            r3 = r28
            int r2 = android.view.View.resolveSizeAndState(r9, r3, r2)
            r0.setMeasuredDimension(r1, r2)
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(android.view.View r3, float r4, float r5, boolean r6) {
            r2 = this;
            int r3 = r2.getChildCount()
            r4 = 0
            r5 = r4
        L6:
            if (r5 >= r3) goto L27
            android.view.View r6 = r2.getChildAt(r5)
            int r0 = r6.getVisibility()
            r1 = 8
            if (r0 != r1) goto L15
            goto L24
        L15:
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r6
            boolean r0 = r6.a(r4)
            if (r0 != 0) goto L22
            goto L24
        L22:
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r6 = r6.f30459a
        L24:
            int r5 = r5 + 1
            goto L6
        L27:
            return r4
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(android.view.View r6, float r7, float r8) {
            r5 = this;
            int r7 = r5.getChildCount()
            r8 = 0
            r0 = r8
            r1 = r0
        L7:
            if (r0 >= r7) goto L2f
            android.view.View r2 = r5.getChildAt(r0)
            int r3 = r2.getVisibility()
            r4 = 8
            if (r3 != r4) goto L16
            goto L2c
        L16:
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r2 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r2
            boolean r3 = r2.a(r8)
            if (r3 != 0) goto L23
            goto L2c
        L23:
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r2 = r2.f30459a
            if (r2 == 0) goto L2c
            boolean r2 = r2.o(r6)
            r1 = r1 | r2
        L2c:
            int r0 = r0 + 1
            goto L7
        L2f:
            return r1
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(android.view.View r7, int r8, int r9, int[] r10) {
            r6 = this;
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.k(r1, r2, r3, r4, r5)
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(android.view.View r8, int r9, int r10, int r11, int r12) {
            r7 = this;
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.n(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(android.view.View r2, android.view.View r3, int r4) {
            r1 = this;
            r0 = 0
            r1.i(r2, r3, r4, r0)
            return
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(android.os.Parcelable r7) {
            r6 = this;
            boolean r0 = r7 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.h
            if (r0 != 0) goto L8
            super.onRestoreInstanceState(r7)
            return
        L8:
            androidx.coordinatorlayout.widget.CoordinatorLayout$h r7 = (androidx.coordinatorlayout.widget.CoordinatorLayout.h) r7
            android.os.Parcelable r0 = r7.f4542a
            super.onRestoreInstanceState(r0)
            android.util.SparseArray<android.os.Parcelable> r7 = r7.f30476c
            int r0 = r6.getChildCount()
            r1 = 0
        L16:
            if (r1 >= r0) goto L39
            android.view.View r2 = r6.getChildAt(r1)
            int r3 = r2.getId()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r4 = h(r2)
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r4 = r4.f30459a
            r5 = -1
            if (r3 == r5) goto L36
            if (r4 == 0) goto L36
            java.lang.Object r3 = r7.get(r3)
            android.os.Parcelable r3 = (android.os.Parcelable) r3
            if (r3 == 0) goto L36
            r4.s(r6, r2, r3)
        L36:
            int r1 = r1 + 1
            goto L16
        L39:
            return
    }

    @Override // android.view.View
    public final android.os.Parcelable onSaveInstanceState() {
            r8 = this;
            androidx.coordinatorlayout.widget.CoordinatorLayout$h r0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$h
            android.os.Parcelable r1 = super.onSaveInstanceState()
            r0.<init>(r1)
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            int r2 = r8.getChildCount()
            r3 = 0
        L13:
            if (r3 >= r2) goto L36
            android.view.View r4 = r8.getChildAt(r3)
            int r5 = r4.getId()
            android.view.ViewGroup$LayoutParams r6 = r4.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r6
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r6 = r6.f30459a
            r7 = -1
            if (r5 == r7) goto L33
            if (r6 == 0) goto L33
            android.os.Parcelable r4 = r6.t(r8, r4)
            if (r4 == 0) goto L33
            r1.append(r5, r4)
        L33:
            int r3 = r3 + 1
            goto L13
        L36:
            r0.f30476c = r1
            return r0
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(android.view.View r2, android.view.View r3, int r4) {
            r1 = this;
            r0 = 0
            boolean r1 = r1.o(r2, r3, r4, r0)
            return r1
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(android.view.View r2) {
            r1 = this;
            r0 = 0
            r1.j(r2, r0)
            return
    }

    @Override // android.view.View
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
            r6 = this;
            int r0 = r7.getActionMasked()
            android.view.View r1 = r6.f30454k
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1d
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r1 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r1
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r1 = r1.f30459a
            if (r1 == 0) goto L1b
            android.view.View r4 = r6.f30454k
            boolean r1 = r1.w(r6, r4, r7)
            goto L26
        L1b:
            r1 = r3
            goto L26
        L1d:
            boolean r1 = r6.t(r7, r2)
            if (r0 == 0) goto L26
            if (r1 == 0) goto L26
            r3 = r2
        L26:
            android.view.View r4 = r6.f30454k
            r5 = 3
            if (r4 == 0) goto L3e
            if (r0 != r5) goto L2e
            goto L3e
        L2e:
            if (r3 == 0) goto L43
            android.view.MotionEvent r7 = android.view.MotionEvent.obtain(r7)
            r7.setAction(r5)
            super.onTouchEvent(r7)
            r7.recycle()
            goto L43
        L3e:
            boolean r7 = super.onTouchEvent(r7)
            r1 = r1 | r7
        L43:
            if (r0 == r2) goto L49
            if (r0 != r5) goto L48
            goto L49
        L48:
            return r1
        L49:
            r7 = 0
            r6.f30454k = r7
            r6.v()
            return r1
    }

    public final void p(int r26) {
            r25 = this;
            r0 = r25
            r1 = r26
            java.util.WeakHashMap<android.view.View, x2.Q> r7 = p468x2.E.f82782a
            int r8 = r0.getLayoutDirection()
            java.util.ArrayList r7 = r0.f30445a
            int r14 = r7.size()
            android.graphics.Rect r15 = a()
            android.graphics.Rect r9 = a()
            android.graphics.Rect r10 = a()
            r12 = 0
        L1d:
            w2.d r13 = androidx.coordinatorlayout.widget.CoordinatorLayout.f30438c0
            if (r12 >= r14) goto L2f7
            java.lang.Object r16 = r7.get(r12)
            r2 = r16
            android.view.View r2 = (android.view.View) r2
            android.view.ViewGroup$LayoutParams r16 = r2.getLayoutParams()
            r3 = r16
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r3
            if (r1 != 0) goto L47
            int r4 = r2.getVisibility()
            r5 = 8
            if (r4 != r5) goto L47
            r5 = r14
            r14 = r7
            r7 = r5
            r6 = r9
            r5 = r10
            r19 = r12
            r10 = 1
            r11 = 0
            r13 = 5
            goto L2ee
        L47:
            r4 = 0
        L48:
            if (r4 >= r12) goto Lfa
            java.lang.Object r5 = r7.get(r4)
            android.view.View r5 = (android.view.View) r5
            r18 = 1
            android.view.View r6 = r3.l
            if (r6 != r5) goto Ldf
            android.view.ViewGroup$LayoutParams r5 = r2.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r5 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r5
            android.view.View r6 = r5.f30469k
            if (r6 == 0) goto Ldf
            r6 = r9
            android.graphics.Rect r9 = a()
            android.graphics.Rect r11 = a()
            r20 = r10
            android.graphics.Rect r10 = a()
            r21 = r4
            android.view.View r4 = r5.f30469k
            r0.f(r9, r4)
            r4 = 0
            r0.d(r2, r11, r4)
            r19 = r12
            int r12 = r2.getMeasuredWidth()
            r22 = r13
            int r13 = r2.getMeasuredHeight()
            r4 = r22
            r22 = r7
            r7 = r11
            r11 = r5
            r5 = r20
            g(r8, r9, r10, r11, r12, r13)
            r23 = r14
            int r14 = r10.left
            r24 = r5
            int r5 = r7.left
            if (r14 != r5) goto La4
            int r5 = r10.top
            int r14 = r7.top
            if (r5 == r14) goto La2
            goto La4
        La2:
            r5 = 0
            goto La6
        La4:
            r5 = r18
        La6:
            r0.b(r11, r10, r12, r13)
            int r12 = r10.left
            int r13 = r7.left
            int r12 = r12 - r13
            int r13 = r10.top
            int r14 = r7.top
            int r13 = r13 - r14
            if (r12 == 0) goto Lba
            java.util.WeakHashMap<android.view.View, x2.Q> r14 = p468x2.E.f82782a
            r2.offsetLeftAndRight(r12)
        Lba:
            if (r13 == 0) goto Lc1
            java.util.WeakHashMap<android.view.View, x2.Q> r12 = p468x2.E.f82782a
            r2.offsetTopAndBottom(r13)
        Lc1:
            if (r5 == 0) goto Lcc
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r5 = r11.f30459a
            if (r5 == 0) goto Lcc
            android.view.View r11 = r11.f30469k
            r5.i(r0, r2, r11)
        Lcc:
            r9.setEmpty()
            r4.b(r9)
            r7.setEmpty()
            r4.b(r7)
            r10.setEmpty()
            r4.b(r10)
            goto Leb
        Ldf:
            r21 = r4
            r22 = r7
            r6 = r9
            r24 = r10
            r19 = r12
            r4 = r13
            r23 = r14
        Leb:
            int r5 = r21 + 1
            r13 = r4
            r4 = r5
            r9 = r6
            r12 = r19
            r7 = r22
            r14 = r23
            r10 = r24
            goto L48
        Lfa:
            r22 = r7
            r6 = r9
            r24 = r10
            r19 = r12
            r4 = r13
            r23 = r14
            r5 = 1
            r0.d(r2, r6, r5)
            int r5 = r3.f30465g
            if (r5 == 0) goto L160
            boolean r5 = r6.isEmpty()
            if (r5 != 0) goto L160
            int r5 = r3.f30465g
            int r5 = android.view.Gravity.getAbsoluteGravity(r5, r8)
            r7 = r5 & 112(0x70, float:1.57E-43)
            r9 = 48
            if (r7 == r9) goto L133
            r9 = 80
            if (r7 == r9) goto L123
            goto L13d
        L123:
            int r7 = r15.bottom
            int r9 = r0.getHeight()
            int r10 = r6.top
            int r9 = r9 - r10
            int r7 = java.lang.Math.max(r7, r9)
            r15.bottom = r7
            goto L13d
        L133:
            int r7 = r15.top
            int r9 = r6.bottom
            int r7 = java.lang.Math.max(r7, r9)
            r15.top = r7
        L13d:
            r5 = r5 & 7
            r7 = 3
            if (r5 == r7) goto L156
            r7 = 5
            if (r5 == r7) goto L146
            goto L160
        L146:
            int r5 = r15.right
            int r7 = r0.getWidth()
            int r9 = r6.left
            int r7 = r7 - r9
            int r5 = java.lang.Math.max(r5, r7)
            r15.right = r5
            goto L160
        L156:
            int r5 = r15.left
            int r7 = r6.right
            int r5 = java.lang.Math.max(r5, r7)
            r15.left = r5
        L160:
            int r3 = r3.f30466h
            if (r3 == 0) goto L271
            int r3 = r2.getVisibility()
            if (r3 != 0) goto L271
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            boolean r3 = r2.isLaidOut()
            if (r3 != 0) goto L174
            goto L271
        L174:
            int r3 = r2.getWidth()
            if (r3 <= 0) goto L271
            int r3 = r2.getHeight()
            if (r3 > 0) goto L182
            goto L271
        L182:
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r3
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r5 = r3.f30459a
            android.graphics.Rect r7 = a()
            android.graphics.Rect r9 = a()
            int r10 = r2.getLeft()
            int r11 = r2.getTop()
            int r12 = r2.getRight()
            int r13 = r2.getBottom()
            r9.set(r10, r11, r12, r13)
            if (r5 == 0) goto L1d8
            boolean r5 = r5.e(r7, r2)
            if (r5 == 0) goto L1d8
            boolean r5 = r9.contains(r7)
            if (r5 == 0) goto L1b4
            goto L1db
        L1b4:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Rect should be within the child's bounds. Rect:"
            r1.<init>(r2)
            java.lang.String r2 = r7.toShortString()
            r1.append(r2)
            java.lang.String r2 = " | Bounds:"
            r1.append(r2)
            java.lang.String r2 = r9.toShortString()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L1d8:
            r7.set(r9)
        L1db:
            r9.setEmpty()
            r4.b(r9)
            boolean r5 = r7.isEmpty()
            if (r5 == 0) goto L1ef
            r7.setEmpty()
            r4.b(r7)
            goto L271
        L1ef:
            int r5 = r3.f30466h
            int r5 = android.view.Gravity.getAbsoluteGravity(r5, r8)
            r9 = 48
            r10 = r5 & 48
            if (r10 != r9) goto L20f
            int r10 = r7.top
            int r11 = r3.topMargin
            int r10 = r10 - r11
            int r11 = r3.f30468j
            int r10 = r10 - r11
            int r11 = r15.top
            if (r10 >= r11) goto L20f
            int r11 = r11 - r10
            x(r2, r11)
            r11 = 1
        L20c:
            r10 = 80
            goto L211
        L20f:
            r11 = 0
            goto L20c
        L211:
            r12 = r5 & 80
            if (r12 != r10) goto L22b
            int r12 = r0.getHeight()
            int r13 = r7.bottom
            int r12 = r12 - r13
            int r13 = r3.bottomMargin
            int r12 = r12 - r13
            int r13 = r3.f30468j
            int r12 = r12 + r13
            int r13 = r15.bottom
            if (r12 >= r13) goto L22b
            int r12 = r12 - r13
            x(r2, r12)
            r11 = 1
        L22b:
            if (r11 != 0) goto L231
            r11 = 0
            x(r2, r11)
        L231:
            r11 = 3
            r12 = r5 & 3
            if (r12 != r11) goto L249
            int r12 = r7.left
            int r13 = r3.leftMargin
            int r12 = r12 - r13
            int r13 = r3.f30467i
            int r12 = r12 - r13
            int r13 = r15.left
            if (r12 >= r13) goto L249
            int r13 = r13 - r12
            w(r2, r13)
            r12 = 1
        L247:
            r13 = 5
            goto L24b
        L249:
            r12 = 0
            goto L247
        L24b:
            r5 = r5 & r13
            if (r5 != r13) goto L264
            int r5 = r0.getWidth()
            int r14 = r7.right
            int r5 = r5 - r14
            int r14 = r3.rightMargin
            int r5 = r5 - r14
            int r3 = r3.f30467i
            int r5 = r5 + r3
            int r3 = r15.right
            if (r5 >= r3) goto L264
            int r5 = r5 - r3
            w(r2, r5)
            r12 = 1
        L264:
            if (r12 != 0) goto L26a
            r3 = 0
            w(r2, r3)
        L26a:
            r7.setEmpty()
            r4.b(r7)
            goto L277
        L271:
            r9 = 48
            r10 = 80
            r11 = 3
            r13 = 5
        L277:
            r3 = 2
            if (r1 == r3) goto L2a2
            android.view.ViewGroup$LayoutParams r4 = r2.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r4
            android.graphics.Rect r4 = r4.f30474q
            r5 = r24
            r5.set(r4)
            boolean r4 = r5.equals(r6)
            if (r4 == 0) goto L294
            r14 = r22
            r7 = r23
        L291:
            r10 = 1
            r11 = 0
            goto L2ee
        L294:
            android.view.ViewGroup$LayoutParams r4 = r2.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r4
            android.graphics.Rect r4 = r4.f30474q
            r4.set(r6)
        L29f:
            r18 = 1
            goto L2a5
        L2a2:
            r5 = r24
            goto L29f
        L2a5:
            int r12 = r19 + 1
            r7 = r23
        L2a9:
            r14 = r22
            if (r12 >= r7) goto L291
            java.lang.Object r4 = r14.get(r12)
            android.view.View r4 = (android.view.View) r4
            android.view.ViewGroup$LayoutParams r16 = r4.getLayoutParams()
            r9 = r16
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r9 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r9
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r10 = r9.f30459a
            if (r10 == 0) goto L2e3
            boolean r17 = r10.g(r0, r4, r2)
            if (r17 == 0) goto L2e3
            if (r1 != 0) goto L2d0
            boolean r11 = r9.f30473p
            if (r11 == 0) goto L2d0
            r11 = 0
            r9.f30473p = r11
            r10 = 1
            goto L2e5
        L2d0:
            r11 = 0
            if (r1 == r3) goto L2d9
            boolean r4 = r10.i(r0, r4, r2)
        L2d7:
            r10 = 1
            goto L2de
        L2d9:
            r10.j(r0, r2)
            r4 = 1
            goto L2d7
        L2de:
            if (r1 != r10) goto L2e5
            r9.f30473p = r4
            goto L2e5
        L2e3:
            r10 = 1
            r11 = 0
        L2e5:
            int r12 = r12 + r10
            r22 = r14
            r9 = 48
            r10 = 80
            r11 = 3
            goto L2a9
        L2ee:
            int r12 = r19 + 1
            r9 = r14
            r14 = r7
            r7 = r9
            r10 = r5
            r9 = r6
            goto L1d
        L2f7:
            r6 = r9
            r5 = r10
            r4 = r13
            r15.setEmpty()
            r4.b(r15)
            r6.setEmpty()
            r4.b(r6)
            r5.setEmpty()
            r4.b(r5)
            return
    }

    public final void q(android.view.View r13, int r14) {
            r12 = this;
            android.view.ViewGroup$LayoutParams r0 = r13.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r0
            android.view.View r1 = r0.f30469k
            if (r1 != 0) goto L18
            int r2 = r0.f30464f
            r3 = -1
            if (r2 != r3) goto L10
            goto L18
        L10:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete."
            r12.<init>(r13)
            throw r12
        L18:
            w2.d r2 = androidx.coordinatorlayout.widget.CoordinatorLayout.f30438c0
            if (r1 == 0) goto L64
            android.graphics.Rect r4 = a()
            android.graphics.Rect r5 = a()
            r12.f(r4, r1)     // Catch: java.lang.Throwable -> L55
            android.view.ViewGroup$LayoutParams r0 = r13.getLayoutParams()     // Catch: java.lang.Throwable -> L55
            r6 = r0
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r6     // Catch: java.lang.Throwable -> L55
            int r7 = r13.getMeasuredWidth()     // Catch: java.lang.Throwable -> L55
            int r8 = r13.getMeasuredHeight()     // Catch: java.lang.Throwable -> L55
            r3 = r14
            g(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L55
            r12.b(r6, r5, r7, r8)     // Catch: java.lang.Throwable -> L55
            int r12 = r5.left     // Catch: java.lang.Throwable -> L55
            int r14 = r5.top     // Catch: java.lang.Throwable -> L55
            int r0 = r5.right     // Catch: java.lang.Throwable -> L55
            int r1 = r5.bottom     // Catch: java.lang.Throwable -> L55
            r13.layout(r12, r14, r0, r1)     // Catch: java.lang.Throwable -> L55
            r4.setEmpty()
            r2.b(r4)
            r5.setEmpty()
            r2.b(r5)
            return
        L55:
            r0 = move-exception
            r12 = r0
            r4.setEmpty()
            r2.b(r4)
            r5.setEmpty()
            r2.b(r5)
            throw r12
        L64:
            r3 = r14
            int r14 = r0.f30463e
            if (r14 < 0) goto Lf9
            android.view.ViewGroup$LayoutParams r0 = r13.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r0
            int r1 = r0.f30461c
            if (r1 != 0) goto L76
            r1 = 8388661(0x800035, float:1.1755018E-38)
        L76:
            int r1 = android.view.Gravity.getAbsoluteGravity(r1, r3)
            r2 = r1 & 7
            r1 = r1 & 112(0x70, float:1.57E-43)
            int r4 = r12.getWidth()
            int r5 = r12.getHeight()
            int r6 = r13.getMeasuredWidth()
            int r7 = r13.getMeasuredHeight()
            r8 = 1
            if (r3 != r8) goto L93
            int r14 = r4 - r14
        L93:
            int[] r3 = r12.f30453j
            r9 = 0
            if (r3 != 0) goto L9d
            r12.toString()
        L9b:
            r14 = r9
            goto Laa
        L9d:
            if (r14 < 0) goto La6
            int r10 = r3.length
            if (r14 < r10) goto La3
            goto La6
        La3:
            r14 = r3[r14]
            goto Laa
        La6:
            r12.toString()
            goto L9b
        Laa:
            int r14 = r14 - r6
            if (r2 == r8) goto Lb3
            r3 = 5
            if (r2 == r3) goto Lb1
            goto Lb6
        Lb1:
            int r14 = r14 + r6
            goto Lb6
        Lb3:
            int r2 = r6 / 2
            int r14 = r14 + r2
        Lb6:
            r2 = 16
            if (r1 == r2) goto Lc1
            r2 = 80
            if (r1 == r2) goto Lbf
            goto Lc3
        Lbf:
            r9 = r7
            goto Lc3
        Lc1:
            int r9 = r7 / 2
        Lc3:
            int r1 = r12.getPaddingLeft()
            int r2 = r0.leftMargin
            int r1 = r1 + r2
            int r2 = r12.getPaddingRight()
            int r4 = r4 - r2
            int r4 = r4 - r6
            int r2 = r0.rightMargin
            int r4 = r4 - r2
            int r14 = java.lang.Math.min(r14, r4)
            int r14 = java.lang.Math.max(r1, r14)
            int r1 = r12.getPaddingTop()
            int r2 = r0.topMargin
            int r1 = r1 + r2
            int r12 = r12.getPaddingBottom()
            int r5 = r5 - r12
            int r5 = r5 - r7
            int r12 = r0.bottomMargin
            int r5 = r5 - r12
            int r12 = java.lang.Math.min(r9, r5)
            int r12 = java.lang.Math.max(r1, r12)
            int r6 = r6 + r14
            int r7 = r7 + r12
            r13.layout(r14, r12, r6, r7)
            return
        Lf9:
            android.view.ViewGroup$LayoutParams r14 = r13.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r14 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r14
            android.graphics.Rect r9 = a()
            int r0 = r12.getPaddingLeft()
            int r1 = r14.leftMargin
            int r0 = r0 + r1
            int r1 = r12.getPaddingTop()
            int r4 = r14.topMargin
            int r1 = r1 + r4
            int r4 = r12.getWidth()
            int r5 = r12.getPaddingRight()
            int r4 = r4 - r5
            int r5 = r14.rightMargin
            int r4 = r4 - r5
            int r5 = r12.getHeight()
            int r6 = r12.getPaddingBottom()
            int r5 = r5 - r6
            int r6 = r14.bottomMargin
            int r5 = r5 - r6
            r9.set(r0, r1, r4, r5)
            x2.V r0 = r12.f30439H
            if (r0 == 0) goto L16a
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            boolean r0 = r12.getFitsSystemWindows()
            if (r0 == 0) goto L16a
            boolean r0 = r13.getFitsSystemWindows()
            if (r0 != 0) goto L16a
            int r0 = r9.left
            x2.V r1 = r12.f30439H
            int r1 = r1.b()
            int r1 = r1 + r0
            r9.left = r1
            int r0 = r9.top
            x2.V r1 = r12.f30439H
            int r1 = r1.d()
            int r1 = r1 + r0
            r9.top = r1
            int r0 = r9.right
            x2.V r1 = r12.f30439H
            int r1 = r1.c()
            int r0 = r0 - r1
            r9.right = r0
            int r0 = r9.bottom
            x2.V r12 = r12.f30439H
            int r12 = r12.a()
            int r0 = r0 - r12
            r9.bottom = r0
        L16a:
            android.graphics.Rect r10 = a()
            int r12 = r14.f30461c
            r14 = r12 & 7
            if (r14 != 0) goto L178
            r14 = 8388611(0x800003, float:1.1754948E-38)
            r12 = r12 | r14
        L178:
            r14 = r12 & 112(0x70, float:1.57E-43)
            if (r14 != 0) goto L17e
            r12 = r12 | 48
        L17e:
            r6 = r12
            int r7 = r13.getMeasuredWidth()
            int r8 = r13.getMeasuredHeight()
            r11 = r3
            android.view.Gravity.apply(r6, r7, r8, r9, r10, r11)
            int r12 = r10.left
            int r14 = r10.top
            int r0 = r10.right
            int r1 = r10.bottom
            r13.layout(r12, r14, r0, r1)
            r9.setEmpty()
            r2.b(r9)
            r10.setEmpty()
            r2.b(r10)
            return
    }

    public final void r(int r7, int r8, int r9, android.view.View r10) {
            r6 = this;
            r5 = 0
            r0 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r1 = r10
            r0.measureChildWithMargins(r1, r2, r3, r4, r5)
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(android.view.View r2, android.graphics.Rect r3, boolean r4) {
            r1 = this;
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r0
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r0 = r0.f30459a
            if (r0 == 0) goto L12
            boolean r0 = r0.r(r1, r2, r3, r4)
            if (r0 == 0) goto L12
            r1 = 1
            return r1
        L12:
            boolean r1 = super.requestChildRectangleOnScreen(r2, r3, r4)
            return r1
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean r13) {
            r12 = this;
            super.requestDisallowInterceptTouchEvent(r13)
            if (r13 == 0) goto L43
            boolean r13 = r12.f30451g
            if (r13 != 0) goto L43
            android.view.View r13 = r12.f30454k
            if (r13 != 0) goto L3d
            int r13 = r12.getChildCount()
            r0 = 0
            r1 = 0
        L13:
            if (r1 >= r13) goto L38
            android.view.View r2 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r3
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r3 = r3.f30459a
            if (r3 == 0) goto L35
            if (r0 != 0) goto L32
            long r4 = android.os.SystemClock.uptimeMillis()
            r10 = 0
            r11 = 0
            r8 = 3
            r9 = 0
            r6 = r4
            android.view.MotionEvent r0 = android.view.MotionEvent.obtain(r4, r6, r8, r9, r10, r11)
        L32:
            r3.l(r12, r2, r0)
        L35:
            int r1 = r1 + 1
            goto L13
        L38:
            if (r0 == 0) goto L3d
            r0.recycle()
        L3d:
            r12.v()
            r13 = 1
            r12.f30451g = r13
        L43:
            return
    }

    public final boolean s(androidx.coordinatorlayout.widget.CoordinatorLayout.c r2, android.view.View r3, android.view.MotionEvent r4, int r5) {
            r1 = this;
            if (r5 == 0) goto L10
            r0 = 1
            if (r5 != r0) goto La
            boolean r1 = r2.w(r1, r3, r4)
            return r1
        La:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>()
            throw r1
        L10:
            boolean r1 = r2.l(r1, r3, r4)
            return r1
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean r1) {
            r0 = this;
            super.setFitsSystemWindows(r1)
            r0.y()
            return
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(android.view.ViewGroup.OnHierarchyChangeListener r1) {
            r0 = this;
            r0.f30442Q = r1
            return
    }

    public void setStatusBarBackground(android.graphics.drawable.Drawable r3) {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f30441M
            if (r0 == r3) goto L47
            r1 = 0
            if (r0 == 0) goto La
            r0.setCallback(r1)
        La:
            if (r3 == 0) goto L10
            android.graphics.drawable.Drawable r1 = r3.mutate()
        L10:
            r2.f30441M = r1
            if (r1 == 0) goto L42
            boolean r3 = r1.isStateful()
            if (r3 == 0) goto L23
            android.graphics.drawable.Drawable r3 = r2.f30441M
            int[] r0 = r2.getDrawableState()
            r3.setState(r0)
        L23:
            android.graphics.drawable.Drawable r3 = r2.f30441M
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            int r0 = r2.getLayoutDirection()
            r3.setLayoutDirection(r0)
            android.graphics.drawable.Drawable r3 = r2.f30441M
            int r0 = r2.getVisibility()
            r1 = 0
            if (r0 != 0) goto L39
            r0 = 1
            goto L3a
        L39:
            r0 = r1
        L3a:
            r3.setVisible(r0, r1)
            android.graphics.drawable.Drawable r3 = r2.f30441M
            r3.setCallback(r2)
        L42:
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            r2.postInvalidateOnAnimation()
        L47:
            return
    }

    public void setStatusBarBackgroundColor(int r2) {
            r1 = this;
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
            r0.<init>(r2)
            r1.setStatusBarBackground(r0)
            return
    }

    public void setStatusBarBackgroundResource(int r2) {
            r1 = this;
            if (r2 == 0) goto Lb
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = r0.getDrawable(r2)
            goto Lc
        Lb:
            r2 = 0
        Lc:
            r1.setStatusBarBackground(r2)
            return
    }

    @Override // android.view.View
    public void setVisibility(int r3) {
            r2 = this;
            super.setVisibility(r3)
            r0 = 0
            if (r3 != 0) goto L8
            r3 = 1
            goto L9
        L8:
            r3 = r0
        L9:
            android.graphics.drawable.Drawable r1 = r2.f30441M
            if (r1 == 0) goto L18
            boolean r1 = r1.isVisible()
            if (r1 == r3) goto L18
            android.graphics.drawable.Drawable r2 = r2.f30441M
            r2.setVisible(r3, r0)
        L18:
            return
    }

    public final boolean t(android.view.MotionEvent r19, int r20) {
            r18 = this;
            r0 = r18
            r1 = r20
            int r2 = r19.getActionMasked()
            java.util.ArrayList r3 = r0.f30447c
            r3.clear()
            boolean r4 = r0.isChildrenDrawingOrderEnabled()
            int r5 = r0.getChildCount()
            int r6 = r5 + (-1)
        L17:
            if (r6 < 0) goto L2b
            if (r4 == 0) goto L20
            int r7 = r0.getChildDrawingOrder(r5, r6)
            goto L21
        L20:
            r7 = r6
        L21:
            android.view.View r7 = r0.getChildAt(r7)
            r3.add(r7)
            int r6 = r6 + (-1)
            goto L17
        L2b:
            androidx.coordinatorlayout.widget.CoordinatorLayout$i r4 = androidx.coordinatorlayout.widget.CoordinatorLayout.f30437b0
            if (r4 == 0) goto L32
            java.util.Collections.sort(r3, r4)
        L32:
            int r4 = r3.size()
            r5 = 0
            r6 = 0
            r7 = r5
            r8 = r7
            r9 = r8
        L3b:
            if (r7 >= r4) goto Ld3
            java.lang.Object r10 = r3.get(r7)
            android.view.View r10 = (android.view.View) r10
            android.view.ViewGroup$LayoutParams r11 = r10.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r11 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r11
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r12 = r11.f30459a
            r13 = 3
            if (r8 != 0) goto L50
            if (r9 == 0) goto L66
        L50:
            if (r2 == 0) goto L66
            if (r12 == 0) goto L60
            if (r6 != 0) goto L5d
            android.view.MotionEvent r6 = android.view.MotionEvent.obtain(r19)
            r6.setAction(r13)
        L5d:
            r0.s(r12, r10, r6, r1)
        L60:
            r17 = r9
            r9 = r19
            goto Lcd
        L66:
            r14 = 1
            if (r9 != 0) goto La0
            if (r8 != 0) goto La0
            if (r12 == 0) goto La0
            r9 = r19
            boolean r8 = r0.s(r12, r10, r9, r1)
            if (r8 == 0) goto La2
            r0.f30454k = r10
            if (r2 == r13) goto La2
            if (r2 == r14) goto La2
            r12 = r5
        L7c:
            if (r12 >= r7) goto La2
            java.lang.Object r15 = r3.get(r12)
            android.view.View r15 = (android.view.View) r15
            android.view.ViewGroup$LayoutParams r16 = r15.getLayoutParams()
            r14 = r16
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r14 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r14
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r14 = r14.f30459a
            if (r14 == 0) goto L9c
            if (r6 != 0) goto L99
            android.view.MotionEvent r6 = android.view.MotionEvent.obtain(r9)
            r6.setAction(r13)
        L99:
            r0.s(r14, r15, r6, r1)
        L9c:
            int r12 = r12 + 1
            r14 = 1
            goto L7c
        La0:
            r9 = r19
        La2:
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r12 = r11.f30459a
            if (r12 != 0) goto La8
            r11.f30470m = r5
        La8:
            boolean r13 = r11.f30470m
            if (r13 == 0) goto Lae
            r10 = 1
            goto Lbf
        Lae:
            if (r12 == 0) goto Lbb
            float r10 = r12.f(r10)
            r12 = 0
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 <= 0) goto Lbb
            r10 = 1
            goto Lbc
        Lbb:
            r10 = r5
        Lbc:
            r10 = r10 | r13
            r11.f30470m = r10
        Lbf:
            if (r10 == 0) goto Lc6
            if (r13 != 0) goto Lc6
            r17 = 1
            goto Lc8
        Lc6:
            r17 = r5
        Lc8:
            if (r10 == 0) goto Lcd
            if (r17 != 0) goto Lcd
            goto Ld3
        Lcd:
            int r7 = r7 + 1
            r9 = r17
            goto L3b
        Ld3:
            r3.clear()
            if (r6 == 0) goto Ldb
            r6.recycle()
        Ldb:
            return r8
    }

    public final void u() {
            r15 = this;
            java.util.ArrayList r0 = r15.f30445a
            r0.clear()
            i2.a r1 = r15.f30446b
            java.lang.Object r2 = r1.f59552b
            F.b0 r2 = (F.b0) r2
            int r3 = r2.f3590c
            r4 = 0
            r5 = r4
        Lf:
            java.lang.Object r6 = r1.f59551a
            w2.c r6 = (p448w2.c) r6
            if (r5 >= r3) goto L26
            java.lang.Object r7 = r2.l(r5)
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            if (r7 == 0) goto L23
            r7.clear()
            r6.b(r7)
        L23:
            int r5 = r5 + 1
            goto Lf
        L26:
            r2.clear()
            int r2 = r15.getChildCount()
            r3 = r4
        L2e:
            java.lang.Object r5 = r1.f59552b
            F.b0 r5 = (F.b0) r5
            if (r3 >= r2) goto L16f
            android.view.View r7 = r15.getChildAt(r3)
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r8 = h(r7)
            int r9 = r8.f30464f
            r10 = 0
            r11 = -1
            if (r9 != r11) goto L48
            r8.l = r10
            r8.f30469k = r10
            goto Lc7
        L48:
            android.view.View r11 = r8.f30469k
            if (r11 == 0) goto L74
            int r11 = r11.getId()
            if (r11 == r9) goto L53
            goto L74
        L53:
            android.view.View r11 = r8.f30469k
            android.view.ViewParent r12 = r11.getParent()
        L59:
            if (r12 == r15) goto L71
            if (r12 == 0) goto L6c
            if (r12 != r7) goto L60
            goto L6c
        L60:
            boolean r13 = r12 instanceof android.view.View
            if (r13 == 0) goto L67
            r11 = r12
            android.view.View r11 = (android.view.View) r11
        L67:
            android.view.ViewParent r12 = r12.getParent()
            goto L59
        L6c:
            r8.l = r10
            r8.f30469k = r10
            goto L74
        L71:
            r8.l = r11
            goto Lc7
        L74:
            android.view.View r11 = r15.findViewById(r9)
            r8.f30469k = r11
            if (r11 == 0) goto Lbd
            if (r11 != r15) goto L91
            boolean r9 = r15.isInEditMode()
            if (r9 == 0) goto L89
            r8.l = r10
            r8.f30469k = r10
            goto Lc7
        L89:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "View can not be anchored to the the parent CoordinatorLayout"
            r15.<init>(r0)
            throw r15
        L91:
            android.view.ViewParent r9 = r11.getParent()
        L95:
            if (r9 == r15) goto Lba
            if (r9 == 0) goto Lba
            if (r9 != r7) goto Lae
            boolean r9 = r15.isInEditMode()
            if (r9 == 0) goto La6
            r8.l = r10
            r8.f30469k = r10
            goto Lc7
        La6:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "Anchor must not be a descendant of the anchored view"
            r15.<init>(r0)
            throw r15
        Lae:
            boolean r12 = r9 instanceof android.view.View
            if (r12 == 0) goto Lb5
            r11 = r9
            android.view.View r11 = (android.view.View) r11
        Lb5:
            android.view.ViewParent r9 = r9.getParent()
            goto L95
        Lba:
            r8.l = r11
            goto Lc7
        Lbd:
            boolean r11 = r15.isInEditMode()
            if (r11 == 0) goto L14b
            r8.l = r10
            r8.f30469k = r10
        Lc7:
            boolean r9 = r5.containsKey(r7)
            if (r9 != 0) goto Ld0
            r5.put(r7, r10)
        Ld0:
            r9 = r4
        Ld1:
            if (r9 >= r2) goto L147
            if (r9 != r3) goto Ld6
            goto L13c
        Ld6:
            android.view.View r11 = r15.getChildAt(r9)
            android.view.View r12 = r8.l
            if (r11 == r12) goto L106
            java.util.WeakHashMap<android.view.View, x2.Q> r12 = p468x2.E.f82782a
            int r12 = r15.getLayoutDirection()
            android.view.ViewGroup$LayoutParams r13 = r11.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r13 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r13
            int r13 = r13.f30465g
            int r13 = android.view.Gravity.getAbsoluteGravity(r13, r12)
            if (r13 == 0) goto Lfc
            int r14 = r8.f30466h
            int r12 = android.view.Gravity.getAbsoluteGravity(r14, r12)
            r12 = r12 & r13
            if (r12 != r13) goto Lfc
            goto L106
        Lfc:
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r12 = r8.f30459a
            if (r12 == 0) goto L13c
            boolean r12 = r12.g(r15, r7, r11)
            if (r12 == 0) goto L13c
        L106:
            boolean r12 = r5.containsKey(r11)
            if (r12 != 0) goto L115
            boolean r12 = r5.containsKey(r11)
            if (r12 != 0) goto L115
            r5.put(r11, r10)
        L115:
            boolean r12 = r5.containsKey(r11)
            if (r12 == 0) goto L13f
            boolean r12 = r5.containsKey(r7)
            if (r12 == 0) goto L13f
            java.lang.Object r12 = r5.get(r11)
            java.util.ArrayList r12 = (java.util.ArrayList) r12
            if (r12 != 0) goto L139
            java.lang.Object r12 = r6.a()
            java.util.ArrayList r12 = (java.util.ArrayList) r12
            if (r12 != 0) goto L136
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
        L136:
            r5.put(r11, r12)
        L139:
            r12.add(r7)
        L13c:
            int r9 = r9 + 1
            goto Ld1
        L13f:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "All nodes must be present in the graph before being added as an edge"
            r15.<init>(r0)
            throw r15
        L147:
            int r3 = r3 + 1
            goto L2e
        L14b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Could not find CoordinatorLayout descendant view with id "
            r1.<init>(r2)
            android.content.res.Resources r15 = r15.getResources()
            java.lang.String r15 = r15.getResourceName(r9)
            r1.append(r15)
            java.lang.String r15 = " to anchor view "
            r1.append(r15)
            r1.append(r7)
            java.lang.String r15 = r1.toString()
            r0.<init>(r15)
            throw r0
        L16f:
            java.lang.Object r15 = r1.f59553c
            java.util.ArrayList r15 = (java.util.ArrayList) r15
            r15.clear()
            java.lang.Object r2 = r1.f59554d
            java.util.HashSet r2 = (java.util.HashSet) r2
            r2.clear()
            int r3 = r5.f3590c
        L17f:
            if (r4 >= r3) goto L18b
            java.lang.Object r6 = r5.h(r4)
            r1.a(r6, r15, r2)
            int r4 = r4 + 1
            goto L17f
        L18b:
            r0.addAll(r15)
            java.util.Collections.reverse(r0)
            return
    }

    public final void v() {
            r9 = this;
            android.view.View r0 = r9.f30454k
            if (r0 == 0) goto L26
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r0
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r0 = r0.f30459a
            if (r0 == 0) goto L23
            long r1 = android.os.SystemClock.uptimeMillis()
            r7 = 0
            r8 = 0
            r5 = 3
            r6 = 0
            r3 = r1
            android.view.MotionEvent r1 = android.view.MotionEvent.obtain(r1, r3, r5, r6, r7, r8)
            android.view.View r2 = r9.f30454k
            r0.w(r9, r2, r1)
            r1.recycle()
        L23:
            r0 = 0
            r9.f30454k = r0
        L26:
            int r0 = r9.getChildCount()
            r1 = 0
            r2 = r1
        L2c:
            if (r2 >= r0) goto L3d
            android.view.View r3 = r9.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r3
            r3.f30470m = r1
            int r2 = r2 + 1
            goto L2c
        L3d:
            r9.f30451g = r1
            return
    }

    @Override // android.view.View
    public final boolean verifyDrawable(android.graphics.drawable.Drawable r2) {
            r1 = this;
            boolean r0 = super.verifyDrawable(r2)
            if (r0 != 0) goto Ld
            android.graphics.drawable.Drawable r1 = r1.f30441M
            if (r2 != r1) goto Lb
            goto Ld
        Lb:
            r1 = 0
            return r1
        Ld:
            r1 = 1
            return r1
    }

    public final void y() {
            r1 = this;
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            boolean r0 = r1.getFitsSystemWindows()
            if (r0 == 0) goto L1e
            androidx.coordinatorlayout.widget.CoordinatorLayout$a r0 = r1.f30443T
            if (r0 != 0) goto L13
            androidx.coordinatorlayout.widget.CoordinatorLayout$a r0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$a
            r0.<init>(r1)
            r1.f30443T = r0
        L13:
            androidx.coordinatorlayout.widget.CoordinatorLayout$a r0 = r1.f30443T
            x2.E.d.m(r1, r0)
            r0 = 1280(0x500, float:1.794E-42)
            r1.setSystemUiVisibility(r0)
            return
        L1e:
            r0 = 0
            x2.E.d.m(r1, r0)
            return
    }
}
