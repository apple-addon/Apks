package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B extends Sh.a<com.apple.android.medialibrary.results.l> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NewPlayerQueueViewFragment f46428b;

    public B(NewPlayerQueueViewFragment newPlayerQueueViewFragment) {
        this.f46428b = newPlayerQueueViewFragment;
    }

    @Override // p522zh.k
    public final void c(Object obj) {
        com.apple.android.medialibrary.results.l svQueryResults = (com.apple.android.medialibrary.results.l) obj;
        kotlin.jvm.internal.l.g(svQueryResults, "svQueryResults");
        String str = NewPlayerQueueViewFragment.f46482J0;
        this.f46428b.d2(svQueryResults);
    }

    @Override // p522zh.k
    public final void onError(Throwable e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        String str = NewPlayerQueueViewFragment.f46482J0;
        e10.getMessage();
    }

    @Override // p522zh.k
    public final void b() {
    }
}
