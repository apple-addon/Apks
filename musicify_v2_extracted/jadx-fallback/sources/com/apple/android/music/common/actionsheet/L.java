package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.RecyclerView f40818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f40819b;

    public L(androidx.recyclerview.widget.RecyclerView r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f40818a = r1
            r0.f40819b = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r4.f40818a
            int r1 = r0.getPaddingLeft()
            int r2 = r0.getPaddingTop()
            int r3 = r0.getPaddingRight()
            int r4 = r4.f40819b
            r0.setPadding(r1, r2, r3, r4)
            r4 = 0
            r0.setClipToPadding(r4)
            return
    }
}
