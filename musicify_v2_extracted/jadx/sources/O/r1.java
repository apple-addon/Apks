package O;

import Nj.InterfaceC1721r0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$launchAwaitingReset$1", f = "TapGestureDetector.kt", l = {498, 500}, m = "invokeSuspend", v = 1)
public final class r1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f14228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1721r0 f14229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f14230d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public r1(InterfaceC1721r0 interfaceC1721r0, p308oi.p<? super Nj.G, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super r1> continuation) {
        super(2, continuation);
        this.f14229c = interfaceC1721r0;
        this.f14230d = (p150gi.i) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        r1 r1Var = new r1(this.f14229c, this.f14230d, continuation);
        r1Var.f14228b = obj;
        return r1Var;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((r1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
    
        if (r4.f14230d.invoke(r1, r4) == r0) goto L15;
     */
    /* JADX WARN: Type inference failed for: r5v5, types: [gi.i, oi.p] */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f14227a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r5)
            goto L43
        L10:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L18:
            java.lang.Object r1 = r4.f14228b
            Nj.G r1 = (Nj.G) r1
            p020ai.r.b(r5)
            goto L35
        L20:
            p020ai.r.b(r5)
            java.lang.Object r5 = r4.f14228b
            r1 = r5
            Nj.G r1 = (Nj.G) r1
            r4.f14228b = r1
            r4.f14227a = r3
            Nj.r0 r5 = r4.f14229c
            java.lang.Object r5 = r5.L(r4)
            if (r5 != r0) goto L35
            goto L42
        L35:
            r5 = 0
            r4.f14228b = r5
            r4.f14227a = r2
            gi.i r5 = r4.f14230d
            java.lang.Object r4 = r5.invoke(r1, r4)
            if (r4 != r0) goto L43
        L42:
            return r0
        L43:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: O.r1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
