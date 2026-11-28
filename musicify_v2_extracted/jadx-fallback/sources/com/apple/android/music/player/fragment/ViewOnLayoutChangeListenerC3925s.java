package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC3925s implements android.view.View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.NewPlayerQueueViewFragment f46885a;

    public ViewOnLayoutChangeListenerC3925s(com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46885a = r1
            return
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            r0 = this;
            r1.removeOnLayoutChangeListener(r0)
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r0 = r0.f46885a
            q8.oa r0 = r0.f46499r0
            if (r0 == 0) goto L24
            java.lang.String r2 = "queueMainContent"
            androidx.recyclerview.widget.RecyclerView r0 = r0.f73139c0
            kotlin.jvm.internal.l.f(r0, r2)
            int r1 = r1.getHeight()
            int r2 = r0.getPaddingLeft()
            int r3 = r0.getPaddingTop()
            int r4 = r0.getPaddingRight()
            r0.setPadding(r2, r3, r4, r1)
            return
        L24:
            java.lang.String r0 = "queueSheetBinding"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }
}
