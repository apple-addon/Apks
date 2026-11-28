package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4864o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile com.google.crypto.tink.shaded.protobuf.C4864o f55500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.C4864o f55501c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Map<com.google.crypto.tink.shaded.protobuf.C4864o.a, com.google.crypto.tink.shaded.protobuf.AbstractC4871w.e<?, ?>> f55502a;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.crypto.tink.shaded.protobuf.P f55503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f55504b;

        public a(com.google.crypto.tink.shaded.protobuf.P r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f55503a = r1
                r0.f55504b = r2
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof com.google.crypto.tink.shaded.protobuf.C4864o.a
                if (r0 != 0) goto L5
                goto L15
            L5:
                com.google.crypto.tink.shaded.protobuf.o$a r3 = (com.google.crypto.tink.shaded.protobuf.C4864o.a) r3
                com.google.crypto.tink.shaded.protobuf.P r0 = r3.f55503a
                com.google.crypto.tink.shaded.protobuf.P r1 = r2.f55503a
                if (r1 != r0) goto L15
                int r2 = r2.f55504b
                int r3 = r3.f55504b
                if (r2 != r3) goto L15
                r2 = 1
                return r2
            L15:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r2 = this;
                com.google.crypto.tink.shaded.protobuf.P r0 = r2.f55503a
                int r0 = java.lang.System.identityHashCode(r0)
                r1 = 65535(0xffff, float:9.1834E-41)
                int r0 = r0 * r1
                int r2 = r2.f55504b
                int r0 = r0 + r2
                return r0
        }
    }

    static {
            com.google.crypto.tink.shaded.protobuf.o r0 = new com.google.crypto.tink.shaded.protobuf.o
            r1 = 0
            r0.<init>(r1)
            com.google.crypto.tink.shaded.protobuf.C4864o.f55501c = r0
            return
    }

    public C4864o() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f55502a = r0
            return
    }

    public C4864o(int r1) {
            r0 = this;
            r0.<init>()
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            r0.f55502a = r1
            return
    }

    public static com.google.crypto.tink.shaded.protobuf.C4864o a() {
            com.google.crypto.tink.shaded.protobuf.o r0 = com.google.crypto.tink.shaded.protobuf.C4864o.f55500b
            if (r0 != 0) goto L32
            java.lang.Class<com.google.crypto.tink.shaded.protobuf.o> r1 = com.google.crypto.tink.shaded.protobuf.C4864o.class
            monitor-enter(r1)
            com.google.crypto.tink.shaded.protobuf.o r0 = com.google.crypto.tink.shaded.protobuf.C4864o.f55500b     // Catch: java.lang.Throwable -> L2c
            if (r0 != 0) goto L2e
            java.lang.String r0 = "getEmptyRegistry"
            java.lang.Class<?> r2 = com.google.crypto.tink.shaded.protobuf.C4863n.f55499a     // Catch: java.lang.Throwable -> L2c
            r3 = 0
            if (r2 != 0) goto L13
            goto L23
        L13:
            r4 = 0
            java.lang.Class[] r5 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> L23 java.lang.Throwable -> L2c
            java.lang.reflect.Method r0 = r2.getDeclaredMethod(r0, r5)     // Catch: java.lang.Exception -> L23 java.lang.Throwable -> L2c
            java.lang.Object[] r2 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L23 java.lang.Throwable -> L2c
            java.lang.Object r0 = r0.invoke(r3, r2)     // Catch: java.lang.Exception -> L23 java.lang.Throwable -> L2c
            com.google.crypto.tink.shaded.protobuf.o r0 = (com.google.crypto.tink.shaded.protobuf.C4864o) r0     // Catch: java.lang.Exception -> L23 java.lang.Throwable -> L2c
            r3 = r0
        L23:
            if (r3 == 0) goto L27
            r0 = r3
            goto L29
        L27:
            com.google.crypto.tink.shaded.protobuf.o r0 = com.google.crypto.tink.shaded.protobuf.C4864o.f55501c     // Catch: java.lang.Throwable -> L2c
        L29:
            com.google.crypto.tink.shaded.protobuf.C4864o.f55500b = r0     // Catch: java.lang.Throwable -> L2c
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
