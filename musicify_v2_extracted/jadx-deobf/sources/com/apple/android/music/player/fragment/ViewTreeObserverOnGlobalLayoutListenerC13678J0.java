package com.apple.android.music.player.fragment;

import android.util.Size;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22519la;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC13678J0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerSongViewFragment f47732a;

    public ViewTreeObserverOnGlobalLayoutListenerC13678J0(PlayerSongViewFragment playerSongViewFragment) {
        this.f47732a = playerSongViewFragment;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        PlayerSongViewFragment playerSongViewFragment = this.f47732a;
        AbstractC22519la abstractC22519la = playerSongViewFragment.f47962b0;
        if (abstractC22519la == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        FrameLayout artworkContainer = abstractC22519la.f74585X;
        C19981l.m26524f(artworkContainer, "artworkContainer");
        if (artworkContainer.getWidth() > 0 && artworkContainer.getHeight() > 0) {
            artworkContainer.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
        playerSongViewFragment.f47966f0 = new Size(artworkContainer.getWidth(), artworkContainer.getHeight());
    }
}
