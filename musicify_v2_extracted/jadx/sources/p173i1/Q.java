package p173i1;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$job$1", f = "SuspendingPointerInputFilter.kt", l = {882, 883}, m = "invokeSuspend", v = 1)
public final class Q extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f59451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T.a<Object> f59452c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(long j10, T.a<Object> aVar, Continuation<? super Q> continuation) {
        super(2, continuation);
        this.f59451b = j10;
        this.f59452c = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Q(this.f59451b, this.f59452c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((Q) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (Nj.S.b(8, r10) == r0) goto L15;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f59450a
            r2 = 8
            long r4 = r10.f59451b
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L20
            if (r1 == r7) goto L1c
            if (r1 != r6) goto L14
            p020ai.r.b(r11)
            goto L37
        L14:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1c:
            p020ai.r.b(r11)
            goto L2e
        L20:
            p020ai.r.b(r11)
            long r8 = r4 - r2
            r10.f59450a = r7
            java.lang.Object r11 = Nj.S.b(r8, r10)
            if (r11 != r0) goto L2e
            goto L36
        L2e:
            r10.f59450a = r6
            java.lang.Object r11 = Nj.S.b(r2, r10)
            if (r11 != r0) goto L37
        L36:
            return r0
        L37:
            i1.T$a<java.lang.Object> r10 = r10.f59452c
            Nj.l r10 = r10.f59469c
            if (r10 == 0) goto L49
            i1.q r11 = new i1.q
            r11.<init>(r4)
            ai.q$a r11 = p020ai.r.a(r11)
            r10.resumeWith(r11)
        L49:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p173i1.Q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
