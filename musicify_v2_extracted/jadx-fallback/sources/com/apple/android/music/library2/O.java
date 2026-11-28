package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$onMediaLibraryCreated$1", f = "LibraryTopNavigationFragment.kt", l = {}, m = "invokeSuspend")
public final class O extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super java.lang.Boolean>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Throwable f44213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f44214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.J f44215c;

    public O(p308oi.a<kotlin.Unit> r1, com.apple.android.music.library2.J r2, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.O> r3) {
            r0 = this;
            r0.f44214b = r1
            r0.f44215c = r2
            r1 = 3
            r0.<init>(r1, r3)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super java.lang.Boolean> r2, java.lang.Throwable r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r1 = this;
            Qj.h r2 = (Qj.InterfaceC1833h) r2
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            com.apple.android.music.library2.O r2 = new com.apple.android.music.library2.O
            oi.a<kotlin.Unit> r0 = r1.f44214b
            com.apple.android.music.library2.J r1 = r1.f44215c
            r2.<init>(r0, r1, r4)
            r2.f44213a = r3
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r1 = r2.invokeSuspend(r1)
            return r1
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            java.lang.Throwable r2 = r1.f44213a
            if (r2 != 0) goto Lf
            oi.a<kotlin.Unit> r1 = r1.f44214b
            r1.invoke()
            goto L1e
        Lf:
            com.apple.android.music.library2.J r1 = r1.f44215c
            java.lang.String r1 = r1.b0()
            java.lang.String r0 = "onMediaLibraryCreated(): canceled before MediaLibrary could be created!"
            int r1 = android.util.Log.w(r1, r0, r2)
            Nj.K.c(r1)
        L1e:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
