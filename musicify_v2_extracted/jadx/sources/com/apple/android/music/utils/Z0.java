package com.apple.android.music.utils;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.TimingUtils$Companion$createDebouncedUntilLast$2$1", f = "TimingUtils.kt", l = {57}, m = "invokeSuspend")
public final class Z0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f51212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F7.r f51213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f51214d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z0(long j10, F7.r rVar, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f51212b = j10;
        this.f51213c = rVar;
        this.f51214d = obj;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Z0(this.f51212b, this.f51213c, this.f51214d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((Z0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f51211a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f51211a = 1;
            if (Nj.S.b(this.f51212b, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        this.f51213c.invoke(this.f51214d);
        return Unit.f62964a;
    }
}
