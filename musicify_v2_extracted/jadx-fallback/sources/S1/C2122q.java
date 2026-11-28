package S1;

/* JADX INFO: renamed from: S1.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1", f = "AndroidPopup.android.kt", l = {376}, m = "invokeSuspend", v = 1)
public final class C2122q extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f19073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S1.L f19074c;

    /* JADX INFO: renamed from: S1.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Long, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final S1.C2122q.a f19075a = null;

        static {
                S1.q$a r0 = new S1.q$a
                r1 = 1
                r0.<init>(r1)
                S1.C2122q.a.f19075a = r0
                return
        }

        @Override // p308oi.l
        public final /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Long r1) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                r1.longValue()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public C2122q(S1.L r1, kotlin.coroutines.Continuation<? super S1.C2122q> r2) {
            r0 = this;
            r0.f19074c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            S1.q r0 = new S1.q
            S1.L r1 = r1.f19074c
            r0.<init>(r1, r3)
            r0.f19073b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            S1.q r0 = (S1.C2122q) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f19072a
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r8.f19073b
            Nj.G r1 = (Nj.G) r1
            p020ai.r.b(r9)
            goto L55
        L11:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L19:
            p020ai.r.b(r9)
            java.lang.Object r9 = r8.f19073b
            Nj.G r9 = (Nj.G) r9
            r1 = r9
        L21:
            boolean r9 = Nj.H.g(r1)
            if (r9 == 0) goto L76
            r8.f19073b = r1
            r8.f19072a = r2
            ei.e r9 = r8.getContext()
            p1.D0$a r3 = p1.D0.a.f67785a
            ei.e$a r9 = r9.get(r3)
            p1.D0 r9 = (p312p1.D0) r9
            S1.q$a r3 = S1.C2122q.a.f19075a
            if (r9 != 0) goto L48
            ei.e r9 = r8.getContext()
            z0.k0 r9 = p506z0.C6987m0.a(r9)
            java.lang.Object r9 = r9.o(r3, r8)
            goto L52
        L48:
            p1.E0 r4 = new p1.E0
            r5 = 0
            r4.<init>(r3, r5)
            java.lang.Object r9 = r9.d0()
        L52:
            if (r9 != r0) goto L55
            return r0
        L55:
            S1.L r9 = r8.f19074c
            boolean r3 = r9.isAttachedToWindow()
            if (r3 != 0) goto L5e
            goto L21
        L5e:
            int[] r3 = r9.f19012h0
            r4 = 0
            r5 = r3[r4]
            r6 = r3[r2]
            android.view.View r7 = r9.f19015y
            r7.getLocationOnScreen(r3)
            r4 = r3[r4]
            if (r5 != r4) goto L72
            r3 = r3[r2]
            if (r6 == r3) goto L21
        L72:
            r9.m()
            goto L21
        L76:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
