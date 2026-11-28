package p446w0;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.SliderKt$SliderImpl$drag$1$1", f = "Slider.kt", l = {}, m = "invokeSuspend")
public final class I4 extends i implements q<G, Float, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M4 f78287a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I4(M4 m10, Continuation<? super I4> continuation) {
        super(3, continuation);
        this.f78287a = m10;
    }

    @Override // p308oi.q
    public final Object invoke(G g10, Float f10, Continuation<? super Unit> continuation) {
        f10.floatValue();
        return new I4(this.f78287a, continuation).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws NoSuchMethodException, ClassNotFoundException {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        this.f78287a.f78397o.invoke();
        return Unit.f62964a;
    }
}
