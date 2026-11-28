package p195j3;

/* JADX INFO: renamed from: j3.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.session.InteractiveFrameClock$startInteractive$2", f = "InteractiveFrameClock.kt", l = {132}, m = "invokeSuspend", v = 1)
public final class C5087g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p195j3.C5088h f60064b;

    /* JADX INFO: renamed from: j3.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p195j3.C5088h f60065a;

        public a(p195j3.C5088h r1) {
                r0 = this;
                r0.<init>()
                r0.f60065a = r1
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Throwable r2) {
                r1 = this;
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                j3.h r1 = r1.f60065a
                java.lang.Object r2 = r1.f60072g
                monitor-enter(r2)
                int r0 = r1.f60067b     // Catch: java.lang.Throwable -> L12
                r1.f60073h = r0     // Catch: java.lang.Throwable -> L12
                r0 = 0
                r1.f60075k = r0     // Catch: java.lang.Throwable -> L12
                monitor-exit(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
            L12:
                r1 = move-exception
                monitor-exit(r2)
                throw r1
        }
    }

    public C5087g(p195j3.C5088h r1, kotlin.coroutines.Continuation<? super p195j3.C5087g> r2) {
            r0 = this;
            r0.f60064b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            j3.g r1 = new j3.g
            j3.h r0 = r0.f60064b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            j3.g r0 = (p195j3.C5087g) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f60063a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L48
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            j3.h r4 = r3.f60064b
            r4.d()
            j3.h r4 = r3.f60064b
            r3.f60063a = r2
            Nj.l r1 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r1.<init>(r2, r3)
            r1.s()
            java.lang.Object r3 = r4.f60072g
            monitor-enter(r3)
            int r2 = r4.f60068c     // Catch: java.lang.Throwable -> L4b
            r4.f60073h = r2     // Catch: java.lang.Throwable -> L4b
            r4.f60075k = r1     // Catch: java.lang.Throwable -> L4b
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r3)
            j3.g$a r3 = new j3.g$a
            r3.<init>(r4)
            r1.u(r3)
            java.lang.Object r3 = r1.r()
            if (r3 != r0) goto L48
            return r0
        L48:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L4b:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
    }
}
