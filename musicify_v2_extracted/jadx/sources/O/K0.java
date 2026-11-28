package O;

import I.C1269v0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2", f = "ScrollExtensions.kt", l = {41}, m = "invokeSuspend", v = 1)
public final class K0 extends p150gi.i implements p308oi.p<O0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f13780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f13781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I.E f13782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.C f13783e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K0(float f10, I.E e10, kotlin.jvm.internal.C c10, Continuation continuation) {
        super(2, continuation);
        this.f13781c = f10;
        this.f13782d = e10;
        this.f13783e = c10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        K0 k10 = new K0(this.f13781c, this.f13782d, this.f13783e, continuation);
        k10.f13780b = obj;
        return k10;
    }

    @Override // p308oi.p
    public final Object invoke(O0 o10, Continuation<? super Unit> continuation) {
        return ((K0) create(o10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f13779a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            final O0 o10 = (O0) this.f13780b;
            final kotlin.jvm.internal.C c10 = this.f13783e;
            p308oi.p pVar = new p308oi.p() { // from class: O.J0
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    float fFloatValue = ((Float) obj2).floatValue();
                    ((Float) obj3).floatValue();
                    kotlin.jvm.internal.C c11 = c10;
                    float f10 = c11.f62966a;
                    c11.f62966a = o10.c(fFloatValue - f10) + f10;
                    return Unit.f62964a;
                }
            };
            this.f13779a = 1;
            if (C1269v0.c(0.0f, this.f13781c, this.f13782d, pVar, this, 4) == aVar) {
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
