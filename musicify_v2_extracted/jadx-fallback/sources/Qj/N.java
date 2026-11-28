package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$mapLatest$1", f = "Merge.kt", l = {213, 213}, m = "invokeSuspend")
public final class N extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<java.lang.Object>, java.lang.Object, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Qj.InterfaceC1833h f16007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f16008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16009d;

    public N(p308oi.p<java.lang.Object, ? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r1, kotlin.coroutines.Continuation<? super Qj.N> r2) {
            r0 = this;
            gi.i r1 = (p150gi.i) r1
            r0.f16009d = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(Qj.InterfaceC1833h<java.lang.Object> r2, java.lang.Object r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r1 = this;
            Qj.h r2 = (Qj.InterfaceC1833h) r2
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            Qj.N r0 = new Qj.N
            gi.i r1 = r1.f16009d
            r0.<init>(r1, r4)
            r0.f16007b = r2
            r0.f16008c = r3
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r1 = r0.invokeSuspend(r1)
            return r1
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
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
    }
}
