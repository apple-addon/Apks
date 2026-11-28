package p233l0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p251m0.q;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$textContextMenuToolbarHandlerNode$2", f = "TextFieldCoreModifier.kt", l = {}, m = "invokeSuspend", v = 1)
public final class R0 extends i implements l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P0 f63102a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R0(P0 p8, Continuation<? super R0> continuation) {
        super(1, continuation);
        this.f63102a = p8;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new R0(this.f63102a, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((R0) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        q qVar = this.f63102a.f63080W;
        qVar.f64759u.setValue(Boolean.FALSE);
        return Unit.f62964a;
    }
}
