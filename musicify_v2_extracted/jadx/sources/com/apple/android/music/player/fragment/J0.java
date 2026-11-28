package com.apple.android.music.player.fragment;

import android.util.Size;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import p338q8.AbstractC5995la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerSongViewFragment f46461a;

    public J0(PlayerSongViewFragment playerSongViewFragment) {
        this.f46461a = playerSongViewFragment;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        PlayerSongViewFragment playerSongViewFragment = this.f46461a;
        AbstractC5995la abstractC5995la = playerSongViewFragment.f46690b0;
        if (abstractC5995la == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        FrameLayout artworkContainer = abstractC5995la.f72877X;
        kotlin.jvm.internal.l.f(artworkContainer, "artworkContainer");
        if (artworkContainer.getWidth() > 0 && artworkContainer.getHeight() > 0) {
            artworkContainer.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
        playerSongViewFragment.f46694f0 = new Size(artworkContainer.getWidth(), artworkContainer.getHeight());
    }
}
