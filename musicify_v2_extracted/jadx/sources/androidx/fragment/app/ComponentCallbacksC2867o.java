package androidx.fragment.app;

import I.C1273x0;
import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.g0;
import androidx.loader.app.LoaderManagerImpl;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: androidx.fragment.app.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ComponentCallbacksC2867o implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.C, g0, InterfaceC2919q, p218k5.e {
    static final int ACTIVITY_CREATED = 4;
    static final int ATTACHED = 0;
    static final int AWAITING_ENTER_EFFECTS = 6;
    static final int AWAITING_EXIT_EFFECTS = 3;
    static final int CREATED = 1;
    static final int INITIALIZING = -1;
    static final int RESUMED = 7;
    static final int STARTED = 5;
    static final Object USE_DEFAULT_TRANSITION = new Object();
    static final int VIEW_CREATED = 2;
    boolean mAdded;
    k mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    boolean mBeingSaved;
    private boolean mCalled;
    G mChildFragmentManager;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    androidx.lifecycle.e0.c mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    G mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    AbstractC2876y<?> mHost;
    boolean mInLayout;
    boolean mIsCreated;
    private Boolean mIsPrimaryNavigationFragment;
    LayoutInflater mLayoutInflater;
    androidx.lifecycle.D mLifecycleRegistry;
    AbstractC2922u.b mMaxState;
    boolean mMenuVisible;
    private final AtomicInteger mNextLocalRequestCode;
    private final ArrayList<m> mOnPreAttachedListeners;
    ComponentCallbacksC2867o mParentFragment;
    boolean mPerformedCreateView;
    Runnable mPostponedDurationRunnable;
    Handler mPostponedHandler;
    public String mPreviousWho;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    Bundle mSavedFragmentState;
    private final m mSavedStateAttachListener;
    p218k5.d mSavedStateRegistryController;
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    int mState;
    String mTag;
    ComponentCallbacksC2867o mTarget;
    int mTargetRequestCode;
    String mTargetWho;
    boolean mUserVisibleHint;
    View mView;
    Z mViewLifecycleOwner;
    MutableLiveData<androidx.lifecycle.C> mViewLifecycleOwnerLiveData;
    String mWho;

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: renamed from: androidx.fragment.app.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a<I> extends p152h.c<I> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AtomicReference f31102a;

        public a(AtomicReference atomicReference) {
            this.f31102a = atomicReference;
        }

        @Override // p152h.c
        public final void a(Object obj, k2.d.a aVar) {
            p152h.c cVar = (p152h.c) this.f31102a.get();
            if (cVar == null) {
                throw new IllegalStateException("Operation cannot be started before fragment is in created state");
            }
            cVar.a(obj, aVar);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ComponentCallbacksC2867o.this.startPostponedEnterTransition();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends m {
        public c() {
        }

        @Override // androidx.fragment.app.ComponentCallbacksC2867o.m
        public final void a() {
            ComponentCallbacksC2867o componentCallbacksC2867o = ComponentCallbacksC2867o.this;
            componentCallbacksC2867o.mSavedStateRegistryController.f61876a.a();
            androidx.lifecycle.U.b(componentCallbacksC2867o);
            Bundle bundle = componentCallbacksC2867o.mSavedFragmentState;
            componentCallbacksC2867o.mSavedStateRegistryController.a(bundle != null ? bundle.getBundle("registryState") : null);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ComponentCallbacksC2867o.this.callStartTransitionListener(false);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d0 f31106a;

        public e(d0 d0Var) {
            this.f31106a = d0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f31106a.c();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f extends AbstractC2873v {
        public f() {
        }

        @Override // androidx.fragment.app.AbstractC2873v
        public final View c(int i10) {
            ComponentCallbacksC2867o componentCallbacksC2867o = ComponentCallbacksC2867o.this;
            View view = componentCallbacksC2867o.mView;
            if (view != null) {
                return view.findViewById(i10);
            }
            throw new IllegalStateException("Fragment " + componentCallbacksC2867o + " does not have a view");
        }

        @Override // androidx.fragment.app.AbstractC2873v
        public final boolean f() {
            return ComponentCallbacksC2867o.this.mView != null;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$g */
    /* JADX INFO: compiled from: MusicApp */
    public class g implements androidx.lifecycle.A {
        public g() {
        }

        @Override // androidx.lifecycle.A
        public final void i(androidx.lifecycle.C c10, AbstractC2922u.a aVar) {
            View view;
            if (aVar != AbstractC2922u.a.ON_STOP || (view = ComponentCallbacksC2867o.this.mView) == null) {
                return;
            }
            view.cancelPendingInputEvents();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$h */
    /* JADX INFO: compiled from: MusicApp */
    public class h implements p389t.a<Void, p152h.e> {
        public h() {
        }

        @Override // p389t.a, Tf.e
        public final Object apply(Object obj) {
            ComponentCallbacksC2867o componentCallbacksC2867o = ComponentCallbacksC2867o.this;
            Object obj2 = componentCallbacksC2867o.mHost;
            return obj2 instanceof p152h.i ? ((p152h.i) obj2).e() : componentCallbacksC2867o.requireActivity().f57012j;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$i */
    /* JADX INFO: compiled from: MusicApp */
    public class i implements p389t.a<Void, p152h.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p152h.e f31110a;

        public i(p152h.e eVar) {
            this.f31110a = eVar;
        }

        @Override // p389t.a, Tf.e
        public final Object apply(Object obj) {
            return this.f31110a;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$j */
    /* JADX INFO: compiled from: MusicApp */
    public class j extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p389t.a f31111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AtomicReference f31112b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p171i.a f31113c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p152h.b f31114d;

        public j(p389t.a aVar, AtomicReference atomicReference, p171i.a aVar2, p152h.b bVar) {
            this.f31111a = aVar;
            this.f31112b = atomicReference;
            this.f31113c = aVar2;
            this.f31114d = bVar;
        }

        @Override // androidx.fragment.app.ComponentCallbacksC2867o.m
        public final void a() {
            ComponentCallbacksC2867o componentCallbacksC2867o = ComponentCallbacksC2867o.this;
            this.f31112b.set(((p152h.e) this.f31111a.apply(null)).c(componentCallbacksC2867o.generateActivityResultKey(), componentCallbacksC2867o, this.f31113c, this.f31114d));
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
        public ArrayList<String> f31122g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ArrayList<String> f31123h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Object f31124i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Object f31125j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Object f31126k;
        public Object l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Object f31127m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Object f31128n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Boolean f31129o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Boolean f31130p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public p215k2.w f31131q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public p215k2.w f31132r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public float f31133s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public View f31134t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f31135u;
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$l */
    /* JADX INFO: compiled from: MusicApp */
    public static class l extends RuntimeException {
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$m */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class m {
        public abstract void a();
    }

    public ComponentCallbacksC2867o() {
        this.mState = -1;
        this.mWho = UUID.randomUUID().toString();
        this.mTargetWho = null;
        this.mIsPrimaryNavigationFragment = null;
        this.mChildFragmentManager = new H();
        this.mMenuVisible = true;
        this.mUserVisibleHint = true;
        this.mPostponedDurationRunnable = new b();
        this.mMaxState = AbstractC2922u.b.RESUMED;
        this.mViewLifecycleOwnerLiveData = new MutableLiveData<>();
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mOnPreAttachedListeners = new ArrayList<>();
        this.mSavedStateAttachListener = new c();
        initLifecycle();
    }

    private k ensureAnimationInfo() {
        if (this.mAnimationInfo == null) {
            k kVar = new k();
            kVar.f31124i = null;
            Object obj = USE_DEFAULT_TRANSITION;
            kVar.f31125j = obj;
            kVar.f31126k = null;
            kVar.l = obj;
            kVar.f31127m = null;
            kVar.f31128n = obj;
            kVar.f31131q = null;
            kVar.f31132r = null;
            kVar.f31133s = 1.0f;
            kVar.f31134t = null;
            this.mAnimationInfo = kVar;
        }
        return this.mAnimationInfo;
    }

    private int getMinimumMaxLifecycleState() {
        AbstractC2922u.b bVar = this.mMaxState;
        return (bVar == AbstractC2922u.b.INITIALIZED || this.mParentFragment == null) ? bVar.ordinal() : Math.min(bVar.ordinal(), this.mParentFragment.getMinimumMaxLifecycleState());
    }

    private void initLifecycle() {
        this.mLifecycleRegistry = new androidx.lifecycle.D(this);
        this.mSavedStateRegistryController = new p218k5.d(new p256m5.b(this, new C1273x0(this, 9)));
        this.mDefaultFactory = null;
        if (this.mOnPreAttachedListeners.contains(this.mSavedStateAttachListener)) {
            return;
        }
        registerOnPreAttachListener(this.mSavedStateAttachListener);
    }

    @Deprecated
    public static ComponentCallbacksC2867o instantiate(Context context, String str) {
        return instantiate(context, str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$performCreateView$0() {
        Z z10 = this.mViewLifecycleOwner;
        z10.f31026f.a(this.mSavedViewRegistryState);
        this.mSavedViewRegistryState = null;
    }

    private <I, O> p152h.c<I> prepareCallInternal(p171i.a<I, O> aVar, p389t.a<Void, p152h.e> aVar2, p152h.b<O> bVar) {
        if (this.mState > 1) {
            throw new IllegalStateException(A.b.d("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."));
        }
        AtomicReference atomicReference = new AtomicReference();
        registerOnPreAttachListener(new j(aVar2, atomicReference, aVar, bVar));
        return new a(atomicReference);
    }

    private void registerOnPreAttachListener(m mVar) {
        if (this.mState >= 0) {
            mVar.a();
        } else {
            this.mOnPreAttachedListeners.add(mVar);
        }
    }

    public Activity J0() {
        return getActivity();
    }

    public void callStartTransitionListener(boolean z10) {
        ViewGroup viewGroup;
        G g10;
        k kVar = this.mAnimationInfo;
        if (kVar != null) {
            kVar.f31135u = false;
        }
        if (this.mView == null || (viewGroup = this.mContainer) == null || (g10 = this.mFragmentManager) == null) {
            return;
        }
        d0 d0VarF = d0.f(viewGroup, g10);
        d0VarF.g();
        if (z10) {
            this.mHost.f31161c.post(new e(d0VarF));
        } else {
            d0VarF.c();
        }
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
            this.mPostponedHandler = null;
        }
    }

    public AbstractC2873v createFragmentContainer() {
        return new f();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.mFragmentId));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.mContainerId));
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        if (this.mSavedViewRegistryState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.mSavedViewRegistryState);
        }
        ComponentCallbacksC2867o targetFragment = getTargetFragment(false);
        if (targetFragment != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(targetFragment);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(getPopDirection());
        if (getEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(getEnterAnim());
        }
        if (getExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(getExitAnim());
        }
        if (getPopEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(getPopEnterAnim());
        }
        if (getPopExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(getPopExitAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getAnimatingAway() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(getAnimatingAway());
        }
        if (getContext() != null) {
            androidx.loader.app.a.a(this).b(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + ":");
        this.mChildFragmentManager.v(A.c.d(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public ComponentCallbacksC2867o findFragmentByWho(String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.f30883c.c(str);
    }

    public String generateActivityResultKey() {
        return "fragment_" + this.mWho + "_rq#" + this.mNextLocalRequestCode.getAndIncrement();
    }

    public final ActivityC2871t getActivity() {
        AbstractC2876y<?> abstractC2876y = this.mHost;
        if (abstractC2876y == null) {
            return null;
        }
        return abstractC2876y.f31159a;
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        k kVar = this.mAnimationInfo;
        if (kVar == null || (bool = kVar.f31130p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
        Boolean bool;
        k kVar = this.mAnimationInfo;
        if (kVar == null || (bool = kVar.f31129o) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public View getAnimatingAway() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        kVar.getClass();
        return null;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final G getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        throw new IllegalStateException(A.b.d("Fragment ", this, " has not been attached yet."));
    }

    public Context getContext() {
        AbstractC2876y<?> abstractC2876y = this.mHost;
        if (abstractC2876y == null) {
            return null;
        }
        return abstractC2876y.f31160b;
    }

    @Override // androidx.lifecycle.InterfaceC2919q
    public p374s3.a getDefaultViewModelCreationExtras() {
        Object obj;
        Application application;
        Context applicationContext = requireContext().getApplicationContext();
        while (true) {
            obj = null;
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && G.M(3)) {
            Objects.toString(requireContext().getApplicationContext());
        }
        p374s3.d dVar = new p374s3.d(obj);
        LinkedHashMap linkedHashMap = dVar.f75176a;
        if (application != null) {
            linkedHashMap.put(androidx.lifecycle.e0.a.f31553d, application);
        }
        linkedHashMap.put(androidx.lifecycle.U.f31500a, this);
        linkedHashMap.put(androidx.lifecycle.U.f31501b, this);
        if (getArguments() != null) {
            linkedHashMap.put(androidx.lifecycle.U.f31502c, getArguments());
        }
        return dVar;
    }

    @Override // androidx.lifecycle.InterfaceC2919q
    public androidx.lifecycle.e0.c getDefaultViewModelProviderFactory() {
        Application application;
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.mDefaultFactory == null) {
            Context applicationContext = requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && G.M(3)) {
                Objects.toString(requireContext().getApplicationContext());
            }
            this.mDefaultFactory = new androidx.lifecycle.W(application, this, getArguments());
        }
        return this.mDefaultFactory;
    }

    public int getEnterAnim() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f31117b;
    }

    public Object getEnterTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f31124i;
    }

    public p215k2.w getEnterTransitionCallback() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f31131q;
    }

    public int getExitAnim() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f31118c;
    }

    public Object getExitTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f31126k;
    }

    public p215k2.w getExitTransitionCallback() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f31132r;
    }

    public View getFocusedView() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f31134t;
    }

    @Deprecated
    public final G getFragmentManager() {
        return this.mFragmentManager;
    }

    public final Object getHost() {
        AbstractC2876y<?> abstractC2876y = this.mHost;
        if (abstractC2876y == null) {
            return null;
        }
        return abstractC2876y.i();
    }

    public final int getId() {
        return this.mFragmentId;
    }

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater(null) : layoutInflater;
    }

    @Override // androidx.lifecycle.C
    public AbstractC2922u getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Deprecated
    public androidx.loader.app.a getLoaderManager() {
        return androidx.loader.app.a.a(this);
    }

    public int getNextTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f31121f;
    }

    public final ComponentCallbacksC2867o getParentFragment() {
        return this.mParentFragment;
    }

    public final G getParentFragmentManager() {
        G g10 = this.mFragmentManager;
        if (g10 != null) {
            return g10;
        }
        throw new IllegalStateException(A.b.d("Fragment ", this, " not associated with a fragment manager."));
    }

    public boolean getPopDirection() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return false;
        }
        return kVar.f31116a;
    }

    public int getPopEnterAnim() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f31119d;
    }

    public int getPopExitAnim() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f31120e;
    }

    public float getPostOnViewCreatedAlpha() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 1.0f;
        }
        return kVar.f31133s;
    }

    public Object getReenterTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        Object obj = kVar.l;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    @Deprecated
    public final boolean getRetainInstance() {
        W2.b.C0258b c0258b = W2.b.f24733a;
        W2.b.b(new W2.d(this, "Attempting to get retain instance for fragment " + this));
        W2.b.a(this).getClass();
        return this.mRetainInstance;
    }

    public Object getReturnTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        Object obj = kVar.f31125j;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // p218k5.e
    public final p218k5.c getSavedStateRegistry() {
        return this.mSavedStateRegistryController.f61877b;
    }

    public Object getSharedElementEnterTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f31127m;
    }

    public Object getSharedElementReturnTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        Object obj = kVar.f31128n;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    public ArrayList<String> getSharedElementSourceNames() {
        ArrayList<String> arrayList;
        k kVar = this.mAnimationInfo;
        return (kVar == null || (arrayList = kVar.f31122g) == null) ? new ArrayList<>() : arrayList;
    }

    public ArrayList<String> getSharedElementTargetNames() {
        ArrayList<String> arrayList;
        k kVar = this.mAnimationInfo;
        return (kVar == null || (arrayList = kVar.f31123h) == null) ? new ArrayList<>() : arrayList;
    }

    public final String getString(int i10) {
        return getResources().getString(i10);
    }

    public final String getTag() {
        return this.mTag;
    }

    @Deprecated
    public final ComponentCallbacksC2867o getTargetFragment() {
        return getTargetFragment(true);
    }

    @Deprecated
    public final int getTargetRequestCode() {
        W2.b.C0258b c0258b = W2.b.f24733a;
        W2.b.b(new W2.e(this, "Attempting to get target request code from fragment " + this));
        W2.b.a(this).getClass();
        return this.mTargetRequestCode;
    }

    public final CharSequence getText(int i10) {
        return getResources().getText(i10);
    }

    @Deprecated
    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public View getView() {
        return this.mView;
    }

    public androidx.lifecycle.C getViewLifecycleOwner() {
        Z z10 = this.mViewLifecycleOwner;
        if (z10 != null) {
            return z10;
        }
        throw new IllegalStateException(A.b.d("Can't access the Fragment View's LifecycleOwner for ", this, " when getView() is null i.e., before onCreateView() or after onDestroyView()"));
    }

    public androidx.lifecycle.H<androidx.lifecycle.C> getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // androidx.lifecycle.g0
    public androidx.lifecycle.f0 getViewModelStore() {
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (getMinimumMaxLifecycleState() == AbstractC2922u.b.INITIALIZED.ordinal()) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap<String, androidx.lifecycle.f0> map = this.mFragmentManager.f30879N.f30941c;
        androidx.lifecycle.f0 f0Var = map.get(this.mWho);
        if (f0Var != null) {
            return f0Var;
        }
        androidx.lifecycle.f0 f0Var2 = new androidx.lifecycle.f0();
        map.put(this.mWho, f0Var2);
        return f0Var2;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void initState() {
        initLifecycle();
        this.mPreviousWho = this.mWho;
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new H();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isHidden() {
        if (this.mHidden) {
            return true;
        }
        G g10 = this.mFragmentManager;
        if (g10 != null) {
            ComponentCallbacksC2867o componentCallbacksC2867o = this.mParentFragment;
            g10.getClass();
            if (componentCallbacksC2867o == null ? false : componentCallbacksC2867o.isHidden()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isMenuVisible() {
        if (!this.mMenuVisible) {
            return false;
        }
        if (this.mFragmentManager != null) {
            ComponentCallbacksC2867o componentCallbacksC2867o = this.mParentFragment;
            if (!(componentCallbacksC2867o == null ? true : componentCallbacksC2867o.isMenuVisible())) {
                return false;
            }
        }
        return true;
    }

    public boolean isPostponed() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return false;
        }
        return kVar.f31135u;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isResumed() {
        return this.mState >= 7;
    }

    public final boolean isStateSaved() {
        G g10 = this.mFragmentManager;
        if (g10 == null) {
            return false;
        }
        return g10.Q();
    }

    public final boolean isVisible() {
        View view;
        return (!isAdded() || isHidden() || (view = this.mView) == null || view.getWindowToken() == null || this.mView.getVisibility() != 0) ? false : true;
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.S();
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (G.M(2)) {
            toString();
            Objects.toString(intent);
        }
    }

    public void onAttach(Context context) {
        this.mCalled = true;
        AbstractC2876y<?> abstractC2876y = this.mHost;
        ActivityC2871t activityC2871t = abstractC2876y == null ? null : abstractC2876y.f31159a;
        if (activityC2871t != null) {
            this.mCalled = false;
            onAttach((Activity) activityC2871t);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mCalled = true;
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState();
        G g10 = this.mChildFragmentManager;
        if (g10.f30900u >= 1) {
            return;
        }
        g10.f30872G = false;
        g10.f30873H = false;
        g10.f30879N.f30944f = false;
        g10.u(1);
    }

    public Animation onCreateAnimation(int i10, boolean z10, int i11) {
        return null;
    }

    public Animator onCreateAnimator(int i10, boolean z10, int i11) {
        return null;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = this.mContentLayoutId;
        if (i10 != 0) {
            return layoutInflater.inflate(i10, viewGroup, false);
        }
        return null;
    }

    public void onDestroy() {
        this.mCalled = true;
    }

    public void onDestroyView() {
        this.mCalled = true;
    }

    public void onDetach() {
        this.mCalled = true;
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        AbstractC2876y<?> abstractC2876y = this.mHost;
        ActivityC2871t activityC2871t = abstractC2876y == null ? null : abstractC2876y.f31159a;
        if (activityC2871t != null) {
            this.mCalled = false;
            onInflate((Activity) activityC2871t, attributeSet, bundle);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCalled = true;
    }

    @Deprecated
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onResume() {
        this.mCalled = true;
    }

    public void onStart() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    public void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.S();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (!this.mCalled) {
            throw new f0(A.b.d("Fragment ", this, " did not call through to super.onActivityCreated()"));
        }
        restoreViewState();
        G g10 = this.mChildFragmentManager;
        g10.f30872G = false;
        g10.f30873H = false;
        g10.f30879N.f30944f = false;
        g10.u(4);
    }

    public void performAttach() {
        Iterator<m> it = this.mOnPreAttachedListeners.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.c(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach((Context) this.mHost.f31160b);
        if (!this.mCalled) {
            throw new f0(A.b.d("Fragment ", this, " did not call through to super.onAttach()"));
        }
        G g10 = this.mFragmentManager;
        Iterator<K> it2 = g10.f30894o.iterator();
        while (it2.hasNext()) {
            it2.next().b(g10, this);
        }
        G g11 = this.mChildFragmentManager;
        g11.f30872G = false;
        g11.f30873H = false;
        g11.f30879N.f30944f = false;
        g11.u(0);
    }

    public void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public boolean performContextItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.j(menuItem);
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.S();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.a(new g());
        onCreate(bundle);
        this.mIsCreated = true;
        if (!this.mCalled) {
            throw new f0(A.b.d("Fragment ", this, " did not call through to super.onCreate()"));
        }
        this.mLifecycleRegistry.g(AbstractC2922u.a.ON_CREATE);
    }

    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z10 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z10 = true;
        }
        return this.mChildFragmentManager.k(menu, menuInflater) | z10;
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.S();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new Z(this, getViewModelStore(), new RunnableC2866n(this, 0));
        View viewOnCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = viewOnCreateView;
        if (viewOnCreateView == null) {
            if (this.mViewLifecycleOwner.f31025e != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.mViewLifecycleOwner = null;
            return;
        }
        this.mViewLifecycleOwner.b();
        if (G.M(3)) {
            Objects.toString(this.mView);
            toString();
        }
        Jc.a.e(this.mView, this.mViewLifecycleOwner);
        D1.v.k(this.mView, this.mViewLifecycleOwner);
        W.K.h(this.mView, this.mViewLifecycleOwner);
        this.mViewLifecycleOwnerLiveData.setValue(this.mViewLifecycleOwner);
    }

    public void performDestroy() {
        this.mChildFragmentManager.l();
        this.mLifecycleRegistry.g(AbstractC2922u.a.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (!this.mCalled) {
            throw new f0(A.b.d("Fragment ", this, " did not call through to super.onDestroy()"));
        }
    }

    public void performDestroyView() {
        this.mChildFragmentManager.u(1);
        if (this.mView != null) {
            Z z10 = this.mViewLifecycleOwner;
            z10.b();
            if (z10.f31025e.f31431d.a(AbstractC2922u.b.CREATED)) {
                this.mViewLifecycleOwner.a(AbstractC2922u.a.ON_DESTROY);
            }
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (!this.mCalled) {
            throw new f0(A.b.d("Fragment ", this, " did not call through to super.onDestroyView()"));
        }
        F.c0<LoaderManagerImpl.LoaderInfo> c0Var = androidx.loader.app.a.a(this).f31601b.f31603a;
        int iH = c0Var.h();
        for (int i10 = 0; i10 < iH; i10++) {
            c0Var.i(i10).markForRedelivery();
        }
        this.mPerformedCreateView = false;
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (!this.mCalled) {
            throw new f0(A.b.d("Fragment ", this, " did not call through to super.onDetach()"));
        }
        G g10 = this.mChildFragmentManager;
        if (g10.f30874I) {
            return;
        }
        g10.l();
        this.mChildFragmentManager = new H();
    }

    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = layoutInflaterOnGetLayoutInflater;
        return layoutInflaterOnGetLayoutInflater;
    }

    public void performLowMemory() {
        onLowMemory();
    }

    public void performMultiWindowModeChanged(boolean z10) {
        onMultiWindowModeChanged(z10);
    }

    public boolean performOptionsItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.p(menuItem);
    }

    public void performOptionsMenuClosed(Menu menu) {
        if (this.mHidden) {
            return;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onOptionsMenuClosed(menu);
        }
        this.mChildFragmentManager.q(menu);
    }

    public void performPause() {
        this.mChildFragmentManager.u(5);
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(AbstractC2922u.a.ON_PAUSE);
        }
        this.mLifecycleRegistry.g(AbstractC2922u.a.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (!this.mCalled) {
            throw new f0(A.b.d("Fragment ", this, " did not call through to super.onPause()"));
        }
    }

    public void performPictureInPictureModeChanged(boolean z10) {
        onPictureInPictureModeChanged(z10);
    }

    public boolean performPrepareOptionsMenu(Menu menu) {
        boolean z10 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z10 = true;
        }
        return this.mChildFragmentManager.t(menu) | z10;
    }

    public void performPrimaryNavigationFragmentChanged() {
        this.mFragmentManager.getClass();
        boolean zP = G.P(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != zP) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(zP);
            onPrimaryNavigationFragmentChanged(zP);
            G g10 = this.mChildFragmentManager;
            g10.m0();
            g10.r(g10.f30903y);
        }
    }

    public void performResume() {
        this.mChildFragmentManager.S();
        this.mChildFragmentManager.y(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            throw new f0(A.b.d("Fragment ", this, " did not call through to super.onResume()"));
        }
        androidx.lifecycle.D d10 = this.mLifecycleRegistry;
        AbstractC2922u.a aVar = AbstractC2922u.a.ON_RESUME;
        d10.g(aVar);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f31025e.g(aVar);
        }
        G g10 = this.mChildFragmentManager;
        g10.f30872G = false;
        g10.f30873H = false;
        g10.f30879N.f30944f = false;
        g10.u(7);
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
    }

    public void performStart() {
        this.mChildFragmentManager.S();
        this.mChildFragmentManager.y(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            throw new f0(A.b.d("Fragment ", this, " did not call through to super.onStart()"));
        }
        androidx.lifecycle.D d10 = this.mLifecycleRegistry;
        AbstractC2922u.a aVar = AbstractC2922u.a.ON_START;
        d10.g(aVar);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f31025e.g(aVar);
        }
        G g10 = this.mChildFragmentManager;
        g10.f30872G = false;
        g10.f30873H = false;
        g10.f30879N.f30944f = false;
        g10.u(5);
    }

    public void performStop() {
        G g10 = this.mChildFragmentManager;
        g10.f30873H = true;
        g10.f30879N.f30944f = true;
        g10.u(4);
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(AbstractC2922u.a.ON_STOP);
        }
        this.mLifecycleRegistry.g(AbstractC2922u.a.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (!this.mCalled) {
            throw new f0(A.b.d("Fragment ", this, " did not call through to super.onStop()"));
        }
    }

    public void performViewCreated() {
        Bundle bundle = this.mSavedFragmentState;
        onViewCreated(this.mView, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.mChildFragmentManager.u(2);
    }

    public void postponeEnterTransition() {
        ensureAnimationInfo().f31135u = true;
    }

    public final <I, O> p152h.c<I> registerForActivityResult(p171i.a<I, O> aVar, p152h.b<O> bVar) {
        return prepareCallInternal(aVar, new h(), bVar);
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    @Deprecated
    public final void requestPermissions(String[] strArr, int i10) {
        if (this.mHost == null) {
            throw new IllegalStateException(A.b.d("Fragment ", this, " not attached to Activity"));
        }
        G parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f30869D == null) {
            parentFragmentManager.f30901v.getClass();
            return;
        }
        parentFragmentManager.f30870E.addLast(new G.n(this.mWho, i10));
        parentFragmentManager.f30869D.a(strArr, null);
    }

    public final ActivityC2871t requireActivity() {
        ActivityC2871t activity = getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException(A.b.d("Fragment ", this, " not attached to an activity."));
    }

    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        throw new IllegalStateException(A.b.d("Fragment ", this, " does not have any arguments."));
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException(A.b.d("Fragment ", this, " not attached to a context."));
    }

    @Deprecated
    public final G requireFragmentManager() {
        return getParentFragmentManager();
    }

    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        throw new IllegalStateException(A.b.d("Fragment ", this, " not attached to a host."));
    }

    public final ComponentCallbacksC2867o requireParentFragment() {
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        if (getContext() == null) {
            throw new IllegalStateException(A.b.d("Fragment ", this, " is not attached to any Fragment or host"));
        }
        throw new IllegalStateException("Fragment " + this + " is not a child Fragment, it is directly attached to " + getContext());
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(A.b.d("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public void restoreChildFragmentState() {
        Bundle bundle;
        Bundle bundle2 = this.mSavedFragmentState;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.mChildFragmentManager.b0(bundle);
        G g10 = this.mChildFragmentManager;
        g10.f30872G = false;
        g10.f30873H = false;
        g10.f30879N.f30944f = false;
        g10.u(1);
    }

    public final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (!this.mCalled) {
            throw new f0(A.b.d("Fragment ", this, " did not call through to super.onViewStateRestored()"));
        }
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(AbstractC2922u.a.ON_CREATE);
        }
    }

    public void setAllowEnterTransitionOverlap(boolean z10) {
        ensureAnimationInfo().f31130p = Boolean.valueOf(z10);
    }

    public void setAllowReturnTransitionOverlap(boolean z10) {
        ensureAnimationInfo().f31129o = Boolean.valueOf(z10);
    }

    public void setAnimations(int i10, int i11, int i12, int i13) {
        if (this.mAnimationInfo == null && i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            return;
        }
        ensureAnimationInfo().f31117b = i10;
        ensureAnimationInfo().f31118c = i11;
        ensureAnimationInfo().f31119d = i12;
        ensureAnimationInfo().f31120e = i13;
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager != null && isStateSaved()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.mArguments = bundle;
    }

    public void setEnterSharedElementCallback(p215k2.w wVar) {
        ensureAnimationInfo().f31131q = wVar;
    }

    public void setEnterTransition(Object obj) {
        ensureAnimationInfo().f31124i = obj;
    }

    public void setExitSharedElementCallback(p215k2.w wVar) {
        ensureAnimationInfo().f31132r = wVar;
    }

    public void setExitTransition(Object obj) {
        ensureAnimationInfo().f31126k = obj;
    }

    public void setFocusedView(View view) {
        ensureAnimationInfo().f31134t = view;
    }

    @Deprecated
    public void setHasOptionsMenu(boolean z10) {
        if (this.mHasMenu != z10) {
            this.mHasMenu = z10;
            if (!isAdded() || isHidden()) {
                return;
            }
            this.mHost.l();
        }
    }

    public void setInitialSavedState(n nVar) {
        Bundle bundle;
        if (this.mFragmentManager != null) {
            throw new IllegalStateException("Fragment already added");
        }
        if (nVar == null || (bundle = nVar.f31136a) == null) {
            bundle = null;
        }
        this.mSavedFragmentState = bundle;
    }

    public void setMenuVisibility(boolean z10) {
        if (this.mMenuVisible != z10) {
            this.mMenuVisible = z10;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                this.mHost.l();
            }
        }
    }

    public void setNextTransition(int i10) {
        if (this.mAnimationInfo == null && i10 == 0) {
            return;
        }
        ensureAnimationInfo();
        this.mAnimationInfo.f31121f = i10;
    }

    public void setPopDirection(boolean z10) {
        if (this.mAnimationInfo == null) {
            return;
        }
        ensureAnimationInfo().f31116a = z10;
    }

    public void setPostOnViewCreatedAlpha(float f10) {
        ensureAnimationInfo().f31133s = f10;
    }

    public void setReenterTransition(Object obj) {
        ensureAnimationInfo().l = obj;
    }

    @Deprecated
    public void setRetainInstance(boolean z10) {
        W2.b.C0258b c0258b = W2.b.f24733a;
        W2.b.b(new W2.h(this, "Attempting to set retain instance for fragment " + this));
        W2.b.a(this).getClass();
        this.mRetainInstance = z10;
        G g10 = this.mFragmentManager;
        if (g10 == null) {
            this.mRetainInstanceChangedWhileDetached = true;
        } else if (z10) {
            g10.f30879N.a(this);
        } else {
            g10.f30879N.c(this);
        }
    }

    public void setReturnTransition(Object obj) {
        ensureAnimationInfo().f31125j = obj;
    }

    public void setSharedElementEnterTransition(Object obj) {
        ensureAnimationInfo().f31127m = obj;
    }

    public void setSharedElementNames(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        ensureAnimationInfo();
        k kVar = this.mAnimationInfo;
        kVar.f31122g = arrayList;
        kVar.f31123h = arrayList2;
    }

    public void setSharedElementReturnTransition(Object obj) {
        ensureAnimationInfo().f31128n = obj;
    }

    @Deprecated
    public void setTargetFragment(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        if (componentCallbacksC2867o != null) {
            W2.b.C0258b c0258b = W2.b.f24733a;
            W2.b.b(new W2.i(this, "Attempting to set target fragment " + componentCallbacksC2867o + " with request code " + i10 + " for fragment " + this));
            W2.b.a(this).getClass();
        }
        G g10 = this.mFragmentManager;
        G g11 = componentCallbacksC2867o != null ? componentCallbacksC2867o.mFragmentManager : null;
        if (g10 != null && g11 != null && g10 != g11) {
            throw new IllegalArgumentException(A.b.d("Fragment ", componentCallbacksC2867o, " must share the same FragmentManager to be set as a target fragment"));
        }
        for (ComponentCallbacksC2867o targetFragment = componentCallbacksC2867o; targetFragment != null; targetFragment = targetFragment.getTargetFragment(false)) {
            if (targetFragment.equals(this)) {
                throw new IllegalArgumentException("Setting " + componentCallbacksC2867o + " as the target of " + this + " would create a target cycle");
            }
        }
        if (componentCallbacksC2867o == null) {
            this.mTargetWho = null;
            this.mTarget = null;
        } else if (this.mFragmentManager == null || componentCallbacksC2867o.mFragmentManager == null) {
            this.mTargetWho = null;
            this.mTarget = componentCallbacksC2867o;
        } else {
            this.mTargetWho = componentCallbacksC2867o.mWho;
            this.mTarget = null;
        }
        this.mTargetRequestCode = i10;
    }

    @Deprecated
    public void setUserVisibleHint(boolean z10) {
        W2.b.C0258b c0258b = W2.b.f24733a;
        W2.b.b(new W2.j(this, "Attempting to set user visible hint to " + z10 + " for fragment " + this));
        W2.b.a(this).getClass();
        boolean z11 = false;
        if (!this.mUserVisibleHint && z10 && this.mState < 5 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            G g10 = this.mFragmentManager;
            O oG = g10.g(this);
            ComponentCallbacksC2867o componentCallbacksC2867o = oG.f30964c;
            if (componentCallbacksC2867o.mDeferStart) {
                if (g10.f30882b) {
                    g10.f30875J = true;
                } else {
                    componentCallbacksC2867o.mDeferStart = false;
                    oG.i();
                }
            }
        }
        this.mUserVisibleHint = z10;
        if (this.mState < 5 && !z10) {
            z11 = true;
        }
        this.mDeferStart = z11;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z10);
        }
    }

    public boolean shouldShowRequestPermissionRationale(String str) {
        AbstractC2876y<?> abstractC2876y = this.mHost;
        if (abstractC2876y != null) {
            return abstractC2876y.k(str);
        }
        return false;
    }

    public void startActivity(Intent intent) {
        startActivity(intent, null);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i10) {
        startActivityForResult(intent, i10, null);
    }

    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        if (this.mHost == null) {
            throw new IllegalStateException(A.b.d("Fragment ", this, " not attached to Activity"));
        }
        if (G.M(2)) {
            toString();
            Objects.toString(intentSender);
            Objects.toString(intent);
            Objects.toString(bundle);
        }
        G parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f30868C == null) {
            AbstractC2876y<?> abstractC2876y = parentFragmentManager.f30901v;
            if (i10 == -1) {
                abstractC2876y.f31159a.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
                return;
            } else {
                abstractC2876y.getClass();
                throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (G.M(2)) {
                bundle.toString();
                intent.toString();
                Objects.toString(this);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        kotlin.jvm.internal.l.g(intentSender, "intentSender");
        p152h.j jVar = new p152h.j(intentSender, intent, i11, i12);
        parentFragmentManager.f30870E.addLast(new G.n(this.mWho, i10));
        if (G.M(2)) {
            toString();
        }
        parentFragmentManager.f30868C.a(jVar, null);
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo == null || !ensureAnimationInfo().f31135u) {
            return;
        }
        if (this.mHost == null) {
            ensureAnimationInfo().f31135u = false;
        } else if (Looper.myLooper() != this.mHost.f31161c.getLooper()) {
            this.mHost.f31161c.postAtFrontOfQueue(new d());
        } else {
            callStartTransitionListener(true);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} (");
        sb2.append(this.mWho);
        if (this.mFragmentId != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb2.append(" tag=");
            sb2.append(this.mTag);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public void unregisterForContextMenu(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$n */
    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage, ParcelClassLoader"})
    public static class n implements Parcelable {
        public static final Parcelable.Creator<n> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bundle f31136a;

        /* JADX INFO: renamed from: androidx.fragment.app.o$n$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<n> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new n(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new n[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final n createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new n(parcel, classLoader);
            }
        }

        public n(Bundle bundle) {
            this.f31136a = bundle;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeBundle(this.f31136a);
        }

        public n(Parcel parcel, ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.f31136a = bundle;
            if (classLoader == null || bundle == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }
    }

    private ComponentCallbacksC2867o getTargetFragment(boolean z10) {
        String str;
        if (z10) {
            W2.b.C0258b c0258b = W2.b.f24733a;
            W2.b.b(new W2.f(this, "Attempting to get target fragment from fragment " + this));
            W2.b.a(this).getClass();
        }
        ComponentCallbacksC2867o componentCallbacksC2867o = this.mTarget;
        if (componentCallbacksC2867o != null) {
            return componentCallbacksC2867o;
        }
        G g10 = this.mFragmentManager;
        if (g10 == null || (str = this.mTargetWho) == null) {
            return null;
        }
        return g10.f30883c.b(str);
    }

    @Deprecated
    public static ComponentCallbacksC2867o instantiate(Context context, String str, Bundle bundle) {
        try {
            ComponentCallbacksC2867o componentCallbacksC2867oNewInstance = C2875x.c(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bundle == null) {
                return componentCallbacksC2867oNewInstance;
            }
            bundle.setClassLoader(componentCallbacksC2867oNewInstance.getClass().getClassLoader());
            componentCallbacksC2867oNewInstance.setArguments(bundle);
            return componentCallbacksC2867oNewInstance;
        } catch (IllegalAccessException e10) {
            throw new l(F9.j.c("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e10);
        } catch (InstantiationException e11) {
            throw new l(F9.j.c("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e11);
        } catch (NoSuchMethodException e12) {
            throw new l(F9.j.c("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e12);
        } catch (InvocationTargetException e13) {
            throw new l(F9.j.c("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e13);
        }
    }

    public final String getString(int i10, Object... objArr) {
        return getResources().getString(i10, objArr);
    }

    public final void postponeEnterTransition(long j10, TimeUnit timeUnit) {
        ensureAnimationInfo().f31135u = true;
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
        }
        G g10 = this.mFragmentManager;
        if (g10 != null) {
            this.mPostponedHandler = g10.f30901v.f31161c;
        } else {
            this.mPostponedHandler = new Handler(Looper.getMainLooper());
        }
        this.mPostponedHandler.removeCallbacks(this.mPostponedDurationRunnable);
        this.mPostponedHandler.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j10));
    }

    public final <I, O> p152h.c<I> registerForActivityResult(p171i.a<I, O> aVar, p152h.e eVar, p152h.b<O> bVar) {
        return prepareCallInternal(aVar, new i(eVar), bVar);
    }

    public void startActivity(Intent intent, Bundle bundle) {
        AbstractC2876y<?> abstractC2876y = this.mHost;
        if (abstractC2876y == null) {
            throw new IllegalStateException(A.b.d("Fragment ", this, " not attached to Activity"));
        }
        abstractC2876y.f31160b.startActivity(intent, bundle);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i10, Bundle bundle) {
        if (this.mHost == null) {
            throw new IllegalStateException(A.b.d("Fragment ", this, " not attached to Activity"));
        }
        G parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f30867B != null) {
            parentFragmentManager.f30870E.addLast(new G.n(this.mWho, i10));
            if (bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            parentFragmentManager.f30867B.a(intent, null);
            return;
        }
        AbstractC2876y<?> abstractC2876y = parentFragmentManager.f30901v;
        if (i10 == -1) {
            abstractC2876y.f31160b.startActivity(intent, bundle);
        } else {
            abstractC2876y.getClass();
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        AbstractC2876y<?> abstractC2876y = this.mHost;
        if (abstractC2876y != null) {
            LayoutInflater layoutInflaterJ = abstractC2876y.j();
            layoutInflaterJ.setFactory2(this.mChildFragmentManager.f30886f);
            return layoutInflaterJ;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @Deprecated
    public void onAttach(Activity activity) {
        this.mCalled = true;
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }

    public ComponentCallbacksC2867o(int i10) {
        this();
        this.mContentLayoutId = i10;
    }

    private void restoreViewState() {
        if (G.M(3)) {
            toString();
        }
        if (this.mView != null) {
            Bundle bundle = this.mSavedFragmentState;
            restoreViewState(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        }
        this.mSavedFragmentState = null;
    }

    @Deprecated
    public void onDestroyOptionsMenu() {
    }

    @Deprecated
    public void onAttachFragment(ComponentCallbacksC2867o componentCallbacksC2867o) {
    }

    public void onHiddenChanged(boolean z10) {
    }

    public void onMultiWindowModeChanged(boolean z10) {
    }

    @Deprecated
    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPictureInPictureModeChanged(boolean z10) {
    }

    @Deprecated
    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z10) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    @Deprecated
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    @Deprecated
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
    }
}
