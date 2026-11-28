package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2893p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile androidx.glance.appwidget.protobuf.C2893p f31355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.glance.appwidget.protobuf.C2893p f31356c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Map<androidx.glance.appwidget.protobuf.C2893p.a, androidx.glance.appwidget.protobuf.AbstractC2900x.e<?, ?>> f31357a;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.glance.appwidget.protobuf.S f31358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f31359b;

        public a(int r1, androidx.glance.appwidget.protobuf.S r2) {
                r0 = this;
                r0.<init>()
                r0.f31358a = r2
                r0.f31359b = r1
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof androidx.glance.appwidget.protobuf.C2893p.a
                if (r0 != 0) goto L5
                goto L15
            L5:
                androidx.glance.appwidget.protobuf.p$a r3 = (androidx.glance.appwidget.protobuf.C2893p.a) r3
                androidx.glance.appwidget.protobuf.S r0 = r3.f31358a
                androidx.glance.appwidget.protobuf.S r1 = r2.f31358a
                if (r1 != r0) goto L15
                int r2 = r2.f31359b
                int r3 = r3.f31359b
                if (r2 != r3) goto L15
                r2 = 1
                return r2
            L15:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r2 = this;
                androidx.glance.appwidget.protobuf.S r0 = r2.f31358a
                int r0 = java.lang.System.identityHashCode(r0)
                r1 = 65535(0xffff, float:9.1834E-41)
                int r0 = r0 * r1
                int r2 = r2.f31359b
                int r0 = r0 + r2
                return r0
        }
    }

    static {
            androidx.glance.appwidget.protobuf.p r0 = new androidx.glance.appwidget.protobuf.p
            r1 = 0
            r0.<init>(r1)
            androidx.glance.appwidget.protobuf.C2893p.f31356c = r0
            return
    }

    public C2893p() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f31357a = r0
            return
    }

    public C2893p(int r1) {
            r0 = this;
            r0.<init>()
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            r0.f31357a = r1
            return
    }

    public static androidx.glance.appwidget.protobuf.C2893p a() {
            androidx.glance.appwidget.protobuf.d0 r0 = androidx.glance.appwidget.protobuf.d0.f31265c
            androidx.glance.appwidget.protobuf.p r0 = androidx.glance.appwidget.protobuf.C2893p.f31355b
            if (r0 != 0) goto L34
            java.lang.Class<androidx.glance.appwidget.protobuf.p> r1 = androidx.glance.appwidget.protobuf.C2893p.class
            monitor-enter(r1)
            androidx.glance.appwidget.protobuf.p r0 = androidx.glance.appwidget.protobuf.C2893p.f31355b     // Catch: java.lang.Throwable -> L2e
            if (r0 != 0) goto L30
            java.lang.String r0 = "getEmptyRegistry"
            java.lang.Class<?> r2 = androidx.glance.appwidget.protobuf.C2892o.f31354a     // Catch: java.lang.Throwable -> L2e
            r3 = 0
            if (r2 != 0) goto L15
            goto L25
        L15:
            r4 = 0
            java.lang.Class[] r5 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L2e
            java.lang.reflect.Method r0 = r2.getDeclaredMethod(r0, r5)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L2e
            java.lang.Object[] r2 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L2e
            java.lang.Object r0 = r0.invoke(r3, r2)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L2e
            androidx.glance.appwidget.protobuf.p r0 = (androidx.glance.appwidget.protobuf.C2893p) r0     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L2e
            r3 = r0
        L25:
            if (r3 == 0) goto L29
            r0 = r3
            goto L2b
        L29:
            androidx.glance.appwidget.protobuf.p r0 = androidx.glance.appwidget.protobuf.C2893p.f31356c     // Catch: java.lang.Throwable -> L2e
        L2b:
            androidx.glance.appwidget.protobuf.C2893p.f31355b = r0     // Catch: java.lang.Throwable -> L2e
            goto L30
        L2e:
            r0 = move-exception
            goto L32
        L30:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2e
            return r0
        L32:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2e
            throw r0
        L34:
            return r0
    }
}
