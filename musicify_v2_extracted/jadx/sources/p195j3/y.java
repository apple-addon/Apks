package p195j3;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.glance.session.SessionWorkerKt$runSession$5", f = "SessionWorker.kt", l = {}, m = "invokeSuspend", v = 1)
public final class y extends i implements p<Boolean, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f60152a;

    public y() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        y yVar = new y(2, continuation);
        yVar.f60152a = ((Boolean) obj).booleanValue();
        return yVar;
    }

    @Override // p308oi.p
    public final Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
        Boolean bool2 = bool;
        bool2.booleanValue();
        return ((y) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        return Boolean.valueOf(this.f60152a);
    }
}
