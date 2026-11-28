package p446w0;

import I.C1231c;
import I.C1255o;
import Nj.G;
import O1.f;
import Q.j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.SelectableChipElevation$animateElevation$2$1", f = "Chip.kt", l = {2562, 2564}, m = "invokeSuspend")
public final class X3 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1231c<f, C1255o> f78760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f78761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f78762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f78763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<j> f78764f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X3(C1231c<f, C1255o> c1231c, float f10, boolean z10, j jVar, InterfaceC7000t0<j> interfaceC7000t0, Continuation<? super X3> continuation) {
        super(2, continuation);
        this.f78760b = c1231c;
        this.f78761c = f10;
        this.f78762d = z10;
        this.f78763e = jVar;
        this.f78764f = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new X3(this.f78760b, this.f78761c, this.f78762d, this.f78763e, this.f78764f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((X3) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (r8.e(r1, r7) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (p466x0.Z.a(r8, r6, r1, r2, r7) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f78759a
            Q.j r2 = r7.f78763e
            z0.t0<Q.j> r3 = r7.f78764f
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L1d
            if (r1 == r5) goto L19
            if (r1 != r4) goto L11
            goto L19
        L11:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L19:
            p020ai.r.b(r8)
            goto L55
        L1d:
            p020ai.r.b(r8)
            I.c<O1.f, I.o> r8 = r7.f78760b
            z0.C0 r1 = r8.f6719e
            java.lang.Object r1 = r1.getValue()
            O1.f r1 = (O1.f) r1
            float r1 = r1.f14397a
            float r6 = r7.f78761c
            boolean r1 = O1.f.e(r1, r6)
            if (r1 != 0) goto L58
            boolean r1 = r7.f78762d
            if (r1 != 0) goto L46
            O1.f r1 = new O1.f
            r1.<init>(r6)
            r7.f78759a = r5
            java.lang.Object r7 = r8.e(r1, r7)
            if (r7 != r0) goto L55
            goto L54
        L46:
            java.lang.Object r1 = r3.getValue()
            Q.j r1 = (Q.j) r1
            r7.f78759a = r4
            java.lang.Object r7 = p466x0.Z.a(r8, r6, r1, r2, r7)
            if (r7 != r0) goto L55
        L54:
            return r0
        L55:
            r3.setValue(r2)
        L58:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p446w0.X3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
