package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H implements android.view.ViewTreeObserver.OnWindowFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46450a;

    public H(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46450a = r1
            return
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean r2) {
            r1 = this;
            java.lang.String r0 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f46527o1
            r0 = r2 ^ 1
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1 = r1.f46450a
            r1.f46543O0 = r0
            boolean r0 = r1.isResumed()
            if (r0 == 0) goto L24
            boolean r0 = r1.isHidden()
            if (r0 != 0) goto L24
            r0 = 3
            boolean r0 = r1.h1(r0)
            if (r0 == 0) goto L24
            android.widget.PopupWindow r0 = r1.f46567l1
            if (r0 != 0) goto L24
            androidx.databinding.i r1 = r1.f46534F0
            r1.k(r2)
        L24:
            return
    }
}
