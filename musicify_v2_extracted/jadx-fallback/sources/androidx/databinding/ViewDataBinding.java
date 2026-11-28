package androidx.databinding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class ViewDataBinding extends androidx.databinding.a {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final int f30553L = 0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final boolean f30554M = true;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.a f30555Q = null;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.b f30556T = null;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.c f30557U = null;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final java.lang.ref.ReferenceQueue<androidx.databinding.ViewDataBinding> f30558V = null;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.d f30559W = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f30560H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.databinding.ViewDataBinding.e f30561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f30562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.databinding.q[] f30563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.view.View f30564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.databinding.c<androidx.databinding.m, androidx.databinding.ViewDataBinding, java.lang.Void> f30565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.view.Choreographer f30567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.databinding.o f30568h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.os.Handler f30569j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.databinding.f f30570k;
    public androidx.databinding.ViewDataBinding l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public androidx.lifecycle.C f30571x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public androidx.databinding.ViewDataBinding.g f30572y;

    /* JADX INFO: compiled from: MusicApp */
    public static class LiveDataListener implements androidx.lifecycle.K, androidx.databinding.l<androidx.lifecycle.H<?>> {
        java.lang.ref.WeakReference<androidx.lifecycle.C> mLifecycleOwnerRef;
        final androidx.databinding.q<androidx.lifecycle.H<?>> mListener;

        public LiveDataListener(androidx.databinding.ViewDataBinding r2, int r3, java.lang.ref.ReferenceQueue<androidx.databinding.ViewDataBinding> r4) {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.mLifecycleOwnerRef = r0
                androidx.databinding.q r0 = new androidx.databinding.q
                r0.<init>(r2, r3, r1, r4)
                r1.mListener = r0
                return
        }

        private androidx.lifecycle.C getLifecycleOwner() {
                r0 = this;
                java.lang.ref.WeakReference<androidx.lifecycle.C> r0 = r0.mLifecycleOwnerRef
                if (r0 != 0) goto L6
                r0 = 0
                return r0
            L6:
                java.lang.Object r0 = r0.get()
                androidx.lifecycle.C r0 = (androidx.lifecycle.C) r0
                return r0
        }

        /* JADX INFO: renamed from: addListener, reason: avoid collision after fix types in other method */
        public void addListener2(androidx.lifecycle.H<?> r2) {
                r1 = this;
                androidx.lifecycle.C r0 = r1.getLifecycleOwner()
                if (r0 == 0) goto L9
                r2.observe(r0, r1)
            L9:
                return
        }

        @Override // androidx.databinding.l
        public /* bridge */ /* synthetic */ void addListener(androidx.lifecycle.H<?> r1) {
                r0 = this;
                androidx.lifecycle.H r1 = (androidx.lifecycle.H) r1
                r0.addListener2(r1)
                return
        }

        public androidx.databinding.q<androidx.lifecycle.H<?>> getListener() {
                r0 = this;
                androidx.databinding.q<androidx.lifecycle.H<?>> r0 = r0.mListener
                return r0
        }

        @Override // androidx.lifecycle.K
        public void onChanged(java.lang.Object r3) {
                r2 = this;
                androidx.databinding.q<androidx.lifecycle.H<?>> r3 = r2.mListener
                java.lang.Object r0 = r3.get()
                androidx.databinding.ViewDataBinding r0 = (androidx.databinding.ViewDataBinding) r0
                if (r0 != 0) goto Ld
                r3.a()
            Ld:
                if (r0 == 0) goto L23
                androidx.databinding.q<androidx.lifecycle.H<?>> r2 = r2.mListener
                int r3 = r2.f30601b
                T r2 = r2.f30602c
                boolean r1 = r0.f30560H
                if (r1 != 0) goto L23
                r1 = 0
                boolean r2 = r0.S(r3, r1, r2)
                if (r2 == 0) goto L23
                r0.b0()
            L23:
                return
        }

        /* JADX INFO: renamed from: removeListener, reason: avoid collision after fix types in other method */
        public void removeListener2(androidx.lifecycle.H<?> r1) {
                r0 = this;
                r1.removeObserver(r0)
                return
        }

        @Override // androidx.databinding.l
        public /* bridge */ /* synthetic */ void removeListener(androidx.lifecycle.H<?> r1) {
                r0 = this;
                androidx.lifecycle.H r1 = (androidx.lifecycle.H) r1
                r0.removeListener2(r1)
                return
        }

        @Override // androidx.databinding.l
        public void setLifecycleOwner(androidx.lifecycle.C r3) {
                r2 = this;
                androidx.lifecycle.C r0 = r2.getLifecycleOwner()
                androidx.databinding.q<androidx.lifecycle.H<?>> r1 = r2.mListener
                T r1 = r1.f30602c
                androidx.lifecycle.H r1 = (androidx.lifecycle.H) r1
                if (r1 == 0) goto L16
                if (r0 == 0) goto L11
                r1.removeObserver(r2)
            L11:
                if (r3 == 0) goto L16
                r1.observe(r3, r2)
            L16:
                if (r3 == 0) goto L1f
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r0.<init>(r3)
                r2.mLifecycleOwnerRef = r0
            L1f:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.databinding.d {
        @Override // androidx.databinding.d
        public final androidx.databinding.q a(androidx.databinding.ViewDataBinding r1, int r2, java.lang.ref.ReferenceQueue<androidx.databinding.ViewDataBinding> r3) {
                r0 = this;
                androidx.databinding.ViewDataBinding$h r0 = new androidx.databinding.ViewDataBinding$h
                r0.<init>(r1, r2, r3)
                androidx.databinding.q<androidx.databinding.h> r0 = r0.f30578a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements androidx.databinding.d {
        @Override // androidx.databinding.d
        public final androidx.databinding.q a(androidx.databinding.ViewDataBinding r1, int r2, java.lang.ref.ReferenceQueue<androidx.databinding.ViewDataBinding> r3) {
                r0 = this;
                androidx.databinding.ViewDataBinding$LiveDataListener r0 = new androidx.databinding.ViewDataBinding$LiveDataListener
                r0.<init>(r1, r2, r3)
                androidx.databinding.q r0 = r0.getListener()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends androidx.databinding.c.a<androidx.databinding.m, androidx.databinding.ViewDataBinding, java.lang.Void> {
        @Override // androidx.databinding.c.a
        public final void a(java.lang.Object r1, androidx.databinding.a r2, int r3) {
                r0 = this;
                androidx.databinding.m r1 = (androidx.databinding.m) r1
                androidx.databinding.ViewDataBinding r2 = (androidx.databinding.ViewDataBinding) r2
                r0 = 1
                if (r3 == r0) goto L16
                r0 = 2
                if (r3 == r0) goto L12
                r0 = 3
                if (r3 == r0) goto Le
                return
            Le:
                r1.a(r2)
                return
            L12:
                r1.getClass()
                return
            L16:
                r1.getClass()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements android.view.View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        @android.annotation.TargetApi(19)
        public final void onViewAttachedToWindow(android.view.View r2) {
                r1 = this;
                androidx.databinding.ViewDataBinding r0 = androidx.databinding.ViewDataBinding.o(r2)
                androidx.databinding.ViewDataBinding$e r0 = r0.f30561a
                r0.run()
                r2.removeOnAttachStateChangeListener(r1)
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(android.view.View r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.databinding.ViewDataBinding f30573a;

        public e(androidx.databinding.ViewDataBinding r1) {
                r0 = this;
                r0.<init>()
                r0.f30573a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                monitor-enter(r2)
                androidx.databinding.ViewDataBinding r0 = r2.f30573a     // Catch: java.lang.Throwable -> L3a
                r1 = 0
                r0.f30562b = r1     // Catch: java.lang.Throwable -> L3a
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L3a
            L7:
                java.lang.ref.ReferenceQueue<androidx.databinding.ViewDataBinding> r0 = androidx.databinding.ViewDataBinding.f30558V
                java.lang.ref.Reference r0 = r0.poll()
                if (r0 == 0) goto L19
                boolean r1 = r0 instanceof androidx.databinding.q
                if (r1 == 0) goto L7
                androidx.databinding.q r0 = (androidx.databinding.q) r0
                r0.a()
                goto L7
            L19:
                androidx.databinding.ViewDataBinding r0 = r2.f30573a
                android.view.View r0 = r0.f30564d
                boolean r0 = r0.isAttachedToWindow()
                if (r0 != 0) goto L34
                androidx.databinding.ViewDataBinding r0 = r2.f30573a
                android.view.View r0 = r0.f30564d
                androidx.databinding.ViewDataBinding$d r1 = androidx.databinding.ViewDataBinding.f30559W
                r0.removeOnAttachStateChangeListener(r1)
                androidx.databinding.ViewDataBinding r2 = r2.f30573a
                android.view.View r2 = r2.f30564d
                r2.addOnAttachStateChangeListener(r1)
                return
            L34:
                androidx.databinding.ViewDataBinding r2 = r2.f30573a
                r2.n()
                return
            L3a:
                r0 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L3a
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String[][] f30574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[][] f30575b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[][] f30576c;

        public f(int r2) {
                r1 = this;
                r1.<init>()
                java.lang.String[][] r0 = new java.lang.String[r2][]
                r1.f30574a = r0
                int[][] r0 = new int[r2][]
                r1.f30575b = r0
                int[][] r2 = new int[r2][]
                r1.f30576c = r2
                return
        }

        public final void a(int r2, java.lang.String[] r3, int[] r4, int[] r5) {
                r1 = this;
                java.lang.String[][] r0 = r1.f30574a
                r0[r2] = r3
                int[][] r3 = r1.f30575b
                r3[r2] = r4
                int[][] r1 = r1.f30576c
                r1[r2] = r5
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g implements androidx.lifecycle.B {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.ref.WeakReference<androidx.databinding.ViewDataBinding> f30577a;

        public g(androidx.databinding.ViewDataBinding r2) {
                r1 = this;
                r1.<init>()
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r0.<init>(r2)
                r1.f30577a = r0
                return
        }

        @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_START)
        public void onStart() {
                r0 = this;
                java.lang.ref.WeakReference<androidx.databinding.ViewDataBinding> r0 = r0.f30577a
                java.lang.Object r0 = r0.get()
                androidx.databinding.ViewDataBinding r0 = (androidx.databinding.ViewDataBinding) r0
                if (r0 == 0) goto Ld
                r0.n()
            Ld:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h extends androidx.databinding.h.a implements androidx.databinding.l<androidx.databinding.h> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.databinding.q<androidx.databinding.h> f30578a;

        public h(androidx.databinding.ViewDataBinding r2, int r3, java.lang.ref.ReferenceQueue<androidx.databinding.ViewDataBinding> r4) {
                r1 = this;
                r1.<init>()
                androidx.databinding.q r0 = new androidx.databinding.q
                r0.<init>(r2, r3, r1, r4)
                r1.f30578a = r0
                return
        }

        @Override // androidx.databinding.h.a
        public final void a(int r3, androidx.databinding.h r4) {
                r2 = this;
                androidx.databinding.q<androidx.databinding.h> r2 = r2.f30578a
                java.lang.Object r0 = r2.get()
                androidx.databinding.ViewDataBinding r0 = (androidx.databinding.ViewDataBinding) r0
                if (r0 != 0) goto Ld
                r2.a()
            Ld:
                if (r0 != 0) goto L10
                goto L26
            L10:
                T r1 = r2.f30602c
                androidx.databinding.h r1 = (androidx.databinding.h) r1
                if (r1 == r4) goto L17
                goto L26
            L17:
                boolean r1 = r0.f30560H
                if (r1 != 0) goto L26
                int r2 = r2.f30601b
                boolean r2 = r0.S(r2, r3, r4)
                if (r2 == 0) goto L26
                r0.b0()
            L26:
                return
        }

        @Override // androidx.databinding.l
        public final void addListener(androidx.databinding.h r1) {
                r0 = this;
                androidx.databinding.h r1 = (androidx.databinding.h) r1
                r1.addOnPropertyChangedCallback(r0)
                return
        }

        @Override // androidx.databinding.l
        public final void removeListener(androidx.databinding.h r1) {
                r0 = this;
                androidx.databinding.h r1 = (androidx.databinding.h) r1
                r1.removeOnPropertyChangedCallback(r0)
                return
        }

        @Override // androidx.databinding.l
        public final void setLifecycleOwner(androidx.lifecycle.C r1) {
                r0 = this;
                return
        }
    }

    static {
            int r0 = android.os.Build.VERSION.SDK_INT
            androidx.databinding.ViewDataBinding.f30553L = r0
            androidx.databinding.ViewDataBinding$a r0 = new androidx.databinding.ViewDataBinding$a
            r0.<init>()
            androidx.databinding.ViewDataBinding.f30555Q = r0
            androidx.databinding.ViewDataBinding$b r0 = new androidx.databinding.ViewDataBinding$b
            r0.<init>()
            androidx.databinding.ViewDataBinding.f30556T = r0
            androidx.databinding.ViewDataBinding$c r0 = new androidx.databinding.ViewDataBinding$c
            r0.<init>()
            androidx.databinding.ViewDataBinding.f30557U = r0
            java.lang.ref.ReferenceQueue r0 = new java.lang.ref.ReferenceQueue
            r0.<init>()
            androidx.databinding.ViewDataBinding.f30558V = r0
            androidx.databinding.ViewDataBinding$d r0 = new androidx.databinding.ViewDataBinding$d
            r0.<init>()
            androidx.databinding.ViewDataBinding.f30559W = r0
            return
    }

    public ViewDataBinding(java.lang.Object r3, android.view.View r4, int r5) {
            r2 = this;
            r0 = 0
            if (r3 != 0) goto L5
            r3 = r0
            goto Lb
        L5:
            boolean r1 = r3 instanceof androidx.databinding.f
            if (r1 == 0) goto L4e
            androidx.databinding.f r3 = (androidx.databinding.f) r3
        Lb:
            r2.<init>()
            androidx.databinding.ViewDataBinding$e r1 = new androidx.databinding.ViewDataBinding$e
            r1.<init>(r2)
            r2.f30561a = r1
            r1 = 0
            r2.f30562b = r1
            r2.f30570k = r3
            androidx.databinding.q[] r3 = new androidx.databinding.q[r5]
            r2.f30563c = r3
            r2.f30564d = r4
            android.os.Looper r3 = android.os.Looper.myLooper()
            if (r3 == 0) goto L46
            boolean r3 = androidx.databinding.ViewDataBinding.f30554M
            if (r3 == 0) goto L38
            android.view.Choreographer r3 = android.view.Choreographer.getInstance()
            r2.f30567g = r3
            androidx.databinding.o r3 = new androidx.databinding.o
            r3.<init>(r2)
            r2.f30568h = r3
            return
        L38:
            r2.f30568h = r0
            android.os.Handler r3 = new android.os.Handler
            android.os.Looper r4 = android.os.Looper.myLooper()
            r3.<init>(r4)
            r2.f30569j = r3
            return
        L46:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "DataBinding must be created in view's UI Thread"
            r2.<init>(r3)
            throw r2
        L4e:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent"
            r2.<init>(r3)
            throw r2
    }

    public static java.lang.Object[] C(androidx.databinding.f r6, android.view.View r7, int r8, androidx.databinding.ViewDataBinding.f r9, android.util.SparseIntArray r10) {
            java.lang.Object[] r2 = new java.lang.Object[r8]
            r5 = 1
            r0 = r6
            r1 = r7
            r3 = r9
            r4 = r10
            z(r0, r1, r2, r3, r4, r5)
            return r2
    }

    public static java.lang.Object[] G(androidx.databinding.f r6, android.view.View[] r7, int r8, android.util.SparseIntArray r9) {
            java.lang.Object[] r2 = new java.lang.Object[r8]
            r8 = 0
        L3:
            int r0 = r7.length
            if (r8 >= r0) goto L12
            r1 = r7[r8]
            r5 = 1
            r3 = 0
            r0 = r6
            r4 = r9
            z(r0, r1, r2, r3, r4, r5)
            int r8 = r8 + 1
            goto L3
        L12:
            return r2
    }

    public static float c0(java.lang.Float r0) {
            if (r0 != 0) goto L4
            r0 = 0
            return r0
        L4:
            float r0 = r0.floatValue()
            return r0
    }

    public static int e0(java.lang.Integer r0) {
            if (r0 != 0) goto L4
            r0 = 0
            return r0
        L4:
            int r0 = r0.intValue()
            return r0
    }

    public static boolean f0(java.lang.Boolean r0) {
            if (r0 != 0) goto L4
            r0 = 0
            return r0
        L4:
            boolean r0 = r0.booleanValue()
            return r0
    }

    public static androidx.databinding.ViewDataBinding o(android.view.View r1) {
            if (r1 == 0) goto Lc
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            java.lang.Object r1 = r1.getTag(r0)
            androidx.databinding.ViewDataBinding r1 = (androidx.databinding.ViewDataBinding) r1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    public static int p(android.view.View r0, int r1) {
            android.content.Context r0 = r0.getContext()
            int r0 = r0.getColor(r1)
            return r0
    }

    public static java.lang.Object r(java.lang.Object[] r1) {
            if (r1 == 0) goto La
            int r0 = r1.length
            if (r0 > 0) goto L6
            goto La
        L6:
            r0 = 0
            r1 = r1[r0]
            return r1
        La:
            r1 = 0
            return r1
    }

    public static java.lang.Object t(int r1, java.util.List r2) {
            if (r2 == 0) goto L10
            if (r1 < 0) goto L10
            int r0 = r2.size()
            if (r1 < r0) goto Lb
            goto L10
        Lb:
            java.lang.Object r1 = r2.get(r1)
            return r1
        L10:
            r1 = 0
            return r1
    }

    public static <T extends androidx.databinding.ViewDataBinding> T w(android.view.LayoutInflater r1, int r2, android.view.ViewGroup r3, boolean r4, java.lang.Object r5) {
            if (r5 != 0) goto L4
            r5 = 0
            goto La
        L4:
            boolean r0 = r5 instanceof androidx.databinding.f
            if (r0 == 0) goto Lf
            androidx.databinding.f r5 = (androidx.databinding.f) r5
        La:
            androidx.databinding.ViewDataBinding r1 = androidx.databinding.g.d(r1, r2, r3, r4, r5)
            return r1
        Lf:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent"
            r1.<init>(r2)
            throw r1
    }

    public static void z(androidx.databinding.f r21, android.view.View r22, java.lang.Object[] r23, androidx.databinding.ViewDataBinding.f r24, android.util.SparseIntArray r25, boolean r26) {
            r0 = r21
            r1 = r22
            r3 = r24
            r4 = r25
            androidx.databinding.ViewDataBinding r2 = o(r1)
            if (r2 == 0) goto L10
            goto L1e8
        L10:
            java.lang.Object r2 = r1.getTag()
            boolean r5 = r2 instanceof java.lang.String
            if (r5 == 0) goto L1b
            java.lang.String r2 = (java.lang.String) r2
            goto L1c
        L1b:
            r2 = 0
        L1c:
            r7 = 48
            r9 = 1
            java.lang.String r10 = "layout"
            r11 = -1
            if (r26 == 0) goto L68
            if (r2 == 0) goto L68
            boolean r5 = r2.startsWith(r10)
            if (r5 == 0) goto L68
            r5 = 95
            int r5 = r2.lastIndexOf(r5)
            if (r5 <= 0) goto L91
            int r5 = r5 + r9
            int r12 = r2.length()
            if (r12 != r5) goto L3c
            goto L91
        L3c:
            r13 = r5
        L3d:
            if (r13 >= r12) goto L4d
            char r14 = r2.charAt(r13)
            boolean r14 = java.lang.Character.isDigit(r14)
            if (r14 != 0) goto L4a
            goto L91
        L4a:
            int r13 = r13 + 1
            goto L3d
        L4d:
            int r12 = r2.length()
            r13 = 0
        L52:
            if (r5 >= r12) goto L5f
            int r13 = r13 * 10
            char r14 = r2.charAt(r5)
            int r14 = r14 - r7
            int r13 = r13 + r14
            int r5 = r5 + 1
            goto L52
        L5f:
            r2 = r23[r13]
            if (r2 != 0) goto L65
            r23[r13] = r1
        L65:
            if (r3 != 0) goto L8f
            goto L8e
        L68:
            if (r2 == 0) goto L91
            java.lang.String r5 = "binding_"
            boolean r5 = r2.startsWith(r5)
            if (r5 == 0) goto L91
            int r5 = r2.length()
            r12 = 8
            r13 = 0
        L79:
            if (r12 >= r5) goto L86
            int r13 = r13 * 10
            char r14 = r2.charAt(r12)
            int r14 = r14 - r7
            int r13 = r13 + r14
            int r12 = r12 + 1
            goto L79
        L86:
            r2 = r23[r13]
            if (r2 != 0) goto L8c
            r23[r13] = r1
        L8c:
            if (r3 != 0) goto L8f
        L8e:
            r13 = r11
        L8f:
            r2 = r9
            goto L93
        L91:
            r13 = r11
            r2 = 0
        L93:
            if (r2 != 0) goto La9
            int r2 = r1.getId()
            if (r2 <= 0) goto La9
            if (r4 == 0) goto La9
            int r2 = r4.get(r2, r11)
            if (r2 < 0) goto La9
            r5 = r23[r2]
            if (r5 != 0) goto La9
            r23[r2] = r1
        La9:
            boolean r2 = r1 instanceof android.view.ViewGroup
            if (r2 == 0) goto L1e8
            r12 = r1
            android.view.ViewGroup r12 = (android.view.ViewGroup) r12
            int r14 = r12.getChildCount()
            r1 = 0
            r2 = 0
        Lb6:
            if (r1 >= r14) goto L1e8
            android.view.View r5 = r12.getChildAt(r1)
            if (r13 < 0) goto L1c6
            java.lang.Object r15 = r5.getTag()
            boolean r15 = r15 instanceof java.lang.String
            if (r15 == 0) goto L1c6
            java.lang.Object r15 = r5.getTag()
            java.lang.String r15 = (java.lang.String) r15
            java.lang.String r6 = "_0"
            boolean r6 = r15.endsWith(r6)
            if (r6 == 0) goto L1c6
            boolean r6 = r15.startsWith(r10)
            if (r6 == 0) goto L1c6
            r6 = 47
            int r16 = r15.indexOf(r6)
            if (r16 <= 0) goto L1c6
            int r6 = r15.indexOf(r6)
            int r6 = r6 + r9
            int r16 = r15.length()
            int r11 = r16 + (-2)
            java.lang.CharSequence r6 = r15.subSequence(r6, r11)
            java.lang.String[][] r11 = r3.f30574a
            r11 = r11[r13]
            int r15 = r11.length
            r7 = r2
        Lf7:
            if (r7 >= r15) goto L105
            r8 = r11[r7]
            boolean r8 = android.text.TextUtils.equals(r6, r8)
            if (r8 == 0) goto L102
            goto L106
        L102:
            int r7 = r7 + 1
            goto Lf7
        L105:
            r7 = -1
        L106:
            if (r7 < 0) goto L1c6
            int r2 = r7 + 1
            int[][] r6 = r3.f30575b
            r6 = r6[r13]
            r6 = r6[r7]
            int[][] r8 = r3.f30576c
            r8 = r8[r13]
            r7 = r8[r7]
            android.view.View r8 = r12.getChildAt(r1)
            java.lang.Object r8 = r8.getTag()
            java.lang.String r8 = (java.lang.String) r8
            r11 = 0
            java.lang.String r15 = J3.F.c(r9, r11, r8)
            r17 = r9
            int r9 = r15.length()
            int r11 = r12.getChildCount()
            int r18 = r1 + 1
            r3 = r1
            r26 = r2
            r2 = r18
        L136:
            if (r2 >= r11) goto L197
            android.view.View r18 = r12.getChildAt(r2)
            r19 = r2
            java.lang.Object r2 = r18.getTag()
            boolean r2 = r2 instanceof java.lang.String
            if (r2 == 0) goto L14d
            java.lang.Object r2 = r18.getTag()
            java.lang.String r2 = (java.lang.String) r2
            goto L14e
        L14d:
            r2 = 0
        L14e:
            if (r2 == 0) goto L18e
            boolean r18 = r2.startsWith(r15)
            if (r18 == 0) goto L18e
            int r4 = r2.length()
            r18 = r6
            int r6 = r8.length()
            if (r4 != r6) goto L171
            int r4 = r2.length()
            int r4 = r4 + (-1)
            char r4 = r2.charAt(r4)
            r6 = 48
            if (r4 != r6) goto L173
            goto L199
        L171:
            r6 = 48
        L173:
            int r4 = r2.length()
            if (r4 != r9) goto L17a
            goto L190
        L17a:
            r6 = r9
        L17b:
            if (r6 >= r4) goto L18b
            char r20 = r2.charAt(r6)
            boolean r20 = java.lang.Character.isDigit(r20)
            if (r20 != 0) goto L188
            goto L190
        L188:
            int r6 = r6 + 1
            goto L17b
        L18b:
            r3 = r19
            goto L190
        L18e:
            r18 = r6
        L190:
            int r2 = r19 + 1
            r4 = r25
            r6 = r18
            goto L136
        L197:
            r18 = r6
        L199:
            if (r3 != r1) goto L1a9
            androidx.databinding.DataBinderMapperImpl r2 = androidx.databinding.g.f30584a
            androidx.databinding.ViewDataBinding r2 = r2.getDataBinder(r0, r5, r7)
            r23[r18] = r2
        L1a3:
            r7 = r26
            r6 = r1
            r1 = r17
            goto L1cb
        L1a9:
            int r3 = r3 - r1
            int r2 = r3 + 1
            android.view.View[] r4 = new android.view.View[r2]
            r6 = 0
        L1af:
            if (r6 >= r2) goto L1bc
            int r8 = r1 + r6
            android.view.View r8 = r12.getChildAt(r8)
            r4[r6] = r8
            int r6 = r6 + 1
            goto L1af
        L1bc:
            androidx.databinding.DataBinderMapperImpl r2 = androidx.databinding.g.f30584a
            androidx.databinding.ViewDataBinding r2 = r2.getDataBinder(r0, r4, r7)
            r23[r18] = r2
            int r1 = r1 + r3
            goto L1a3
        L1c6:
            r17 = r9
            r6 = r1
            r7 = r2
            r1 = 0
        L1cb:
            if (r1 != 0) goto L1d8
            r1 = r5
            r5 = 0
            r2 = r23
            r3 = r24
            r4 = r25
            z(r0, r1, r2, r3, r4, r5)
        L1d8:
            int r1 = r6 + 1
            r0 = r21
            r3 = r24
            r4 = r25
            r2 = r7
            r9 = r17
            r7 = 48
            r11 = -1
            goto Lb6
        L1e8:
            return
    }

    public abstract boolean S(int r1, int r2, java.lang.Object r3);

    public final void a0(int r3, java.lang.Object r4, androidx.databinding.d r5) {
            r2 = this;
            if (r4 != 0) goto L3
            return
        L3:
            androidx.databinding.q[] r0 = r2.f30563c
            r1 = r0[r3]
            if (r1 != 0) goto L1a
            java.lang.ref.ReferenceQueue<androidx.databinding.ViewDataBinding> r1 = androidx.databinding.ViewDataBinding.f30558V
            androidx.databinding.q r1 = r5.a(r2, r3, r1)
            r0[r3] = r1
            androidx.lifecycle.C r2 = r2.f30571x
            if (r2 == 0) goto L1a
            androidx.databinding.l<T> r3 = r1.f30600a
            r3.setLifecycleOwner(r2)
        L1a:
            r1.a()
            r1.f30602c = r4
            androidx.databinding.l<T> r2 = r1.f30600a
            r2.addListener(r4)
            return
    }

    public final void b0() {
            r2 = this;
            androidx.databinding.ViewDataBinding r0 = r2.l
            if (r0 == 0) goto L8
            r0.b0()
            return
        L8:
            androidx.lifecycle.C r0 = r2.f30571x
            if (r0 == 0) goto L1d
            androidx.lifecycle.u r0 = r0.getLifecycle()
            androidx.lifecycle.u$b r0 = r0.b()
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.STARTED
            boolean r0 = r0.a(r1)
            if (r0 != 0) goto L1d
            return
        L1d:
            monitor-enter(r2)
            boolean r0 = r2.f30562b     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L26
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L24
            return
        L24:
            r0 = move-exception
            goto L3e
        L26:
            r0 = 1
            r2.f30562b = r0     // Catch: java.lang.Throwable -> L24
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L24
            boolean r0 = androidx.databinding.ViewDataBinding.f30554M
            if (r0 == 0) goto L36
            android.view.Choreographer r0 = r2.f30567g
            androidx.databinding.o r2 = r2.f30568h
            r0.postFrameCallback(r2)
            return
        L36:
            android.os.Handler r0 = r2.f30569j
            androidx.databinding.ViewDataBinding$e r2 = r2.f30561a
            r0.post(r2)
            return
        L3e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L24
            throw r0
    }

    public void g0(androidx.lifecycle.C r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.fragment.app.ComponentCallbacksC2867o
            androidx.lifecycle.C r0 = r3.f30571x
            if (r0 != r4) goto L7
            goto L3c
        L7:
            if (r0 == 0) goto L12
            androidx.lifecycle.u r0 = r0.getLifecycle()
            androidx.databinding.ViewDataBinding$g r1 = r3.f30572y
            r0.d(r1)
        L12:
            r3.f30571x = r4
            if (r4 == 0) goto L2a
            androidx.databinding.ViewDataBinding$g r0 = r3.f30572y
            if (r0 != 0) goto L21
            androidx.databinding.ViewDataBinding$g r0 = new androidx.databinding.ViewDataBinding$g
            r0.<init>(r3)
            r3.f30572y = r0
        L21:
            androidx.lifecycle.u r0 = r4.getLifecycle()
            androidx.databinding.ViewDataBinding$g r1 = r3.f30572y
            r0.a(r1)
        L2a:
            androidx.databinding.q[] r3 = r3.f30563c
            int r0 = r3.length
            r1 = 0
        L2e:
            if (r1 >= r0) goto L3c
            r2 = r3[r1]
            if (r2 == 0) goto L39
            androidx.databinding.l<T> r2 = r2.f30600a
            r2.setLifecycleOwner(r4)
        L39:
            int r1 = r1 + 1
            goto L2e
        L3c:
            return
    }

    public final void h0(android.view.View r2) {
            r1 = this;
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r0, r1)
            return
    }

    public final void i0(android.view.View[] r5) {
            r4 = this;
            int r0 = r5.length
            r1 = 0
        L2:
            if (r1 >= r0) goto Lf
            r2 = r5[r1]
            r3 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r3, r4)
            int r1 = r1 + 1
            goto L2
        Lf:
            return
    }

    public abstract boolean j0(int r1, java.lang.Object r2);

    public final void k(java.lang.Class<?> r3) {
            r2 = this;
            androidx.databinding.f r0 = r2.f30570k
            if (r0 == 0) goto L5
            return
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Required DataBindingComponent is null in class "
            r0.<init>(r1)
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getSimpleName()
            r0.append(r2)
            java.lang.String r2 = ". A BindingAdapter in "
            r0.append(r2)
            java.lang.String r2 = r3.getCanonicalName()
            r0.append(r2)
            java.lang.String r2 = " is not static and requires an object to use, retrieved from the DataBindingComponent. If you don't use an inflation method taking a DataBindingComponent, use DataBindingUtil.setDefaultComponent or make all BindingAdapter methods static."
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>(r2)
            throw r3
    }

    public final void k0() {
            r3 = this;
            androidx.databinding.q[] r3 = r3.f30563c
            int r0 = r3.length
            r1 = 0
        L4:
            if (r1 >= r0) goto L10
            r2 = r3[r1]
            if (r2 == 0) goto Ld
            r2.a()
        Ld:
            int r1 = r1 + 1
            goto L4
        L10:
            return
    }

    public abstract void l();

    public final void m() {
            r2 = this;
            boolean r0 = r2.f30566f
            if (r0 == 0) goto L8
            r2.b0()
            return
        L8:
            boolean r0 = r2.v()
            if (r0 != 0) goto Lf
            return
        Lf:
            r0 = 1
            r2.f30566f = r0
            androidx.databinding.c<androidx.databinding.m, androidx.databinding.ViewDataBinding, java.lang.Void> r1 = r2.f30565e
            if (r1 == 0) goto L19
            r1.c(r2, r0)
        L19:
            r2.l()
            androidx.databinding.c<androidx.databinding.m, androidx.databinding.ViewDataBinding, java.lang.Void> r0 = r2.f30565e
            if (r0 == 0) goto L24
            r1 = 3
            r0.c(r2, r1)
        L24:
            r0 = 0
            r2.f30566f = r0
            return
    }

    public final void m0(int r5, androidx.lifecycle.H r6) {
            r4 = this;
            r0 = 1
            r4.f30560H = r0
            r0 = 0
            androidx.databinding.ViewDataBinding$b r1 = androidx.databinding.ViewDataBinding.f30556T     // Catch: java.lang.Throwable -> L2a
            if (r6 != 0) goto L12
            androidx.databinding.q[] r6 = r4.f30563c     // Catch: java.lang.Throwable -> L2a
            r5 = r6[r5]     // Catch: java.lang.Throwable -> L2a
            if (r5 == 0) goto L27
            r5.a()     // Catch: java.lang.Throwable -> L2a
            goto L27
        L12:
            androidx.databinding.q[] r2 = r4.f30563c     // Catch: java.lang.Throwable -> L2a
            r2 = r2[r5]     // Catch: java.lang.Throwable -> L2a
            if (r2 != 0) goto L1c
            r4.a0(r5, r6, r1)     // Catch: java.lang.Throwable -> L2a
            goto L27
        L1c:
            T r3 = r2.f30602c     // Catch: java.lang.Throwable -> L2a
            if (r3 != r6) goto L21
            goto L27
        L21:
            r2.a()     // Catch: java.lang.Throwable -> L2a
            r4.a0(r5, r6, r1)     // Catch: java.lang.Throwable -> L2a
        L27:
            r4.f30560H = r0
            return
        L2a:
            r5 = move-exception
            r4.f30560H = r0
            throw r5
    }

    public final void n() {
            r1 = this;
            androidx.databinding.ViewDataBinding r0 = r1.l
            if (r0 != 0) goto L8
            r1.m()
            return
        L8:
            r0.n()
            return
    }

    public final void n0(int r4, androidx.databinding.h r5) {
            r3 = this;
            if (r5 != 0) goto Lc
            androidx.databinding.q[] r3 = r3.f30563c
            r3 = r3[r4]
            if (r3 == 0) goto L1c
            r3.a()
            return
        Lc:
            androidx.databinding.q[] r0 = r3.f30563c
            r0 = r0[r4]
            androidx.databinding.ViewDataBinding$a r1 = androidx.databinding.ViewDataBinding.f30555Q
            if (r0 != 0) goto L18
            r3.a0(r4, r5, r1)
            return
        L18:
            T r2 = r0.f30602c
            if (r2 != r5) goto L1d
        L1c:
            return
        L1d:
            r0.a()
            r3.a0(r4, r5, r1)
            return
    }

    public abstract boolean v();

    public abstract void x();
}
