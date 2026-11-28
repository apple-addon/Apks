package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.SnackbarHostKt$animatedScale$1$1", f = "SnackbarHost.kt", l = {419}, m = "invokeSuspend")
public final class V4 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f78702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f78703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I.E f78704d;

    public V4(I.C1231c r1, boolean r2, I.E r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f78702b = r1
            r0.f78703c = r2
            r0.f78704d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            w0.V4 r3 = new w0.V4
            I.E r0 = r2.f78704d
            I.c<java.lang.Float, I.o> r1 = r2.f78702b
            boolean r2 = r2.f78703c
            r3.<init>(r1, r2, r0, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            w0.V4 r0 = (p446w0.V4) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f78701a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r10)
            goto L38
        Ld:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L15:
            p020ai.r.b(r10)
            boolean r10 = r9.f78703c
            if (r10 == 0) goto L1f
            r10 = 1065353216(0x3f800000, float:1.0)
            goto L22
        L1f:
            r10 = 1061997773(0x3f4ccccd, float:0.8)
        L22:
            java.lang.Float r4 = new java.lang.Float
            r4.<init>(r10)
            r9.f78701a = r2
            r6 = 0
            r8 = 12
            I.c<java.lang.Float, I.o> r3 = r9.f78702b
            I.E r5 = r9.f78704d
            r7 = r9
            java.lang.Object r9 = I.C1231c.c(r3, r4, r5, r6, r7, r8)
            if (r9 != r0) goto L38
            return r0
        L38:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
