package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.RecyclerView f40814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f40815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f40816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f40817d;

    public K(androidx.recyclerview.widget.RecyclerView r1, int r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f40814a = r1
            r0.f40815b = r2
            r0.f40816c = r3
            r0.f40817d = r4
            return
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
            r3 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r3.f40814a
            android.view.ViewTreeObserver r1 = r0.getViewTreeObserver()
            r1.removeOnGlobalLayoutListener(r3)
            int r1 = r0.getHeight()
            int r2 = r3.f40815b
            int r1 = r1 + r2
            int r2 = r3.f40816c
            if (r1 <= r2) goto L22
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            int r3 = r3.f40817d
            int r3 = r3 / 2
            int r2 = r2 - r3
            r1.height = r2
            r0.requestLayout()
        L22:
            return
    }
}
