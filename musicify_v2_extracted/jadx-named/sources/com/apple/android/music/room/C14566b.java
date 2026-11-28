package com.apple.android.music.room;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;

/* JADX INFO: renamed from: com.apple.android.music.room.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14566b extends RecyclerView.AbstractC9412m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseRoomFragment f49981a;

    public C14566b(BaseRoomFragment baseRoomFragment) {
        this.f49981a = baseRoomFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9412m
    /* JADX INFO: renamed from: f */
    public final void mo13264f(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C9425z c9425z) {
        recyclerView.getClass();
        int iM13434M = RecyclerView.m13434M(view);
        BaseRoomFragment baseRoomFragment = this.f49981a;
        if (((GridLayoutManager) baseRoomFragment.f49924a).f33564n0.mo13363f(iM13434M) == baseRoomFragment.m18833t1() || iM13434M < baseRoomFragment.m18833t1()) {
            return;
        }
        rect.top = baseRoomFragment.getResources().getDimensionPixelSize(R.dimen.middleMargin);
    }
}
