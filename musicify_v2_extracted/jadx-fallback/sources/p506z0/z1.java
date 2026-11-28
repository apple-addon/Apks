package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1", f = "SnapshotFlow.kt", l = {68, 69}, m = "invokeSuspend", v = 1)
public final class z1 extends p150gi.i implements p308oi.p<p506z0.M0<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f86223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f86224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p108ei.e f86225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g<java.lang.Object> f86226d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.M0<java.lang.Object> f86227a;

        public a(p506z0.M0<java.lang.Object> r1) {
                r0 = this;
                r0.<init>()
                r0.f86227a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(T r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                z0.M0<java.lang.Object> r0 = r0.f86227a
                r0.setValue(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1$2", f = "SnapshotFlow.kt", l = {69}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f86228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1832g<java.lang.Object> f86229b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.M0<java.lang.Object> f86230c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p506z0.M0<java.lang.Object> f86231a;

            public a(p506z0.M0<java.lang.Object> r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f86231a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(T r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    z0.M0<java.lang.Object> r0 = r0.f86231a
                    r0.setValue(r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public b(Qj.InterfaceC1832g<java.lang.Object> r1, p506z0.M0<java.lang.Object> r2, kotlin.coroutines.Continuation<? super z0.z1.b> r3) {
                r0 = this;
                r0.f86229b = r1
                r0.f86230c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                z0.z1$b r2 = new z0.z1$b
                Qj.g<java.lang.Object> r0 = r1.f86229b
                z0.M0<java.lang.Object> r1 = r1.f86230c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                z0.z1$b r0 = (z0.z1.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f86228a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2a
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                z0.z1$b$a r4 = new z0.z1$b$a
                z0.M0<java.lang.Object> r1 = r3.f86230c
                r4.<init>(r1)
                r3.f86228a = r2
                Qj.g<java.lang.Object> r1 = r3.f86229b
                java.lang.Object r3 = r1.collect(r4, r3)
                if (r3 != r0) goto L2a
                return r0
            L2a:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public z1(p108ei.e r1, Qj.InterfaceC1832g<java.lang.Object> r2, kotlin.coroutines.Continuation<? super p506z0.z1> r3) {
            r0 = this;
            r0.f86225c = r1
            r0.f86226d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            z0.z1 r0 = new z0.z1
            ei.e r1 = r2.f86225c
            Qj.g<java.lang.Object> r2 = r2.f86226d
            r0.<init>(r1, r2, r4)
            r0.f86224b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p506z0.M0<java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            z0.M0 r1 = (p506z0.M0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            z0.z1 r0 = (p506z0.z1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f86223a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L15
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            goto L49
        L19:
            p020ai.r.b(r7)
            java.lang.Object r7 = r6.f86224b
            z0.M0 r7 = (p506z0.M0) r7
            ei.f r1 = p108ei.f.f57341a
            ei.e r4 = r6.f86225c
            boolean r1 = kotlin.jvm.internal.l.c(r4, r1)
            Qj.g<java.lang.Object> r5 = r6.f86226d
            if (r1 == 0) goto L3a
            z0.z1$a r1 = new z0.z1$a
            r1.<init>(r7)
            r6.f86223a = r3
            java.lang.Object r6 = r5.collect(r1, r6)
            if (r6 != r0) goto L49
            goto L48
        L3a:
            z0.z1$b r1 = new z0.z1$b
            r3 = 0
            r1.<init>(r5, r7, r3)
            r6.f86223a = r2
            java.lang.Object r6 = Nj.C1699g.f(r4, r1, r6)
            if (r6 != r0) goto L49
        L48:
            return r0
        L49:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
