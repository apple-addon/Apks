package Zg;

/* JADX INFO: renamed from: Zg.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2820l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p229kg.f f28522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p041bh.f f28523b;

    /* JADX INFO: renamed from: Zg.l$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.google.firebase.sessions.FirebaseSessions$1", f = "FirebaseSessions.kt", l = {45, 49}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f28524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Zg.C2820l f28525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p108ei.e f28526c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Zg.I f28527d;

        public a(Zg.C2820l r1, p108ei.e r2, Zg.I r3, kotlin.coroutines.Continuation<? super Zg.C2820l.a> r4) {
                r0 = this;
                r0.f28525b = r1
                r0.f28526c = r2
                r0.f28527d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                Zg.l$a r3 = new Zg.l$a
                ei.e r0 = r2.f28526c
                Zg.I r1 = r2.f28527d
                Zg.l r2 = r2.f28525b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Zg.l$a r0 = (Zg.C2820l.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f28524a
                r2 = 1
                r3 = 2
                Zg.l r4 = r5.f28525b
                if (r1 == 0) goto L1e
                if (r1 == r2) goto L1a
                if (r1 != r3) goto L12
                p020ai.r.b(r6)
                goto L64
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                p020ai.r.b(r6)
                goto L2c
            L1e:
                p020ai.r.b(r6)
                ah.a r6 = p019ah.a.f29075a
                r5.f28524a = r2
                java.lang.Object r6 = r6.b(r5)
                if (r6 != r0) goto L2c
                goto L63
            L2c:
                java.util.Map r6 = (java.util.Map) r6
                java.util.Collection r6 = r6.values()
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                boolean r1 = r6 instanceof java.util.Collection
                if (r1 == 0) goto L43
                r1 = r6
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                if (r1 == 0) goto L43
                goto Lbd
            L43:
                java.util.Iterator r6 = r6.iterator()
            L47:
                boolean r1 = r6.hasNext()
                if (r1 == 0) goto Lbd
                java.lang.Object r1 = r6.next()
                ah.c r1 = (p019ah.c) r1
                boolean r1 = r1.a()
                if (r1 == 0) goto L47
                bh.f r6 = r4.f28523b
                r5.f28524a = r3
                java.lang.Object r6 = r6.b(r5)
                if (r6 != r0) goto L64
            L63:
                return r0
            L64:
                bh.f r6 = r4.f28523b
                Dg.a r0 = r6.f36183a
                java.lang.Boolean r0 = r0.b()
                if (r0 == 0) goto L73
                boolean r6 = r0.booleanValue()
                goto L81
            L73:
                bh.b r6 = r6.f36184b
                java.lang.Boolean r6 = r6.a()
                if (r6 == 0) goto L80
                boolean r6 = r6.booleanValue()
                goto L81
            L80:
                r6 = r2
            L81:
                if (r6 != 0) goto L84
                goto Lbd
            L84:
                Zg.F r6 = new Zg.F
                ei.e r0 = r5.f28526c
                r6.<init>(r0)
                Zg.I r5 = r5.f28527d
                android.os.Messenger r1 = new android.os.Messenger
                Zg.F$a r3 = new Zg.F$a
                r3.<init>(r0)
                r1.<init>(r3)
                Zg.F$b r0 = r6.f28465d
                r5.a(r1, r0)
                Zg.K r5 = Zg.K.f28472a
                r5.getClass()
                Zg.K.f28474c = r6
                boolean r5 = Zg.K.f28473b
                if (r5 == 0) goto Lad
                r5 = 0
                Zg.K.f28473b = r5
                r6.b(r2)
            Lad:
                kg.f r5 = r4.f28522a
                J3.c r6 = new J3.c
                r0 = 4
                r6.<init>(r0)
                r5.a()
                java.util.concurrent.CopyOnWriteArrayList r5 = r5.f62902j
                r5.add(r6)
            Lbd:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public C2820l(p229kg.f r2, p041bh.f r3, p108ei.e r4, Zg.I r5) {
            r1 = this;
            r1.<init>()
            r1.f28522a = r2
            r1.f28523b = r3
            r2.a()
            android.content.Context r2 = r2.f62893a
            android.content.Context r2 = r2.getApplicationContext()
            boolean r3 = r2 instanceof android.app.Application
            if (r3 == 0) goto L2a
            android.app.Application r2 = (android.app.Application) r2
            Zg.K r3 = Zg.K.f28472a
            r2.registerActivityLifecycleCallbacks(r3)
            Uj.d r2 = Nj.H.a(r4)
            Zg.l$a r3 = new Zg.l$a
            r0 = 0
            r3.<init>(r1, r4, r5, r0)
            r1 = 3
            Nj.C1699g.c(r2, r0, r0, r3, r1)
            return
        L2a:
            java.lang.Class r1 = r2.getClass()
            r1.toString()
            return
    }
}
