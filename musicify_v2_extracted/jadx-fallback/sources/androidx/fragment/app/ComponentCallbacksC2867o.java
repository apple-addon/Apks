package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ComponentCallbacksC2867o implements android.content.ComponentCallbacks, android.view.View.OnCreateContextMenuListener, androidx.lifecycle.C, androidx.lifecycle.g0, androidx.lifecycle.InterfaceC2919q, p218k5.e {
    static final int ACTIVITY_CREATED = 4;
    static final int ATTACHED = 0;
    static final int AWAITING_ENTER_EFFECTS = 6;
    static final int AWAITING_EXIT_EFFECTS = 3;
    static final int CREATED = 1;
    static final int INITIALIZING = -1;
    static final int RESUMED = 7;
    static final int STARTED = 5;
    static final java.lang.Object USE_DEFAULT_TRANSITION = null;
    static final int VIEW_CREATED = 2;
    boolean mAdded;
    androidx.fragment.app.ComponentCallbacksC2867o.k mAnimationInfo;
    android.os.Bundle mArguments;
    int mBackStackNesting;
    boolean mBeingSaved;
    private boolean mCalled;
    androidx.fragment.app.G mChildFragmentManager;
    android.view.ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    androidx.lifecycle.e0.c mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    androidx.fragment.app.G mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    androidx.fragment.app.AbstractC2876y<?> mHost;
    boolean mInLayout;
    boolean mIsCreated;
    private java.lang.Boolean mIsPrimaryNavigationFragment;
    android.view.LayoutInflater mLayoutInflater;
    androidx.lifecycle.D mLifecycleRegistry;
    androidx.lifecycle.AbstractC2922u.b mMaxState;
    boolean mMenuVisible;
    private final java.util.concurrent.atomic.AtomicInteger mNextLocalRequestCode;
    private final java.util.ArrayList<androidx.fragment.app.ComponentCallbacksC2867o.m> mOnPreAttachedListeners;
    androidx.fragment.app.ComponentCallbacksC2867o mParentFragment;
    boolean mPerformedCreateView;
    java.lang.Runnable mPostponedDurationRunnable;
    android.os.Handler mPostponedHandler;
    public java.lang.String mPreviousWho;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    android.os.Bundle mSavedFragmentState;
    private final androidx.fragment.app.ComponentCallbacksC2867o.m mSavedStateAttachListener;
    p218k5.d mSavedStateRegistryController;
    java.lang.Boolean mSavedUserVisibleHint;
    android.os.Bundle mSavedViewRegistryState;
    android.util.SparseArray<android.os.Parcelable> mSavedViewState;
    int mState;
    java.lang.String mTag;
    androidx.fragment.app.ComponentCallbacksC2867o mTarget;
    int mTargetRequestCode;
    java.lang.String mTargetWho;
    boolean mUserVisibleHint;
    android.view.View mView;
    androidx.fragment.app.Z mViewLifecycleOwner;
    androidx.lifecycle.MutableLiveData<androidx.lifecycle.C> mViewLifecycleOwnerLiveData;
    java.lang.String mWho;

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: renamed from: androidx.fragment.app.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a<I> extends p152h.c<I> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.concurrent.atomic.AtomicReference f31102a;

        public a(java.util.concurrent.atomic.AtomicReference r1) {
                r0 = this;
                r0.f31102a = r1
                r0.<init>()
                return
        }

        @Override // p152h.c
        public final void a(java.lang.Object r1, k2.d.a r2) {
                r0 = this;
                java.util.concurrent.atomic.AtomicReference r0 = r0.f31102a
                java.lang.Object r0 = r0.get()
                h.c r0 = (p152h.c) r0
                if (r0 == 0) goto Le
                r0.a(r1, r2)
                return
            Le:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "Operation cannot be started before fragment is in created state"
                r0.<init>(r1)
                throw r0
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f31103a;

        public b(androidx.fragment.app.ComponentCallbacksC2867o r1) {
                r0 = this;
                r0.<init>()
                r0.f31103a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                androidx.fragment.app.o r0 = r0.f31103a
                r0.startPostponedEnterTransition()
                return
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends androidx.fragment.app.ComponentCallbacksC2867o.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f31104a;

        public c(androidx.fragment.app.ComponentCallbacksC2867o r1) {
                r0 = this;
                r0.f31104a = r1
                r0.<init>()
                return
        }

        @Override // androidx.fragment.app.ComponentCallbacksC2867o.m
        public final void a() {
                r2 = this;
                androidx.fragment.app.o r2 = r2.f31104a
                k5.d r0 = r2.mSavedStateRegistryController
                m5.b r0 = r0.f61876a
                r0.a()
                androidx.lifecycle.U.b(r2)
                android.os.Bundle r0 = r2.mSavedFragmentState
                if (r0 == 0) goto L17
                java.lang.String r1 = "registryState"
                android.os.Bundle r0 = r0.getBundle(r1)
                goto L18
            L17:
                r0 = 0
            L18:
                k5.d r2 = r2.mSavedStateRegistryController
                r2.a(r0)
                return
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f31105a;

        public d(androidx.fragment.app.ComponentCallbacksC2867o r1) {
                r0 = this;
                r0.<init>()
                r0.f31105a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                androidx.fragment.app.o r1 = r1.f31105a
                r0 = 0
                r1.callStartTransitionListener(r0)
                return
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.d0 f31106a;

        public e(androidx.fragment.app.d0 r1) {
                r0 = this;
                r0.<init>()
                r0.f31106a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                androidx.fragment.app.d0 r0 = r0.f31106a
                r0.c()
                return
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f extends androidx.fragment.app.AbstractC2873v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f31107a;

        public f(androidx.fragment.app.ComponentCallbacksC2867o r1) {
                r0 = this;
                r0.<init>()
                r0.f31107a = r1
                return
        }

        @Override // androidx.fragment.app.AbstractC2873v
        public final android.view.View c(int r3) {
                r2 = this;
                androidx.fragment.app.o r2 = r2.f31107a
                android.view.View r0 = r2.mView
                if (r0 == 0) goto Lb
                android.view.View r2 = r0.findViewById(r3)
                return r2
            Lb:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Fragment "
                r0.<init>(r1)
                r0.append(r2)
                java.lang.String r2 = " does not have a view"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                r3.<init>(r2)
                throw r3
        }

        @Override // androidx.fragment.app.AbstractC2873v
        public final boolean f() {
                r0 = this;
                androidx.fragment.app.o r0 = r0.f31107a
                android.view.View r0 = r0.mView
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$g */
    /* JADX INFO: compiled from: MusicApp */
    public class g implements androidx.lifecycle.A {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f31108a;

        public g(androidx.fragment.app.ComponentCallbacksC2867o r1) {
                r0 = this;
                r0.<init>()
                r0.f31108a = r1
                return
        }

        @Override // androidx.lifecycle.A
        public final void i(androidx.lifecycle.C r1, androidx.lifecycle.AbstractC2922u.a r2) {
                r0 = this;
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_STOP
                if (r2 != r1) goto Ld
                androidx.fragment.app.o r0 = r0.f31108a
                android.view.View r0 = r0.mView
                if (r0 == 0) goto Ld
                r0.cancelPendingInputEvents()
            Ld:
                return
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$h */
    /* JADX INFO: compiled from: MusicApp */
    public class h implements p389t.a<java.lang.Void, p152h.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f31109a;

        public h(androidx.fragment.app.ComponentCallbacksC2867o r1) {
                r0 = this;
                r0.<init>()
                r0.f31109a = r1
                return
        }

        @Override // p389t.a, Tf.e
        public final java.lang.Object apply(java.lang.Object r2) {
                r1 = this;
                java.lang.Void r2 = (java.lang.Void) r2
                androidx.fragment.app.o r1 = r1.f31109a
                androidx.fragment.app.y<?> r2 = r1.mHost
                boolean r0 = r2 instanceof p152h.i
                if (r0 == 0) goto L11
                h.i r2 = (p152h.i) r2
                h.e r1 = r2.e()
                return r1
            L11:
                androidx.fragment.app.t r1 = r1.requireActivity()
                e.i$e r1 = r1.f57012j
                return r1
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$i */
    /* JADX INFO: compiled from: MusicApp */
    public class i implements p389t.a<java.lang.Void, p152h.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p152h.e f31110a;

        public i(p152h.e r1) {
                r0 = this;
                r0.<init>()
                r0.f31110a = r1
                return
        }

        @Override // p389t.a, Tf.e
        public final java.lang.Object apply(java.lang.Object r1) {
                r0 = this;
                java.lang.Void r1 = (java.lang.Void) r1
                h.e r0 = r0.f31110a
                return r0
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$j */
    /* JADX INFO: compiled from: MusicApp */
    public class j extends androidx.fragment.app.ComponentCallbacksC2867o.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p389t.a f31111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.concurrent.atomic.AtomicReference f31112b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p171i.a f31113c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p152h.b f31114d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f31115e;

        public j(androidx.fragment.app.ComponentCallbacksC2867o r1, p389t.a r2, java.util.concurrent.atomic.AtomicReference r3, p171i.a r4, p152h.b r5) {
                r0 = this;
                r0.f31115e = r1
                r0.f31111a = r2
                r0.f31112b = r3
                r0.f31113c = r4
                r0.f31114d = r5
                r0.<init>()
                return
        }

        @Override // androidx.fragment.app.ComponentCallbacksC2867o.m
        public final void a() {
                r5 = this;
                androidx.fragment.app.o r0 = r5.f31115e
                java.lang.String r1 = r0.generateActivityResultKey()
                t.a r2 = r5.f31111a
                r3 = 0
                java.lang.Object r2 = r2.apply(r3)
                h.e r2 = (p152h.e) r2
                i.a r3 = r5.f31113c
                h.b r4 = r5.f31114d
                h.g r0 = r2.c(r1, r0, r3, r4)
                java.util.concurrent.atomic.AtomicReference r5 = r5.f31112b
                r5.set(r0)
                return
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$k */
    /* JADX INFO: compiled from: MusicApp */
    public static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f31116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f31117b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f31118c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f31119d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f31120e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f31121f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.util.ArrayList<java.lang.String> f31122g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public java.util.ArrayList<java.lang.String> f31123h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public java.lang.Object f31124i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public java.lang.Object f31125j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public java.lang.Object f31126k;
        public java.lang.Object l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public java.lang.Object f31127m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public java.lang.Object f31128n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public java.lang.Boolean f31129o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public java.lang.Boolean f31130p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public p215k2.w f31131q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public p215k2.w f31132r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public float f31133s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public android.view.View f31134t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f31135u;
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$l */
    /* JADX INFO: compiled from: MusicApp */
    public static class l extends java.lang.RuntimeException {
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$m */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class m {
        public m() {
                r0 = this;
                r0.<init>()
                return
        }

        public abstract void a();
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$n */
    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.SuppressLint({"BanParcelableUsage, ParcelClassLoader"})
    public static class n implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<androidx.fragment.app.ComponentCallbacksC2867o.n> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Bundle f31136a;

        /* JADX INFO: renamed from: androidx.fragment.app.o$n$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.ClassLoaderCreator<androidx.fragment.app.ComponentCallbacksC2867o.n> {
            @Override // android.os.Parcelable.Creator
            public final java.lang.Object createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    androidx.fragment.app.o$n r1 = new androidx.fragment.app.o$n
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final androidx.fragment.app.ComponentCallbacksC2867o.n createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                    r0 = this;
                    androidx.fragment.app.o$n r0 = new androidx.fragment.app.o$n
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final java.lang.Object[] newArray(int r1) {
                    r0 = this;
                    androidx.fragment.app.o$n[] r0 = new androidx.fragment.app.ComponentCallbacksC2867o.n[r1]
                    return r0
            }
        }

        static {
                androidx.fragment.app.o$n$a r0 = new androidx.fragment.app.o$n$a
                r0.<init>()
                androidx.fragment.app.ComponentCallbacksC2867o.n.CREATOR = r0
                return
        }

        public n(android.os.Bundle r1) {
                r0 = this;
                r0.<init>()
                r0.f31136a = r1
                return
        }

        public n(android.os.Parcel r1, java.lang.ClassLoader r2) {
                r0 = this;
                r0.<init>()
                android.os.Bundle r1 = r1.readBundle()
                r0.f31136a = r1
                if (r2 == 0) goto L10
                if (r1 == 0) goto L10
                r1.setClassLoader(r2)
            L10:
                return
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                android.os.Bundle r0 = r0.f31136a
                r1.writeBundle(r0)
                return
        }
    }

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            androidx.fragment.app.ComponentCallbacksC2867o.USE_DEFAULT_TRANSITION = r0
            return
    }

    public ComponentCallbacksC2867o() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.mState = r0
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r0 = r0.toString()
            r1.mWho = r0
            r0 = 0
            r1.mTargetWho = r0
            r1.mIsPrimaryNavigationFragment = r0
            androidx.fragment.app.H r0 = new androidx.fragment.app.H
            r0.<init>()
            r1.mChildFragmentManager = r0
            r0 = 1
            r1.mMenuVisible = r0
            r1.mUserVisibleHint = r0
            androidx.fragment.app.o$b r0 = new androidx.fragment.app.o$b
            r0.<init>(r1)
            r1.mPostponedDurationRunnable = r0
            androidx.lifecycle.u$b r0 = androidx.lifecycle.AbstractC2922u.b.RESUMED
            r1.mMaxState = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.mViewLifecycleOwnerLiveData = r0
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r0.<init>()
            r1.mNextLocalRequestCode = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mOnPreAttachedListeners = r0
            androidx.fragment.app.o$c r0 = new androidx.fragment.app.o$c
            r0.<init>(r1)
            r1.mSavedStateAttachListener = r0
            r1.initLifecycle()
            return
    }

    public ComponentCallbacksC2867o(int r1) {
            r0 = this;
            r0.<init>()
            r0.mContentLayoutId = r1
            return
    }

    public static /* synthetic */ void c1(androidx.fragment.app.ComponentCallbacksC2867o r0) {
            r0.lambda$performCreateView$0()
            return
    }

    private androidx.fragment.app.ComponentCallbacksC2867o.k ensureAnimationInfo() {
            r3 = this;
            androidx.fragment.app.o$k r0 = r3.mAnimationInfo
            if (r0 != 0) goto L24
            androidx.fragment.app.o$k r0 = new androidx.fragment.app.o$k
            r0.<init>()
            r1 = 0
            r0.f31124i = r1
            java.lang.Object r2 = androidx.fragment.app.ComponentCallbacksC2867o.USE_DEFAULT_TRANSITION
            r0.f31125j = r2
            r0.f31126k = r1
            r0.l = r2
            r0.f31127m = r1
            r0.f31128n = r2
            r0.f31131q = r1
            r0.f31132r = r1
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.f31133s = r2
            r0.f31134t = r1
            r3.mAnimationInfo = r0
        L24:
            androidx.fragment.app.o$k r3 = r3.mAnimationInfo
            return r3
    }

    private int getMinimumMaxLifecycleState() {
            r2 = this;
            androidx.lifecycle.u$b r0 = r2.mMaxState
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.INITIALIZED
            if (r0 == r1) goto L1a
            androidx.fragment.app.o r1 = r2.mParentFragment
            if (r1 != 0) goto Lb
            goto L1a
        Lb:
            int r0 = r0.ordinal()
            androidx.fragment.app.o r2 = r2.mParentFragment
            int r2 = r2.getMinimumMaxLifecycleState()
            int r2 = java.lang.Math.min(r0, r2)
            return r2
        L1a:
            int r2 = r0.ordinal()
            return r2
    }

    private androidx.fragment.app.ComponentCallbacksC2867o getTargetFragment(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L21
            W2.b$b r3 = W2.b.f24733a
            W2.f r3 = new W2.f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Attempting to get target fragment from fragment "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r3.<init>(r2, r0)
            W2.b.b(r3)
            W2.b$b r3 = W2.b.a(r2)
            r3.getClass()
        L21:
            androidx.fragment.app.o r3 = r2.mTarget
            if (r3 == 0) goto L26
            return r3
        L26:
            androidx.fragment.app.G r3 = r2.mFragmentManager
            if (r3 == 0) goto L35
            java.lang.String r2 = r2.mTargetWho
            if (r2 == 0) goto L35
            androidx.fragment.app.Q r3 = r3.f30883c
            androidx.fragment.app.o r2 = r3.b(r2)
            return r2
        L35:
            r2 = 0
            return r2
    }

    private void initLifecycle() {
            r3 = this;
            androidx.lifecycle.D r0 = new androidx.lifecycle.D
            r0.<init>(r3)
            r3.mLifecycleRegistry = r0
            m5.b r0 = new m5.b
            I.x0 r1 = new I.x0
            r2 = 9
            r1.<init>(r3, r2)
            r0.<init>(r3, r1)
            k5.d r1 = new k5.d
            r1.<init>(r0)
            r3.mSavedStateRegistryController = r1
            r0 = 0
            r3.mDefaultFactory = r0
            java.util.ArrayList<androidx.fragment.app.o$m> r0 = r3.mOnPreAttachedListeners
            androidx.fragment.app.o$m r1 = r3.mSavedStateAttachListener
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L2c
            androidx.fragment.app.o$m r0 = r3.mSavedStateAttachListener
            r3.registerOnPreAttachListener(r0)
        L2c:
            return
    }

    @java.lang.Deprecated
    public static androidx.fragment.app.ComponentCallbacksC2867o instantiate(android.content.Context r1, java.lang.String r2) {
            r0 = 0
            androidx.fragment.app.o r1 = instantiate(r1, r2, r0)
            return r1
    }

    @java.lang.Deprecated
    public static androidx.fragment.app.ComponentCallbacksC2867o instantiate(android.content.Context r4, java.lang.String r5, android.os.Bundle r6) {
            java.lang.String r0 = ": make sure class name exists, is public, and has an empty constructor that is public"
            java.lang.String r1 = "Unable to instantiate fragment "
            java.lang.ClassLoader r4 = r4.getClassLoader()     // Catch: java.lang.reflect.InvocationTargetException -> L2c java.lang.NoSuchMethodException -> L2e java.lang.IllegalAccessException -> L30 java.lang.InstantiationException -> L32
            java.lang.Class r4 = androidx.fragment.app.C2875x.c(r4, r5)     // Catch: java.lang.reflect.InvocationTargetException -> L2c java.lang.NoSuchMethodException -> L2e java.lang.IllegalAccessException -> L30 java.lang.InstantiationException -> L32
            r2 = 0
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch: java.lang.reflect.InvocationTargetException -> L2c java.lang.NoSuchMethodException -> L2e java.lang.IllegalAccessException -> L30 java.lang.InstantiationException -> L32
            java.lang.reflect.Constructor r4 = r4.getConstructor(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L2c java.lang.NoSuchMethodException -> L2e java.lang.IllegalAccessException -> L30 java.lang.InstantiationException -> L32
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.reflect.InvocationTargetException -> L2c java.lang.NoSuchMethodException -> L2e java.lang.IllegalAccessException -> L30 java.lang.InstantiationException -> L32
            java.lang.Object r4 = r4.newInstance(r2)     // Catch: java.lang.reflect.InvocationTargetException -> L2c java.lang.NoSuchMethodException -> L2e java.lang.IllegalAccessException -> L30 java.lang.InstantiationException -> L32
            androidx.fragment.app.o r4 = (androidx.fragment.app.ComponentCallbacksC2867o) r4     // Catch: java.lang.reflect.InvocationTargetException -> L2c java.lang.NoSuchMethodException -> L2e java.lang.IllegalAccessException -> L30 java.lang.InstantiationException -> L32
            if (r6 == 0) goto L34
            java.lang.Class r2 = r4.getClass()     // Catch: java.lang.reflect.InvocationTargetException -> L2c java.lang.NoSuchMethodException -> L2e java.lang.IllegalAccessException -> L30 java.lang.InstantiationException -> L32
            java.lang.ClassLoader r2 = r2.getClassLoader()     // Catch: java.lang.reflect.InvocationTargetException -> L2c java.lang.NoSuchMethodException -> L2e java.lang.IllegalAccessException -> L30 java.lang.InstantiationException -> L32
            r6.setClassLoader(r2)     // Catch: java.lang.reflect.InvocationTargetException -> L2c java.lang.NoSuchMethodException -> L2e java.lang.IllegalAccessException -> L30 java.lang.InstantiationException -> L32
            r4.setArguments(r6)     // Catch: java.lang.reflect.InvocationTargetException -> L2c java.lang.NoSuchMethodException -> L2e java.lang.IllegalAccessException -> L30 java.lang.InstantiationException -> L32
            return r4
        L2c:
            r4 = move-exception
            goto L35
        L2e:
            r4 = move-exception
            goto L41
        L30:
            r4 = move-exception
            goto L4d
        L32:
            r4 = move-exception
            goto L57
        L34:
            return r4
        L35:
            androidx.fragment.app.o$l r6 = new androidx.fragment.app.o$l
            java.lang.String r0 = ": calling Fragment constructor caused an exception"
            java.lang.String r5 = F9.j.c(r1, r5, r0)
            r6.<init>(r5, r4)
            throw r6
        L41:
            androidx.fragment.app.o$l r6 = new androidx.fragment.app.o$l
            java.lang.String r0 = ": could not find Fragment constructor"
            java.lang.String r5 = F9.j.c(r1, r5, r0)
            r6.<init>(r5, r4)
            throw r6
        L4d:
            androidx.fragment.app.o$l r6 = new androidx.fragment.app.o$l
            java.lang.String r5 = F9.j.c(r1, r5, r0)
            r6.<init>(r5, r4)
            throw r6
        L57:
            androidx.fragment.app.o$l r6 = new androidx.fragment.app.o$l
            java.lang.String r5 = F9.j.c(r1, r5, r0)
            r6.<init>(r5, r4)
            throw r6
    }

    private void lambda$performCreateView$0() {
            r2 = this;
            androidx.fragment.app.Z r0 = r2.mViewLifecycleOwner
            android.os.Bundle r1 = r2.mSavedViewRegistryState
            k5.d r0 = r0.f31026f
            r0.a(r1)
            r0 = 0
            r2.mSavedViewRegistryState = r0
            return
    }

    private <I, O> p152h.c<I> prepareCallInternal(p171i.a<I, O> r9, p389t.a<java.lang.Void, p152h.e> r10, p152h.b<O> r11) {
            r8 = this;
            int r0 = r8.mState
            r1 = 1
            if (r0 > r1) goto L1c
            java.util.concurrent.atomic.AtomicReference r5 = new java.util.concurrent.atomic.AtomicReference
            r5.<init>()
            androidx.fragment.app.o$j r2 = new androidx.fragment.app.o$j
            r3 = r8
            r6 = r9
            r4 = r10
            r7 = r11
            r2.<init>(r3, r4, r5, r6, r7)
            r3.registerOnPreAttachListener(r2)
            androidx.fragment.app.o$a r8 = new androidx.fragment.app.o$a
            r8.<init>(r5)
            return r8
        L1c:
            r3 = r8
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Fragment "
            java.lang.String r10 = " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."
            java.lang.String r9 = A.b.d(r9, r3, r10)
            r8.<init>(r9)
            throw r8
    }

    private void registerOnPreAttachListener(androidx.fragment.app.ComponentCallbacksC2867o.m r2) {
            r1 = this;
            int r0 = r1.mState
            if (r0 < 0) goto L8
            r2.a()
            return
        L8:
            java.util.ArrayList<androidx.fragment.app.o$m> r1 = r1.mOnPreAttachedListeners
            r1.add(r2)
            return
    }

    private void restoreViewState() {
            r3 = this;
            r0 = 3
            boolean r0 = androidx.fragment.app.G.M(r0)
            if (r0 == 0) goto La
            r3.toString()
        La:
            android.view.View r0 = r3.mView
            r1 = 0
            if (r0 == 0) goto L1e
            android.os.Bundle r0 = r3.mSavedFragmentState
            if (r0 == 0) goto L1a
            java.lang.String r2 = "savedInstanceState"
            android.os.Bundle r0 = r0.getBundle(r2)
            goto L1b
        L1a:
            r0 = r1
        L1b:
            r3.restoreViewState(r0)
        L1e:
            r3.mSavedFragmentState = r1
            return
    }

    public android.app.Activity J0() {
            r0 = this;
            androidx.fragment.app.t r0 = r0.getActivity()
            return r0
    }

    public void callStartTransitionListener(boolean r3) {
            r2 = this;
            androidx.fragment.app.o$k r0 = r2.mAnimationInfo
            if (r0 == 0) goto L7
            r1 = 0
            r0.f31135u = r1
        L7:
            android.view.View r0 = r2.mView
            if (r0 == 0) goto L38
            android.view.ViewGroup r0 = r2.mContainer
            if (r0 == 0) goto L38
            androidx.fragment.app.G r1 = r2.mFragmentManager
            if (r1 == 0) goto L38
            androidx.fragment.app.d0 r0 = androidx.fragment.app.d0.f(r0, r1)
            r0.g()
            if (r3 == 0) goto L29
            androidx.fragment.app.y<?> r3 = r2.mHost
            android.os.Handler r3 = r3.f31161c
            androidx.fragment.app.o$e r1 = new androidx.fragment.app.o$e
            r1.<init>(r0)
            r3.post(r1)
            goto L2c
        L29:
            r0.c()
        L2c:
            android.os.Handler r3 = r2.mPostponedHandler
            if (r3 == 0) goto L38
            java.lang.Runnable r0 = r2.mPostponedDurationRunnable
            r3.removeCallbacks(r0)
            r3 = 0
            r2.mPostponedHandler = r3
        L38:
            return
    }

    public androidx.fragment.app.AbstractC2873v createFragmentContainer() {
            r1 = this;
            androidx.fragment.app.o$f r0 = new androidx.fragment.app.o$f
            r0.<init>(r1)
            return r0
    }

    public void dump(java.lang.String r3, java.io.FileDescriptor r4, java.io.PrintWriter r5, java.lang.String[] r6) {
            r2 = this;
            r5.print(r3)
            java.lang.String r0 = "mFragmentId=#"
            r5.print(r0)
            int r0 = r2.mFragmentId
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r5.print(r0)
            java.lang.String r0 = " mContainerId=#"
            r5.print(r0)
            int r0 = r2.mContainerId
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r5.print(r0)
            java.lang.String r0 = " mTag="
            r5.print(r0)
            java.lang.String r0 = r2.mTag
            r5.println(r0)
            r5.print(r3)
            java.lang.String r0 = "mState="
            r5.print(r0)
            int r0 = r2.mState
            r5.print(r0)
            java.lang.String r0 = " mWho="
            r5.print(r0)
            java.lang.String r0 = r2.mWho
            r5.print(r0)
            java.lang.String r0 = " mBackStackNesting="
            r5.print(r0)
            int r0 = r2.mBackStackNesting
            r5.println(r0)
            r5.print(r3)
            java.lang.String r0 = "mAdded="
            r5.print(r0)
            boolean r0 = r2.mAdded
            r5.print(r0)
            java.lang.String r0 = " mRemoving="
            r5.print(r0)
            boolean r0 = r2.mRemoving
            r5.print(r0)
            java.lang.String r0 = " mFromLayout="
            r5.print(r0)
            boolean r0 = r2.mFromLayout
            r5.print(r0)
            java.lang.String r0 = " mInLayout="
            r5.print(r0)
            boolean r0 = r2.mInLayout
            r5.println(r0)
            r5.print(r3)
            java.lang.String r0 = "mHidden="
            r5.print(r0)
            boolean r0 = r2.mHidden
            r5.print(r0)
            java.lang.String r0 = " mDetached="
            r5.print(r0)
            boolean r0 = r2.mDetached
            r5.print(r0)
            java.lang.String r0 = " mMenuVisible="
            r5.print(r0)
            boolean r0 = r2.mMenuVisible
            r5.print(r0)
            java.lang.String r0 = " mHasMenu="
            r5.print(r0)
            boolean r0 = r2.mHasMenu
            r5.println(r0)
            r5.print(r3)
            java.lang.String r0 = "mRetainInstance="
            r5.print(r0)
            boolean r0 = r2.mRetainInstance
            r5.print(r0)
            java.lang.String r0 = " mUserVisibleHint="
            r5.print(r0)
            boolean r0 = r2.mUserVisibleHint
            r5.println(r0)
            androidx.fragment.app.G r0 = r2.mFragmentManager
            if (r0 == 0) goto Lc8
            r5.print(r3)
            java.lang.String r0 = "mFragmentManager="
            r5.print(r0)
            androidx.fragment.app.G r0 = r2.mFragmentManager
            r5.println(r0)
        Lc8:
            androidx.fragment.app.y<?> r0 = r2.mHost
            if (r0 == 0) goto Ld9
            r5.print(r3)
            java.lang.String r0 = "mHost="
            r5.print(r0)
            androidx.fragment.app.y<?> r0 = r2.mHost
            r5.println(r0)
        Ld9:
            androidx.fragment.app.o r0 = r2.mParentFragment
            if (r0 == 0) goto Lea
            r5.print(r3)
            java.lang.String r0 = "mParentFragment="
            r5.print(r0)
            androidx.fragment.app.o r0 = r2.mParentFragment
            r5.println(r0)
        Lea:
            android.os.Bundle r0 = r2.mArguments
            if (r0 == 0) goto Lfb
            r5.print(r3)
            java.lang.String r0 = "mArguments="
            r5.print(r0)
            android.os.Bundle r0 = r2.mArguments
            r5.println(r0)
        Lfb:
            android.os.Bundle r0 = r2.mSavedFragmentState
            if (r0 == 0) goto L10c
            r5.print(r3)
            java.lang.String r0 = "mSavedFragmentState="
            r5.print(r0)
            android.os.Bundle r0 = r2.mSavedFragmentState
            r5.println(r0)
        L10c:
            android.util.SparseArray<android.os.Parcelable> r0 = r2.mSavedViewState
            if (r0 == 0) goto L11d
            r5.print(r3)
            java.lang.String r0 = "mSavedViewState="
            r5.print(r0)
            android.util.SparseArray<android.os.Parcelable> r0 = r2.mSavedViewState
            r5.println(r0)
        L11d:
            android.os.Bundle r0 = r2.mSavedViewRegistryState
            if (r0 == 0) goto L12e
            r5.print(r3)
            java.lang.String r0 = "mSavedViewRegistryState="
            r5.print(r0)
            android.os.Bundle r0 = r2.mSavedViewRegistryState
            r5.println(r0)
        L12e:
            r0 = 0
            androidx.fragment.app.o r0 = r2.getTargetFragment(r0)
            if (r0 == 0) goto L14a
            r5.print(r3)
            java.lang.String r1 = "mTarget="
            r5.print(r1)
            r5.print(r0)
            java.lang.String r0 = " mTargetRequestCode="
            r5.print(r0)
            int r0 = r2.mTargetRequestCode
            r5.println(r0)
        L14a:
            r5.print(r3)
            java.lang.String r0 = "mPopDirection="
            r5.print(r0)
            boolean r0 = r2.getPopDirection()
            r5.println(r0)
            int r0 = r2.getEnterAnim()
            if (r0 == 0) goto L16e
            r5.print(r3)
            java.lang.String r0 = "getEnterAnim="
            r5.print(r0)
            int r0 = r2.getEnterAnim()
            r5.println(r0)
        L16e:
            int r0 = r2.getExitAnim()
            if (r0 == 0) goto L183
            r5.print(r3)
            java.lang.String r0 = "getExitAnim="
            r5.print(r0)
            int r0 = r2.getExitAnim()
            r5.println(r0)
        L183:
            int r0 = r2.getPopEnterAnim()
            if (r0 == 0) goto L198
            r5.print(r3)
            java.lang.String r0 = "getPopEnterAnim="
            r5.print(r0)
            int r0 = r2.getPopEnterAnim()
            r5.println(r0)
        L198:
            int r0 = r2.getPopExitAnim()
            if (r0 == 0) goto L1ad
            r5.print(r3)
            java.lang.String r0 = "getPopExitAnim="
            r5.print(r0)
            int r0 = r2.getPopExitAnim()
            r5.println(r0)
        L1ad:
            android.view.ViewGroup r0 = r2.mContainer
            if (r0 == 0) goto L1be
            r5.print(r3)
            java.lang.String r0 = "mContainer="
            r5.print(r0)
            android.view.ViewGroup r0 = r2.mContainer
            r5.println(r0)
        L1be:
            android.view.View r0 = r2.mView
            if (r0 == 0) goto L1cf
            r5.print(r3)
            java.lang.String r0 = "mView="
            r5.print(r0)
            android.view.View r0 = r2.mView
            r5.println(r0)
        L1cf:
            android.view.View r0 = r2.getAnimatingAway()
            if (r0 == 0) goto L1e4
            r5.print(r3)
            java.lang.String r0 = "mAnimatingAway="
            r5.print(r0)
            android.view.View r0 = r2.getAnimatingAway()
            r5.println(r0)
        L1e4:
            android.content.Context r0 = r2.getContext()
            if (r0 == 0) goto L1f1
            androidx.loader.app.LoaderManagerImpl r0 = androidx.loader.app.a.a(r2)
            r0.b(r3, r4, r5, r6)
        L1f1:
            r5.print(r3)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Child "
            r0.<init>(r1)
            androidx.fragment.app.G r1 = r2.mChildFragmentManager
            r0.append(r1)
            java.lang.String r1 = ":"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r5.println(r0)
            androidx.fragment.app.G r2 = r2.mChildFragmentManager
            java.lang.String r0 = "  "
            java.lang.String r3 = A.c.d(r3, r0)
            r2.v(r3, r4, r5, r6)
            return
    }

    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            boolean r0 = super.equals(r1)
            return r0
    }

    public androidx.fragment.app.ComponentCallbacksC2867o findFragmentByWho(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = r1.mWho
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L9
            return r1
        L9:
            androidx.fragment.app.G r1 = r1.mChildFragmentManager
            androidx.fragment.app.Q r1 = r1.f30883c
            androidx.fragment.app.o r1 = r1.c(r2)
            return r1
    }

    public java.lang.String generateActivityResultKey() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "fragment_"
            r0.<init>(r1)
            java.lang.String r1 = r2.mWho
            r0.append(r1)
            java.lang.String r1 = "_rq#"
            r0.append(r1)
            java.util.concurrent.atomic.AtomicInteger r2 = r2.mNextLocalRequestCode
            int r2 = r2.getAndIncrement()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public final androidx.fragment.app.ActivityC2871t getActivity() {
            r0 = this;
            androidx.fragment.app.y<?> r0 = r0.mHost
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            androidx.fragment.app.t r0 = r0.f31159a
            return r0
    }

    public boolean getAllowEnterTransitionOverlap() {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.mAnimationInfo
            if (r0 == 0) goto Le
            java.lang.Boolean r0 = r0.f31130p
            if (r0 != 0) goto L9
            goto Le
        L9:
            boolean r0 = r0.booleanValue()
            return r0
        Le:
            r0 = 1
            return r0
    }

    public boolean getAllowReturnTransitionOverlap() {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.mAnimationInfo
            if (r0 == 0) goto Le
            java.lang.Boolean r0 = r0.f31129o
            if (r0 != 0) goto L9
            goto Le
        L9:
            boolean r0 = r0.booleanValue()
            return r0
        Le:
            r0 = 1
            return r0
    }

    public android.view.View getAnimatingAway() {
            r1 = this;
            androidx.fragment.app.o$k r1 = r1.mAnimationInfo
            r0 = 0
            if (r1 != 0) goto L6
            return r0
        L6:
            r1.getClass()
            return r0
    }

    public final android.os.Bundle getArguments() {
            r0 = this;
            android.os.Bundle r0 = r0.mArguments
            return r0
    }

    public final androidx.fragment.app.G getChildFragmentManager() {
            r3 = this;
            androidx.fragment.app.y<?> r0 = r3.mHost
            if (r0 == 0) goto L7
            androidx.fragment.app.G r3 = r3.mChildFragmentManager
            return r3
        L7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Fragment "
            java.lang.String r2 = " has not been attached yet."
            java.lang.String r3 = A.b.d(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    public android.content.Context getContext() {
            r0 = this;
            androidx.fragment.app.y<?> r0 = r0.mHost
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            androidx.fragment.app.t r0 = r0.f31160b
            return r0
    }

    @Override // androidx.lifecycle.InterfaceC2919q
    public p374s3.a getDefaultViewModelCreationExtras() {
            r4 = this;
            android.content.Context r0 = r4.requireContext()
            android.content.Context r0 = r0.getApplicationContext()
        L8:
            boolean r1 = r0 instanceof android.content.ContextWrapper
            r2 = 0
            if (r1 == 0) goto L1b
            boolean r1 = r0 instanceof android.app.Application
            if (r1 == 0) goto L14
            android.app.Application r0 = (android.app.Application) r0
            goto L1c
        L14:
            android.content.ContextWrapper r0 = (android.content.ContextWrapper) r0
            android.content.Context r0 = r0.getBaseContext()
            goto L8
        L1b:
            r0 = r2
        L1c:
            if (r0 != 0) goto L30
            r1 = 3
            boolean r1 = androidx.fragment.app.G.M(r1)
            if (r1 == 0) goto L30
            android.content.Context r1 = r4.requireContext()
            android.content.Context r1 = r1.getApplicationContext()
            java.util.Objects.toString(r1)
        L30:
            s3.d r1 = new s3.d
            r1.<init>(r2)
            java.util.LinkedHashMap r2 = r1.f75176a
            if (r0 == 0) goto L3e
            androidx.lifecycle.e0$a$a r3 = androidx.lifecycle.e0.a.f31553d
            r2.put(r3, r0)
        L3e:
            androidx.lifecycle.U$b r0 = androidx.lifecycle.U.f31500a
            r2.put(r0, r4)
            androidx.lifecycle.U$c r0 = androidx.lifecycle.U.f31501b
            r2.put(r0, r4)
            android.os.Bundle r0 = r4.getArguments()
            if (r0 == 0) goto L57
            androidx.lifecycle.U$d r0 = androidx.lifecycle.U.f31502c
            android.os.Bundle r4 = r4.getArguments()
            r2.put(r0, r4)
        L57:
            return r1
    }

    @Override // androidx.lifecycle.InterfaceC2919q
    public androidx.lifecycle.e0.c getDefaultViewModelProviderFactory() {
            r3 = this;
            androidx.fragment.app.G r0 = r3.mFragmentManager
            if (r0 == 0) goto L45
            androidx.lifecycle.e0$c r0 = r3.mDefaultFactory
            if (r0 != 0) goto L42
            android.content.Context r0 = r3.requireContext()
            android.content.Context r0 = r0.getApplicationContext()
        L10:
            boolean r1 = r0 instanceof android.content.ContextWrapper
            if (r1 == 0) goto L22
            boolean r1 = r0 instanceof android.app.Application
            if (r1 == 0) goto L1b
            android.app.Application r0 = (android.app.Application) r0
            goto L23
        L1b:
            android.content.ContextWrapper r0 = (android.content.ContextWrapper) r0
            android.content.Context r0 = r0.getBaseContext()
            goto L10
        L22:
            r0 = 0
        L23:
            if (r0 != 0) goto L37
            r1 = 3
            boolean r1 = androidx.fragment.app.G.M(r1)
            if (r1 == 0) goto L37
            android.content.Context r1 = r3.requireContext()
            android.content.Context r1 = r1.getApplicationContext()
            java.util.Objects.toString(r1)
        L37:
            androidx.lifecycle.W r1 = new androidx.lifecycle.W
            android.os.Bundle r2 = r3.getArguments()
            r1.<init>(r0, r3, r2)
            r3.mDefaultFactory = r1
        L42:
            androidx.lifecycle.e0$c r3 = r3.mDefaultFactory
            return r3
        L45:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Can't access ViewModels from detached fragment"
            r3.<init>(r0)
            throw r3
    }

    public int getEnterAnim() {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.mAnimationInfo
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.f31117b
            return r0
    }

    public java.lang.Object getEnterTransition() {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.mAnimationInfo
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            java.lang.Object r0 = r0.f31124i
            return r0
    }

    public p215k2.w getEnterTransitionCallback() {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.mAnimationInfo
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            k2.w r0 = r0.f31131q
            return r0
    }

    public int getExitAnim() {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.mAnimationInfo
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.f31118c
            return r0
    }

    public java.lang.Object getExitTransition() {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.mAnimationInfo
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            java.lang.Object r0 = r0.f31126k
            return r0
    }

    public p215k2.w getExitTransitionCallback() {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.mAnimationInfo
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            k2.w r0 = r0.f31132r
            return r0
    }

    public android.view.View getFocusedView() {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.mAnimationInfo
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            android.view.View r0 = r0.f31134t
            return r0
    }

    @java.lang.Deprecated
    public final androidx.fragment.app.G getFragmentManager() {
            r0 = this;
            androidx.fragment.app.G r0 = r0.mFragmentManager
            return r0
    }

    public final java.lang.Object getHost() {
            r0 = this;
            androidx.fragment.app.y<?> r0 = r0.mHost
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            androidx.fragment.app.t r0 = r0.i()
            return r0
    }

    public final int getId() {
            r0 = this;
            int r0 = r0.mFragmentId
            return r0
    }

    public final android.view.LayoutInflater getLayoutInflater() {
            r1 = this;
            android.view.LayoutInflater r0 = r1.mLayoutInflater
            if (r0 != 0) goto La
            r0 = 0
            android.view.LayoutInflater r1 = r1.performGetLayoutInflater(r0)
            return r1
        La:
            return r0
    }

    @java.lang.Deprecated
    public android.view.LayoutInflater getLayoutInflater(android.os.Bundle r1) {
            r0 = this;
            androidx.fragment.app.y<?> r1 = r0.mHost
            if (r1 == 0) goto L10
            android.view.LayoutInflater r1 = r1.j()
            androidx.fragment.app.G r0 = r0.mChildFragmentManager
            androidx.fragment.app.z r0 = r0.f30886f
            r1.setFactory2(r0)
            return r1
        L10:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager."
            r0.<init>(r1)
            throw r0
    }

    @Override // androidx.lifecycle.C
    public androidx.lifecycle.AbstractC2922u getLifecycle() {
            r0 = this;
            androidx.lifecycle.D r0 = r0.mLifecycleRegistry
            return r0
    }

    @java.lang.Deprecated
    public androidx.loader.app.a getLoaderManager() {
            r0 = this;
            androidx.loader.app.LoaderManagerImpl r0 = androidx.loader.app.a.a(r0)
            return r0
    }

    public int getNextTransition() {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.mAnimationInfo
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.f31121f
            return r0
    }

    public final androidx.fragment.app.ComponentCallbacksC2867o getParentFragment() {
            r0 = this;
            androidx.fragment.app.o r0 = r0.mParentFragment
            return r0
    }

    public final androidx.fragment.app.G getParentFragmentManager() {
            r3 = this;
            androidx.fragment.app.G r0 = r3.mFragmentManager
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Fragment "
            java.lang.String r2 = " not associated with a fragment manager."
            java.lang.String r3 = A.b.d(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    public boolean getPopDirection() {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.mAnimationInfo
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            boolean r0 = r0.f31116a
            return r0
    }

    public int getPopEnterAnim() {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.mAnimationInfo
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.f31119d
            return r0
    }

    public int getPopExitAnim() {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.mAnimationInfo
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.f31120e
            return r0
    }

    public float getPostOnViewCreatedAlpha() {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.mAnimationInfo
            if (r0 != 0) goto L7
            r0 = 1065353216(0x3f800000, float:1.0)
            return r0
        L7:
            float r0 = r0.f31133s
            return r0
    }

    public java.lang.Object getReenterTransition() {
            r2 = this;
            androidx.fragment.app.o$k r0 = r2.mAnimationInfo
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            java.lang.Object r0 = r0.l
            java.lang.Object r1 = androidx.fragment.app.ComponentCallbacksC2867o.USE_DEFAULT_TRANSITION
            if (r0 != r1) goto L11
            java.lang.Object r2 = r2.getExitTransition()
            return r2
        L11:
            return r0
    }

    public final android.content.res.Resources getResources() {
            r0 = this;
            android.content.Context r0 = r0.requireContext()
            android.content.res.Resources r0 = r0.getResources()
            return r0
    }

    @java.lang.Deprecated
    public final boolean getRetainInstance() {
            r3 = this;
            W2.b$b r0 = W2.b.f24733a
            W2.d r0 = new W2.d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Attempting to get retain instance for fragment "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r3, r1)
            W2.b.b(r0)
            W2.b$b r0 = W2.b.a(r3)
            r0.getClass()
            boolean r3 = r3.mRetainInstance
            return r3
    }

    public java.lang.Object getReturnTransition() {
            r2 = this;
            androidx.fragment.app.o$k r0 = r2.mAnimationInfo
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            java.lang.Object r0 = r0.f31125j
            java.lang.Object r1 = androidx.fragment.app.ComponentCallbacksC2867o.USE_DEFAULT_TRANSITION
            if (r0 != r1) goto L11
            java.lang.Object r2 = r2.getEnterTransition()
            return r2
        L11:
            return r0
    }

    @Override // p218k5.e
    public final p218k5.c getSavedStateRegistry() {
            r0 = this;
            k5.d r0 = r0.mSavedStateRegistryController
            k5.c r0 = r0.f61877b
            return r0
    }

    public java.lang.Object getSharedElementEnterTransition() {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.mAnimationInfo
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            java.lang.Object r0 = r0.f31127m
            return r0
    }

    public java.lang.Object getSharedElementReturnTransition() {
            r2 = this;
            androidx.fragment.app.o$k r0 = r2.mAnimationInfo
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            java.lang.Object r0 = r0.f31128n
            java.lang.Object r1 = androidx.fragment.app.ComponentCallbacksC2867o.USE_DEFAULT_TRANSITION
            if (r0 != r1) goto L11
            java.lang.Object r2 = r2.getSharedElementEnterTransition()
            return r2
        L11:
            return r0
    }

    public java.util.ArrayList<java.lang.String> getSharedElementSourceNames() {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.mAnimationInfo
            if (r0 == 0) goto La
            java.util.ArrayList<java.lang.String> r0 = r0.f31122g
            if (r0 != 0) goto L9
            goto La
        L9:
            return r0
        La:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
    }

    public java.util.ArrayList<java.lang.String> getSharedElementTargetNames() {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.mAnimationInfo
            if (r0 == 0) goto La
            java.util.ArrayList<java.lang.String> r0 = r0.f31123h
            if (r0 != 0) goto L9
            goto La
        L9:
            return r0
        La:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
    }

    public final java.lang.String getString(int r1) {
            r0 = this;
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r0 = r0.getString(r1)
            return r0
    }

    public final java.lang.String getString(int r1, java.lang.Object... r2) {
            r0 = this;
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r0 = r0.getString(r1, r2)
            return r0
    }

    public final java.lang.String getTag() {
            r0 = this;
            java.lang.String r0 = r0.mTag
            return r0
    }

    @java.lang.Deprecated
    public final androidx.fragment.app.ComponentCallbacksC2867o getTargetFragment() {
            r1 = this;
            r0 = 1
            androidx.fragment.app.o r1 = r1.getTargetFragment(r0)
            return r1
    }

    @java.lang.Deprecated
    public final int getTargetRequestCode() {
            r3 = this;
            W2.b$b r0 = W2.b.f24733a
            W2.e r0 = new W2.e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Attempting to get target request code from fragment "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r3, r1)
            W2.b.b(r0)
            W2.b$b r0 = W2.b.a(r3)
            r0.getClass()
            int r3 = r3.mTargetRequestCode
            return r3
    }

    public final java.lang.CharSequence getText(int r1) {
            r0 = this;
            android.content.res.Resources r0 = r0.getResources()
            java.lang.CharSequence r0 = r0.getText(r1)
            return r0
    }

    @java.lang.Deprecated
    public boolean getUserVisibleHint() {
            r0 = this;
            boolean r0 = r0.mUserVisibleHint
            return r0
    }

    public android.view.View getView() {
            r0 = this;
            android.view.View r0 = r0.mView
            return r0
    }

    public androidx.lifecycle.C getViewLifecycleOwner() {
            r3 = this;
            androidx.fragment.app.Z r0 = r3.mViewLifecycleOwner
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Can't access the Fragment View's LifecycleOwner for "
            java.lang.String r2 = " when getView() is null i.e., before onCreateView() or after onDestroyView()"
            java.lang.String r3 = A.b.d(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    public androidx.lifecycle.H<androidx.lifecycle.C> getViewLifecycleOwnerLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<androidx.lifecycle.C> r0 = r0.mViewLifecycleOwnerLiveData
            return r0
    }

    @Override // androidx.lifecycle.g0
    public androidx.lifecycle.f0 getViewModelStore() {
            r2 = this;
            androidx.fragment.app.G r0 = r2.mFragmentManager
            if (r0 == 0) goto L33
            int r0 = r2.getMinimumMaxLifecycleState()
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.INITIALIZED
            int r1 = r1.ordinal()
            if (r0 == r1) goto L2b
            androidx.fragment.app.G r0 = r2.mFragmentManager
            androidx.fragment.app.J r0 = r0.f30879N
            java.util.HashMap<java.lang.String, androidx.lifecycle.f0> r0 = r0.f30941c
            java.lang.String r1 = r2.mWho
            java.lang.Object r1 = r0.get(r1)
            androidx.lifecycle.f0 r1 = (androidx.lifecycle.f0) r1
            if (r1 != 0) goto L2a
            androidx.lifecycle.f0 r1 = new androidx.lifecycle.f0
            r1.<init>()
            java.lang.String r2 = r2.mWho
            r0.put(r2, r1)
        L2a:
            return r1
        L2b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported"
            r2.<init>(r0)
            throw r2
        L33:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Can't access ViewModels from detached fragment"
            r2.<init>(r0)
            throw r2
    }

    @android.annotation.SuppressLint({"KotlinPropertyAccess"})
    public final boolean hasOptionsMenu() {
            r0 = this;
            boolean r0 = r0.mHasMenu
            return r0
    }

    public final int hashCode() {
            r0 = this;
            int r0 = super.hashCode()
            return r0
    }

    public void initState() {
            r3 = this;
            r3.initLifecycle()
            java.lang.String r0 = r3.mWho
            r3.mPreviousWho = r0
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r0 = r0.toString()
            r3.mWho = r0
            r0 = 0
            r3.mAdded = r0
            r3.mRemoving = r0
            r3.mFromLayout = r0
            r3.mInLayout = r0
            r3.mRestored = r0
            r3.mBackStackNesting = r0
            r1 = 0
            r3.mFragmentManager = r1
            androidx.fragment.app.H r2 = new androidx.fragment.app.H
            r2.<init>()
            r3.mChildFragmentManager = r2
            r3.mHost = r1
            r3.mFragmentId = r0
            r3.mContainerId = r0
            r3.mTag = r1
            r3.mHidden = r0
            r3.mDetached = r0
            return
    }

    public final boolean isAdded() {
            r1 = this;
            androidx.fragment.app.y<?> r0 = r1.mHost
            if (r0 == 0) goto La
            boolean r1 = r1.mAdded
            if (r1 == 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    public final boolean isDetached() {
            r0 = this;
            boolean r0 = r0.mDetached
            return r0
    }

    public final boolean isHidden() {
            r2 = this;
            boolean r0 = r2.mHidden
            if (r0 != 0) goto L1a
            androidx.fragment.app.G r0 = r2.mFragmentManager
            r1 = 0
            if (r0 == 0) goto L19
            androidx.fragment.app.o r2 = r2.mParentFragment
            r0.getClass()
            if (r2 != 0) goto L12
            r2 = r1
            goto L16
        L12:
            boolean r2 = r2.isHidden()
        L16:
            if (r2 == 0) goto L19
            goto L1a
        L19:
            return r1
        L1a:
            r2 = 1
            return r2
    }

    public final boolean isInBackStack() {
            r0 = this;
            int r0 = r0.mBackStackNesting
            if (r0 <= 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final boolean isInLayout() {
            r0 = this;
            boolean r0 = r0.mInLayout
            return r0
    }

    public final boolean isMenuVisible() {
            r2 = this;
            boolean r0 = r2.mMenuVisible
            if (r0 == 0) goto L16
            androidx.fragment.app.G r0 = r2.mFragmentManager
            r1 = 1
            if (r0 == 0) goto L15
            androidx.fragment.app.o r2 = r2.mParentFragment
            if (r2 != 0) goto Lf
            r2 = r1
            goto L13
        Lf:
            boolean r2 = r2.isMenuVisible()
        L13:
            if (r2 == 0) goto L16
        L15:
            return r1
        L16:
            r2 = 0
            return r2
    }

    public boolean isPostponed() {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.mAnimationInfo
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            boolean r0 = r0.f31135u
            return r0
    }

    public final boolean isRemoving() {
            r0 = this;
            boolean r0 = r0.mRemoving
            return r0
    }

    public final boolean isResumed() {
            r1 = this;
            int r1 = r1.mState
            r0 = 7
            if (r1 < r0) goto L7
            r1 = 1
            return r1
        L7:
            r1 = 0
            return r1
    }

    public final boolean isStateSaved() {
            r0 = this;
            androidx.fragment.app.G r0 = r0.mFragmentManager
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            boolean r0 = r0.Q()
            return r0
    }

    public final boolean isVisible() {
            r1 = this;
            boolean r0 = r1.isAdded()
            if (r0 == 0) goto L20
            boolean r0 = r1.isHidden()
            if (r0 != 0) goto L20
            android.view.View r0 = r1.mView
            if (r0 == 0) goto L20
            android.os.IBinder r0 = r0.getWindowToken()
            if (r0 == 0) goto L20
            android.view.View r1 = r1.mView
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L20
            r1 = 1
            return r1
        L20:
            r1 = 0
            return r1
    }

    public void noteStateNotSaved() {
            r0 = this;
            androidx.fragment.app.G r0 = r0.mChildFragmentManager
            r0.S()
            return
    }

    @java.lang.Deprecated
    public void onActivityCreated(android.os.Bundle r1) {
            r0 = this;
            r1 = 1
            r0.mCalled = r1
            return
    }

    @java.lang.Deprecated
    public void onActivityResult(int r1, int r2, android.content.Intent r3) {
            r0 = this;
            r1 = 2
            boolean r1 = androidx.fragment.app.G.M(r1)
            if (r1 == 0) goto Ld
            r0.toString()
            java.util.Objects.toString(r3)
        Ld:
            return
    }

    @java.lang.Deprecated
    public void onAttach(android.app.Activity r1) {
            r0 = this;
            r1 = 1
            r0.mCalled = r1
            return
    }

    public void onAttach(android.content.Context r2) {
            r1 = this;
            r2 = 1
            r1.mCalled = r2
            androidx.fragment.app.y<?> r2 = r1.mHost
            if (r2 != 0) goto L9
            r2 = 0
            goto Lb
        L9:
            androidx.fragment.app.t r2 = r2.f31159a
        Lb:
            if (r2 == 0) goto L13
            r0 = 0
            r1.mCalled = r0
            r1.onAttach(r2)
        L13:
            return
    }

    @java.lang.Deprecated
    public void onAttachFragment(androidx.fragment.app.ComponentCallbacksC2867o r1) {
            r0 = this;
            return
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(android.content.res.Configuration r1) {
            r0 = this;
            r1 = 1
            r0.mCalled = r1
            return
    }

    public boolean onContextItemSelected(android.view.MenuItem r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    public void onCreate(android.os.Bundle r3) {
            r2 = this;
            r3 = 1
            r2.mCalled = r3
            r2.restoreChildFragmentState()
            androidx.fragment.app.G r2 = r2.mChildFragmentManager
            int r0 = r2.f30900u
            if (r0 < r3) goto Ld
            return
        Ld:
            r0 = 0
            r2.f30872G = r0
            r2.f30873H = r0
            androidx.fragment.app.J r1 = r2.f30879N
            r1.f30944f = r0
            r2.u(r3)
            return
    }

    public android.view.animation.Animation onCreateAnimation(int r1, boolean r2, int r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    public android.animation.Animator onCreateAnimator(int r1, boolean r2, int r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(android.view.ContextMenu r1, android.view.View r2, android.view.ContextMenu.ContextMenuInfo r3) {
            r0 = this;
            androidx.fragment.app.t r0 = r0.requireActivity()
            r0.onCreateContextMenu(r1, r2, r3)
            return
    }

    @java.lang.Deprecated
    public void onCreateOptionsMenu(android.view.Menu r1, android.view.MenuInflater r2) {
            r0 = this;
            return
    }

    public android.view.View onCreateView(android.view.LayoutInflater r1, android.view.ViewGroup r2, android.os.Bundle r3) {
            r0 = this;
            int r0 = r0.mContentLayoutId
            if (r0 == 0) goto La
            r3 = 0
            android.view.View r0 = r1.inflate(r0, r2, r3)
            return r0
        La:
            r0 = 0
            return r0
    }

    public void onDestroy() {
            r1 = this;
            r0 = 1
            r1.mCalled = r0
            return
    }

    @java.lang.Deprecated
    public void onDestroyOptionsMenu() {
            r0 = this;
            return
    }

    public void onDestroyView() {
            r1 = this;
            r0 = 1
            r1.mCalled = r0
            return
    }

    public void onDetach() {
            r1 = this;
            r0 = 1
            r1.mCalled = r0
            return
    }

    public android.view.LayoutInflater onGetLayoutInflater(android.os.Bundle r1) {
            r0 = this;
            android.view.LayoutInflater r0 = r0.getLayoutInflater(r1)
            return r0
    }

    public void onHiddenChanged(boolean r1) {
            r0 = this;
            return
    }

    @java.lang.Deprecated
    public void onInflate(android.app.Activity r1, android.util.AttributeSet r2, android.os.Bundle r3) {
            r0 = this;
            r1 = 1
            r0.mCalled = r1
            return
    }

    public void onInflate(android.content.Context r2, android.util.AttributeSet r3, android.os.Bundle r4) {
            r1 = this;
            r2 = 1
            r1.mCalled = r2
            androidx.fragment.app.y<?> r2 = r1.mHost
            if (r2 != 0) goto L9
            r2 = 0
            goto Lb
        L9:
            androidx.fragment.app.t r2 = r2.f31159a
        Lb:
            if (r2 == 0) goto L13
            r0 = 0
            r1.mCalled = r0
            r1.onInflate(r2, r3, r4)
        L13:
            return
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
            r1 = this;
            r0 = 1
            r1.mCalled = r0
            return
    }

    public void onMultiWindowModeChanged(boolean r1) {
            r0 = this;
            return
    }

    @java.lang.Deprecated
    public boolean onOptionsItemSelected(android.view.MenuItem r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @java.lang.Deprecated
    public void onOptionsMenuClosed(android.view.Menu r1) {
            r0 = this;
            return
    }

    public void onPause() {
            r1 = this;
            r0 = 1
            r1.mCalled = r0
            return
    }

    public void onPictureInPictureModeChanged(boolean r1) {
            r0 = this;
            return
    }

    @java.lang.Deprecated
    public void onPrepareOptionsMenu(android.view.Menu r1) {
            r0 = this;
            return
    }

    public void onPrimaryNavigationFragmentChanged(boolean r1) {
            r0 = this;
            return
    }

    @java.lang.Deprecated
    public void onRequestPermissionsResult(int r1, java.lang.String[] r2, int[] r3) {
            r0 = this;
            return
    }

    public void onResume() {
            r1 = this;
            r0 = 1
            r1.mCalled = r0
            return
    }

    public void onSaveInstanceState(android.os.Bundle r1) {
            r0 = this;
            return
    }

    public void onStart() {
            r1 = this;
            r0 = 1
            r1.mCalled = r0
            return
    }

    public void onStop() {
            r1 = this;
            r0 = 1
            r1.mCalled = r0
            return
    }

    public void onViewCreated(android.view.View r1, android.os.Bundle r2) {
            r0 = this;
            return
    }

    public void onViewStateRestored(android.os.Bundle r1) {
            r0 = this;
            r1 = 1
            r0.mCalled = r1
            return
    }

    public void performActivityCreated(android.os.Bundle r3) {
            r2 = this;
            androidx.fragment.app.G r0 = r2.mChildFragmentManager
            r0.S()
            r0 = 3
            r2.mState = r0
            r0 = 0
            r2.mCalled = r0
            r2.onActivityCreated(r3)
            boolean r3 = r2.mCalled
            if (r3 == 0) goto L24
            r2.restoreViewState()
            androidx.fragment.app.G r2 = r2.mChildFragmentManager
            r2.f30872G = r0
            r2.f30873H = r0
            androidx.fragment.app.J r3 = r2.f30879N
            r3.f30944f = r0
            r3 = 4
            r2.u(r3)
            return
        L24:
            androidx.fragment.app.f0 r3 = new androidx.fragment.app.f0
            java.lang.String r0 = "Fragment "
            java.lang.String r1 = " did not call through to super.onActivityCreated()"
            java.lang.String r2 = A.b.d(r0, r2, r1)
            r3.<init>(r2)
            throw r3
    }

    public void performAttach() {
            r4 = this;
            java.util.ArrayList<androidx.fragment.app.o$m> r0 = r4.mOnPreAttachedListeners
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L16
            java.lang.Object r1 = r0.next()
            androidx.fragment.app.o$m r1 = (androidx.fragment.app.ComponentCallbacksC2867o.m) r1
            r1.a()
            goto L6
        L16:
            java.util.ArrayList<androidx.fragment.app.o$m> r0 = r4.mOnPreAttachedListeners
            r0.clear()
            androidx.fragment.app.G r0 = r4.mChildFragmentManager
            androidx.fragment.app.y<?> r1 = r4.mHost
            androidx.fragment.app.v r2 = r4.createFragmentContainer()
            r0.c(r1, r2, r4)
            r0 = 0
            r4.mState = r0
            r4.mCalled = r0
            androidx.fragment.app.y<?> r1 = r4.mHost
            androidx.fragment.app.t r1 = r1.f31160b
            r4.onAttach(r1)
            boolean r1 = r4.mCalled
            if (r1 == 0) goto L5c
            androidx.fragment.app.G r1 = r4.mFragmentManager
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.K> r2 = r1.f30894o
            java.util.Iterator r2 = r2.iterator()
        L3e:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L4e
            java.lang.Object r3 = r2.next()
            androidx.fragment.app.K r3 = (androidx.fragment.app.K) r3
            r3.b(r1, r4)
            goto L3e
        L4e:
            androidx.fragment.app.G r4 = r4.mChildFragmentManager
            r4.f30872G = r0
            r4.f30873H = r0
            androidx.fragment.app.J r1 = r4.f30879N
            r1.f30944f = r0
            r4.u(r0)
            return
        L5c:
            androidx.fragment.app.f0 r0 = new androidx.fragment.app.f0
            java.lang.String r1 = "Fragment "
            java.lang.String r2 = " did not call through to super.onAttach()"
            java.lang.String r4 = A.b.d(r1, r4, r2)
            r0.<init>(r4)
            throw r0
    }

    public void performConfigurationChanged(android.content.res.Configuration r1) {
            r0 = this;
            r0.onConfigurationChanged(r1)
            return
    }

    public boolean performContextItemSelected(android.view.MenuItem r2) {
            r1 = this;
            boolean r0 = r1.mHidden
            if (r0 != 0) goto L13
            boolean r0 = r1.onContextItemSelected(r2)
            if (r0 == 0) goto Lc
            r1 = 1
            return r1
        Lc:
            androidx.fragment.app.G r1 = r1.mChildFragmentManager
            boolean r1 = r1.j(r2)
            return r1
        L13:
            r1 = 0
            return r1
    }

    public void performCreate(android.os.Bundle r4) {
            r3 = this;
            androidx.fragment.app.G r0 = r3.mChildFragmentManager
            r0.S()
            r0 = 1
            r3.mState = r0
            r1 = 0
            r3.mCalled = r1
            androidx.lifecycle.D r1 = r3.mLifecycleRegistry
            androidx.fragment.app.o$g r2 = new androidx.fragment.app.o$g
            r2.<init>(r3)
            r1.a(r2)
            r3.onCreate(r4)
            r3.mIsCreated = r0
            boolean r4 = r3.mCalled
            if (r4 == 0) goto L26
            androidx.lifecycle.D r3 = r3.mLifecycleRegistry
            androidx.lifecycle.u$a r4 = androidx.lifecycle.AbstractC2922u.a.ON_CREATE
            r3.g(r4)
            return
        L26:
            androidx.fragment.app.f0 r4 = new androidx.fragment.app.f0
            java.lang.String r0 = "Fragment "
            java.lang.String r1 = " did not call through to super.onCreate()"
            java.lang.String r3 = A.b.d(r0, r3, r1)
            r4.<init>(r3)
            throw r4
    }

    public boolean performCreateOptionsMenu(android.view.Menu r3, android.view.MenuInflater r4) {
            r2 = this;
            boolean r0 = r2.mHidden
            r1 = 0
            if (r0 != 0) goto L19
            boolean r0 = r2.mHasMenu
            if (r0 == 0) goto L11
            boolean r0 = r2.mMenuVisible
            if (r0 == 0) goto L11
            r2.onCreateOptionsMenu(r3, r4)
            r1 = 1
        L11:
            androidx.fragment.app.G r2 = r2.mChildFragmentManager
            boolean r2 = r2.k(r3, r4)
            r2 = r2 | r1
            return r2
        L19:
            return r1
    }

    public void performCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
            r4 = this;
            androidx.fragment.app.G r0 = r4.mChildFragmentManager
            r0.S()
            r0 = 1
            r4.mPerformedCreateView = r0
            androidx.fragment.app.Z r0 = new androidx.fragment.app.Z
            androidx.lifecycle.f0 r1 = r4.getViewModelStore()
            androidx.fragment.app.n r2 = new androidx.fragment.app.n
            r3 = 0
            r2.<init>(r4, r3)
            r0.<init>(r4, r1, r2)
            r4.mViewLifecycleOwner = r0
            android.view.View r5 = r4.onCreateView(r5, r6, r7)
            r4.mView = r5
            if (r5 == 0) goto L52
            androidx.fragment.app.Z r5 = r4.mViewLifecycleOwner
            r5.b()
            r5 = 3
            boolean r5 = androidx.fragment.app.G.M(r5)
            if (r5 == 0) goto L35
            android.view.View r5 = r4.mView
            java.util.Objects.toString(r5)
            r4.toString()
        L35:
            android.view.View r5 = r4.mView
            androidx.fragment.app.Z r6 = r4.mViewLifecycleOwner
            Jc.a.e(r5, r6)
            android.view.View r5 = r4.mView
            androidx.fragment.app.Z r6 = r4.mViewLifecycleOwner
            D1.v.k(r5, r6)
            android.view.View r5 = r4.mView
            androidx.fragment.app.Z r6 = r4.mViewLifecycleOwner
            W.K.h(r5, r6)
            androidx.lifecycle.MutableLiveData<androidx.lifecycle.C> r5 = r4.mViewLifecycleOwnerLiveData
            androidx.fragment.app.Z r4 = r4.mViewLifecycleOwner
            r5.setValue(r4)
            return
        L52:
            androidx.fragment.app.Z r5 = r4.mViewLifecycleOwner
            androidx.lifecycle.D r5 = r5.f31025e
            if (r5 != 0) goto L5c
            r5 = 0
            r4.mViewLifecycleOwner = r5
            return
        L5c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Called getViewLifecycleOwner() but onCreateView() returned null"
            r4.<init>(r5)
            throw r4
    }

    public void performDestroy() {
            r3 = this;
            androidx.fragment.app.G r0 = r3.mChildFragmentManager
            r0.l()
            androidx.lifecycle.D r0 = r3.mLifecycleRegistry
            androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_DESTROY
            r0.g(r1)
            r0 = 0
            r3.mState = r0
            r3.mCalled = r0
            r3.mIsCreated = r0
            r3.onDestroy()
            boolean r0 = r3.mCalled
            if (r0 == 0) goto L1b
            return
        L1b:
            androidx.fragment.app.f0 r0 = new androidx.fragment.app.f0
            java.lang.String r1 = "Fragment "
            java.lang.String r2 = " did not call through to super.onDestroy()"
            java.lang.String r3 = A.b.d(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    public void performDestroyView() {
            r5 = this;
            androidx.fragment.app.G r0 = r5.mChildFragmentManager
            r1 = 1
            r0.u(r1)
            android.view.View r0 = r5.mView
            if (r0 == 0) goto L22
            androidx.fragment.app.Z r0 = r5.mViewLifecycleOwner
            r0.b()
            androidx.lifecycle.D r0 = r0.f31025e
            androidx.lifecycle.u$b r0 = r0.f31431d
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.CREATED
            boolean r0 = r0.a(r2)
            if (r0 == 0) goto L22
            androidx.fragment.app.Z r0 = r5.mViewLifecycleOwner
            androidx.lifecycle.u$a r2 = androidx.lifecycle.AbstractC2922u.a.ON_DESTROY
            r0.a(r2)
        L22:
            r5.mState = r1
            r0 = 0
            r5.mCalled = r0
            r5.onDestroyView()
            boolean r1 = r5.mCalled
            if (r1 == 0) goto L4c
            androidx.loader.app.LoaderManagerImpl r1 = androidx.loader.app.a.a(r5)
            androidx.loader.app.LoaderManagerImpl$a r1 = r1.f31601b
            F.c0<androidx.loader.app.LoaderManagerImpl$LoaderInfo> r1 = r1.f31603a
            int r2 = r1.h()
            r3 = r0
        L3b:
            if (r3 >= r2) goto L49
            java.lang.Object r4 = r1.i(r3)
            androidx.loader.app.LoaderManagerImpl$LoaderInfo r4 = (androidx.loader.app.LoaderManagerImpl.LoaderInfo) r4
            r4.markForRedelivery()
            int r3 = r3 + 1
            goto L3b
        L49:
            r5.mPerformedCreateView = r0
            return
        L4c:
            androidx.fragment.app.f0 r0 = new androidx.fragment.app.f0
            java.lang.String r1 = "Fragment "
            java.lang.String r2 = " did not call through to super.onDestroyView()"
            java.lang.String r5 = A.b.d(r1, r5, r2)
            r0.<init>(r5)
            throw r0
    }

    public void performDetach() {
            r3 = this;
            r0 = -1
            r3.mState = r0
            r0 = 0
            r3.mCalled = r0
            r3.onDetach()
            r0 = 0
            r3.mLayoutInflater = r0
            boolean r0 = r3.mCalled
            if (r0 == 0) goto L21
            androidx.fragment.app.G r0 = r3.mChildFragmentManager
            boolean r1 = r0.f30874I
            if (r1 != 0) goto L20
            r0.l()
            androidx.fragment.app.H r0 = new androidx.fragment.app.H
            r0.<init>()
            r3.mChildFragmentManager = r0
        L20:
            return
        L21:
            androidx.fragment.app.f0 r0 = new androidx.fragment.app.f0
            java.lang.String r1 = "Fragment "
            java.lang.String r2 = " did not call through to super.onDetach()"
            java.lang.String r3 = A.b.d(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    public android.view.LayoutInflater performGetLayoutInflater(android.os.Bundle r1) {
            r0 = this;
            android.view.LayoutInflater r1 = r0.onGetLayoutInflater(r1)
            r0.mLayoutInflater = r1
            return r1
    }

    public void performLowMemory() {
            r0 = this;
            r0.onLowMemory()
            return
    }

    public void performMultiWindowModeChanged(boolean r1) {
            r0 = this;
            r0.onMultiWindowModeChanged(r1)
            return
    }

    public boolean performOptionsItemSelected(android.view.MenuItem r2) {
            r1 = this;
            boolean r0 = r1.mHidden
            if (r0 != 0) goto L1b
            boolean r0 = r1.mHasMenu
            if (r0 == 0) goto L14
            boolean r0 = r1.mMenuVisible
            if (r0 == 0) goto L14
            boolean r0 = r1.onOptionsItemSelected(r2)
            if (r0 == 0) goto L14
            r1 = 1
            return r1
        L14:
            androidx.fragment.app.G r1 = r1.mChildFragmentManager
            boolean r1 = r1.p(r2)
            return r1
        L1b:
            r1 = 0
            return r1
    }

    public void performOptionsMenuClosed(android.view.Menu r2) {
            r1 = this;
            boolean r0 = r1.mHidden
            if (r0 != 0) goto L14
            boolean r0 = r1.mHasMenu
            if (r0 == 0) goto Lf
            boolean r0 = r1.mMenuVisible
            if (r0 == 0) goto Lf
            r1.onOptionsMenuClosed(r2)
        Lf:
            androidx.fragment.app.G r1 = r1.mChildFragmentManager
            r1.q(r2)
        L14:
            return
    }

    public void performPause() {
            r3 = this;
            androidx.fragment.app.G r0 = r3.mChildFragmentManager
            r1 = 5
            r0.u(r1)
            android.view.View r0 = r3.mView
            if (r0 == 0) goto L11
            androidx.fragment.app.Z r0 = r3.mViewLifecycleOwner
            androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_PAUSE
            r0.a(r1)
        L11:
            androidx.lifecycle.D r0 = r3.mLifecycleRegistry
            androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_PAUSE
            r0.g(r1)
            r0 = 6
            r3.mState = r0
            r0 = 0
            r3.mCalled = r0
            r3.onPause()
            boolean r0 = r3.mCalled
            if (r0 == 0) goto L26
            return
        L26:
            androidx.fragment.app.f0 r0 = new androidx.fragment.app.f0
            java.lang.String r1 = "Fragment "
            java.lang.String r2 = " did not call through to super.onPause()"
            java.lang.String r3 = A.b.d(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    public void performPictureInPictureModeChanged(boolean r1) {
            r0 = this;
            r0.onPictureInPictureModeChanged(r1)
            return
    }

    public boolean performPrepareOptionsMenu(android.view.Menu r3) {
            r2 = this;
            boolean r0 = r2.mHidden
            r1 = 0
            if (r0 != 0) goto L19
            boolean r0 = r2.mHasMenu
            if (r0 == 0) goto L11
            boolean r0 = r2.mMenuVisible
            if (r0 == 0) goto L11
            r2.onPrepareOptionsMenu(r3)
            r1 = 1
        L11:
            androidx.fragment.app.G r2 = r2.mChildFragmentManager
            boolean r2 = r2.t(r3)
            r2 = r2 | r1
            return r2
        L19:
            return r1
    }

    public void performPrimaryNavigationFragmentChanged() {
            r2 = this;
            androidx.fragment.app.G r0 = r2.mFragmentManager
            r0.getClass()
            boolean r0 = androidx.fragment.app.G.P(r2)
            java.lang.Boolean r1 = r2.mIsPrimaryNavigationFragment
            if (r1 == 0) goto L15
            boolean r1 = r1.booleanValue()
            if (r1 == r0) goto L14
            goto L15
        L14:
            return
        L15:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            r2.mIsPrimaryNavigationFragment = r1
            r2.onPrimaryNavigationFragmentChanged(r0)
            androidx.fragment.app.G r2 = r2.mChildFragmentManager
            r2.m0()
            androidx.fragment.app.o r0 = r2.f30903y
            r2.r(r0)
            return
    }

    public void performResume() {
            r4 = this;
            androidx.fragment.app.G r0 = r4.mChildFragmentManager
            r0.S()
            androidx.fragment.app.G r0 = r4.mChildFragmentManager
            r1 = 1
            r0.y(r1)
            r0 = 7
            r4.mState = r0
            r1 = 0
            r4.mCalled = r1
            r4.onResume()
            boolean r2 = r4.mCalled
            if (r2 == 0) goto L38
            androidx.lifecycle.D r2 = r4.mLifecycleRegistry
            androidx.lifecycle.u$a r3 = androidx.lifecycle.AbstractC2922u.a.ON_RESUME
            r2.g(r3)
            android.view.View r2 = r4.mView
            if (r2 == 0) goto L2a
            androidx.fragment.app.Z r2 = r4.mViewLifecycleOwner
            androidx.lifecycle.D r2 = r2.f31025e
            r2.g(r3)
        L2a:
            androidx.fragment.app.G r4 = r4.mChildFragmentManager
            r4.f30872G = r1
            r4.f30873H = r1
            androidx.fragment.app.J r2 = r4.f30879N
            r2.f30944f = r1
            r4.u(r0)
            return
        L38:
            androidx.fragment.app.f0 r0 = new androidx.fragment.app.f0
            java.lang.String r1 = "Fragment "
            java.lang.String r2 = " did not call through to super.onResume()"
            java.lang.String r4 = A.b.d(r1, r4, r2)
            r0.<init>(r4)
            throw r0
    }

    public void performSaveInstanceState(android.os.Bundle r1) {
            r0 = this;
            r0.onSaveInstanceState(r1)
            return
    }

    public void performStart() {
            r4 = this;
            androidx.fragment.app.G r0 = r4.mChildFragmentManager
            r0.S()
            androidx.fragment.app.G r0 = r4.mChildFragmentManager
            r1 = 1
            r0.y(r1)
            r0 = 5
            r4.mState = r0
            r1 = 0
            r4.mCalled = r1
            r4.onStart()
            boolean r2 = r4.mCalled
            if (r2 == 0) goto L38
            androidx.lifecycle.D r2 = r4.mLifecycleRegistry
            androidx.lifecycle.u$a r3 = androidx.lifecycle.AbstractC2922u.a.ON_START
            r2.g(r3)
            android.view.View r2 = r4.mView
            if (r2 == 0) goto L2a
            androidx.fragment.app.Z r2 = r4.mViewLifecycleOwner
            androidx.lifecycle.D r2 = r2.f31025e
            r2.g(r3)
        L2a:
            androidx.fragment.app.G r4 = r4.mChildFragmentManager
            r4.f30872G = r1
            r4.f30873H = r1
            androidx.fragment.app.J r2 = r4.f30879N
            r2.f30944f = r1
            r4.u(r0)
            return
        L38:
            androidx.fragment.app.f0 r0 = new androidx.fragment.app.f0
            java.lang.String r1 = "Fragment "
            java.lang.String r2 = " did not call through to super.onStart()"
            java.lang.String r4 = A.b.d(r1, r4, r2)
            r0.<init>(r4)
            throw r0
    }

    public void performStop() {
            r3 = this;
            androidx.fragment.app.G r0 = r3.mChildFragmentManager
            r1 = 1
            r0.f30873H = r1
            androidx.fragment.app.J r2 = r0.f30879N
            r2.f30944f = r1
            r1 = 4
            r0.u(r1)
            android.view.View r0 = r3.mView
            if (r0 == 0) goto L18
            androidx.fragment.app.Z r0 = r3.mViewLifecycleOwner
            androidx.lifecycle.u$a r2 = androidx.lifecycle.AbstractC2922u.a.ON_STOP
            r0.a(r2)
        L18:
            androidx.lifecycle.D r0 = r3.mLifecycleRegistry
            androidx.lifecycle.u$a r2 = androidx.lifecycle.AbstractC2922u.a.ON_STOP
            r0.g(r2)
            r3.mState = r1
            r0 = 0
            r3.mCalled = r0
            r3.onStop()
            boolean r0 = r3.mCalled
            if (r0 == 0) goto L2c
            return
        L2c:
            androidx.fragment.app.f0 r0 = new androidx.fragment.app.f0
            java.lang.String r1 = "Fragment "
            java.lang.String r2 = " did not call through to super.onStop()"
            java.lang.String r3 = A.b.d(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    public void performViewCreated() {
            r2 = this;
            android.os.Bundle r0 = r2.mSavedFragmentState
            if (r0 == 0) goto Lb
            java.lang.String r1 = "savedInstanceState"
            android.os.Bundle r0 = r0.getBundle(r1)
            goto Lc
        Lb:
            r0 = 0
        Lc:
            android.view.View r1 = r2.mView
            r2.onViewCreated(r1, r0)
            androidx.fragment.app.G r2 = r2.mChildFragmentManager
            r0 = 2
            r2.u(r0)
            return
    }

    public void postponeEnterTransition() {
            r1 = this;
            androidx.fragment.app.o$k r1 = r1.ensureAnimationInfo()
            r0 = 1
            r1.f31135u = r0
            return
    }

    public final void postponeEnterTransition(long r3, java.util.concurrent.TimeUnit r5) {
            r2 = this;
            androidx.fragment.app.o$k r0 = r2.ensureAnimationInfo()
            r1 = 1
            r0.f31135u = r1
            android.os.Handler r0 = r2.mPostponedHandler
            if (r0 == 0) goto L10
            java.lang.Runnable r1 = r2.mPostponedDurationRunnable
            r0.removeCallbacks(r1)
        L10:
            androidx.fragment.app.G r0 = r2.mFragmentManager
            if (r0 == 0) goto L1b
            androidx.fragment.app.y<?> r0 = r0.f30901v
            android.os.Handler r0 = r0.f31161c
            r2.mPostponedHandler = r0
            goto L26
        L1b:
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r2.mPostponedHandler = r0
        L26:
            android.os.Handler r0 = r2.mPostponedHandler
            java.lang.Runnable r1 = r2.mPostponedDurationRunnable
            r0.removeCallbacks(r1)
            android.os.Handler r0 = r2.mPostponedHandler
            java.lang.Runnable r2 = r2.mPostponedDurationRunnable
            long r3 = r5.toMillis(r3)
            r0.postDelayed(r2, r3)
            return
    }

    public final <I, O> p152h.c<I> registerForActivityResult(p171i.a<I, O> r2, p152h.b<O> r3) {
            r1 = this;
            androidx.fragment.app.o$h r0 = new androidx.fragment.app.o$h
            r0.<init>(r1)
            h.c r1 = r1.prepareCallInternal(r2, r0, r3)
            return r1
    }

    public final <I, O> p152h.c<I> registerForActivityResult(p171i.a<I, O> r2, p152h.e r3, p152h.b<O> r4) {
            r1 = this;
            androidx.fragment.app.o$i r0 = new androidx.fragment.app.o$i
            r0.<init>(r3)
            h.c r1 = r1.prepareCallInternal(r2, r0, r4)
            return r1
    }

    public void registerForContextMenu(android.view.View r1) {
            r0 = this;
            r1.setOnCreateContextMenuListener(r0)
            return
    }

    @java.lang.Deprecated
    public final void requestPermissions(java.lang.String[] r3, int r4) {
            r2 = this;
            androidx.fragment.app.y<?> r0 = r2.mHost
            if (r0 == 0) goto L25
            androidx.fragment.app.G r0 = r2.getParentFragmentManager()
            h.h r1 = r0.f30869D
            if (r1 == 0) goto L1f
            androidx.fragment.app.G$n r1 = new androidx.fragment.app.G$n
            java.lang.String r2 = r2.mWho
            r1.<init>(r2, r4)
            java.util.ArrayDeque<androidx.fragment.app.G$n> r2 = r0.f30870E
            r2.addLast(r1)
            h.h r2 = r0.f30869D
            r4 = 0
            r2.a(r3, r4)
            return
        L1f:
            androidx.fragment.app.y<?> r2 = r0.f30901v
            r2.getClass()
            return
        L25:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Fragment "
            java.lang.String r0 = " not attached to Activity"
            java.lang.String r2 = A.b.d(r4, r2, r0)
            r3.<init>(r2)
            throw r3
    }

    public final androidx.fragment.app.ActivityC2871t requireActivity() {
            r3 = this;
            androidx.fragment.app.t r0 = r3.getActivity()
            if (r0 == 0) goto L7
            return r0
        L7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Fragment "
            java.lang.String r2 = " not attached to an activity."
            java.lang.String r3 = A.b.d(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    public final android.os.Bundle requireArguments() {
            r3 = this;
            android.os.Bundle r0 = r3.getArguments()
            if (r0 == 0) goto L7
            return r0
        L7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Fragment "
            java.lang.String r2 = " does not have any arguments."
            java.lang.String r3 = A.b.d(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    public final android.content.Context requireContext() {
            r3 = this;
            android.content.Context r0 = r3.getContext()
            if (r0 == 0) goto L7
            return r0
        L7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Fragment "
            java.lang.String r2 = " not attached to a context."
            java.lang.String r3 = A.b.d(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    @java.lang.Deprecated
    public final androidx.fragment.app.G requireFragmentManager() {
            r0 = this;
            androidx.fragment.app.G r0 = r0.getParentFragmentManager()
            return r0
    }

    public final java.lang.Object requireHost() {
            r3 = this;
            java.lang.Object r0 = r3.getHost()
            if (r0 == 0) goto L7
            return r0
        L7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Fragment "
            java.lang.String r2 = " not attached to a host."
            java.lang.String r3 = A.b.d(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    public final androidx.fragment.app.ComponentCallbacksC2867o requireParentFragment() {
            r3 = this;
            androidx.fragment.app.o r0 = r3.getParentFragment()
            if (r0 != 0) goto L38
            android.content.Context r0 = r3.getContext()
            java.lang.String r1 = "Fragment "
            if (r0 != 0) goto L1a
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = " is not attached to any Fragment or host"
            java.lang.String r3 = A.b.d(r1, r3, r2)
            r0.<init>(r3)
            throw r0
        L1a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            r2.append(r3)
            java.lang.String r1 = " is not a child Fragment, it is directly attached to "
            r2.append(r1)
            android.content.Context r3 = r3.getContext()
            r2.append(r3)
            java.lang.String r3 = r2.toString()
            r0.<init>(r3)
            throw r0
        L38:
            return r0
    }

    public final android.view.View requireView() {
            r3 = this;
            android.view.View r0 = r3.getView()
            if (r0 == 0) goto L7
            return r0
        L7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Fragment "
            java.lang.String r2 = " did not return a View from onCreateView() or this was called before onCreateView()."
            java.lang.String r3 = A.b.d(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    public void restoreChildFragmentState() {
            r2 = this;
            android.os.Bundle r0 = r2.mSavedFragmentState
            if (r0 == 0) goto L20
            java.lang.String r1 = "childFragmentManager"
            android.os.Bundle r0 = r0.getBundle(r1)
            if (r0 == 0) goto L20
            androidx.fragment.app.G r1 = r2.mChildFragmentManager
            r1.b0(r0)
            androidx.fragment.app.G r2 = r2.mChildFragmentManager
            r0 = 0
            r2.f30872G = r0
            r2.f30873H = r0
            androidx.fragment.app.J r1 = r2.f30879N
            r1.f30944f = r0
            r0 = 1
            r2.u(r0)
        L20:
            return
    }

    public final void restoreViewState(android.os.Bundle r3) {
            r2 = this;
            android.util.SparseArray<android.os.Parcelable> r0 = r2.mSavedViewState
            if (r0 == 0) goto Lc
            android.view.View r1 = r2.mView
            r1.restoreHierarchyState(r0)
            r0 = 0
            r2.mSavedViewState = r0
        Lc:
            r0 = 0
            r2.mCalled = r0
            r2.onViewStateRestored(r3)
            boolean r3 = r2.mCalled
            if (r3 == 0) goto L22
            android.view.View r3 = r2.mView
            if (r3 == 0) goto L21
            androidx.fragment.app.Z r2 = r2.mViewLifecycleOwner
            androidx.lifecycle.u$a r3 = androidx.lifecycle.AbstractC2922u.a.ON_CREATE
            r2.a(r3)
        L21:
            return
        L22:
            androidx.fragment.app.f0 r3 = new androidx.fragment.app.f0
            java.lang.String r0 = "Fragment "
            java.lang.String r1 = " did not call through to super.onViewStateRestored()"
            java.lang.String r2 = A.b.d(r0, r2, r1)
            r3.<init>(r2)
            throw r3
    }

    public void setAllowEnterTransitionOverlap(boolean r1) {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.ensureAnimationInfo()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.f31130p = r1
            return
    }

    public void setAllowReturnTransitionOverlap(boolean r1) {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.ensureAnimationInfo()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.f31129o = r1
            return
    }

    public void setAnimations(int r2, int r3, int r4, int r5) {
            r1 = this;
            androidx.fragment.app.o$k r0 = r1.mAnimationInfo
            if (r0 != 0) goto Ld
            if (r2 != 0) goto Ld
            if (r3 != 0) goto Ld
            if (r4 != 0) goto Ld
            if (r5 != 0) goto Ld
            return
        Ld:
            androidx.fragment.app.o$k r0 = r1.ensureAnimationInfo()
            r0.f31117b = r2
            androidx.fragment.app.o$k r2 = r1.ensureAnimationInfo()
            r2.f31118c = r3
            androidx.fragment.app.o$k r2 = r1.ensureAnimationInfo()
            r2.f31119d = r4
            androidx.fragment.app.o$k r1 = r1.ensureAnimationInfo()
            r1.f31120e = r5
            return
    }

    public void setArguments(android.os.Bundle r2) {
            r1 = this;
            androidx.fragment.app.G r0 = r1.mFragmentManager
            if (r0 == 0) goto L13
            boolean r0 = r1.isStateSaved()
            if (r0 != 0) goto Lb
            goto L13
        Lb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Fragment already added and state has been saved"
            r1.<init>(r2)
            throw r1
        L13:
            r1.mArguments = r2
            return
    }

    public void setEnterSharedElementCallback(p215k2.w r1) {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.ensureAnimationInfo()
            r0.f31131q = r1
            return
    }

    public void setEnterTransition(java.lang.Object r1) {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.ensureAnimationInfo()
            r0.f31124i = r1
            return
    }

    public void setExitSharedElementCallback(p215k2.w r1) {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.ensureAnimationInfo()
            r0.f31132r = r1
            return
    }

    public void setExitTransition(java.lang.Object r1) {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.ensureAnimationInfo()
            r0.f31126k = r1
            return
    }

    public void setFocusedView(android.view.View r1) {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.ensureAnimationInfo()
            r0.f31134t = r1
            return
    }

    @java.lang.Deprecated
    public void setHasOptionsMenu(boolean r2) {
            r1 = this;
            boolean r0 = r1.mHasMenu
            if (r0 == r2) goto L17
            r1.mHasMenu = r2
            boolean r2 = r1.isAdded()
            if (r2 == 0) goto L17
            boolean r2 = r1.isHidden()
            if (r2 != 0) goto L17
            androidx.fragment.app.y<?> r1 = r1.mHost
            r1.l()
        L17:
            return
    }

    public void setInitialSavedState(androidx.fragment.app.ComponentCallbacksC2867o.n r2) {
            r1 = this;
            androidx.fragment.app.G r0 = r1.mFragmentManager
            if (r0 != 0) goto Lf
            if (r2 == 0) goto Lb
            android.os.Bundle r2 = r2.f31136a
            if (r2 == 0) goto Lb
            goto Lc
        Lb:
            r2 = 0
        Lc:
            r1.mSavedFragmentState = r2
            return
        Lf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Fragment already added"
            r1.<init>(r2)
            throw r1
    }

    public void setMenuVisibility(boolean r2) {
            r1 = this;
            boolean r0 = r1.mMenuVisible
            if (r0 == r2) goto L1b
            r1.mMenuVisible = r2
            boolean r2 = r1.mHasMenu
            if (r2 == 0) goto L1b
            boolean r2 = r1.isAdded()
            if (r2 == 0) goto L1b
            boolean r2 = r1.isHidden()
            if (r2 != 0) goto L1b
            androidx.fragment.app.y<?> r1 = r1.mHost
            r1.l()
        L1b:
            return
    }

    public void setNextTransition(int r2) {
            r1 = this;
            androidx.fragment.app.o$k r0 = r1.mAnimationInfo
            if (r0 != 0) goto L7
            if (r2 != 0) goto L7
            return
        L7:
            r1.ensureAnimationInfo()
            androidx.fragment.app.o$k r1 = r1.mAnimationInfo
            r1.f31121f = r2
            return
    }

    public void setPopDirection(boolean r2) {
            r1 = this;
            androidx.fragment.app.o$k r0 = r1.mAnimationInfo
            if (r0 != 0) goto L5
            return
        L5:
            androidx.fragment.app.o$k r1 = r1.ensureAnimationInfo()
            r1.f31116a = r2
            return
    }

    public void setPostOnViewCreatedAlpha(float r1) {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.ensureAnimationInfo()
            r0.f31133s = r1
            return
    }

    public void setReenterTransition(java.lang.Object r1) {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.ensureAnimationInfo()
            r0.l = r1
            return
    }

    @java.lang.Deprecated
    public void setRetainInstance(boolean r4) {
            r3 = this;
            W2.b$b r0 = W2.b.f24733a
            W2.h r0 = new W2.h
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Attempting to set retain instance for fragment "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r3, r1)
            W2.b.b(r0)
            W2.b$b r0 = W2.b.a(r3)
            r0.getClass()
            r3.mRetainInstance = r4
            androidx.fragment.app.G r0 = r3.mFragmentManager
            if (r0 == 0) goto L33
            if (r4 == 0) goto L2d
            androidx.fragment.app.J r4 = r0.f30879N
            r4.a(r3)
            return
        L2d:
            androidx.fragment.app.J r4 = r0.f30879N
            r4.c(r3)
            return
        L33:
            r4 = 1
            r3.mRetainInstanceChangedWhileDetached = r4
            return
    }

    public void setReturnTransition(java.lang.Object r1) {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.ensureAnimationInfo()
            r0.f31125j = r1
            return
    }

    public void setSharedElementEnterTransition(java.lang.Object r1) {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.ensureAnimationInfo()
            r0.f31127m = r1
            return
    }

    public void setSharedElementNames(java.util.ArrayList<java.lang.String> r1, java.util.ArrayList<java.lang.String> r2) {
            r0 = this;
            r0.ensureAnimationInfo()
            androidx.fragment.app.o$k r0 = r0.mAnimationInfo
            r0.f31122g = r1
            r0.f31123h = r2
            return
    }

    public void setSharedElementReturnTransition(java.lang.Object r1) {
            r0 = this;
            androidx.fragment.app.o$k r0 = r0.ensureAnimationInfo()
            r0.f31128n = r1
            return
    }

    @java.lang.Deprecated
    public void setTargetFragment(androidx.fragment.app.ComponentCallbacksC2867o r4, int r5) {
            r3 = this;
            if (r4 == 0) goto L31
            W2.b$b r0 = W2.b.f24733a
            W2.i r0 = new W2.i
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Attempting to set target fragment "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r2 = " with request code "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r2 = " for fragment "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r3, r1)
            W2.b.b(r0)
            W2.b$b r0 = W2.b.a(r3)
            r0.getClass()
        L31:
            androidx.fragment.app.G r0 = r3.mFragmentManager
            r1 = 0
            if (r4 == 0) goto L39
            androidx.fragment.app.G r2 = r4.mFragmentManager
            goto L3a
        L39:
            r2 = r1
        L3a:
            if (r0 == 0) goto L4f
            if (r2 == 0) goto L4f
            if (r0 != r2) goto L41
            goto L4f
        L41:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Fragment "
            java.lang.String r0 = " must share the same FragmentManager to be set as a target fragment"
            java.lang.String r4 = A.b.d(r5, r4, r0)
            r3.<init>(r4)
            throw r3
        L4f:
            r0 = r4
        L50:
            if (r0 == 0) goto L7f
            boolean r2 = r0.equals(r3)
            if (r2 != 0) goto L5e
            r2 = 0
            androidx.fragment.app.o r0 = r0.getTargetFragment(r2)
            goto L50
        L5e:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Setting "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = " as the target of "
            r0.append(r4)
            r0.append(r3)
            java.lang.String r3 = " would create a target cycle"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r5.<init>(r3)
            throw r5
        L7f:
            if (r4 != 0) goto L86
            r3.mTargetWho = r1
            r3.mTarget = r1
            goto L99
        L86:
            androidx.fragment.app.G r0 = r3.mFragmentManager
            if (r0 == 0) goto L95
            androidx.fragment.app.G r0 = r4.mFragmentManager
            if (r0 == 0) goto L95
            java.lang.String r4 = r4.mWho
            r3.mTargetWho = r4
            r3.mTarget = r1
            goto L99
        L95:
            r3.mTargetWho = r1
            r3.mTarget = r4
        L99:
            r3.mTargetRequestCode = r5
            return
    }

    @java.lang.Deprecated
    public void setUserVisibleHint(boolean r8) {
            r7 = this;
            W2.b$b r0 = W2.b.f24733a
            W2.j r0 = new W2.j
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Attempting to set user visible hint to "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r2 = " for fragment "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            r0.<init>(r7, r1)
            W2.b.b(r0)
            W2.b$b r0 = W2.b.a(r7)
            r0.getClass()
            boolean r0 = r7.mUserVisibleHint
            r1 = 0
            r2 = 1
            r3 = 5
            if (r0 != 0) goto L5a
            if (r8 == 0) goto L5a
            int r0 = r7.mState
            if (r0 >= r3) goto L5a
            androidx.fragment.app.G r0 = r7.mFragmentManager
            if (r0 == 0) goto L5a
            boolean r0 = r7.isAdded()
            if (r0 == 0) goto L5a
            boolean r0 = r7.mIsCreated
            if (r0 == 0) goto L5a
            androidx.fragment.app.G r0 = r7.mFragmentManager
            androidx.fragment.app.O r4 = r0.g(r7)
            androidx.fragment.app.o r5 = r4.f30964c
            boolean r6 = r5.mDeferStart
            if (r6 == 0) goto L5a
            boolean r6 = r0.f30882b
            if (r6 == 0) goto L55
            r0.f30875J = r2
            goto L5a
        L55:
            r5.mDeferStart = r1
            r4.i()
        L5a:
            r7.mUserVisibleHint = r8
            int r0 = r7.mState
            if (r0 >= r3) goto L63
            if (r8 != 0) goto L63
            r1 = r2
        L63:
            r7.mDeferStart = r1
            android.os.Bundle r0 = r7.mSavedFragmentState
            if (r0 == 0) goto L6f
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            r7.mSavedUserVisibleHint = r8
        L6f:
            return
    }

    public boolean shouldShowRequestPermissionRationale(java.lang.String r1) {
            r0 = this;
            androidx.fragment.app.y<?> r0 = r0.mHost
            if (r0 == 0) goto L9
            boolean r0 = r0.k(r1)
            return r0
        L9:
            r0 = 0
            return r0
    }

    public void startActivity(android.content.Intent r2) {
            r1 = this;
            r0 = 0
            r1.startActivity(r2, r0)
            return
    }

    public void startActivity(android.content.Intent r2, android.os.Bundle r3) {
            r1 = this;
            androidx.fragment.app.y<?> r0 = r1.mHost
            if (r0 == 0) goto La
            androidx.fragment.app.t r1 = r0.f31160b
            r1.startActivity(r2, r3)
            return
        La:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Fragment "
            java.lang.String r0 = " not attached to Activity"
            java.lang.String r1 = A.b.d(r3, r1, r0)
            r2.<init>(r1)
            throw r2
    }

    @java.lang.Deprecated
    public void startActivityForResult(android.content.Intent r2, int r3) {
            r1 = this;
            r0 = 0
            r1.startActivityForResult(r2, r3, r0)
            return
    }

    @java.lang.Deprecated
    public void startActivityForResult(android.content.Intent r3, int r4, android.os.Bundle r5) {
            r2 = this;
            androidx.fragment.app.y<?> r0 = r2.mHost
            if (r0 == 0) goto L3c
            androidx.fragment.app.G r0 = r2.getParentFragmentManager()
            h.h r1 = r0.f30867B
            if (r1 == 0) goto L26
            androidx.fragment.app.G$n r1 = new androidx.fragment.app.G$n
            java.lang.String r2 = r2.mWho
            r1.<init>(r2, r4)
            java.util.ArrayDeque<androidx.fragment.app.G$n> r2 = r0.f30870E
            r2.addLast(r1)
            if (r5 == 0) goto L1f
            java.lang.String r2 = "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE"
            r3.putExtra(r2, r5)
        L1f:
            h.h r2 = r0.f30867B
            r4 = 0
            r2.a(r3, r4)
            return
        L26:
            androidx.fragment.app.y<?> r2 = r0.f30901v
            r0 = -1
            if (r4 != r0) goto L31
            androidx.fragment.app.t r2 = r2.f31160b
            r2.startActivity(r3, r5)
            return
        L31:
            r2.getClass()
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Starting activity with a requestCode requires a FragmentActivity host"
            r2.<init>(r3)
            throw r2
        L3c:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Fragment "
            java.lang.String r5 = " not attached to Activity"
            java.lang.String r2 = A.b.d(r4, r2, r5)
            r3.<init>(r2)
            throw r3
    }

    @java.lang.Deprecated
    public void startIntentSenderForResult(android.content.IntentSender r9, int r10, android.content.Intent r11, int r12, int r13, int r14, android.os.Bundle r15) throws android.content.IntentSender.SendIntentException {
            r8 = this;
            androidx.fragment.app.y<?> r0 = r8.mHost
            if (r0 == 0) goto L85
            r0 = 2
            boolean r1 = androidx.fragment.app.G.M(r0)
            if (r1 == 0) goto L17
            r8.toString()
            java.util.Objects.toString(r9)
            java.util.Objects.toString(r11)
            java.util.Objects.toString(r15)
        L17:
            androidx.fragment.app.G r1 = r8.getParentFragmentManager()
            h.h r2 = r1.f30868C
            if (r2 == 0) goto L68
            if (r15 == 0) goto L42
            if (r11 != 0) goto L2e
            android.content.Intent r11 = new android.content.Intent
            r11.<init>()
            java.lang.String r14 = "androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE"
            r2 = 1
            r11.putExtra(r14, r2)
        L2e:
            boolean r14 = androidx.fragment.app.G.M(r0)
            if (r14 == 0) goto L3d
            r15.toString()
            r11.toString()
            java.util.Objects.toString(r8)
        L3d:
            java.lang.String r14 = "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE"
            r11.putExtra(r14, r15)
        L42:
            java.lang.String r14 = "intentSender"
            kotlin.jvm.internal.l.g(r9, r14)
            h.j r14 = new h.j
            r14.<init>(r9, r11, r12, r13)
            androidx.fragment.app.G$n r9 = new androidx.fragment.app.G$n
            java.lang.String r11 = r8.mWho
            r9.<init>(r11, r10)
            java.util.ArrayDeque<androidx.fragment.app.G$n> r10 = r1.f30870E
            r10.addLast(r9)
            boolean r9 = androidx.fragment.app.G.M(r0)
            if (r9 == 0) goto L61
            r8.toString()
        L61:
            h.h r8 = r1.f30868C
            r9 = 0
            r8.a(r14, r9)
            return
        L68:
            androidx.fragment.app.y<?> r8 = r1.f30901v
            r0 = -1
            if (r10 != r0) goto L7a
            androidx.fragment.app.t r0 = r8.f31159a
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r0.startIntentSenderForResult(r1, r2, r3, r4, r5, r6, r7)
            return
        L7a:
            r8.getClass()
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Starting intent sender with a requestCode requires a FragmentActivity host"
            r8.<init>(r9)
            throw r8
        L85:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Fragment "
            java.lang.String r11 = " not attached to Activity"
            java.lang.String r8 = A.b.d(r10, r8, r11)
            r9.<init>(r8)
            throw r9
    }

    public void startPostponedEnterTransition() {
            r2 = this;
            androidx.fragment.app.o$k r0 = r2.mAnimationInfo
            if (r0 == 0) goto L38
            androidx.fragment.app.o$k r0 = r2.ensureAnimationInfo()
            boolean r0 = r0.f31135u
            if (r0 != 0) goto Ld
            goto L38
        Ld:
            androidx.fragment.app.y<?> r0 = r2.mHost
            if (r0 != 0) goto L19
            androidx.fragment.app.o$k r2 = r2.ensureAnimationInfo()
            r0 = 0
            r2.f31135u = r0
            return
        L19:
            android.os.Looper r0 = android.os.Looper.myLooper()
            androidx.fragment.app.y<?> r1 = r2.mHost
            android.os.Handler r1 = r1.f31161c
            android.os.Looper r1 = r1.getLooper()
            if (r0 == r1) goto L34
            androidx.fragment.app.y<?> r0 = r2.mHost
            android.os.Handler r0 = r0.f31161c
            androidx.fragment.app.o$d r1 = new androidx.fragment.app.o$d
            r1.<init>(r2)
            r0.postAtFrontOfQueue(r1)
            return
        L34:
            r0 = 1
            r2.callStartTransitionListener(r0)
        L38:
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 128(0x80, float:1.8E-43)
            r0.<init>(r1)
            java.lang.Class r1 = r2.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            java.lang.String r1 = "{"
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r2)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = "} ("
            r0.append(r1)
            java.lang.String r1 = r2.mWho
            r0.append(r1)
            int r1 = r2.mFragmentId
            if (r1 == 0) goto L3e
            java.lang.String r1 = " id=0x"
            r0.append(r1)
            int r1 = r2.mFragmentId
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
        L3e:
            java.lang.String r1 = r2.mTag
            if (r1 == 0) goto L4c
            java.lang.String r1 = " tag="
            r0.append(r1)
            java.lang.String r2 = r2.mTag
            r0.append(r2)
        L4c:
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public void unregisterForContextMenu(android.view.View r1) {
            r0 = this;
            r0 = 0
            r1.setOnCreateContextMenuListener(r0)
            return
    }
}
