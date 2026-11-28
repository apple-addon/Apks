package com.apple.android.music.search.fragments.viewpager;

import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import kotlin.Unit;
import p712ja.C19390M0;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14682G extends ViewPager2.AbstractC9533g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SearchViewPagerFragment f50245a;

    public C14682G(SearchViewPagerFragment searchViewPagerFragment) {
        this.f50245a = searchViewPagerFragment;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC9533g
    /* JADX INFO: renamed from: c */
    public final void mo216c(int i10) {
        CharSequence query;
        int i11 = SearchViewPagerFragment.f50344k0;
        synchronized (C19390M0.f62101a) {
            C19390M0.f62107g = Integer.valueOf(i10);
            Unit unit = Unit.f64582a;
        }
        C19390M0.m25705c().m25683h(C19390M0.f62105e, Integer.valueOf(i10));
        SearchViewPagerFragment searchViewPagerFragment = this.f50245a;
        searchViewPagerFragment.f50348i0 = i10;
        SearchActivityBaseFragment searchActivityBaseFragment = (SearchActivityBaseFragment) searchViewPagerFragment.getParentFragment();
        CustomSearchView customSearchView = searchActivityBaseFragment != null ? searchActivityBaseFragment.f50316b : null;
        String string = (customSearchView == null || (query = customSearchView.getQuery()) == null) ? null : query.toString();
        ViewPager2 viewPager2 = this.f50245a.f50345f0;
        String str = (viewPager2 == null || viewPager2.getCurrentItem() != 0) ? "YourLibrary" : "AppleMusic";
        if (string != null && string.length() != 0) {
            ViewPager2 viewPager3 = this.f50245a.f50345f0;
            if (viewPager3 == null || viewPager3.getCurrentItem() != 0) {
                C14719b c14719bM18936I1 = this.f50245a.m18936I1();
                if (c14719bM18936I1 != null) {
                    c14719bM18936I1.f50353g0 = false;
                }
                Search2LibraryFragment search2LibraryFragmentM18937J1 = this.f50245a.m18937J1();
                if (search2LibraryFragmentM18937J1 != null) {
                    search2LibraryFragmentM18937J1.f50253h0 = true;
                    SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController = search2LibraryFragmentM18937J1.f50254i0;
                    if (searchLibraryTopHintsEpoxyController != null && searchLibraryTopHintsEpoxyController.hasResults()) {
                        search2LibraryFragmentM18937J1.onPageContentReady(null);
                    }
                    EnumC13331b.m16921t(search2LibraryFragmentM18937J1.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, str, null, null, null);
                    try {
                        search2LibraryFragmentM18937J1.m18898K1(string);
                    } catch (Exception e10) {
                        int i12 = SearchViewPagerFragment.f50344k0;
                        e10.printStackTrace();
                        Unit unit2 = Unit.f64582a;
                    }
                }
            } else {
                Search2LibraryFragment search2LibraryFragmentM18937J2 = this.f50245a.m18937J1();
                if (search2LibraryFragmentM18937J2 != null) {
                    search2LibraryFragmentM18937J2.f50253h0 = false;
                }
                C14719b c14719bM18936I2 = this.f50245a.m18936I1();
                if (c14719bM18936I2 != null) {
                    c14719bM18936I2.f50353g0 = true;
                    SearchHintsEpoxyController searchHintsEpoxyController = c14719bM18936I2.f50354h0;
                    if (searchHintsEpoxyController != null && searchHintsEpoxyController.hasResults()) {
                        c14719bM18936I2.onPageContentReady(null);
                    }
                    EnumC13331b.m16921t(c14719bM18936I2.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, str, null, null, null);
                    try {
                        c14719bM18936I2.m18940K1(string);
                    } catch (Exception e11) {
                        int i13 = SearchViewPagerFragment.f50344k0;
                        e11.printStackTrace();
                        Unit unit3 = Unit.f64582a;
                    }
                }
            }
        }
        if (customSearchView != null) {
            customSearchView.setQueryHint(this.f50245a.getString(i10 == 0 ? R.string.search_apple_music : R.string.search_your_library));
        }
    }
}
