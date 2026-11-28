package com.apple.android.music.utils;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.TimingUtils$Companion$createDebouncedUntilLast$1$1", f = "TimingUtils.kt", l = {36}, m = "invokeSuspend")
public final class Y0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f51208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Object, Unit> f51209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f51210d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y0(long j10, p308oi.l<Object, Unit> lVar, Object obj, Continuation<? super Y0> continuation) {
        super(2, continuation);
        this.f51208b = j10;
        this.f51209c = lVar;
        this.f51210d = obj;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Y0(this.f51208b, this.f51209c, this.f51210d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((Y0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f51207a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f51207a = 1;
            if (Nj.S.b(this.f51208b, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        this.f51209c.invoke(this.f51210d);
        return Unit.f62964a;
    }
}
