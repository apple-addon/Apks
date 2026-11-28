package com.apple.android.music.library.fragments;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12732V extends RecyclerView.AbstractC9412m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryRecentlyAddedFragment f45188a;

    public C12732V(LibraryRecentlyAddedFragment libraryRecentlyAddedFragment) {
        this.f45188a = libraryRecentlyAddedFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9412m
    /* JADX INFO: renamed from: f */
    public final void mo13264f(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C9425z c9425z) {
        super.mo13264f(rect, view, recyclerView, c9425z);
        if (view.getId() == R.id.header_layout_parent || view.getId() == R.id.library_details_header_parent) {
            rect.top = 0;
        } else {
            rect.top = (int) this.f45188a.getContext().getResources().getDimension(R.dimen.middleMargin);
        }
    }
}
