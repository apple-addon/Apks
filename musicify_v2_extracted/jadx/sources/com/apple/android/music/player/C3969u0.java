package com.apple.android.music.player;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.player.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$switchToWranglerPlayerController$1", f = "MediaSessionManager.kt", l = {511}, m = "invokeSuspend")
public final class C3969u0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3946m0 f47094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y9.f f47095c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3969u0(C3946m0 c3946m0, Y9.f fVar, Continuation<? super C3969u0> continuation) {
        super(2, continuation);
        this.f47094b = c3946m0;
        this.f47095c = fVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3969u0(this.f47094b, this.f47095c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3969u0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f47093a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            C3946m0 c3946m0 = this.f47094b;
            c3946m0.f46992h.removeListener(c3946m0.f46995k);
            this.f47093a = 1;
            if (c3946m0.h(this.f47095c, false, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
