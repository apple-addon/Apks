package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O0<T> implements Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.player.O0<T> f46088a = null;

    static {
            com.apple.android.music.player.O0 r0 = new com.apple.android.music.player.O0
            r0.<init>()
            com.apple.android.music.player.O0.f46088a = r0
            return
    }

    @Override // Dh.e
    public final void accept(java.lang.Object r2) {
            r1 = this;
            com.apple.android.mediaservices.utils.b r2 = (com.apple.android.mediaservices.utils.b) r2
            if (r2 == 0) goto L36
            boolean r1 = r2.b()
            if (r1 != 0) goto L36
            java.lang.Object r1 = r2.a()
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            int r2 = r1.getItemCount()
            if (r2 <= 0) goto L36
            r2 = 0
            com.apple.android.music.model.CollectionItemView r1 = r1.getItemAtIndex(r2)
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            r0.getClass()
            boolean r0 = com.apple.android.music.player.L0.g(r1)
            if (r0 == 0) goto L27
            return
        L27:
            if (r1 == 0) goto L2d
            int r2 = r1.getContentType()
        L2d:
            boolean r1 = com.apple.android.music.common.r.T(r2)
            if (r1 == 0) goto L36
            M9.p.l()
        L36:
            Ah.a r1 = com.apple.android.music.player.L0.f45982b
            r1.d()
            return
    }
}
