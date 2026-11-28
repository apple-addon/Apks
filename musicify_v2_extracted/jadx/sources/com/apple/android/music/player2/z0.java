package com.apple.android.music.player2;

import Nj.InterfaceC1721r0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player2.VideoSeek10SecondsButtonKt$VideoSeek10SecondsButton$1$1", f = "VideoSeek10SecondsButton.kt", l = {50}, m = "invokeSuspend")
public final class z0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<InterfaceC1721r0> f47503a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(p308oi.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f47503a = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new z0(this.f47503a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((z0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        return Unit.f62964a;
    }
}
