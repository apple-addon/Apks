package p446w0;

import Nj.G;
import Nj.S;
import T0.A;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.DateInputKt$DateInputTextField$4$1", f = "DateInput.kt", l = {BR.isItemSelected}, m = "invokeSuspend")
public final class B0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f77972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f77973b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B0(A a10, Continuation<? super B0> continuation) {
        super(2, continuation);
        this.f77973b = a10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new B0(this.f77973b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((B0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f77972a;
        A a10 = this.f77973b;
        if (i10 == 0) {
            r.b(obj);
            if (a10 != null) {
                this.f77972a = 1;
                if (S.b(300L, this) == aVar) {
                    return aVar;
                }
            }
            return Unit.f62964a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(obj);
        A.a(a10);
        return Unit.f62964a;
    }
}
