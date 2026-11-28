package com.apple.android.music.search.fragments.viewpager;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.search.Search2PageResultsViewModel;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14727j extends ViewPager2.AbstractC9533g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Search2ResultsPagerFragment f50378a;

    public C14727j(Search2ResultsPagerFragment search2ResultsPagerFragment) {
        this.f50378a = search2ResultsPagerFragment;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC9533g
    /* JADX INFO: renamed from: c */
    public final void mo216c(int i10) {
        int i11 = Search2ResultsPagerFragment.f50285u0;
        Search2ResultsPagerFragment search2ResultsPagerFragment = this.f50378a;
        if (search2ResultsPagerFragment.f50289i0 == i10) {
            return;
        }
        if (search2ResultsPagerFragment.f50290j0) {
            search2ResultsPagerFragment.f50290j0 = false;
            return;
        }
        search2ResultsPagerFragment.f50289i0 = i10;
        Search2PageResultsViewModel search2PageResultsViewModelM18905K1 = search2ResultsPagerFragment.m18905K1();
        if (search2PageResultsViewModelM18905K1 != null) {
            search2PageResultsViewModelM18905K1.setSelectedFilterIndex(i10);
        }
        View view = search2ResultsPagerFragment.getView();
        if (view != null) {
            view.postDelayed(new RunnableC14724g(search2ResultsPagerFragment, 0), 200L);
        }
    }
}
