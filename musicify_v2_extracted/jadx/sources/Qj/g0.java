package Qj;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1", f = "Zip.kt", l = {29, 29}, m = "invokeSuspend")
public final class g0 extends p150gi.i implements p308oi.q<InterfaceC1833h<Object>, Object[], Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ InterfaceC1833h f16113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f16114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16115d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g0(p308oi.q<Object, Object, ? super Continuation<Object>, ? extends Object> qVar, Continuation<? super g0> continuation) {
        super(3, continuation);
        this.f16115d = (p150gi.i) qVar;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.q] */
    @Override // p308oi.q
    public final Object invoke(InterfaceC1833h<Object> interfaceC1833h, Object[] objArr, Continuation<? super Unit> continuation) {
        g0 g0Var = new g0(this.f16115d, continuation);
        g0Var.f16113b = interfaceC1833h;
        g0Var.f16114c = objArr;
        return g0Var.invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
    
        if (r1.emit(r6, r5) == r0) goto L15;
     */
    /* JADX WARN: Type inference failed for: r3v1, types: [gi.i, oi.q] */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f16112a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r6)
            goto L43
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L18:
            Qj.h r1 = r5.f16113b
            p020ai.r.b(r6)
            goto L37
        L1e:
            p020ai.r.b(r6)
            Qj.h r1 = r5.f16113b
            java.lang.Object[] r6 = r5.f16114c
            r4 = 0
            r4 = r6[r4]
            r6 = r6[r3]
            r5.f16113b = r1
            r5.f16112a = r3
            gi.i r3 = r5.f16115d
            java.lang.Object r6 = r3.invoke(r4, r6, r5)
            if (r6 != r0) goto L37
            goto L42
        L37:
            r3 = 0
            r5.f16113b = r3
            r5.f16112a = r2
            java.lang.Object r5 = r1.emit(r6, r5)
            if (r5 != r0) goto L43
        L42:
            return r0
        L43:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Qj.g0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
