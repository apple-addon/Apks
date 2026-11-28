package K2;

/* JADX INFO: renamed from: K2.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$incrementCollector$2$1", f = "DataStoreImpl.kt", l = {134, 135}, m = "invokeSuspend")
public final class C1591t extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K2.C1585m<java.lang.Object> f10103b;

    /* JADX INFO: renamed from: K2.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ K2.C1585m<T> f10104a;

        public a(K2.C1585m<T> r1) {
                r0 = this;
                r0.<init>()
                r0.f10104a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                kotlin.Unit r1 = (kotlin.Unit) r1
                K2.m<T> r0 = r0.f10104a
                K2.K r1 = r0.f10054h
                K2.k0 r1 = r1.a()
                boolean r1 = r1 instanceof K2.W
                if (r1 != 0) goto L1b
                r1 = 1
                java.lang.Object r0 = K2.C1585m.e(r0, r1, r2)
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                if (r0 != r1) goto L18
                return r0
            L18:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L1b:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public C1591t(K2.C1585m<java.lang.Object> r1, kotlin.coroutines.Continuation<? super K2.C1591t> r2) {
            r0 = this;
            r0.f10103b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            K2.t r1 = new K2.t
            K2.m<java.lang.Object> r0 = r0.f10103b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            K2.t r0 = (K2.C1591t) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f10102a
            K2.m<java.lang.Object> r2 = r5.f10103b
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p020ai.r.b(r6)
            goto L50
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            p020ai.r.b(r6)
            goto L35
        L1e:
            p020ai.r.b(r6)
            r5.f10102a = r4
            K2.m<T>$a r6 = r2.f10055i
            java.lang.Object r6 = r6.f500b
            Nj.s r6 = (Nj.C1722s) r6
            java.lang.Object r6 = r6.O(r5)
            if (r6 != r0) goto L30
            goto L32
        L30:
            kotlin.Unit r6 = kotlin.Unit.f62964a
        L32:
            if (r6 != r0) goto L35
            goto L4f
        L35:
            K2.Y r6 = r2.g()
            Qj.m0 r6 = r6.b()
            r1 = -1
            Qj.g r6 = com.apple.android.music.library3.Q0.g(r6, r1)
            K2.t$a r1 = new K2.t$a
            r1.<init>(r2)
            r5.f10102a = r3
            java.lang.Object r5 = r6.collect(r1, r5)
            if (r5 != r0) goto L50
        L4f:
            return r0
        L50:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
