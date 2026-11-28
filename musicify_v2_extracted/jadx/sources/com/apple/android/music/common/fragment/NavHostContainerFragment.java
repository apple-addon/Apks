package com.apple.android.music.common.fragment;

import Nj.C1699g;
import O4.H;
import O4.J;
import O4.K;
import O4.T;
import Qj.l0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.G;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.navigation.fragment.FragmentNavigator;
import androidx.navigation.fragment.NavHostFragment;
import com.apple.android.music.R;
import com.apple.android.music.common.EnumC3570z;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Metadata;
import p338q8.T4;
import p468x2.C6766j;
import p468x2.InterfaceC6767k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/fragment/NavHostContainerFragment;", "Landroidx/fragment/app/o;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NavHostContainerFragment extends ComponentCallbacksC2867o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public M9.d f41507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EnumC3570z f41508b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41509a;

        static {
            int[] iArr = new int[EnumC3570z.values().length];
            try {
                iArr[EnumC3570z.HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3570z.NEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3570z.RADIO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC3570z.LIBRARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC3570z.SEARCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f41509a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC6767k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ J f41511b;

        public b(J j10) {
            this.f41511b = j10;
        }

        @Override // p468x2.InterfaceC6767k
        public final boolean c(MenuItem menuItem) {
            kotlin.jvm.internal.l.g(menuItem, "menuItem");
            if (NavHostContainerFragment.this.isHidden() || menuItem.getItemId() != 16908332) {
                return false;
            }
            return this.f41511b.f();
        }

        @Override // p468x2.InterfaceC6767k
        public final void d(Menu menu, MenuInflater menuInflater) {
            kotlin.jvm.internal.l.g(menu, "menu");
            kotlin.jvm.internal.l.g(menuInflater, "menuInflater");
        }
    }

    @SuppressLint({"RestrictedApi"})
    public final void d1(J j10, boolean z10) {
        l0 l0Var = j10.f14735b.f16896h;
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new y(l0Var, this, z10, null), 3);
    }

    public final boolean e1(M9.d dVar) {
        ComponentCallbacksC2867o componentCallbacksC2867oD = getChildFragmentManager().D(R.id.nested_nav_host_fragment);
        NavHostFragment navHostFragment = componentCallbacksC2867oD instanceof NavHostFragment ? (NavHostFragment) componentCallbacksC2867oD : null;
        J jD1 = navHostFragment != null ? navHostFragment.d1() : null;
        if (jD1 == null) {
            return false;
        }
        jD1.h(dVar);
        return true;
    }

    public final M9.d f1(J j10, H h3) {
        ActivityC2871t activity = getActivity();
        MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
        DrawerLayout drawerLayoutF1 = mainActivity != null ? mainActivity.f1() : null;
        x xVar = new x(this, 0, j10);
        HashSet hashSet = new HashSet();
        int i10 = H.f14643h;
        hashSet.add(Integer.valueOf(H.a.a(h3).f14633b.f16919e));
        S4.a aVar = new S4.a(hashSet, drawerLayoutF1, new z(xVar));
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        M9.d dVar = new M9.d(activityC2871tRequireActivity, aVar);
        j10.a(dVar);
        return dVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [x2.i] */
    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        J jD1;
        EnumC3570z enumC3570z;
        H hB;
        K kC;
        K kC2;
        int i10;
        G childFragmentManager;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        T4 t9 = (T4) androidx.databinding.g.d(inflater, R.layout.fragment_nav_host_container, viewGroup, false, androidx.databinding.g.f30585b);
        ComponentCallbacksC2867o componentCallbacksC2867oD = getChildFragmentManager().D(R.id.nested_nav_host_fragment);
        NavHostFragment navHostFragment = componentCallbacksC2867oD instanceof NavHostFragment ? (NavHostFragment) componentCallbacksC2867oD : null;
        ActivityC2871t activity = getActivity();
        TopNavigationActivity topNavigationActivity = activity instanceof TopNavigationActivity ? (TopNavigationActivity) activity : null;
        if (topNavigationActivity != null && navHostFragment != null && (childFragmentManager = navHostFragment.getChildFragmentManager()) != null) {
            childFragmentManager.Y(topNavigationActivity.f41299Y0, true);
        }
        if (navHostFragment == null || (jD1 = navHostFragment.d1()) == null) {
            jD1 = null;
        } else {
            R4.m mVar = jD1.f14735b;
            T t10 = mVar.f16906s;
            t10.getClass();
            if (!(((FragmentNavigator) t10.b(T.a.a(FragmentNavigator.class))) instanceof M9.n)) {
                Context contextRequireContext = requireContext();
                kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                G childFragmentManager2 = navHostFragment.getChildFragmentManager();
                kotlin.jvm.internal.l.f(childFragmentManager2, "getChildFragmentManager(...)");
                mVar.f16906s.a(new M9.n(contextRequireContext, childFragmentManager2));
            }
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            M9.p.f12358a.getClass();
            enumC3570z = (EnumC3570z) ExtensionsKt.l(arguments, M9.p.f12361d, EnumC3570z.class);
        } else {
            enumC3570z = null;
        }
        this.f41508b = enumC3570z;
        if (jD1 == null || (kC2 = jD1.c()) == null) {
            hB = null;
        } else {
            EnumC3570z enumC3570z2 = this.f41508b;
            int i11 = enumC3570z2 == null ? -1 : a.f41509a[enumC3570z2.ordinal()];
            if (i11 == 1) {
                i10 = R.navigation.home_navigation;
            } else if (i11 == 2) {
                i10 = R.navigation.new_navigation;
            } else if (i11 == 3) {
                i10 = R.navigation.radio_navigation;
            } else if (i11 == 4) {
                i10 = R.navigation.library_navigation;
            } else {
                if (i11 != 5) {
                    throw new IllegalArgumentException("Unrecognized BottomTab: " + this.f41508b);
                }
                i10 = R.navigation.search_navigation;
            }
            hB = kC2.b(i10);
        }
        if (jD1 != null && (kC = jD1.c()) != null) {
            H hB2 = kC.b(R.navigation.nav_graph);
            if (hB != null) {
                hB.u(hB2);
            }
        }
        if (hB == null) {
            throw new IllegalStateException("BottomTab: " + this.f41508b + "   Unable to inflate nav graph. Something is very wrong!");
        }
        jD1.f14735b.r(hB, getArguments());
        d1(jD1, false);
        if (!isHidden()) {
            this.f41507a = f1(jD1, hB);
        }
        ActivityC2871t activity2 = getActivity();
        if (activity2 != null) {
            final b bVar = new b(jD1);
            C viewLifecycleOwner = getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            final C6766j c6766j = activity2.f57006c;
            c6766j.f82868b.add(bVar);
            c6766j.f82867a.run();
            AbstractC2922u lifecycle = viewLifecycleOwner.getLifecycle();
            HashMap map = c6766j.f82869c;
            C6766j.a aVar = (C6766j.a) map.remove(bVar);
            if (aVar != null) {
                aVar.f82870a.d(aVar.f82871b);
                aVar.f82871b = null;
            }
            map.put(bVar, new C6766j.a(lifecycle, new androidx.lifecycle.A() { // from class: x2.i
                @Override // androidx.lifecycle.A
                public final void i(C c10, AbstractC2922u.a aVar2) {
                    C6766j c6766j2 = c6766j;
                    c6766j2.getClass();
                    if (aVar2 == AbstractC2922u.a.ON_DESTROY) {
                        c6766j2.a(bVar);
                    }
                }
            }));
        }
        View view = t9.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        M9.d dVar = this.f41507a;
        if (kotlin.jvm.internal.l.c(dVar != null ? Boolean.valueOf(e1(dVar)) : null, Boolean.TRUE)) {
            this.f41507a = null;
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (z10) {
            M9.d dVar = this.f41507a;
            if (kotlin.jvm.internal.l.c(dVar != null ? Boolean.valueOf(e1(dVar)) : null, Boolean.TRUE)) {
                this.f41507a = null;
                return;
            }
            return;
        }
        ComponentCallbacksC2867o componentCallbacksC2867oD = getChildFragmentManager().D(R.id.nested_nav_host_fragment);
        NavHostFragment navHostFragment = componentCallbacksC2867oD instanceof NavHostFragment ? (NavHostFragment) componentCallbacksC2867oD : null;
        J jD1 = navHostFragment != null ? navHostFragment.d1() : null;
        H hG = jD1 != null ? jD1.f14735b.g() : null;
        if (hG != null) {
            this.f41507a = f1(jD1, hG);
            d1(jD1, true);
        }
    }
}
