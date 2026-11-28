package p482xh;

import Nj.G;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: xh.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableExtensionsKt$updateAnchorsAnimated$1", f = "AnchoredDraggableExtensions.kt", l = {48}, m = "invokeSuspend")
public final class C6859d extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C6870o<Object> f84001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f84002c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6859d(C6870o<Object> c6870o, Object obj, Continuation<? super C6859d> continuation) {
        super(2, continuation);
        this.f84001b = c6870o;
        this.f84002c = obj;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6859d(this.f84001b, this.f84002c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C6859d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f84000a;
        if (i10 == 0) {
            r.b(obj);
            this.f84000a = 1;
            Object obj2 = this.f84002c;
            C6870o<Object> c6870o = this.f84001b;
            if (C4609h0.c(c6870o, obj2, c6870o.f84076k.a(), this) == aVar) {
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
