package Q5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1", f = "WorkConstraintsTracker.kt", l = {67}, m = "invokeSuspend")
public final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q5.i f15689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U5.z f15690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q5.g f15691d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Q5.g f15692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U5.z f15693b;

        public a(Q5.g r1, U5.z r2) {
                r0 = this;
                r0.<init>()
                r0.f15692a = r1
                r0.f15693b = r2
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                Q5.b r1 = (Q5.b) r1
                U5.z r2 = r0.f15693b
                Q5.g r0 = r0.f15692a
                r0.c(r2, r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public j(Q5.i r1, U5.z r2, Q5.g r3, kotlin.coroutines.Continuation<? super Q5.j> r4) {
            r0 = this;
            r0.f15689b = r1
            r0.f15690c = r2
            r0.f15691d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Q5.j r3 = new Q5.j
            U5.z r0 = r2.f15690c
            Q5.g r1 = r2.f15691d
            Q5.i r2 = r2.f15689b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Q5.j r0 = (Q5.j) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f15688a
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            p020ai.r.b(r7)
            goto L96
        Le:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L16:
            p020ai.r.b(r7)
            U5.z r7 = r6.f15690c
            Q5.i r1 = r6.f15689b
            r1.getClass()
            java.lang.String r3 = "spec"
            kotlin.jvm.internal.l.g(r7, r3)
            java.util.List<R5.f> r1 = r1.f15682a
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r1 = r1.iterator()
        L32:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L49
            java.lang.Object r4 = r1.next()
            r5 = r4
            R5.f r5 = (R5.f) r5
            boolean r5 = r5.a(r7)
            if (r5 == 0) goto L32
            r3.add(r4)
            goto L32
        L49:
            java.util.ArrayList r1 = new java.util.ArrayList
            r4 = 10
            int r4 = p042bi.p.A(r3, r4)
            r1.<init>(r4)
            java.util.Iterator r3 = r3.iterator()
        L58:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L6e
            java.lang.Object r4 = r3.next()
            R5.f r4 = (R5.f) r4
            M5.e r5 = r7.f22178j
            Qj.b r4 = r4.b(r5)
            r1.add(r4)
            goto L58
        L6e:
            java.util.List r1 = p042bi.v.M0(r1)
            java.util.Collection r1 = (java.util.Collection) r1
            r3 = 0
            Qj.g[] r3 = new Qj.InterfaceC1832g[r3]
            java.lang.Object[] r1 = r1.toArray(r3)
            Qj.g[] r1 = (Qj.InterfaceC1832g[]) r1
            Q5.i$a r3 = new Q5.i$a
            r3.<init>(r1)
            Qj.g r1 = com.apple.android.music.library3.Q0.o(r3)
            Q5.j$a r3 = new Q5.j$a
            Q5.g r4 = r6.f15691d
            r3.<init>(r4, r7)
            r6.f15688a = r2
            java.lang.Object r6 = r1.collect(r3, r6)
            if (r6 != r0) goto L96
            return r0
        L96:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
