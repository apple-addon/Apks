package com.apple.android.music.shows;

import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9141K;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11501F0;
import com.apple.android.music.common.C11507I0;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.player.bookkeeper.BookKeeperUpdateEvent;
import com.apple.android.music.utils.C15557f1;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p047C3.C0532k;
import p524Z6.C8237d;
import p669h8.C18884a;
import p694ic.C19140d;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import p943x2.C24861E;
import p943x2.C24873Q;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ShowsFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: f */
    public static ArrayList f51378f;

    /* JADX INFO: renamed from: a */
    public Loader f51379a;

    /* JADX INFO: renamed from: b */
    public RecyclerView f51380b;

    /* JADX INFO: renamed from: c */
    public C15114d f51381c;

    /* JADX INFO: renamed from: d */
    public ShowsViewModel f51382d;

    /* JADX INFO: renamed from: e */
    public C11501F0 f51383e;

    /* JADX INFO: renamed from: com.apple.android.music.shows.ShowsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public enum EnumC15106b {
        CAST("cast"),
        PRODUCERS("producers"),
        DIRECTOR("directors"),
        SCREENWRITERS("screenwriters");

        private final String value;

        EnumC15106b(String str) {
            this.value = str;
        }

        /* JADX INFO: renamed from: a */
        public static EnumC15106b m19127a(String str) {
            EnumC15106b enumC15106b = null;
            for (EnumC15106b enumC15106b2 : values()) {
                if (enumC15106b2.value.equalsIgnoreCase(str)) {
                    enumC15106b = enumC15106b2;
                }
            }
            return enumC15106b;
        }
    }

    /* JADX INFO: renamed from: r1 */
    public static void m19123r1(ShowsFragment showsFragment, C15113c c15113c) {
        C8237d c8237d = new C8237d(showsFragment.getContext(), c15113c, new C15115e(showsFragment.f51382d.isEpisode()), showsFragment.getScrollStateHolder());
        c8237d.f28611l = new C15111a(showsFragment);
        c8237d.m10771z(showsFragment.f51381c);
        showsFragment.f51380b.setLayoutManager(showsFragment.m19125t1());
        if (showsFragment.f51383e == null) {
            C11501F0 c11501f0 = new C11501F0(showsFragment.getContext(), showsFragment.m19124s1());
            showsFragment.f51383e = c11501f0;
            showsFragment.f51380b.m13472g(c11501f0);
        }
        showsFragment.f51380b.setAdapter(c8237d);
        showsFragment.f51379a.m16160b();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final RecyclerView getRecyclerView() {
        return this.f51380b;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final List<C18884a> getTitleScrollListenerViewBundles() {
        return f51378f;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBookKeeperUpdateEvent(BookKeeperUpdateEvent bookKeeperUpdateEvent) {
        if (getActivity() == null) {
            return;
        }
        getActivity().runOnUiThread(new RunnableC15105a());
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C15557f1.m19408l(getContext(), this.f51380b, m19124s1());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C19140d c19140d = new C19140d(this.metricsPageRenderEvent);
        C9167f0 store = getViewModelStore();
        AbstractC23015a defaultCreationExtras = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(defaultCreationExtras, "defaultCreationExtras");
        C23411d c23411d = new C23411d(store, c19140d, defaultCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(ShowsViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f51382d = (ShowsViewModel) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("intent_key_recommendation_id");
            if (!TextUtils.isEmpty(string)) {
                this.f51382d.setRecommendationId(string);
            }
        }
        this.f51381c = new C15114d(getContext(), null);
        if (f51378f == null) {
            ArrayList arrayList = new ArrayList();
            f51378f = arrayList;
            arrayList.add(new C18884a(R.id.header_main_layout, R.id.header_page_top_imageview, 0));
            f51378f.add(new C18884a(R.id.header_main_layout, R.id.header_page_e_tile_placeholder, R.id.app_bar_layout));
            f51378f.add(new C18884a(R.id.header_page_f_title_line_layout, R.id.header_page_top_imageview, 0));
            f51378f.add(new C18884a(R.id.header_page_f_title_line_layout, R.id.header_page_bottom_layout, R.id.app_bar_layout));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        pushPlayActivityFeatureName("movies");
        View view = C8878g.m11715d(layoutInflater, R.layout.shows_main_layout, viewGroup, false, C8878g.f31039b).f31017d;
        Loader loader = (Loader) view.findViewById(R.id.fuse_progress_indicator);
        this.f51379a = loader;
        loader.m16163e(true);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.list_view);
        this.f51380b = recyclerView;
        recyclerView.setVisibility(0);
        this.f51380b.setLayoutManager(m19125t1());
        m19126u1();
        this.f51382d.getPageResponse().observe(getViewLifecycleOwner(), new InterfaceC9141K<C11590T0>() { // from class: com.apple.android.music.shows.ShowsFragment.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(C11590T0 c11590t0) {
                if (c11590t0 == null) {
                    ArrayList arrayList = ShowsFragment.f51378f;
                    Log.m20250d("ShowsFragment", "getPageResponse() ViewModelResult result is null, showing response error message");
                    ShowsFragment.this.showResponseErrorPage();
                    return;
                }
                EnumC11592U0 enumC11592U0 = EnumC11592U0.LOADING;
                EnumC11592U0 enumC11592U1 = c11590t0.f41890a;
                if (enumC11592U1 == enumC11592U0) {
                    ShowsFragment.this.showLoader(true);
                    return;
                }
                EnumC11592U0 enumC11592U2 = EnumC11592U0.CACHED;
                T t9 = c11590t0.f41892c;
                if (enumC11592U1 == enumC11592U2) {
                    ShowsFragment.m19123r1(ShowsFragment.this, (C15113c) t9);
                    ShowsFragment.this.showLoader(false);
                } else if (enumC11592U1 == EnumC11592U0.SUCCESS) {
                    ShowsFragment.m19123r1(ShowsFragment.this, (C15113c) t9);
                    ShowsFragment.this.showLoader(false);
                } else {
                    ShowsFragment.this.showLoader(false);
                    ShowsFragment.this.onResponseError(c11590t0.f41891b);
                }
            }
        });
        C0532k c0532k = new C0532k();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.d.m30944m(view, c0532k);
        return view;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        ArrayList arrayList;
        super.onDestroy();
        C11501F0 c11501f0 = this.f51383e;
        if (c11501f0 != null) {
            this.f51380b.m13477i0(c11501f0);
            this.f51383e = null;
        }
        RecyclerView recyclerView = this.f51380b;
        if (recyclerView == null || (arrayList = recyclerView.f33649M0) == null) {
            return;
        }
        arrayList.clear();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f51382d.getUrl() != null) {
            this.f51382d.loadDataFromServer();
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.c.m30931b(view);
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        m19126u1();
    }

    /* JADX INFO: renamed from: s1 */
    public final int m19124s1() {
        return C15557f1.m19406j(getContext()) ? 2 : 1;
    }

    /* JADX INFO: renamed from: t1 */
    public final LinearLayoutManager m19125t1() {
        if (!C15557f1.m19406j(getContext())) {
            getContext();
            return new LinearLayoutManager(1);
        }
        getContext();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(m19124s1());
        gridLayoutManager.f33564n0 = new C15112b(this);
        return gridLayoutManager;
    }

    /* JADX INFO: renamed from: u1 */
    public final void m19126u1() {
        Bundle arguments = getArguments();
        this.f51382d.setExtrasBackgroundColor(getResources().getColor(R.color.secondary_background_color));
        this.f51382d.setCastCrewTextAppearanceSpans(new TextAppearanceSpan(getContext(), R.style.Subhead), new TextAppearanceSpan(getContext(), R.style.SubheadSecondary));
        this.f51382d.init(arguments);
    }

    /* JADX INFO: renamed from: com.apple.android.music.shows.ShowsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC15105a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final C11507I0.b getCallback() {
        return this;
    }
}
