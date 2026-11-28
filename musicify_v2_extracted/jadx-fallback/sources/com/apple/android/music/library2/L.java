package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$listenToMediaLibraryState$2", f = "LibraryTopNavigationFragment.kt", l = {}, m = "invokeSuspend")
public final class L extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Throwable f44093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.J f44094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ R4.n f44095c;

    public L(com.apple.android.music.library2.J r1, R4.n r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f44094b = r1
            r0.f44095c = r2
            r1 = 3
            r0.<init>(r1, r3)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState> r2, java.lang.Throwable r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r1 = this;
            Qj.h r2 = (Qj.InterfaceC1833h) r2
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            com.apple.android.music.library2.L r2 = new com.apple.android.music.library2.L
            R4.n r0 = r1.f44095c
            com.apple.android.music.library2.J r1 = r1.f44094b
            r2.<init>(r1, r0, r4)
            r2.f44093a = r3
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r1 = r2.invokeSuspend(r1)
            return r1
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            java.lang.Throwable r2 = r1.f44093a
            com.apple.android.music.library2.J r0 = r1.f44094b
            if (r2 != 0) goto L25
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 == 0) goto L16
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r2.f37779h
            goto L17
        L16:
            r2 = 0
        L17:
            r0.getClass()
            java.util.Objects.toString(r2)
            if (r2 == 0) goto L32
            R4.n r1 = r1.f44095c
            r1.invoke(r2)
            goto L32
        L25:
            java.lang.String r1 = r0.b0()
            java.lang.String r0 = "listenToMediaLibraryState(): canceled before MediaLibrary was successfully initialized!"
            int r1 = android.util.Log.w(r1, r0, r2)
            Nj.K.c(r1)
        L32:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
