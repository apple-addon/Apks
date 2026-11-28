package X5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "coil.RealImageLoader$execute$2", f = "RealImageLoader.kt", l = {136}, m = "invokeSuspend")
public final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super p178i6.h>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f25813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p178i6.g f25814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ X5.n f25815d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "coil.RealImageLoader$execute$2$job$1", f = "RealImageLoader.kt", l = {129}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super p178i6.h>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ X5.n f25817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p178i6.g f25818c;

        public a(X5.n r1, p178i6.g r2, kotlin.coroutines.Continuation<? super X5.j.a> r3) {
                r0 = this;
                r0.f25817b = r1
                r0.f25818c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                X5.j$a r2 = new X5.j$a
                X5.n r0 = r1.f25817b
                i6.g r1 = r1.f25818c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super p178i6.h> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                X5.j$a r0 = (X5.j.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f25816a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f25816a = r2
                X5.n r4 = r3.f25817b
                i6.g r1 = r3.f25818c
                java.lang.Object r3 = X5.n.c(r4, r1, r2, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                return r3
        }
    }

    public j(X5.n r1, p178i6.g r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f25814c = r2
            r0.f25815d = r1
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            X5.j r0 = new X5.j
            i6.g r1 = r2.f25814c
            X5.n r2 = r2.f25815d
            r0.<init>(r2, r1, r4)
            r0.f25813b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super p178i6.h> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            X5.j r0 = (X5.j) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f25812a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r8)
            return r8
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f25813b
            Nj.G r8 = (Nj.G) r8
            Xj.c r1 = Nj.Y.f13596a
            Oj.e r1 = Uj.q.f22955a
            Oj.e r1 = r1.z0()
            X5.j$a r3 = new X5.j$a
            X5.n r4 = r7.f25815d
            i6.g r5 = r7.f25814c
            r6 = 0
            r3.<init>(r4, r5, r6)
            r4 = 2
            Nj.O r8 = Nj.C1699g.a(r8, r1, r6, r3, r4)
            k6.a r1 = r5.f59592c
            boolean r3 = r1 instanceof p219k6.b
            if (r3 == 0) goto L46
            k6.b r1 = (p219k6.b) r1
            android.view.View r1 = r1.getView()
            i6.t r1 = p276n6.g.c(r1)
            r1.a(r8)
        L46:
            r7.f25812a = r2
            java.lang.Object r7 = r8.O(r7)
            if (r7 != r0) goto L4f
            return r0
        L4f:
            return r7
    }
}
