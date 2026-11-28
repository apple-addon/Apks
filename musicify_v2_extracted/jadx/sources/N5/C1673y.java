package N5;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: N5.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.work.impl.UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1", f = "UnfinishedWorkListener.kt", l = {59}, m = "invokeSuspend")
public final class C1673y extends p150gi.i implements p308oi.r<InterfaceC1833h<? super Boolean>, Throwable, Long, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long f13128b;

    @Override // p308oi.r
    public final Object invoke(InterfaceC1833h<? super Boolean> interfaceC1833h, Throwable th2, Long l, Continuation<? super Boolean> continuation) {
        long jLongValue = l.longValue();
        C1673y c1673y = new C1673y(4, continuation);
        c1673y.f13128b = jLongValue;
        return c1673y.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f13127a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            long j10 = this.f13128b;
            M5.r rVarA = M5.r.a();
            int i11 = A.f12974b;
            rVarA.getClass();
            long jMin = Math.min(j10 * ((long) 30000), A.f12973a);
            this.f13127a = 1;
            if (Nj.S.b(jMin, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Boolean.TRUE;
    }
}
