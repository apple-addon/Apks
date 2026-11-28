package com.apple.android.music.search.fragments.viewpager;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.search.Search2PageResultsViewModel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends ViewPager2.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Search2ResultsPagerFragment f49011a;

    public j(Search2ResultsPagerFragment search2ResultsPagerFragment) {
        this.f49011a = search2ResultsPagerFragment;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.g
    public final void c(int i10) {
        int i11 = Search2ResultsPagerFragment.f48920u0;
        Search2ResultsPagerFragment search2ResultsPagerFragment = this.f49011a;
        if (search2ResultsPagerFragment.f48924i0 == i10) {
            return;
        }
        if (search2ResultsPagerFragment.f48925j0) {
            search2ResultsPagerFragment.f48925j0 = false;
            return;
        }
        search2ResultsPagerFragment.f48924i0 = i10;
        Search2PageResultsViewModel search2PageResultsViewModelK1 = search2ResultsPagerFragment.K1();
        if (search2PageResultsViewModelK1 != null) {
            search2PageResultsViewModelK1.setSelectedFilterIndex(i10);
        }
        View view = search2ResultsPagerFragment.getView();
        if (view != null) {
            view.postDelayed(new RunnableC4068g(search2ResultsPagerFragment, 0), 200L);
        }
    }
}
