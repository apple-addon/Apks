package p024b0;

/* JADX INFO: renamed from: b0.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1", f = "CoreTextField.kt", l = {367}, m = "invokeSuspend", v = 1)
public final class C3049v0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p024b0.U0 f34699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f34700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E1.N f34701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p311p0.p0 f34702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ E1.C1058q f34703f;

    /* JADX INFO: renamed from: b0.v0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p024b0.U0 f34704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ E1.N f34705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p311p0.p0 f34706c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ E1.C1058q f34707d;

        public a(p024b0.U0 r1, E1.N r2, p311p0.p0 r3, E1.C1058q r4) {
                r0 = this;
                r0.<init>()
                r0.f34704a = r1
                r0.f34705b = r2
                r0.f34706c = r3
                r0.f34707d = r4
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r3, kotlin.coroutines.Continuation r4) {
                r2 = this;
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r3 = r3.booleanValue()
                b0.U0 r4 = r2.f34704a
                if (r3 == 0) goto L20
                boolean r3 = r4.b()
                if (r3 == 0) goto L20
                p0.p0 r3 = r2.f34706c
                E1.L r0 = r3.n()
                E1.B r3 = r3.f67659b
                E1.N r1 = r2.f34705b
                E1.q r2 = r2.f34707d
                p024b0.B0.g(r1, r4, r0, r2, r3)
                goto L23
            L20:
                p024b0.B0.e(r4)
            L23:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    public C3049v0(p024b0.U0 r1, p506z0.InterfaceC7000t0 r2, E1.N r3, p311p0.p0 r4, E1.C1058q r5, kotlin.coroutines.Continuation r6) {
            r0 = this;
            r0.f34699b = r1
            r0.f34700c = r2
            r0.f34701d = r3
            r0.f34702e = r4
            r0.f34703f = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            b0.v0 r0 = new b0.v0
            p0.p0 r4 = r7.f34702e
            b0.U0 r1 = r7.f34699b
            z0.t0 r2 = r7.f34700c
            E1.N r3 = r7.f34701d
            E1.q r5 = r7.f34703f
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
            b0.v0 r0 = (p024b0.C3049v0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f34698a
            b0.U0 r2 = r7.f34699b
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 != r3) goto L11
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> Lf
            goto L3c
        Lf:
            r7 = move-exception
            goto L42
        L11:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L19:
            p020ai.r.b(r8)
            z0.t0 r8 = r7.f34700c     // Catch: java.lang.Throwable -> Lf
            b0.u0 r1 = new b0.u0     // Catch: java.lang.Throwable -> Lf
            r4 = 0
            r1.<init>(r8, r4)     // Catch: java.lang.Throwable -> Lf
            Qj.m0 r8 = C4.f.l(r1)     // Catch: java.lang.Throwable -> Lf
            b0.v0$a r1 = new b0.v0$a     // Catch: java.lang.Throwable -> Lf
            E1.N r4 = r7.f34701d     // Catch: java.lang.Throwable -> Lf
            p0.p0 r5 = r7.f34702e     // Catch: java.lang.Throwable -> Lf
            E1.q r6 = r7.f34703f     // Catch: java.lang.Throwable -> Lf
            r1.<init>(r2, r4, r5, r6)     // Catch: java.lang.Throwable -> Lf
            r7.f34698a = r3     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r7 = r8.collect(r1, r7)     // Catch: java.lang.Throwable -> Lf
            if (r7 != r0) goto L3c
            return r0
        L3c:
            p024b0.B0.e(r2)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L42:
            p024b0.B0.e(r2)
            throw r7
    }
}
