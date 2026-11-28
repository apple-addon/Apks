package p446w0;

import K.O0;
import Nj.G;
import U.L;
import U.M;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: w0.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollUpAction$1$1", f = "DateRangePicker.kt", l = {1092}, m = "invokeSuspend")
public final class C6465o1 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f79547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L f79548b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6465o1(L l, Continuation<? super C6465o1> continuation) {
        super(2, continuation);
        this.f79548b = l;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6465o1(this.f79548b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C6465o1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f79547a;
        if (i10 == 0) {
            r.b(obj);
            L l = this.f79548b;
            int iH = l.h() - 1;
            this.f79547a = 1;
            Object objA = l.a(O0.Default, new M(l, iH, 0, null), this);
            if (objA != aVar) {
                objA = Unit.f62964a;
            }
            if (objA == aVar) {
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
