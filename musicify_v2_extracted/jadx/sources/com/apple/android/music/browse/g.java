package com.apple.android.music.browse;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends RecyclerView.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TopChartRoomFragment f38370a;

    public g(TopChartRoomFragment topChartRoomFragment) {
        this.f38370a = topChartRoomFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void f(Rect rect, View view, RecyclerView recyclerView, RecyclerView.z zVar) {
        int i10 = TopChartRoomFragment.f38342x;
        TopChartRoomFragment topChartRoomFragment = this.f38370a;
        rect.left = topChartRoomFragment.getResources().getDimensionPixelSize(R.dimen.endMargin) - topChartRoomFragment.getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16);
        rect.right = topChartRoomFragment.getResources().getDimensionPixelSize(R.dimen.endMargin);
    }
}
