package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC3896b implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3902e f46728a;

    public ViewOnClickListenerC3896b(com.apple.android.music.player.fragment.AbstractC3902e r1) {
            r0 = this;
            r0.<init>()
            r0.f46728a = r1
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            com.apple.android.music.player.fragment.e r1 = r1.f46728a
            android.view.View r2 = r1.S1()
            int r2 = r2.getVisibility()
            if (r2 == 0) goto L15
            r2 = 0
            int[] r0 = new int[r2]
            r1.N1(r2, r0)
            r1.a2()
        L15:
            return
    }
}
