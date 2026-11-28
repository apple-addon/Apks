package com.apple.android.music.player;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.player.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$switchController$2", f = "MediaSessionManager.kt", l = {}, m = "invokeSuspend")
public final class C3963r0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3946m0 f47063a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3963r0(C3946m0 c3946m0, Continuation<? super C3963r0> continuation) {
        super(2, continuation);
        this.f47063a = c3946m0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3963r0(this.f47063a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3963r0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        this.f47063a.f46992h.release();
        return Unit.f62964a;
    }
}
