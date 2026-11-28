package com.apple.android.music.shows;

import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Movie;
import com.apple.android.music.model.TvEpisode;
import com.apple.android.music.utils.C15557f1;
import p829q8.C22245W2;

/* JADX INFO: renamed from: com.apple.android.music.shows.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15111a extends C22245W2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ShowsFragment f51390b;

    public C15111a(ShowsFragment showsFragment) {
        this.f51390b = showsFragment;
    }

    @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: a */
    public final void mo16523a(int i10, View view, CollectionItemView collectionItemView) {
        if (view.getId() != R.id.divider) {
            super.mo16523a(i10, view, collectionItemView);
        } else if (collectionItemView instanceof TvEpisode) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
        }
    }

    @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: r */
    public final void mo19134r(View view, CollectionItemView collectionItemView) {
        if (view.getId() == R.id.header_page_f_title_line_layout) {
            if (((collectionItemView instanceof Movie) || (collectionItemView instanceof TvEpisode)) && (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                ShowsFragment showsFragment = this.f51390b;
                if (C15557f1.m19406j(showsFragment.getContext())) {
                    ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = C15557f1.m19400d(showsFragment.getContext());
                    view.requestLayout();
                }
            }
        }
    }

    @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: u */
    public final void mo17205u(View view, float f10, float f11, CollectionItemView collectionItemView, int i10) {
        ShowsFragment showsFragment = this.f51390b;
        if (C15557f1.m19406j(showsFragment.getContext())) {
            if ((view.getId() == R.id.title_text_wrapper || view.getId() == R.id.stacked_grid_f4_container) && !showsFragment.f51382d.hasSeasons()) {
                super.mo17205u(view, f10, f11, collectionItemView, i10);
            }
        } else if (!showsFragment.f51382d.hasSeasons()) {
            super.mo17205u(view, f10, f11, collectionItemView, i10);
        }
        if (view.getId() == R.id.header_section_a_container) {
            super.mo17205u(view, f10, f11, collectionItemView, i10);
        }
    }
}
