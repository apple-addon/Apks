package com.apple.android.music.search.fragments.viewpager;

import androidx.fragment.app.ComponentCallbacksC9028o;
import com.airbnb.epoxy.C10438o;
import com.airbnb.epoxy.InterfaceC10413c0;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14723f implements InterfaceC10413c0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Search2ResultsPageFragment f50373a;

    public C14723f(Search2ResultsPageFragment search2ResultsPageFragment) {
        this.f50373a = search2ResultsPageFragment;
    }

    @Override // com.airbnb.epoxy.InterfaceC10413c0
    /* JADX INFO: renamed from: a */
    public final void mo14940a(C10438o result) {
        C19981l.m26525g(result, "result");
        int i10 = Search2ResultsPageFragment.f50271p0;
        Search2ResultsPageFragment search2ResultsPageFragment = this.f50373a;
        Objects.toString(search2ResultsPageFragment.f50273g0);
        SearchResultsEpoxyController searchResultsEpoxyController = search2ResultsPageFragment.f50275i0;
        if (searchResultsEpoxyController != null) {
            searchResultsEpoxyController.removeModelBuildListener(this);
        }
        ComponentCallbacksC9028o parentFragment = search2ResultsPageFragment.getParentFragment();
        Search2ResultsPagerFragment search2ResultsPagerFragment = parentFragment instanceof Search2ResultsPagerFragment ? (Search2ResultsPagerFragment) parentFragment : null;
        if (search2ResultsPagerFragment != null) {
            search2ResultsPagerFragment.m18906L1();
        }
        if (search2ResultsPageFragment.f50278l0) {
            search2ResultsPageFragment.onPageContentReady(null);
        }
    }
}
