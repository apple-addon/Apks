package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B extends Sh.a<com.apple.android.medialibrary.results.l> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.NewPlayerQueueViewFragment f46428b;

    public B(com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r1) {
            r0 = this;
            r0.f46428b = r1
            r0.<init>()
            return
    }

    @Override // p522zh.k
    public final void b() {
            r0 = this;
            return
    }

    @Override // p522zh.k
    public final void c(java.lang.Object r2) {
            r1 = this;
            com.apple.android.medialibrary.results.l r2 = (com.apple.android.medialibrary.results.l) r2
            java.lang.String r0 = "svQueryResults"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.f46482J0
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r1 = r1.f46428b
            r1.d2(r2)
            return
    }

    @Override // p522zh.k
    public final void onError(java.lang.Throwable r1) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.f46482J0
            r1.getMessage()
            return
    }
}
