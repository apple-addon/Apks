package androidx.fragment.app;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9169g0;
import com.apple.android.music.R;
import com.apple.android.music.playback.model.PlaybackSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p138G8.C1592m;
import p195J3.C2446B;
import p460W2.C7386b;
import p460W2.C7396l;
import p460W2.C7397m;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: androidx.fragment.app.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8997O {

    /* JADX INFO: renamed from: a */
    public final C8978A f31422a;

    /* JADX INFO: renamed from: b */
    public final C8999Q f31423b;

    /* JADX INFO: renamed from: c */
    public final ComponentCallbacksC9028o f31424c;

    /* JADX INFO: renamed from: d */
    public boolean f31425d = false;

    /* JADX INFO: renamed from: e */
    public int f31426e = -1;

    /* JADX INFO: renamed from: androidx.fragment.app.O$b */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31428a;

        static {
            int[] iArr = new int[AbstractC9187u.b.values().length];
            f31428a = iArr;
            try {
                iArr[AbstractC9187u.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31428a[AbstractC9187u.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31428a[AbstractC9187u.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31428a[AbstractC9187u.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C8997O(C8978A c8978a, C8999Q c8999q, ComponentCallbacksC9028o componentCallbacksC9028o) {
        this.f31422a = c8978a;
        this.f31423b = c8999q;
        this.f31424c = componentCallbacksC9028o;
    }

    /* JADX INFO: renamed from: a */
    public final void m12244a() {
        View view;
        View view2;
        int iIndexOfChild = -1;
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31424c;
        ComponentCallbacksC9028o componentCallbacksC9028oM12150F = AbstractC8989G.m12150F(componentCallbacksC9028o.mContainer);
        ComponentCallbacksC9028o parentFragment = componentCallbacksC9028o.getParentFragment();
        if (componentCallbacksC9028oM12150F != null && !componentCallbacksC9028oM12150F.equals(parentFragment)) {
            int i10 = componentCallbacksC9028o.mContainerId;
            C7386b.b bVar = C7386b.f25058a;
            StringBuilder sb2 = new StringBuilder("Attempting to nest fragment ");
            sb2.append(componentCallbacksC9028o);
            sb2.append(" within the view of parent fragment ");
            sb2.append(componentCallbacksC9028oM12150F);
            sb2.append(" via container with ID ");
            C7386b.m9834b(new C7397m(componentCallbacksC9028o, C1592m.m2677b(i10, " without using parent's childFragmentManager", sb2)));
            C7386b.m9833a(componentCallbacksC9028o).getClass();
        }
        C8999Q c8999q = this.f31423b;
        c8999q.getClass();
        ViewGroup viewGroup = componentCallbacksC9028o.mContainer;
        if (viewGroup != null) {
            ArrayList<ComponentCallbacksC9028o> arrayList = c8999q.f31435a;
            int iIndexOf = arrayList.indexOf(componentCallbacksC9028o);
            for (int i11 = iIndexOf - 1; i11 >= 0; i11--) {
                ComponentCallbacksC9028o componentCallbacksC9028o2 = arrayList.get(i11);
                if (componentCallbacksC9028o2.mContainer == viewGroup && (view2 = componentCallbacksC9028o2.mView) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= arrayList.size()) {
                    break;
                }
                ComponentCallbacksC9028o componentCallbacksC9028o3 = arrayList.get(iIndexOf);
                if (componentCallbacksC9028o3.mContainer == viewGroup && (view = componentCallbacksC9028o3.mView) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        componentCallbacksC9028o.mContainer.addView(componentCallbacksC9028o.mView, iIndexOfChild);
    }

    /* JADX INFO: renamed from: b */
    public final void m12245b() {
        boolean zM12151M = AbstractC8989G.m12151M(3);
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31424c;
        if (zM12151M) {
            Objects.toString(componentCallbacksC9028o);
        }
        ComponentCallbacksC9028o componentCallbacksC9028o2 = componentCallbacksC9028o.mTarget;
        C8997O c8997o = null;
        C8999Q c8999q = this.f31423b;
        if (componentCallbacksC9028o2 != null) {
            C8997O c8997o2 = c8999q.f31436b.get(componentCallbacksC9028o2.mWho);
            if (c8997o2 == null) {
                throw new IllegalStateException("Fragment " + componentCallbacksC9028o + " declared target fragment " + componentCallbacksC9028o.mTarget + " that does not belong to this FragmentManager!");
            }
            componentCallbacksC9028o.mTargetWho = componentCallbacksC9028o.mTarget.mWho;
            componentCallbacksC9028o.mTarget = null;
            c8997o = c8997o2;
        } else {
            String str = componentCallbacksC9028o.mTargetWho;
            if (str != null && (c8997o = c8999q.f31436b.get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(componentCallbacksC9028o);
                sb2.append(" declared target fragment ");
                throw new IllegalStateException(C2446B.m3847a(sb2, componentCallbacksC9028o.mTargetWho, " that does not belong to this FragmentManager!"));
            }
        }
        if (c8997o != null) {
            c8997o.m12252i();
        }
        AbstractC8989G abstractC8989G = componentCallbacksC9028o.mFragmentManager;
        componentCallbacksC9028o.mHost = abstractC8989G.f31359v;
        componentCallbacksC9028o.mParentFragment = abstractC8989G.f31361x;
        C8978A c8978a = this.f31422a;
        c8978a.m12138g(componentCallbacksC9028o, false);
        componentCallbacksC9028o.performAttach();
        c8978a.m12133b(componentCallbacksC9028o, false);
    }

    /* JADX INFO: renamed from: c */
    public final int m12246c() {
        Object next;
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31424c;
        if (componentCallbacksC9028o.mFragmentManager == null) {
            return componentCallbacksC9028o.mState;
        }
        int iMin = this.f31426e;
        int i10 = b.f31428a[componentCallbacksC9028o.mMaxState.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i10 != 3) {
                iMin = i10 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        if (componentCallbacksC9028o.mFromLayout) {
            if (componentCallbacksC9028o.mInLayout) {
                iMin = Math.max(this.f31426e, 2);
                View view = componentCallbacksC9028o.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f31426e < 4 ? Math.min(iMin, componentCallbacksC9028o.mState) : Math.min(iMin, 1);
            }
        }
        if (!componentCallbacksC9028o.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = componentCallbacksC9028o.mContainer;
        AbstractC9015d0.b.a aVar = null;
        if (viewGroup != null) {
            AbstractC9015d0 abstractC9015d0M12309f = AbstractC9015d0.m12309f(viewGroup, componentCallbacksC9028o.getParentFragmentManager());
            abstractC9015d0M12309f.getClass();
            AbstractC9015d0.b bVarM12313d = abstractC9015d0M12309f.m12313d(componentCallbacksC9028o);
            AbstractC9015d0.b.a aVar2 = bVarM12313d != null ? bVarM12313d.f31521b : null;
            Iterator it = abstractC9015d0M12309f.f31516c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                AbstractC9015d0.b bVar = (AbstractC9015d0.b) next;
                if (C19981l.m26521c(bVar.f31522c, componentCallbacksC9028o) && !bVar.f31525f) {
                    break;
                }
            }
            AbstractC9015d0.b bVar2 = (AbstractC9015d0.b) next;
            aVar = bVar2 != null ? bVar2.f31521b : null;
            int i11 = aVar2 == null ? -1 : AbstractC9015d0.c.f31529a[aVar2.ordinal()];
            if (i11 != -1 && i11 != 1) {
                aVar = aVar2;
            }
        }
        if (aVar == AbstractC9015d0.b.a.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (aVar == AbstractC9015d0.b.a.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else if (componentCallbacksC9028o.mRemoving) {
            iMin = componentCallbacksC9028o.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (componentCallbacksC9028o.mDeferStart && componentCallbacksC9028o.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (AbstractC8989G.m12151M(2)) {
            Objects.toString(componentCallbacksC9028o);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: d */
    public final void m12247d() {
        String resourceName;
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31424c;
        if (componentCallbacksC9028o.mFromLayout) {
            return;
        }
        if (AbstractC8989G.m12151M(3)) {
            Objects.toString(componentCallbacksC9028o);
        }
        Bundle bundle = componentCallbacksC9028o.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = componentCallbacksC9028o.performGetLayoutInflater(bundle2);
        ViewGroup viewGroup2 = componentCallbacksC9028o.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i10 = componentCallbacksC9028o.mContainerId;
            if (i10 != 0) {
                if (i10 == -1) {
                    throw new IllegalArgumentException(C0001b.m4d("Cannot create fragment ", componentCallbacksC9028o, " for a container view with no id"));
                }
                viewGroup = (ViewGroup) componentCallbacksC9028o.mFragmentManager.f31360w.mo12146c(i10);
                if (viewGroup == null) {
                    if (!componentCallbacksC9028o.mRestored) {
                        try {
                            resourceName = componentCallbacksC9028o.getResources().getResourceName(componentCallbacksC9028o.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = PlaybackSource.UNKNOWN;
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(componentCallbacksC9028o.mContainerId) + " (" + resourceName + ") for fragment " + componentCallbacksC9028o);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    C7386b.b bVar = C7386b.f25058a;
                    C7386b.m9834b(new C7396l(componentCallbacksC9028o, "Attempting to add fragment " + componentCallbacksC9028o + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    C7386b.m9833a(componentCallbacksC9028o).getClass();
                }
            }
        }
        componentCallbacksC9028o.mContainer = viewGroup;
        componentCallbacksC9028o.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle2);
        if (componentCallbacksC9028o.mView != null) {
            if (AbstractC8989G.m12151M(3)) {
                Objects.toString(componentCallbacksC9028o);
            }
            componentCallbacksC9028o.mView.setSaveFromParentEnabled(false);
            componentCallbacksC9028o.mView.setTag(R.id.fragment_container_view_tag, componentCallbacksC9028o);
            if (viewGroup != null) {
                m12244a();
            }
            if (componentCallbacksC9028o.mHidden) {
                componentCallbacksC9028o.mView.setVisibility(8);
            }
            View view = componentCallbacksC9028o.mView;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (view.isAttachedToWindow()) {
                C24861E.c.m30931b(componentCallbacksC9028o.mView);
            } else {
                View view2 = componentCallbacksC9028o.mView;
                view2.addOnAttachStateChangeListener(new a(view2));
            }
            componentCallbacksC9028o.performViewCreated();
            this.f31422a.m12144m(componentCallbacksC9028o, componentCallbacksC9028o.mView, bundle2, false);
            int visibility = componentCallbacksC9028o.mView.getVisibility();
            componentCallbacksC9028o.setPostOnViewCreatedAlpha(componentCallbacksC9028o.mView.getAlpha());
            if (componentCallbacksC9028o.mContainer != null && visibility == 0) {
                View viewFindFocus = componentCallbacksC9028o.mView.findFocus();
                if (viewFindFocus != null) {
                    componentCallbacksC9028o.setFocusedView(viewFindFocus);
                    if (AbstractC8989G.m12151M(2)) {
                        viewFindFocus.toString();
                        Objects.toString(componentCallbacksC9028o);
                    }
                }
                componentCallbacksC9028o.mView.setAlpha(0.0f);
            }
        }
        componentCallbacksC9028o.mState = 2;
    }

    /* JADX INFO: renamed from: e */
    public final void m12248e() {
        ComponentCallbacksC9028o componentCallbacksC9028oM12258b;
        boolean zM12151M = AbstractC8989G.m12151M(3);
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31424c;
        if (zM12151M) {
            Objects.toString(componentCallbacksC9028o);
        }
        boolean zIsChangingConfigurations = true;
        boolean z10 = componentCallbacksC9028o.mRemoving && !componentCallbacksC9028o.isInBackStack();
        C8999Q c8999q = this.f31423b;
        if (z10 && !componentCallbacksC9028o.mBeingSaved) {
            c8999q.m12265i(componentCallbacksC9028o.mWho, null);
        }
        if (!z10) {
            C8992J c8992j = c8999q.f31438d;
            if (!((c8992j.f31398a.containsKey(componentCallbacksC9028o.mWho) && c8992j.f31401d) ? c8992j.f31402e : true)) {
                String str = componentCallbacksC9028o.mTargetWho;
                if (str != null && (componentCallbacksC9028oM12258b = c8999q.m12258b(str)) != null && componentCallbacksC9028oM12258b.mRetainInstance) {
                    componentCallbacksC9028o.mTarget = componentCallbacksC9028oM12258b;
                }
                componentCallbacksC9028o.mState = 0;
                return;
            }
        }
        AbstractC9038y<?> abstractC9038y = componentCallbacksC9028o.mHost;
        if (abstractC9038y instanceof InterfaceC9169g0) {
            zIsChangingConfigurations = c8999q.f31438d.f31402e;
        } else {
            ActivityC9033t activityC9033t = abstractC9038y.f31623b;
            if (activityC9033t != null) {
                zIsChangingConfigurations = true ^ activityC9033t.isChangingConfigurations();
            }
        }
        if ((z10 && !componentCallbacksC9028o.mBeingSaved) || zIsChangingConfigurations) {
            C8992J c8992j2 = c8999q.f31438d;
            c8992j2.getClass();
            if (AbstractC8989G.m12151M(3)) {
                Objects.toString(componentCallbacksC9028o);
            }
            c8992j2.m12232b(componentCallbacksC9028o.mWho, false);
        }
        componentCallbacksC9028o.performDestroy();
        this.f31422a.m12135d(componentCallbacksC9028o, false);
        for (C8997O c8997o : c8999q.m12260d()) {
            if (c8997o != null) {
                String str2 = componentCallbacksC9028o.mWho;
                ComponentCallbacksC9028o componentCallbacksC9028o2 = c8997o.f31424c;
                if (str2.equals(componentCallbacksC9028o2.mTargetWho)) {
                    componentCallbacksC9028o2.mTarget = componentCallbacksC9028o;
                    componentCallbacksC9028o2.mTargetWho = null;
                }
            }
        }
        String str3 = componentCallbacksC9028o.mTargetWho;
        if (str3 != null) {
            componentCallbacksC9028o.mTarget = c8999q.m12258b(str3);
        }
        c8999q.m12264h(this);
    }

    /* JADX INFO: renamed from: f */
    public final void m12249f() {
        View view;
        boolean zM12151M = AbstractC8989G.m12151M(3);
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31424c;
        if (zM12151M) {
            Objects.toString(componentCallbacksC9028o);
        }
        ViewGroup viewGroup = componentCallbacksC9028o.mContainer;
        if (viewGroup != null && (view = componentCallbacksC9028o.mView) != null) {
            viewGroup.removeView(view);
        }
        componentCallbacksC9028o.performDestroyView();
        this.f31422a.m12145n(componentCallbacksC9028o, false);
        componentCallbacksC9028o.mContainer = null;
        componentCallbacksC9028o.mView = null;
        componentCallbacksC9028o.mViewLifecycleOwner = null;
        componentCallbacksC9028o.mViewLifecycleOwnerLiveData.setValue(null);
        componentCallbacksC9028o.mInLayout = false;
    }

    /* JADX INFO: renamed from: g */
    public final void m12250g() {
        boolean zM12151M = AbstractC8989G.m12151M(3);
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31424c;
        if (zM12151M) {
            Objects.toString(componentCallbacksC9028o);
        }
        componentCallbacksC9028o.performDetach();
        this.f31422a.m12136e(componentCallbacksC9028o, false);
        componentCallbacksC9028o.mState = -1;
        componentCallbacksC9028o.mHost = null;
        componentCallbacksC9028o.mParentFragment = null;
        componentCallbacksC9028o.mFragmentManager = null;
        if (!componentCallbacksC9028o.mRemoving || componentCallbacksC9028o.isInBackStack()) {
            C8992J c8992j = this.f31423b.f31438d;
            if (!((c8992j.f31398a.containsKey(componentCallbacksC9028o.mWho) && c8992j.f31401d) ? c8992j.f31402e : true)) {
                return;
            }
        }
        if (AbstractC8989G.m12151M(3)) {
            Objects.toString(componentCallbacksC9028o);
        }
        componentCallbacksC9028o.initState();
    }

    /* JADX INFO: renamed from: h */
    public final void m12251h() {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31424c;
        if (componentCallbacksC9028o.mFromLayout && componentCallbacksC9028o.mInLayout && !componentCallbacksC9028o.mPerformedCreateView) {
            if (AbstractC8989G.m12151M(3)) {
                Objects.toString(componentCallbacksC9028o);
            }
            Bundle bundle = componentCallbacksC9028o.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            componentCallbacksC9028o.performCreateView(componentCallbacksC9028o.performGetLayoutInflater(bundle2), null, bundle2);
            View view = componentCallbacksC9028o.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                componentCallbacksC9028o.mView.setTag(R.id.fragment_container_view_tag, componentCallbacksC9028o);
                if (componentCallbacksC9028o.mHidden) {
                    componentCallbacksC9028o.mView.setVisibility(8);
                }
                componentCallbacksC9028o.performViewCreated();
                this.f31422a.m12144m(componentCallbacksC9028o, componentCallbacksC9028o.mView, bundle2, false);
                componentCallbacksC9028o.mState = 2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m12252i() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Bundle bundle;
        ViewGroup viewGroup3;
        boolean z10 = this.f31425d;
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31424c;
        if (z10) {
            if (AbstractC8989G.m12151M(2)) {
                Objects.toString(componentCallbacksC9028o);
                return;
            }
            return;
        }
        try {
            this.f31425d = true;
            boolean z11 = false;
            while (true) {
                int iM12246c = m12246c();
                int i10 = componentCallbacksC9028o.mState;
                C8999Q c8999q = this.f31423b;
                if (iM12246c == i10) {
                    if (!z11 && i10 == -1 && componentCallbacksC9028o.mRemoving && !componentCallbacksC9028o.isInBackStack() && !componentCallbacksC9028o.mBeingSaved) {
                        if (AbstractC8989G.m12151M(3)) {
                            Objects.toString(componentCallbacksC9028o);
                        }
                        C8992J c8992j = c8999q.f31438d;
                        c8992j.getClass();
                        if (AbstractC8989G.m12151M(3)) {
                            Objects.toString(componentCallbacksC9028o);
                        }
                        c8992j.m12232b(componentCallbacksC9028o.mWho, true);
                        c8999q.m12264h(this);
                        if (AbstractC8989G.m12151M(3)) {
                            Objects.toString(componentCallbacksC9028o);
                        }
                        componentCallbacksC9028o.initState();
                    }
                    if (componentCallbacksC9028o.mHiddenChanged) {
                        if (componentCallbacksC9028o.mView != null && (viewGroup = componentCallbacksC9028o.mContainer) != null) {
                            AbstractC9015d0 abstractC9015d0M12309f = AbstractC9015d0.m12309f(viewGroup, componentCallbacksC9028o.getParentFragmentManager());
                            if (componentCallbacksC9028o.mHidden) {
                                abstractC9015d0M12309f.getClass();
                                if (AbstractC8989G.m12151M(2)) {
                                    Objects.toString(componentCallbacksC9028o);
                                }
                                abstractC9015d0M12309f.m12310a(AbstractC9015d0.b.EnumC26089b.GONE, AbstractC9015d0.b.a.NONE, this);
                            } else {
                                abstractC9015d0M12309f.getClass();
                                if (AbstractC8989G.m12151M(2)) {
                                    Objects.toString(componentCallbacksC9028o);
                                }
                                abstractC9015d0M12309f.m12310a(AbstractC9015d0.b.EnumC26089b.VISIBLE, AbstractC9015d0.b.a.NONE, this);
                            }
                        }
                        AbstractC8989G abstractC8989G = componentCallbacksC9028o.mFragmentManager;
                        if (abstractC8989G != null && componentCallbacksC9028o.mAdded && AbstractC8989G.m12152N(componentCallbacksC9028o)) {
                            abstractC8989G.f31328F = true;
                        }
                        componentCallbacksC9028o.mHiddenChanged = false;
                        componentCallbacksC9028o.onHiddenChanged(componentCallbacksC9028o.mHidden);
                        componentCallbacksC9028o.mChildFragmentManager.m12203o();
                    }
                    return;
                }
                C8978A c8978a = this.f31422a;
                if (iM12246c > i10) {
                    switch (i10 + 1) {
                        case 0:
                            m12245b();
                            break;
                        case 1:
                            if (AbstractC8989G.m12151M(3)) {
                                Objects.toString(componentCallbacksC9028o);
                            }
                            Bundle bundle2 = componentCallbacksC9028o.mSavedFragmentState;
                            bundle = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
                            if (!componentCallbacksC9028o.mIsCreated) {
                                c8978a.m12139h(false);
                                componentCallbacksC9028o.performCreate(bundle);
                                c8978a.m12134c(componentCallbacksC9028o, bundle, false);
                            } else {
                                componentCallbacksC9028o.mState = 1;
                                componentCallbacksC9028o.restoreChildFragmentState();
                            }
                            break;
                        case 2:
                            m12251h();
                            m12247d();
                            break;
                        case 3:
                            if (AbstractC8989G.m12151M(3)) {
                                Objects.toString(componentCallbacksC9028o);
                            }
                            Bundle bundle3 = componentCallbacksC9028o.mSavedFragmentState;
                            bundle = bundle3 != null ? bundle3.getBundle("savedInstanceState") : null;
                            componentCallbacksC9028o.performActivityCreated(bundle);
                            c8978a.m12132a(componentCallbacksC9028o, bundle, false);
                            break;
                        case 4:
                            if (componentCallbacksC9028o.mView != null && (viewGroup3 = componentCallbacksC9028o.mContainer) != null) {
                                AbstractC9015d0 abstractC9015d0M12309f2 = AbstractC9015d0.m12309f(viewGroup3, componentCallbacksC9028o.getParentFragmentManager());
                                int visibility = componentCallbacksC9028o.mView.getVisibility();
                                AbstractC9015d0.b.EnumC26089b.Companion.getClass();
                                AbstractC9015d0.b.EnumC26089b finalState = AbstractC9015d0.b.EnumC26089b.a.m12323b(visibility);
                                abstractC9015d0M12309f2.getClass();
                                C19981l.m26525g(finalState, "finalState");
                                if (AbstractC8989G.m12151M(2)) {
                                    Objects.toString(componentCallbacksC9028o);
                                }
                                abstractC9015d0M12309f2.m12310a(finalState, AbstractC9015d0.b.a.ADDING, this);
                            }
                            componentCallbacksC9028o.mState = 4;
                            break;
                        case 5:
                            if (AbstractC8989G.m12151M(3)) {
                                Objects.toString(componentCallbacksC9028o);
                            }
                            componentCallbacksC9028o.performStart();
                            c8978a.m12142k(componentCallbacksC9028o, false);
                            break;
                        case 6:
                            componentCallbacksC9028o.mState = 6;
                            break;
                        case 7:
                            m12254k();
                            break;
                    }
                } else {
                    switch (i10 - 1) {
                        case -1:
                            m12250g();
                            break;
                        case 0:
                            if (componentCallbacksC9028o.mBeingSaved) {
                                if (c8999q.f31437c.get(componentCallbacksC9028o.mWho) == null) {
                                    c8999q.m12265i(componentCallbacksC9028o.mWho, m12255l());
                                }
                            }
                            m12248e();
                            break;
                        case 1:
                            m12249f();
                            componentCallbacksC9028o.mState = 1;
                            break;
                        case 2:
                            componentCallbacksC9028o.mInLayout = false;
                            componentCallbacksC9028o.mState = 2;
                            break;
                        case 3:
                            if (AbstractC8989G.m12151M(3)) {
                                Objects.toString(componentCallbacksC9028o);
                            }
                            if (componentCallbacksC9028o.mBeingSaved) {
                                c8999q.m12265i(componentCallbacksC9028o.mWho, m12255l());
                            } else if (componentCallbacksC9028o.mView != null && componentCallbacksC9028o.mSavedViewState == null) {
                                m12256m();
                            }
                            if (componentCallbacksC9028o.mView != null && (viewGroup2 = componentCallbacksC9028o.mContainer) != null) {
                                AbstractC9015d0 abstractC9015d0M12309f3 = AbstractC9015d0.m12309f(viewGroup2, componentCallbacksC9028o.getParentFragmentManager());
                                abstractC9015d0M12309f3.getClass();
                                if (AbstractC8989G.m12151M(2)) {
                                    Objects.toString(componentCallbacksC9028o);
                                }
                                abstractC9015d0M12309f3.m12310a(AbstractC9015d0.b.EnumC26089b.REMOVED, AbstractC9015d0.b.a.REMOVING, this);
                            }
                            componentCallbacksC9028o.mState = 3;
                            break;
                        case 4:
                            if (AbstractC8989G.m12151M(3)) {
                                Objects.toString(componentCallbacksC9028o);
                            }
                            componentCallbacksC9028o.performStop();
                            c8978a.m12143l(componentCallbacksC9028o, false);
                            break;
                        case 5:
                            componentCallbacksC9028o.mState = 5;
                            break;
                        case 6:
                            if (AbstractC8989G.m12151M(3)) {
                                Objects.toString(componentCallbacksC9028o);
                            }
                            componentCallbacksC9028o.performPause();
                            c8978a.m12137f(componentCallbacksC9028o, false);
                            break;
                    }
                }
                z11 = true;
            }
        } finally {
            this.f31425d = false;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m12253j(ClassLoader classLoader) {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31424c;
        Bundle bundle = componentCallbacksC9028o.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (componentCallbacksC9028o.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            componentCallbacksC9028o.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        componentCallbacksC9028o.mSavedViewState = componentCallbacksC9028o.mSavedFragmentState.getSparseParcelableArray("viewState");
        componentCallbacksC9028o.mSavedViewRegistryState = componentCallbacksC9028o.mSavedFragmentState.getBundle("viewRegistryState");
        C8996N c8996n = (C8996N) componentCallbacksC9028o.mSavedFragmentState.getParcelable("state");
        if (c8996n != null) {
            componentCallbacksC9028o.mTargetWho = c8996n.f31420x;
            componentCallbacksC9028o.mTargetRequestCode = c8996n.f31421y;
            Boolean bool = componentCallbacksC9028o.mSavedUserVisibleHint;
            if (bool != null) {
                componentCallbacksC9028o.mUserVisibleHint = bool.booleanValue();
                componentCallbacksC9028o.mSavedUserVisibleHint = null;
            } else {
                componentCallbacksC9028o.mUserVisibleHint = c8996n.f31408H;
            }
        }
        if (componentCallbacksC9028o.mUserVisibleHint) {
            return;
        }
        componentCallbacksC9028o.mDeferStart = true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    /* JADX INFO: renamed from: k */
    public final void m12254k() {
        boolean zM12151M = AbstractC8989G.m12151M(3);
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31424c;
        if (zM12151M) {
            Objects.toString(componentCallbacksC9028o);
        }
        View focusedView = componentCallbacksC9028o.getFocusedView();
        if (focusedView != null) {
            if (focusedView == componentCallbacksC9028o.mView) {
                focusedView.requestFocus();
                if (AbstractC8989G.m12151M(2)) {
                    focusedView.toString();
                    Objects.toString(componentCallbacksC9028o);
                    Objects.toString(componentCallbacksC9028o.mView.findFocus());
                }
            } else {
                ViewParent parent = focusedView.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == componentCallbacksC9028o.mView) {
                            break;
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
                focusedView.requestFocus();
                if (AbstractC8989G.m12151M(2)) {
                    focusedView.toString();
                    Objects.toString(componentCallbacksC9028o);
                    Objects.toString(componentCallbacksC9028o.mView.findFocus());
                }
            }
        }
        componentCallbacksC9028o.setFocusedView(null);
        componentCallbacksC9028o.performResume();
        this.f31422a.m12140i(componentCallbacksC9028o, false);
        this.f31423b.m12265i(componentCallbacksC9028o.mWho, null);
        componentCallbacksC9028o.mSavedFragmentState = null;
        componentCallbacksC9028o.mSavedViewState = null;
        componentCallbacksC9028o.mSavedViewRegistryState = null;
    }

    /* JADX INFO: renamed from: l */
    public final Bundle m12255l() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31424c;
        if (componentCallbacksC9028o.mState == -1 && (bundle = componentCallbacksC9028o.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new C8996N(componentCallbacksC9028o));
        if (componentCallbacksC9028o.mState > -1) {
            Bundle bundle3 = new Bundle();
            componentCallbacksC9028o.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f31422a.m12141j(componentCallbacksC9028o, bundle3, false);
            Bundle bundle4 = new Bundle();
            componentCallbacksC9028o.mSavedStateRegistryController.m26263b(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleM12181c0 = componentCallbacksC9028o.mChildFragmentManager.m12181c0();
            if (!bundleM12181c0.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleM12181c0);
            }
            if (componentCallbacksC9028o.mView != null) {
                m12256m();
            }
            SparseArray<Parcelable> sparseArray = componentCallbacksC9028o.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = componentCallbacksC9028o.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = componentCallbacksC9028o.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: m */
    public final void m12256m() {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31424c;
        if (componentCallbacksC9028o.mView == null) {
            return;
        }
        if (AbstractC8989G.m12151M(2)) {
            Objects.toString(componentCallbacksC9028o);
            Objects.toString(componentCallbacksC9028o.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        componentCallbacksC9028o.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            componentCallbacksC9028o.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        componentCallbacksC9028o.mViewLifecycleOwner.f31487f.m26263b(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        componentCallbacksC9028o.mSavedViewRegistryState = bundle;
    }

    public C8997O(C8978A c8978a, C8999Q c8999q, ClassLoader classLoader, C9037x c9037x, Bundle bundle) {
        this.f31422a = c8978a;
        this.f31423b = c8999q;
        ComponentCallbacksC9028o componentCallbacksC9028oM12243a = ((C8996N) bundle.getParcelable("state")).m12243a(c9037x, classLoader);
        this.f31424c = componentCallbacksC9028oM12243a;
        componentCallbacksC9028oM12243a.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        componentCallbacksC9028oM12243a.setArguments(bundle2);
        if (AbstractC8989G.m12151M(2)) {
            Objects.toString(componentCallbacksC9028oM12243a);
        }
    }

    public C8997O(C8978A c8978a, C8999Q c8999q, ComponentCallbacksC9028o componentCallbacksC9028o, Bundle bundle) {
        this.f31422a = c8978a;
        this.f31423b = c8999q;
        this.f31424c = componentCallbacksC9028o;
        componentCallbacksC9028o.mSavedViewState = null;
        componentCallbacksC9028o.mSavedViewRegistryState = null;
        componentCallbacksC9028o.mBackStackNesting = 0;
        componentCallbacksC9028o.mInLayout = false;
        componentCallbacksC9028o.mAdded = false;
        ComponentCallbacksC9028o componentCallbacksC9028o2 = componentCallbacksC9028o.mTarget;
        componentCallbacksC9028o.mTargetWho = componentCallbacksC9028o2 != null ? componentCallbacksC9028o2.mWho : null;
        componentCallbacksC9028o.mTarget = null;
        componentCallbacksC9028o.mSavedFragmentState = bundle;
        componentCallbacksC9028o.mArguments = bundle.getBundle("arguments");
    }

    /* JADX INFO: renamed from: androidx.fragment.app.O$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f31427a;

        public a(View view) {
            this.f31427a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            View view2 = this.f31427a;
            view2.removeOnAttachStateChangeListener(this);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24861E.c.m30931b(view2);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }
}
