package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AppleMusicApplication$requestIntegrityToken$1", f = "AppleMusicApplication.kt", l = {1642}, m = "invokeSuspend")
public final class E extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37957a;

    public E() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.E r0 = new com.apple.android.music.E
            r1 = 2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.E r0 = (com.apple.android.music.E) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f37957a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L26
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            com.apple.android.music.utils.c r4 = new com.apple.android.music.utils.c
            r4.<init>()
            r3.f37957a = r2
            java.lang.Object r4 = r4.a(r3)
            if (r4 != r0) goto L26
            return r0
        L26:
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L46
            lb.b r3 = D1.v.e()
            ai.t r3 = r3.f64308p
            java.lang.Object r3 = r3.getValue()
            jb.s r3 = (p203jb.s) r3
            r3.getClass()
            lb.b r3 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface r3 = r3.g()
            java.lang.String r0 = "appIntegrityToken"
            r3.setKey(r0, r4)
        L46:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
