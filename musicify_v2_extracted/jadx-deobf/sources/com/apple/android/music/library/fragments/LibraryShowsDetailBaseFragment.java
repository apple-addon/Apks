package com.apple.android.music.library.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.AbstractC8994L;
import androidx.viewpager.widget.ViewPager;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.views.ViewPagerSlidingTab;
import com.apple.android.music.utils.C15557f1;
import p000A.C0001b;
import p808p1.InterfaceC21454i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryShowsDetailBaseFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: a */
    public ViewPagerSlidingTab f45159a;

    /* JADX INFO: renamed from: b */
    public C12715a f45160b;

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryShowsDetailBaseFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C12715a extends AbstractC8994L {

        /* JADX INFO: renamed from: g */
        public final int f45161g;

        public C12715a(AbstractC8989G abstractC8989G) {
            super(abstractC8989G);
            this.f45161g = 2;
        }

        @Override // p968y5.AbstractC25286a
        /* JADX INFO: renamed from: c */
        public final int mo16520c() {
            return this.f45161g;
        }

        @Override // p968y5.AbstractC25286a
        /* JADX INFO: renamed from: e */
        public final String mo16521e(int i10) {
            LibraryShowsDetailBaseFragment libraryShowsDetailBaseFragment = LibraryShowsDetailBaseFragment.this;
            return i10 == 0 ? libraryShowsDetailBaseFragment.getString(R.string.show_tv_shows_title_short) : libraryShowsDetailBaseFragment.getString(R.string.movies);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.app_bar;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C12715a c12715a;
        super.onCreateView(layoutInflater, viewGroup, bundle);
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R.layout.fragment_base_show_library_details, viewGroup, false);
        this.rootView = viewGroup2;
        ViewPager viewPager = (ViewPager) viewGroup2.findViewById(R.id.pager);
        ViewPagerSlidingTab viewPagerSlidingTab = (ViewPagerSlidingTab) viewGroup2.findViewById(R.id.pager_sliding_tabs);
        this.f45159a = viewPagerSlidingTab;
        viewPagerSlidingTab.setNonAlphaUnselectedTab(true);
        if (this.f45160b == null) {
            this.f45160b = new C12715a(getChildFragmentManager());
        }
        viewPager.m13877b(new C12744d0(this));
        if (viewPager.getAdapter() == null && (c12715a = this.f45160b) != null) {
            viewPager.setAdapter(c12715a);
            this.f45159a.setViewPager(viewPager);
            if (this.f45160b.f45161g <= 1) {
                this.f45159a.setVisibility(8);
            }
        }
        this.f45160b.getClass();
        pushPlayActivityFeatureName("episodes");
        getArguments().getInt("num");
        getArguments().getString("intent_key_library_detail_title");
        return this.rootView;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.library_edit) {
            return super.onOptionsItemSelected(menuItem);
        }
        setIsShowLibrarySectionEditMode(true);
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPrepareOptionsMenu(Menu menu) {
        MenuItem menuItemFindItem;
        if (!C0001b.m7g() || isDownloadedMusicMode() || !C15557f1.m19406j(getActivity()) || (menuItemFindItem = menu.findItem(R.id.library_edit)) == null) {
            return;
        }
        menuItemFindItem.setVisible(true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        ComposeView composeView;
        super.onViewCreated(view, bundle);
        C12751h c12751h = C12751h.f45237a;
        View view2 = getView();
        if (view2 == null || (composeView = (ComposeView) view2.findViewById(R.id.floating_app_bar_container)) == null) {
            return;
        }
        composeView.setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
        composeView.setContent(C12737a.f45206b);
    }
}
