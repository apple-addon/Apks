package Z4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: Z4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0313a extends Z4.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p007a5.c f28142a;

        /* JADX INFO: renamed from: Z4.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$getMeasurementApiStatusAsync$1", f = "MeasurementManagerFutures.kt", l = {190}, m = "invokeSuspend")
        public static final class C0314a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Integer>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f28143a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Z4.a.C0313a f28144b;

            public C0314a(Z4.a.C0313a r1, kotlin.coroutines.Continuation<? super Z4.a.C0313a.C0314a> r2) {
                    r0 = this;
                    r0.f28144b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    Z4.a$a$a r1 = new Z4.a$a$a
                    Z4.a$a r0 = r0.f28144b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Integer> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Z4.a$a$a r0 = (Z4.a.C0313a.C0314a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f28143a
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
                    Z4.a$a r4 = r3.f28144b
                    r3.f28143a = r2
                    a5.c r4 = r4.f28142a
                    java.lang.Object r3 = r4.a(r3)
                    if (r3 != r0) goto L25
                    return r0
                L25:
                    return r3
            }
        }

        /* JADX INFO: renamed from: Z4.a$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$1", f = "MeasurementManagerFutures.kt", l = {143}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f28145a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Z4.a.C0313a f28146b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ android.net.Uri f28147c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ android.view.InputEvent f28148d;

            public b(Z4.a.C0313a r1, android.net.Uri r2, android.view.InputEvent r3, kotlin.coroutines.Continuation<? super Z4.a.C0313a.b> r4) {
                    r0 = this;
                    r0.f28146b = r1
                    r0.f28147c = r2
                    r0.f28148d = r3
                    r1 = 2
                    r0.<init>(r1, r4)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    Z4.a$a$b r3 = new Z4.a$a$b
                    android.net.Uri r0 = r2.f28147c
                    android.view.InputEvent r1 = r2.f28148d
                    Z4.a$a r2 = r2.f28146b
                    r3.<init>(r2, r0, r1, r4)
                    return r3
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Z4.a$a$b r0 = (Z4.a.C0313a.b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f28145a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L29
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    Z4.a$a r4 = r3.f28146b
                    r3.f28145a = r2
                    android.net.Uri r1 = r3.f28147c
                    android.view.InputEvent r2 = r3.f28148d
                    a5.c r4 = r4.f28142a
                    java.lang.Object r3 = r4.c(r1, r2, r3)
                    if (r3 != r0) goto L29
                    return r0
                L29:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        /* JADX INFO: renamed from: Z4.a$a$c */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$2", f = "MeasurementManagerFutures.kt", l = {154}, m = "invokeSuspend")
        public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f28149a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Z4.a.C0313a f28150b;

            public c(Z4.a.C0313a r1, p007a5.k r2, kotlin.coroutines.Continuation<? super Z4.a.C0313a.c> r3) {
                    r0 = this;
                    r0.f28150b = r1
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    Z4.a$a$c r2 = new Z4.a$a$c
                    Z4.a$a r1 = r1.f28150b
                    r0 = 0
                    r2.<init>(r1, r0, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Z4.a$a$c r0 = (Z4.a.C0313a.c) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f28149a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L26
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    Z4.a$a r4 = r3.f28150b
                    r3.f28149a = r2
                    r1 = 0
                    a5.c r4 = r4.f28142a
                    java.lang.Object r3 = r4.b(r1, r3)
                    if (r3 != r0) goto L26
                    return r0
                L26:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        /* JADX INFO: renamed from: Z4.a$a$d */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerTriggerAsync$1", f = "MeasurementManagerFutures.kt", l = {162}, m = "invokeSuspend")
        public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f28151a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Z4.a.C0313a f28152b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ android.net.Uri f28153c;

            public d(Z4.a.C0313a r1, android.net.Uri r2, kotlin.coroutines.Continuation<? super Z4.a.C0313a.d> r3) {
                    r0 = this;
                    r0.f28152b = r1
                    r0.f28153c = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    Z4.a$a$d r2 = new Z4.a$a$d
                    Z4.a$a r0 = r1.f28152b
                    android.net.Uri r1 = r1.f28153c
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Z4.a$a$d r0 = (Z4.a.C0313a.d) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f28151a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L27
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    Z4.a$a r4 = r3.f28152b
                    r3.f28151a = r2
                    android.net.Uri r1 = r3.f28153c
                    a5.c r4 = r4.f28142a
                    java.lang.Object r3 = r4.d(r1, r3)
                    if (r3 != r0) goto L27
                    return r0
                L27:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        public C0313a(p007a5.c r1) {
                r0 = this;
                r0.<init>()
                r0.f28142a = r1
                return
        }

        @Override // Z4.a
        public Zf.q<java.lang.Integer> a() {
                r3 = this;
                Xj.c r0 = Nj.Y.f13596a
                Uj.d r0 = Nj.H.a(r0)
                Z4.a$a$a r1 = new Z4.a$a$a
                r2 = 0
                r1.<init>(r3, r2)
                r3 = 3
                Nj.O r3 = Nj.C1699g.a(r0, r2, r2, r1, r3)
                T1.c$d r3 = Y4.b.a(r3)
                return r3
        }

        @Override // Z4.a
        public Zf.q<kotlin.Unit> b(android.net.Uri r4) {
                r3 = this;
                java.lang.String r0 = "trigger"
                kotlin.jvm.internal.l.g(r4, r0)
                Xj.c r0 = Nj.Y.f13596a
                Uj.d r0 = Nj.H.a(r0)
                Z4.a$a$d r1 = new Z4.a$a$d
                r2 = 0
                r1.<init>(r3, r4, r2)
                r3 = 3
                Nj.O r3 = Nj.C1699g.a(r0, r2, r2, r1, r3)
                T1.c$d r3 = Y4.b.a(r3)
                return r3
        }

        public Zf.q<kotlin.Unit> c(p007a5.a r1) {
                r0 = this;
                java.lang.String r0 = "deletionRequest"
                kotlin.jvm.internal.l.g(r1, r0)
                r0 = 0
                throw r0
        }

        public Zf.q<kotlin.Unit> d(p007a5.k r4) {
                r3 = this;
                java.lang.String r0 = "request"
                kotlin.jvm.internal.l.g(r4, r0)
                Xj.c r0 = Nj.Y.f13596a
                Uj.d r0 = Nj.H.a(r0)
                Z4.a$a$c r1 = new Z4.a$a$c
                r2 = 0
                r1.<init>(r3, r4, r2)
                r3 = 3
                Nj.O r3 = Nj.C1699g.a(r0, r2, r2, r1, r3)
                T1.c$d r3 = Y4.b.a(r3)
                return r3
        }

        public Zf.q<kotlin.Unit> e(android.net.Uri r4, android.view.InputEvent r5) {
                r3 = this;
                java.lang.String r0 = "attributionSource"
                kotlin.jvm.internal.l.g(r4, r0)
                Xj.c r0 = Nj.Y.f13596a
                Uj.d r0 = Nj.H.a(r0)
                Z4.a$a$b r1 = new Z4.a$a$b
                r2 = 0
                r1.<init>(r3, r4, r5, r2)
                r3 = 3
                Nj.O r3 = Nj.C1699g.a(r0, r2, r2, r1, r3)
                T1.c$d r3 = Y4.b.a(r3)
                return r3
        }

        public Zf.q<kotlin.Unit> f(p007a5.l r1) {
                r0 = this;
                java.lang.String r0 = "request"
                kotlin.jvm.internal.l.g(r1, r0)
                r0 = 0
                throw r0
        }

        public Zf.q<kotlin.Unit> g(p007a5.m r1) {
                r0 = this;
                java.lang.String r0 = "request"
                kotlin.jvm.internal.l.g(r1, r0)
                r0 = 0
                throw r0
        }
    }

    public abstract Zf.q<java.lang.Integer> a();

    public abstract Zf.q<kotlin.Unit> b(android.net.Uri r1);
}
