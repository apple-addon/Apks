package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AMApplicationObserver$isVersionUpgrade$currentVersion$1", f = "AMApplicationObserver.kt", l = {}, m = "invokeSuspend")
public final class C3585e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Long>, java.lang.Object> {
    public C3585e() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.e r0 = new com.apple.android.music.e
            r1 = 2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Long> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.e r0 = (com.apple.android.music.C3585e) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r3)
            ja.c r2 = p202ja.C5107c.f60731a
            r2.getClass()
            ja.E0 r2 = p202ja.C5107c.f()
            r0 = 0
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            O2.e$a<java.lang.Long> r0 = p202ja.C5107c.f60747i
            java.lang.Object r2 = r2.d(r0, r3)
            java.lang.Number r2 = (java.lang.Number) r2
            long r2 = r2.longValue()
            java.lang.Long r0 = new java.lang.Long
            r0.<init>(r2)
            return r0
    }
}
