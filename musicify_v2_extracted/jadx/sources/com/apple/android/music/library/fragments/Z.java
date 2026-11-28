package com.apple.android.music.library.fragments;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z extends GridLayoutManager {
    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final void t0(RecyclerView.u uVar, RecyclerView.z zVar) {
        try {
            super.t0(uVar, zVar);
        } catch (IllegalArgumentException | IndexOutOfBoundsException e10) {
            int i10 = Y.f43965Z;
            p080dc.c.c(e10);
        }
    }
}
