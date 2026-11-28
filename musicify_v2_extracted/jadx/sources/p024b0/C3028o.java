package p024b0;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: b0.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$2$1", f = "BasicSecureTextField.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C3028o extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f34618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3003f1 f34619b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3028o(boolean z10, C3003f1 c3003f1, Continuation<? super C3028o> continuation) {
        super(2, continuation);
        this.f34618a = z10;
        this.f34619b = c3003f1;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3028o(this.f34618a, this.f34619b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C3028o) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        if (!this.f34618a) {
            this.f34619b.f34504b.b(-1);
        }
        return Unit.f62964a;
    }
}
