package com.apple.android.music.search.fragments.viewpager;

import androidx.fragment.app.ComponentCallbacksC2867o;
import com.airbnb.epoxy.C3238o;
import com.airbnb.epoxy.c0;
import java.util.Objects;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4067f implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Search2ResultsPageFragment f49006a;

    public C4067f(Search2ResultsPageFragment search2ResultsPageFragment) {
        this.f49006a = search2ResultsPageFragment;
    }

    @Override // com.airbnb.epoxy.c0
    public final void a(C3238o result) {
        kotlin.jvm.internal.l.g(result, "result");
        int i10 = Search2ResultsPageFragment.f48906p0;
        Search2ResultsPageFragment search2ResultsPageFragment = this.f49006a;
        Objects.toString(search2ResultsPageFragment.f48908g0);
        SearchResultsEpoxyController searchResultsEpoxyController = search2ResultsPageFragment.f48910i0;
        if (searchResultsEpoxyController != null) {
            searchResultsEpoxyController.removeModelBuildListener(this);
        }
        ComponentCallbacksC2867o parentFragment = search2ResultsPageFragment.getParentFragment();
        Search2ResultsPagerFragment search2ResultsPagerFragment = parentFragment instanceof Search2ResultsPagerFragment ? (Search2ResultsPagerFragment) parentFragment : null;
        if (search2ResultsPagerFragment != null) {
            search2ResultsPagerFragment.L1();
        }
        if (search2ResultsPageFragment.f48913l0) {
            search2ResultsPageFragment.onPageContentReady(null);
        }
    }
}
