package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoActivity$setupListeners$2", f = "FullScreenVideoActivity.kt", l = {352}, m = "invokeSuspend")
public final class C3988e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoActivity f47393b;

    /* JADX INFO: renamed from: com.apple.android.music.player2.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoActivity$setupListeners$2$1", f = "FullScreenVideoActivity.kt", l = {357}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoActivity f47395b;

        /* JADX INFO: renamed from: com.apple.android.music.player2.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0555a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoActivity f47396a;

            public C0555a(com.apple.android.music.player2.FullScreenVideoActivity r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f47396a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r3, kotlin.coroutines.Continuation r4) {
                    r2 = this;
                    G5.n r3 = (G5.n) r3
                    java.lang.Object r3 = r3.f5052a
                    java.lang.Iterable r3 = (java.lang.Iterable) r3
                    java.util.ArrayList r4 = new java.util.ArrayList
                    r4.<init>()
                    java.util.Iterator r3 = r3.iterator()
                Lf:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto L21
                    java.lang.Object r0 = r3.next()
                    boolean r1 = r0 instanceof G5.b
                    if (r1 == 0) goto Lf
                    r4.add(r0)
                    goto Lf
                L21:
                    java.lang.Object r3 = p042bi.v.d0(r4)
                    G5.b r3 = (G5.b) r3
                    int r4 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
                    if (r3 == 0) goto L2e
                    r3.a()
                L2e:
                    java.util.Objects.toString(r3)
                    com.apple.android.music.player2.FullScreenVideoActivity r2 = r2.f47396a
                    q8.G r4 = r2.f47221j0
                    if (r4 == 0) goto L4c
                    boolean r0 = com.apple.android.music.player2.FullScreenVideoActivity.S(r2, r3)
                    r4.p0(r0)
                    com.apple.android.music.player2.FullScreenVideoViewModel r4 = r2.U()
                    boolean r2 = com.apple.android.music.player2.FullScreenVideoActivity.S(r2, r3)
                    r4.setTableTopPosture(r2)
                    kotlin.Unit r2 = kotlin.Unit.f62964a
                    return r2
                L4c:
                    java.lang.String r2 = "binding"
                    kotlin.jvm.internal.l.m(r2)
                    r2 = 0
                    throw r2
            }
        }

        public a(com.apple.android.music.player2.FullScreenVideoActivity r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player2.C3988e.a> r2) {
                r0 = this;
                r0.f47395b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player2.e$a r1 = new com.apple.android.music.player2.e$a
                com.apple.android.music.player2.FullScreenVideoActivity r0 = r0.f47395b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player2.e$a r0 = (com.apple.android.music.player2.C3988e.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f47394a
                r2 = 1
                if (r1 == 0) goto L16
                if (r1 != r2) goto Le
                p020ai.r.b(r8)
                goto Lc4
            Le:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L16:
                p020ai.r.b(r8)
                G5.i$a r8 = G5.i.f5039m
                com.apple.android.music.player2.FullScreenVideoActivity r1 = r7.f47395b
                r8.getClass()
                ai.t r8 = G5.i.a.f5041b
                java.lang.Object r8 = r8.getValue()
                H5.a r8 = (H5.a) r8
                r3 = 0
                if (r8 != 0) goto L8b
                J5.g r8 = J5.g.f9162c
                J5.g r8 = J5.g.f9162c
                if (r8 != 0) goto L86
                java.util.concurrent.locks.ReentrantLock r8 = J5.g.f9163d
                r8.lock()
                J5.g r4 = J5.g.f9162c     // Catch: java.lang.Throwable -> L7a
                if (r4 != 0) goto L7c
                F5.k r4 = androidx.window.layout.adapter.sidecar.SidecarCompat.a.b()     // Catch: java.lang.Throwable -> L71
                if (r4 != 0) goto L41
                goto L71
            L41:
                F5.k r5 = F5.k.f3902f     // Catch: java.lang.Throwable -> L71
                java.lang.String r6 = "other"
                kotlin.jvm.internal.l.g(r5, r6)     // Catch: java.lang.Throwable -> L71
                ai.t r4 = r4.f3907e     // Catch: java.lang.Throwable -> L71
                java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L71
                java.lang.String r6 = "getValue(...)"
                kotlin.jvm.internal.l.f(r4, r6)     // Catch: java.lang.Throwable -> L71
                java.math.BigInteger r4 = (java.math.BigInteger) r4     // Catch: java.lang.Throwable -> L71
                ai.t r5 = r5.f3907e     // Catch: java.lang.Throwable -> L71
                java.lang.Object r5 = r5.getValue()     // Catch: java.lang.Throwable -> L71
                kotlin.jvm.internal.l.f(r5, r6)     // Catch: java.lang.Throwable -> L71
                java.math.BigInteger r5 = (java.math.BigInteger) r5     // Catch: java.lang.Throwable -> L71
                int r4 = r4.compareTo(r5)     // Catch: java.lang.Throwable -> L71
                if (r4 < 0) goto L71
                androidx.window.layout.adapter.sidecar.SidecarCompat r4 = new androidx.window.layout.adapter.sidecar.SidecarCompat     // Catch: java.lang.Throwable -> L71
                r4.<init>(r1)     // Catch: java.lang.Throwable -> L71
                boolean r1 = r4.e()     // Catch: java.lang.Throwable -> L71
                if (r1 != 0) goto L72
            L71:
                r4 = r3
            L72:
                J5.g r1 = new J5.g     // Catch: java.lang.Throwable -> L7a
                r1.<init>(r4)     // Catch: java.lang.Throwable -> L7a
                J5.g.f9162c = r1     // Catch: java.lang.Throwable -> L7a
                goto L7c
            L7a:
                r7 = move-exception
                goto L82
            L7c:
                kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L7a
                r8.unlock()
                goto L86
            L82:
                r8.unlock()
                throw r7
            L86:
                J5.g r8 = J5.g.f9162c
                kotlin.jvm.internal.l.d(r8)
            L8b:
                G5.m r1 = new G5.m
                G5.q r4 = new G5.q
                r4.<init>()
                E5.c r4 = new E5.c
                r4.<init>()
                r1.<init>()
                r1.f5051a = r8
                G5.a r8 = G5.i.a.f5042c
                r8.getClass()
                com.apple.android.music.player2.FullScreenVideoActivity r8 = r7.f47395b
                G5.l r4 = new G5.l
                r4.<init>(r1, r8, r3)
                Qj.b r8 = com.apple.android.music.library3.Q0.h(r4)
                Xj.c r1 = Nj.Y.f13596a
                Oj.e r1 = Uj.q.f22955a
                Qj.g r8 = com.apple.android.music.library3.Q0.z(r8, r1)
                com.apple.android.music.player2.e$a$a r1 = new com.apple.android.music.player2.e$a$a
                com.apple.android.music.player2.FullScreenVideoActivity r3 = r7.f47395b
                r1.<init>(r3)
                r7.f47394a = r2
                java.lang.Object r7 = r8.collect(r1, r7)
                if (r7 != r0) goto Lc4
                return r0
            Lc4:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public C3988e(com.apple.android.music.player2.FullScreenVideoActivity r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player2.C3988e> r2) {
            r0 = this;
            r0.f47393b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.player2.e r1 = new com.apple.android.music.player2.e
            com.apple.android.music.player2.FullScreenVideoActivity r0 = r0.f47393b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player2.e r0 = (com.apple.android.music.player2.C3988e) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f47392a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L2d
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            com.apple.android.music.player2.FullScreenVideoActivity r6 = r5.f47393b
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.STARTED
            com.apple.android.music.player2.e$a r3 = new com.apple.android.music.player2.e$a
            r4 = 0
            r3.<init>(r6, r4)
            r5.f47392a = r2
            androidx.lifecycle.D r6 = r6.f61764a
            java.lang.Object r5 = androidx.lifecycle.P.a(r6, r1, r3, r5)
            if (r5 != r0) goto L2d
            return r0
        L2d:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
