package p233l0;

import Nj.G;
import U0.d;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$updateScrollState$1", f = "TextFieldCoreModifier.kt", l = {504, 510}, m = "invokeSuspend", v = 1)
public final class S0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P0 f63104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f63105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f63106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f63107e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S0(P0 p8, float f10, boolean z10, d dVar, Continuation<? super S0> continuation) {
        super(2, continuation);
        this.f63104b = p8;
        this.f63105c = f10;
        this.f63106d = z10;
        this.f63107e = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new S0(this.f63104b, this.f63105c, this.f63106d, this.f63107e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((S0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        if (r8.a(r7.f63107e, r7) == r0) goto L27;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f63103a
            l0.P0 r2 = r7.f63104b
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p020ai.r.b(r8)
            goto L62
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1a:
            p020ai.r.b(r8)
            goto L4f
        L1e:
            p020ai.r.b(r8)
            K.p1 r8 = r2.f63083Z
            float r1 = p233l0.M0.f63067a
            float r1 = r7.f63105c
            boolean r5 = java.lang.Float.isNaN(r1)
            if (r5 != 0) goto L46
            boolean r5 = java.lang.Float.isInfinite(r1)
            if (r5 == 0) goto L34
            goto L46
        L34:
            r5 = 0
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 <= 0) goto L40
            double r5 = (double) r1
            double r5 = java.lang.Math.ceil(r5)
        L3e:
            float r1 = (float) r5
            goto L46
        L40:
            double r5 = (double) r1
            double r5 = java.lang.Math.floor(r5)
            goto L3e
        L46:
            r7.f63103a = r4
            java.lang.Object r8 = D1.c.w(r8, r1, r7)
            if (r8 != r0) goto L4f
            goto L61
        L4f:
            boolean r8 = r7.f63106d
            if (r8 == 0) goto L62
            l0.l1 r8 = r2.f63078U
            Y.d r8 = r8.f63322g
            r7.f63103a = r3
            U0.d r1 = r7.f63107e
            java.lang.Object r7 = r8.a(r1, r7)
            if (r7 != r0) goto L62
        L61:
            return r0
        L62:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p233l0.S0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
