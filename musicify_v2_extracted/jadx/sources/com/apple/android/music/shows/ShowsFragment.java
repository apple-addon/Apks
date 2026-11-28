package com.apple.android.music.shows;

import C3.C0993k;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.g;
import androidx.lifecycle.K;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.F0;
import com.apple.android.music.common.I0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.player.bookkeeper.BookKeeperUpdateEvent;
import com.apple.android.music.utils.f1;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.l;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ShowsFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static ArrayList f50007f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Loader f50008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView f50009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f50010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ShowsViewModel f50011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public F0 f50012e;

    /* JADX INFO: compiled from: MusicApp */
    public enum b {
        CAST("cast"),
        PRODUCERS("producers"),
        DIRECTOR("directors"),
        SCREENWRITERS("screenwriters");

        private final String value;

        b(String str) {
            this.value = str;
        }

        public static b a(String str) {
            b bVar = null;
            for (b bVar2 : values()) {
                if (bVar2.value.equalsIgnoreCase(str)) {
                    bVar = bVar2;
                }
            }
            return bVar;
        }
    }

    public static void r1(ShowsFragment showsFragment, c cVar) {
        Z6.d dVar = new Z6.d(showsFragment.getContext(), cVar, new e(showsFragment.f50011d.isEpisode()), showsFragment.getScrollStateHolder());
        dVar.l = new com.apple.android.music.shows.a(showsFragment);
        dVar.z(showsFragment.f50010c);
        showsFragment.f50009b.setLayoutManager(showsFragment.t1());
        if (showsFragment.f50012e == null) {
            F0 f10 = new F0(showsFragment.getContext(), showsFragment.s1());
            showsFragment.f50012e = f10;
            showsFragment.f50009b.g(f10);
        }
        showsFragment.f50009b.setAdapter(dVar);
        showsFragment.f50008a.b();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final RecyclerView getRecyclerView() {
        return this.f50009b;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final List<p160h8.a> getTitleScrollListenerViewBundles() {
        return f50007f;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBookKeeperUpdateEvent(BookKeeperUpdateEvent bookKeeperUpdateEvent) {
        if (getActivity() == null) {
            return;
        }
        getActivity().runOnUiThread(new a());
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        f1.l(getContext(), this.f50009b, s1());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        p184ic.d dVar = new p184ic.d(this.metricsPageRenderEvent);
        f0 store = getViewModelStore();
        p374s3.a defaultCreationExtras = getDefaultViewModelCreationExtras();
        l.g(store, "store");
        l.g(defaultCreationExtras, "defaultCreationExtras");
        p413u3.d dVar2 = new p413u3.d(store, dVar, defaultCreationExtras);
        p445vi.d dVarK = p287ni.a.k(ShowsViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f50011d = (ShowsViewModel) dVar2.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("intent_key_recommendation_id");
            if (!TextUtils.isEmpty(string)) {
                this.f50011d.setRecommendationId(string);
            }
        }
        this.f50010c = new d(getContext(), null);
        if (f50007f == null) {
            ArrayList arrayList = new ArrayList();
            f50007f = arrayList;
            arrayList.add(new p160h8.a(R.id.header_main_layout, R.id.header_page_top_imageview, 0));
            f50007f.add(new p160h8.a(R.id.header_main_layout, R.id.header_page_e_tile_placeholder, R.id.app_bar_layout));
            f50007f.add(new p160h8.a(R.id.header_page_f_title_line_layout, R.id.header_page_top_imageview, 0));
            f50007f.add(new p160h8.a(R.id.header_page_f_title_line_layout, R.id.header_page_bottom_layout, R.id.app_bar_layout));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        pushPlayActivityFeatureName("movies");
        View view = g.d(layoutInflater, R.layout.shows_main_layout, viewGroup, false, g.f30585b).f30564d;
        Loader loader = (Loader) view.findViewById(R.id.fuse_progress_indicator);
        this.f50008a = loader;
        loader.e(true);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.list_view);
        this.f50009b = recyclerView;
        recyclerView.setVisibility(0);
        this.f50009b.setLayoutManager(t1());
        u1();
        this.f50011d.getPageResponse().observe(getViewLifecycleOwner(), new K<T0>() { // from class: com.apple.android.music.shows.ShowsFragment.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.K
            public void onChanged(T0 t9) {
                if (t9 == null) {
                    ArrayList arrayList = ShowsFragment.f50007f;
                    Log.d("ShowsFragment", "getPageResponse() ViewModelResult result is null, showing response error message");
                    ShowsFragment.this.showResponseErrorPage();
                    return;
                }
                U0 u9 = U0.LOADING;
                U0 u10 = t9.f40702a;
                if (u10 == u9) {
                    ShowsFragment.this.showLoader(true);
                    return;
                }
                U0 u11 = U0.CACHED;
                T t10 = t9.f40704c;
                if (u10 == u11) {
                    ShowsFragment.r1(ShowsFragment.this, (c) t10);
                    ShowsFragment.this.showLoader(false);
                } else if (u10 == U0.SUCCESS) {
                    ShowsFragment.r1(ShowsFragment.this, (c) t10);
                    ShowsFragment.this.showLoader(false);
                } else {
                    ShowsFragment.this.showLoader(false);
                    ShowsFragment.this.onResponseError(t9.f40703b);
                }
            }
        });
        C0993k c0993k = new C0993k();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        E.d.m(view, c0993k);
        return view;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        ArrayList arrayList;
        super.onDestroy();
        F0 f10 = this.f50012e;
        if (f10 != null) {
            this.f50009b.i0(f10);
            this.f50012e = null;
        }
        RecyclerView recyclerView = this.f50009b;
        if (recyclerView == null || (arrayList = recyclerView.f33147M0) == null) {
            return;
        }
        arrayList.clear();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f50011d.getUrl() != null) {
            this.f50011d.loadDataFromServer();
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        E.c.b(view);
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        u1();
    }

    public final int s1() {
        return f1.j(getContext()) ? 2 : 1;
    }

    public final LinearLayoutManager t1() {
        if (!f1.j(getContext())) {
            getContext();
            return new LinearLayoutManager(1);
        }
        getContext();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(s1());
        gridLayoutManager.f33063n0 = new com.apple.android.music.shows.b(this);
        return gridLayoutManager;
    }

    public final void u1() {
        Bundle arguments = getArguments();
        this.f50011d.setExtrasBackgroundColor(getResources().getColor(R.color.secondary_background_color));
        this.f50011d.setCastCrewTextAppearanceSpans(new TextAppearanceSpan(getContext(), R.style.Subhead), new TextAppearanceSpan(getContext(), R.style.SubheadSecondary));
        this.f50011d.init(arguments);
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final I0.b getCallback() {
        return this;
    }
}
