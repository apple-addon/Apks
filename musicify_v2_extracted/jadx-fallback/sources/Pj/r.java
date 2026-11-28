package Pj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.channels.ProduceKt", f = "Produce.kt", l = {302}, m = "awaitClose")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Pj.t f15554a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p308oi.a f15555b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f15556c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15557d;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f15556c = r2
                int r2 = r1.f15557d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f15557d = r2
                r2 = 0
                java.lang.Object r1 = Pj.r.a(r2, r2, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.C1709l f15558a;

        public b(Nj.C1709l r1) {
                r0 = this;
                r0.<init>()
                r0.f15558a = r1
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Throwable r1) {
                r0 = this;
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                kotlin.Unit r1 = kotlin.Unit.f62964a
                Nj.l r0 = r0.f15558a
                r0.resumeWith(r1)
                return r1
        }
    }

    public static final java.lang.Object a(Pj.t<?> r4, p308oi.a<kotlin.Unit> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            boolean r0 = r6 instanceof Pj.r.a
            if (r0 == 0) goto L13
            r0 = r6
            Pj.r$a r0 = (Pj.r.a) r0
            int r1 = r0.f15557d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15557d = r1
            goto L18
        L13:
            Pj.r$a r0 = new Pj.r$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f15556c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15557d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            oi.a r5 = r0.f15555b
            p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L29
            goto L63
        L29:
            r4 = move-exception
            goto L69
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r6)
            ei.e r6 = r0.getContext()
            Nj.r0$a r2 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r6 = r6.get(r2)
            if (r6 != r4) goto L6d
            r0.f15554a = r4     // Catch: java.lang.Throwable -> L29
            r0.f15555b = r5     // Catch: java.lang.Throwable -> L29
            r0.f15557d = r3     // Catch: java.lang.Throwable -> L29
            Nj.l r6 = new Nj.l     // Catch: java.lang.Throwable -> L29
            kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)     // Catch: java.lang.Throwable -> L29
            r6.<init>(r3, r0)     // Catch: java.lang.Throwable -> L29
            r6.s()     // Catch: java.lang.Throwable -> L29
            Pj.r$b r0 = new Pj.r$b     // Catch: java.lang.Throwable -> L29
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L29
            r4.D(r0)     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r6.r()     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L63
            return r1
        L63:
            r5.invoke()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L69:
            r5.invoke()
            throw r4
        L6d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            r4.<init>(r5)
            throw r4
    }

    public static Pj.s b(Nj.G r3, int r4, p308oi.p r5, int r6) {
            ei.f r0 = p108ei.f.f57341a
            r6 = r6 & 2
            if (r6 == 0) goto L7
            r4 = 0
        L7:
            Pj.a r6 = Pj.a.SUSPEND
            Nj.I r1 = Nj.I.DEFAULT
            r2 = 4
            Pj.c r4 = Pj.k.a(r4, r2, r6)
            ei.e r3 = Nj.A.b(r3, r0)
            Pj.s r6 = new Pj.s
            r6.<init>(r3, r4)
            r6.B0(r1, r6, r5)
            return r6
    }
}
