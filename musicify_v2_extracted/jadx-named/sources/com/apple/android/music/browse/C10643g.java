package com.apple.android.music.browse;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;

/* JADX INFO: renamed from: com.apple.android.music.browse.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10643g extends RecyclerView.AbstractC9412m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ TopChartRoomFragment f39537a;

    public C10643g(TopChartRoomFragment topChartRoomFragment) {
        this.f39537a = topChartRoomFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9412m
    /* JADX INFO: renamed from: f */
    public final void mo13264f(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C9425z c9425z) {
        int i10 = TopChartRoomFragment.f39507x;
        TopChartRoomFragment topChartRoomFragment = this.f39537a;
        rect.left = topChartRoomFragment.getResources().getDimensionPixelSize(R.dimen.endMargin) - topChartRoomFragment.getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16);
        rect.right = topChartRoomFragment.getResources().getDimensionPixelSize(R.dimen.endMargin);
    }
}
