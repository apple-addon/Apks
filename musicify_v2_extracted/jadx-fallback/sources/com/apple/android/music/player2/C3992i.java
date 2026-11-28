package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3992i<T> implements java.util.Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.C3991h f47429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.playback.model.MediaPlayerTrackInfo f47430b;

    public C3992i(com.apple.android.music.player2.C3991h r1, com.apple.android.music.playback.model.MediaPlayerTrackInfo r2) {
            r0 = this;
            r0.<init>()
            r0.f47429a = r1
            r0.f47430b = r2
            return
    }

    @Override // java.util.Comparator
    public final int compare(T r5, T r6) {
            r4 = this;
            com.apple.android.music.player2.h r0 = r4.f47429a
            int r0 = r0.compare(r5, r6)
            if (r0 == 0) goto L9
            return r0
        L9:
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r6 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r6
            r0 = 0
            r1 = 1
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r4 = r4.f47430b
            if (r4 == 0) goto L37
            java.lang.String r2 = r4.getLanguageTag()
            if (r2 == 0) goto L37
            java.lang.String r3 = r6.getLanguageTag()
            boolean r2 = r2.equalsIgnoreCase(r3)
            if (r2 != r1) goto L37
            int r2 = r4.getType()
            int r3 = r6.getType()
            if (r2 != r3) goto L37
            int r2 = r4.getRoleFlags()
            int r6 = r6.getRoleFlags()
            if (r2 != r6) goto L37
            r6 = r1
            goto L38
        L37:
            r6 = r0
        L38:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r5 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r5
            if (r4 == 0) goto L65
            java.lang.String r2 = r4.getLanguageTag()
            if (r2 == 0) goto L65
            java.lang.String r3 = r5.getLanguageTag()
            boolean r2 = r2.equalsIgnoreCase(r3)
            if (r2 != r1) goto L65
            int r2 = r4.getType()
            int r3 = r5.getType()
            if (r2 != r3) goto L65
            int r4 = r4.getRoleFlags()
            int r5 = r5.getRoleFlags()
            if (r4 != r5) goto L65
            r0 = r1
        L65:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            int r4 = com.apple.android.music.library3.librarypin.o.g(r6, r4)
            return r4
    }
}
