package androidx.fragment.app;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.playback.model.PlaybackSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f30962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q f30963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ComponentCallbacksC2867o f30964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f30965d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30966e = -1;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30968a;

        static {
            int[] iArr = new int[AbstractC2922u.b.values().length];
            f30968a = iArr;
            try {
                iArr[AbstractC2922u.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30968a[AbstractC2922u.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30968a[AbstractC2922u.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30968a[AbstractC2922u.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public O(A a10, Q q2, ComponentCallbacksC2867o componentCallbacksC2867o) {
        this.f30962a = a10;
        this.f30963b = q2;
        this.f30964c = componentCallbacksC2867o;
    }

    public final void a() {
        View view;
        View view2;
        int iIndexOfChild = -1;
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f30964c;
        ComponentCallbacksC2867o componentCallbacksC2867oF = G.F(componentCallbacksC2867o.mContainer);
        ComponentCallbacksC2867o parentFragment = componentCallbacksC2867o.getParentFragment();
        if (componentCallbacksC2867oF != null && !componentCallbacksC2867oF.equals(parentFragment)) {
            int i10 = componentCallbacksC2867o.mContainerId;
            W2.b.C0258b c0258b = W2.b.f24733a;
            StringBuilder sb2 = new StringBuilder("Attempting to nest fragment ");
            sb2.append(componentCallbacksC2867o);
            sb2.append(" within the view of parent fragment ");
            sb2.append(componentCallbacksC2867oF);
            sb2.append(" via container with ID ");
            W2.b.b(new W2.m(componentCallbacksC2867o, G8.m.b(i10, " without using parent's childFragmentManager", sb2)));
            W2.b.a(componentCallbacksC2867o).getClass();
        }
        Q q2 = this.f30963b;
        q2.getClass();
        ViewGroup viewGroup = componentCallbacksC2867o.mContainer;
        if (viewGroup != null) {
            ArrayList<ComponentCallbacksC2867o> arrayList = q2.f30975a;
            int iIndexOf = arrayList.indexOf(componentCallbacksC2867o);
            for (int i11 = iIndexOf - 1; i11 >= 0; i11--) {
                ComponentCallbacksC2867o componentCallbacksC2867o2 = arrayList.get(i11);
                if (componentCallbacksC2867o2.mContainer == viewGroup && (view2 = componentCallbacksC2867o2.mView) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= arrayList.size()) {
                    break;
                }
                ComponentCallbacksC2867o componentCallbacksC2867o3 = arrayList.get(iIndexOf);
                if (componentCallbacksC2867o3.mContainer == viewGroup && (view = componentCallbacksC2867o3.mView) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        componentCallbacksC2867o.mContainer.addView(componentCallbacksC2867o.mView, iIndexOfChild);
    }

    public final void b() {
        boolean zM = G.M(3);
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f30964c;
        if (zM) {
            Objects.toString(componentCallbacksC2867o);
        }
        ComponentCallbacksC2867o componentCallbacksC2867o2 = componentCallbacksC2867o.mTarget;
        O o10 = null;
        Q q2 = this.f30963b;
        if (componentCallbacksC2867o2 != null) {
            O o11 = q2.f30976b.get(componentCallbacksC2867o2.mWho);
            if (o11 == null) {
                throw new IllegalStateException("Fragment " + componentCallbacksC2867o + " declared target fragment " + componentCallbacksC2867o.mTarget + " that does not belong to this FragmentManager!");
            }
            componentCallbacksC2867o.mTargetWho = componentCallbacksC2867o.mTarget.mWho;
            componentCallbacksC2867o.mTarget = null;
            o10 = o11;
        } else {
            String str = componentCallbacksC2867o.mTargetWho;
            if (str != null && (o10 = q2.f30976b.get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(componentCallbacksC2867o);
                sb2.append(" declared target fragment ");
                throw new IllegalStateException(J3.B.a(sb2, componentCallbacksC2867o.mTargetWho, " that does not belong to this FragmentManager!"));
            }
        }
        if (o10 != null) {
            o10.i();
        }
        G g10 = componentCallbacksC2867o.mFragmentManager;
        componentCallbacksC2867o.mHost = g10.f30901v;
        componentCallbacksC2867o.mParentFragment = g10.f30902x;
        A a10 = this.f30962a;
        a10.g(componentCallbacksC2867o, false);
        componentCallbacksC2867o.performAttach();
        a10.b(componentCallbacksC2867o, false);
    }

    public final int c() {
        Object next;
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f30964c;
        if (componentCallbacksC2867o.mFragmentManager == null) {
            return componentCallbacksC2867o.mState;
        }
        int iMin = this.f30966e;
        int i10 = b.f30968a[componentCallbacksC2867o.mMaxState.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i10 != 3) {
                iMin = i10 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        if (componentCallbacksC2867o.mFromLayout) {
            if (componentCallbacksC2867o.mInLayout) {
                iMin = Math.max(this.f30966e, 2);
                View view = componentCallbacksC2867o.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f30966e < 4 ? Math.min(iMin, componentCallbacksC2867o.mState) : Math.min(iMin, 1);
            }
        }
        if (!componentCallbacksC2867o.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = componentCallbacksC2867o.mContainer;
        d0.b.a aVar = null;
        if (viewGroup != null) {
            d0 d0VarF = d0.f(viewGroup, componentCallbacksC2867o.getParentFragmentManager());
            d0VarF.getClass();
            d0.b bVarD = d0VarF.d(componentCallbacksC2867o);
            d0.b.a aVar2 = bVarD != null ? bVarD.f31059b : null;
            Iterator it = d0VarF.f31054c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                d0.b bVar = (d0.b) next;
                if (kotlin.jvm.internal.l.c(bVar.f31060c, componentCallbacksC2867o) && !bVar.f31063f) {
                    break;
                }
            }
            d0.b bVar2 = (d0.b) next;
            aVar = bVar2 != null ? bVar2.f31059b : null;
            int i11 = aVar2 == null ? -1 : d0.c.f31067a[aVar2.ordinal()];
            if (i11 != -1 && i11 != 1) {
                aVar = aVar2;
            }
        }
        if (aVar == d0.b.a.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (aVar == d0.b.a.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else if (componentCallbacksC2867o.mRemoving) {
            iMin = componentCallbacksC2867o.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (componentCallbacksC2867o.mDeferStart && componentCallbacksC2867o.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (G.M(2)) {
            Objects.toString(componentCallbacksC2867o);
        }
        return iMin;
    }

    public final void d() {
        String resourceName;
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f30964c;
        if (componentCallbacksC2867o.mFromLayout) {
            return;
        }
        if (G.M(3)) {
            Objects.toString(componentCallbacksC2867o);
        }
        Bundle bundle = componentCallbacksC2867o.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = componentCallbacksC2867o.performGetLayoutInflater(bundle2);
        ViewGroup viewGroup2 = componentCallbacksC2867o.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i10 = componentCallbacksC2867o.mContainerId;
            if (i10 != 0) {
                if (i10 == -1) {
                    throw new IllegalArgumentException(A.b.d("Cannot create fragment ", componentCallbacksC2867o, " for a container view with no id"));
                }
                viewGroup = (ViewGroup) componentCallbacksC2867o.mFragmentManager.w.c(i10);
                if (viewGroup == null) {
                    if (!componentCallbacksC2867o.mRestored) {
                        try {
                            resourceName = componentCallbacksC2867o.getResources().getResourceName(componentCallbacksC2867o.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = PlaybackSource.UNKNOWN;
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(componentCallbacksC2867o.mContainerId) + " (" + resourceName + ") for fragment " + componentCallbacksC2867o);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    W2.b.C0258b c0258b = W2.b.f24733a;
                    W2.b.b(new W2.l(componentCallbacksC2867o, "Attempting to add fragment " + componentCallbacksC2867o + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    W2.b.a(componentCallbacksC2867o).getClass();
                }
            }
        }
        componentCallbacksC2867o.mContainer = viewGroup;
        componentCallbacksC2867o.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle2);
        if (componentCallbacksC2867o.mView != null) {
            if (G.M(3)) {
                Objects.toString(componentCallbacksC2867o);
            }
            componentCallbacksC2867o.mView.setSaveFromParentEnabled(false);
            componentCallbacksC2867o.mView.setTag(R.id.fragment_container_view_tag, componentCallbacksC2867o);
            if (viewGroup != null) {
                a();
            }
            if (componentCallbacksC2867o.mHidden) {
                componentCallbacksC2867o.mView.setVisibility(8);
            }
            View view = componentCallbacksC2867o.mView;
            WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
            if (view.isAttachedToWindow()) {
                x2.E.c.b(componentCallbacksC2867o.mView);
            } else {
                View view2 = componentCallbacksC2867o.mView;
                view2.addOnAttachStateChangeListener(new a(view2));
            }
            componentCallbacksC2867o.performViewCreated();
            this.f30962a.m(componentCallbacksC2867o, componentCallbacksC2867o.mView, bundle2, false);
            int visibility = componentCallbacksC2867o.mView.getVisibility();
            componentCallbacksC2867o.setPostOnViewCreatedAlpha(componentCallbacksC2867o.mView.getAlpha());
            if (componentCallbacksC2867o.mContainer != null && visibility == 0) {
                View viewFindFocus = componentCallbacksC2867o.mView.findFocus();
                if (viewFindFocus != null) {
                    componentCallbacksC2867o.setFocusedView(viewFindFocus);
                    if (G.M(2)) {
                        viewFindFocus.toString();
                        Objects.toString(componentCallbacksC2867o);
                    }
                }
                componentCallbacksC2867o.mView.setAlpha(0.0f);
            }
        }
        componentCallbacksC2867o.mState = 2;
    }

    public final void e() {
        ComponentCallbacksC2867o componentCallbacksC2867oB;
        boolean zM = G.M(3);
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f30964c;
        if (zM) {
            Objects.toString(componentCallbacksC2867o);
        }
        boolean zIsChangingConfigurations = true;
        boolean z10 = componentCallbacksC2867o.mRemoving && !componentCallbacksC2867o.isInBackStack();
        Q q2 = this.f30963b;
        if (z10 && !componentCallbacksC2867o.mBeingSaved) {
            q2.i(componentCallbacksC2867o.mWho, null);
        }
        if (!z10) {
            J j10 = q2.f30978d;
            if (!((j10.f30939a.containsKey(componentCallbacksC2867o.mWho) && j10.f30942d) ? j10.f30943e : true)) {
                String str = componentCallbacksC2867o.mTargetWho;
                if (str != null && (componentCallbacksC2867oB = q2.b(str)) != null && componentCallbacksC2867oB.mRetainInstance) {
                    componentCallbacksC2867o.mTarget = componentCallbacksC2867oB;
                }
                componentCallbacksC2867o.mState = 0;
                return;
            }
        }
        AbstractC2876y<?> abstractC2876y = componentCallbacksC2867o.mHost;
        if (abstractC2876y instanceof g0) {
            zIsChangingConfigurations = q2.f30978d.f30943e;
        } else {
            ActivityC2871t activityC2871t = abstractC2876y.f31160b;
            if (activityC2871t != null) {
                zIsChangingConfigurations = true ^ activityC2871t.isChangingConfigurations();
            }
        }
        if ((z10 && !componentCallbacksC2867o.mBeingSaved) || zIsChangingConfigurations) {
            J j11 = q2.f30978d;
            j11.getClass();
            if (G.M(3)) {
                Objects.toString(componentCallbacksC2867o);
            }
            j11.b(componentCallbacksC2867o.mWho, false);
        }
        componentCallbacksC2867o.performDestroy();
        this.f30962a.d(componentCallbacksC2867o, false);
        for (O o10 : q2.d()) {
            if (o10 != null) {
                String str2 = componentCallbacksC2867o.mWho;
                ComponentCallbacksC2867o componentCallbacksC2867o2 = o10.f30964c;
                if (str2.equals(componentCallbacksC2867o2.mTargetWho)) {
                    componentCallbacksC2867o2.mTarget = componentCallbacksC2867o;
                    componentCallbacksC2867o2.mTargetWho = null;
                }
            }
        }
        String str3 = componentCallbacksC2867o.mTargetWho;
        if (str3 != null) {
            componentCallbacksC2867o.mTarget = q2.b(str3);
        }
        q2.h(this);
    }

    public final void f() {
        View view;
        boolean zM = G.M(3);
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f30964c;
        if (zM) {
            Objects.toString(componentCallbacksC2867o);
        }
        ViewGroup viewGroup = componentCallbacksC2867o.mContainer;
        if (viewGroup != null && (view = componentCallbacksC2867o.mView) != null) {
            viewGroup.removeView(view);
        }
        componentCallbacksC2867o.performDestroyView();
        this.f30962a.n(componentCallbacksC2867o, false);
        componentCallbacksC2867o.mContainer = null;
        componentCallbacksC2867o.mView = null;
        componentCallbacksC2867o.mViewLifecycleOwner = null;
        componentCallbacksC2867o.mViewLifecycleOwnerLiveData.setValue(null);
        componentCallbacksC2867o.mInLayout = false;
    }

    public final void g() {
        boolean zM = G.M(3);
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f30964c;
        if (zM) {
            Objects.toString(componentCallbacksC2867o);
        }
        componentCallbacksC2867o.performDetach();
        this.f30962a.e(componentCallbacksC2867o, false);
        componentCallbacksC2867o.mState = -1;
        componentCallbacksC2867o.mHost = null;
        componentCallbacksC2867o.mParentFragment = null;
        componentCallbacksC2867o.mFragmentManager = null;
        if (!componentCallbacksC2867o.mRemoving || componentCallbacksC2867o.isInBackStack()) {
            J j10 = this.f30963b.f30978d;
            if (!((j10.f30939a.containsKey(componentCallbacksC2867o.mWho) && j10.f30942d) ? j10.f30943e : true)) {
                return;
            }
        }
        if (G.M(3)) {
            Objects.toString(componentCallbacksC2867o);
        }
        componentCallbacksC2867o.initState();
    }

    public final void h() {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f30964c;
        if (componentCallbacksC2867o.mFromLayout && componentCallbacksC2867o.mInLayout && !componentCallbacksC2867o.mPerformedCreateView) {
            if (G.M(3)) {
                Objects.toString(componentCallbacksC2867o);
            }
            Bundle bundle = componentCallbacksC2867o.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            componentCallbacksC2867o.performCreateView(componentCallbacksC2867o.performGetLayoutInflater(bundle2), null, bundle2);
            View view = componentCallbacksC2867o.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                componentCallbacksC2867o.mView.setTag(R.id.fragment_container_view_tag, componentCallbacksC2867o);
                if (componentCallbacksC2867o.mHidden) {
                    componentCallbacksC2867o.mView.setVisibility(8);
                }
                componentCallbacksC2867o.performViewCreated();
                this.f30962a.m(componentCallbacksC2867o, componentCallbacksC2867o.mView, bundle2, false);
                componentCallbacksC2867o.mState = 2;
            }
        }
    }

    public final void i() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Bundle bundle;
        ViewGroup viewGroup3;
        boolean z10 = this.f30965d;
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f30964c;
        if (z10) {
            if (G.M(2)) {
                Objects.toString(componentCallbacksC2867o);
                return;
            }
            return;
        }
        try {
            this.f30965d = true;
            boolean z11 = false;
            while (true) {
                int iC = c();
                int i10 = componentCallbacksC2867o.mState;
                Q q2 = this.f30963b;
                if (iC == i10) {
                    if (!z11 && i10 == -1 && componentCallbacksC2867o.mRemoving && !componentCallbacksC2867o.isInBackStack() && !componentCallbacksC2867o.mBeingSaved) {
                        if (G.M(3)) {
                            Objects.toString(componentCallbacksC2867o);
                        }
                        J j10 = q2.f30978d;
                        j10.getClass();
                        if (G.M(3)) {
                            Objects.toString(componentCallbacksC2867o);
                        }
                        j10.b(componentCallbacksC2867o.mWho, true);
                        q2.h(this);
                        if (G.M(3)) {
                            Objects.toString(componentCallbacksC2867o);
                        }
                        componentCallbacksC2867o.initState();
                    }
                    if (componentCallbacksC2867o.mHiddenChanged) {
                        if (componentCallbacksC2867o.mView != null && (viewGroup = componentCallbacksC2867o.mContainer) != null) {
                            d0 d0VarF = d0.f(viewGroup, componentCallbacksC2867o.getParentFragmentManager());
                            if (componentCallbacksC2867o.mHidden) {
                                d0VarF.getClass();
                                if (G.M(2)) {
                                    Objects.toString(componentCallbacksC2867o);
                                }
                                d0VarF.a(d0.b.EnumC0356b.GONE, d0.b.a.NONE, this);
                            } else {
                                d0VarF.getClass();
                                if (G.M(2)) {
                                    Objects.toString(componentCallbacksC2867o);
                                }
                                d0VarF.a(d0.b.EnumC0356b.VISIBLE, d0.b.a.NONE, this);
                            }
                        }
                        G g10 = componentCallbacksC2867o.mFragmentManager;
                        if (g10 != null && componentCallbacksC2867o.mAdded && G.N(componentCallbacksC2867o)) {
                            g10.f30871F = true;
                        }
                        componentCallbacksC2867o.mHiddenChanged = false;
                        componentCallbacksC2867o.onHiddenChanged(componentCallbacksC2867o.mHidden);
                        componentCallbacksC2867o.mChildFragmentManager.o();
                    }
                    return;
                }
                A a10 = this.f30962a;
                if (iC > i10) {
                    switch (i10 + 1) {
                        case 0:
                            b();
                            break;
                        case 1:
                            if (G.M(3)) {
                                Objects.toString(componentCallbacksC2867o);
                            }
                            Bundle bundle2 = componentCallbacksC2867o.mSavedFragmentState;
                            bundle = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
                            if (!componentCallbacksC2867o.mIsCreated) {
                                a10.h(false);
                                componentCallbacksC2867o.performCreate(bundle);
                                a10.c(componentCallbacksC2867o, bundle, false);
                            } else {
                                componentCallbacksC2867o.mState = 1;
                                componentCallbacksC2867o.restoreChildFragmentState();
                            }
                            break;
                        case 2:
                            h();
                            d();
                            break;
                        case 3:
                            if (G.M(3)) {
                                Objects.toString(componentCallbacksC2867o);
                            }
                            Bundle bundle3 = componentCallbacksC2867o.mSavedFragmentState;
                            bundle = bundle3 != null ? bundle3.getBundle("savedInstanceState") : null;
                            componentCallbacksC2867o.performActivityCreated(bundle);
                            a10.a(componentCallbacksC2867o, bundle, false);
                            break;
                        case 4:
                            if (componentCallbacksC2867o.mView != null && (viewGroup3 = componentCallbacksC2867o.mContainer) != null) {
                                d0 d0VarF2 = d0.f(viewGroup3, componentCallbacksC2867o.getParentFragmentManager());
                                int visibility = componentCallbacksC2867o.mView.getVisibility();
                                d0.b.EnumC0356b.Companion.getClass();
                                d0.b.EnumC0356b finalState = d0.b.EnumC0356b.a.b(visibility);
                                d0VarF2.getClass();
                                kotlin.jvm.internal.l.g(finalState, "finalState");
                                if (G.M(2)) {
                                    Objects.toString(componentCallbacksC2867o);
                                }
                                d0VarF2.a(finalState, d0.b.a.ADDING, this);
                            }
                            componentCallbacksC2867o.mState = 4;
                            break;
                        case 5:
                            if (G.M(3)) {
                                Objects.toString(componentCallbacksC2867o);
                            }
                            componentCallbacksC2867o.performStart();
                            a10.k(componentCallbacksC2867o, false);
                            break;
                        case 6:
                            componentCallbacksC2867o.mState = 6;
                            break;
                        case 7:
                            k();
                            break;
                    }
                } else {
                    switch (i10 - 1) {
                        case -1:
                            g();
                            break;
                        case 0:
                            if (componentCallbacksC2867o.mBeingSaved) {
                                if (q2.f30977c.get(componentCallbacksC2867o.mWho) == null) {
                                    q2.i(componentCallbacksC2867o.mWho, l());
                                }
                            }
                            e();
                            break;
                        case 1:
                            f();
                            componentCallbacksC2867o.mState = 1;
                            break;
                        case 2:
                            componentCallbacksC2867o.mInLayout = false;
                            componentCallbacksC2867o.mState = 2;
                            break;
                        case 3:
                            if (G.M(3)) {
                                Objects.toString(componentCallbacksC2867o);
                            }
                            if (componentCallbacksC2867o.mBeingSaved) {
                                q2.i(componentCallbacksC2867o.mWho, l());
                            } else if (componentCallbacksC2867o.mView != null && componentCallbacksC2867o.mSavedViewState == null) {
                                m();
                            }
                            if (componentCallbacksC2867o.mView != null && (viewGroup2 = componentCallbacksC2867o.mContainer) != null) {
                                d0 d0VarF3 = d0.f(viewGroup2, componentCallbacksC2867o.getParentFragmentManager());
                                d0VarF3.getClass();
                                if (G.M(2)) {
                                    Objects.toString(componentCallbacksC2867o);
                                }
                                d0VarF3.a(d0.b.EnumC0356b.REMOVED, d0.b.a.REMOVING, this);
                            }
                            componentCallbacksC2867o.mState = 3;
                            break;
                        case 4:
                            if (G.M(3)) {
                                Objects.toString(componentCallbacksC2867o);
                            }
                            componentCallbacksC2867o.performStop();
                            a10.l(componentCallbacksC2867o, false);
                            break;
                        case 5:
                            componentCallbacksC2867o.mState = 5;
                            break;
                        case 6:
                            if (G.M(3)) {
                                Objects.toString(componentCallbacksC2867o);
                            }
                            componentCallbacksC2867o.performPause();
                            a10.f(componentCallbacksC2867o, false);
                            break;
                    }
                }
                z11 = true;
            }
        } finally {
            this.f30965d = false;
        }
    }

    public final void j(ClassLoader classLoader) {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f30964c;
        Bundle bundle = componentCallbacksC2867o.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (componentCallbacksC2867o.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            componentCallbacksC2867o.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        componentCallbacksC2867o.mSavedViewState = componentCallbacksC2867o.mSavedFragmentState.getSparseParcelableArray("viewState");
        componentCallbacksC2867o.mSavedViewRegistryState = componentCallbacksC2867o.mSavedFragmentState.getBundle("viewRegistryState");
        N n10 = (N) componentCallbacksC2867o.mSavedFragmentState.getParcelable("state");
        if (n10 != null) {
            componentCallbacksC2867o.mTargetWho = n10.f30960x;
            componentCallbacksC2867o.mTargetRequestCode = n10.f30961y;
            Boolean bool = componentCallbacksC2867o.mSavedUserVisibleHint;
            if (bool != null) {
                componentCallbacksC2867o.mUserVisibleHint = bool.booleanValue();
                componentCallbacksC2867o.mSavedUserVisibleHint = null;
            } else {
                componentCallbacksC2867o.mUserVisibleHint = n10.f30949H;
            }
        }
        if (componentCallbacksC2867o.mUserVisibleHint) {
            return;
        }
        componentCallbacksC2867o.mDeferStart = true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    public final void k() {
        boolean zM = G.M(3);
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f30964c;
        if (zM) {
            Objects.toString(componentCallbacksC2867o);
        }
        View focusedView = componentCallbacksC2867o.getFocusedView();
        if (focusedView != null) {
            if (focusedView == componentCallbacksC2867o.mView) {
                focusedView.requestFocus();
                if (G.M(2)) {
                    focusedView.toString();
                    Objects.toString(componentCallbacksC2867o);
                    Objects.toString(componentCallbacksC2867o.mView.findFocus());
                }
            } else {
                ViewParent parent = focusedView.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == componentCallbacksC2867o.mView) {
                            break;
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
                focusedView.requestFocus();
                if (G.M(2)) {
                    focusedView.toString();
                    Objects.toString(componentCallbacksC2867o);
                    Objects.toString(componentCallbacksC2867o.mView.findFocus());
                }
            }
        }
        componentCallbacksC2867o.setFocusedView(null);
        componentCallbacksC2867o.performResume();
        this.f30962a.i(componentCallbacksC2867o, false);
        this.f30963b.i(componentCallbacksC2867o.mWho, null);
        componentCallbacksC2867o.mSavedFragmentState = null;
        componentCallbacksC2867o.mSavedViewState = null;
        componentCallbacksC2867o.mSavedViewRegistryState = null;
    }

    public final Bundle l() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f30964c;
        if (componentCallbacksC2867o.mState == -1 && (bundle = componentCallbacksC2867o.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new N(componentCallbacksC2867o));
        if (componentCallbacksC2867o.mState > -1) {
            Bundle bundle3 = new Bundle();
            componentCallbacksC2867o.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f30962a.j(componentCallbacksC2867o, bundle3, false);
            Bundle bundle4 = new Bundle();
            componentCallbacksC2867o.mSavedStateRegistryController.b(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleC0 = componentCallbacksC2867o.mChildFragmentManager.c0();
            if (!bundleC0.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleC0);
            }
            if (componentCallbacksC2867o.mView != null) {
                m();
            }
            SparseArray<Parcelable> sparseArray = componentCallbacksC2867o.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = componentCallbacksC2867o.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = componentCallbacksC2867o.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    public final void m() {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f30964c;
        if (componentCallbacksC2867o.mView == null) {
            return;
        }
        if (G.M(2)) {
            Objects.toString(componentCallbacksC2867o);
            Objects.toString(componentCallbacksC2867o.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        componentCallbacksC2867o.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            componentCallbacksC2867o.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        componentCallbacksC2867o.mViewLifecycleOwner.f31026f.b(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        componentCallbacksC2867o.mSavedViewRegistryState = bundle;
    }

    public O(A a10, Q q2, ClassLoader classLoader, C2875x c2875x, Bundle bundle) {
        this.f30962a = a10;
        this.f30963b = q2;
        ComponentCallbacksC2867o componentCallbacksC2867oA = ((N) bundle.getParcelable("state")).a(c2875x, classLoader);
        this.f30964c = componentCallbacksC2867oA;
        componentCallbacksC2867oA.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        componentCallbacksC2867oA.setArguments(bundle2);
        if (G.M(2)) {
            Objects.toString(componentCallbacksC2867oA);
        }
    }

    public O(A a10, Q q2, ComponentCallbacksC2867o componentCallbacksC2867o, Bundle bundle) {
        this.f30962a = a10;
        this.f30963b = q2;
        this.f30964c = componentCallbacksC2867o;
        componentCallbacksC2867o.mSavedViewState = null;
        componentCallbacksC2867o.mSavedViewRegistryState = null;
        componentCallbacksC2867o.mBackStackNesting = 0;
        componentCallbacksC2867o.mInLayout = false;
        componentCallbacksC2867o.mAdded = false;
        ComponentCallbacksC2867o componentCallbacksC2867o2 = componentCallbacksC2867o.mTarget;
        componentCallbacksC2867o.mTargetWho = componentCallbacksC2867o2 != null ? componentCallbacksC2867o2.mWho : null;
        componentCallbacksC2867o.mTarget = null;
        componentCallbacksC2867o.mSavedFragmentState = bundle;
        componentCallbacksC2867o.mArguments = bundle.getBundle("arguments");
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f30967a;

        public a(View view) {
            this.f30967a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            View view2 = this.f30967a;
            view2.removeOnAttachStateChangeListener(this);
            WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
            x2.E.c.b(view2);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }
}
