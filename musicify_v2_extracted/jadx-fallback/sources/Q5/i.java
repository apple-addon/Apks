package Q5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<R5.f> f15682a;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements Qj.InterfaceC1832g<Q5.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1832g[] f15683a;

        /* JADX INFO: renamed from: Q5.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0168a implements p308oi.a<Q5.b[]> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1832g[] f15684a;

            public C0168a(Qj.InterfaceC1832g[] r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f15684a = r1
                    return
            }

            @Override // p308oi.a
            public final Q5.b[] invoke() {
                    r0 = this;
                    Qj.g[] r0 = r0.f15684a
                    int r0 = r0.length
                    Q5.b[] r0 = new Q5.b[r0]
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3", f = "WorkConstraintsTracker.kt", l = {288}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super Q5.b>, Q5.b[], kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f15685a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Qj.InterfaceC1833h f15686b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ java.lang.Object[] f15687c;

            @Override // p308oi.q
            public final java.lang.Object invoke(Qj.InterfaceC1833h<? super Q5.b> r2, Q5.b[] r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                    r1 = this;
                    Qj.h r2 = (Qj.InterfaceC1833h) r2
                    java.lang.Object[] r3 = (java.lang.Object[]) r3
                    kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                    Q5.i$a$b r1 = new Q5.i$a$b
                    r0 = 3
                    r1.<init>(r0, r4)
                    r1.f15686b = r2
                    r1.f15687c = r3
                    kotlin.Unit r2 = kotlin.Unit.f62964a
                    java.lang.Object r1 = r1.invokeSuspend(r2)
                    return r1
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                    r7 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r7.f15685a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r8)
                    goto L3e
                Ld:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L15:
                    p020ai.r.b(r8)
                    Qj.h r8 = r7.f15686b
                    java.lang.Object[] r1 = r7.f15687c
                    Q5.b[] r1 = (Q5.b[]) r1
                    int r3 = r1.length
                    r4 = 0
                L20:
                    if (r4 >= r3) goto L30
                    r5 = r1[r4]
                    Q5.b$a r6 = Q5.b.a.f15658a
                    boolean r6 = kotlin.jvm.internal.l.c(r5, r6)
                    if (r6 != 0) goto L2d
                    goto L31
                L2d:
                    int r4 = r4 + 1
                    goto L20
                L30:
                    r5 = 0
                L31:
                    if (r5 != 0) goto L35
                    Q5.b$a r5 = Q5.b.a.f15658a
                L35:
                    r7.f15685a = r2
                    java.lang.Object r7 = r8.emit(r5, r7)
                    if (r7 != r0) goto L3e
                    return r0
                L3e:
                    kotlin.Unit r7 = kotlin.Unit.f62964a
                    return r7
            }
        }

        public a(Qj.InterfaceC1832g[] r1) {
                r0 = this;
                r0.<init>()
                r0.f15683a = r1
                return
        }

        @Override // Qj.InterfaceC1832g
        public final java.lang.Object collect(Qj.InterfaceC1833h<? super Q5.b> r5, kotlin.coroutines.Continuation r6) {
                r4 = this;
                Q5.i$a$a r0 = new Q5.i$a$a
                Qj.g[] r4 = r4.f15683a
                r0.<init>(r4)
                Q5.i$a$b r1 = new Q5.i$a$b
                r2 = 3
                r3 = 0
                r1.<init>(r2, r3)
                java.lang.Object r4 = Rj.n.a(r5, r6, r0, r1, r4)
                fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
                if (r4 != r5) goto L17
                return r4
            L17:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public i(S5.p r10) {
            r9 = this;
            java.lang.String r0 = "trackers"
            kotlin.jvm.internal.l.g(r10, r0)
            R5.d r0 = new R5.d
            S5.i<java.lang.Boolean> r1 = r10.f19142b
            r0.<init>(r1)
            R5.e r1 = new R5.e
            S5.c r2 = r10.f19143c
            r1.<init>(r2)
            R5.k r2 = new R5.k
            S5.i<java.lang.Boolean> r3 = r10.f19145e
            r2.<init>(r3)
            R5.g r3 = new R5.g
            S5.i<Q5.f> r4 = r10.f19144d
            r3.<init>(r4)
            R5.j r5 = new R5.j
            r5.<init>(r4)
            R5.i r6 = new R5.i
            r6.<init>(r4)
            R5.h r7 = new R5.h
            r7.<init>(r4)
            int r4 = Q5.k.f15694a
            android.content.Context r10 = r10.f19141a
            java.lang.String r4 = "context"
            kotlin.jvm.internal.l.g(r10, r4)
            java.lang.String r4 = "connectivity"
            java.lang.Object r10 = r10.getSystemService(r4)
            java.lang.String r4 = "null cannot be cast to non-null type android.net.ConnectivityManager"
            kotlin.jvm.internal.l.e(r10, r4)
            android.net.ConnectivityManager r10 = (android.net.ConnectivityManager) r10
            Q5.e r4 = new Q5.e
            r4.<init>(r10)
            r10 = 8
            R5.f[] r10 = new R5.f[r10]
            r8 = 0
            r10[r8] = r0
            r0 = 1
            r10[r0] = r1
            r0 = 2
            r10[r0] = r2
            r0 = 3
            r10[r0] = r3
            r0 = 4
            r10[r0] = r5
            r0 = 5
            r10[r0] = r6
            r0 = 6
            r10[r0] = r7
            r0 = 7
            r10[r0] = r4
            java.util.List r10 = p042bi.n.P(r10)
            r9.<init>()
            r9.f15682a = r10
            return
    }
}
