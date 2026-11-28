package com.apple.android.music.browse;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.PopupWindow;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9141K;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11507I0;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.ViewOnTouchListenerC11423B0;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.Link;
import eightbitlab.com.blurview.BlurTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import lc.C20315c;
import ni.C20883a;
import p067D1.C0767v;
import p151H0.C1852h;
import p262M9.C3671p;
import p524Z6.C8237d;
import p547a8.C8440a;
import p547a8.C8441b;
import p547a8.C8443d;
import p694ic.C19138b;
import p808p1.InterfaceC21454i1;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TopChartsFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ int f39514x = 0;

    /* JADX INFO: renamed from: a */
    public Loader f39515a;

    /* JADX INFO: renamed from: b */
    public RecyclerView f39516b;

    /* JADX INFO: renamed from: c */
    public C10640d f39517c;

    /* JADX INFO: renamed from: d */
    public TopChartViewModel f39518d;

    /* JADX INFO: renamed from: e */
    public C8440a f39519e;

    /* JADX INFO: renamed from: f */
    public ViewStub f39520f;

    /* JADX INFO: renamed from: g */
    public C10639c f39521g;

    /* JADX INFO: renamed from: h */
    public C8237d f39522h;

    /* JADX INFO: renamed from: j */
    public C10653q f39523j;

    /* JADX INFO: renamed from: k */
    public String f39524k = null;

    /* JADX INFO: renamed from: l */
    public String f39525l = null;

    /* JADX INFO: renamed from: com.apple.android.music.browse.TopChartsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C10636a implements C8443d.a {
        public C10636a() {
        }

        @Override // p547a8.C8443d.a
        /* JADX INFO: renamed from: a */
        public final void mo10963a(C8440a c8440a, PopupWindow popupWindow) {
            int i10 = c8440a.f29262e;
            TopChartsFragment topChartsFragment = TopChartsFragment.this;
            if (i10 == 1001) {
                C3671p.m5684a(topChartsFragment.requireContext(), R.id.action_settings);
            } else if (i10 == 1002) {
                C3671p.m5684a(topChartsFragment.requireContext(), R.id.action_account_settings);
            } else if (c8440a.f29263f) {
                Link link = topChartsFragment.f39518d.getChartGenreList().get(c8440a.f29262e);
                topChartsFragment.f39518d.setUrl(link.getUrl());
                topChartsFragment.f39518d.setSelectedChartGenre(link);
                topChartsFragment.f39518d.invalidate();
                topChartsFragment.f39523j = null;
                topChartsFragment.reload();
            }
            popupWindow.dismiss();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPage() {
        return Event.PageType.Genre.name() + "_" + Event.PageId.TopCharts.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return Event.PageContext.New.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        HashMap<String, Object> map = new HashMap<>();
        map.put(Relationship.GROUPING_RELATIONSHIP_KEY, Event.PageId.TopCharts.name());
        return map;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return Event.PageId.TopCharts.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return Event.PageType.Genre.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.menu_browse_navigation;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final RecyclerView getRecyclerView() {
        return this.f39516b;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            if (arguments != null && arguments.getString("url") != null) {
                this.f39524k = arguments.getString("url");
                this.f39525l = arguments.getString("titleOfPage");
            } else if (getArguments() != null) {
                this.f39524k = getArguments().getString("url", "");
            }
            if (Uri.parse(this.f39524k).getScheme() == null) {
                this.f39524k = getString(R.string.top_charts_url);
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        List<Link> chartGenreList = this.f39518d.getChartGenreList();
        Link selectedChartGenre = this.f39518d.getSelectedChartGenre();
        if (chartGenreList == null || chartGenreList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < chartGenreList.size(); i10++) {
            C8440a c8440a = new C8440a(i10, chartGenreList.get(i10).getTitle());
            c8440a.f29263f = true;
            c8440a.f29258a = selectedChartGenre.getId().equals(chartGenreList.get(i10).getId());
            arrayList.add(c8440a);
        }
        C8440a c8440a2 = new C8440a(-10, R.string.genres);
        this.f39519e = c8440a2;
        c8440a2.f29260c = arrayList;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        Objects.toString(this.rootView);
        ViewGroup viewGroup2 = this.rootView;
        if (viewGroup2 != null) {
            return viewGroup2;
        }
        pushPlayActivityFeatureName("top_charts");
        View viewInflate = layoutInflater.inflate(R.layout.fragment_viewstub, viewGroup, false);
        ViewStub viewStub = (ViewStub) viewInflate.findViewById(R.id.fragment_viewstub);
        this.f39520f = viewStub;
        viewStub.setLayoutResource(R.layout.grouping_view_fragment);
        C19138b c19138b = new C19138b(this.metricsPageRenderEvent);
        C9167f0 store = getViewModelStore();
        AbstractC23015a defaultCreationExtras = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(defaultCreationExtras, "defaultCreationExtras");
        C23411d c23411d = new C23411d(store, c19138b, defaultCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(TopChartViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        TopChartViewModel topChartViewModel = (TopChartViewModel) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        this.f39518d = topChartViewModel;
        String str = this.f39524k;
        if (str != null) {
            topChartViewModel.init(str, this.f39525l);
            this.f39518d.reload();
        }
        if (this.rootView == null) {
            ViewGroup viewGroup3 = (ViewGroup) this.f39520f.inflate().getParent();
            this.rootView = viewGroup3;
            this.f39515a = (Loader) viewGroup3.findViewById(R.id.fuse_progress_indicator);
            RecyclerView recyclerView = (RecyclerView) this.rootView.findViewById(R.id.list_view);
            this.f39516b = recyclerView;
            recyclerView.setVisibility(0);
            getContext();
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
            linearLayoutManager.m13420v1(1);
            this.f39516b.setLayoutManager(linearLayoutManager);
            RecyclerView recyclerView2 = this.f39516b;
            ViewOnTouchListenerC11423B0 viewOnTouchListenerC11423B0 = new ViewOnTouchListenerC11423B0();
            viewOnTouchListenerC11423B0.f41520a = recyclerView2;
            ViewOnTouchListenerC11423B0.f41519g = ViewConfiguration.get(recyclerView2.getContext()).getScaledTouchSlop();
            recyclerView2.setOnTouchListener(viewOnTouchListenerC11423B0);
            this.f39517c = new C10640d();
        }
        C10639c c10639c = new C10639c();
        c10639c.f39532c = new C20315c();
        this.f39521g = c10639c;
        C8237d c8237d = new C8237d(getContext(), null, this.f39521g, getScrollStateHolder());
        this.f39522h = c8237d;
        this.f39516b.setAdapter(c8237d);
        setHasOptionsMenu(true);
        return viewInflate;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        this.f39523j = null;
        this.f39520f = null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDetach() {
        super.onDetach();
        this.rootView = null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.action_overflow) {
            return super.onOptionsItemSelected(menuItem);
        }
        View viewFindViewById = getActivity().findViewById(R.id.action_overflow);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C8440a(1001, getString(R.string.settings)));
        if (C0767v.m1394e().m26791a().isLoggedIn()) {
            arrayList.add(new C8440a(1002, getString(R.string.account_settings)));
        }
        C8440a c8440a = this.f39519e;
        if (c8440a != null) {
            arrayList.add(c8440a);
            Iterator it = this.f39519e.f29260c.iterator();
            while (it.hasNext()) {
                arrayList.add((C8440a) it.next());
            }
        }
        C8441b.m10962a(getContext(), viewFindViewById, arrayList, new C10636a());
        return false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        ComposeView composeView;
        super.onViewCreated(view, bundle);
        C11934a.m16097d(this.f39516b, getViewLifecycleOwner(), getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), true);
        C10649m c10649m = C10649m.f39549a;
        View view2 = getView();
        BlurTarget blurTarget = view2 != null ? (BlurTarget) view2.findViewById(R.id.blur_target) : null;
        View view3 = getView();
        if (view3 != null && (composeView = (ComposeView) view3.findViewById(R.id.floating_app_bar_container)) != null) {
            composeView.setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
            composeView.setContent(new C1852h(-935586956, new C10652p(blurTarget, this), true));
        }
        this.f39518d.getPageResponse().observe(getViewLifecycleOwner(), new InterfaceC9141K<C11590T0>() { // from class: com.apple.android.music.browse.TopChartsFragment.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(C11590T0 c11590t0) {
                if (c11590t0 == null) {
                    int i10 = TopChartsFragment.f39514x;
                    return;
                }
                int i11 = TopChartsFragment.f39514x;
                EnumC11592U0 enumC11592U0 = c11590t0.f41890a;
                Objects.toString(enumC11592U0);
                if (enumC11592U0 == EnumC11592U0.LOADING) {
                    TopChartsFragment.this.f39515a.m16163e(true);
                    return;
                }
                if (enumC11592U0 != EnumC11592U0.SUCCESS) {
                    TopChartsFragment.this.onResponseError(c11590t0.f41891b);
                    TopChartsFragment.this.f39515a.m16160b();
                    return;
                }
                TopChartsFragment topChartsFragment = TopChartsFragment.this;
                C10653q c10653q = (C10653q) c11590t0.f41892c;
                Objects.toString(topChartsFragment.f39523j);
                Objects.toString(c10653q);
                if (topChartsFragment.f39523j == null) {
                    topChartsFragment.f39523j = c10653q;
                    topChartsFragment.f39521g.f43899b = c10653q;
                    C8237d c8237d = topChartsFragment.f39522h;
                    c8237d.f28611l = topChartsFragment.f39517c;
                    c8237d.mo10766A(c10653q);
                    topChartsFragment.f39522h.m13533g();
                    topChartsFragment.onPageContentReady(topChartsFragment.f39524k);
                    topChartsFragment.getActivity().invalidateOptionsMenu();
                }
                TopChartsFragment.this.f39515a.m16160b();
            }
        });
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        if (this.f39518d == null || !initLoadContent()) {
            return;
        }
        this.f39518d.reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public final void scrollToTop() {
        RecyclerView recyclerView = this.f39516b;
        if (recyclerView != null) {
            recyclerView.m13499u0(0);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final C11507I0.b getCallback() {
        return this;
    }
}
