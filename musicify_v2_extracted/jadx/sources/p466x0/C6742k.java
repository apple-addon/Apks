package p466x0;

import I.C1269v0;
import I.InterfaceC1249l;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p308oi.r;
import p446w0.C6461n4;

/* JADX INFO: renamed from: x0.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.internal.AnchoredDraggableKt$animateTo$2", f = "AnchoredDraggable.kt", l = {682}, m = "invokeSuspend")
public final class C6742k extends i implements r<InterfaceC6738i, V<Object>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ InterfaceC6738i f82623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ V f82624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f82625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C6752v<Object> f82626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f82627f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6742k(C6752v<Object> c6752v, float f10, Continuation<? super C6742k> continuation) {
        super(4, continuation);
        this.f82626e = c6752v;
        this.f82627f = f10;
    }

    @Override // p308oi.r
    public final Object invoke(InterfaceC6738i interfaceC6738i, V<Object> v9, Object obj, Continuation<? super Unit> continuation) {
        C6742k c6742k = new C6742k(this.f82626e, this.f82627f, continuation);
        c6742k.f82623b = interfaceC6738i;
        c6742k.f82624c = v9;
        c6742k.f82625d = obj;
        return c6742k.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f82622a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            final InterfaceC6738i interfaceC6738i = this.f82623b;
            float fC = this.f82624c.c(this.f82625d);
            if (!Float.isNaN(fC)) {
                final C c10 = new C();
                C6752v<Object> c6752v = this.f82626e;
                float fA = Float.isNaN(c6752v.f82718j.a()) ? 0.0f : c6752v.f82718j.a();
                c10.f62966a = fA;
                InterfaceC1249l<Float> interfaceC1249l = ((C6461n4) c6752v.f82711c.f6557b).f79431c;
                p pVar = new p() { // from class: x0.j
                    @Override // p308oi.p
                    public final Object invoke(Object obj2, Object obj3) {
                        float fFloatValue = ((Float) obj2).floatValue();
                        interfaceC6738i.a(fFloatValue, ((Float) obj3).floatValue());
                        c10.f62966a = fFloatValue;
                        return Unit.f62964a;
                    }
                };
                this.f82623b = null;
                this.f82624c = null;
                this.f82622a = 1;
                if (C1269v0.a(fA, fC, this.f82627f, interfaceC1249l, pVar, this) == aVar) {
                    return aVar;
                }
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
