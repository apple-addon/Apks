package M5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.UUID f12227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M5.C.b f12228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashSet f12229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.work.b f12230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.work.b f12231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final M5.C1645e f12234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f12235i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final M5.C.a f12236j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f12237k;
    public final int l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f12238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f12239b;

        public a(long r1, long r3) {
                r0 = this;
                r0.<init>()
                r0.f12238a = r1
                r0.f12239b = r3
                return
        }

        public final boolean equals(java.lang.Object r7) {
                r6 = this;
                r0 = 1
                if (r6 != r7) goto L4
                return r0
            L4:
                r1 = 0
                if (r7 == 0) goto L27
                java.lang.Class r2 = r7.getClass()
                java.lang.Class<M5.C$a> r3 = M5.C.a.class
                boolean r2 = r3.equals(r2)
                if (r2 != 0) goto L14
                goto L27
            L14:
                M5.C$a r7 = (M5.C.a) r7
                long r2 = r7.f12238a
                long r4 = r6.f12238a
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto L27
                long r2 = r7.f12239b
                long r6 = r6.f12239b
                int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r6 != 0) goto L27
                return r0
            L27:
                return r1
        }

        public final int hashCode() {
                r3 = this;
                long r0 = r3.f12238a
                int r0 = java.lang.Long.hashCode(r0)
                int r0 = r0 * 31
                long r1 = r3.f12239b
                int r3 = java.lang.Long.hashCode(r1)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PeriodicityInfo{repeatIntervalMillis="
                r0.<init>(r1)
                long r1 = r3.f12238a
                r0.append(r1)
                java.lang.String r1 = ", flexIntervalMillis="
                r0.append(r1)
                long r1 = r3.f12239b
                r0.append(r1)
                r3 = 125(0x7d, float:1.75E-43)
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<M5.C.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ M5.C.b[] $VALUES = null;
        public static final M5.C.b BLOCKED = null;
        public static final M5.C.b CANCELLED = null;
        public static final M5.C.b ENQUEUED = null;
        public static final M5.C.b FAILED = null;
        public static final M5.C.b RUNNING = null;
        public static final M5.C.b SUCCEEDED = null;

        static {
                M5.C$b r0 = new M5.C$b
                java.lang.String r1 = "ENQUEUED"
                r2 = 0
                r0.<init>(r1, r2)
                M5.C.b.ENQUEUED = r0
                M5.C$b r1 = new M5.C$b
                java.lang.String r2 = "RUNNING"
                r3 = 1
                r1.<init>(r2, r3)
                M5.C.b.RUNNING = r1
                M5.C$b r2 = new M5.C$b
                java.lang.String r3 = "SUCCEEDED"
                r4 = 2
                r2.<init>(r3, r4)
                M5.C.b.SUCCEEDED = r2
                M5.C$b r3 = new M5.C$b
                java.lang.String r4 = "FAILED"
                r5 = 3
                r3.<init>(r4, r5)
                M5.C.b.FAILED = r3
                M5.C$b r4 = new M5.C$b
                java.lang.String r5 = "BLOCKED"
                r6 = 4
                r4.<init>(r5, r6)
                M5.C.b.BLOCKED = r4
                M5.C$b r5 = new M5.C$b
                java.lang.String r6 = "CANCELLED"
                r7 = 5
                r5.<init>(r6, r7)
                M5.C.b.CANCELLED = r5
                M5.C$b[] r0 = new M5.C.b[]{r0, r1, r2, r3, r4, r5}
                M5.C.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                M5.C.b.$ENTRIES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static M5.C.b valueOf(java.lang.String r1) {
                java.lang.Class<M5.C$b> r0 = M5.C.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                M5.C$b r1 = (M5.C.b) r1
                return r1
        }

        public static M5.C.b[] values() {
                M5.C$b[] r0 = M5.C.b.$VALUES
                java.lang.Object r0 = r0.clone()
                M5.C$b[] r0 = (M5.C.b[]) r0
                return r0
        }

        public final boolean a() {
                r1 = this;
                M5.C$b r0 = M5.C.b.SUCCEEDED
                if (r1 == r0) goto Lf
                M5.C$b r0 = M5.C.b.FAILED
                if (r1 == r0) goto Lf
                M5.C$b r0 = M5.C.b.CANCELLED
                if (r1 != r0) goto Ld
                goto Lf
            Ld:
                r1 = 0
                return r1
            Lf:
                r1 = 1
                return r1
        }
    }

    public C(java.util.UUID r2, M5.C.b r3, java.util.HashSet r4, androidx.work.b r5, androidx.work.b r6, int r7, int r8, M5.C1645e r9, long r10, M5.C.a r12, long r13, int r15) {
            r1 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "outputData"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "progress"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.f12227a = r2
            r1.f12228b = r3
            r1.f12229c = r4
            r1.f12230d = r5
            r1.f12231e = r6
            r1.f12232f = r7
            r1.f12233g = r8
            r1.f12234h = r9
            r1.f12235i = r10
            r1.f12236j = r12
            r1.f12237k = r13
            r1.l = r15
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L4
            r4 = 1
            return r4
        L4:
            if (r5 == 0) goto L85
            java.lang.Class r0 = r5.getClass()
            java.lang.Class<M5.C> r1 = M5.C.class
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L14
            goto L85
        L14:
            M5.C r5 = (M5.C) r5
            int r0 = r4.f12232f
            int r1 = r5.f12232f
            if (r0 == r1) goto L1e
            goto L85
        L1e:
            int r0 = r4.f12233g
            int r1 = r5.f12233g
            if (r0 == r1) goto L25
            goto L85
        L25:
            java.util.UUID r0 = r4.f12227a
            java.util.UUID r1 = r5.f12227a
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L30
            goto L85
        L30:
            M5.C$b r0 = r4.f12228b
            M5.C$b r1 = r5.f12228b
            if (r0 == r1) goto L37
            goto L85
        L37:
            androidx.work.b r0 = r4.f12230d
            androidx.work.b r1 = r5.f12230d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L42
            goto L85
        L42:
            M5.e r0 = r4.f12234h
            M5.e r1 = r5.f12234h
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4d
            goto L85
        L4d:
            long r0 = r4.f12235i
            long r2 = r5.f12235i
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L56
            goto L85
        L56:
            M5.C$a r0 = r4.f12236j
            M5.C$a r1 = r5.f12236j
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L61
            goto L85
        L61:
            long r0 = r4.f12237k
            long r2 = r5.f12237k
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L6a
            goto L85
        L6a:
            int r0 = r4.l
            int r1 = r5.l
            if (r0 == r1) goto L71
            goto L85
        L71:
            java.util.HashSet r0 = r4.f12229c
            java.util.HashSet r1 = r5.f12229c
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L7c
            goto L85
        L7c:
            androidx.work.b r4 = r4.f12231e
            androidx.work.b r5 = r5.f12231e
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            return r4
        L85:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r5 = this;
            java.util.UUID r0 = r5.f12227a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            M5.C$b r2 = r5.f12228b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            androidx.work.b r0 = r5.f12230d
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.util.HashSet r2 = r5.f12229c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            androidx.work.b r0 = r5.f12231e
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            int r2 = r5.f12232f
            int r0 = r0 + r2
            int r0 = r0 * r1
            int r2 = r5.f12233g
            int r0 = r0 + r2
            int r0 = r0 * r1
            M5.e r2 = r5.f12234h
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            long r3 = r5.f12235i
            int r0 = F9.h.b(r2, r1, r3)
            M5.C$a r2 = r5.f12236j
            if (r2 == 0) goto L48
            int r2 = r2.hashCode()
            goto L49
        L48:
            r2 = 0
        L49:
            int r0 = r0 + r2
            int r0 = r0 * r1
            long r2 = r5.f12237k
            int r0 = F9.h.b(r0, r1, r2)
            int r5 = r5.l
            int r5 = java.lang.Integer.hashCode(r5)
            int r5 = r5 + r0
            return r5
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "WorkInfo{id='"
            r0.<init>(r1)
            java.util.UUID r1 = r3.f12227a
            r0.append(r1)
            java.lang.String r1 = "', state="
            r0.append(r1)
            M5.C$b r1 = r3.f12228b
            r0.append(r1)
            java.lang.String r1 = ", outputData="
            r0.append(r1)
            androidx.work.b r1 = r3.f12230d
            r0.append(r1)
            java.lang.String r1 = ", tags="
            r0.append(r1)
            java.util.HashSet r1 = r3.f12229c
            r0.append(r1)
            java.lang.String r1 = ", progress="
            r0.append(r1)
            androidx.work.b r1 = r3.f12231e
            r0.append(r1)
            java.lang.String r1 = ", runAttemptCount="
            r0.append(r1)
            int r1 = r3.f12232f
            r0.append(r1)
            java.lang.String r1 = ", generation="
            r0.append(r1)
            int r1 = r3.f12233g
            r0.append(r1)
            java.lang.String r1 = ", constraints="
            r0.append(r1)
            M5.e r1 = r3.f12234h
            r0.append(r1)
            java.lang.String r1 = ", initialDelayMillis="
            r0.append(r1)
            long r1 = r3.f12235i
            r0.append(r1)
            java.lang.String r1 = ", periodicityInfo="
            r0.append(r1)
            M5.C$a r1 = r3.f12236j
            r0.append(r1)
            java.lang.String r1 = ", nextScheduleTimeMillis="
            r0.append(r1)
            long r1 = r3.f12237k
            r0.append(r1)
            java.lang.String r1 = "}, stopReason="
            r0.append(r1)
            int r3 = r3.l
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
