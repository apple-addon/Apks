package K2;

import Qj.InterfaceC1833h;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Zj.c f10022a = Zj.d.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E1.S f10023b = new E1.S();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Qj.m0 f10024c = new Qj.m0(new a(2, null));

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.datastore.core.SingleProcessCoordinator$updateNotifications$1", f = "SingleProcessCoordinator.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<InterfaceC1833h<? super Unit>, Continuation<? super Unit>, Object> {
        public a() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super Unit> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            return Unit.f62964a;
        }
    }

    public j0(String str) {
    }

    @Override // K2.Y
    public final Integer a() {
        return new Integer(((AtomicInteger) this.f10023b.f3096a).incrementAndGet());
    }

    @Override // K2.Y
    public final Qj.m0 b() {
        return this.f10024c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005f, code lost:
    
        if (r8 == r1) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [K2.j0] */
    /* JADX WARN: Type inference failed for: r6v1, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // K2.Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(p308oi.l r7, p150gi.c r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof K2.h0
            if (r0 == 0) goto L13
            r0 = r8
            K2.h0 r0 = (K2.h0) r0
            int r1 = r0.f10012e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10012e = r1
            goto L18
        L13:
            K2.h0 r0 = new K2.h0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f10010c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f10012e
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L43
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r6 = r0.f10008a
            Zj.a r6 = (Zj.a) r6
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L2f
            goto L62
        L2f:
            r7 = move-exception
            goto L66
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            Zj.c r6 = r0.f10009b
            java.lang.Object r7 = r0.f10008a
            oi.l r7 = (p308oi.l) r7
            p020ai.r.b(r8)
            goto L55
        L43:
            p020ai.r.b(r8)
            r0.f10008a = r7
            Zj.c r6 = r6.f10022a
            r0.f10009b = r6
            r0.f10012e = r4
            java.lang.Object r8 = r6.a(r0)
            if (r8 != r1) goto L55
            goto L61
        L55:
            r0.f10008a = r6     // Catch: java.lang.Throwable -> L2f
            r0.f10009b = r5     // Catch: java.lang.Throwable -> L2f
            r0.f10012e = r3     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = r7.invoke(r0)     // Catch: java.lang.Throwable -> L2f
            if (r8 != r1) goto L62
        L61:
            return r1
        L62:
            r6.b(r5)
            return r8
        L66:
            r6.b(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.j0.c(oi.l, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // K2.Y
    public final Object d(p308oi.p pVar, p150gi.c cVar) throws Throwable {
        i0 i0Var;
        Zj.c cVar2;
        boolean z10;
        Throwable th2;
        if (cVar instanceof i0) {
            i0Var = (i0) cVar;
            int i10 = i0Var.f10017e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                i0Var.f10017e = i10 - Integer.MIN_VALUE;
            } else {
                i0Var = new i0(this, cVar);
            }
        } else {
            i0Var = new i0(this, cVar);
        }
        Object obj = i0Var.f10015c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = i0Var.f10017e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = i0Var.f10014b;
            cVar2 = i0Var.f10013a;
            try {
                p020ai.r.b(obj);
                if (z10) {
                    cVar2.b(null);
                }
                return obj;
            } catch (Throwable th3) {
                th2 = th3;
                if (z10) {
                    cVar2.b(null);
                }
                throw th2;
            }
        }
        p020ai.r.b(obj);
        Zj.c cVar3 = this.f10022a;
        boolean zF = cVar3.f();
        try {
            Boolean boolValueOf = Boolean.valueOf(zF);
            i0Var.f10013a = cVar3;
            i0Var.f10014b = zF;
            i0Var.f10017e = 1;
            Object objInvoke = pVar.invoke(boolValueOf, i0Var);
            if (objInvoke == aVar) {
                return aVar;
            }
            cVar2 = cVar3;
            z10 = zF;
            obj = objInvoke;
            if (z10) {
                cVar2.b(null);
            }
            return obj;
        } catch (Throwable th4) {
            cVar2 = cVar3;
            z10 = zF;
            th2 = th4;
            if (z10) {
                cVar2.b(null);
            }
            throw th2;
        }
    }

    @Override // K2.Y
    public final Integer getVersion() {
        return new Integer(((AtomicInteger) this.f10023b.f3096a).get());
    }
}
