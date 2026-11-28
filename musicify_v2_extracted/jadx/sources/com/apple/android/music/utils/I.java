package com.apple.android.music.utils;

import I.C1260q0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.CpuLoggerKt$postDelayedAsync$1", f = "CpuLogger.kt", l = {BR.duration}, m = "invokeSuspend")
public final class I extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f51134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1260q0 f51135c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(C1260q0 c1260q0, Continuation continuation) {
        super(2, continuation);
        this.f51135c = c1260q0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        I i10 = new I(this.f51135c, continuation);
        i10.f51134b = obj;
        return i10;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((I) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Nj.G g10;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f51133a;
        C1260q0 c1260q0 = this.f51135c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Nj.G g11 = (Nj.G) this.f51134b;
            this.f51134b = g11;
            this.f51133a = 1;
            if (Nj.S.b(8000L, this) == aVar) {
                return aVar;
            }
            g10 = g11;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g10 = (Nj.G) this.f51134b;
            p020ai.r.b(obj);
        }
        if (Nj.H.g(g10)) {
            c1260q0.invoke();
        }
        return Unit.f62964a;
    }
}
