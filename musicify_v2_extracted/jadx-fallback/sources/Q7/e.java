package Q7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q7.e.a f15698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f15699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f15701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f15702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.Float f15703f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f15704g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f15705h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.String f15706i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.String f15707j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.lang.String f15708k;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<Q7.e.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ Q7.e.a[] $VALUES = null;
        public static final Q7.e.a MLI_COMPLETION = null;
        public static final Q7.e.a MLI_CONNECTIVITY = null;
        public static final Q7.e.a MLI_INITIATE_IMPORT = null;
        public static final Q7.e.a MLI_PROGRESS_INDICATOR = null;

        static {
                Q7.e$a r0 = new Q7.e$a
                java.lang.String r1 = "MLI_INITIATE_IMPORT"
                r2 = 0
                r0.<init>(r1, r2)
                Q7.e.a.MLI_INITIATE_IMPORT = r0
                Q7.e$a r1 = new Q7.e$a
                java.lang.String r2 = "MLI_PROGRESS_INDICATOR"
                r3 = 1
                r1.<init>(r2, r3)
                Q7.e.a.MLI_PROGRESS_INDICATOR = r1
                Q7.e$a r2 = new Q7.e$a
                java.lang.String r3 = "MLI_CONNECTIVITY"
                r4 = 2
                r2.<init>(r3, r4)
                Q7.e.a.MLI_CONNECTIVITY = r2
                Q7.e$a r3 = new Q7.e$a
                java.lang.String r4 = "MLI_COMPLETION"
                r5 = 3
                r3.<init>(r4, r5)
                Q7.e.a.MLI_COMPLETION = r3
                Q7.e$a[] r0 = new Q7.e.a[]{r0, r1, r2, r3}
                Q7.e.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                Q7.e.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Q7.e.a valueOf(java.lang.String r1) {
                java.lang.Class<Q7.e$a> r0 = Q7.e.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Q7.e$a r1 = (Q7.e.a) r1
                return r1
        }

        public static Q7.e.a[] values() {
                Q7.e$a[] r0 = Q7.e.a.$VALUES
                java.lang.Object r0 = r0.clone()
                Q7.e$a[] r0 = (Q7.e.a[]) r0
                return r0
        }
    }

    static {
            return
    }

    public e() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public e(Q7.e.a r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.Float r8, p308oi.a r9, p308oi.a r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, int r14) {
            r3 = this;
            r0 = r14 & 4
            if (r0 == 0) goto L6
            r0 = 0
            goto L9
        L6:
            r0 = 2131232293(0x7f080625, float:1.8080691E38)
        L9:
            r1 = r14 & 8
            r2 = 0
            if (r1 == 0) goto Lf
            r6 = r2
        Lf:
            r1 = r14 & 16
            if (r1 == 0) goto L14
            r7 = r2
        L14:
            r1 = r14 & 32
            if (r1 == 0) goto L19
            r8 = r2
        L19:
            r1 = r14 & 64
            if (r1 == 0) goto L1e
            r9 = r2
        L1e:
            r1 = r14 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L23
            r10 = r2
        L23:
            r1 = r14 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L28
            r11 = r2
        L28:
            r1 = r14 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L2d
            r12 = r2
        L2d:
            r14 = r14 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L32
            r13 = r2
        L32:
            java.lang.String r14 = "type"
            kotlin.jvm.internal.l.g(r4, r14)
            r3.<init>()
            r3.f15698a = r4
            r3.f15699b = r5
            r3.f15700c = r0
            r3.f15701d = r6
            r3.f15702e = r7
            r3.f15703f = r8
            r3.f15704g = r9
            r3.f15705h = r10
            r3.f15706i = r11
            r3.f15707j = r12
            r3.f15708k = r13
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Q7.e
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Q7.e r5 = (Q7.e) r5
            Q7.e$a r1 = r5.f15698a
            Q7.e$a r3 = r4.f15698a
            if (r3 == r1) goto L13
            return r2
        L13:
            java.lang.String r1 = r4.f15699b
            java.lang.String r3 = r5.f15699b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            int r1 = r4.f15700c
            int r3 = r5.f15700c
            if (r1 == r3) goto L25
            return r2
        L25:
            java.lang.String r1 = r4.f15701d
            java.lang.String r3 = r5.f15701d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L30
            return r2
        L30:
            java.lang.String r1 = r4.f15702e
            java.lang.String r3 = r5.f15702e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L3b
            return r2
        L3b:
            java.lang.Float r1 = r4.f15703f
            java.lang.Float r3 = r5.f15703f
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L46
            return r2
        L46:
            oi.a<kotlin.Unit> r1 = r4.f15704g
            oi.a<kotlin.Unit> r3 = r5.f15704g
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L51
            return r2
        L51:
            oi.a<kotlin.Unit> r1 = r4.f15705h
            oi.a<kotlin.Unit> r3 = r5.f15705h
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L5c
            return r2
        L5c:
            java.lang.String r1 = r4.f15706i
            java.lang.String r3 = r5.f15706i
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L67
            return r2
        L67:
            java.lang.String r1 = r4.f15707j
            java.lang.String r3 = r5.f15707j
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L72
            return r2
        L72:
            java.lang.String r4 = r4.f15708k
            java.lang.String r5 = r5.f15708k
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L7d
            return r2
        L7d:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            Q7.e$a r0 = r4.f15698a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            r2 = 0
            java.lang.String r3 = r4.f15699b
            if (r3 != 0) goto L10
            r3 = r2
            goto L14
        L10:
            int r3 = r3.hashCode()
        L14:
            int r0 = r0 + r3
            int r0 = r0 * r1
            int r3 = r4.f15700c
            int r0 = I.W.a(r3, r0, r1)
            java.lang.String r3 = r4.f15701d
            if (r3 != 0) goto L22
            r3 = r2
            goto L26
        L22:
            int r3 = r3.hashCode()
        L26:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f15702e
            if (r3 != 0) goto L2e
            r3 = r2
            goto L32
        L2e:
            int r3 = r3.hashCode()
        L32:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.Float r3 = r4.f15703f
            if (r3 != 0) goto L3a
            r3 = r2
            goto L3e
        L3a:
            int r3 = r3.hashCode()
        L3e:
            int r0 = r0 + r3
            int r0 = r0 * r1
            oi.a<kotlin.Unit> r3 = r4.f15704g
            if (r3 != 0) goto L46
            r3 = r2
            goto L4a
        L46:
            int r3 = r3.hashCode()
        L4a:
            int r0 = r0 + r3
            int r0 = r0 * r1
            oi.a<kotlin.Unit> r3 = r4.f15705h
            if (r3 != 0) goto L52
            r3 = r2
            goto L56
        L52:
            int r3 = r3.hashCode()
        L56:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f15706i
            if (r3 != 0) goto L5e
            r3 = r2
            goto L62
        L5e:
            int r3 = r3.hashCode()
        L62:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f15707j
            if (r3 != 0) goto L6a
            r3 = r2
            goto L6e
        L6a:
            int r3 = r3.hashCode()
        L6e:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r4 = r4.f15708k
            if (r4 != 0) goto L75
            goto L79
        L75:
            int r2 = r4.hashCode()
        L79:
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ActionBanner(type="
            r0.<init>(r1)
            Q7.e$a r1 = r2.f15698a
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f15699b
            r0.append(r1)
            java.lang.String r1 = ", drawableRes="
            r0.append(r1)
            int r1 = r2.f15700c
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r1 = r2.f15701d
            r0.append(r1)
            java.lang.String r1 = ", actionText="
            r0.append(r1)
            java.lang.String r1 = r2.f15702e
            r0.append(r1)
            java.lang.String r1 = ", progress="
            r0.append(r1)
            java.lang.Float r1 = r2.f15703f
            r0.append(r1)
            java.lang.String r1 = ", onActionClick="
            r0.append(r1)
            oi.a<kotlin.Unit> r1 = r2.f15704g
            r0.append(r1)
            java.lang.String r1 = ", onDismiss="
            r0.append(r1)
            oi.a<kotlin.Unit> r1 = r2.f15705h
            r0.append(r1)
            java.lang.String r1 = ", metricsAction="
            r0.append(r1)
            java.lang.String r1 = r2.f15706i
            r0.append(r1)
            java.lang.String r1 = ", metricsActionUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f15707j
            r0.append(r1)
            java.lang.String r1 = ", metricsActionContext="
            r0.append(r1)
            java.lang.String r2 = r2.f15708k
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
