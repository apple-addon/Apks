package com.apple.android.music.search.fragments.viewpager;

import E1.M;
import H.C1151a;
import J4.Q1;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.fragment.C3301m0;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.events.ConnectedToNetworkEvent;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.SearchEvent;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search2.RecentlySearchedFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import com.apple.android.music.utils.f1;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import p338q8.AbstractC5997lc;
import p338q8.AbstractC6175w4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "Lcom/apple/android/music/events/ConnectedToNetworkEvent;", "event", "", "onEventMainThread", "(Lcom/apple/android/music/events/ConnectedToNetworkEvent;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchActivityBaseFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f48948x = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC6175w4 f48949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CustomSearchView f48950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f48951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f48952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f48953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f48954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Hh.i f48955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f48956h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SearchViewModel<?> f48957j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f48958k;
    public a l = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            int i18 = SearchActivityBaseFragment.f48948x;
            if (i10 == 0 && i12 == 0 && i13 == 0 && i11 == 0) {
                return;
            }
            SearchActivityBaseFragment searchActivityBaseFragment = SearchActivityBaseFragment.this;
            SearchViewModel<?> searchViewModel = searchActivityBaseFragment.f48957j;
            if (searchViewModel != null ? kotlin.jvm.internal.l.c(searchViewModel.getShowSearchKeyboardAutomatically(), Boolean.TRUE) : false) {
                SearchViewModel<?> searchViewModel2 = searchActivityBaseFragment.f48957j;
                if (searchViewModel2 != null) {
                    searchViewModel2.setShowSearchKeyboardAutomatically(Boolean.FALSE);
                }
                CustomSearchView customSearchView = searchActivityBaseFragment.f48950b;
                if (customSearchView != null) {
                    customSearchView.setIconified(false);
                }
            }
            CustomSearchView customSearchView2 = searchActivityBaseFragment.f48950b;
            if (customSearchView2 != null) {
                customSearchView2.setIconifiedByDefault(false);
            }
        }
    }

    public static Kh.i r1(SearchActivityBaseFragment searchActivityBaseFragment, com.apple.android.music.search.f.a searchViewQueryTextEvent) {
        C4063b c4063bT1;
        Ga.e eVar;
        View view;
        kotlin.jvm.internal.l.g(searchViewQueryTextEvent, "searchViewQueryTextEvent");
        String str = searchViewQueryTextEvent.f48836a;
        kotlin.jvm.internal.l.d(str);
        String string = Gj.A.k0(str).toString();
        SearchViewModel<?> searchViewModel = searchActivityBaseFragment.f48957j;
        if (searchViewModel != null) {
            searchViewModel.setCurrentQueryTerm(string);
        }
        ViewPager2 viewPager2V1 = searchActivityBaseFragment.v1();
        boolean z10 = false;
        if (viewPager2V1 == null && !TextUtils.isEmpty(string)) {
            SearchViewPagerFragment searchViewPagerFragment = new SearchViewPagerFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("intent_key_library_add_music", searchActivityBaseFragment.isAddMusicMode());
            bundle.putInt("intent_key_playlist_track_count", searchActivityBaseFragment.f48954f);
            bundle.putInt("intent_key_fragments_to_pop", searchActivityBaseFragment.numOfFragmentsToPop);
            DialogHostFragmentKt.f(searchActivityBaseFragment, bundle);
            searchViewPagerFragment.setArguments(bundle);
            if (!searchActivityBaseFragment.getChildFragmentManager().Q()) {
                androidx.fragment.app.G childFragmentManager = searchActivityBaseFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                C2853a c2853a = new C2853a(childFragmentManager);
                c2853a.e(R.id.fragment_container, searchViewPagerFragment, "SEARCH_VIEW_PAGER_FRAGMENT_TAG");
                c2853a.h(false);
            }
            return Kh.i.f11080a;
        }
        boolean z11 = searchViewQueryTextEvent.f48837b;
        if (!z11) {
            SearchViewModel<?> searchViewModel2 = searchActivityBaseFragment.f48957j;
            if (str.equals(searchViewModel2 != null ? searchViewModel2.getQueryTerm() : null)) {
                z10 = true;
            }
        }
        if (!z10 && TextUtils.isEmpty(string)) {
            String str2 = searchActivityBaseFragment.f48958k;
            if (str2 != null && !Gj.A.Q(str2)) {
                String str3 = searchActivityBaseFragment.f48958k;
                Integer numValueOf = str3 != null ? Integer.valueOf(str3.length()) : null;
                kotlin.jvm.internal.l.d(numValueOf);
                if (numValueOf.intValue() > 1) {
                    ViewPager2 viewPager2V2 = searchActivityBaseFragment.v1();
                    if (viewPager2V2 == null || viewPager2V2.getCurrentItem() != 0) {
                        Search2LibraryFragment search2LibraryFragmentS1 = searchActivityBaseFragment.s1();
                        if (search2LibraryFragmentS1 != null) {
                            com.apple.android.music.metrics.b.v(search2LibraryFragmentS1.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "clearText", null);
                        }
                    } else {
                        C4063b c4063bT2 = searchActivityBaseFragment.t1();
                        if (c4063bT2 != null) {
                            com.apple.android.music.metrics.b.v(c4063bT2.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "clearText", null);
                        }
                    }
                }
            }
            searchActivityBaseFragment.w1();
            return Kh.i.f11080a;
        }
        searchActivityBaseFragment.f48958k = string;
        if (z11 || searchActivityBaseFragment.f48953e || z10) {
            SearchViewModel<?> searchViewModel3 = searchActivityBaseFragment.f48957j;
            if (searchViewModel3 != null) {
                searchViewModel3.setNewSearchTerm(string);
            }
            if (viewPager2V1 != null && viewPager2V1.getCurrentItem() == 1 && !F9.o.t()) {
                return Kh.i.f11080a;
            }
            if (viewPager2V1 != null && viewPager2V1.getCurrentItem() == 0 && (!searchActivityBaseFragment.canLoadContent() || C1151a.b() == null)) {
                return Kh.i.f11080a;
            }
            ViewPager2 viewPager2V3 = searchActivityBaseFragment.v1();
            if (viewPager2V3 == null || viewPager2V3.getCurrentItem() != 0) {
                Search2LibraryFragment search2LibraryFragmentS2 = searchActivityBaseFragment.s1();
                if (search2LibraryFragmentS2 != null) {
                    com.apple.android.music.metrics.b.u(search2LibraryFragmentS2.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "search", null, null, null, null, "keyboard");
                }
            } else {
                C4063b c4063bT3 = searchActivityBaseFragment.t1();
                if (c4063bT3 != null) {
                    com.apple.android.music.metrics.b.u(c4063bT3.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "search", null, null, null, null, "keyboard");
                }
            }
            ViewPager2 viewPager2V4 = searchActivityBaseFragment.v1();
            if (viewPager2V4 == null || viewPager2V4.getCurrentItem() != 0) {
                Search2LibraryFragment search2LibraryFragmentS3 = searchActivityBaseFragment.s1();
                if (search2LibraryFragmentS3 != null) {
                    com.apple.android.music.metrics.b.J(search2LibraryFragmentS3, "Search", string, SearchEvent.ActionType.submit, 0, null, "keyboard");
                }
            } else {
                C4063b c4063bT4 = searchActivityBaseFragment.t1();
                if (c4063bT4 != null) {
                    com.apple.android.music.metrics.b.J(c4063bT4.getContext(), "Search", string, SearchEvent.ActionType.submit, 0, null, "keyboard");
                }
            }
            Bundle bundle2 = new Bundle();
            Integer numValueOf2 = viewPager2V1 != null ? Integer.valueOf(viewPager2V1.getCurrentItem()) : null;
            kotlin.jvm.internal.l.d(numValueOf2);
            bundle2.putInt("source_selected_tab_search", numValueOf2.intValue());
            bundle2.putInt("intent_key_fragments_to_pop", searchActivityBaseFragment.numOfFragmentsToPop + 1);
            DialogHostFragmentKt.f(searchActivityBaseFragment, bundle2);
            CustomSearchView customSearchView = searchActivityBaseFragment.f48950b;
            if (customSearchView != null) {
                customSearchView.clearFocus();
            }
            M9.p.p(M.g(searchActivityBaseFragment), R.id.results_search_fragment, bundle2, null, null, 12);
        } else {
            Objects.toString(viewPager2V1);
            if (viewPager2V1 == null) {
                return Kh.i.f11080a;
            }
            viewPager2V1.getCurrentItem();
            if (viewPager2V1.getCurrentItem() != 0) {
                Objects.toString(searchActivityBaseFragment.s1());
                Search2LibraryFragment search2LibraryFragmentS4 = searchActivityBaseFragment.s1();
                if (search2LibraryFragmentS4 != null) {
                    search2LibraryFragmentS4.f48888h0 = true;
                }
                Search2LibraryFragment search2LibraryFragmentS5 = searchActivityBaseFragment.s1();
                if (search2LibraryFragmentS5 != null) {
                    com.apple.android.music.metrics.b.J(search2LibraryFragmentS5, "Search", string, SearchEvent.ActionType.input, 0, null, "keyboard");
                }
                Search2LibraryFragment search2LibraryFragmentS6 = searchActivityBaseFragment.s1();
                if (search2LibraryFragmentS6 != null) {
                    search2LibraryFragmentS6.K1(string);
                }
                if (searchActivityBaseFragment.isAddMusicMode() && searchActivityBaseFragment.getPlaylistSession() != null && (c4063bT1 = searchActivityBaseFragment.t1()) != null && (eVar = c4063bT1.f2836U) != null) {
                    eVar.f5242U.clear();
                }
                return Kh.i.f11080a;
            }
            Objects.toString(searchActivityBaseFragment.t1());
            C4063b c4063bT5 = searchActivityBaseFragment.t1();
            if (c4063bT5 != null) {
                c4063bT5.f48986g0 = true;
            }
            C4063b c4063bT6 = searchActivityBaseFragment.t1();
            if (c4063bT6 != null && (view = c4063bT6.getView()) != null) {
                view.post(new Q1(c4063bT6, string, 1));
            }
            C4063b c4063bT7 = searchActivityBaseFragment.t1();
            if (c4063bT7 != null) {
                c4063bT7.K1(string);
            }
        }
        return Kh.i.f11080a;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void dismissKeyboard() {
        CustomSearchView customSearchView = this.f48950b;
        if (customSearchView != null) {
            customSearchView.clearFocus();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return "Search";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Search";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageUrl() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF48913l0() {
        return false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean logPageEvent(String str) {
        setPageReadyForMetric(true);
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent event) {
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController;
        SearchHintsEpoxyController searchHintsEpoxyController;
        kotlin.jvm.internal.l.g(event, "event");
        ViewPager2 viewPager2V1 = v1();
        if (viewPager2V1 != null) {
            viewPager2V1.getCurrentItem();
        }
        if (v1() == null) {
            return;
        }
        ViewPager2 viewPager2V2 = v1();
        if (viewPager2V2 == null || viewPager2V2.getCurrentItem() != 0) {
            Search2LibraryFragment search2LibraryFragmentS1 = s1();
            if (search2LibraryFragmentS1 == null || (searchLibraryTopHintsEpoxyController = search2LibraryFragmentS1.f48889i0) == null) {
                return;
            }
            searchLibraryTopHintsEpoxyController.onAddToLibrarySuccessMLEvent(event);
            return;
        }
        C4063b c4063bT1 = t1();
        if (c4063bT1 == null || (searchHintsEpoxyController = c4063bT1.f48987h0) == null) {
            return;
        }
        searchHintsEpoxyController.onAddToLibrarySuccessMLEvent(event);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SearchViewModel<?> searchViewModel = null;
        if (bundle != null) {
            this.f48951c = bundle.getBoolean("orientation_change", false);
            this.f48952d = bundle.getCharSequence("previous_search_query", null);
        }
        ActivityC2871t activity = getActivity();
        if (activity != null) {
            p413u3.d dVar = new p413u3.d(activity.getViewModelStore(), new p184ic.b(this.metricsPageRenderEvent), activity.getDefaultViewModelCreationExtras());
            p445vi.d dVarK = p287ni.a.k(SearchViewModel.class);
            String strH = dVarK.h();
            if (strH == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            searchViewModel = (SearchViewModel) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        }
        this.f48957j = searchViewModel;
        Bundle arguments = getArguments();
        if (arguments == null || !isAddMusicMode()) {
            return;
        }
        this.f48954f = arguments.getInt("intent_key_playlist_track_count", 0);
        this.numOfFragmentsToPop = arguments.getInt("intent_key_fragments_to_pop", 0);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        AbstractC5997lc abstractC5997lc;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        setPlayActivityFeatureName("search");
        AbstractC6175w4 abstractC6175w4 = (AbstractC6175w4) androidx.databinding.g.d(inflater, R.layout.fragment_global_search, viewGroup, false, androidx.databinding.g.f30585b);
        this.f48949a = abstractC6175w4;
        View view = abstractC6175w4 != null ? abstractC6175w4.f30564d : null;
        Bundle arguments = getArguments();
        if (arguments != null && isAddMusicMode()) {
            this.f48954f = arguments.getInt("intent_key_playlist_track_count", 0);
            this.numOfFragmentsToPop = arguments.getInt("intent_key_fragments_to_pop", 0);
        }
        AbstractC6175w4 abstractC6175w5 = this.f48949a;
        if (abstractC6175w5 != null) {
            abstractC6175w5.g0(getViewLifecycleOwner());
            abstractC6175w5.q0(getMainViewModel().getLiveStatusBarHeight());
            abstractC6175w5.p0(isAddMusicMode());
            AbstractC5997lc abstractC5997lc2 = abstractC6175w5.f73738Y;
            ImageButton btnBack = abstractC5997lc2.f72906X;
            kotlin.jvm.internal.l.f(btnBack, "btnBack");
            btnBack.setVisibility(0);
            btnBack.setOnClickListener(new k(this, 0));
            Bundle arguments2 = getArguments();
            if (arguments2 != null && DialogHostFragmentKt.c(arguments2)) {
                abstractC6175w5.o0(Float.valueOf(getResources().getDimension(R.dimen.playlist_item_margin_horizontal)));
                RelativeLayout landingFragmentSearchView = abstractC5997lc2.f72909a0;
                kotlin.jvm.internal.l.f(landingFragmentSearchView, "landingFragmentSearchView");
                landingFragmentSearchView.setPadding(landingFragmentSearchView.getPaddingLeft(), 0, landingFragmentSearchView.getPaddingRight(), landingFragmentSearchView.getPaddingBottom());
                btnBack.setVisibility(8);
                ImageButton btnCheck = abstractC5997lc2.f72907Y;
                kotlin.jvm.internal.l.f(btnCheck, "btnCheck");
                btnCheck.setVisibility(8);
                btnCheck.setOnClickListener(new l(this, 0));
            }
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            arguments3.getBoolean("search_add_playlist_song", false);
        }
        String string = (arguments3 != null ? arguments3.getString("SEARCH_TERM") : null) != null ? arguments3.getString("SEARCH_TERM") : null;
        AbstractC6175w4 abstractC6175w6 = this.f48949a;
        CustomSearchView customSearchView = (abstractC6175w6 == null || (abstractC5997lc = abstractC6175w6.f73738Y) == null) ? null : abstractC5997lc.f72911c0;
        this.f48950b = customSearchView;
        if (customSearchView != null) {
            customSearchView.setOnCloseListener(new D9.o(this, 4));
        }
        CustomSearchView customSearchView2 = this.f48950b;
        EditText editText = customSearchView2 != null ? (EditText) customSearchView2.findViewById(R.id.search_src_text) : null;
        if (editText != null) {
            editText.setTextDirection(2);
            editText.setTextAlignment(2);
        }
        if (string == null || Gj.A.k0(string).toString().length() == 0) {
            CustomSearchView customSearchView3 = this.f48950b;
            if (customSearchView3 != null) {
                customSearchView3.clearFocus();
            }
        } else {
            CustomSearchView customSearchView4 = this.f48950b;
            if (customSearchView4 != null) {
                customSearchView4.s(string, false);
            }
        }
        CustomSearchView customSearchView5 = this.f48950b;
        if (customSearchView5 != null) {
            customSearchView5.setOnQueryTextFocusChangeListener(new m(this, 0));
        }
        BagConfig bagConfigB = C1151a.b();
        CustomSearchView customSearchView6 = this.f48950b;
        if (customSearchView6 != null) {
            customSearchView6.setQueryHint(getString((bagConfigB == null || !bagConfigB.getIsSearchLyricsEnabled()) ? R.string.search_apple_music : R.string.search_hint_complete));
        }
        x1();
        if (string != null) {
            this.f48953e = true;
            CustomSearchView customSearchView7 = this.f48950b;
            if (customSearchView7 != null) {
                customSearchView7.s(string, true);
            }
        }
        setPageReadyForMetric(true);
        if (this.f48951c) {
            CharSequence charSequence = this.f48952d;
            if (charSequence != null) {
                String strValueOf = String.valueOf(charSequence);
                int length = strValueOf.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = kotlin.jvm.internal.l.h(strValueOf.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        }
                        length--;
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                if (strValueOf.subSequence(i10, length + 1).toString().length() == 0) {
                    CustomSearchView customSearchView8 = this.f48950b;
                    if (customSearchView8 != null) {
                        customSearchView8.clearFocus();
                    }
                } else {
                    CustomSearchView customSearchView9 = this.f48950b;
                    if (customSearchView9 != null) {
                        customSearchView9.s(strValueOf, false);
                    }
                }
                this.f48953e = false;
                CustomSearchView customSearchView10 = this.f48950b;
                if (customSearchView10 != null) {
                    customSearchView10.s(strValueOf, true);
                }
            }
        } else if (u1() == null) {
            w1();
            return view;
        }
        return view;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        super.onDestroy();
        this.l = null;
        this.f48957j = null;
        this.f48958k = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        CustomSearchView customSearchView;
        CustomSearchView customSearchView2 = this.f48950b;
        if (customSearchView2 != null) {
            customSearchView2.setOnQueryTextListener(null);
        }
        CustomSearchView customSearchView3 = this.f48950b;
        if (customSearchView3 != null) {
            customSearchView3.setOnQueryTextFocusChangeListener(null);
        }
        CustomSearchView customSearchView4 = this.f48950b;
        if (customSearchView4 != null) {
            customSearchView4.setOnCloseListener(null);
        }
        a aVar = this.l;
        if (aVar != null && (customSearchView = this.f48950b) != null) {
            customSearchView.removeOnLayoutChangeListener(aVar);
        }
        CustomSearchView customSearchView5 = this.f48950b;
        if (customSearchView5 != null) {
            customSearchView5.s("", false);
        }
        this.f48950b = null;
        Hh.i iVar = this.f48955g;
        if (iVar != null && !iVar.e()) {
            Hh.i iVar2 = this.f48955g;
            if (iVar2 != null) {
                Eh.b.a(iVar2);
            }
            this.f48955g = null;
        }
        this.f48952d = null;
        this.f48949a = null;
        super.onDestroyView();
    }

    public final void onEventMainThread(ConnectedToNetworkEvent event) {
        if (canLoadContent() && C1151a.b() == null) {
            ConfigurationStore configurationStoreD = D1.v.e().d();
            androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            ConfigurationStore.awaitBagConfigWithTimeout$default(configurationStoreD, E.a.g(viewLifecycleOwner), new C3301m0(this, 3), null, 0L, 12, null);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        if (item.getItemId() != R.id.menu_item_positive_option) {
            return super.onOptionsItemSelected(item);
        }
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.c(arguments)) {
            return false;
        }
        popUntilAddMusicFragment();
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent event) {
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController;
        SearchHintsEpoxyController searchHintsEpoxyController;
        kotlin.jvm.internal.l.g(event, "event");
        ViewPager2 viewPager2V1 = v1();
        if (viewPager2V1 != null) {
            viewPager2V1.getCurrentItem();
        }
        if (v1() == null) {
            return;
        }
        ViewPager2 viewPager2V2 = v1();
        if (viewPager2V2 == null || viewPager2V2.getCurrentItem() != 0) {
            Search2LibraryFragment search2LibraryFragmentS1 = s1();
            if (search2LibraryFragmentS1 == null || (searchLibraryTopHintsEpoxyController = search2LibraryFragmentS1.f48889i0) == null) {
                return;
            }
            searchLibraryTopHintsEpoxyController.onRemoveFromLibraryFailedMLEvent(event);
            return;
        }
        C4063b c4063bT1 = t1();
        if (c4063bT1 == null || (searchHintsEpoxyController = c4063bT1.f48987h0) == null) {
            return;
        }
        searchHintsEpoxyController.onRemoveFromLibraryFailedMLEvent(event);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent event) {
        Search2PageResultsViewModel search2PageResultsViewModelJ1;
        SearchHintsEpoxyController searchHintsEpoxyController;
        kotlin.jvm.internal.l.g(event, "event");
        ViewPager2 viewPager2V1 = v1();
        if (viewPager2V1 != null) {
            viewPager2V1.getCurrentItem();
        }
        if (v1() == null) {
            return;
        }
        ViewPager2 viewPager2V2 = v1();
        if (viewPager2V2 == null || viewPager2V2.getCurrentItem() != 0) {
            Search2LibraryFragment search2LibraryFragmentS1 = s1();
            if (search2LibraryFragmentS1 == null || (search2PageResultsViewModelJ1 = search2LibraryFragmentS1.J1()) == null) {
                return;
            }
            search2PageResultsViewModelJ1.removeItemForSearchSection(event, p515z9.f.TOP_RESULTS);
            return;
        }
        C4063b c4063bT1 = t1();
        if (c4063bT1 == null || (searchHintsEpoxyController = c4063bT1.f48987h0) == null) {
            return;
        }
        searchHintsEpoxyController.onRemoveFromLibrarySuccessMLEvent(event);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent event) {
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController;
        SearchHintsEpoxyController searchHintsEpoxyController;
        kotlin.jvm.internal.l.g(event, "event");
        ViewPager2 viewPager2V1 = v1();
        if (viewPager2V1 != null) {
            viewPager2V1.getCurrentItem();
        }
        if (v1() == null) {
            return;
        }
        ViewPager2 viewPager2V2 = v1();
        if (viewPager2V2 == null || viewPager2V2.getCurrentItem() != 0) {
            Search2LibraryFragment search2LibraryFragmentS1 = s1();
            if (search2LibraryFragmentS1 == null || (searchLibraryTopHintsEpoxyController = search2LibraryFragmentS1.f48889i0) == null) {
                return;
            }
            searchLibraryTopHintsEpoxyController.onRemoveOfflineAvailableSuccessMLEvent(event);
            return;
        }
        C4063b c4063bT1 = t1();
        if (c4063bT1 == null || (searchHintsEpoxyController = c4063bT1.f48987h0) == null) {
            return;
        }
        searchHintsEpoxyController.onRemoveOfflineAvailableSuccessMLEvent(event);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        SearchViewModel<?> searchViewModel = this.f48957j;
        if (searchViewModel != null ? kotlin.jvm.internal.l.c(searchViewModel.isSearchCloseButtonClicked(), Boolean.TRUE) : false) {
            SearchViewModel<?> searchViewModel2 = this.f48957j;
            if (searchViewModel2 != null) {
                searchViewModel2.setSearchCloseButtonClicked(Boolean.FALSE);
            }
            CustomSearchView customSearchView = this.f48950b;
            if (customSearchView != null) {
                customSearchView.s("", false);
            }
            w1();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSVPlaylistSessionEvent(com.apple.android.medialibrary.playlist.events.f svPlaylistSessionEvent) {
        kotlin.jvm.internal.l.g(svPlaylistSessionEvent, "svPlaylistSessionEvent");
        toString();
        svPlaylistSessionEvent.toString();
        if (svPlaylistSessionEvent.f37813a == com.apple.android.medialibrary.playlist.events.f.a.DUPLICATES_DIALOG) {
            super.onSVPlaylistSessionEvent(svPlaylistSessionEvent);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("orientation_change", requireActivity().isChangingConfigurations());
        CustomSearchView customSearchView = this.f48950b;
        if (customSearchView != null) {
            outState.putCharSequence("previous_search_query", customSearchView.getQuery());
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() throws Throwable {
        super.onStart();
        p248lh.b.b().j(0, this, false);
        Hh.i iVar = this.f48955g;
        if (iVar != null) {
            Eh.b.a(iVar);
        }
        x1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        Hh.i iVar = this.f48955g;
        if (iVar != null && !iVar.e()) {
            Hh.i iVar2 = this.f48955g;
            if (iVar2 != null) {
                Eh.b.a(iVar2);
            }
            this.f48955g = null;
        }
        p248lh.b.b().l(this);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        CustomSearchView customSearchView = this.f48950b;
        if (customSearchView != null) {
            customSearchView.addOnLayoutChangeListener(this.l);
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void refreshAdapter(int i10) {
        ViewPager2 viewPager2V1 = v1();
        if (viewPager2V1 == null || viewPager2V1.getCurrentItem() != 0) {
            s1();
        } else {
            t1();
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        CustomSearchView customSearchView = this.f48950b;
        if (customSearchView != null) {
            customSearchView.s(String.valueOf(customSearchView.getQuery()), true);
        }
    }

    public final Search2LibraryFragment s1() {
        androidx.fragment.app.G childFragmentManager;
        if (u1() != null) {
            ComponentCallbacksC2867o componentCallbacksC2867oU1 = u1();
            ComponentCallbacksC2867o componentCallbacksC2867oE = (componentCallbacksC2867oU1 == null || (childFragmentManager = componentCallbacksC2867oU1.getChildFragmentManager()) == null) ? null : childFragmentManager.E("f1");
            if (componentCallbacksC2867oE != null) {
                return (Search2LibraryFragment) componentCallbacksC2867oE;
            }
        }
        return null;
    }

    public final C4063b t1() {
        androidx.fragment.app.G childFragmentManager;
        if (u1() != null) {
            ComponentCallbacksC2867o componentCallbacksC2867oU1 = u1();
            ComponentCallbacksC2867o componentCallbacksC2867oE = (componentCallbacksC2867oU1 == null || (childFragmentManager = componentCallbacksC2867oU1.getChildFragmentManager()) == null) ? null : childFragmentManager.E("f0");
            if (componentCallbacksC2867oE != null) {
                return (C4063b) componentCallbacksC2867oE;
            }
        }
        return null;
    }

    public final ComponentCallbacksC2867o u1() {
        if (isAdded()) {
            return getChildFragmentManager().E("SEARCH_VIEW_PAGER_FRAGMENT_TAG");
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.P0
    public final boolean useWidescreenLayout() {
        float f10 = f1.g().widthPixels;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return f1.c(f10, AppleMusicApplication.a.a()) > 700.0f;
    }

    public final ViewPager2 v1() {
        ComponentCallbacksC2867o componentCallbacksC2867oU1;
        if (isAdded() && (componentCallbacksC2867oU1 = u1()) != null) {
            return ((SearchViewPagerFragment) componentCallbacksC2867oU1).f48978f0;
        }
        return null;
    }

    public final void w1() {
        RecentlySearchedFragment recentlySearchedFragment = (RecentlySearchedFragment) (isAdded() ? getChildFragmentManager().E("SEARCH_RECENTLY_SEARCHED_FRAGMENT_TAG") : null);
        ComponentCallbacksC2867o componentCallbacksC2867oU1 = u1();
        if (componentCallbacksC2867oU1 != null) {
            androidx.fragment.app.G childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            C2853a c2853a = new C2853a(childFragmentManager);
            c2853a.m(componentCallbacksC2867oU1);
            c2853a.j();
        }
        if (recentlySearchedFragment != null) {
            androidx.fragment.app.G childFragmentManager2 = getChildFragmentManager();
            childFragmentManager2.getClass();
            C2853a c2853a2 = new C2853a(childFragmentManager2);
            c2853a2.e(R.id.fragment_container, recentlySearchedFragment, "SEARCH_RECENTLY_SEARCHED_FRAGMENT_TAG");
            c2853a2.j();
            return;
        }
        RecentlySearchedFragment recentlySearchedFragment2 = new RecentlySearchedFragment();
        if (isAddMusicMode()) {
            Bundle bundle = new Bundle();
            DialogHostFragmentKt.f(this, bundle);
            bundle.putBoolean("intent_key_library_add_music", true);
            bundle.putInt("intent_key_playlist_track_count", this.f48954f);
            recentlySearchedFragment2.setArguments(bundle);
        }
        androidx.fragment.app.G childFragmentManager3 = getChildFragmentManager();
        childFragmentManager3.getClass();
        C2853a c2853a3 = new C2853a(childFragmentManager3);
        c2853a3.d(R.id.fragment_container, recentlySearchedFragment2, "SEARCH_RECENTLY_SEARCHED_FRAGMENT_TAG", 1);
        c2853a3.j();
    }

    public final void x1() throws Throwable {
        Xh.b bVarA = com.apple.android.music.search.f.a(this.f48950b);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        p522zh.i<R> iVarM = bVarA.n().i(p502yh.a.a()).m(new C2.g(this));
        C2.h hVar = new C2.h(this);
        iVarM.getClass();
        this.f48955g = new Kh.q(iVarM, hVar).j(Fh.a.f4431d, Fh.a.f4432e);
    }
}
