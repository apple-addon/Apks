package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3990g<T> implements java.util.Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47414a;

    public C3990g(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f47414a = r1
            return
    }

    @Override // java.util.Comparator
    public final int compare(T r2, T r3) {
            r1 = this;
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r3 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r3
            java.lang.String r3 = r3.getLanguageTag()
            java.lang.String r1 = r1.f47414a
            r0 = 1
            boolean r3 = Gj.w.y(r1, r3, r0)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r2 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r2
            java.lang.String r2 = r2.getLanguageTag()
            boolean r1 = Gj.w.y(r1, r2, r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            int r1 = com.apple.android.music.library3.librarypin.o.g(r3, r1)
            return r1
    }
}
