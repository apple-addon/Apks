package com.apple.android.music.browse;

import D1.v;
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
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.K;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.B0;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.I0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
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
import p312p1.i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TopChartsFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f38348x = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Loader f38349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView f38350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f38351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TopChartViewModel f38352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p010a8.a f38353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewStub f38354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f38355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Z6.d f38356h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public q f38357j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f38358k = null;
    public String l = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements a8.d.a {
        public a() {
        }

        @Override // a8.d.a
        public final void a(p010a8.a aVar, PopupWindow popupWindow) {
            int i10 = aVar.f28852e;
            TopChartsFragment topChartsFragment = TopChartsFragment.this;
            if (i10 == 1001) {
                M9.p.a(topChartsFragment.requireContext(), R.id.action_settings);
            } else if (i10 == 1002) {
                M9.p.a(topChartsFragment.requireContext(), R.id.action_account_settings);
            } else if (aVar.f28853f) {
                Link link = topChartsFragment.f38352d.getChartGenreList().get(aVar.f28852e);
                topChartsFragment.f38352d.setUrl(link.getUrl());
                topChartsFragment.f38352d.setSelectedChartGenre(link);
                topChartsFragment.f38352d.invalidate();
                topChartsFragment.f38357j = null;
                topChartsFragment.reload();
            }
            popupWindow.dismiss();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPage() {
        return Event.PageType.Genre.name() + "_" + Event.PageId.TopCharts.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return Event.PageContext.New.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        HashMap<String, Object> map = new HashMap<>();
        map.put(Relationship.GROUPING_RELATIONSHIP_KEY, Event.PageId.TopCharts.name());
        return map;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        return Event.PageId.TopCharts.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return Event.PageType.Genre.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.menu_browse_navigation;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final RecyclerView getRecyclerView() {
        return this.f38350b;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            if (arguments != null && arguments.getString("url") != null) {
                this.f38358k = arguments.getString("url");
                this.l = arguments.getString("titleOfPage");
            } else if (getArguments() != null) {
                this.f38358k = getArguments().getString("url", "");
            }
            if (Uri.parse(this.f38358k).getScheme() == null) {
                this.f38358k = getString(R.string.top_charts_url);
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        List<Link> chartGenreList = this.f38352d.getChartGenreList();
        Link selectedChartGenre = this.f38352d.getSelectedChartGenre();
        if (chartGenreList == null || chartGenreList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < chartGenreList.size(); i10++) {
            p010a8.a aVar = new p010a8.a(i10, chartGenreList.get(i10).getTitle());
            aVar.f28853f = true;
            aVar.f28848a = selectedChartGenre.getId().equals(chartGenreList.get(i10).getId());
            arrayList.add(aVar);
        }
        p010a8.a aVar2 = new p010a8.a(-10, R.string.genres);
        this.f38353e = aVar2;
        aVar2.f28850c = arrayList;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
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
        this.f38354f = viewStub;
        viewStub.setLayoutResource(R.layout.grouping_view_fragment);
        p184ic.b bVar = new p184ic.b(this.metricsPageRenderEvent);
        f0 store = getViewModelStore();
        p374s3.a defaultCreationExtras = getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.l.g(store, "store");
        kotlin.jvm.internal.l.g(defaultCreationExtras, "defaultCreationExtras");
        p413u3.d dVar = new p413u3.d(store, bVar, defaultCreationExtras);
        p445vi.d dVarK = p287ni.a.k(TopChartViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        TopChartViewModel topChartViewModel = (TopChartViewModel) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        this.f38352d = topChartViewModel;
        String str = this.f38358k;
        if (str != null) {
            topChartViewModel.init(str, this.l);
            this.f38352d.reload();
        }
        if (this.rootView == null) {
            ViewGroup viewGroup3 = (ViewGroup) this.f38354f.inflate().getParent();
            this.rootView = viewGroup3;
            this.f38349a = (Loader) viewGroup3.findViewById(R.id.fuse_progress_indicator);
            RecyclerView recyclerView = (RecyclerView) this.rootView.findViewById(R.id.list_view);
            this.f38350b = recyclerView;
            recyclerView.setVisibility(0);
            getContext();
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
            linearLayoutManager.v1(1);
            this.f38350b.setLayoutManager(linearLayoutManager);
            RecyclerView recyclerView2 = this.f38350b;
            B0 b10 = new B0();
            b10.f40337a = recyclerView2;
            B0.f40336g = ViewConfiguration.get(recyclerView2.getContext()).getScaledTouchSlop();
            recyclerView2.setOnTouchListener(b10);
            this.f38351c = new d();
        }
        c cVar = new c();
        cVar.f38365c = new p244lc.c();
        this.f38355g = cVar;
        Z6.d dVar2 = new Z6.d(getContext(), null, this.f38355g, getScrollStateHolder());
        this.f38356h = dVar2;
        this.f38350b.setAdapter(dVar2);
        setHasOptionsMenu(true);
        return viewInflate;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        this.f38357j = null;
        this.f38354f = null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDetach() {
        super.onDetach();
        this.rootView = null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.action_overflow) {
            return super.onOptionsItemSelected(menuItem);
        }
        View viewFindViewById = getActivity().findViewById(R.id.action_overflow);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p010a8.a(1001, getString(R.string.settings)));
        if (v.e().a().isLoggedIn()) {
            arrayList.add(new p010a8.a(1002, getString(R.string.account_settings)));
        }
        p010a8.a aVar = this.f38353e;
        if (aVar != null) {
            arrayList.add(aVar);
            Iterator it = this.f38353e.f28850c.iterator();
            while (it.hasNext()) {
                arrayList.add((p010a8.a) it.next());
            }
        }
        p010a8.b.a(getContext(), viewFindViewById, arrayList, new a());
        return false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        ComposeView composeView;
        super.onViewCreated(view, bundle);
        com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d(this.f38350b, getViewLifecycleOwner(), getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), true);
        m mVar = m.f38382a;
        View view2 = getView();
        BlurTarget blurTarget = view2 != null ? (BlurTarget) view2.findViewById(R.id.blur_target) : null;
        View view3 = getView();
        if (view3 != null && (composeView = (ComposeView) view3.findViewById(R.id.floating_app_bar_container)) != null) {
            composeView.setViewCompositionStrategy(i1.c.f67935a);
            composeView.setContent(new H0.h(-935586956, new p(blurTarget, this), true));
        }
        this.f38352d.getPageResponse().observe(getViewLifecycleOwner(), new K<T0>() { // from class: com.apple.android.music.browse.TopChartsFragment.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.K
            public void onChanged(T0 t9) {
                if (t9 == null) {
                    int i10 = TopChartsFragment.f38348x;
                    return;
                }
                int i11 = TopChartsFragment.f38348x;
                U0 u9 = t9.f40702a;
                Objects.toString(u9);
                if (u9 == U0.LOADING) {
                    TopChartsFragment.this.f38349a.e(true);
                    return;
                }
                if (u9 != U0.SUCCESS) {
                    TopChartsFragment.this.onResponseError(t9.f40703b);
                    TopChartsFragment.this.f38349a.b();
                    return;
                }
                TopChartsFragment topChartsFragment = TopChartsFragment.this;
                q qVar = (q) t9.f40704c;
                Objects.toString(topChartsFragment.f38357j);
                Objects.toString(qVar);
                if (topChartsFragment.f38357j == null) {
                    topChartsFragment.f38357j = qVar;
                    topChartsFragment.f38355g.f42693b = qVar;
                    Z6.d dVar = topChartsFragment.f38356h;
                    dVar.l = topChartsFragment.f38351c;
                    dVar.A(qVar);
                    topChartsFragment.f38356h.g();
                    topChartsFragment.onPageContentReady(topChartsFragment.f38358k);
                    topChartsFragment.getActivity().invalidateOptionsMenu();
                }
                TopChartsFragment.this.f38349a.b();
            }
        });
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        if (this.f38352d == null || !initLoadContent()) {
            return;
        }
        this.f38352d.reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final void scrollToTop() {
        RecyclerView recyclerView = this.f38350b;
        if (recyclerView != null) {
            recyclerView.u0(0);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final I0.b getCallback() {
        return this;
    }
}
