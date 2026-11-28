package com.apple.android.music.common;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p202ja.C5107c;

/* JADX INFO: renamed from: com.apple.android.music.common.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.MainActivity$showPrivacyIfNotAcknowledged$shownWhatsNew$1", f = "MainActivity.kt", l = {}, m = "invokeSuspend")
public final class C3451b0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Boolean>, Object> {
    public C3451b0() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3451b0(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Boolean> continuation) {
        return ((C3451b0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        C5107c.f60731a.getClass();
        Boolean bool = (Boolean) C5107c.f().d(C5107c.f60761y, Boolean.FALSE);
        bool.getClass();
        return bool;
    }
}
