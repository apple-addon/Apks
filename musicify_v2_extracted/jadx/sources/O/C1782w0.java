package O;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: O.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$startReceivingMouseWheelEvents$1", f = "MouseWheelScrollable.kt", l = {135, 138}, m = "invokeSuspend", v = 1)
public final class C1782w0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f14302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1767o0 f14303c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1782w0(C1767o0 c1767o0, Continuation<? super C1782w0> continuation) {
        super(2, continuation);
        this.f14303c = c1767o0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1782w0 c1782w0 = new C1782w0(this.f14303c, continuation);
        c1782w0.f14302b = obj;
        return c1782w0;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C1782w0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:7:0x0013, B:18:0x0033, B:20:0x003d, B:24:0x004d, B:15:0x0028), top: B:32:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0049  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        if (O.C1767o0.a(r2, r3, r4, r5, r6, r7) == r0) goto L26;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x006b -> B:9:0x0017). Please report as a decompilation issue!!! */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f14301a
            O.o0 r2 = r12.f14303c
            r8 = 0
            r9 = 2
            r10 = 1
            if (r1 == 0) goto L2c
            if (r1 == r10) goto L24
            if (r1 != r9) goto L1c
            java.lang.Object r1 = r12.f14302b
            Nj.G r1 = (Nj.G) r1
            p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L19
            r7 = r12
        L17:
            r13 = r1
            goto L6e
        L19:
            r0 = move-exception
            r12 = r0
            goto L75
        L1c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L24:
            java.lang.Object r1 = r12.f14302b
            Nj.G r1 = (Nj.G) r1
            p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L19
            goto L4d
        L2c:
            p020ai.r.b(r13)
            java.lang.Object r13 = r12.f14302b
            Nj.G r13 = (Nj.G) r13
        L33:
            ei.e r1 = r13.getCoroutineContext()     // Catch: java.lang.Throwable -> L19
            boolean r1 = Nj.C1727u0.m(r1)     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L70
            Pj.c r1 = r2.f14149e     // Catch: java.lang.Throwable -> L19
            r12.f14302b = r13     // Catch: java.lang.Throwable -> L19
            r12.f14301a = r10     // Catch: java.lang.Throwable -> L19
            java.lang.Object r1 = r1.F(r12)     // Catch: java.lang.Throwable -> L19
            if (r1 != r0) goto L4a
            goto L6d
        L4a:
            r11 = r1
            r1 = r13
            r13 = r11
        L4d:
            r4 = r13
            O.o0$a r4 = (O.C1767o0.a) r4     // Catch: java.lang.Throwable -> L19
            O1.c r13 = r2.f14148d     // Catch: java.lang.Throwable -> L19
            float r3 = O.C1763m0.f14088a     // Catch: java.lang.Throwable -> L19
            float r5 = r13.A1(r3)     // Catch: java.lang.Throwable -> L19
            O1.c r13 = r2.f14148d     // Catch: java.lang.Throwable -> L19
            float r3 = O.C1763m0.f14089b     // Catch: java.lang.Throwable -> L19
            float r6 = r13.A1(r3)     // Catch: java.lang.Throwable -> L19
            O.m1 r3 = r2.f14145a     // Catch: java.lang.Throwable -> L19
            r12.f14302b = r1     // Catch: java.lang.Throwable -> L19
            r12.f14301a = r9     // Catch: java.lang.Throwable -> L19
            r7 = r12
            java.lang.Object r12 = O.C1767o0.a(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L19
            if (r12 != r0) goto L17
        L6d:
            return r0
        L6e:
            r12 = r7
            goto L33
        L70:
            r2.f14151g = r8
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L75:
            r2.f14151g = r8
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: O.C1782w0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
