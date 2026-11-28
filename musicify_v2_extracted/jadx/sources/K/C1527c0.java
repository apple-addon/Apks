package K;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: K.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1527c0 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z f9634a;

    /* JADX INFO: renamed from: K.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.CombinedClickableNode$createPointerInputNodeIfNeeded$1$3", f = "Clickable.kt", l = {1047}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.q<O.E0, U0.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ O.E0 f9636b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ long f9637c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Z f9638d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Z z10, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f9638d = z10;
        }

        @Override // p308oi.q
        public final Object invoke(O.E0 e10, U0.c cVar, Continuation<? super Unit> continuation) {
            long j10 = cVar.f21743a;
            a aVar = new a(this.f9638d, continuation);
            aVar.f9636b = e10;
            aVar.f9637c = j10;
            return aVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object objE;
            Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f9635a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                O.E0 e10 = this.f9636b;
                long j10 = this.f9637c;
                Z z10 = this.f9638d;
                if (z10.f9588X) {
                    this.f9635a = 1;
                    Q.k kVar = z10.f9583Q;
                    if (kVar == null || (objE = Nj.H.e(new C1532f(e10, j10, kVar, z10, null), this)) != obj2) {
                        objE = Unit.f62964a;
                    }
                    if (objE == obj2) {
                        return obj2;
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

    public C1527c0(Z z10) {
        this.f9634a = z10;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(p173i1.E e10, Continuation<? super Unit> continuation) {
        Z z10 = this.f9634a;
        D0.b bVar = (!z10.f9588X || z10.f9566o0 == null) ? null : new D0.b(z10, 1);
        a aVar = new a(z10, null);
        C1525b0 c1525b0 = new C1525b0(z10, 0);
        O.n1.a aVar2 = O.n1.f14114a;
        Object objE = Nj.H.e(new O.q1(e10, aVar, bVar, null, c1525b0, null), continuation);
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        if (objE != aVar3) {
            objE = Unit.f62964a;
        }
        return objE == aVar3 ? objE : Unit.f62964a;
    }
}
