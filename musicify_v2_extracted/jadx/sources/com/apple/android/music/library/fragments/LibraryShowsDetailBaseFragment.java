package com.apple.android.music.library.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.viewpager.widget.ViewPager;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.views.ViewPagerSlidingTab;
import com.apple.android.music.utils.f1;
import p312p1.i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryShowsDetailBaseFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewPagerSlidingTab f43933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f43934b;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends androidx.fragment.app.L {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f43935g;

        public a(androidx.fragment.app.G g10) {
            super(g10);
            this.f43935g = 2;
        }

        @Override // p491y5.a
        public final int c() {
            return this.f43935g;
        }

        @Override // p491y5.a
        public final String e(int i10) {
            LibraryShowsDetailBaseFragment libraryShowsDetailBaseFragment = LibraryShowsDetailBaseFragment.this;
            return i10 == 0 ? libraryShowsDetailBaseFragment.getString(R.string.show_tv_shows_title_short) : libraryShowsDetailBaseFragment.getString(R.string.movies);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.app_bar;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        a aVar;
        super.onCreateView(layoutInflater, viewGroup, bundle);
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R.layout.fragment_base_show_library_details, viewGroup, false);
        this.rootView = viewGroup2;
        ViewPager viewPager = (ViewPager) viewGroup2.findViewById(R.id.pager);
        ViewPagerSlidingTab viewPagerSlidingTab = (ViewPagerSlidingTab) viewGroup2.findViewById(R.id.pager_sliding_tabs);
        this.f43933a = viewPagerSlidingTab;
        viewPagerSlidingTab.setNonAlphaUnselectedTab(true);
        if (this.f43934b == null) {
            this.f43934b = new a(getChildFragmentManager());
        }
        viewPager.b(new d0(this));
        if (viewPager.getAdapter() == null && (aVar = this.f43934b) != null) {
            viewPager.setAdapter(aVar);
            this.f43933a.setViewPager(viewPager);
            if (this.f43934b.f43935g <= 1) {
                this.f43933a.setVisibility(8);
            }
        }
        this.f43934b.getClass();
        pushPlayActivityFeatureName("episodes");
        getArguments().getInt("num");
        getArguments().getString("intent_key_library_detail_title");
        return this.rootView;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.library_edit) {
            return super.onOptionsItemSelected(menuItem);
        }
        setIsShowLibrarySectionEditMode(true);
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(Menu menu) {
        MenuItem menuItemFindItem;
        if (!A.b.g() || isDownloadedMusicMode() || !f1.j(getActivity()) || (menuItemFindItem = menu.findItem(R.id.library_edit)) == null) {
            return;
        }
        menuItemFindItem.setVisible(true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        ComposeView composeView;
        super.onViewCreated(view, bundle);
        C3625h c3625h = C3625h.f44011a;
        View view2 = getView();
        if (view2 == null || (composeView = (ComposeView) view2.findViewById(R.id.floating_app_bar_container)) == null) {
            return;
        }
        composeView.setViewCompositionStrategy(i1.c.f67935a);
        composeView.setContent(C3618a.f43980b);
    }
}
