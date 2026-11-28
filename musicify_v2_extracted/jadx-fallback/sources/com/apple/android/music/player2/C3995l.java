package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3995l<T> implements java.util.Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.C3994k f47436a;

    public C3995l(com.apple.android.music.player2.C3994k r1) {
            r0 = this;
            r0.<init>()
            r0.f47436a = r1
            return
    }

    @Override // java.util.Comparator
    public final int compare(T r2, T r3) {
            r1 = this;
            com.apple.android.music.player2.k r1 = r1.f47436a
            int r1 = r1.compare(r2, r3)
            if (r1 == 0) goto L9
            return r1
        L9:
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r3 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r3
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r2 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r2
            java.lang.Object r1 = com.apple.android.music.player2.FullScreenVideoViewModel.b.f47245c
            int r2 = r2.getType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r2 = r1.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r2 == 0) goto L27
            int r2 = r2.intValue()
            goto L28
        L27:
            r2 = r0
        L28:
            int r3 = r3.getType()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r1 = r1.get(r3)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L3c
            int r0 = r1.intValue()
        L3c:
            int r1 = kotlin.jvm.internal.l.h(r2, r0)
            return r1
    }
}
