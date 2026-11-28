package com.apple.android.music.common.fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import androidx.navigation.fragment.FragmentNavigator;
import androidx.navigation.fragment.NavHostFragment;
import com.apple.android.music.R;
import com.apple.android.music.common.EnumC12179z;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p262M9.C3659d;
import p262M9.C3669n;
import p262M9.C3671p;
import p292Nj.C4101g;
import p298O4.C4351H;
import p298O4.C4353J;
import p298O4.C4354K;
import p298O4.C4362T;
import p355Qj.C4875l0;
import p361R4.C5016m;
import p382S4.C5732a;
import p829q8.AbstractC22196T4;
import p943x2.C24888j;
import p943x2.InterfaceC24889k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/common/fragment/NavHostContainerFragment;", "Landroidx/fragment/app/o;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NavHostContainerFragment extends ComponentCallbacksC9028o {

    /* JADX INFO: renamed from: a */
    public C3659d f42700a;

    /* JADX INFO: renamed from: b */
    public EnumC12179z f42701b;

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.NavHostContainerFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C11878a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f42702a;

        static {
            int[] iArr = new int[EnumC12179z.values().length];
            try {
                iArr[EnumC12179z.HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12179z.NEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC12179z.RADIO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC12179z.LIBRARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC12179z.SEARCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f42702a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.NavHostContainerFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11879b implements InterfaceC24889k {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4353J f42704b;

        public C11879b(C4353J c4353j) {
            this.f42704b = c4353j;
        }

        @Override // p943x2.InterfaceC24889k
        /* JADX INFO: renamed from: c */
        public final boolean mo12217c(MenuItem menuItem) {
            C19981l.m26525g(menuItem, "menuItem");
            if (NavHostContainerFragment.this.isHidden() || menuItem.getItemId() != 16908332) {
                return false;
            }
            return this.f42704b.m6721f();
        }

        @Override // p943x2.InterfaceC24889k
        /* JADX INFO: renamed from: d */
        public final void mo12218d(Menu menu, MenuInflater menuInflater) {
            C19981l.m26525g(menu, "menu");
            C19981l.m26525g(menuInflater, "menuInflater");
        }
    }

    @SuppressLint({"RestrictedApi"})
    /* JADX INFO: renamed from: d1 */
    public final void m16038d1(C4353J c4353j, boolean z10) {
        C4875l0 c4875l0 = c4353j.f14923b.f17110h;
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C11907y(c4875l0, this, z10, null), 3);
    }

    /* JADX INFO: renamed from: e1 */
    public final boolean m16039e1(C3659d c3659d) {
        ComponentCallbacksC9028o componentCallbacksC9028oM12157D = getChildFragmentManager().m12157D(R.id.nested_nav_host_fragment);
        NavHostFragment navHostFragment = componentCallbacksC9028oM12157D instanceof NavHostFragment ? (NavHostFragment) componentCallbacksC9028oM12157D : null;
        C4353J c4353jM13112d1 = navHostFragment != null ? navHostFragment.m13112d1() : null;
        if (c4353jM13112d1 == null) {
            return false;
        }
        c4353jM13112d1.m6723h(c3659d);
        return true;
    }

    /* JADX INFO: renamed from: f1 */
    public final C3659d m16040f1(C4353J c4353j, C4351H c4351h) {
        ActivityC9033t activity = getActivity();
        MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
        DrawerLayout drawerLayoutM15794f1 = mainActivity != null ? mainActivity.m15794f1() : null;
        C11906x c11906x = new C11906x(this, 0, c4353j);
        HashSet hashSet = new HashSet();
        int i10 = C4351H.f14830h;
        hashSet.add(Integer.valueOf(C4351H.a.m6674a(c4351h).f14820b.f17135e));
        C5732a c5732a = new C5732a(hashSet, drawerLayoutM15794f1, new C11908z(c11906x));
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        C3659d c3659d = new C3659d(activityC9033tRequireActivity, c5732a);
        c4353j.m6716a(c3659d);
        return c3659d;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [x2.i] */
    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C4353J c4353jM13112d1;
        EnumC12179z enumC12179z;
        C4351H c4351hM6677b;
        C4354K c4354kM6718c;
        C4354K c4354kM6718c2;
        int i10;
        AbstractC8989G childFragmentManager;
        C19981l.m26525g(inflater, "inflater");
        AbstractC22196T4 abstractC22196T4 = (AbstractC22196T4) C8878g.m11715d(inflater, R.layout.fragment_nav_host_container, viewGroup, false, C8878g.f31039b);
        ComponentCallbacksC9028o componentCallbacksC9028oM12157D = getChildFragmentManager().m12157D(R.id.nested_nav_host_fragment);
        NavHostFragment navHostFragment = componentCallbacksC9028oM12157D instanceof NavHostFragment ? (NavHostFragment) componentCallbacksC9028oM12157D : null;
        ActivityC9033t activity = getActivity();
        TopNavigationActivity topNavigationActivity = activity instanceof TopNavigationActivity ? (TopNavigationActivity) activity : null;
        if (topNavigationActivity != null && navHostFragment != null && (childFragmentManager = navHostFragment.getChildFragmentManager()) != null) {
            childFragmentManager.m12174Y(topNavigationActivity.f42491Y0, true);
        }
        if (navHostFragment == null || (c4353jM13112d1 = navHostFragment.m13112d1()) == null) {
            c4353jM13112d1 = null;
        } else {
            C5016m c5016m = c4353jM13112d1.f14923b;
            C4362T c4362t = c5016m.f17121s;
            c4362t.getClass();
            if (!(((FragmentNavigator) c4362t.m6697b(C4362T.a.m6698a(FragmentNavigator.class))) instanceof C3669n)) {
                Context contextRequireContext = requireContext();
                C19981l.m26524f(contextRequireContext, "requireContext(...)");
                AbstractC8989G childFragmentManager2 = navHostFragment.getChildFragmentManager();
                C19981l.m26524f(childFragmentManager2, "getChildFragmentManager(...)");
                c5016m.f17121s.m6696a(new C3669n(contextRequireContext, childFragmentManager2));
            }
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            C3671p.f12510a.getClass();
            enumC12179z = (EnumC12179z) ExtensionsKt.m19306l(arguments, C3671p.f12513d, EnumC12179z.class);
        } else {
            enumC12179z = null;
        }
        this.f42701b = enumC12179z;
        if (c4353jM13112d1 == null || (c4354kM6718c2 = c4353jM13112d1.m6718c()) == null) {
            c4351hM6677b = null;
        } else {
            EnumC12179z enumC12179z2 = this.f42701b;
            int i11 = enumC12179z2 == null ? -1 : C11878a.f42702a[enumC12179z2.ordinal()];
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
                    throw new IllegalArgumentException("Unrecognized BottomTab: " + this.f42701b);
                }
                i10 = R.navigation.search_navigation;
            }
            c4351hM6677b = c4354kM6718c2.m6677b(i10);
        }
        if (c4353jM13112d1 != null && (c4354kM6718c = c4353jM13112d1.m6718c()) != null) {
            C4351H c4351hM6677b2 = c4354kM6718c.m6677b(R.navigation.nav_graph);
            if (c4351hM6677b != null) {
                c4351hM6677b.m6672u(c4351hM6677b2);
            }
        }
        if (c4351hM6677b == null) {
            throw new IllegalStateException("BottomTab: " + this.f42701b + "   Unable to inflate nav graph. Something is very wrong!");
        }
        c4353jM13112d1.f14923b.m7318r(c4351hM6677b, getArguments());
        m16038d1(c4353jM13112d1, false);
        if (!isHidden()) {
            this.f42700a = m16040f1(c4353jM13112d1, c4351hM6677b);
        }
        ActivityC9033t activity2 = getActivity();
        if (activity2 != null) {
            final C11879b c11879b = new C11879b(c4353jM13112d1);
            InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            final C24888j c24888j = activity2.f58518c;
            c24888j.f84717b.add(c11879b);
            c24888j.f84716a.run();
            AbstractC9187u lifecycle = viewLifecycleOwner.getLifecycle();
            HashMap map = c24888j.f84718c;
            C24888j.a aVar = (C24888j.a) map.remove(c11879b);
            if (aVar != null) {
                aVar.f84719a.mo12772d(aVar.f84720b);
                aVar.f84720b = null;
            }
            map.put(c11879b, new C24888j.a(lifecycle, new InterfaceC9129A() { // from class: x2.i
                @Override // androidx.lifecycle.InterfaceC9129A
                /* JADX INFO: renamed from: i */
                public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar2) {
                    C24888j c24888j2 = c24888j;
                    c24888j2.getClass();
                    if (aVar2 == AbstractC9187u.a.ON_DESTROY) {
                        c24888j2.m31037a(c11879b);
                    }
                }
            }));
        }
        View view = abstractC22196T4.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        C3659d c3659d = this.f42700a;
        if (C19981l.m26521c(c3659d != null ? Boolean.valueOf(m16039e1(c3659d)) : null, Boolean.TRUE)) {
            this.f42700a = null;
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (z10) {
            C3659d c3659d = this.f42700a;
            if (C19981l.m26521c(c3659d != null ? Boolean.valueOf(m16039e1(c3659d)) : null, Boolean.TRUE)) {
                this.f42700a = null;
                return;
            }
            return;
        }
        ComponentCallbacksC9028o componentCallbacksC9028oM12157D = getChildFragmentManager().m12157D(R.id.nested_nav_host_fragment);
        NavHostFragment navHostFragment = componentCallbacksC9028oM12157D instanceof NavHostFragment ? (NavHostFragment) componentCallbacksC9028oM12157D : null;
        C4353J c4353jM13112d1 = navHostFragment != null ? navHostFragment.m13112d1() : null;
        C4351H c4351hM7308g = c4353jM13112d1 != null ? c4353jM13112d1.f14923b.m7308g() : null;
        if (c4351hM7308g != null) {
            this.f42700a = m16040f1(c4353jM13112d1, c4351hM7308g);
            m16038d1(c4353jM13112d1, true);
        }
    }
}
