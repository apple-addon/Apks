package com.apple.android.music.search.fragments.viewpager;

import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.figarometrics.events.ClickEvent;
import kotlin.Unit;
import p202ja.M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class G extends ViewPager2.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchViewPagerFragment f48880a;

    public G(SearchViewPagerFragment searchViewPagerFragment) {
        this.f48880a = searchViewPagerFragment;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.g
    public final void c(int i10) {
        CharSequence query;
        int i11 = SearchViewPagerFragment.f48977k0;
        synchronized (M0.f60526a) {
            M0.f60532g = Integer.valueOf(i10);
            Unit unit = Unit.f62964a;
        }
        M0.c().h(M0.f60530e, Integer.valueOf(i10));
        SearchViewPagerFragment searchViewPagerFragment = this.f48880a;
        searchViewPagerFragment.f48981i0 = i10;
        SearchActivityBaseFragment searchActivityBaseFragment = (SearchActivityBaseFragment) searchViewPagerFragment.getParentFragment();
        CustomSearchView customSearchView = searchActivityBaseFragment != null ? searchActivityBaseFragment.f48950b : null;
        String string = (customSearchView == null || (query = customSearchView.getQuery()) == null) ? null : query.toString();
        ViewPager2 viewPager2 = this.f48880a.f48978f0;
        String str = (viewPager2 == null || viewPager2.getCurrentItem() != 0) ? "YourLibrary" : "AppleMusic";
        if (string != null && string.length() != 0) {
            ViewPager2 viewPager3 = this.f48880a.f48978f0;
            if (viewPager3 == null || viewPager3.getCurrentItem() != 0) {
                C4063b c4063bI1 = this.f48880a.I1();
                if (c4063bI1 != null) {
                    c4063bI1.f48986g0 = false;
                }
                Search2LibraryFragment search2LibraryFragmentJ1 = this.f48880a.J1();
                if (search2LibraryFragmentJ1 != null) {
                    search2LibraryFragmentJ1.f48888h0 = true;
                    SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController = search2LibraryFragmentJ1.f48889i0;
                    if (searchLibraryTopHintsEpoxyController != null && searchLibraryTopHintsEpoxyController.hasResults()) {
                        search2LibraryFragmentJ1.onPageContentReady(null);
                    }
                    com.apple.android.music.metrics.b.t(search2LibraryFragmentJ1.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, str, null, null, null);
                    try {
                        search2LibraryFragmentJ1.K1(string);
                    } catch (Exception e10) {
                        int i12 = SearchViewPagerFragment.f48977k0;
                        e10.printStackTrace();
                        Unit unit2 = Unit.f62964a;
                    }
                }
            } else {
                Search2LibraryFragment search2LibraryFragmentJ2 = this.f48880a.J1();
                if (search2LibraryFragmentJ2 != null) {
                    search2LibraryFragmentJ2.f48888h0 = false;
                }
                C4063b c4063bI2 = this.f48880a.I1();
                if (c4063bI2 != null) {
                    c4063bI2.f48986g0 = true;
                    SearchHintsEpoxyController searchHintsEpoxyController = c4063bI2.f48987h0;
                    if (searchHintsEpoxyController != null && searchHintsEpoxyController.hasResults()) {
                        c4063bI2.onPageContentReady(null);
                    }
                    com.apple.android.music.metrics.b.t(c4063bI2.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, str, null, null, null);
                    try {
                        c4063bI2.K1(string);
                    } catch (Exception e11) {
                        int i13 = SearchViewPagerFragment.f48977k0;
                        e11.printStackTrace();
                        Unit unit3 = Unit.f62964a;
                    }
                }
            }
        }
        if (customSearchView != null) {
            customSearchView.setQueryHint(this.f48880a.getString(i10 == 0 ? R.string.search_apple_music : R.string.search_your_library));
        }
    }
}
