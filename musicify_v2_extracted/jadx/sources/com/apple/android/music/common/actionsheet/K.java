package com.apple.android.music.common.actionsheet;

import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f40814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f40815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f40816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f40817d;

    public K(RecyclerView recyclerView, int i10, int i11, int i12) {
        this.f40814a = recyclerView;
        this.f40815b = i10;
        this.f40816c = i11;
        this.f40817d = i12;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        RecyclerView recyclerView = this.f40814a;
        recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int height = recyclerView.getHeight() + this.f40815b;
        int i10 = this.f40816c;
        if (height > i10) {
            recyclerView.getLayoutParams().height = i10 - (this.f40817d / 2);
            recyclerView.requestLayout();
        }
    }
}
