package M5;

/* JADX INFO: renamed from: M5.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1645e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final M5.C1645e f12254j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M5.s f12255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.work.impl.utils.h f12256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f12260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f12261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f12262h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.Set<M5.C1645e.a> f12263i;

    /* JADX INFO: renamed from: M5.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.net.Uri f12264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f12265b;

        public a(android.net.Uri r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f12264a = r1
                r0.f12265b = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                if (r5 == 0) goto Lb
                java.lang.Class r1 = r5.getClass()
                goto Lc
            Lb:
                r1 = 0
            Lc:
                java.lang.Class<M5.e$a> r2 = M5.C1645e.a.class
                boolean r1 = r2.equals(r1)
                r2 = 0
                if (r1 != 0) goto L16
                return r2
            L16:
                java.lang.String r1 = "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger"
                kotlin.jvm.internal.l.e(r5, r1)
                M5.e$a r5 = (M5.C1645e.a) r5
                android.net.Uri r1 = r4.f12264a
                android.net.Uri r3 = r5.f12264a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L28
                return r2
            L28:
                boolean r4 = r4.f12265b
                boolean r5 = r5.f12265b
                if (r4 == r5) goto L2f
                return r2
            L2f:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                android.net.Uri r0 = r1.f12264a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                boolean r1 = r1.f12265b
                int r1 = java.lang.Boolean.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }
    }

    static {
            M5.e r0 = new M5.e
            r0.<init>()
            M5.C1645e.f12254j = r0
            return
    }

    public C1645e() {
            r4 = this;
            M5.s r0 = M5.s.NOT_REQUIRED
            java.lang.String r1 = "requiredNetworkType"
            kotlin.jvm.internal.l.g(r0, r1)
            bi.z r1 = p042bi.z.f36260a
            r4.<init>()
            androidx.work.impl.utils.h r2 = new androidx.work.impl.utils.h
            r3 = 0
            r2.<init>(r3)
            r4.f12256b = r2
            r4.f12255a = r0
            r0 = 0
            r4.f12257c = r0
            r4.f12258d = r0
            r4.f12259e = r0
            r4.f12260f = r0
            r2 = -1
            r4.f12261g = r2
            r4.f12262h = r2
            r4.f12263i = r1
            return
    }

    @android.annotation.SuppressLint({"NewApi"})
    public C1645e(M5.C1645e r3) {
            r2 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            boolean r0 = r3.f12257c
            r2.f12257c = r0
            boolean r0 = r3.f12258d
            r2.f12258d = r0
            androidx.work.impl.utils.h r0 = r3.f12256b
            r2.f12256b = r0
            M5.s r0 = r3.f12255a
            r2.f12255a = r0
            boolean r0 = r3.f12259e
            r2.f12259e = r0
            boolean r0 = r3.f12260f
            r2.f12260f = r0
            java.util.Set<M5.e$a> r0 = r3.f12263i
            r2.f12263i = r0
            long r0 = r3.f12261g
            r2.f12261g = r0
            long r0 = r3.f12262h
            r2.f12262h = r0
            return
    }

    public C1645e(androidx.work.impl.utils.h r2, M5.s r3, boolean r4, boolean r5, boolean r6, boolean r7, long r8, long r10, java.util.Set<M5.C1645e.a> r12) {
            r1 = this;
            java.lang.String r0 = "requiredNetworkType"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f12256b = r2
            r1.f12255a = r3
            r1.f12257c = r4
            r1.f12258d = r5
            r1.f12259e = r6
            r1.f12260f = r7
            r1.f12261g = r8
            r1.f12262h = r10
            r1.f12263i = r12
            return
    }

    public final boolean a() {
            r0 = this;
            java.util.Set<M5.e$a> r0 = r0.f12263i
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    @android.annotation.SuppressLint({"NewApi"})
    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L4
            r4 = 1
            return r4
        L4:
            if (r5 == 0) goto L62
            java.lang.Class r0 = r5.getClass()
            java.lang.Class<M5.e> r1 = M5.C1645e.class
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L13
            goto L62
        L13:
            M5.e r5 = (M5.C1645e) r5
            boolean r0 = r4.f12257c
            boolean r1 = r5.f12257c
            if (r0 == r1) goto L1c
            goto L62
        L1c:
            boolean r0 = r4.f12258d
            boolean r1 = r5.f12258d
            if (r0 == r1) goto L23
            goto L62
        L23:
            boolean r0 = r4.f12259e
            boolean r1 = r5.f12259e
            if (r0 == r1) goto L2a
            goto L62
        L2a:
            boolean r0 = r4.f12260f
            boolean r1 = r5.f12260f
            if (r0 == r1) goto L31
            goto L62
        L31:
            long r0 = r4.f12261g
            long r2 = r5.f12261g
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L3a
            goto L62
        L3a:
            long r0 = r4.f12262h
            long r2 = r5.f12262h
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L43
            goto L62
        L43:
            androidx.work.impl.utils.h r0 = r4.f12256b
            android.net.NetworkRequest r0 = r0.f34100a
            androidx.work.impl.utils.h r1 = r5.f12256b
            android.net.NetworkRequest r1 = r1.f34100a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L52
            goto L62
        L52:
            M5.s r0 = r4.f12255a
            M5.s r1 = r5.f12255a
            if (r0 == r1) goto L59
            goto L62
        L59:
            java.util.Set<M5.e$a> r4 = r4.f12263i
            java.util.Set<M5.e$a> r5 = r5.f12263i
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            return r4
        L62:
            r4 = 0
            return r4
    }

    @android.annotation.SuppressLint({"NewApi"})
    public final int hashCode() {
            r6 = this;
            M5.s r0 = r6.f12255a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r6.f12257c
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f12258d
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f12259e
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f12260f
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r6.f12261g
            r3 = 32
            long r4 = r1 >>> r3
            long r1 = r1 ^ r4
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r6.f12262h
            long r3 = r1 >>> r3
            long r1 = r1 ^ r3
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.Set<M5.e$a> r1 = r6.f12263i
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            androidx.work.impl.utils.h r6 = r6.f12256b
            android.net.NetworkRequest r6 = r6.f34100a
            if (r6 == 0) goto L44
            int r6 = r6.hashCode()
            goto L45
        L44:
            r6 = 0
        L45:
            int r1 = r1 + r6
            return r1
    }

    @android.annotation.SuppressLint({"NewApi"})
    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Constraints{requiredNetworkType="
            r0.<init>(r1)
            M5.s r1 = r3.f12255a
            r0.append(r1)
            java.lang.String r1 = ", requiresCharging="
            r0.append(r1)
            boolean r1 = r3.f12257c
            r0.append(r1)
            java.lang.String r1 = ", requiresDeviceIdle="
            r0.append(r1)
            boolean r1 = r3.f12258d
            r0.append(r1)
            java.lang.String r1 = ", requiresBatteryNotLow="
            r0.append(r1)
            boolean r1 = r3.f12259e
            r0.append(r1)
            java.lang.String r1 = ", requiresStorageNotLow="
            r0.append(r1)
            boolean r1 = r3.f12260f
            r0.append(r1)
            java.lang.String r1 = ", contentTriggerUpdateDelayMillis="
            r0.append(r1)
            long r1 = r3.f12261g
            r0.append(r1)
            java.lang.String r1 = ", contentTriggerMaxDelayMillis="
            r0.append(r1)
            long r1 = r3.f12262h
            r0.append(r1)
            java.lang.String r1 = ", contentUriTriggers="
            r0.append(r1)
            java.util.Set<M5.e$a> r3 = r3.f12263i
            r0.append(r3)
            java.lang.String r3 = ", }"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
