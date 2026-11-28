package O;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$scrollBy$2", f = "ScrollExtensions.kt", l = {}, m = "invokeSuspend", v = 1)
public final class M0 extends p150gi.i implements p308oi.p<O0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f13802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.C f13803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f13804c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M0(kotlin.jvm.internal.C c10, float f10, Continuation<? super M0> continuation) {
        super(2, continuation);
        this.f13803b = c10;
        this.f13804c = f10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        M0 m10 = new M0(this.f13803b, this.f13804c, continuation);
        m10.f13802a = obj;
        return m10;
    }

    @Override // p308oi.p
    public final Object invoke(O0 o10, Continuation<? super Unit> continuation) {
        return ((M0) create(o10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        this.f13803b.f62966a = ((O0) this.f13802a).c(this.f13804c);
        return Unit.f62964a;
    }
}
