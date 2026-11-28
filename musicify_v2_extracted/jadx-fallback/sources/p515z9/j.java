package p515z9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mediaapi.others.SuspendableUtilsKt", f = "SuspendableUtils.kt", l = {39}, m = "toSuspendableOrElse")
    public static final class a<T> extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p308oi.l f87313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f87314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f87315c;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f87314b = r2
                int r2 = r1.f87315c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f87315c = r2
                r2 = 0
                java.lang.Object r1 = p515z9.j.c(r2, r2, r1)
                return r1
        }
    }

    public static final Qj.C1823b a(p522zh.i r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            z9.h r0 = new z9.h
            r1 = 0
            r0.<init>(r2, r1)
            Qj.b r2 = com.apple.android.music.library3.Q0.h(r0)
            return r2
    }

    public static final java.lang.Object b(p522zh.m r3, p150gi.c r4) {
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.c(r4)
            r1 = 1
            r0.<init>(r1, r4)
            r0.s()
            if (r3 != 0) goto L1e
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "toSuspendable() received a null Single; nothing to await"
            r3.<init>(r4)
            ai.q$a r3 = p020ai.r.a(r3)
            r0.resumeWith(r3)
            goto L34
        L1e:
            z9.i r4 = new z9.i
            r4.<init>(r0)
            b0.s1 r2 = new b0.s1
            r2.<init>(r4, r1)
            r0.u(r2)
            Oh.f r1 = Wh.a.f25062c
            Mh.m r3 = r3.i(r1)
            r3.b(r4)
        L34:
            java.lang.Object r3 = r0.r()
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            return r3
    }

    public static final <T> java.lang.Object c(p522zh.m<T> r4, p308oi.l<? super java.lang.Throwable, ? extends T> r5, kotlin.coroutines.Continuation<? super T> r6) {
            boolean r0 = r6 instanceof z9.j.a
            if (r0 == 0) goto L13
            r0 = r6
            z9.j$a r0 = (z9.j.a) r0
            int r1 = r0.f87315c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f87315c = r1
            goto L18
        L13:
            z9.j$a r0 = new z9.j$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f87314b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f87315c
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            oi.l r5 = r0.f87313a
            p020ai.r.b(r6)     // Catch: java.lang.Exception -> L29
            return r6
        L29:
            r4 = move-exception
            goto L42
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r6)
            r0.f87313a = r5     // Catch: java.lang.Exception -> L29
            r0.f87315c = r3     // Catch: java.lang.Exception -> L29
            java.lang.Object r4 = b(r4, r0)     // Catch: java.lang.Exception -> L29
            if (r4 != r1) goto L41
            return r1
        L41:
            return r4
        L42:
            boolean r6 = r4 instanceof java.util.concurrent.CancellationException
            if (r6 != 0) goto L4b
            java.lang.Object r4 = r5.invoke(r4)
            return r4
        L4b:
            throw r4
    }
}
