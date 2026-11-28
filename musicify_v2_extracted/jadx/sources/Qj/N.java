package Qj;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$mapLatest$1", f = "Merge.kt", l = {BR.isDarkBackground, BR.isDarkBackground}, m = "invokeSuspend")
public final class N extends p150gi.i implements p308oi.q<InterfaceC1833h<Object>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ InterfaceC1833h f16007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f16008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16009d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public N(p308oi.p<Object, ? super Continuation<Object>, ? extends Object> pVar, Continuation<? super N> continuation) {
        super(3, continuation);
        this.f16009d = (p150gi.i) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
    @Override // p308oi.q
    public final Object invoke(InterfaceC1833h<Object> interfaceC1833h, Object obj, Continuation<? super Unit> continuation) {
        N n10 = new N(this.f16009d, continuation);
        n10.f16007b = interfaceC1833h;
        n10.f16008c = obj;
        return n10.invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (r1.emit(r5, r4) == r0) goto L15;
     */
    /* JADX WARN: Type inference failed for: r3v1, types: [gi.i, oi.p] */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f16006a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r5)
            goto L3e
        L10:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L18:
            Qj.h r1 = r4.f16007b
            p020ai.r.b(r5)
            goto L32
        L1e:
            p020ai.r.b(r5)
            Qj.h r1 = r4.f16007b
            java.lang.Object r5 = r4.f16008c
            r4.f16007b = r1
            r4.f16006a = r3
            gi.i r3 = r4.f16009d
            java.lang.Object r5 = r3.invoke(r5, r4)
            if (r5 != r0) goto L32
            goto L3d
        L32:
            r3 = 0
            r4.f16007b = r3
            r4.f16006a = r2
            java.lang.Object r4 = r1.emit(r5, r4)
            if (r4 != r0) goto L3e
        L3d:
            return r0
        L3e:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Qj.N.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
