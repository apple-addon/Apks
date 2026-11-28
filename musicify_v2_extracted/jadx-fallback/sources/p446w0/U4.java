package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.SnackbarHostKt$animatedOpacity$2$1", f = "SnackbarHost.kt", l = {409}, m = "invokeSuspend")
public final class U4 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f78641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f78642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I.E f78643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f78644e;

    public U4(I.C1231c r1, boolean r2, I.E r3, p308oi.a r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f78641b = r1
            r0.f78642c = r2
            r0.f78643d = r3
            r0.f78644e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            w0.U4 r0 = new w0.U4
            I.c<java.lang.Float, I.o> r1 = r6.f78641b
            boolean r2 = r6.f78642c
            I.E r3 = r6.f78643d
            oi.a<kotlin.Unit> r4 = r6.f78644e
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            w0.U4 r0 = (p446w0.U4) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f78640a
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            p020ai.r.b(r10)
            r7 = r9
            goto L37
        Le:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L16:
            p020ai.r.b(r10)
            boolean r10 = r9.f78642c
            if (r10 == 0) goto L20
            r10 = 1065353216(0x3f800000, float:1.0)
            goto L21
        L20:
            r10 = 0
        L21:
            java.lang.Float r4 = new java.lang.Float
            r4.<init>(r10)
            r9.f78640a = r2
            r6 = 0
            r8 = 12
            I.c<java.lang.Float, I.o> r3 = r9.f78641b
            I.E r5 = r9.f78643d
            r7 = r9
            java.lang.Object r9 = I.C1231c.c(r3, r4, r5, r6, r7, r8)
            if (r9 != r0) goto L37
            return r0
        L37:
            oi.a<kotlin.Unit> r9 = r7.f78644e
            r9.invoke()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
