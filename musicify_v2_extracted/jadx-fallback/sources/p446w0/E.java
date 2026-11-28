package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.ButtonElevation$animateElevation$2$1", f = "Button.kt", l = {998, 1007}, m = "invokeSuspend")
public final class E extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C1231c<O1.f, I.C1255o> f78081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f78082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f78083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p446w0.F f78084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q.j f78085f;

    public E(I.C1231c<O1.f, I.C1255o> r1, float r2, boolean r3, p446w0.F r4, Q.j r5, kotlin.coroutines.Continuation<? super p446w0.E> r6) {
            r0 = this;
            r0.f78081b = r1
            r0.f78082c = r2
            r0.f78083d = r3
            r0.f78084e = r4
            r0.f78085f = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            w0.E r0 = new w0.E
            w0.F r4 = r7.f78084e
            Q.j r5 = r7.f78085f
            I.c<O1.f, I.o> r1 = r7.f78081b
            float r2 = r7.f78082c
            boolean r3 = r7.f78083d
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            w0.E r0 = (p446w0.E) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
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
    }
}
