package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4919x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile com.google.protobuf.C4919x f56479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.protobuf.C4919x f56480c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Map<com.google.protobuf.C4919x.a, com.google.protobuf.H.d<?, ?>> f56481a;

    /* JADX INFO: renamed from: com.google.protobuf.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.protobuf.InterfaceC4889g0 f56482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f56483b;

        public a(int r1, com.google.protobuf.InterfaceC4889g0 r2) {
                r0 = this;
                r0.<init>()
                r0.f56482a = r2
                r0.f56483b = r1
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof com.google.protobuf.C4919x.a
                if (r0 != 0) goto L5
                goto L15
            L5:
                com.google.protobuf.x$a r3 = (com.google.protobuf.C4919x.a) r3
                com.google.protobuf.g0 r0 = r3.f56482a
                com.google.protobuf.g0 r1 = r2.f56482a
                if (r1 != r0) goto L15
                int r2 = r2.f56483b
                int r3 = r3.f56483b
                if (r2 != r3) goto L15
                r2 = 1
                return r2
            L15:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r2 = this;
                com.google.protobuf.g0 r0 = r2.f56482a
                int r0 = java.lang.System.identityHashCode(r0)
                r1 = 65535(0xffff, float:9.1834E-41)
                int r0 = r0 * r1
                int r2 = r2.f56483b
                int r0 = r0 + r2
                return r0
        }
    }

    static {
            com.google.protobuf.x r0 = new com.google.protobuf.x
            r1 = 0
            r0.<init>(r1)
            com.google.protobuf.C4919x.f56480c = r0
            return
    }

    public C4919x() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f56481a = r0
            return
    }

    public C4919x(int r1) {
            r0 = this;
            r0.<init>()
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            r0.f56481a = r1
            return
    }

    public C4919x(com.google.protobuf.C4919x r2) {
            r1 = this;
            r1.<init>()
            com.google.protobuf.x r0 = com.google.protobuf.C4919x.f56480c
            if (r2 != r0) goto Lc
            java.util.Map r2 = java.util.Collections.EMPTY_MAP
            r1.f56481a = r2
            return
        Lc:
            java.util.Map<com.google.protobuf.x$a, com.google.protobuf.H$d<?, ?>> r2 = r2.f56481a
            java.util.Map r2 = java.util.Collections.unmodifiableMap(r2)
            r1.f56481a = r2
            return
    }

    public static com.google.protobuf.C4919x a() {
            com.google.protobuf.x r0 = com.google.protobuf.C4919x.f56479b
            if (r0 != 0) goto L32
            java.lang.Class<com.google.protobuf.x> r1 = com.google.protobuf.C4919x.class
            monitor-enter(r1)
            com.google.protobuf.x r0 = com.google.protobuf.C4919x.f56479b     // Catch: java.lang.Throwable -> L2c
            if (r0 != 0) goto L2e
            java.lang.String r0 = "getEmptyRegistry"
            java.lang.Class<?> r2 = com.google.protobuf.C4918w.f56478a     // Catch: java.lang.Throwable -> L2c
            r3 = 0
            if (r2 != 0) goto L13
            goto L23
        L13:
            r4 = 0
            java.lang.Class[] r5 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> L23 java.lang.Throwable -> L2c
            java.lang.reflect.Method r0 = r2.getDeclaredMethod(r0, r5)     // Catch: java.lang.Exception -> L23 java.lang.Throwable -> L2c
            java.lang.Object[] r2 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L23 java.lang.Throwable -> L2c
            java.lang.Object r0 = r0.invoke(r3, r2)     // Catch: java.lang.Exception -> L23 java.lang.Throwable -> L2c
            com.google.protobuf.x r0 = (com.google.protobuf.C4919x) r0     // Catch: java.lang.Exception -> L23 java.lang.Throwable -> L2c
            r3 = r0
        L23:
            if (r3 == 0) goto L27
            r0 = r3
            goto L29
        L27:
            com.google.protobuf.x r0 = com.google.protobuf.C4919x.f56480c     // Catch: java.lang.Throwable -> L2c
        L29:
            com.google.protobuf.C4919x.f56479b = r0     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2c:
            r0 = move-exception
            goto L30
        L2e:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2c
            return r0
        L30:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2c
            throw r0
        L32:
            return r0
    }
}
