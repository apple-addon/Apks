package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$observeLibraryContent$2$1$1$1", f = "LibraryComposeContentFragment.kt", l = {}, m = "invokeSuspend")
public final class C3719x extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Throwable f44806b;

    public C3719x(com.apple.android.music.library3.LibraryComposeContentFragment r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super com.apple.android.music.library3.C3719x> r3) {
            r0 = this;
            r0.f44805a = r1
            r0.f44806b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.library3.x r2 = new com.apple.android.music.library3.x
            com.apple.android.music.library3.LibraryComposeContentFragment r0 = r1.f44805a
            java.lang.Throwable r1 = r1.f44806b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.library3.x r0 = (com.apple.android.music.library3.C3719x) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            com.apple.android.music.library3.LibraryComposeContentFragment r1 = r1.f44805a
            r1.getClass()
            com.apple.android.music.library2.LibraryViewModel r2 = r1.getLibraryViewModel()
            androidx.lifecycle.H r2 = r2.getRecentItemsLiveResult()
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L26
            boolean r2 = r2.isEmpty()
            r0 = 1
            if (r2 != r0) goto L26
            com.apple.android.medialibrary.results.SVMediaError$a r2 = com.apple.android.medialibrary.results.SVMediaError.a.Unknown
            r1.a1(r2)
        L26:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
