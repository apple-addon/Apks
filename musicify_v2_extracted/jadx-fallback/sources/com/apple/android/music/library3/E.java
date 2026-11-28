package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$startPageRefresh$2$1$1", f = "LibraryComposeContentFragment.kt", l = {}, m = "invokeSuspend")
public final class E extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44323a;

    public E(com.apple.android.music.library3.LibraryComposeContentFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library3.E> r2) {
            r0 = this;
            r0.f44323a = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.library3.E r1 = new com.apple.android.music.library3.E
            com.apple.android.music.library3.LibraryComposeContentFragment r0 = r0.f44323a
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.library3.E r0 = (com.apple.android.music.library3.E) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            com.apple.android.music.library3.LibraryComposeContentFragment r1 = r1.f44323a
            com.apple.android.music.library2.LibraryViewModel r1 = r1.getLibraryViewModel()
            r2 = 0
            r1.updatePullToRefreshState(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
