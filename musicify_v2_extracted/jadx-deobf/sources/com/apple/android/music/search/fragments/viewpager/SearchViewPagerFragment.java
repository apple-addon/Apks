package com.apple.android.music.search.fragments.viewpager;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.InterfaceC9131C;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.search.C14657a;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.utils.C15557f1;
import com.google.android.material.tabs.C17681c;
import com.google.android.material.tabs.TabLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p076Da.AbstractC0841a;
import p087E.C0911a;
import p292Nj.C4101g;
import p881t8.InterfaceC23302c;
import p993z9.EnumC25768f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;", "LDa/a;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SearchViewPagerFragment extends AbstractC0841a {

    /* JADX INFO: renamed from: k0 */
    public static final /* synthetic */ int f50344k0 = 0;

    /* JADX INFO: renamed from: f0 */
    public ViewPager2 f50345f0;

    /* JADX INFO: renamed from: g0 */
    public C14657a f50346g0;

    /* JADX INFO: renamed from: h0 */
    public TabLayout f50347h0;

    /* JADX INFO: renamed from: i0 */
    public int f50348i0;

    /* JADX INFO: renamed from: j0 */
    public C17681c f50349j0;

    @Override // p076Da.AbstractC0841a
    /* JADX INFO: renamed from: B1 */
    public final InterfaceC23302c mo1492B1() {
        Search2LibraryFragment search2LibraryFragmentM18937J1;
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController;
        SearchHintsEpoxyController searchHintsEpoxyController;
        ViewPager2 viewPager2 = this.f50345f0;
        if (viewPager2 != null && viewPager2.getCurrentItem() == 0) {
            C14719b c14719bM18936I1 = m18936I1();
            if (c14719bM18936I1 == null || (searchHintsEpoxyController = c14719bM18936I1.f50354h0) == null) {
                return null;
            }
            return searchHintsEpoxyController.getContainerDownloadProgressListener();
        }
        ViewPager2 viewPager3 = this.f50345f0;
        if (viewPager3 == null || viewPager3.getCurrentItem() != 1 || (search2LibraryFragmentM18937J1 = m18937J1()) == null || (searchLibraryTopHintsEpoxyController = search2LibraryFragmentM18937J1.f50254i0) == null) {
            return null;
        }
        return searchLibraryTopHintsEpoxyController.getContainerDownloadProgressListener();
    }

    /* JADX INFO: renamed from: I1 */
    public final C14719b m18936I1() {
        ComponentCallbacksC9028o componentCallbacksC9028oM12158E = getChildFragmentManager().m12158E("f0");
        if (componentCallbacksC9028oM12158E != null) {
            return (C14719b) componentCallbacksC9028oM12158E;
        }
        return null;
    }

    /* JADX INFO: renamed from: J1 */
    public final Search2LibraryFragment m18937J1() {
        ComponentCallbacksC9028o componentCallbacksC9028oM12158E = getChildFragmentManager().m12158E("f1");
        if (componentCallbacksC9028oM12158E != null) {
            return (Search2LibraryFragment) componentCallbacksC9028oM12158E;
        }
        return null;
    }

    /* JADX INFO: renamed from: K1 */
    public final LinearLayout.LayoutParams m18938K1(int i10) {
        int iAbs;
        if (!C15557f1.m19406j(getContext())) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 17;
            return layoutParams;
        }
        if (i10 == 2) {
            iAbs = Math.abs(C15557f1.m19403g().heightPixels);
        } else {
            iAbs = Math.abs(C15557f1.m19403g().widthPixels) - ((int) (getResources().getDimension(R.dimen.endMargin) * 2));
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iAbs, -2);
        layoutParams2.gravity = 17;
        return layoutParams2;
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPage() {
        return "Search_SearchHints";
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return "Search";
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return "SearchHints";
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Search";
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF50253h0() {
        return false;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent e10) {
        Search2LibraryFragment search2LibraryFragmentM18937J1;
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController;
        SearchHintsEpoxyController searchHintsEpoxyController;
        C19981l.m26525g(e10, "e");
        ViewPager2 viewPager2 = this.f50345f0;
        if (viewPager2 != null && viewPager2.getCurrentItem() == 0) {
            C14719b c14719bM18936I1 = m18936I1();
            if (c14719bM18936I1 == null || (searchHintsEpoxyController = c14719bM18936I1.f50354h0) == null) {
                return;
            }
            searchHintsEpoxyController.onAddToLibrarySuccessMLEvent(e10);
            return;
        }
        ViewPager2 viewPager3 = this.f50345f0;
        if (viewPager3 == null || viewPager3.getCurrentItem() != 1 || (search2LibraryFragmentM18937J1 = m18937J1()) == null || (searchLibraryTopHintsEpoxyController = search2LibraryFragmentM18937J1.f50254i0) == null) {
            return;
        }
        searchLibraryTopHintsEpoxyController.onAddToLibrarySuccessMLEvent(e10);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        C19981l.m26525g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        m18938K1(newConfig.orientation);
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        return inflater.inflate(R.layout.fragment_search_view_pager, viewGroup, false);
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        C17681c c17681c = this.f50349j0;
        if (c17681c != null && c17681c.f56650g) {
            c17681c.m22535b();
            this.f50349j0 = null;
        }
        ViewPager2 viewPager2 = this.f50345f0;
        if (viewPager2 != null) {
            viewPager2.setAdapter(null);
        }
        this.f50346g0 = null;
        this.f50347h0 = null;
        this.f50345f0 = null;
        super.onDestroyView();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        Search2LibraryFragment search2LibraryFragmentM18937J1;
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController;
        SearchHintsEpoxyController searchHintsEpoxyController;
        C19981l.m26525g(e10, "e");
        ViewPager2 viewPager2 = this.f50345f0;
        if (viewPager2 != null && viewPager2.getCurrentItem() == 0) {
            C14719b c14719bM18936I1 = m18936I1();
            if (c14719bM18936I1 == null || (searchHintsEpoxyController = c14719bM18936I1.f50354h0) == null) {
                return;
            }
            searchHintsEpoxyController.onRemoveFromLibraryFailedMLEvent(e10);
            return;
        }
        ViewPager2 viewPager3 = this.f50345f0;
        if (viewPager3 == null || viewPager3.getCurrentItem() != 1 || (search2LibraryFragmentM18937J1 = m18937J1()) == null || (searchLibraryTopHintsEpoxyController = search2LibraryFragmentM18937J1.f50254i0) == null) {
            return;
        }
        searchLibraryTopHintsEpoxyController.onRemoveFromLibraryFailedMLEvent(e10);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent e10) {
        Search2LibraryFragment search2LibraryFragmentM18937J1;
        Search2PageResultsViewModel search2PageResultsViewModelM18897J1;
        SearchHintsEpoxyController searchHintsEpoxyController;
        C19981l.m26525g(e10, "e");
        ViewPager2 viewPager2 = this.f50345f0;
        if (viewPager2 != null && viewPager2.getCurrentItem() == 0) {
            C14719b c14719bM18936I1 = m18936I1();
            if (c14719bM18936I1 == null || (searchHintsEpoxyController = c14719bM18936I1.f50354h0) == null) {
                return;
            }
            searchHintsEpoxyController.onRemoveFromLibrarySuccessMLEvent(e10);
            return;
        }
        ViewPager2 viewPager3 = this.f50345f0;
        if (viewPager3 == null || viewPager3.getCurrentItem() != 1 || (search2LibraryFragmentM18937J1 = m18937J1()) == null || (search2PageResultsViewModelM18897J1 = search2LibraryFragmentM18937J1.m18897J1()) == null) {
            return;
        }
        search2PageResultsViewModelM18897J1.removeItemForSearchSection(e10, EnumC25768f.TOP_RESULTS);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        Search2LibraryFragment search2LibraryFragmentM18937J1;
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController;
        SearchHintsEpoxyController searchHintsEpoxyController;
        C19981l.m26525g(e10, "e");
        ViewPager2 viewPager2 = this.f50345f0;
        if (viewPager2 != null && viewPager2.getCurrentItem() == 0) {
            C14719b c14719bM18936I1 = m18936I1();
            if (c14719bM18936I1 == null || (searchHintsEpoxyController = c14719bM18936I1.f50354h0) == null) {
                return;
            }
            searchHintsEpoxyController.onRemoveOfflineAvailableSuccessMLEvent(e10);
            return;
        }
        ViewPager2 viewPager3 = this.f50345f0;
        if (viewPager3 == null || viewPager3.getCurrentItem() != 1 || (search2LibraryFragmentM18937J1 = m18937J1()) == null || (searchLibraryTopHintsEpoxyController = search2LibraryFragmentM18937J1.f50254i0) == null) {
            return;
        }
        searchLibraryTopHintsEpoxyController.onRemoveOfflineAvailableSuccessMLEvent(e10);
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(R.id.pager);
        C19981l.m26523e(viewFindViewById, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
        this.f50345f0 = (ViewPager2) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.root_pager_layout);
        C19981l.m26523e(viewFindViewById2, "null cannot be cast to non-null type android.widget.LinearLayout");
        TabLayout tabLayout = (TabLayout) view.findViewById(R.id.tab_layout);
        this.f50347h0 = tabLayout;
        if (tabLayout != null) {
            tabLayout.setPadding(0, getResources().getDimensionPixelSize(R.dimen.smaller_margin_8), 0, 0);
        }
        TabLayout tabLayout2 = this.f50347h0;
        if (tabLayout2 != null) {
            tabLayout2.setForegroundGravity(17);
        }
        TabLayout tabLayout3 = this.f50347h0;
        if (tabLayout3 != null) {
            int i10 = C15557f1.f52645a;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            tabLayout3.setLayoutParams(m18938K1(AppleMusicApplication.C10541a.m15193a().getResources().getConfiguration().orientation));
        }
        ViewPager2 viewPager2 = this.f50345f0;
        if (viewPager2 != null) {
            viewPager2.m13904b(new C14682G(this));
        }
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C14683H(this, null), 3);
    }
}
