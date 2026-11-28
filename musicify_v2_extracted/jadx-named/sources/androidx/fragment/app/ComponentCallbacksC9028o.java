package androidx.fragment.app;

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
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9134D;
import androidx.lifecycle.C9150U;
import androidx.lifecycle.C9152W;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.lifecycle.MutableLiveData;
import androidx.loader.app.AbstractC9194a;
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
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p000A.C0002c;
import p067D1.C0767v;
import p108F.C1204c0;
import p118F9.C1364j;
import p170I.C2162x0;
import p204Jc.C2859a;
import p457W.C7296K;
import p460W2.C7386b;
import p460W2.C7388d;
import p460W2.C7389e;
import p460W2.C7390f;
import p460W2.C7392h;
import p460W2.C7393i;
import p460W2.C7394j;
import p661h.AbstractC18834c;
import p661h.AbstractC18836e;
import p661h.C18841j;
import p661h.InterfaceC18833b;
import p661h.InterfaceC18840i;
import p681i.AbstractC19021a;
import p725k2.AbstractC19663w;
import p725k2.C19644d;
import p728k5.C19677c;
import p728k5.C19678d;
import p728k5.InterfaceC19679e;
import p761m5.C20577b;
import p865s3.AbstractC23015a;
import p865s3.C23018d;
import p872t.InterfaceC23243a;

/* JADX INFO: renamed from: androidx.fragment.app.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ComponentCallbacksC9028o implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC9131C, InterfaceC9169g0, InterfaceC9183q, InterfaceC19679e {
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
    AbstractC8989G mChildFragmentManager;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    C9165e0.c mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    AbstractC8989G mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    AbstractC9038y<?> mHost;
    boolean mInLayout;
    boolean mIsCreated;
    private Boolean mIsPrimaryNavigationFragment;
    LayoutInflater mLayoutInflater;
    C9134D mLifecycleRegistry;
    AbstractC9187u.b mMaxState;
    boolean mMenuVisible;
    private final AtomicInteger mNextLocalRequestCode;
    private final ArrayList<m> mOnPreAttachedListeners;
    ComponentCallbacksC9028o mParentFragment;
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
    C19678d mSavedStateRegistryController;
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    int mState;
    String mTag;
    ComponentCallbacksC9028o mTarget;
    int mTargetRequestCode;
    String mTargetWho;
    boolean mUserVisibleHint;
    View mView;
    C9007Z mViewLifecycleOwner;
    MutableLiveData<InterfaceC9131C> mViewLifecycleOwnerLiveData;
    String mWho;

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: renamed from: androidx.fragment.app.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a<I> extends AbstractC18834c<I> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AtomicReference f31564a;

        public a(AtomicReference atomicReference) {
            this.f31564a = atomicReference;
        }

        @Override // p661h.AbstractC18834c
        /* JADX INFO: renamed from: a */
        public final void mo12333a(Object obj, C19644d.a aVar) {
            AbstractC18834c abstractC18834c = (AbstractC18834c) this.f31564a.get();
            if (abstractC18834c == null) {
                throw new IllegalStateException("Operation cannot be started before fragment is in created state");
            }
            abstractC18834c.mo12333a(obj, aVar);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ComponentCallbacksC9028o.this.startPostponedEnterTransition();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends m {
        public c() {
        }

        @Override // androidx.fragment.app.ComponentCallbacksC9028o.m
        /* JADX INFO: renamed from: a */
        public final void mo12334a() {
            ComponentCallbacksC9028o componentCallbacksC9028o = ComponentCallbacksC9028o.this;
            componentCallbacksC9028o.mSavedStateRegistryController.f63480a.m27123a();
            C9150U.m12798b(componentCallbacksC9028o);
            Bundle bundle = componentCallbacksC9028o.mSavedFragmentState;
            componentCallbacksC9028o.mSavedStateRegistryController.m26262a(bundle != null ? bundle.getBundle("registryState") : null);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ComponentCallbacksC9028o.this.callStartTransitionListener(false);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC9015d0 f31568a;

        public e(AbstractC9015d0 abstractC9015d0) {
            this.f31568a = abstractC9015d0;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f31568a.m12312c();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f extends AbstractC9035v {
        public f() {
        }

        @Override // androidx.fragment.app.AbstractC9035v
        /* JADX INFO: renamed from: c */
        public final View mo12146c(int i10) {
            ComponentCallbacksC9028o componentCallbacksC9028o = ComponentCallbacksC9028o.this;
            View view = componentCallbacksC9028o.mView;
            if (view != null) {
                return view.findViewById(i10);
            }
            throw new IllegalStateException("Fragment " + componentCallbacksC9028o + " does not have a view");
        }

        @Override // androidx.fragment.app.AbstractC9035v
        /* JADX INFO: renamed from: f */
        public final boolean mo12147f() {
            return ComponentCallbacksC9028o.this.mView != null;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$g */
    /* JADX INFO: compiled from: MusicApp */
    public class g implements InterfaceC9129A {
        public g() {
        }

        @Override // androidx.lifecycle.InterfaceC9129A
        /* JADX INFO: renamed from: i */
        public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
            View view;
            if (aVar != AbstractC9187u.a.ON_STOP || (view = ComponentCallbacksC9028o.this.mView) == null) {
                return;
            }
            view.cancelPendingInputEvents();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$h */
    /* JADX INFO: compiled from: MusicApp */
    public class h implements InterfaceC23243a<Void, AbstractC18836e> {
        public h() {
        }

        @Override // p872t.InterfaceC23243a, p413Tf.InterfaceC6463e
        public final Object apply(Object obj) {
            ComponentCallbacksC9028o componentCallbacksC9028o = ComponentCallbacksC9028o.this;
            Object obj2 = componentCallbacksC9028o.mHost;
            return obj2 instanceof InterfaceC18840i ? ((InterfaceC18840i) obj2).mo12342e() : componentCallbacksC9028o.requireActivity().f58524j;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$i */
    /* JADX INFO: compiled from: MusicApp */
    public class i implements InterfaceC23243a<Void, AbstractC18836e> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC18836e f31572a;

        public i(AbstractC18836e abstractC18836e) {
            this.f31572a = abstractC18836e;
        }

        @Override // p872t.InterfaceC23243a, p413Tf.InterfaceC6463e
        public final Object apply(Object obj) {
            return this.f31572a;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$j */
    /* JADX INFO: compiled from: MusicApp */
    public class j extends m {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC23243a f31573a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AtomicReference f31574b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC19021a f31575c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC18833b f31576d;

        public j(InterfaceC23243a interfaceC23243a, AtomicReference atomicReference, AbstractC19021a abstractC19021a, InterfaceC18833b interfaceC18833b) {
            this.f31573a = interfaceC23243a;
            this.f31574b = atomicReference;
            this.f31575c = abstractC19021a;
            this.f31576d = interfaceC18833b;
        }

        @Override // androidx.fragment.app.ComponentCallbacksC9028o.m
        /* JADX INFO: renamed from: a */
        public final void mo12334a() {
            ComponentCallbacksC9028o componentCallbacksC9028o = ComponentCallbacksC9028o.this;
            this.f31574b.set(((AbstractC18836e) this.f31573a.apply(null)).m25082c(componentCallbacksC9028o.generateActivityResultKey(), componentCallbacksC9028o, this.f31575c, this.f31576d));
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$k */
    /* JADX INFO: compiled from: MusicApp */
    public static class k {

        /* JADX INFO: renamed from: a */
        public boolean f31578a;

        /* JADX INFO: renamed from: b */
        public int f31579b;

        /* JADX INFO: renamed from: c */
        public int f31580c;

        /* JADX INFO: renamed from: d */
        public int f31581d;

        /* JADX INFO: renamed from: e */
        public int f31582e;

        /* JADX INFO: renamed from: f */
        public int f31583f;

        /* JADX INFO: renamed from: g */
        public ArrayList<String> f31584g;

        /* JADX INFO: renamed from: h */
        public ArrayList<String> f31585h;

        /* JADX INFO: renamed from: i */
        public Object f31586i;

        /* JADX INFO: renamed from: j */
        public Object f31587j;

        /* JADX INFO: renamed from: k */
        public Object f31588k;

        /* JADX INFO: renamed from: l */
        public Object f31589l;

        /* JADX INFO: renamed from: m */
        public Object f31590m;

        /* JADX INFO: renamed from: n */
        public Object f31591n;

        /* JADX INFO: renamed from: o */
        public Boolean f31592o;

        /* JADX INFO: renamed from: p */
        public Boolean f31593p;

        /* JADX INFO: renamed from: q */
        public AbstractC19663w f31594q;

        /* JADX INFO: renamed from: r */
        public AbstractC19663w f31595r;

        /* JADX INFO: renamed from: s */
        public float f31596s;

        /* JADX INFO: renamed from: t */
        public View f31597t;

        /* JADX INFO: renamed from: u */
        public boolean f31598u;
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$l */
    /* JADX INFO: compiled from: MusicApp */
    public static class l extends RuntimeException {
    }

    /* JADX INFO: renamed from: androidx.fragment.app.o$m */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class m {
        /* JADX INFO: renamed from: a */
        public abstract void mo12334a();
    }

    public ComponentCallbacksC9028o() {
        this.mState = -1;
        this.mWho = UUID.randomUUID().toString();
        this.mTargetWho = null;
        this.mIsPrimaryNavigationFragment = null;
        this.mChildFragmentManager = new C8990H();
        this.mMenuVisible = true;
        this.mUserVisibleHint = true;
        this.mPostponedDurationRunnable = new b();
        this.mMaxState = AbstractC9187u.b.RESUMED;
        this.mViewLifecycleOwnerLiveData = new MutableLiveData<>();
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mOnPreAttachedListeners = new ArrayList<>();
        this.mSavedStateAttachListener = new c();
        initLifecycle();
    }

    private k ensureAnimationInfo() {
        if (this.mAnimationInfo == null) {
            k kVar = new k();
            kVar.f31586i = null;
            Object obj = USE_DEFAULT_TRANSITION;
            kVar.f31587j = obj;
            kVar.f31588k = null;
            kVar.f31589l = obj;
            kVar.f31590m = null;
            kVar.f31591n = obj;
            kVar.f31594q = null;
            kVar.f31595r = null;
            kVar.f31596s = 1.0f;
            kVar.f31597t = null;
            this.mAnimationInfo = kVar;
        }
        return this.mAnimationInfo;
    }

    private int getMinimumMaxLifecycleState() {
        AbstractC9187u.b bVar = this.mMaxState;
        return (bVar == AbstractC9187u.b.INITIALIZED || this.mParentFragment == null) ? bVar.ordinal() : Math.min(bVar.ordinal(), this.mParentFragment.getMinimumMaxLifecycleState());
    }

    private void initLifecycle() {
        this.mLifecycleRegistry = new C9134D(this);
        this.mSavedStateRegistryController = new C19678d(new C20577b(this, new C2162x0(this, 9)));
        this.mDefaultFactory = null;
        if (this.mOnPreAttachedListeners.contains(this.mSavedStateAttachListener)) {
            return;
        }
        registerOnPreAttachListener(this.mSavedStateAttachListener);
    }

    @Deprecated
    public static ComponentCallbacksC9028o instantiate(Context context, String str) {
        return instantiate(context, str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$performCreateView$0() {
        C9007Z c9007z = this.mViewLifecycleOwner;
        c9007z.f31487f.m26262a(this.mSavedViewRegistryState);
        this.mSavedViewRegistryState = null;
    }

    private <I, O> AbstractC18834c<I> prepareCallInternal(AbstractC19021a<I, O> abstractC19021a, InterfaceC23243a<Void, AbstractC18836e> interfaceC23243a, InterfaceC18833b<O> interfaceC18833b) {
        if (this.mState > 1) {
            throw new IllegalStateException(C0001b.m4d("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."));
        }
        AtomicReference atomicReference = new AtomicReference();
        registerOnPreAttachListener(new j(interfaceC23243a, atomicReference, abstractC19021a, interfaceC18833b));
        return new a(atomicReference);
    }

    private void registerOnPreAttachListener(m mVar) {
        if (this.mState >= 0) {
            mVar.mo12334a();
        } else {
            this.mOnPreAttachedListeners.add(mVar);
        }
    }

    /* JADX INFO: renamed from: J0 */
    public Activity m12332J0() {
        return getActivity();
    }

    public void callStartTransitionListener(boolean z10) {
        ViewGroup viewGroup;
        AbstractC8989G abstractC8989G;
        k kVar = this.mAnimationInfo;
        if (kVar != null) {
            kVar.f31598u = false;
        }
        if (this.mView == null || (viewGroup = this.mContainer) == null || (abstractC8989G = this.mFragmentManager) == null) {
            return;
        }
        AbstractC9015d0 abstractC9015d0M12309f = AbstractC9015d0.m12309f(viewGroup, abstractC8989G);
        abstractC9015d0M12309f.m12315g();
        if (z10) {
            this.mHost.f31624c.post(new e(abstractC9015d0M12309f));
        } else {
            abstractC9015d0M12309f.m12312c();
        }
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
            this.mPostponedHandler = null;
        }
    }

    public AbstractC9035v createFragmentContainer() {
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
        ComponentCallbacksC9028o targetFragment = getTargetFragment(false);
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
            AbstractC9194a.m12829a(this).m12828b(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + ":");
        this.mChildFragmentManager.m12210v(C0002c.m10d(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public ComponentCallbacksC9028o findFragmentByWho(String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.f31340c.m12259c(str);
    }

    public String generateActivityResultKey() {
        return "fragment_" + this.mWho + "_rq#" + this.mNextLocalRequestCode.getAndIncrement();
    }

    public final ActivityC9033t getActivity() {
        AbstractC9038y<?> abstractC9038y = this.mHost;
        if (abstractC9038y == null) {
            return null;
        }
        return abstractC9038y.f31622a;
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        k kVar = this.mAnimationInfo;
        if (kVar == null || (bool = kVar.f31593p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
        Boolean bool;
        k kVar = this.mAnimationInfo;
        if (kVar == null || (bool = kVar.f31592o) == null) {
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

    public final AbstractC8989G getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        throw new IllegalStateException(C0001b.m4d("Fragment ", this, " has not been attached yet."));
    }

    public Context getContext() {
        AbstractC9038y<?> abstractC9038y = this.mHost;
        if (abstractC9038y == null) {
            return null;
        }
        return abstractC9038y.f31623b;
    }

    @Override // androidx.lifecycle.InterfaceC9183q
    public AbstractC23015a getDefaultViewModelCreationExtras() {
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
        if (application == null && AbstractC8989G.m12151M(3)) {
            Objects.toString(requireContext().getApplicationContext());
        }
        C23018d c23018d = new C23018d(obj);
        LinkedHashMap linkedHashMap = c23018d.f76902a;
        if (application != null) {
            linkedHashMap.put(C9165e0.a.f32018d, application);
        }
        linkedHashMap.put(C9150U.f31965a, this);
        linkedHashMap.put(C9150U.f31966b, this);
        if (getArguments() != null) {
            linkedHashMap.put(C9150U.f31967c, getArguments());
        }
        return c23018d;
    }

    @Override // androidx.lifecycle.InterfaceC9183q
    public C9165e0.c getDefaultViewModelProviderFactory() {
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
            if (application == null && AbstractC8989G.m12151M(3)) {
                Objects.toString(requireContext().getApplicationContext());
            }
            this.mDefaultFactory = new C9152W(application, this, getArguments());
        }
        return this.mDefaultFactory;
    }

    public int getEnterAnim() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f31579b;
    }

    public Object getEnterTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f31586i;
    }

    public AbstractC19663w getEnterTransitionCallback() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f31594q;
    }

    public int getExitAnim() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f31580c;
    }

    public Object getExitTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f31588k;
    }

    public AbstractC19663w getExitTransitionCallback() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f31595r;
    }

    public View getFocusedView() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f31597t;
    }

    @Deprecated
    public final AbstractC8989G getFragmentManager() {
        return this.mFragmentManager;
    }

    public final Object getHost() {
        AbstractC9038y<?> abstractC9038y = this.mHost;
        if (abstractC9038y == null) {
            return null;
        }
        return abstractC9038y.mo12345i();
    }

    public final int getId() {
        return this.mFragmentId;
    }

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater(null) : layoutInflater;
    }

    @Override // androidx.lifecycle.InterfaceC9131C
    public AbstractC9187u getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Deprecated
    public AbstractC9194a getLoaderManager() {
        return AbstractC9194a.m12829a(this);
    }

    public int getNextTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f31583f;
    }

    public final ComponentCallbacksC9028o getParentFragment() {
        return this.mParentFragment;
    }

    public final AbstractC8989G getParentFragmentManager() {
        AbstractC8989G abstractC8989G = this.mFragmentManager;
        if (abstractC8989G != null) {
            return abstractC8989G;
        }
        throw new IllegalStateException(C0001b.m4d("Fragment ", this, " not associated with a fragment manager."));
    }

    public boolean getPopDirection() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return false;
        }
        return kVar.f31578a;
    }

    public int getPopEnterAnim() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f31581d;
    }

    public int getPopExitAnim() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 0;
        }
        return kVar.f31582e;
    }

    public float getPostOnViewCreatedAlpha() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return 1.0f;
        }
        return kVar.f31596s;
    }

    public Object getReenterTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        Object obj = kVar.f31589l;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    @Deprecated
    public final boolean getRetainInstance() {
        C7386b.b bVar = C7386b.f25058a;
        C7386b.m9834b(new C7388d(this, "Attempting to get retain instance for fragment " + this));
        C7386b.m9833a(this).getClass();
        return this.mRetainInstance;
    }

    public Object getReturnTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        Object obj = kVar.f31587j;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // p728k5.InterfaceC19679e
    public final C19677c getSavedStateRegistry() {
        return this.mSavedStateRegistryController.f63481b;
    }

    public Object getSharedElementEnterTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        return kVar.f31590m;
    }

    public Object getSharedElementReturnTransition() {
        k kVar = this.mAnimationInfo;
        if (kVar == null) {
            return null;
        }
        Object obj = kVar.f31591n;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    public ArrayList<String> getSharedElementSourceNames() {
        ArrayList<String> arrayList;
        k kVar = this.mAnimationInfo;
        return (kVar == null || (arrayList = kVar.f31584g) == null) ? new ArrayList<>() : arrayList;
    }

    public ArrayList<String> getSharedElementTargetNames() {
        ArrayList<String> arrayList;
        k kVar = this.mAnimationInfo;
        return (kVar == null || (arrayList = kVar.f31585h) == null) ? new ArrayList<>() : arrayList;
    }

    public final String getString(int i10) {
        return getResources().getString(i10);
    }

    public final String getTag() {
        return this.mTag;
    }

    @Deprecated
    public final ComponentCallbacksC9028o getTargetFragment() {
        return getTargetFragment(true);
    }

    @Deprecated
    public final int getTargetRequestCode() {
        C7386b.b bVar = C7386b.f25058a;
        C7386b.m9834b(new C7389e(this, "Attempting to get target request code from fragment " + this));
        C7386b.m9833a(this).getClass();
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

    public InterfaceC9131C getViewLifecycleOwner() {
        C9007Z c9007z = this.mViewLifecycleOwner;
        if (c9007z != null) {
            return c9007z;
        }
        throw new IllegalStateException(C0001b.m4d("Can't access the Fragment View's LifecycleOwner for ", this, " when getView() is null i.e., before onCreateView() or after onDestroyView()"));
    }

    public AbstractC9138H<InterfaceC9131C> getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // androidx.lifecycle.InterfaceC9169g0
    public C9167f0 getViewModelStore() {
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (getMinimumMaxLifecycleState() == AbstractC9187u.b.INITIALIZED.ordinal()) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap<String, C9167f0> map = this.mFragmentManager.f31336N.f31400c;
        C9167f0 c9167f0 = map.get(this.mWho);
        if (c9167f0 != null) {
            return c9167f0;
        }
        C9167f0 c9167f1 = new C9167f0();
        map.put(this.mWho, c9167f1);
        return c9167f1;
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
        this.mChildFragmentManager = new C8990H();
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
        AbstractC8989G abstractC8989G = this.mFragmentManager;
        if (abstractC8989G != null) {
            ComponentCallbacksC9028o componentCallbacksC9028o = this.mParentFragment;
            abstractC8989G.getClass();
            if (componentCallbacksC9028o == null ? false : componentCallbacksC9028o.isHidden()) {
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
            ComponentCallbacksC9028o componentCallbacksC9028o = this.mParentFragment;
            if (!(componentCallbacksC9028o == null ? true : componentCallbacksC9028o.isMenuVisible())) {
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
        return kVar.f31598u;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isResumed() {
        return this.mState >= 7;
    }

    public final boolean isStateSaved() {
        AbstractC8989G abstractC8989G = this.mFragmentManager;
        if (abstractC8989G == null) {
            return false;
        }
        return abstractC8989G.m12166Q();
    }

    public final boolean isVisible() {
        View view;
        return (!isAdded() || isHidden() || (view = this.mView) == null || view.getWindowToken() == null || this.mView.getVisibility() != 0) ? false : true;
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.m12168S();
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (AbstractC8989G.m12151M(2)) {
            toString();
            Objects.toString(intent);
        }
    }

    public void onAttach(Context context) {
        this.mCalled = true;
        AbstractC9038y<?> abstractC9038y = this.mHost;
        ActivityC9033t activityC9033t = abstractC9038y == null ? null : abstractC9038y.f31622a;
        if (activityC9033t != null) {
            this.mCalled = false;
            onAttach((Activity) activityC9033t);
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
        AbstractC8989G abstractC8989G = this.mChildFragmentManager;
        if (abstractC8989G.f31358u >= 1) {
            return;
        }
        abstractC8989G.f31329G = false;
        abstractC8989G.f31330H = false;
        abstractC8989G.f31336N.f31403f = false;
        abstractC8989G.m12209u(1);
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
        AbstractC9038y<?> abstractC9038y = this.mHost;
        ActivityC9033t activityC9033t = abstractC9038y == null ? null : abstractC9038y.f31622a;
        if (activityC9033t != null) {
            this.mCalled = false;
            onInflate((Activity) activityC9033t, attributeSet, bundle);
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
        this.mChildFragmentManager.m12168S();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (!this.mCalled) {
            throw new C9019f0(C0001b.m4d("Fragment ", this, " did not call through to super.onActivityCreated()"));
        }
        restoreViewState();
        AbstractC8989G abstractC8989G = this.mChildFragmentManager;
        abstractC8989G.f31329G = false;
        abstractC8989G.f31330H = false;
        abstractC8989G.f31336N.f31403f = false;
        abstractC8989G.m12209u(4);
    }

    public void performAttach() {
        Iterator<m> it = this.mOnPreAttachedListeners.iterator();
        while (it.hasNext()) {
            it.next().mo12334a();
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.m12180c(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach((Context) this.mHost.f31623b);
        if (!this.mCalled) {
            throw new C9019f0(C0001b.m4d("Fragment ", this, " did not call through to super.onAttach()"));
        }
        AbstractC8989G abstractC8989G = this.mFragmentManager;
        Iterator<InterfaceC8993K> it2 = abstractC8989G.f31352o.iterator();
        while (it2.hasNext()) {
            it2.next().mo5670b(abstractC8989G, this);
        }
        AbstractC8989G abstractC8989G2 = this.mChildFragmentManager;
        abstractC8989G2.f31329G = false;
        abstractC8989G2.f31330H = false;
        abstractC8989G2.f31336N.f31403f = false;
        abstractC8989G2.m12209u(0);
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
        return this.mChildFragmentManager.m12194j(menuItem);
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.m12168S();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.mo12769a(new g());
        onCreate(bundle);
        this.mIsCreated = true;
        if (!this.mCalled) {
            throw new C9019f0(C0001b.m4d("Fragment ", this, " did not call through to super.onCreate()"));
        }
        this.mLifecycleRegistry.m12775g(AbstractC9187u.a.ON_CREATE);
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
        return this.mChildFragmentManager.m12196k(menu, menuInflater) | z10;
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.m12168S();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new C9007Z(this, getViewModelStore(), new RunnableC9027n(this, 0));
        View viewOnCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = viewOnCreateView;
        if (viewOnCreateView == null) {
            if (this.mViewLifecycleOwner.f31486e != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.mViewLifecycleOwner = null;
            return;
        }
        this.mViewLifecycleOwner.m12295b();
        if (AbstractC8989G.m12151M(3)) {
            Objects.toString(this.mView);
            toString();
        }
        C2859a.m4707e(this.mView, this.mViewLifecycleOwner);
        C0767v.m1399k(this.mView, this.mViewLifecycleOwner);
        C7296K.m9765h(this.mView, this.mViewLifecycleOwner);
        this.mViewLifecycleOwnerLiveData.setValue(this.mViewLifecycleOwner);
    }

    public void performDestroy() {
        this.mChildFragmentManager.m12198l();
        this.mLifecycleRegistry.m12775g(AbstractC9187u.a.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (!this.mCalled) {
            throw new C9019f0(C0001b.m4d("Fragment ", this, " did not call through to super.onDestroy()"));
        }
    }

    public void performDestroyView() {
        this.mChildFragmentManager.m12209u(1);
        if (this.mView != null) {
            C9007Z c9007z = this.mViewLifecycleOwner;
            c9007z.m12295b();
            if (c9007z.f31486e.f31896d.m12827a(AbstractC9187u.b.CREATED)) {
                this.mViewLifecycleOwner.m12294a(AbstractC9187u.a.ON_DESTROY);
            }
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (!this.mCalled) {
            throw new C9019f0(C0001b.m4d("Fragment ", this, " did not call through to super.onDestroyView()"));
        }
        C1204c0<LoaderManagerImpl.LoaderInfo> c1204c0 = AbstractC9194a.m12829a(this).f32066b.f32068a;
        int iM2107h = c1204c0.m2107h();
        for (int i10 = 0; i10 < iM2107h; i10++) {
            c1204c0.m2108i(i10).markForRedelivery();
        }
        this.mPerformedCreateView = false;
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (!this.mCalled) {
            throw new C9019f0(C0001b.m4d("Fragment ", this, " did not call through to super.onDetach()"));
        }
        AbstractC8989G abstractC8989G = this.mChildFragmentManager;
        if (abstractC8989G.f31331I) {
            return;
        }
        abstractC8989G.m12198l();
        this.mChildFragmentManager = new C8990H();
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
        return this.mChildFragmentManager.m12204p(menuItem);
    }

    public void performOptionsMenuClosed(Menu menu) {
        if (this.mHidden) {
            return;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onOptionsMenuClosed(menu);
        }
        this.mChildFragmentManager.m12205q(menu);
    }

    public void performPause() {
        this.mChildFragmentManager.m12209u(5);
        if (this.mView != null) {
            this.mViewLifecycleOwner.m12294a(AbstractC9187u.a.ON_PAUSE);
        }
        this.mLifecycleRegistry.m12775g(AbstractC9187u.a.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (!this.mCalled) {
            throw new C9019f0(C0001b.m4d("Fragment ", this, " did not call through to super.onPause()"));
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
        return this.mChildFragmentManager.m12208t(menu) | z10;
    }

    public void performPrimaryNavigationFragmentChanged() {
        this.mFragmentManager.getClass();
        boolean zM12153P = AbstractC8989G.m12153P(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != zM12153P) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(zM12153P);
            onPrimaryNavigationFragmentChanged(zM12153P);
            AbstractC8989G abstractC8989G = this.mChildFragmentManager;
            abstractC8989G.m12201m0();
            abstractC8989G.m12206r(abstractC8989G.f31362y);
        }
    }

    public void performResume() {
        this.mChildFragmentManager.m12168S();
        this.mChildFragmentManager.m12213y(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            throw new C9019f0(C0001b.m4d("Fragment ", this, " did not call through to super.onResume()"));
        }
        C9134D c9134d = this.mLifecycleRegistry;
        AbstractC9187u.a aVar = AbstractC9187u.a.ON_RESUME;
        c9134d.m12775g(aVar);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f31486e.m12775g(aVar);
        }
        AbstractC8989G abstractC8989G = this.mChildFragmentManager;
        abstractC8989G.f31329G = false;
        abstractC8989G.f31330H = false;
        abstractC8989G.f31336N.f31403f = false;
        abstractC8989G.m12209u(7);
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
    }

    public void performStart() {
        this.mChildFragmentManager.m12168S();
        this.mChildFragmentManager.m12213y(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            throw new C9019f0(C0001b.m4d("Fragment ", this, " did not call through to super.onStart()"));
        }
        C9134D c9134d = this.mLifecycleRegistry;
        AbstractC9187u.a aVar = AbstractC9187u.a.ON_START;
        c9134d.m12775g(aVar);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f31486e.m12775g(aVar);
        }
        AbstractC8989G abstractC8989G = this.mChildFragmentManager;
        abstractC8989G.f31329G = false;
        abstractC8989G.f31330H = false;
        abstractC8989G.f31336N.f31403f = false;
        abstractC8989G.m12209u(5);
    }

    public void performStop() {
        AbstractC8989G abstractC8989G = this.mChildFragmentManager;
        abstractC8989G.f31330H = true;
        abstractC8989G.f31336N.f31403f = true;
        abstractC8989G.m12209u(4);
        if (this.mView != null) {
            this.mViewLifecycleOwner.m12294a(AbstractC9187u.a.ON_STOP);
        }
        this.mLifecycleRegistry.m12775g(AbstractC9187u.a.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (!this.mCalled) {
            throw new C9019f0(C0001b.m4d("Fragment ", this, " did not call through to super.onStop()"));
        }
    }

    public void performViewCreated() {
        Bundle bundle = this.mSavedFragmentState;
        onViewCreated(this.mView, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.mChildFragmentManager.m12209u(2);
    }

    public void postponeEnterTransition() {
        ensureAnimationInfo().f31598u = true;
    }

    public final <I, O> AbstractC18834c<I> registerForActivityResult(AbstractC19021a<I, O> abstractC19021a, InterfaceC18833b<O> interfaceC18833b) {
        return prepareCallInternal(abstractC19021a, new h(), interfaceC18833b);
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    @Deprecated
    public final void requestPermissions(String[] strArr, int i10) {
        if (this.mHost == null) {
            throw new IllegalStateException(C0001b.m4d("Fragment ", this, " not attached to Activity"));
        }
        AbstractC8989G parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f31326D == null) {
            parentFragmentManager.f31359v.getClass();
            return;
        }
        parentFragmentManager.f31327E.addLast(new AbstractC8989G.n(this.mWho, i10));
        parentFragmentManager.f31326D.mo12333a(strArr, null);
    }

    public final ActivityC9033t requireActivity() {
        ActivityC9033t activity = getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException(C0001b.m4d("Fragment ", this, " not attached to an activity."));
    }

    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        throw new IllegalStateException(C0001b.m4d("Fragment ", this, " does not have any arguments."));
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException(C0001b.m4d("Fragment ", this, " not attached to a context."));
    }

    @Deprecated
    public final AbstractC8989G requireFragmentManager() {
        return getParentFragmentManager();
    }

    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        throw new IllegalStateException(C0001b.m4d("Fragment ", this, " not attached to a host."));
    }

    public final ComponentCallbacksC9028o requireParentFragment() {
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        if (getContext() == null) {
            throw new IllegalStateException(C0001b.m4d("Fragment ", this, " is not attached to any Fragment or host"));
        }
        throw new IllegalStateException("Fragment " + this + " is not a child Fragment, it is directly attached to " + getContext());
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(C0001b.m4d("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public void restoreChildFragmentState() {
        Bundle bundle;
        Bundle bundle2 = this.mSavedFragmentState;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.mChildFragmentManager.m12179b0(bundle);
        AbstractC8989G abstractC8989G = this.mChildFragmentManager;
        abstractC8989G.f31329G = false;
        abstractC8989G.f31330H = false;
        abstractC8989G.f31336N.f31403f = false;
        abstractC8989G.m12209u(1);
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
            throw new C9019f0(C0001b.m4d("Fragment ", this, " did not call through to super.onViewStateRestored()"));
        }
        if (this.mView != null) {
            this.mViewLifecycleOwner.m12294a(AbstractC9187u.a.ON_CREATE);
        }
    }

    public void setAllowEnterTransitionOverlap(boolean z10) {
        ensureAnimationInfo().f31593p = Boolean.valueOf(z10);
    }

    public void setAllowReturnTransitionOverlap(boolean z10) {
        ensureAnimationInfo().f31592o = Boolean.valueOf(z10);
    }

    public void setAnimations(int i10, int i11, int i12, int i13) {
        if (this.mAnimationInfo == null && i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            return;
        }
        ensureAnimationInfo().f31579b = i10;
        ensureAnimationInfo().f31580c = i11;
        ensureAnimationInfo().f31581d = i12;
        ensureAnimationInfo().f31582e = i13;
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager != null && isStateSaved()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.mArguments = bundle;
    }

    public void setEnterSharedElementCallback(AbstractC19663w abstractC19663w) {
        ensureAnimationInfo().f31594q = abstractC19663w;
    }

    public void setEnterTransition(Object obj) {
        ensureAnimationInfo().f31586i = obj;
    }

    public void setExitSharedElementCallback(AbstractC19663w abstractC19663w) {
        ensureAnimationInfo().f31595r = abstractC19663w;
    }

    public void setExitTransition(Object obj) {
        ensureAnimationInfo().f31588k = obj;
    }

    public void setFocusedView(View view) {
        ensureAnimationInfo().f31597t = view;
    }

    @Deprecated
    public void setHasOptionsMenu(boolean z10) {
        if (this.mHasMenu != z10) {
            this.mHasMenu = z10;
            if (!isAdded() || isHidden()) {
                return;
            }
            this.mHost.mo12348l();
        }
    }

    public void setInitialSavedState(n nVar) {
        Bundle bundle;
        if (this.mFragmentManager != null) {
            throw new IllegalStateException("Fragment already added");
        }
        if (nVar == null || (bundle = nVar.f31599a) == null) {
            bundle = null;
        }
        this.mSavedFragmentState = bundle;
    }

    public void setMenuVisibility(boolean z10) {
        if (this.mMenuVisible != z10) {
            this.mMenuVisible = z10;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                this.mHost.mo12348l();
            }
        }
    }

    public void setNextTransition(int i10) {
        if (this.mAnimationInfo == null && i10 == 0) {
            return;
        }
        ensureAnimationInfo();
        this.mAnimationInfo.f31583f = i10;
    }

    public void setPopDirection(boolean z10) {
        if (this.mAnimationInfo == null) {
            return;
        }
        ensureAnimationInfo().f31578a = z10;
    }

    public void setPostOnViewCreatedAlpha(float f10) {
        ensureAnimationInfo().f31596s = f10;
    }

    public void setReenterTransition(Object obj) {
        ensureAnimationInfo().f31589l = obj;
    }

    @Deprecated
    public void setRetainInstance(boolean z10) {
        C7386b.b bVar = C7386b.f25058a;
        C7386b.m9834b(new C7392h(this, "Attempting to set retain instance for fragment " + this));
        C7386b.m9833a(this).getClass();
        this.mRetainInstance = z10;
        AbstractC8989G abstractC8989G = this.mFragmentManager;
        if (abstractC8989G == null) {
            this.mRetainInstanceChangedWhileDetached = true;
        } else if (z10) {
            abstractC8989G.f31336N.m12231a(this);
        } else {
            abstractC8989G.f31336N.m12233c(this);
        }
    }

    public void setReturnTransition(Object obj) {
        ensureAnimationInfo().f31587j = obj;
    }

    public void setSharedElementEnterTransition(Object obj) {
        ensureAnimationInfo().f31590m = obj;
    }

    public void setSharedElementNames(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        ensureAnimationInfo();
        k kVar = this.mAnimationInfo;
        kVar.f31584g = arrayList;
        kVar.f31585h = arrayList2;
    }

    public void setSharedElementReturnTransition(Object obj) {
        ensureAnimationInfo().f31591n = obj;
    }

    @Deprecated
    public void setTargetFragment(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        if (componentCallbacksC9028o != null) {
            C7386b.b bVar = C7386b.f25058a;
            C7386b.m9834b(new C7393i(this, "Attempting to set target fragment " + componentCallbacksC9028o + " with request code " + i10 + " for fragment " + this));
            C7386b.m9833a(this).getClass();
        }
        AbstractC8989G abstractC8989G = this.mFragmentManager;
        AbstractC8989G abstractC8989G2 = componentCallbacksC9028o != null ? componentCallbacksC9028o.mFragmentManager : null;
        if (abstractC8989G != null && abstractC8989G2 != null && abstractC8989G != abstractC8989G2) {
            throw new IllegalArgumentException(C0001b.m4d("Fragment ", componentCallbacksC9028o, " must share the same FragmentManager to be set as a target fragment"));
        }
        for (ComponentCallbacksC9028o targetFragment = componentCallbacksC9028o; targetFragment != null; targetFragment = targetFragment.getTargetFragment(false)) {
            if (targetFragment.equals(this)) {
                throw new IllegalArgumentException("Setting " + componentCallbacksC9028o + " as the target of " + this + " would create a target cycle");
            }
        }
        if (componentCallbacksC9028o == null) {
            this.mTargetWho = null;
            this.mTarget = null;
        } else if (this.mFragmentManager == null || componentCallbacksC9028o.mFragmentManager == null) {
            this.mTargetWho = null;
            this.mTarget = componentCallbacksC9028o;
        } else {
            this.mTargetWho = componentCallbacksC9028o.mWho;
            this.mTarget = null;
        }
        this.mTargetRequestCode = i10;
    }

    @Deprecated
    public void setUserVisibleHint(boolean z10) {
        C7386b.b bVar = C7386b.f25058a;
        C7386b.m9834b(new C7394j(this, "Attempting to set user visible hint to " + z10 + " for fragment " + this));
        C7386b.m9833a(this).getClass();
        boolean z11 = false;
        if (!this.mUserVisibleHint && z10 && this.mState < 5 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            AbstractC8989G abstractC8989G = this.mFragmentManager;
            C8997O c8997oM12188g = abstractC8989G.m12188g(this);
            ComponentCallbacksC9028o componentCallbacksC9028o = c8997oM12188g.f31424c;
            if (componentCallbacksC9028o.mDeferStart) {
                if (abstractC8989G.f31339b) {
                    abstractC8989G.f31332J = true;
                } else {
                    componentCallbacksC9028o.mDeferStart = false;
                    c8997oM12188g.m12252i();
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
        AbstractC9038y<?> abstractC9038y = this.mHost;
        if (abstractC9038y != null) {
            return abstractC9038y.mo12347k(str);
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
            throw new IllegalStateException(C0001b.m4d("Fragment ", this, " not attached to Activity"));
        }
        if (AbstractC8989G.m12151M(2)) {
            toString();
            Objects.toString(intentSender);
            Objects.toString(intent);
            Objects.toString(bundle);
        }
        AbstractC8989G parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f31325C == null) {
            AbstractC9038y<?> abstractC9038y = parentFragmentManager.f31359v;
            if (i10 == -1) {
                abstractC9038y.f31622a.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
                return;
            } else {
                abstractC9038y.getClass();
                throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (AbstractC8989G.m12151M(2)) {
                bundle.toString();
                intent.toString();
                Objects.toString(this);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        C19981l.m26525g(intentSender, "intentSender");
        C18841j c18841j = new C18841j(intentSender, intent, i11, i12);
        parentFragmentManager.f31327E.addLast(new AbstractC8989G.n(this.mWho, i10));
        if (AbstractC8989G.m12151M(2)) {
            toString();
        }
        parentFragmentManager.f31325C.mo12333a(c18841j, null);
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo == null || !ensureAnimationInfo().f31598u) {
            return;
        }
        if (this.mHost == null) {
            ensureAnimationInfo().f31598u = false;
        } else if (Looper.myLooper() != this.mHost.f31624c.getLooper()) {
            this.mHost.f31624c.postAtFrontOfQueue(new d());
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

        /* JADX INFO: renamed from: a */
        public final Bundle f31599a;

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
            this.f31599a = bundle;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeBundle(this.f31599a);
        }

        public n(Parcel parcel, ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.f31599a = bundle;
            if (classLoader == null || bundle == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }
    }

    private ComponentCallbacksC9028o getTargetFragment(boolean z10) {
        String str;
        if (z10) {
            C7386b.b bVar = C7386b.f25058a;
            C7386b.m9834b(new C7390f(this, "Attempting to get target fragment from fragment " + this));
            C7386b.m9833a(this).getClass();
        }
        ComponentCallbacksC9028o componentCallbacksC9028o = this.mTarget;
        if (componentCallbacksC9028o != null) {
            return componentCallbacksC9028o;
        }
        AbstractC8989G abstractC8989G = this.mFragmentManager;
        if (abstractC8989G == null || (str = this.mTargetWho) == null) {
            return null;
        }
        return abstractC8989G.f31340c.m12258b(str);
    }

    @Deprecated
    public static ComponentCallbacksC9028o instantiate(Context context, String str, Bundle bundle) {
        try {
            ComponentCallbacksC9028o componentCallbacksC9028oNewInstance = C9037x.m12356c(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bundle == null) {
                return componentCallbacksC9028oNewInstance;
            }
            bundle.setClassLoader(componentCallbacksC9028oNewInstance.getClass().getClassLoader());
            componentCallbacksC9028oNewInstance.setArguments(bundle);
            return componentCallbacksC9028oNewInstance;
        } catch (IllegalAccessException e10) {
            throw new l(C1364j.m2297c("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e10);
        } catch (InstantiationException e11) {
            throw new l(C1364j.m2297c("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e11);
        } catch (NoSuchMethodException e12) {
            throw new l(C1364j.m2297c("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e12);
        } catch (InvocationTargetException e13) {
            throw new l(C1364j.m2297c("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e13);
        }
    }

    public final String getString(int i10, Object... objArr) {
        return getResources().getString(i10, objArr);
    }

    public final void postponeEnterTransition(long j10, TimeUnit timeUnit) {
        ensureAnimationInfo().f31598u = true;
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
        }
        AbstractC8989G abstractC8989G = this.mFragmentManager;
        if (abstractC8989G != null) {
            this.mPostponedHandler = abstractC8989G.f31359v.f31624c;
        } else {
            this.mPostponedHandler = new Handler(Looper.getMainLooper());
        }
        this.mPostponedHandler.removeCallbacks(this.mPostponedDurationRunnable);
        this.mPostponedHandler.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j10));
    }

    public final <I, O> AbstractC18834c<I> registerForActivityResult(AbstractC19021a<I, O> abstractC19021a, AbstractC18836e abstractC18836e, InterfaceC18833b<O> interfaceC18833b) {
        return prepareCallInternal(abstractC19021a, new i(abstractC18836e), interfaceC18833b);
    }

    public void startActivity(Intent intent, Bundle bundle) {
        AbstractC9038y<?> abstractC9038y = this.mHost;
        if (abstractC9038y == null) {
            throw new IllegalStateException(C0001b.m4d("Fragment ", this, " not attached to Activity"));
        }
        abstractC9038y.f31623b.startActivity(intent, bundle);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i10, Bundle bundle) {
        if (this.mHost == null) {
            throw new IllegalStateException(C0001b.m4d("Fragment ", this, " not attached to Activity"));
        }
        AbstractC8989G parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f31324B != null) {
            parentFragmentManager.f31327E.addLast(new AbstractC8989G.n(this.mWho, i10));
            if (bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            parentFragmentManager.f31324B.mo12333a(intent, null);
            return;
        }
        AbstractC9038y<?> abstractC9038y = parentFragmentManager.f31359v;
        if (i10 == -1) {
            abstractC9038y.f31623b.startActivity(intent, bundle);
        } else {
            abstractC9038y.getClass();
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        AbstractC9038y<?> abstractC9038y = this.mHost;
        if (abstractC9038y != null) {
            LayoutInflater layoutInflaterMo12346j = abstractC9038y.mo12346j();
            layoutInflaterMo12346j.setFactory2(this.mChildFragmentManager.f31343f);
            return layoutInflaterMo12346j;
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

    public ComponentCallbacksC9028o(int i10) {
        this();
        this.mContentLayoutId = i10;
    }

    private void restoreViewState() {
        if (AbstractC8989G.m12151M(3)) {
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
    public void onAttachFragment(ComponentCallbacksC9028o componentCallbacksC9028o) {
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
