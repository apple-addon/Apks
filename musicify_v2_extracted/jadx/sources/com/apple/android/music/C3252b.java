package com.apple.android.music;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p202ja.C5107c;

/* JADX INFO: renamed from: com.apple.android.music.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AMApplicationObserver$initiateAMLogging$pendingSendLogFile$1", f = "AMApplicationObserver.kt", l = {}, m = "invokeSuspend")
public final class C3252b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Boolean>, Object> {
    public C3252b() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3252b(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Boolean> continuation) {
        return ((C3252b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        return Boolean.valueOf(C5107c.h());
    }
}
