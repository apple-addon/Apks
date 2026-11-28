package com.apple.android.music.library.fragments;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3640x extends RecyclerView.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibraryDetailsPageFragment f44042a;

    public C3640x(LibraryDetailsPageFragment libraryDetailsPageFragment) {
        this.f44042a = libraryDetailsPageFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void f(Rect rect, View view, RecyclerView recyclerView, RecyclerView.z zVar) {
        super.f(rect, view, recyclerView, zVar);
        if (view.getId() == R.id.header_layout_parent || view.getId() == R.id.library_details_header_parent || view.getId() == R.id.library_search_view_parent) {
            rect.top = 0;
        } else {
            rect.top = (int) this.f44042a.getResources().getDimension(R.dimen.middleMargin);
        }
    }
}
