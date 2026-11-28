package Ta;

import Nj.J0;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$snapTo$2", f = "MetalShaderAnimationState.kt", l = {BR.highlightScale, BR.highlighted}, m = "invokeSuspend")
public final class N extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f21220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J0 f21221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ J0 f21222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f21223e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(ArrayList arrayList, J0 j10, J0 j11, p308oi.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f21220b = arrayList;
        this.f21221c = j10;
        this.f21222d = j11;
        this.f21223e = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new N(this.f21220b, this.f21221c, this.f21222d, this.f21223e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((N) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (r4.L(r6) == r2) goto L15;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            r1 = 2
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r6.f21219a
            Nj.J0 r4 = r6.f21222d
            if (r3 == 0) goto L1e
            if (r3 == r0) goto L1a
            if (r3 != r1) goto L12
            p020ai.r.b(r7)
            goto L47
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            p020ai.r.b(r7)
            goto L3e
        L1e:
            p020ai.r.b(r7)
            Nj.J0 r7 = r6.f21221c
            Nj.r0[] r3 = new Nj.InterfaceC1721r0[r1]
            r5 = 0
            r3[r5] = r7
            r3[r0] = r4
            java.util.List r3 = p042bi.o.t(r3)
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.ArrayList r5 = r6.f21220b
            r5.addAll(r3)
            r6.f21219a = r0
            java.lang.Object r7 = r7.L(r6)
            if (r7 != r2) goto L3e
            goto L46
        L3e:
            r6.f21219a = r1
            java.lang.Object r7 = r4.L(r6)
            if (r7 != r2) goto L47
        L46:
            return r2
        L47:
            oi.a<kotlin.Unit> r6 = r6.f21223e
            r6.invoke()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Ta.N.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
