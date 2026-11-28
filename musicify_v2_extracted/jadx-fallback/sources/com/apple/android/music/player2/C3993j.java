package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3993j<T> implements java.util.Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.C3992i f47431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.text.Collator f47432b;

    public C3993j(com.apple.android.music.player2.C3992i r1, java.text.Collator r2) {
            r0 = this;
            r0.<init>()
            r0.f47431a = r1
            r0.f47432b = r2
            return
    }

    @Override // java.util.Comparator
    public final int compare(T r4, T r5) {
            r3 = this;
            com.apple.android.music.player2.i r0 = r3.f47431a
            int r0 = r0.compare(r4, r5)
            if (r0 == 0) goto L9
            return r0
        L9:
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r5 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r5
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r4 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r4
            java.lang.String r4 = r4.getDisplayName()
            java.lang.String r0 = ""
            if (r4 != 0) goto L16
            r4 = r0
        L16:
            r1 = 40
            r2 = 65535(0xffff, float:9.1834E-41)
            java.lang.String r4 = Gj.w.C(r4, r1, r2)
            java.lang.String r5 = r5.getDisplayName()
            if (r5 != 0) goto L26
            goto L27
        L26:
            r0 = r5
        L27:
            java.lang.String r5 = Gj.w.C(r0, r1, r2)
            java.text.Collator r3 = r3.f47432b
            int r3 = r3.compare(r4, r5)
            return r3
    }
}
