package com.apple.android.music.common.actionsheet;

import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC11626K implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView f42004a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f42005b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f42006c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f42007d;

    public ViewTreeObserverOnGlobalLayoutListenerC11626K(RecyclerView recyclerView, int i10, int i11, int i12) {
        this.f42004a = recyclerView;
        this.f42005b = i10;
        this.f42006c = i11;
        this.f42007d = i12;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        RecyclerView recyclerView = this.f42004a;
        recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int height = recyclerView.getHeight() + this.f42005b;
        int i10 = this.f42006c;
        if (height > i10) {
            recyclerView.getLayoutParams().height = i10 - (this.f42007d / 2);
            recyclerView.requestLayout();
        }
    }
}
