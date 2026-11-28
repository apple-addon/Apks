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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.ButtonElevation$animateElevation$2$1", f = "Button.kt", l = {998, 1007}, m = "invokeSuspend")
public final class E extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1231c<f, C1255o> f78081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f78082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f78083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ F f78084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f78085f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(C1231c<f, C1255o> c1231c, float f10, boolean z10, F f11, j jVar, Continuation<? super E> continuation) {
        super(2, continuation);
        this.f78081b = c1231c;
        this.f78082c = f10;
        this.f78083d = z10;
        this.f78084e = f11;
        this.f78085f = jVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new E(this.f78081b, this.f78082c, this.f78083d, this.f78084e, this.f78085f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((E) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        if (r8.e(r1, r7) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0083, code lost:
    
        if (p466x0.Z.a(r8, r4, r1, r7.f78085f, r7) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0085, code lost:
    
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
            int r1 = r7.f78080a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L15
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            goto L86
        L19:
            p020ai.r.b(r8)
            I.c<O1.f, I.o> r8 = r7.f78081b
            z0.C0 r1 = r8.f6719e
            java.lang.Object r1 = r1.getValue()
            O1.f r1 = (O1.f) r1
            float r1 = r1.f14397a
            float r4 = r7.f78082c
            boolean r1 = O1.f.e(r1, r4)
            if (r1 != 0) goto L86
            boolean r1 = r7.f78083d
            if (r1 != 0) goto L42
            O1.f r1 = new O1.f
            r1.<init>(r4)
            r7.f78080a = r3
            java.lang.Object r7 = r8.e(r1, r7)
            if (r7 != r0) goto L86
            goto L85
        L42:
            z0.C0 r1 = r8.f6719e
            java.lang.Object r1 = r1.getValue()
            O1.f r1 = (O1.f) r1
            float r1 = r1.f14397a
            w0.F r3 = r7.f78084e
            float r5 = r3.f78130b
            boolean r5 = O1.f.e(r1, r5)
            if (r5 == 0) goto L5e
            Q.m$b r1 = new Q.m$b
            r5 = 0
            r1.<init>(r5)
            goto L7b
        L5e:
            float r5 = r3.f78132d
            boolean r5 = O1.f.e(r1, r5)
            if (r5 == 0) goto L6c
            Q.g r1 = new Q.g
            r1.<init>()
            goto L7b
        L6c:
            float r3 = r3.f78131c
            boolean r1 = O1.f.e(r1, r3)
            if (r1 == 0) goto L7a
            Q.d r1 = new Q.d
            r1.<init>()
            goto L7b
        L7a:
            r1 = 0
        L7b:
            r7.f78080a = r2
            Q.j r2 = r7.f78085f
            java.lang.Object r7 = p466x0.Z.a(r8, r4, r1, r2, r7)
            if (r7 != r0) goto L86
        L85:
            return r0
        L86:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p446w0.E.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
