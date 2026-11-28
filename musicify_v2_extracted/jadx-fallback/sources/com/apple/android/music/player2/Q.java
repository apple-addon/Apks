package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q implements p308oi.a<kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoViewModel f47292a;

    public Q(com.apple.android.music.player2.FullScreenVideoViewModel r1) {
            r0 = this;
            r0.<init>()
            r0.f47292a = r1
            return
    }

    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r2 = this;
            com.apple.android.music.player2.FullScreenVideoViewModel r2 = r2.f47292a
            J4.x r0 = r2.getMediaBrowser()
            if (r0 == 0) goto L19
            boolean r1 = r2.isPauseDisplayed()
            if (r1 == 0) goto L16
            r0.pause()
            r0 = 1
            r2.setArePlayerControlsVisible(r0)
            goto L19
        L16:
            r0.play()
        L19:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
