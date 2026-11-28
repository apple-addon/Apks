package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J implements android.view.View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46460a;

    public J(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46460a = r1
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(android.view.View r1) {
            r0 = this;
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(android.view.View r2) {
            r1 = this;
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1 = r1.f46460a
            com.apple.android.music.player.fragment.H r0 = r1.f46551W0
            if (r0 == 0) goto Lf
            android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()
            com.apple.android.music.player.fragment.H r1 = r1.f46551W0
            r2.removeOnWindowFocusChangeListener(r1)
        Lf:
            return
    }
}
