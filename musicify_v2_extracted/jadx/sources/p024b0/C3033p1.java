package p024b0;

import Nj.G;
import Nj.H;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p233l0.C;
import p233l0.D;
import p308oi.p;

/* JADX INFO: renamed from: b0.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.TextFieldCursorKt$cursor$1$1$1", f = "TextFieldCursor.kt", l = {60}, m = "invokeSuspend", v = 1)
public final class C3033p1 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D f34634b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3033p1(D d10, Continuation<? super C3033p1> continuation) {
        super(2, continuation);
        this.f34634b = d10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3033p1(this.f34634b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C3033p1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Object obj2 = a.COROUTINE_SUSPENDED;
        int i10 = this.f34633a;
        if (i10 == 0) {
            r.b(obj);
            this.f34633a = 1;
            D d10 = this.f34634b;
            d10.getClass();
            Object objE = H.e(new C(d10, null), this);
            if (objE != obj2) {
                objE = Unit.f62964a;
            }
            if (objE == obj2) {
                return obj2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
