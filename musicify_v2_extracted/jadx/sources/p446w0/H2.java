package p446w0;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$1", f = "ModalBottomSheet.kt", l = {389}, m = "invokeSuspend")
public final class H2 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C6461n4 f78240b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H2(C6461n4 c6461n4, Continuation<? super H2> continuation) {
        super(2, continuation);
        this.f78240b = c6461n4;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new H2(this.f78240b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((H2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f78239a;
        if (i10 == 0) {
            r.b(obj);
            this.f78239a = 1;
            if (this.f78240b.b(this) == aVar) {
                return aVar;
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
