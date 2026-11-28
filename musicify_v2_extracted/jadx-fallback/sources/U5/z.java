package U5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final A3.f f22168z = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f22169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public M5.C.b f22170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f22171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f22172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.work.b f22173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.work.b f22174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f22175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f22176h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f22177i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public M5.C1645e f22178j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f22179k;
    public final M5.EnumC1641a l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f22180m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f22181n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f22182o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f22183p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f22184q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final M5.A f22185r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f22186s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f22187t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f22188u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f22189v;
    public final int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f22190x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final java.lang.Boolean f22191y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static long a(boolean r3, int r4, M5.EnumC1641a r5, long r6, long r8, int r10, boolean r11, long r12, long r14, long r16, long r18) {
                java.lang.String r0 = "backoffPolicy"
                kotlin.jvm.internal.l.g(r5, r0)
                r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r2 = (r18 > r0 ? 1 : (r18 == r0 ? 0 : -1))
                if (r2 == 0) goto L1d
                if (r11 == 0) goto L1d
                if (r10 != 0) goto L13
                goto L1c
            L13:
                r3 = 900000(0xdbba0, double:4.44659E-318)
                long r8 = r8 + r3
                int r3 = (r18 > r8 ? 1 : (r18 == r8 ? 0 : -1))
                if (r3 >= 0) goto L1c
                return r8
            L1c:
                return r18
            L1d:
                if (r3 == 0) goto L38
                M5.a r3 = M5.EnumC1641a.LINEAR
                if (r5 != r3) goto L26
                long r3 = (long) r4
                long r6 = r6 * r3
                goto L2e
            L26:
                float r3 = (float) r6
                int r4 = r4 + (-1)
                float r3 = java.lang.Math.scalb(r3, r4)
                long r6 = (long) r3
            L2e:
                r3 = 18000000(0x112a880, double:8.8931816E-317)
                int r5 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r5 <= 0) goto L36
                r6 = r3
            L36:
                long r8 = r8 + r6
                return r8
            L38:
                if (r11 == 0) goto L4b
                if (r10 != 0) goto L3e
                long r8 = r8 + r12
                goto L40
            L3e:
                long r8 = r8 + r16
            L40:
                int r3 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                if (r3 == 0) goto L4a
                if (r10 != 0) goto L4a
                long r3 = r16 - r14
                long r3 = r3 + r8
                return r3
            L4a:
                return r8
            L4b:
                r3 = -1
                int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
                if (r3 != 0) goto L52
                return r0
            L52:
                long r8 = r8 + r12
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f22192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public M5.C.b f22193b;

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof U5.z.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                U5.z$b r5 = (U5.z.b) r5
                java.lang.String r1 = r5.f22192a
                java.lang.String r3 = r4.f22192a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                M5.C$b r4 = r4.f22193b
                M5.C$b r5 = r5.f22193b
                if (r4 == r5) goto L1e
                return r2
            L1e:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                java.lang.String r0 = r1.f22192a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                M5.C$b r1 = r1.f22193b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "IdAndState(id="
                r0.<init>(r1)
                java.lang.String r1 = r2.f22192a
                r0.append(r1)
                java.lang.String r1 = ", state="
                r0.append(r1)
                M5.C$b r2 = r2.f22193b
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f22194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final M5.C.b f22195b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.work.b f22196c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f22197d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f22198e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f22199f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final M5.C1645e f22200g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f22201h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final M5.EnumC1641a f22202i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f22203j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final long f22204k;
        public final int l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f22205m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final long f22206n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f22207o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final java.util.List<java.lang.String> f22208p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final java.util.List<androidx.work.b> f22209q;

        public c(java.lang.String r2, M5.C.b r3, androidx.work.b r4, long r5, long r7, long r9, M5.C1645e r11, int r12, M5.EnumC1641a r13, long r14, long r16, int r18, int r19, long r20, int r22, java.util.List<java.lang.String> r23, java.util.List<androidx.work.b> r24) {
                r1 = this;
                java.lang.String r0 = "id"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "state"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "output"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "backoffPolicy"
                kotlin.jvm.internal.l.g(r13, r0)
                r1.<init>()
                r1.f22194a = r2
                r1.f22195b = r3
                r1.f22196c = r4
                r1.f22197d = r5
                r1.f22198e = r7
                r1.f22199f = r9
                r1.f22200g = r11
                r1.f22201h = r12
                r1.f22202i = r13
                r2 = r14
                r1.f22203j = r2
                r2 = r16
                r1.f22204k = r2
                r2 = r18
                r1.l = r2
                r2 = r19
                r1.f22205m = r2
                r2 = r20
                r1.f22206n = r2
                r2 = r22
                r1.f22207o = r2
                r2 = r23
                r1.f22208p = r2
                r2 = r24
                r1.f22209q = r2
                return
        }

        public final boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof U5.z.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                U5.z$c r8 = (U5.z.c) r8
                java.lang.String r1 = r8.f22194a
                java.lang.String r3 = r7.f22194a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                M5.C$b r1 = r7.f22195b
                M5.C$b r3 = r8.f22195b
                if (r1 == r3) goto L1e
                return r2
            L1e:
                androidx.work.b r1 = r7.f22196c
                androidx.work.b r3 = r8.f22196c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L29
                return r2
            L29:
                long r3 = r7.f22197d
                long r5 = r8.f22197d
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L32
                return r2
            L32:
                long r3 = r7.f22198e
                long r5 = r8.f22198e
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L3b
                return r2
            L3b:
                long r3 = r7.f22199f
                long r5 = r8.f22199f
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L44
                return r2
            L44:
                M5.e r1 = r7.f22200g
                M5.e r3 = r8.f22200g
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L4f
                return r2
            L4f:
                int r1 = r7.f22201h
                int r3 = r8.f22201h
                if (r1 == r3) goto L56
                return r2
            L56:
                M5.a r1 = r7.f22202i
                M5.a r3 = r8.f22202i
                if (r1 == r3) goto L5d
                return r2
            L5d:
                long r3 = r7.f22203j
                long r5 = r8.f22203j
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L66
                return r2
            L66:
                long r3 = r7.f22204k
                long r5 = r8.f22204k
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L6f
                return r2
            L6f:
                int r1 = r7.l
                int r3 = r8.l
                if (r1 == r3) goto L76
                return r2
            L76:
                int r1 = r7.f22205m
                int r3 = r8.f22205m
                if (r1 == r3) goto L7d
                return r2
            L7d:
                long r3 = r7.f22206n
                long r5 = r8.f22206n
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L86
                return r2
            L86:
                int r1 = r7.f22207o
                int r3 = r8.f22207o
                if (r1 == r3) goto L8d
                return r2
            L8d:
                java.util.List<java.lang.String> r1 = r7.f22208p
                java.util.List<java.lang.String> r3 = r8.f22208p
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L98
                return r2
            L98:
                java.util.List<androidx.work.b> r7 = r7.f22209q
                java.util.List<androidx.work.b> r8 = r8.f22209q
                boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
                if (r7 != 0) goto La3
                return r2
            La3:
                return r0
        }

        public final int hashCode() {
                r5 = this;
                java.lang.String r0 = r5.f22194a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                M5.C$b r2 = r5.f22195b
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                androidx.work.b r0 = r5.f22196c
                int r0 = r0.hashCode()
                int r0 = r0 + r2
                int r0 = r0 * r1
                long r2 = r5.f22197d
                int r0 = F9.h.b(r0, r1, r2)
                long r2 = r5.f22198e
                int r0 = F9.h.b(r0, r1, r2)
                long r2 = r5.f22199f
                int r0 = F9.h.b(r0, r1, r2)
                M5.e r2 = r5.f22200g
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                int r0 = r5.f22201h
                int r0 = I.W.a(r0, r2, r1)
                M5.a r2 = r5.f22202i
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                long r3 = r5.f22203j
                int r0 = F9.h.b(r2, r1, r3)
                long r2 = r5.f22204k
                int r0 = F9.h.b(r0, r1, r2)
                int r2 = r5.l
                int r0 = I.W.a(r2, r0, r1)
                int r2 = r5.f22205m
                int r0 = I.W.a(r2, r0, r1)
                long r2 = r5.f22206n
                int r0 = F9.h.b(r0, r1, r2)
                int r2 = r5.f22207o
                int r0 = I.W.a(r2, r0, r1)
                java.util.List<java.lang.String> r2 = r5.f22208p
                int r0 = F9.i.d(r0, r1, r2)
                java.util.List<androidx.work.b> r5 = r5.f22209q
                int r5 = r5.hashCode()
                int r5 = r5 + r0
                return r5
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "WorkInfoPojo(id="
                r0.<init>(r1)
                java.lang.String r1 = r3.f22194a
                r0.append(r1)
                java.lang.String r1 = ", state="
                r0.append(r1)
                M5.C$b r1 = r3.f22195b
                r0.append(r1)
                java.lang.String r1 = ", output="
                r0.append(r1)
                androidx.work.b r1 = r3.f22196c
                r0.append(r1)
                java.lang.String r1 = ", initialDelay="
                r0.append(r1)
                long r1 = r3.f22197d
                r0.append(r1)
                java.lang.String r1 = ", intervalDuration="
                r0.append(r1)
                long r1 = r3.f22198e
                r0.append(r1)
                java.lang.String r1 = ", flexDuration="
                r0.append(r1)
                long r1 = r3.f22199f
                r0.append(r1)
                java.lang.String r1 = ", constraints="
                r0.append(r1)
                M5.e r1 = r3.f22200g
                r0.append(r1)
                java.lang.String r1 = ", runAttemptCount="
                r0.append(r1)
                int r1 = r3.f22201h
                r0.append(r1)
                java.lang.String r1 = ", backoffPolicy="
                r0.append(r1)
                M5.a r1 = r3.f22202i
                r0.append(r1)
                java.lang.String r1 = ", backoffDelayDuration="
                r0.append(r1)
                long r1 = r3.f22203j
                r0.append(r1)
                java.lang.String r1 = ", lastEnqueueTime="
                r0.append(r1)
                long r1 = r3.f22204k
                r0.append(r1)
                java.lang.String r1 = ", periodCount="
                r0.append(r1)
                int r1 = r3.l
                r0.append(r1)
                java.lang.String r1 = ", generation="
                r0.append(r1)
                int r1 = r3.f22205m
                r0.append(r1)
                java.lang.String r1 = ", nextScheduleTimeOverride="
                r0.append(r1)
                long r1 = r3.f22206n
                r0.append(r1)
                java.lang.String r1 = ", stopReason="
                r0.append(r1)
                int r1 = r3.f22207o
                r0.append(r1)
                java.lang.String r1 = ", tags="
                r0.append(r1)
                java.util.List<java.lang.String> r1 = r3.f22208p
                r0.append(r1)
                java.lang.String r1 = ", progress="
                r0.append(r1)
                java.util.List<androidx.work.b> r3 = r3.f22209q
                r0.append(r3)
                r3 = 41
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    static {
            java.lang.String r0 = "WorkSpec"
            java.lang.String r0 = M5.r.b(r0)
            java.lang.String r1 = "tagWithPrefix(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            A3.f r0 = new A3.f
            r1 = 3
            r0.<init>(r1)
            U5.z.f22168z = r0
            return
    }

    public z(java.lang.String r5, M5.C.b r6, java.lang.String r7, java.lang.String r8, androidx.work.b r9, androidx.work.b r10, long r11, long r13, long r15, M5.C1645e r17, int r18, M5.EnumC1641a r19, long r20, long r22, long r24, long r26, boolean r28, M5.A r29, int r30, int r31, long r32, int r34, int r35, java.lang.String r36, java.lang.Boolean r37) {
            r4 = this;
            r0 = r17
            r1 = r19
            r2 = r29
            java.lang.String r3 = "id"
            kotlin.jvm.internal.l.g(r5, r3)
            java.lang.String r3 = "state"
            kotlin.jvm.internal.l.g(r6, r3)
            java.lang.String r3 = "workerClassName"
            kotlin.jvm.internal.l.g(r7, r3)
            java.lang.String r3 = "inputMergerClassName"
            kotlin.jvm.internal.l.g(r8, r3)
            java.lang.String r3 = "input"
            kotlin.jvm.internal.l.g(r9, r3)
            java.lang.String r3 = "output"
            kotlin.jvm.internal.l.g(r10, r3)
            java.lang.String r3 = "constraints"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r3 = "backoffPolicy"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "outOfQuotaPolicy"
            kotlin.jvm.internal.l.g(r2, r3)
            r4.<init>()
            r4.f22169a = r5
            r4.f22170b = r6
            r4.f22171c = r7
            r4.f22172d = r8
            r4.f22173e = r9
            r4.f22174f = r10
            r4.f22175g = r11
            r4.f22176h = r13
            r5 = r15
            r4.f22177i = r5
            r4.f22178j = r0
            r5 = r18
            r4.f22179k = r5
            r4.l = r1
            r5 = r20
            r4.f22180m = r5
            r5 = r22
            r4.f22181n = r5
            r5 = r24
            r4.f22182o = r5
            r5 = r26
            r4.f22183p = r5
            r5 = r28
            r4.f22184q = r5
            r4.f22185r = r2
            r5 = r30
            r4.f22186s = r5
            r5 = r31
            r4.f22187t = r5
            r5 = r32
            r4.f22188u = r5
            r5 = r34
            r4.f22189v = r5
            r5 = r35
            r4.w = r5
            r5 = r36
            r4.f22190x = r5
            r5 = r37
            r4.f22191y = r5
            return
    }

    public /* synthetic */ z(java.lang.String r37, M5.C.b r38, java.lang.String r39, java.lang.String r40, androidx.work.b r41, androidx.work.b r42, long r43, long r45, long r47, M5.C1645e r49, int r50, M5.EnumC1641a r51, long r52, long r54, long r56, long r58, boolean r60, M5.A r61, int r62, long r63, int r65, int r66, java.lang.String r67, java.lang.Boolean r68, int r69) {
            r36 = this;
            r0 = r69
            r1 = r0 & 2
            if (r1 == 0) goto La
            M5.C$b r1 = M5.C.b.ENQUEUED
            r4 = r1
            goto Lc
        La:
            r4 = r38
        Lc:
            r1 = r0 & 8
            if (r1 == 0) goto L18
            java.lang.Class<androidx.work.OverwritingInputMerger> r1 = androidx.work.OverwritingInputMerger.class
            java.lang.String r1 = r1.getName()
            r6 = r1
            goto L1a
        L18:
            r6 = r40
        L1a:
            r1 = r0 & 16
            if (r1 == 0) goto L22
            androidx.work.b r1 = androidx.work.b.f34062b
            r7 = r1
            goto L24
        L22:
            r7 = r41
        L24:
            r1 = r0 & 32
            if (r1 == 0) goto L2c
            androidx.work.b r1 = androidx.work.b.f34062b
            r8 = r1
            goto L2e
        L2c:
            r8 = r42
        L2e:
            r1 = r0 & 64
            r2 = 0
            if (r1 == 0) goto L36
            r9 = r2
            goto L38
        L36:
            r9 = r43
        L38:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L3e
            r11 = r2
            goto L40
        L3e:
            r11 = r45
        L40:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L46
            r13 = r2
            goto L48
        L46:
            r13 = r47
        L48:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L50
            M5.e r1 = M5.C1645e.f12254j
            r15 = r1
            goto L52
        L50:
            r15 = r49
        L52:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            r5 = 0
            if (r1 == 0) goto L5a
            r16 = r5
            goto L5c
        L5a:
            r16 = r50
        L5c:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L65
            M5.a r1 = M5.EnumC1641a.EXPONENTIAL
            r17 = r1
            goto L67
        L65:
            r17 = r51
        L67:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L6e
            r18 = 30000(0x7530, double:1.4822E-319)
            goto L70
        L6e:
            r18 = r52
        L70:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            r20 = -1
            if (r1 == 0) goto L79
            r22 = r20
            goto L7b
        L79:
            r22 = r54
        L7b:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L80
            goto L82
        L80:
            r2 = r56
        L82:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L8b
            r24 = r20
            goto L8d
        L8b:
            r24 = r58
        L8d:
            r1 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L95
            r26 = r5
            goto L97
        L95:
            r26 = r60
        L97:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto La1
            M5.A r1 = M5.A.RUN_AS_NON_EXPEDITED_WORK_REQUEST
            r27 = r1
            goto La3
        La1:
            r27 = r61
        La3:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto Lab
            r28 = r5
            goto Lad
        Lab:
            r28 = r62
        Lad:
            r1 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r0
            if (r1 == 0) goto Lba
            r20 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r30 = r20
            goto Lbc
        Lba:
            r30 = r63
        Lbc:
            r1 = 2097152(0x200000, float:2.938736E-39)
            r1 = r1 & r0
            if (r1 == 0) goto Lc4
            r32 = r5
            goto Lc6
        Lc4:
            r32 = r65
        Lc6:
            r1 = 4194304(0x400000, float:5.877472E-39)
            r1 = r1 & r0
            if (r1 == 0) goto Ld0
            r1 = -256(0xffffffffffffff00, float:NaN)
            r33 = r1
            goto Ld2
        Ld0:
            r33 = r66
        Ld2:
            r1 = 8388608(0x800000, float:1.1754944E-38)
            r1 = r1 & r0
            if (r1 == 0) goto Ldb
            r1 = 0
            r34 = r1
            goto Ldd
        Ldb:
            r34 = r67
        Ldd:
            r1 = 16777216(0x1000000, float:2.3509887E-38)
            r0 = r0 & r1
            if (r0 == 0) goto Le7
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r35 = r0
            goto Le9
        Le7:
            r35 = r68
        Le9:
            r29 = 0
            r5 = r39
            r20 = r22
            r22 = r2
            r2 = r36
            r3 = r37
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r11, r13, r15, r16, r17, r18, r20, r22, r24, r26, r27, r28, r29, r30, r32, r33, r34, r35)
            return
    }

    public static U5.z b(U5.z r37, java.lang.String r38, M5.C.b r39, java.lang.String r40, androidx.work.b r41, int r42, long r43, int r45, int r46, long r47, int r49, int r50) {
            r0 = r37
            r1 = r50
            r2 = r1 & 1
            if (r2 == 0) goto Lc
            java.lang.String r2 = r0.f22169a
            r4 = r2
            goto Le
        Lc:
            r4 = r38
        Le:
            r2 = r1 & 2
            if (r2 == 0) goto L16
            M5.C$b r2 = r0.f22170b
            r5 = r2
            goto L18
        L16:
            r5 = r39
        L18:
            r2 = r1 & 4
            if (r2 == 0) goto L20
            java.lang.String r2 = r0.f22171c
            r6 = r2
            goto L22
        L20:
            r6 = r40
        L22:
            java.lang.String r7 = r0.f22172d
            r2 = r1 & 16
            if (r2 == 0) goto L2c
            androidx.work.b r2 = r0.f22173e
            r8 = r2
            goto L2e
        L2c:
            r8 = r41
        L2e:
            androidx.work.b r9 = r0.f22174f
            long r10 = r0.f22175g
            long r12 = r0.f22176h
            long r14 = r0.f22177i
            M5.e r2 = r0.f22178j
            r3 = r1 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L41
            int r3 = r0.f22179k
            r17 = r3
            goto L43
        L41:
            r17 = r42
        L43:
            M5.a r3 = r0.l
            r18 = r10
            long r10 = r0.f22180m
            r20 = r10
            r10 = r1 & 8192(0x2000, float:1.148E-41)
            if (r10 == 0) goto L54
            long r10 = r0.f22181n
            r38 = r10
            goto L56
        L54:
            r38 = r43
        L56:
            long r10 = r0.f22182o
            r23 = r10
            long r10 = r0.f22183p
            boolean r1 = r0.f22184q
            r27 = r1
            M5.A r1 = r0.f22185r
            r16 = 262144(0x40000, float:3.67342E-40)
            r16 = r50 & r16
            r25 = r10
            if (r16 == 0) goto L6f
            int r10 = r0.f22186s
            r29 = r10
            goto L71
        L6f:
            r29 = r45
        L71:
            r10 = 524288(0x80000, float:7.34684E-40)
            r10 = r50 & r10
            if (r10 == 0) goto L7c
            int r10 = r0.f22187t
            r30 = r10
            goto L7e
        L7c:
            r30 = r46
        L7e:
            r10 = 1048576(0x100000, float:1.469368E-39)
            r10 = r50 & r10
            if (r10 == 0) goto L89
            long r10 = r0.f22188u
            r31 = r10
            goto L8b
        L89:
            r31 = r47
        L8b:
            r10 = 2097152(0x200000, float:2.938736E-39)
            r10 = r50 & r10
            if (r10 == 0) goto L96
            int r10 = r0.f22189v
            r33 = r10
            goto L98
        L96:
            r33 = r49
        L98:
            int r10 = r0.w
            java.lang.String r11 = r0.f22190x
            r34 = r10
            java.lang.Boolean r10 = r0.f22191y
            r0.getClass()
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "workerClassName"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "inputMergerClassName"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "output"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "constraints"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "backoffPolicy"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "outOfQuotaPolicy"
            kotlin.jvm.internal.l.g(r1, r0)
            r36 = r10
            r35 = r11
            r10 = r18
            r18 = r3
            U5.z r3 = new U5.z
            r28 = r1
            r16 = r2
            r19 = r20
            r21 = r38
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r12, r14, r16, r17, r18, r19, r21, r23, r25, r27, r28, r29, r30, r31, r33, r34, r35, r36)
            return r3
    }

    public final long a() {
            r19 = this;
            r0 = r19
            M5.C$b r1 = r0.f22170b
            M5.C$b r2 = M5.C.b.ENQUEUED
            if (r1 != r2) goto Lf
            int r1 = r0.f22179k
            if (r1 <= 0) goto Lf
            r1 = 1
        Ld:
            r2 = r1
            goto L11
        Lf:
            r1 = 0
            goto Ld
        L11:
            long r7 = r0.f22181n
            boolean r10 = r0.c()
            long r11 = r0.f22175g
            long r13 = r0.f22177i
            long r3 = r0.f22176h
            long r5 = r0.f22188u
            r15 = r3
            int r3 = r0.f22179k
            M5.a r4 = r0.l
            r17 = r5
            long r5 = r0.f22180m
            int r9 = r0.f22186s
            long r0 = U5.z.a.a(r2, r3, r4, r5, r7, r9, r10, r11, r13, r15, r17)
            return r0
    }

    public final boolean c() {
            r4 = this;
            long r0 = r4.f22176h
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto La
            r4 = 1
            return r4
        La:
            r4 = 0
            return r4
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof U5.z
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            U5.z r8 = (U5.z) r8
            java.lang.String r1 = r8.f22169a
            java.lang.String r3 = r7.f22169a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            M5.C$b r1 = r7.f22170b
            M5.C$b r3 = r8.f22170b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            java.lang.String r1 = r7.f22171c
            java.lang.String r3 = r8.f22171c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            java.lang.String r1 = r7.f22172d
            java.lang.String r3 = r8.f22172d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L34
            return r2
        L34:
            androidx.work.b r1 = r7.f22173e
            androidx.work.b r3 = r8.f22173e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L3f
            return r2
        L3f:
            androidx.work.b r1 = r7.f22174f
            androidx.work.b r3 = r8.f22174f
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4a
            return r2
        L4a:
            long r3 = r7.f22175g
            long r5 = r8.f22175g
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L53
            return r2
        L53:
            long r3 = r7.f22176h
            long r5 = r8.f22176h
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L5c
            return r2
        L5c:
            long r3 = r7.f22177i
            long r5 = r8.f22177i
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L65
            return r2
        L65:
            M5.e r1 = r7.f22178j
            M5.e r3 = r8.f22178j
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L70
            return r2
        L70:
            int r1 = r7.f22179k
            int r3 = r8.f22179k
            if (r1 == r3) goto L77
            return r2
        L77:
            M5.a r1 = r7.l
            M5.a r3 = r8.l
            if (r1 == r3) goto L7e
            return r2
        L7e:
            long r3 = r7.f22180m
            long r5 = r8.f22180m
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L87
            return r2
        L87:
            long r3 = r7.f22181n
            long r5 = r8.f22181n
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L90
            return r2
        L90:
            long r3 = r7.f22182o
            long r5 = r8.f22182o
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L99
            return r2
        L99:
            long r3 = r7.f22183p
            long r5 = r8.f22183p
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto La2
            return r2
        La2:
            boolean r1 = r7.f22184q
            boolean r3 = r8.f22184q
            if (r1 == r3) goto La9
            return r2
        La9:
            M5.A r1 = r7.f22185r
            M5.A r3 = r8.f22185r
            if (r1 == r3) goto Lb0
            return r2
        Lb0:
            int r1 = r7.f22186s
            int r3 = r8.f22186s
            if (r1 == r3) goto Lb7
            return r2
        Lb7:
            int r1 = r7.f22187t
            int r3 = r8.f22187t
            if (r1 == r3) goto Lbe
            return r2
        Lbe:
            long r3 = r7.f22188u
            long r5 = r8.f22188u
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto Lc7
            return r2
        Lc7:
            int r1 = r7.f22189v
            int r3 = r8.f22189v
            if (r1 == r3) goto Lce
            return r2
        Lce:
            int r1 = r7.w
            int r3 = r8.w
            if (r1 == r3) goto Ld5
            return r2
        Ld5:
            java.lang.String r1 = r7.f22190x
            java.lang.String r3 = r8.f22190x
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto Le0
            return r2
        Le0:
            java.lang.Boolean r7 = r7.f22191y
            java.lang.Boolean r8 = r8.f22191y
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto Leb
            return r2
        Leb:
            return r0
    }

    public final int hashCode() {
            r5 = this;
            java.lang.String r0 = r5.f22169a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            M5.C$b r2 = r5.f22170b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            java.lang.String r0 = r5.f22171c
            int r0 = J3.C.a(r2, r1, r0)
            java.lang.String r2 = r5.f22172d
            int r0 = J3.C.a(r0, r1, r2)
            androidx.work.b r2 = r5.f22173e
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            androidx.work.b r0 = r5.f22174f
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            long r2 = r5.f22175g
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r5.f22176h
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r5.f22177i
            int r0 = F9.h.b(r0, r1, r2)
            M5.e r2 = r5.f22178j
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            int r0 = r5.f22179k
            int r0 = I.W.a(r0, r2, r1)
            M5.a r2 = r5.l
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            long r3 = r5.f22180m
            int r0 = F9.h.b(r2, r1, r3)
            long r2 = r5.f22181n
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r5.f22182o
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r5.f22183p
            int r0 = F9.h.b(r0, r1, r2)
            boolean r2 = r5.f22184q
            int r0 = F9.j.b(r0, r1, r2)
            M5.A r2 = r5.f22185r
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            int r0 = r5.f22186s
            int r0 = I.W.a(r0, r2, r1)
            int r2 = r5.f22187t
            int r0 = I.W.a(r2, r0, r1)
            long r2 = r5.f22188u
            int r0 = F9.h.b(r0, r1, r2)
            int r2 = r5.f22189v
            int r0 = I.W.a(r2, r0, r1)
            int r2 = r5.w
            int r0 = I.W.a(r2, r0, r1)
            java.lang.String r2 = r5.f22190x
            r3 = 0
            if (r2 != 0) goto La0
            r2 = r3
            goto La4
        La0:
            int r2 = r2.hashCode()
        La4:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.Boolean r5 = r5.f22191y
            if (r5 != 0) goto Lab
            goto Laf
        Lab:
            int r3 = r5.hashCode()
        Laf:
            int r0 = r0 + r3
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "{WorkSpec: "
            r0.<init>(r1)
            java.lang.String r2 = r2.f22169a
            r1 = 125(0x7d, float:1.75E-43)
            java.lang.String r2 = H.C1151a.f(r0, r2, r1)
            return r2
    }
}
