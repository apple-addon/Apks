package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4171r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.utils.C4171r0 f51399a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f51400b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Uj.C2505d f51401c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f51402d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile long f51403e;

    /* JADX INFO: renamed from: com.apple.android.music.utils.r0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.music.utils.C4171r0.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.utils.C4171r0.a[] $VALUES = null;
        public static final com.apple.android.music.utils.C4171r0.a Started = null;
        public static final com.apple.android.music.utils.C4171r0.a Stopped = null;

        static {
                com.apple.android.music.utils.r0$a r0 = new com.apple.android.music.utils.r0$a
                java.lang.String r1 = "Stopped"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.utils.C4171r0.a.Stopped = r0
                com.apple.android.music.utils.r0$a r1 = new com.apple.android.music.utils.r0$a
                java.lang.String r2 = "Started"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.utils.C4171r0.a.Started = r1
                com.apple.android.music.utils.r0$a[] r0 = new com.apple.android.music.utils.C4171r0.a[]{r0, r1}
                com.apple.android.music.utils.C4171r0.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.utils.C4171r0.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.utils.C4171r0.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.utils.r0$a> r0 = com.apple.android.music.utils.C4171r0.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.utils.r0$a r1 = (com.apple.android.music.utils.C4171r0.a) r1
                return r1
        }

        public static com.apple.android.music.utils.C4171r0.a[] values() {
                com.apple.android.music.utils.r0$a[] r0 = com.apple.android.music.utils.C4171r0.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.utils.r0$a[] r0 = (com.apple.android.music.utils.C4171r0.a[]) r0
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.r0$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.utils.MemoryLogger$logNow$1", f = "MemoryLogger.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f51404a;

        public b(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.android.music.utils.C4171r0.b> r2) {
                r0 = this;
                r0.f51404a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.utils.r0$b r1 = new com.apple.android.music.utils.r0$b
                java.lang.String r0 = r0.f51404a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.utils.r0$b r0 = (com.apple.android.music.utils.C4171r0.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                r18 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r19)
                com.apple.android.music.utils.r0 r0 = com.apple.android.music.utils.C4171r0.f51399a
                r1 = r18
                java.lang.String r1 = r1.f51404a
                r0.getClass()
                java.lang.String r0 = "DEBUGHEAP_"
                r2 = 0
                java.lang.Runtime r3 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L159
                long r4 = r3.totalMemory()     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L159
                long r6 = r3.freeMemory()     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L159
                long r4 = r4 - r6
                r3 = 1048576(0x100000, float:1.469368E-39)
                long r6 = (long) r3     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L159
                long r4 = r4 / r6
                com.apple.android.music.utils.C4171r0.f51403e = r4     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L159
                long r8 = android.os.Debug.getNativeHeapAllocatedSize()     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L159
                long r8 = r8 / r6
                long r10 = android.os.Debug.getNativeHeapSize()     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L159
                long r10 = r10 / r6
                long r12 = android.os.Debug.getNativeHeapFreeSize()     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L159
                long r12 = r12 / r6
                android.os.Debug$MemoryInfo r3 = new android.os.Debug$MemoryInfo     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L159
                r3.<init>()     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L159
                android.os.Debug.getMemoryInfo(r3)     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                int r2 = r3.nativePss     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                int r2 = r2 / 1024
                int r6 = r3.dalvikPss     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                int r6 = r6 / 1024
                int r7 = r3.otherPss     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                int r7 = r7 / 1024
                java.util.Map r14 = r3.getMemoryStats()     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                java.lang.String r15 = "summary.graphics"
                java.lang.Object r15 = r14.get(r15)     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                java.lang.String r15 = (java.lang.String) r15     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                if (r15 == 0) goto L61
                java.lang.Integer r15 = Gj.v.q(r15)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5e
                goto L61
            L5a:
                r0 = move-exception
                r2 = r3
                goto L14d
            L5e:
                r2 = r3
                goto L159
            L61:
                java.lang.String r15 = "summary.code"
                java.lang.Object r15 = r14.get(r15)     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                java.lang.String r15 = (java.lang.String) r15     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                if (r15 == 0) goto L6f
                java.lang.Integer r15 = Gj.v.q(r15)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5e
            L6f:
                java.lang.String r15 = "summary.stack"
                java.lang.Object r15 = r14.get(r15)     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                java.lang.String r15 = (java.lang.String) r15     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                if (r15 == 0) goto L7d
                java.lang.Integer r15 = Gj.v.q(r15)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5e
            L7d:
                java.lang.String r15 = "summary.private-other"
                java.lang.Object r15 = r14.get(r15)     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                java.lang.String r15 = (java.lang.String) r15     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                if (r15 == 0) goto L8b
                java.lang.Integer r15 = Gj.v.q(r15)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5e
            L8b:
                java.lang.String r15 = "summary.system"
                java.lang.Object r15 = r14.get(r15)     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                java.lang.String r15 = (java.lang.String) r15     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                if (r15 == 0) goto L99
                java.lang.Integer r15 = Gj.v.q(r15)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5e
            L99:
                java.lang.String r15 = "summary.total-swap"
                java.lang.Object r15 = r14.get(r15)     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                java.lang.String r15 = (java.lang.String) r15     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                if (r15 == 0) goto La7
                java.lang.Integer r15 = Gj.v.q(r15)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5e
            La7:
                java.lang.String r15 = "summary.total-pss"
                java.lang.Object r14 = r14.get(r15)     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                java.lang.String r14 = (java.lang.String) r14     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                if (r14 == 0) goto Lbc
                java.lang.Integer r14 = Gj.v.q(r14)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5e
                if (r14 == 0) goto Lbc
                int r14 = r14.intValue()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5e
                goto Lbd
            Lbc:
                r14 = 0
            Lbd:
                int r14 = r14 / 1024
                java.lang.String r15 = com.apple.android.music.utils.C4171r0.f51400b     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                r19 = r6
                r16 = r7
                long r6 = com.apple.android.music.utils.C4171r0.f51402d     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                boolean r17 = p202ja.C5107c.g()     // Catch: java.lang.Throwable -> L145 java.lang.Exception -> L149
                if (r17 == 0) goto L139
                r17 = r3
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                r3.<init>(r0)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                r3.append(r1)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                java.lang.String r0 = ": javaUsed="
                r3.append(r0)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                r3.append(r4)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                java.lang.String r0 = "MB, javaMax="
                r3.append(r0)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                r3.append(r6)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                java.lang.String r0 = "MB, nativeSize="
                r3.append(r0)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                r3.append(r10)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                java.lang.String r0 = "MB, nativeAllocated="
                r3.append(r0)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                r3.append(r8)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                java.lang.String r0 = "MB, nativeFree="
                r3.append(r0)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                r3.append(r12)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                java.lang.String r0 = "MB, totalPSS="
                r3.append(r0)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                r3.append(r14)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                java.lang.String r0 = "MB (native="
                r3.append(r0)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                r3.append(r2)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                java.lang.String r0 = "MB, dalvik="
                r3.append(r0)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                r6 = r19
                r3.append(r6)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                java.lang.String r0 = "MB, other="
                r3.append(r0)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                r7 = r16
                r3.append(r7)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                java.lang.String r0 = "MB)"
                r3.append(r0)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                java.lang.String r0 = r3.toString()     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                r1 = 0
                R6.b.f(r15, r0, r1)     // Catch: java.lang.Exception -> L134 java.lang.Throwable -> L137
                goto L13b
            L131:
                r2 = r17
                goto L14d
            L134:
                r2 = r17
                goto L159
            L137:
                r0 = move-exception
                goto L131
            L139:
                r17 = r3
            L13b:
                java.util.Map r0 = r17.getMemoryStats()
                if (r0 == 0) goto L162
            L141:
                r0.clear()
                goto L162
            L145:
                r0 = move-exception
                r17 = r3
                goto L131
            L149:
                r17 = r3
                goto L134
            L14c:
                r0 = move-exception
            L14d:
                if (r2 == 0) goto L158
                java.util.Map r1 = r2.getMemoryStats()
                if (r1 == 0) goto L158
                r1.clear()
            L158:
                throw r0
            L159:
                if (r2 == 0) goto L162
                java.util.Map r0 = r2.getMemoryStats()
                if (r0 == 0) goto L162
                goto L141
            L162:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.r0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.utils.r0 r0 = com.apple.android.music.utils.C4171r0.f51399a
                return
        }
    }

    static {
            com.apple.android.music.utils.r0 r0 = new com.apple.android.music.utils.r0
            r0.<init>()
            com.apple.android.music.utils.C4171r0.f51399a = r0
            java.lang.Class<com.apple.android.music.utils.r0> r0 = com.apple.android.music.utils.C4171r0.class
            java.lang.String r0 = r0.getSimpleName()
            com.apple.android.music.utils.C4171r0.f51400b = r0
            com.apple.android.music.utils.r0$a r0 = com.apple.android.music.utils.C4171r0.a.Stopped
            Nj.D$a r0 = Nj.D.a.f13561a
            com.apple.android.music.utils.r0$c r1 = new com.apple.android.music.utils.r0$c
            r1.<init>(r0)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Nj.L0 r2 = Gj.p.c()
            ei.e r0 = r0.plus(r2)
            ei.e r0 = r0.plus(r1)
            Uj.d r0 = Nj.H.a(r0)
            com.apple.android.music.utils.C4171r0.f51401c = r0
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            long r0 = r0.maxMemory()
            r2 = 1048576(0x100000, float:1.469368E-39)
            long r2 = (long) r2
            long r0 = r0 / r2
            com.apple.android.music.utils.C4171r0.f51402d = r0
            return
    }

    public C4171r0() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final android.util.Pair<java.lang.Long, java.lang.Long> a(java.lang.String r3) {
            Uj.d r0 = com.apple.android.music.utils.C4171r0.f51401c
            com.apple.android.music.utils.r0$b r1 = new com.apple.android.music.utils.r0$b
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            android.util.Pair r3 = new android.util.Pair
            long r0 = com.apple.android.music.utils.C4171r0.f51403e
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            long r1 = com.apple.android.music.utils.C4171r0.f51402d
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r3.<init>(r0, r1)
            return r3
    }
}
