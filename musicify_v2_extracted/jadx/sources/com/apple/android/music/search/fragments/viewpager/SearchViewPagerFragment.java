package com.apple.android.music.search.fragments.viewpager;

import Nj.C1699g;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.utils.f1;
import com.google.android.material.tabs.TabLayout;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;", "LDa/a;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchViewPagerFragment extends Da.a {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final /* synthetic */ int f48977k0 = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ViewPager2 f48978f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public com.apple.android.music.search.a f48979g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public TabLayout f48980h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f48981i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public com.google.android.material.tabs.c f48982j0;

    @Override // Da.a
    public final p398t8.c B1() {
        Search2LibraryFragment search2LibraryFragmentJ1;
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController;
        SearchHintsEpoxyController searchHintsEpoxyController;
        ViewPager2 viewPager2 = this.f48978f0;
        if (viewPager2 != null && viewPager2.getCurrentItem() == 0) {
            C4063b c4063bI1 = I1();
            if (c4063bI1 == null || (searchHintsEpoxyController = c4063bI1.f48987h0) == null) {
                return null;
            }
            return searchHintsEpoxyController.getContainerDownloadProgressListener();
        }
        ViewPager2 viewPager3 = this.f48978f0;
        if (viewPager3 == null || viewPager3.getCurrentItem() != 1 || (search2LibraryFragmentJ1 = J1()) == null || (searchLibraryTopHintsEpoxyController = search2LibraryFragmentJ1.f48889i0) == null) {
            return null;
        }
        return searchLibraryTopHintsEpoxyController.getContainerDownloadProgressListener();
    }

    public final C4063b I1() {
        ComponentCallbacksC2867o componentCallbacksC2867oE = getChildFragmentManager().E("f0");
        if (componentCallbacksC2867oE != null) {
            return (C4063b) componentCallbacksC2867oE;
        }
        return null;
    }

    public final Search2LibraryFragment J1() {
        ComponentCallbacksC2867o componentCallbacksC2867oE = getChildFragmentManager().E("f1");
        if (componentCallbacksC2867oE != null) {
            return (Search2LibraryFragment) componentCallbacksC2867oE;
        }
        return null;
    }

    public final LinearLayout.LayoutParams K1(int i10) {
        int iAbs;
        if (!f1.j(getContext())) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 17;
            return layoutParams;
        }
        if (i10 == 2) {
            iAbs = Math.abs(f1.g().heightPixels);
        } else {
            iAbs = Math.abs(f1.g().widthPixels) - ((int) (getResources().getDimension(R.dimen.endMargin) * 2));
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iAbs, -2);
        layoutParams2.gravity = 17;
        return layoutParams2;
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPage() {
        return "Search_SearchHints";
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return "Search";
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        return "SearchHints";
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Search";
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF48888h0() {
        return false;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent e10) {
        Search2LibraryFragment search2LibraryFragmentJ1;
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController;
        SearchHintsEpoxyController searchHintsEpoxyController;
        kotlin.jvm.internal.l.g(e10, "e");
        ViewPager2 viewPager2 = this.f48978f0;
        if (viewPager2 != null && viewPager2.getCurrentItem() == 0) {
            C4063b c4063bI1 = I1();
            if (c4063bI1 == null || (searchHintsEpoxyController = c4063bI1.f48987h0) == null) {
                return;
            }
            searchHintsEpoxyController.onAddToLibrarySuccessMLEvent(e10);
            return;
        }
        ViewPager2 viewPager3 = this.f48978f0;
        if (viewPager3 == null || viewPager3.getCurrentItem() != 1 || (search2LibraryFragmentJ1 = J1()) == null || (searchLibraryTopHintsEpoxyController = search2LibraryFragmentJ1.f48889i0) == null) {
            return;
        }
        searchLibraryTopHintsEpoxyController.onAddToLibrarySuccessMLEvent(e10);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.l.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        K1(newConfig.orientation);
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        return inflater.inflate(R.layout.fragment_search_view_pager, viewGroup, false);
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        com.google.android.material.tabs.c cVar = this.f48982j0;
        if (cVar != null && cVar.f55180g) {
            cVar.b();
            this.f48982j0 = null;
        }
        ViewPager2 viewPager2 = this.f48978f0;
        if (viewPager2 != null) {
            viewPager2.setAdapter(null);
        }
        this.f48979g0 = null;
        this.f48980h0 = null;
        this.f48978f0 = null;
        super.onDestroyView();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        Search2LibraryFragment search2LibraryFragmentJ1;
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController;
        SearchHintsEpoxyController searchHintsEpoxyController;
        kotlin.jvm.internal.l.g(e10, "e");
        ViewPager2 viewPager2 = this.f48978f0;
        if (viewPager2 != null && viewPager2.getCurrentItem() == 0) {
            C4063b c4063bI1 = I1();
            if (c4063bI1 == null || (searchHintsEpoxyController = c4063bI1.f48987h0) == null) {
                return;
            }
            searchHintsEpoxyController.onRemoveFromLibraryFailedMLEvent(e10);
            return;
        }
        ViewPager2 viewPager3 = this.f48978f0;
        if (viewPager3 == null || viewPager3.getCurrentItem() != 1 || (search2LibraryFragmentJ1 = J1()) == null || (searchLibraryTopHintsEpoxyController = search2LibraryFragmentJ1.f48889i0) == null) {
            return;
        }
        searchLibraryTopHintsEpoxyController.onRemoveFromLibraryFailedMLEvent(e10);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent e10) {
        Search2LibraryFragment search2LibraryFragmentJ1;
        Search2PageResultsViewModel search2PageResultsViewModelJ1;
        SearchHintsEpoxyController searchHintsEpoxyController;
        kotlin.jvm.internal.l.g(e10, "e");
        ViewPager2 viewPager2 = this.f48978f0;
        if (viewPager2 != null && viewPager2.getCurrentItem() == 0) {
            C4063b c4063bI1 = I1();
            if (c4063bI1 == null || (searchHintsEpoxyController = c4063bI1.f48987h0) == null) {
                return;
            }
            searchHintsEpoxyController.onRemoveFromLibrarySuccessMLEvent(e10);
            return;
        }
        ViewPager2 viewPager3 = this.f48978f0;
        if (viewPager3 == null || viewPager3.getCurrentItem() != 1 || (search2LibraryFragmentJ1 = J1()) == null || (search2PageResultsViewModelJ1 = search2LibraryFragmentJ1.J1()) == null) {
            return;
        }
        search2PageResultsViewModelJ1.removeItemForSearchSection(e10, p515z9.f.TOP_RESULTS);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        Search2LibraryFragment search2LibraryFragmentJ1;
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController;
        SearchHintsEpoxyController searchHintsEpoxyController;
        kotlin.jvm.internal.l.g(e10, "e");
        ViewPager2 viewPager2 = this.f48978f0;
        if (viewPager2 != null && viewPager2.getCurrentItem() == 0) {
            C4063b c4063bI1 = I1();
            if (c4063bI1 == null || (searchHintsEpoxyController = c4063bI1.f48987h0) == null) {
                return;
            }
            searchHintsEpoxyController.onRemoveOfflineAvailableSuccessMLEvent(e10);
            return;
        }
        ViewPager2 viewPager3 = this.f48978f0;
        if (viewPager3 == null || viewPager3.getCurrentItem() != 1 || (search2LibraryFragmentJ1 = J1()) == null || (searchLibraryTopHintsEpoxyController = search2LibraryFragmentJ1.f48889i0) == null) {
            return;
        }
        searchLibraryTopHintsEpoxyController.onRemoveOfflineAvailableSuccessMLEvent(e10);
    }

    @Override // Da.a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(R.id.pager);
        kotlin.jvm.internal.l.e(viewFindViewById, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
        this.f48978f0 = (ViewPager2) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.root_pager_layout);
        kotlin.jvm.internal.l.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.LinearLayout");
        TabLayout tabLayout = (TabLayout) view.findViewById(R.id.tab_layout);
        this.f48980h0 = tabLayout;
        if (tabLayout != null) {
            tabLayout.setPadding(0, getResources().getDimensionPixelSize(R.dimen.smaller_margin_8), 0, 0);
        }
        TabLayout tabLayout2 = this.f48980h0;
        if (tabLayout2 != null) {
            tabLayout2.setForegroundGravity(17);
        }
        TabLayout tabLayout3 = this.f48980h0;
        if (tabLayout3 != null) {
            int i10 = f1.f51264a;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            tabLayout3.setLayoutParams(K1(AppleMusicApplication.a.a().getResources().getConfiguration().orientation));
        }
        ViewPager2 viewPager2 = this.f48978f0;
        if (viewPager2 != null) {
            viewPager2.b(new G(this));
        }
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new H(this, null), 3);
    }
}
