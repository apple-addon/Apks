package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p extends kotlin.jvm.internal.C5267k implements p308oi.l<java.util.Set<? extends p200j8.A>, kotlin.Unit> {
    @Override // p308oi.l
    public final kotlin.Unit invoke(java.util.Set<? extends p200j8.A> r2) {
            r1 = this;
            java.util.Set r2 = (java.util.Set) r2
            java.lang.Object r1 = r1.receiver
            com.apple.android.music.concerts.ConcertHubFragment r1 = (com.apple.android.music.concerts.ConcertHubFragment) r1
            int r0 = com.apple.android.music.concerts.ConcertHubFragment.f42745d
            com.apple.android.music.concerts.ConcertHubViewModel r1 = r1.t1()
            if (r2 != 0) goto L10
            bi.z r2 = p042bi.z.f36260a
        L10:
            r1.updateGenres(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
