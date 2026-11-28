package com.apple.android.music.utils;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.TimingUtils$Companion$createDebouncedUntilLast$3$1", f = "TimingUtils.kt", l = {80}, m = "invokeSuspend")
public final class a1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f51229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f51230c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(long j10, p308oi.a<Unit> aVar, Continuation<? super a1> continuation) {
        super(2, continuation);
        this.f51229b = j10;
        this.f51230c = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a1(this.f51229b, this.f51230c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((a1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f51228a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f51228a = 1;
            if (Nj.S.b(this.f51229b, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        this.f51230c.invoke();
        return Unit.f62964a;
    }
}
