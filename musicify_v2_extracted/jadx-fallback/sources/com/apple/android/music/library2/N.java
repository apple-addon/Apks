package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$listenToMediaLibraryUpdateEvents$2", f = "LibraryTopNavigationFragment.kt", l = {}, m = "invokeSuspend")
public final class N extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Throwable f44211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.J f44212b;

    public N(com.apple.android.music.library2.J r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.N> r2) {
            r0 = this;
            r0.f44212b = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            com.apple.android.music.library2.N r1 = new com.apple.android.music.library2.N
            com.apple.android.music.library2.J r0 = r0.f44212b
            r1.<init>(r0, r3)
            r1.f44211a = r2
            kotlin.Unit r0 = kotlin.Unit.f62964a
            java.lang.Object r0 = r1.invokeSuspend(r0)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r3)
            java.lang.Throwable r3 = r2.f44211a
            com.apple.android.music.library2.J r2 = r2.f44212b
            r2.getClass()
            if (r3 != 0) goto Lf
            goto L1c
        Lf:
            java.lang.Class r0 = r3.getClass()
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r1.b(r0)
            r0.i()
        L1c:
            if (r3 == 0) goto L22
            r3 = 0
            r2.S(r3)
        L22:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
