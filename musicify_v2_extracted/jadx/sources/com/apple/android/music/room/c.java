package com.apple.android.music.room;

import androidx.recyclerview.widget.GridLayoutManager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends GridLayoutManager.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseRoomFragment f48622e;

    public c(BaseRoomFragment baseRoomFragment) {
        this.f48622e = baseRoomFragment;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.c
    public final int f(int i10) {
        return this.f48622e.x1();
    }
}
