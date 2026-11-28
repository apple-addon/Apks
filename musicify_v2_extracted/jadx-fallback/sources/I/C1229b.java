package I;

/* JADX INFO: renamed from: I.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.animation.core.Animatable$runAnimation$2", f = "Animatable.kt", l = {308}, m = "invokeSuspend", v = 1)
public final class C1229b extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super I.C1245j<java.lang.Object, I.AbstractC1262s>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I.C1253n f6704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.B f6705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I.C1231c<java.lang.Object, I.AbstractC1262s> f6707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ I.C1271w0 f6709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f6710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<I.C1231c<java.lang.Object, I.AbstractC1262s>, kotlin.Unit> f6711h;

    public C1229b(I.C1231c r1, java.lang.Object r2, I.C1271w0 r3, long r4, p308oi.l r6, kotlin.coroutines.Continuation r7) {
            r0 = this;
            r0.f6707d = r1
            r0.f6708e = r2
            r0.f6709f = r3
            r0.f6710g = r4
            r0.f6711h = r6
            r1 = 1
            r0.<init>(r1, r7)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r9) {
            r8 = this;
            I.b r0 = new I.b
            I.w0 r3 = r8.f6709f
            I.c<java.lang.Object, I.s> r1 = r8.f6707d
            java.lang.Object r2 = r8.f6708e
            long r4 = r8.f6710g
            oi.l<I.c<java.lang.Object, I.s>, kotlin.Unit> r6 = r8.f6711h
            r7 = r9
            r0.<init>(r1, r2, r3, r4, r6, r7)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super I.C1245j<java.lang.Object, I.AbstractC1262s>> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            I.b r0 = (I.C1229b) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            r17 = this;
            r5 = r17
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r5.f6706c
            r1 = 1
            I.c<java.lang.Object, I.s> r7 = r5.f6707d
            if (r0 == 0) goto L21
            if (r0 != r1) goto L19
            kotlin.jvm.internal.B r0 = r5.f6705b
            I.n r1 = r5.f6704a
            p020ai.r.b(r18)     // Catch: java.util.concurrent.CancellationException -> L16
            goto L84
        L16:
            r0 = move-exception
            goto L96
        L19:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L21:
            p020ai.r.b(r18)
            I.n<T, V extends I.s> r0 = r7.f6717c     // Catch: java.util.concurrent.CancellationException -> L16
            I.S0<T, V extends I.s> r2 = r7.f6715a     // Catch: java.util.concurrent.CancellationException -> L16
            oi.l r2 = r2.a()     // Catch: java.util.concurrent.CancellationException -> L16
            java.lang.Object r3 = r5.f6708e     // Catch: java.util.concurrent.CancellationException -> L16
            java.lang.Object r2 = r2.invoke(r3)     // Catch: java.util.concurrent.CancellationException -> L16
            I.s r2 = (I.AbstractC1262s) r2     // Catch: java.util.concurrent.CancellationException -> L16
            r0.f6804c = r2     // Catch: java.util.concurrent.CancellationException -> L16
            I.w0 r0 = r5.f6709f
            T r2 = r0.f6917c     // Catch: java.util.concurrent.CancellationException -> L16
            z0.C0 r3 = r7.f6719e     // Catch: java.util.concurrent.CancellationException -> L16
            r3.setValue(r2)     // Catch: java.util.concurrent.CancellationException -> L16
            java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch: java.util.concurrent.CancellationException -> L16
            z0.C0 r3 = r7.f6718d     // Catch: java.util.concurrent.CancellationException -> L16
            r3.setValue(r2)     // Catch: java.util.concurrent.CancellationException -> L16
            I.n<T, V extends I.s> r2 = r7.f6717c     // Catch: java.util.concurrent.CancellationException -> L16
            z0.C0 r3 = r2.f6803b     // Catch: java.util.concurrent.CancellationException -> L16
            java.lang.Object r10 = r3.getValue()     // Catch: java.util.concurrent.CancellationException -> L16
            V extends I.s r3 = r2.f6804c     // Catch: java.util.concurrent.CancellationException -> L16
            I.s r11 = Gj.r.e(r3)     // Catch: java.util.concurrent.CancellationException -> L16
            long r12 = r2.f6805d     // Catch: java.util.concurrent.CancellationException -> L16
            boolean r3 = r2.f6807f     // Catch: java.util.concurrent.CancellationException -> L16
            I.n r8 = new I.n     // Catch: java.util.concurrent.CancellationException -> L16
            I.S0<T, V extends I.s> r9 = r2.f6802a     // Catch: java.util.concurrent.CancellationException -> L16
            r14 = -9223372036854775808
            r16 = r3
            r8.<init>(r9, r10, r11, r12, r14, r16)     // Catch: java.util.concurrent.CancellationException -> L16
            kotlin.jvm.internal.B r9 = new kotlin.jvm.internal.B     // Catch: java.util.concurrent.CancellationException -> L16
            r9.<init>()     // Catch: java.util.concurrent.CancellationException -> L16
            long r2 = r5.f6710g     // Catch: java.util.concurrent.CancellationException -> L16
            oi.l<I.c<java.lang.Object, I.s>, kotlin.Unit> r4 = r5.f6711h     // Catch: java.util.concurrent.CancellationException -> L16
            I.a r10 = new I.a     // Catch: java.util.concurrent.CancellationException -> L16
            r10.<init>(r7, r8, r4, r9)     // Catch: java.util.concurrent.CancellationException -> L16
            r5.f6704a = r8     // Catch: java.util.concurrent.CancellationException -> L16
            r5.f6705b = r9     // Catch: java.util.concurrent.CancellationException -> L16
            r5.f6706c = r1     // Catch: java.util.concurrent.CancellationException -> L16
            r1 = r0
            r0 = r8
            r4 = r10
            java.lang.Object r1 = I.C1269v0.b(r0, r1, r2, r4, r5)     // Catch: java.util.concurrent.CancellationException -> L16
            r8 = r0
            if (r1 != r6) goto L82
            return r6
        L82:
            r1 = r8
            r0 = r9
        L84:
            boolean r0 = r0.f62965a     // Catch: java.util.concurrent.CancellationException -> L16
            if (r0 == 0) goto L8b
            I.i r0 = I.EnumC1243i.BoundReached     // Catch: java.util.concurrent.CancellationException -> L16
            goto L8d
        L8b:
            I.i r0 = I.EnumC1243i.Finished     // Catch: java.util.concurrent.CancellationException -> L16
        L8d:
            I.C1231c.b(r7)     // Catch: java.util.concurrent.CancellationException -> L16
            I.j r2 = new I.j     // Catch: java.util.concurrent.CancellationException -> L16
            r2.<init>(r1, r0)     // Catch: java.util.concurrent.CancellationException -> L16
            return r2
        L96:
            I.C1231c.b(r7)
            throw r0
    }
}
