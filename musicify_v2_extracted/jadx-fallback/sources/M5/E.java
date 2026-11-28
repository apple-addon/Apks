package M5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.UUID f12240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U5.z f12241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.Set<java.lang.String> f12242c;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<B extends M5.E.a<B, ?>, W extends M5.E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.UUID f12243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public U5.z f12244b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.Set<java.lang.String> f12245c;

        public a(java.lang.Class<? extends androidx.work.c> r39) {
                r38 = this;
                r0 = r38
                java.lang.String r1 = "workerClass"
                r2 = r39
                kotlin.jvm.internal.l.g(r2, r1)
                r0.<init>()
                java.util.UUID r1 = java.util.UUID.randomUUID()
                java.lang.String r3 = "randomUUID(...)"
                kotlin.jvm.internal.l.f(r1, r3)
                r0.f12243a = r1
                U5.z r4 = new U5.z
                java.util.UUID r1 = r0.f12243a
                java.lang.String r5 = r1.toString()
                java.lang.String r1 = "toString(...)"
                kotlin.jvm.internal.l.f(r5, r1)
                java.lang.String r7 = r2.getName()
                r34 = 0
                r37 = 33554426(0x1fffffa, float:9.4039514E-38)
                r6 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r13 = 0
                r15 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r22 = 0
                r24 = 0
                r26 = 0
                r28 = 0
                r29 = 0
                r30 = 0
                r31 = 0
                r33 = 0
                r35 = 0
                r36 = 0
                r4.<init>(r5, r6, r7, r8, r9, r10, r11, r13, r15, r17, r18, r19, r20, r22, r24, r26, r28, r29, r30, r31, r33, r34, r35, r36, r37)
                r0.f12244b = r4
                java.lang.String r1 = r2.getName()
                java.lang.String[] r1 = new java.lang.String[]{r1}
                java.util.Set r1 = p042bi.L.t(r1)
                r0.f12245c = r1
                return
        }

        public final W a() {
                r41 = this;
                r0 = r41
                M5.E r1 = r0.b()
                U5.z r2 = r0.f12244b
                M5.e r2 = r2.f22178j
                boolean r3 = r2.a()
                r4 = 1
                r5 = 0
                if (r3 != 0) goto L21
                boolean r3 = r2.f12259e
                if (r3 != 0) goto L21
                boolean r3 = r2.f12257c
                if (r3 != 0) goto L21
                boolean r2 = r2.f12258d
                if (r2 == 0) goto L1f
                goto L21
            L1f:
                r2 = r5
                goto L22
            L21:
                r2 = r4
            L22:
                U5.z r3 = r0.f12244b
                boolean r6 = r3.f22184q
                if (r6 == 0) goto L43
                if (r2 != 0) goto L3b
                long r6 = r3.f22175g
                r8 = 0
                int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r2 > 0) goto L33
                goto L43
            L33:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Expedited jobs cannot be delayed"
                r0.<init>(r1)
                throw r0
            L3b:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Expedited jobs only support network and storage constraints"
                r0.<init>(r1)
                throw r0
            L43:
                java.lang.String r2 = r3.f22190x
                r6 = 127(0x7f, float:1.78E-43)
                if (r2 != 0) goto L77
                java.lang.String r2 = r3.f22171c
                java.lang.String r7 = "."
                java.lang.String[] r7 = new java.lang.String[]{r7}
                r8 = 6
                java.util.List r2 = Gj.A.a0(r2, r7, r8)
                int r7 = r2.size()
                if (r7 != r4) goto L63
                java.lang.Object r2 = r2.get(r5)
                java.lang.String r2 = (java.lang.String) r2
                goto L69
            L63:
                java.lang.Object r2 = p042bi.v.l0(r2)
                java.lang.String r2 = (java.lang.String) r2
            L69:
                int r4 = r2.length()
                if (r4 > r6) goto L70
                goto L74
            L70:
                java.lang.String r2 = Gj.B.q0(r6, r2)
            L74:
                r3.f22190x = r2
                goto L85
            L77:
                int r3 = r2.length()
                if (r3 <= r6) goto L85
                U5.z r3 = r0.f12244b
                java.lang.String r2 = Gj.B.q0(r6, r2)
                r3.f22190x = r2
            L85:
                java.util.UUID r2 = java.util.UUID.randomUUID()
                java.lang.String r3 = "randomUUID(...)"
                kotlin.jvm.internal.l.f(r2, r3)
                r0.f12243a = r2
                U5.z r4 = new U5.z
                java.lang.String r5 = r2.toString()
                java.lang.String r2 = "toString(...)"
                kotlin.jvm.internal.l.f(r5, r2)
                U5.z r2 = r0.f12244b
                java.lang.String r3 = "other"
                kotlin.jvm.internal.l.g(r2, r3)
                M5.C$b r6 = r2.f22170b
                androidx.work.b r9 = new androidx.work.b
                androidx.work.b r3 = r2.f22173e
                r9.<init>(r3)
                androidx.work.b r10 = new androidx.work.b
                androidx.work.b r3 = r2.f22174f
                r10.<init>(r3)
                long r11 = r2.f22175g
                long r13 = r2.f22176h
                long r7 = r2.f22177i
                M5.e r3 = new M5.e
                M5.e r15 = r2.f22178j
                r3.<init>(r15)
                r17 = r3
                r15 = r4
                long r3 = r2.f22181n
                r38 = r1
                boolean r1 = r2.f22184q
                r22 = r3
                long r3 = r2.f22188u
                r28 = r1
                int r1 = r2.f22189v
                r33 = r1
                java.lang.String r1 = r2.f22190x
                r35 = r1
                java.lang.Boolean r1 = r2.f22191y
                r31 = r3
                r4 = r15
                r15 = r7
                java.lang.String r7 = r2.f22171c
                java.lang.String r8 = r2.f22172d
                int r3 = r2.f22179k
                r36 = r1
                M5.a r1 = r2.l
                r19 = r3
                r18 = r4
                long r3 = r2.f22180m
                r20 = r3
                long r3 = r2.f22182o
                r24 = r3
                long r3 = r2.f22183p
                r26 = r1
                M5.A r1 = r2.f22185r
                r29 = r1
                int r1 = r2.f22186s
                int r2 = r2.w
                r37 = 524288(0x80000, float:7.34684E-40)
                r39 = r3
                r4 = r18
                r18 = r19
                r19 = r26
                r26 = r39
                r30 = r1
                r34 = r2
                r4.<init>(r5, r6, r7, r8, r9, r10, r11, r13, r15, r17, r18, r19, r20, r22, r24, r26, r28, r29, r30, r31, r33, r34, r35, r36, r37)
                r0.f12244b = r4
                return r38
        }

        public abstract W b();

        public abstract B c();

        public final B d(long r3, java.util.concurrent.TimeUnit r5) {
                r2 = this;
                java.lang.String r0 = "timeUnit"
                kotlin.jvm.internal.l.g(r5, r0)
                U5.z r0 = r2.f12244b
                long r3 = r5.toMillis(r3)
                r0.f22175g = r3
                r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                long r0 = java.lang.System.currentTimeMillis()
                long r3 = r3 - r0
                U5.z r5 = r2.f12244b
                long r0 = r5.f22175g
                int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r3 <= 0) goto L24
                M5.E$a r2 = r2.c()
                return r2
            L24:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "The given initial delay is too large and will cause an overflow!"
                r2.<init>(r3)
                throw r2
        }
    }

    public E(java.util.UUID r2, U5.z r3, java.util.Set<java.lang.String> r4) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "workSpec"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "tags"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f12240a = r2
            r1.f12241b = r3
            r1.f12242c = r4
            return
    }
}
