package O;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: O.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$snapTo$2", f = "AnchoredDraggable.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C1756j extends p150gi.i implements p308oi.r<InterfaceC1739b, Y<Object>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ InterfaceC1739b f14046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Y f14047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f14048c;

    @Override // p308oi.r
    public final Object invoke(InterfaceC1739b interfaceC1739b, Y<Object> y10, Object obj, Continuation<? super Unit> continuation) {
        C1756j c1756j = new C1756j(4, continuation);
        c1756j.f14046a = interfaceC1739b;
        c1756j.f14047b = y10;
        c1756j.f14048c = obj;
        return c1756j.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        InterfaceC1739b interfaceC1739b = this.f14046a;
        float fC = this.f14047b.c(this.f14048c);
        if (!Float.isNaN(fC)) {
            interfaceC1739b.a(fC, 0.0f);
        }
        return Unit.f62964a;
    }
}
