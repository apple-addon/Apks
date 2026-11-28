package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1", f = "Zip.kt", l = {29, 29}, m = "invokeSuspend")
public final class g0 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<java.lang.Object>, java.lang.Object[], kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Qj.InterfaceC1833h f16113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object[] f16114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16115d;

    public g0(p308oi.q<java.lang.Object, java.lang.Object, ? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r1, kotlin.coroutines.Continuation<? super Qj.g0> r2) {
            r0 = this;
            gi.i r1 = (p150gi.i) r1
            r0.f16115d = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(Qj.InterfaceC1833h<java.lang.Object> r2, java.lang.Object[] r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r1 = this;
            Qj.h r2 = (Qj.InterfaceC1833h) r2
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            Qj.g0 r0 = new Qj.g0
            gi.i r1 = r1.f16115d
            r0.<init>(r1, r4)
            r0.f16113b = r2
            r0.f16114c = r3
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r1 = r0.invokeSuspend(r1)
            return r1
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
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
    }
}
