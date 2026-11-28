package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.internal.BasicTooltipKt$keyboardBehavior$1$1", f = "BasicTooltip.kt", l = {301}, m = "invokeSuspend")
public final class I extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T0.G f82535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p446w0.i6 f82536c;

    public I(T0.G r1, p446w0.i6 r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f82535b = r1
            r0.f82536c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            x0.I r2 = new x0.I
            T0.G r0 = r1.f82535b
            w0.i6 r1 = r1.f82536c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            x0.I r0 = (p466x0.I) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f82534a
            T0.G r2 = r5.f82535b
            r3 = 1
            w0.i6 r4 = r5.f82536c
            if (r1 == 0) goto L19
            if (r1 != r3) goto L11
            p020ai.r.b(r6)
            goto L2d
        L11:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L19:
            p020ai.r.b(r6)
            boolean r6 = r2.a()
            if (r6 == 0) goto L2d
            K.O0 r6 = K.O0.PreventUserInput
            r5.f82534a = r3
            java.lang.Object r5 = r4.c(r6, r5)
            if (r5 != r0) goto L2d
            return r0
        L2d:
            boolean r5 = r4.b()
            if (r5 == 0) goto L3c
            boolean r5 = r2.a()
            if (r5 != 0) goto L3c
            r4.a()
        L3c:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
