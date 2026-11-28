package com.apple.android.music.search.fragments.viewpager;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.databinding.C8878g;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.InterfaceC9131C;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.medialibrary.playlist.events.C10512f;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.fragment.C11003m0;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.events.ConnectedToNetworkEvent;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.SearchEvent;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.search.C14662f;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search2.RecentlySearchedFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import com.apple.android.music.utils.C15557f1;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p046C2.C0481g;
import p046C2.C0482h;
import p067D1.C0767v;
import p075D9.C0838o;
import p087E.C0911a;
import p089E1.C0953M;
import p1000zh.AbstractC25923i;
import p105Eh.EnumC1101b;
import p118F9.C1369o;
import p126Fh.C1434a;
import p140Ga.C1630e;
import p149Gj.C1708A;
import p150H.C1787a;
import p167Hh.C1976i;
import p196J4.RunnableC2621Q1;
import p230Kh.C3328i;
import p230Kh.C3336q;
import p262M9.C3671p;
import p494Xh.C7846b;
import p694ic.C19138b;
import p753lh.C20390b;
import p829q8.AbstractC22521lc;
import p829q8.AbstractC22700w4;
import p890u3.C23411d;
import p979yh.C25431a;
import p993z9.EnumC25768f;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "Lcom/apple/android/music/events/ConnectedToNetworkEvent;", "event", "", "onEventMainThread", "(Lcom/apple/android/music/events/ConnectedToNetworkEvent;)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SearchActivityBaseFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ int f50314x = 0;

    /* JADX INFO: renamed from: a */
    public AbstractC22700w4 f50315a;

    /* JADX INFO: renamed from: b */
    public CustomSearchView f50316b;

    /* JADX INFO: renamed from: c */
    public boolean f50317c;

    /* JADX INFO: renamed from: d */
    public CharSequence f50318d;

    /* JADX INFO: renamed from: e */
    public boolean f50319e;

    /* JADX INFO: renamed from: f */
    public int f50320f;

    /* JADX INFO: renamed from: g */
    public C1976i f50321g;

    /* JADX INFO: renamed from: h */
    public boolean f50322h;

    /* JADX INFO: renamed from: j */
    public SearchViewModel<?> f50323j;

    /* JADX INFO: renamed from: k */
    public String f50324k;

    /* JADX INFO: renamed from: l */
    public ViewOnLayoutChangeListenerC14708a f50325l = new ViewOnLayoutChangeListenerC14708a();

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC14708a implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC14708a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            int i18 = SearchActivityBaseFragment.f50314x;
            if (i10 == 0 && i12 == 0 && i13 == 0 && i11 == 0) {
                return;
            }
            SearchActivityBaseFragment searchActivityBaseFragment = SearchActivityBaseFragment.this;
            SearchViewModel<?> searchViewModel = searchActivityBaseFragment.f50323j;
            if (searchViewModel != null ? C19981l.m26521c(searchViewModel.getShowSearchKeyboardAutomatically(), Boolean.TRUE) : false) {
                SearchViewModel<?> searchViewModel2 = searchActivityBaseFragment.f50323j;
                if (searchViewModel2 != null) {
                    searchViewModel2.setShowSearchKeyboardAutomatically(Boolean.FALSE);
                }
                CustomSearchView customSearchView = searchActivityBaseFragment.f50316b;
                if (customSearchView != null) {
                    customSearchView.setIconified(false);
                }
            }
            CustomSearchView customSearchView2 = searchActivityBaseFragment.f50316b;
            if (customSearchView2 != null) {
                customSearchView2.setIconifiedByDefault(false);
            }
        }
    }

    /* JADX INFO: renamed from: r1 */
    public static C3328i m18907r1(SearchActivityBaseFragment searchActivityBaseFragment, C14662f.a searchViewQueryTextEvent) {
        C14719b c14719bM18909t1;
        C1630e c1630e;
        View view;
        C19981l.m26525g(searchViewQueryTextEvent, "searchViewQueryTextEvent");
        String str = searchViewQueryTextEvent.f50200a;
        C19981l.m26522d(str);
        String string = C1708A.m2880k0(str).toString();
        SearchViewModel<?> searchViewModel = searchActivityBaseFragment.f50323j;
        if (searchViewModel != null) {
            searchViewModel.setCurrentQueryTerm(string);
        }
        ViewPager2 viewPager2M18911v1 = searchActivityBaseFragment.m18911v1();
        boolean z10 = false;
        if (viewPager2M18911v1 == null && !TextUtils.isEmpty(string)) {
            SearchViewPagerFragment searchViewPagerFragment = new SearchViewPagerFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("intent_key_library_add_music", searchActivityBaseFragment.isAddMusicMode());
            bundle.putInt("intent_key_playlist_track_count", searchActivityBaseFragment.f50320f);
            bundle.putInt("intent_key_fragments_to_pop", searchActivityBaseFragment.numOfFragmentsToPop);
            DialogHostFragmentKt.m15263f(searchActivityBaseFragment, bundle);
            searchViewPagerFragment.setArguments(bundle);
            if (!searchActivityBaseFragment.getChildFragmentManager().m12166Q()) {
                AbstractC8989G childFragmentManager = searchActivityBaseFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                C9008a c9008a = new C9008a(childFragmentManager);
                c9008a.m12269e(R.id.fragment_container, searchViewPagerFragment, "SEARCH_VIEW_PAGER_FRAGMENT_TAG");
                c9008a.m12297h(false);
            }
            return C3328i.f11205a;
        }
        boolean z11 = searchViewQueryTextEvent.f50201b;
        if (!z11) {
            SearchViewModel<?> searchViewModel2 = searchActivityBaseFragment.f50323j;
            if (str.equals(searchViewModel2 != null ? searchViewModel2.getQueryTerm() : null)) {
                z10 = true;
            }
        }
        if (!z10 && TextUtils.isEmpty(string)) {
            String str2 = searchActivityBaseFragment.f50324k;
            if (str2 != null && !C1708A.m2860Q(str2)) {
                String str3 = searchActivityBaseFragment.f50324k;
                Integer numValueOf = str3 != null ? Integer.valueOf(str3.length()) : null;
                C19981l.m26522d(numValueOf);
                if (numValueOf.intValue() > 1) {
                    ViewPager2 viewPager2M18911v2 = searchActivityBaseFragment.m18911v1();
                    if (viewPager2M18911v2 == null || viewPager2M18911v2.getCurrentItem() != 0) {
                        Search2LibraryFragment search2LibraryFragmentM18908s1 = searchActivityBaseFragment.m18908s1();
                        if (search2LibraryFragmentM18908s1 != null) {
                            EnumC13331b.m16923v(search2LibraryFragmentM18908s1.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "clearText", null);
                        }
                    } else {
                        C14719b c14719bM18909t2 = searchActivityBaseFragment.m18909t1();
                        if (c14719bM18909t2 != null) {
                            EnumC13331b.m16923v(c14719bM18909t2.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "clearText", null);
                        }
                    }
                }
            }
            searchActivityBaseFragment.m18912w1();
            return C3328i.f11205a;
        }
        searchActivityBaseFragment.f50324k = string;
        if (z11 || searchActivityBaseFragment.f50319e || z10) {
            SearchViewModel<?> searchViewModel3 = searchActivityBaseFragment.f50323j;
            if (searchViewModel3 != null) {
                searchViewModel3.setNewSearchTerm(string);
            }
            if (viewPager2M18911v1 != null && viewPager2M18911v1.getCurrentItem() == 1 && !C1369o.m2323t()) {
                return C3328i.f11205a;
            }
            if (viewPager2M18911v1 != null && viewPager2M18911v1.getCurrentItem() == 0 && (!searchActivityBaseFragment.canLoadContent() || C1787a.m3016b() == null)) {
                return C3328i.f11205a;
            }
            ViewPager2 viewPager2M18911v3 = searchActivityBaseFragment.m18911v1();
            if (viewPager2M18911v3 == null || viewPager2M18911v3.getCurrentItem() != 0) {
                Search2LibraryFragment search2LibraryFragmentM18908s2 = searchActivityBaseFragment.m18908s1();
                if (search2LibraryFragmentM18908s2 != null) {
                    EnumC13331b.m16922u(search2LibraryFragmentM18908s2.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "search", null, null, null, null, "keyboard");
                }
            } else {
                C14719b c14719bM18909t3 = searchActivityBaseFragment.m18909t1();
                if (c14719bM18909t3 != null) {
                    EnumC13331b.m16922u(c14719bM18909t3.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "search", null, null, null, null, "keyboard");
                }
            }
            ViewPager2 viewPager2M18911v4 = searchActivityBaseFragment.m18911v1();
            if (viewPager2M18911v4 == null || viewPager2M18911v4.getCurrentItem() != 0) {
                Search2LibraryFragment search2LibraryFragmentM18908s3 = searchActivityBaseFragment.m18908s1();
                if (search2LibraryFragmentM18908s3 != null) {
                    EnumC13331b.m16903J(search2LibraryFragmentM18908s3, "Search", string, SearchEvent.ActionType.submit, 0, null, "keyboard");
                }
            } else {
                C14719b c14719bM18909t4 = searchActivityBaseFragment.m18909t1();
                if (c14719bM18909t4 != null) {
                    EnumC13331b.m16903J(c14719bM18909t4.getContext(), "Search", string, SearchEvent.ActionType.submit, 0, null, "keyboard");
                }
            }
            Bundle bundle2 = new Bundle();
            Integer numValueOf2 = viewPager2M18911v1 != null ? Integer.valueOf(viewPager2M18911v1.getCurrentItem()) : null;
            C19981l.m26522d(numValueOf2);
            bundle2.putInt("source_selected_tab_search", numValueOf2.intValue());
            bundle2.putInt("intent_key_fragments_to_pop", searchActivityBaseFragment.numOfFragmentsToPop + 1);
            DialogHostFragmentKt.m15263f(searchActivityBaseFragment, bundle2);
            CustomSearchView customSearchView = searchActivityBaseFragment.f50316b;
            if (customSearchView != null) {
                customSearchView.clearFocus();
            }
            C3671p.m5699p(C0953M.m1666g(searchActivityBaseFragment), R.id.results_search_fragment, bundle2, null, null, 12);
        } else {
            Objects.toString(viewPager2M18911v1);
            if (viewPager2M18911v1 == null) {
                return C3328i.f11205a;
            }
            viewPager2M18911v1.getCurrentItem();
            if (viewPager2M18911v1.getCurrentItem() != 0) {
                Objects.toString(searchActivityBaseFragment.m18908s1());
                Search2LibraryFragment search2LibraryFragmentM18908s4 = searchActivityBaseFragment.m18908s1();
                if (search2LibraryFragmentM18908s4 != null) {
                    search2LibraryFragmentM18908s4.f50253h0 = true;
                }
                Search2LibraryFragment search2LibraryFragmentM18908s5 = searchActivityBaseFragment.m18908s1();
                if (search2LibraryFragmentM18908s5 != null) {
                    EnumC13331b.m16903J(search2LibraryFragmentM18908s5, "Search", string, SearchEvent.ActionType.input, 0, null, "keyboard");
                }
                Search2LibraryFragment search2LibraryFragmentM18908s6 = searchActivityBaseFragment.m18908s1();
                if (search2LibraryFragmentM18908s6 != null) {
                    search2LibraryFragmentM18908s6.m18898K1(string);
                }
                if (searchActivityBaseFragment.isAddMusicMode() && searchActivityBaseFragment.getPlaylistSession() != null && (c14719bM18909t1 = searchActivityBaseFragment.m18909t1()) != null && (c1630e = c14719bM18909t1.f2838U) != null) {
                    c1630e.f5280U.clear();
                }
                return C3328i.f11205a;
            }
            Objects.toString(searchActivityBaseFragment.m18909t1());
            C14719b c14719bM18909t5 = searchActivityBaseFragment.m18909t1();
            if (c14719bM18909t5 != null) {
                c14719bM18909t5.f50353g0 = true;
            }
            C14719b c14719bM18909t6 = searchActivityBaseFragment.m18909t1();
            if (c14719bM18909t6 != null && (view = c14719bM18909t6.getView()) != null) {
                view.post(new RunnableC2621Q1(c14719bM18909t6, string, 1));
            }
            C14719b c14719bM18909t7 = searchActivityBaseFragment.m18909t1();
            if (c14719bM18909t7 != null) {
                c14719bM18909t7.m18940K1(string);
            }
        }
        return C3328i.f11205a;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void dismissKeyboard() {
        CustomSearchView customSearchView = this.f50316b;
        if (customSearchView != null) {
            customSearchView.clearFocus();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return "Search";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Search";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF50278l0() {
        return false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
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
        C19981l.m26525g(event, "event");
        ViewPager2 viewPager2M18911v1 = m18911v1();
        if (viewPager2M18911v1 != null) {
            viewPager2M18911v1.getCurrentItem();
        }
        if (m18911v1() == null) {
            return;
        }
        ViewPager2 viewPager2M18911v2 = m18911v1();
        if (viewPager2M18911v2 == null || viewPager2M18911v2.getCurrentItem() != 0) {
            Search2LibraryFragment search2LibraryFragmentM18908s1 = m18908s1();
            if (search2LibraryFragmentM18908s1 == null || (searchLibraryTopHintsEpoxyController = search2LibraryFragmentM18908s1.f50254i0) == null) {
                return;
            }
            searchLibraryTopHintsEpoxyController.onAddToLibrarySuccessMLEvent(event);
            return;
        }
        C14719b c14719bM18909t1 = m18909t1();
        if (c14719bM18909t1 == null || (searchHintsEpoxyController = c14719bM18909t1.f50354h0) == null) {
            return;
        }
        searchHintsEpoxyController.onAddToLibrarySuccessMLEvent(event);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SearchViewModel<?> searchViewModel = null;
        if (bundle != null) {
            this.f50317c = bundle.getBoolean("orientation_change", false);
            this.f50318d = bundle.getCharSequence("previous_search_query", null);
        }
        ActivityC9033t activity = getActivity();
        if (activity != null) {
            C23411d c23411d = new C23411d(activity.getViewModelStore(), new C19138b(this.metricsPageRenderEvent), activity.getDefaultViewModelCreationExtras());
            InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(SearchViewModel.class);
            String strMo26514h = interfaceC23815dM27454k.mo26514h();
            if (strMo26514h == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            searchViewModel = (SearchViewModel) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        }
        this.f50323j = searchViewModel;
        Bundle arguments = getArguments();
        if (arguments == null || !isAddMusicMode()) {
            return;
        }
        this.f50320f = arguments.getInt("intent_key_playlist_track_count", 0);
        this.numOfFragmentsToPop = arguments.getInt("intent_key_fragments_to_pop", 0);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        AbstractC22521lc abstractC22521lc;
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        setPlayActivityFeatureName("search");
        AbstractC22700w4 abstractC22700w4 = (AbstractC22700w4) C8878g.m11715d(inflater, R.layout.fragment_global_search, viewGroup, false, C8878g.f31039b);
        this.f50315a = abstractC22700w4;
        View view = abstractC22700w4 != null ? abstractC22700w4.f31017d : null;
        Bundle arguments = getArguments();
        if (arguments != null && isAddMusicMode()) {
            this.f50320f = arguments.getInt("intent_key_playlist_track_count", 0);
            this.numOfFragmentsToPop = arguments.getInt("intent_key_fragments_to_pop", 0);
        }
        AbstractC22700w4 abstractC22700w5 = this.f50315a;
        if (abstractC22700w5 != null) {
            abstractC22700w5.mo11685g0(getViewLifecycleOwner());
            abstractC22700w5.mo29070q0(getMainViewModel().getLiveStatusBarHeight());
            abstractC22700w5.mo29069p0(isAddMusicMode());
            AbstractC22521lc abstractC22521lc2 = abstractC22700w5.f75446Y;
            ImageButton btnBack = abstractC22521lc2.f74614X;
            C19981l.m26524f(btnBack, "btnBack");
            btnBack.setVisibility(0);
            btnBack.setOnClickListener(new ViewOnClickListenerC14728k(this, 0));
            Bundle arguments2 = getArguments();
            if (arguments2 != null && DialogHostFragmentKt.m15260c(arguments2)) {
                abstractC22700w5.mo29068o0(Float.valueOf(getResources().getDimension(R.dimen.playlist_item_margin_horizontal)));
                RelativeLayout landingFragmentSearchView = abstractC22521lc2.f74617a0;
                C19981l.m26524f(landingFragmentSearchView, "landingFragmentSearchView");
                landingFragmentSearchView.setPadding(landingFragmentSearchView.getPaddingLeft(), 0, landingFragmentSearchView.getPaddingRight(), landingFragmentSearchView.getPaddingBottom());
                btnBack.setVisibility(8);
                ImageButton btnCheck = abstractC22521lc2.f74615Y;
                C19981l.m26524f(btnCheck, "btnCheck");
                btnCheck.setVisibility(8);
                btnCheck.setOnClickListener(new ViewOnClickListenerC14729l(this, 0));
            }
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            arguments3.getBoolean("search_add_playlist_song", false);
        }
        String string = (arguments3 != null ? arguments3.getString("SEARCH_TERM") : null) != null ? arguments3.getString("SEARCH_TERM") : null;
        AbstractC22700w4 abstractC22700w6 = this.f50315a;
        CustomSearchView customSearchView = (abstractC22700w6 == null || (abstractC22521lc = abstractC22700w6.f75446Y) == null) ? null : abstractC22521lc.f74619c0;
        this.f50316b = customSearchView;
        if (customSearchView != null) {
            customSearchView.setOnCloseListener(new C0838o(this, 4));
        }
        CustomSearchView customSearchView2 = this.f50316b;
        EditText editText = customSearchView2 != null ? (EditText) customSearchView2.findViewById(R.id.search_src_text) : null;
        if (editText != null) {
            editText.setTextDirection(2);
            editText.setTextAlignment(2);
        }
        if (string == null || C1708A.m2880k0(string).toString().length() == 0) {
            CustomSearchView customSearchView3 = this.f50316b;
            if (customSearchView3 != null) {
                customSearchView3.clearFocus();
            }
        } else {
            CustomSearchView customSearchView4 = this.f50316b;
            if (customSearchView4 != null) {
                customSearchView4.m11309s(string, false);
            }
        }
        CustomSearchView customSearchView5 = this.f50316b;
        if (customSearchView5 != null) {
            customSearchView5.setOnQueryTextFocusChangeListener(new ViewOnFocusChangeListenerC14730m(this, 0));
        }
        BagConfig bagConfigM3016b = C1787a.m3016b();
        CustomSearchView customSearchView6 = this.f50316b;
        if (customSearchView6 != null) {
            customSearchView6.setQueryHint(getString((bagConfigM3016b == null || !bagConfigM3016b.getIsSearchLyricsEnabled()) ? R.string.search_apple_music : R.string.search_hint_complete));
        }
        m18913x1();
        if (string != null) {
            this.f50319e = true;
            CustomSearchView customSearchView7 = this.f50316b;
            if (customSearchView7 != null) {
                customSearchView7.m11309s(string, true);
            }
        }
        setPageReadyForMetric(true);
        if (this.f50317c) {
            CharSequence charSequence = this.f50318d;
            if (charSequence != null) {
                String strValueOf = String.valueOf(charSequence);
                int length = strValueOf.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = C19981l.m26526h(strValueOf.charAt(!z10 ? i10 : length), 32) <= 0;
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
                    CustomSearchView customSearchView8 = this.f50316b;
                    if (customSearchView8 != null) {
                        customSearchView8.clearFocus();
                    }
                } else {
                    CustomSearchView customSearchView9 = this.f50316b;
                    if (customSearchView9 != null) {
                        customSearchView9.m11309s(strValueOf, false);
                    }
                }
                this.f50319e = false;
                CustomSearchView customSearchView10 = this.f50316b;
                if (customSearchView10 != null) {
                    customSearchView10.m11309s(strValueOf, true);
                }
            }
        } else if (m18910u1() == null) {
            m18912w1();
            return view;
        }
        return view;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        super.onDestroy();
        this.f50325l = null;
        this.f50323j = null;
        this.f50324k = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        CustomSearchView customSearchView;
        CustomSearchView customSearchView2 = this.f50316b;
        if (customSearchView2 != null) {
            customSearchView2.setOnQueryTextListener(null);
        }
        CustomSearchView customSearchView3 = this.f50316b;
        if (customSearchView3 != null) {
            customSearchView3.setOnQueryTextFocusChangeListener(null);
        }
        CustomSearchView customSearchView4 = this.f50316b;
        if (customSearchView4 != null) {
            customSearchView4.setOnCloseListener(null);
        }
        ViewOnLayoutChangeListenerC14708a viewOnLayoutChangeListenerC14708a = this.f50325l;
        if (viewOnLayoutChangeListenerC14708a != null && (customSearchView = this.f50316b) != null) {
            customSearchView.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC14708a);
        }
        CustomSearchView customSearchView5 = this.f50316b;
        if (customSearchView5 != null) {
            customSearchView5.m11309s("", false);
        }
        this.f50316b = null;
        C1976i c1976i = this.f50321g;
        if (c1976i != null && !c1976i.mo318e()) {
            C1976i c1976i2 = this.f50321g;
            if (c1976i2 != null) {
                EnumC1101b.m1809a(c1976i2);
            }
            this.f50321g = null;
        }
        this.f50318d = null;
        this.f50315a = null;
        super.onDestroyView();
    }

    public final void onEventMainThread(ConnectedToNetworkEvent event) {
        if (canLoadContent() && C1787a.m3016b() == null) {
            ConfigurationStore configurationStoreM26792d = C0767v.m1394e().m26792d();
            InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            ConfigurationStore.awaitBagConfigWithTimeout$default(configurationStoreM26792d, C0911a.m1575g(viewLifecycleOwner), new C11003m0(this, 3), null, 0L, 12, null);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem item) {
        C19981l.m26525g(item, "item");
        if (item.getItemId() != R.id.menu_item_positive_option) {
            return super.onOptionsItemSelected(item);
        }
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.m15260c(arguments)) {
            return false;
        }
        popUntilAddMusicFragment();
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent event) {
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController;
        SearchHintsEpoxyController searchHintsEpoxyController;
        C19981l.m26525g(event, "event");
        ViewPager2 viewPager2M18911v1 = m18911v1();
        if (viewPager2M18911v1 != null) {
            viewPager2M18911v1.getCurrentItem();
        }
        if (m18911v1() == null) {
            return;
        }
        ViewPager2 viewPager2M18911v2 = m18911v1();
        if (viewPager2M18911v2 == null || viewPager2M18911v2.getCurrentItem() != 0) {
            Search2LibraryFragment search2LibraryFragmentM18908s1 = m18908s1();
            if (search2LibraryFragmentM18908s1 == null || (searchLibraryTopHintsEpoxyController = search2LibraryFragmentM18908s1.f50254i0) == null) {
                return;
            }
            searchLibraryTopHintsEpoxyController.onRemoveFromLibraryFailedMLEvent(event);
            return;
        }
        C14719b c14719bM18909t1 = m18909t1();
        if (c14719bM18909t1 == null || (searchHintsEpoxyController = c14719bM18909t1.f50354h0) == null) {
            return;
        }
        searchHintsEpoxyController.onRemoveFromLibraryFailedMLEvent(event);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent event) {
        Search2PageResultsViewModel search2PageResultsViewModelM18897J1;
        SearchHintsEpoxyController searchHintsEpoxyController;
        C19981l.m26525g(event, "event");
        ViewPager2 viewPager2M18911v1 = m18911v1();
        if (viewPager2M18911v1 != null) {
            viewPager2M18911v1.getCurrentItem();
        }
        if (m18911v1() == null) {
            return;
        }
        ViewPager2 viewPager2M18911v2 = m18911v1();
        if (viewPager2M18911v2 == null || viewPager2M18911v2.getCurrentItem() != 0) {
            Search2LibraryFragment search2LibraryFragmentM18908s1 = m18908s1();
            if (search2LibraryFragmentM18908s1 == null || (search2PageResultsViewModelM18897J1 = search2LibraryFragmentM18908s1.m18897J1()) == null) {
                return;
            }
            search2PageResultsViewModelM18897J1.removeItemForSearchSection(event, EnumC25768f.TOP_RESULTS);
            return;
        }
        C14719b c14719bM18909t1 = m18909t1();
        if (c14719bM18909t1 == null || (searchHintsEpoxyController = c14719bM18909t1.f50354h0) == null) {
            return;
        }
        searchHintsEpoxyController.onRemoveFromLibrarySuccessMLEvent(event);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent event) {
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController;
        SearchHintsEpoxyController searchHintsEpoxyController;
        C19981l.m26525g(event, "event");
        ViewPager2 viewPager2M18911v1 = m18911v1();
        if (viewPager2M18911v1 != null) {
            viewPager2M18911v1.getCurrentItem();
        }
        if (m18911v1() == null) {
            return;
        }
        ViewPager2 viewPager2M18911v2 = m18911v1();
        if (viewPager2M18911v2 == null || viewPager2M18911v2.getCurrentItem() != 0) {
            Search2LibraryFragment search2LibraryFragmentM18908s1 = m18908s1();
            if (search2LibraryFragmentM18908s1 == null || (searchLibraryTopHintsEpoxyController = search2LibraryFragmentM18908s1.f50254i0) == null) {
                return;
            }
            searchLibraryTopHintsEpoxyController.onRemoveOfflineAvailableSuccessMLEvent(event);
            return;
        }
        C14719b c14719bM18909t1 = m18909t1();
        if (c14719bM18909t1 == null || (searchHintsEpoxyController = c14719bM18909t1.f50354h0) == null) {
            return;
        }
        searchHintsEpoxyController.onRemoveOfflineAvailableSuccessMLEvent(event);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        SearchViewModel<?> searchViewModel = this.f50323j;
        if (searchViewModel != null ? C19981l.m26521c(searchViewModel.isSearchCloseButtonClicked(), Boolean.TRUE) : false) {
            SearchViewModel<?> searchViewModel2 = this.f50323j;
            if (searchViewModel2 != null) {
                searchViewModel2.setSearchCloseButtonClicked(Boolean.FALSE);
            }
            CustomSearchView customSearchView = this.f50316b;
            if (customSearchView != null) {
                customSearchView.m11309s("", false);
            }
            m18912w1();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSVPlaylistSessionEvent(C10512f svPlaylistSessionEvent) {
        C19981l.m26525g(svPlaylistSessionEvent, "svPlaylistSessionEvent");
        toString();
        svPlaylistSessionEvent.toString();
        if (svPlaylistSessionEvent.f38408a == C10512f.a.DUPLICATES_DIALOG) {
            super.onSVPlaylistSessionEvent(svPlaylistSessionEvent);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle outState) {
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("orientation_change", requireActivity().isChangingConfigurations());
        CustomSearchView customSearchView = this.f50316b;
        if (customSearchView != null) {
            outState.putCharSequence("previous_search_query", customSearchView.getQuery());
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() throws Throwable {
        super.onStart();
        C20390b.m26863b().m26871j(0, this, false);
        C1976i c1976i = this.f50321g;
        if (c1976i != null) {
            EnumC1101b.m1809a(c1976i);
        }
        m18913x1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        C1976i c1976i = this.f50321g;
        if (c1976i != null && !c1976i.mo318e()) {
            C1976i c1976i2 = this.f50321g;
            if (c1976i2 != null) {
                EnumC1101b.m1809a(c1976i2);
            }
            this.f50321g = null;
        }
        C20390b.m26863b().m26873l(this);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        CustomSearchView customSearchView = this.f50316b;
        if (customSearchView != null) {
            customSearchView.addOnLayoutChangeListener(this.f50325l);
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void refreshAdapter(int i10) {
        ViewPager2 viewPager2M18911v1 = m18911v1();
        if (viewPager2M18911v1 == null || viewPager2M18911v1.getCurrentItem() != 0) {
            m18908s1();
        } else {
            m18909t1();
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        CustomSearchView customSearchView = this.f50316b;
        if (customSearchView != null) {
            customSearchView.m11309s(String.valueOf(customSearchView.getQuery()), true);
        }
    }

    /* JADX INFO: renamed from: s1 */
    public final Search2LibraryFragment m18908s1() {
        AbstractC8989G childFragmentManager;
        if (m18910u1() != null) {
            ComponentCallbacksC9028o componentCallbacksC9028oM18910u1 = m18910u1();
            ComponentCallbacksC9028o componentCallbacksC9028oM12158E = (componentCallbacksC9028oM18910u1 == null || (childFragmentManager = componentCallbacksC9028oM18910u1.getChildFragmentManager()) == null) ? null : childFragmentManager.m12158E("f1");
            if (componentCallbacksC9028oM12158E != null) {
                return (Search2LibraryFragment) componentCallbacksC9028oM12158E;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t1 */
    public final C14719b m18909t1() {
        AbstractC8989G childFragmentManager;
        if (m18910u1() != null) {
            ComponentCallbacksC9028o componentCallbacksC9028oM18910u1 = m18910u1();
            ComponentCallbacksC9028o componentCallbacksC9028oM12158E = (componentCallbacksC9028oM18910u1 == null || (childFragmentManager = componentCallbacksC9028oM18910u1.getChildFragmentManager()) == null) ? null : childFragmentManager.m12158E("f0");
            if (componentCallbacksC9028oM12158E != null) {
                return (C14719b) componentCallbacksC9028oM12158E;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: u1 */
    public final ComponentCallbacksC9028o m18910u1() {
        if (isAdded()) {
            return getChildFragmentManager().m12158E("SEARCH_VIEW_PAGER_FRAGMENT_TAG");
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.InterfaceC11560P0
    public final boolean useWidescreenLayout() {
        float f10 = C15557f1.m19403g().widthPixels;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return C15557f1.m19399c(f10, AppleMusicApplication.C10541a.m15193a()) > 700.0f;
    }

    /* JADX INFO: renamed from: v1 */
    public final ViewPager2 m18911v1() {
        ComponentCallbacksC9028o componentCallbacksC9028oM18910u1;
        if (isAdded() && (componentCallbacksC9028oM18910u1 = m18910u1()) != null) {
            return ((SearchViewPagerFragment) componentCallbacksC9028oM18910u1).f50345f0;
        }
        return null;
    }

    /* JADX INFO: renamed from: w1 */
    public final void m18912w1() {
        RecentlySearchedFragment recentlySearchedFragment = (RecentlySearchedFragment) (isAdded() ? getChildFragmentManager().m12158E("SEARCH_RECENTLY_SEARCHED_FRAGMENT_TAG") : null);
        ComponentCallbacksC9028o componentCallbacksC9028oM18910u1 = m18910u1();
        if (componentCallbacksC9028oM18910u1 != null) {
            AbstractC8989G childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            C9008a c9008a = new C9008a(childFragmentManager);
            c9008a.m12302m(componentCallbacksC9028oM18910u1);
            c9008a.m12299j();
        }
        if (recentlySearchedFragment != null) {
            AbstractC8989G childFragmentManager2 = getChildFragmentManager();
            childFragmentManager2.getClass();
            C9008a c9008a2 = new C9008a(childFragmentManager2);
            c9008a2.m12269e(R.id.fragment_container, recentlySearchedFragment, "SEARCH_RECENTLY_SEARCHED_FRAGMENT_TAG");
            c9008a2.m12299j();
            return;
        }
        RecentlySearchedFragment recentlySearchedFragment2 = new RecentlySearchedFragment();
        if (isAddMusicMode()) {
            Bundle bundle = new Bundle();
            DialogHostFragmentKt.m15263f(this, bundle);
            bundle.putBoolean("intent_key_library_add_music", true);
            bundle.putInt("intent_key_playlist_track_count", this.f50320f);
            recentlySearchedFragment2.setArguments(bundle);
        }
        AbstractC8989G childFragmentManager3 = getChildFragmentManager();
        childFragmentManager3.getClass();
        C9008a c9008a3 = new C9008a(childFragmentManager3);
        c9008a3.mo12268d(R.id.fragment_container, recentlySearchedFragment2, "SEARCH_RECENTLY_SEARCHED_FRAGMENT_TAG", 1);
        c9008a3.m12299j();
    }

    /* JADX INFO: renamed from: x1 */
    public final void m18913x1() throws Throwable {
        C7846b c7846bM18874a = C14662f.m18874a(this.f50316b);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        AbstractC25923i<R> abstractC25923iM32281m = c7846bM18874a.m32282n().m32278i(C25431a.m31570a()).m32281m(new C0481g(this));
        C0482h c0482h = new C0482h(this);
        abstractC25923iM32281m.getClass();
        this.f50321g = new C3336q(abstractC25923iM32281m, c0482h).m32279j(C1434a.f4451d, C1434a.f4452e);
    }
}
