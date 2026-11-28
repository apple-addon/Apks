package com.apple.android.music.shows;

import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Movie;
import com.apple.android.music.model.TvEpisode;
import com.apple.android.music.utils.f1;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends W2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShowsFragment f50019b;

    public a(ShowsFragment showsFragment) {
        this.f50019b = showsFragment;
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void a(int i10, View view, CollectionItemView collectionItemView) {
        if (view.getId() != R.id.divider) {
            super.a(i10, view, collectionItemView);
        } else if (collectionItemView instanceof TvEpisode) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
        }
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void r(View view, CollectionItemView collectionItemView) {
        if (view.getId() == R.id.header_page_f_title_line_layout) {
            if (((collectionItemView instanceof Movie) || (collectionItemView instanceof TvEpisode)) && (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                ShowsFragment showsFragment = this.f50019b;
                if (f1.j(showsFragment.getContext())) {
                    ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = f1.d(showsFragment.getContext());
                    view.requestLayout();
                }
            }
        }
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void u(View view, float f10, float f11, CollectionItemView collectionItemView, int i10) {
        ShowsFragment showsFragment = this.f50019b;
        if (f1.j(showsFragment.getContext())) {
            if ((view.getId() == R.id.title_text_wrapper || view.getId() == R.id.stacked_grid_f4_container) && !showsFragment.f50011d.hasSeasons()) {
                super.u(view, f10, f11, collectionItemView, i10);
            }
        } else if (!showsFragment.f50011d.hasSeasons()) {
            super.u(view, f10, f11, collectionItemView, i10);
        }
        if (view.getId() == R.id.header_section_a_container) {
            super.u(view, f10, f11, collectionItemView, i10);
        }
    }
}
