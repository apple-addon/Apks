package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2842o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile androidx.datastore.preferences.protobuf.C2842o f30735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.datastore.preferences.protobuf.C2842o f30736c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Map<androidx.datastore.preferences.protobuf.C2842o.a, androidx.datastore.preferences.protobuf.AbstractC2849w.e<?, ?>> f30737a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.datastore.preferences.protobuf.Q f30738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f30739b;

        public a(int r1, androidx.datastore.preferences.protobuf.Q r2) {
                r0 = this;
                r0.<init>()
                r0.f30738a = r2
                r0.f30739b = r1
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof androidx.datastore.preferences.protobuf.C2842o.a
                if (r0 != 0) goto L5
                goto L15
            L5:
                androidx.datastore.preferences.protobuf.o$a r3 = (androidx.datastore.preferences.protobuf.C2842o.a) r3
                androidx.datastore.preferences.protobuf.Q r0 = r3.f30738a
                androidx.datastore.preferences.protobuf.Q r1 = r2.f30738a
                if (r1 != r0) goto L15
                int r2 = r2.f30739b
                int r3 = r3.f30739b
                if (r2 != r3) goto L15
                r2 = 1
                return r2
            L15:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r2 = this;
                androidx.datastore.preferences.protobuf.Q r0 = r2.f30738a
                int r0 = java.lang.System.identityHashCode(r0)
                r1 = 65535(0xffff, float:9.1834E-41)
                int r0 = r0 * r1
                int r2 = r2.f30739b
                int r0 = r0 + r2
                return r0
        }
    }

    static {
            androidx.datastore.preferences.protobuf.o r0 = new androidx.datastore.preferences.protobuf.o
            r1 = 0
            r0.<init>(r1)
            androidx.datastore.preferences.protobuf.C2842o.f30736c = r0
            return
    }

    public C2842o() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f30737a = r0
            return
    }

    public C2842o(int r1) {
            r0 = this;
            r0.<init>()
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            r0.f30737a = r1
            return
    }

    public static androidx.datastore.preferences.protobuf.C2842o a() {
            androidx.datastore.preferences.protobuf.c0 r0 = androidx.datastore.preferences.protobuf.c0.f30647c
            androidx.datastore.preferences.protobuf.o r0 = androidx.datastore.preferences.protobuf.C2842o.f30735b
            if (r0 != 0) goto L34
            java.lang.Class<androidx.datastore.preferences.protobuf.o> r1 = androidx.datastore.preferences.protobuf.C2842o.class
            monitor-enter(r1)
            androidx.datastore.preferences.protobuf.o r0 = androidx.datastore.preferences.protobuf.C2842o.f30735b     // Catch: java.lang.Throwable -> L2e
            if (r0 != 0) goto L30
            java.lang.String r0 = "getEmptyRegistry"
            java.lang.Class<?> r2 = androidx.datastore.preferences.protobuf.C2841n.f30734a     // Catch: java.lang.Throwable -> L2e
            r3 = 0
            if (r2 != 0) goto L15
            goto L25
        L15:
            r4 = 0
            java.lang.Class[] r5 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L2e
            java.lang.reflect.Method r0 = r2.getDeclaredMethod(r0, r5)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L2e
            java.lang.Object[] r2 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L2e
            java.lang.Object r0 = r0.invoke(r3, r2)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L2e
            androidx.datastore.preferences.protobuf.o r0 = (androidx.datastore.preferences.protobuf.C2842o) r0     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L2e
            r3 = r0
        L25:
            if (r3 == 0) goto L29
            r0 = r3
            goto L2b
        L29:
            androidx.datastore.preferences.protobuf.o r0 = androidx.datastore.preferences.protobuf.C2842o.f30736c     // Catch: java.lang.Throwable -> L2e
        L2b:
            androidx.datastore.preferences.protobuf.C2842o.f30735b = r0     // Catch: java.lang.Throwable -> L2e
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
