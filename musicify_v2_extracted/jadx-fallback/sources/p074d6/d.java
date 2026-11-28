package p074d6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "coil.intercept.EngineInterceptor$execute$executeResult$1", f = "EngineInterceptor.kt", l = {131}, m = "invokeSuspend")
public final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super p074d6.a.C0659a>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p074d6.a f56610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p052c6.g> f56611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<X5.b> f56612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p178i6.g f56613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f56614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p178i6.k> f56615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ X5.c f56616h;

    public d(p074d6.a r1, kotlin.jvm.internal.F<p052c6.g> r2, kotlin.jvm.internal.F<X5.b> r3, p178i6.g r4, java.lang.Object r5, kotlin.jvm.internal.F<p178i6.k> r6, X5.c r7, kotlin.coroutines.Continuation<? super p074d6.d> r8) {
            r0 = this;
            r0.f56610b = r1
            r0.f56611c = r2
            r0.f56612d = r3
            r0.f56613e = r4
            r0.f56614f = r5
            r0.f56615g = r6
            r0.f56616h = r7
            r1 = 2
            r0.<init>(r1, r8)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
            r9 = this;
            d6.d r0 = new d6.d
            kotlin.jvm.internal.F<i6.k> r6 = r9.f56615g
            X5.c r7 = r9.f56616h
            d6.a r1 = r9.f56610b
            kotlin.jvm.internal.F<c6.g> r2 = r9.f56611c
            kotlin.jvm.internal.F<X5.b> r3 = r9.f56612d
            i6.g r4 = r9.f56613e
            java.lang.Object r5 = r9.f56614f
            r8 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super p074d6.a.C0659a> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            d6.d r0 = (p074d6.d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f56609a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r12)
            return r12
        Ld:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L15:
            p020ai.r.b(r12)
            kotlin.jvm.internal.F<c6.g> r12 = r11.f56611c
            T r12 = r12.f62969a
            r4 = r12
            c6.m r4 = (p052c6.m) r4
            kotlin.jvm.internal.F<X5.b> r12 = r11.f56612d
            T r12 = r12.f62969a
            r5 = r12
            X5.b r5 = (X5.b) r5
            kotlin.jvm.internal.F<i6.k> r12 = r11.f56615g
            T r12 = r12.f62969a
            r8 = r12
            i6.k r8 = (p178i6.k) r8
            r11.f56609a = r2
            i6.g r6 = r11.f56613e
            java.lang.Object r7 = r11.f56614f
            X5.c r9 = r11.f56616h
            d6.a r3 = r11.f56610b
            r10 = r11
            java.lang.Object r11 = p074d6.a.b(r3, r4, r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L3f
            return r0
        L3f:
            return r11
    }
}
