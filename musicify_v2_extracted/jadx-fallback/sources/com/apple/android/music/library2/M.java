package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$listenToMediaLibraryUpdateEvents$1", f = "LibraryTopNavigationFragment.kt", l = {}, m = "invokeSuspend")
public final class M extends p150gi.i implements p308oi.p<com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f44208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.J f44209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ck.C1036v f44210c;

    public M(com.apple.android.music.library2.J r1, Ck.C1036v r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f44209b = r1
            r0.f44210c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.library2.M r0 = new com.apple.android.music.library2.M
            Ck.v r1 = r2.f44210c
            com.apple.android.music.library2.J r2 = r2.f44209b
            r0.<init>(r2, r1, r4)
            r0.f44208a = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1 = (com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.library2.M r0 = (com.apple.android.music.library2.M) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            java.lang.Object r2 = r1.f44208a
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r2 = (com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent) r2
            com.apple.android.music.library2.J r0 = r1.f44209b
            r0.getClass()
            int r0 = r2.f37761a
            Ck.v r1 = r1.f44210c
            r1.invoke(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
