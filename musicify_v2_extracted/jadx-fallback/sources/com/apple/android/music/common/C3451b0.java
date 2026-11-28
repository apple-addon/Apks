package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.MainActivity$showPrivacyIfNotAcknowledged$shownWhatsNew$1", f = "MainActivity.kt", l = {}, m = "invokeSuspend")
public final class C3451b0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {
    public C3451b0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.common.b0 r0 = new com.apple.android.music.common.b0
            r1 = 2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.common.b0 r0 = (com.apple.android.music.common.C3451b0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            ja.c r1 = p202ja.C5107c.f60731a
            r1.getClass()
            ja.E0 r1 = p202ja.C5107c.f()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r0 = p202ja.C5107c.f60761y
            java.lang.Object r1 = r1.d(r0, r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r1.getClass()
            return r1
    }
}
