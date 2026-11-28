package com.apple.android.music.room;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends RecyclerView.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseRoomFragment f48621a;

    public b(BaseRoomFragment baseRoomFragment) {
        this.f48621a = baseRoomFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void f(Rect rect, View view, RecyclerView recyclerView, RecyclerView.z zVar) {
        recyclerView.getClass();
        int iM = RecyclerView.M(view);
        BaseRoomFragment baseRoomFragment = this.f48621a;
        if (((GridLayoutManager) baseRoomFragment.f48564a).f33063n0.f(iM) == baseRoomFragment.t1() || iM < baseRoomFragment.t1()) {
            return;
        }
        rect.top = baseRoomFragment.getResources().getDimensionPixelSize(R.dimen.middleMargin);
    }
}
