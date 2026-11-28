package com.apple.android.music.room;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.F0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends F0 {
    public final /* synthetic */ int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ BaseRoomFragment f48623m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(BaseRoomFragment baseRoomFragment, Context context, int i10, int i11) {
        super(context, i10);
        this.f48623m = baseRoomFragment;
        this.l = i11;
    }

    @Override // com.apple.android.music.common.F0, androidx.recyclerview.widget.RecyclerView.m
    public final void f(Rect rect, View view, RecyclerView recyclerView, RecyclerView.z zVar) {
        super.f(rect, view, recyclerView, zVar);
        BaseRoomFragment baseRoomFragment = this.f48623m;
        baseRoomFragment.f48565b.getClass();
        if (RecyclerView.M(view) + ((GridLayoutManager.b) view.getLayoutParams()).f33066f <= this.l) {
            rect.top = baseRoomFragment.f48568e;
        }
    }
}
