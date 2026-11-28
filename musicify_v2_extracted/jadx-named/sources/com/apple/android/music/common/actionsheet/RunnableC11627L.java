package com.apple.android.music.common.actionsheet;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC11627L implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView f42008a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f42009b;

    public RunnableC11627L(RecyclerView recyclerView, int i10) {
        this.f42008a = recyclerView;
        this.f42009b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f42008a;
        recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), this.f42009b);
        recyclerView.setClipToPadding(false);
    }
}
