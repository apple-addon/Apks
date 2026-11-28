package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J0 implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerSongViewFragment f46461a;

    public J0(com.apple.android.music.player.fragment.PlayerSongViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46461a = r1
            return
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
            r3 = this;
            com.apple.android.music.player.fragment.PlayerSongViewFragment r0 = r3.f46461a
            q8.la r1 = r0.f46690b0
            if (r1 == 0) goto L30
            java.lang.String r2 = "artworkContainer"
            android.widget.FrameLayout r1 = r1.f72877X
            kotlin.jvm.internal.l.f(r1, r2)
            int r2 = r1.getWidth()
            if (r2 <= 0) goto L20
            int r2 = r1.getHeight()
            if (r2 <= 0) goto L20
            android.view.ViewTreeObserver r2 = r1.getViewTreeObserver()
            r2.removeOnGlobalLayoutListener(r3)
        L20:
            android.util.Size r3 = new android.util.Size
            int r2 = r1.getWidth()
            int r1 = r1.getHeight()
            r3.<init>(r2, r1)
            r0.f46694f0 = r3
            return
        L30:
            java.lang.String r3 = "songViewBinding"
            kotlin.jvm.internal.l.m(r3)
            r3 = 0
            throw r3
    }
}
