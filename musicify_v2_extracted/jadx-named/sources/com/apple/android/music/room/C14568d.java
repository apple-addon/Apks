package com.apple.android.music.room;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.C11501F0;

/* JADX INFO: renamed from: com.apple.android.music.room.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14568d extends C11501F0 {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f49983l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ BaseRoomFragment f49984m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14568d(BaseRoomFragment baseRoomFragment, Context context, int i10, int i11) {
        super(context, i10);
        this.f49984m = baseRoomFragment;
        this.f49983l = i11;
    }

    @Override // com.apple.android.music.common.C11501F0, androidx.recyclerview.widget.RecyclerView.AbstractC9412m
    /* JADX INFO: renamed from: f */
    public final void mo13264f(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C9425z c9425z) {
        super.mo13264f(rect, view, recyclerView, c9425z);
        BaseRoomFragment baseRoomFragment = this.f49984m;
        baseRoomFragment.f49925b.getClass();
        if (RecyclerView.m13434M(view) + ((GridLayoutManager.C9387b) view.getLayoutParams()).f33567f <= this.f49983l) {
            rect.top = baseRoomFragment.f49928e;
        }
    }
}
