package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3991h<T> implements java.util.Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.C3990g f47425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47426b;

    public C3991h(com.apple.android.music.player2.C3990g r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f47425a = r1
            r0.f47426b = r2
            return
    }

    @Override // java.util.Comparator
    public final int compare(T r3, T r4) {
            r2 = this;
            com.apple.android.music.player2.g r0 = r2.f47425a
            int r0 = r0.compare(r3, r4)
            if (r0 == 0) goto L9
            return r0
        L9:
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r4 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r4
            java.lang.String r4 = r4.getLanguageTag()
            r0 = 0
            java.lang.String r2 = r2.f47426b
            r1 = 1
            if (r4 == 0) goto L20
            kotlin.jvm.internal.l.d(r2)
            boolean r4 = Gj.w.E(r4, r2, r1)
            if (r4 != r1) goto L20
            r4 = r1
            goto L21
        L20:
            r4 = r0
        L21:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r3 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r3
            java.lang.String r3 = r3.getLanguageTag()
            if (r3 == 0) goto L37
            kotlin.jvm.internal.l.d(r2)
            boolean r2 = Gj.w.E(r3, r2, r1)
            if (r2 != r1) goto L37
            r0 = r1
        L37:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            int r2 = com.apple.android.music.library3.librarypin.o.g(r4, r2)
            return r2
    }
}
