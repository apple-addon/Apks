package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3994k<T> implements java.util.Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.C3993j f47435a;

    public C3994k(com.apple.android.music.player2.C3993j r1) {
            r0 = this;
            r0.<init>()
            r0.f47435a = r1
            return
    }

    @Override // java.util.Comparator
    public final int compare(T r1, T r2) {
            r0 = this;
            com.apple.android.music.player2.j r0 = r0.f47435a
            int r0 = r0.compare(r1, r2)
            if (r0 == 0) goto L9
            return r0
        L9:
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r2 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r2
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r1 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r1
            boolean r0 = com.apple.android.music.utils.ExtensionsKt.r(r1)
            boolean r1 = com.apple.android.music.utils.ExtensionsKt.r(r2)
            int r0 = java.lang.Boolean.compare(r0, r1)
            return r0
    }
}
