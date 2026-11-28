package p446w0;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$4$1", f = "ModalBottomSheet.kt", l = {}, m = "invokeSuspend")
public final class F2 extends i implements q<G, Float, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ float f78160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l<Float, Unit> f78161b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public F2(l<? super Float, Unit> lVar, Continuation<? super F2> continuation) {
        super(3, continuation);
        this.f78161b = lVar;
    }

    @Override // p308oi.q
    public final Object invoke(G g10, Float f10, Continuation<? super Unit> continuation) {
        float fFloatValue = f10.floatValue();
        F2 f11 = new F2(this.f78161b, continuation);
        f11.f78160a = fFloatValue;
        return f11.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        this.f78161b.invoke(new Float(this.f78160a));
        return Unit.f62964a;
    }
}
