package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AppleMusicApplication$onStoreApiInitialization$5", f = "AppleMusicApplication.kt", l = {629}, m = "invokeSuspend")
public final class C extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37910a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.C.a<T> f37911a = null;

        static {
                com.apple.android.music.C$a r0 = new com.apple.android.music.C$a
                r0.<init>()
                com.apple.android.music.C.a.f37911a = r0
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r0 = r1.intValue()
                com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
                k.f$c r1 = p212k.f.f61551a
                r1 = -1
                if (r0 == r1) goto L19
                if (r0 == 0) goto L19
                r1 = 1
                if (r0 == r1) goto L19
                r1 = 2
                if (r0 == r1) goto L19
                r1 = 3
                if (r0 == r1) goto L19
                goto L4a
            L19:
                int r1 = p212k.f.f61552b
                if (r1 == r0) goto L4a
                p212k.f.f61552b = r0
                java.lang.Object r0 = p212k.f.f61558h
                monitor-enter(r0)
                F.b<java.lang.ref.WeakReference<k.f>> r1 = p212k.f.f61557g     // Catch: java.lang.Throwable -> L44
                r1.getClass()     // Catch: java.lang.Throwable -> L44
                F.b$a r2 = new F.b$a     // Catch: java.lang.Throwable -> L44
                r2.<init>(r1)     // Catch: java.lang.Throwable -> L44
            L2c:
                boolean r1 = r2.hasNext()     // Catch: java.lang.Throwable -> L44
                if (r1 == 0) goto L46
                java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L44
                java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1     // Catch: java.lang.Throwable -> L44
                java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L44
                k.f r1 = (p212k.f) r1     // Catch: java.lang.Throwable -> L44
                if (r1 == 0) goto L2c
                r1.d()     // Catch: java.lang.Throwable -> L44
                goto L2c
            L44:
                r1 = move-exception
                goto L48
            L46:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L44
                goto L4a
            L48:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L44
                throw r1
            L4a:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public C() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.C r0 = new com.apple.android.music.C
            r1 = 2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.C r0 = (com.apple.android.music.C) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f37910a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L37
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            ja.c r5 = p202ja.C5107c.f60731a
            r5.getClass()
            ja.E0 r5 = p202ja.C5107c.f()
            r1 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            O2.e$a<java.lang.Integer> r3 = p202ja.C5107c.f60759v
            Qj.g r5 = r5.c(r3, r1)
            com.apple.android.music.C$a<T> r1 = com.apple.android.music.C.a.f37911a
            r4.f37910a = r2
            java.lang.Object r4 = r5.collect(r1, r4)
            if (r4 != r0) goto L37
            return r0
        L37:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
