package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3", f = "AndroidPlatformTextInputSession.android.kt", l = {184}, m = "invokeSuspend", v = 1)
public final class O extends p150gi.i implements p308oi.p<p312p1.F0, kotlin.coroutines.Continuation<?>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f67825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p312p1.P f67826c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p312p1.F0 f67827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p312p1.P f67828b;

        public a(p312p1.F0 r1, p312p1.P r2) {
                r0 = this;
                r0.f67827a = r1
                r0.f67828b = r2
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Throwable r7) {
                r6 = this;
                r0 = 1
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                p1.F0 r7 = r6.f67827a
                java.lang.Object r1 = r7.f67794c
                monitor-enter(r1)
                r7.f67796e = r0     // Catch: java.lang.Throwable -> L23
                B0.c<o1.O0<E1.w>> r2 = r7.f67795d     // Catch: java.lang.Throwable -> L23
                T[] r3 = r2.f755a     // Catch: java.lang.Throwable -> L23
                int r2 = r2.f757c     // Catch: java.lang.Throwable -> L23
                r4 = 0
            L11:
                if (r4 >= r2) goto L27
                r5 = r3[r4]     // Catch: java.lang.Throwable -> L23
                o1.O0 r5 = (p291o1.O0) r5     // Catch: java.lang.Throwable -> L23
                java.lang.Object r5 = r5.get()     // Catch: java.lang.Throwable -> L23
                E1.w r5 = (E1.InterfaceInputConnectionC1063w) r5     // Catch: java.lang.Throwable -> L23
                if (r5 == 0) goto L25
                r5.a()     // Catch: java.lang.Throwable -> L23
                goto L25
            L23:
                r6 = move-exception
                goto L41
            L25:
                int r4 = r4 + r0
                goto L11
            L27:
                B0.c<o1.O0<E1.w>> r7 = r7.f67795d     // Catch: java.lang.Throwable -> L23
                r7.o()     // Catch: java.lang.Throwable -> L23
                kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L23
                monitor-exit(r1)
                p1.P r6 = r6.f67828b
                E1.N r6 = r6.f67830b
                java.util.concurrent.atomic.AtomicReference<E1.X> r7 = r6.f3076b
                r0 = 0
                r7.set(r0)
                E1.E r6 = r6.f3075a
                r6.c()
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L41:
                monitor-exit(r1)
                throw r6
        }
    }

    public O(p312p1.P r1, kotlin.coroutines.Continuation<? super p312p1.O> r2) {
            r0 = this;
            r0.f67826c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            p1.O r0 = new p1.O
            p1.P r1 = r1.f67826c
            r0.<init>(r1, r3)
            r0.f67825b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p312p1.F0 r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            p1.F0 r1 = (p312p1.F0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            p1.O r0 = (p312p1.O) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f67824a
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 == r2) goto L11
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L11:
            java.lang.Object r5 = r5.f67825b
            p1.F0 r5 = (p312p1.F0) r5
            p020ai.r.b(r6)
            goto L52
        L19:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f67825b
            p1.F0 r6 = (p312p1.F0) r6
            r5.f67825b = r6
            p1.P r1 = r5.f67826c
            r5.f67824a = r2
            Nj.l r3 = new Nj.l
            kotlin.coroutines.Continuation r5 = com.apple.android.music.library3.W.c(r5)
            r3.<init>(r2, r5)
            r3.s()
            E1.N r5 = r1.f67830b
            E1.E r2 = r5.f3075a
            r2.a()
            E1.X r4 = new E1.X
            r4.<init>(r5, r2)
            java.util.concurrent.atomic.AtomicReference<E1.X> r5 = r5.f3076b
            r5.set(r4)
            p1.O$a r5 = new p1.O$a
            r5.<init>(r6, r1)
            r3.u(r5)
            java.lang.Object r5 = r3.r()
            if (r5 != r0) goto L52
            return r0
        L52:
            ai.h r5 = new ai.h
            r5.<init>()
            throw r5
    }
}
