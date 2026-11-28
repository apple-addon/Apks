package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.F.a f55381a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.F.b f55382b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.crypto.tink.shaded.protobuf.F {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final java.lang.Class<?> f55383c = null;

        static {
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                java.lang.Class r0 = r0.getClass()
                com.google.crypto.tink.shaded.protobuf.F.a.f55383c = r0
                return
        }

        public static java.util.List d(int r3, long r4, java.lang.Object r6) {
                com.google.crypto.tink.shaded.protobuf.p0$e r0 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
                java.lang.Object r0 = r0.i(r4, r6)
                java.util.List r0 = (java.util.List) r0
                boolean r1 = r0.isEmpty()
                if (r1 == 0) goto L30
                boolean r1 = r0 instanceof com.google.crypto.tink.shaded.protobuf.E
                if (r1 == 0) goto L18
                com.google.crypto.tink.shaded.protobuf.D r0 = new com.google.crypto.tink.shaded.protobuf.D
                r0.<init>(r3)
                goto L2c
            L18:
                boolean r1 = r0 instanceof com.google.crypto.tink.shaded.protobuf.Z
                if (r1 == 0) goto L27
                boolean r1 = r0 instanceof com.google.crypto.tink.shaded.protobuf.C4873y.d
                if (r1 == 0) goto L27
                com.google.crypto.tink.shaded.protobuf.y$d r0 = (com.google.crypto.tink.shaded.protobuf.C4873y.d) r0
                com.google.crypto.tink.shaded.protobuf.y$d r0 = r0.k(r3)
                goto L2c
            L27:
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>(r3)
            L2c:
                com.google.crypto.tink.shaded.protobuf.p0.o(r4, r6, r0)
                return r0
            L30:
                java.lang.Class r1 = r0.getClass()
                java.lang.Class<?> r2 = com.google.crypto.tink.shaded.protobuf.F.a.f55383c
                boolean r1 = r2.isAssignableFrom(r1)
                if (r1 == 0) goto L4d
                java.util.ArrayList r1 = new java.util.ArrayList
                int r2 = r0.size()
                int r2 = r2 + r3
                r1.<init>(r2)
                r1.addAll(r0)
                com.google.crypto.tink.shaded.protobuf.p0.o(r4, r6, r1)
                return r1
            L4d:
                boolean r1 = r0 instanceof com.google.crypto.tink.shaded.protobuf.o0
                if (r1 == 0) goto L64
                com.google.crypto.tink.shaded.protobuf.D r1 = new com.google.crypto.tink.shaded.protobuf.D
                int r2 = r0.size()
                int r2 = r2 + r3
                r1.<init>(r2)
                com.google.crypto.tink.shaded.protobuf.o0 r0 = (com.google.crypto.tink.shaded.protobuf.o0) r0
                r1.addAll(r0)
                com.google.crypto.tink.shaded.protobuf.p0.o(r4, r6, r1)
                return r1
            L64:
                boolean r1 = r0 instanceof com.google.crypto.tink.shaded.protobuf.Z
                if (r1 == 0) goto L82
                boolean r1 = r0 instanceof com.google.crypto.tink.shaded.protobuf.C4873y.d
                if (r1 == 0) goto L82
                r1 = r0
                com.google.crypto.tink.shaded.protobuf.y$d r1 = (com.google.crypto.tink.shaded.protobuf.C4873y.d) r1
                boolean r2 = r1.j()
                if (r2 != 0) goto L82
                int r0 = r0.size()
                int r0 = r0 + r3
                com.google.crypto.tink.shaded.protobuf.y$d r3 = r1.k(r0)
                com.google.crypto.tink.shaded.protobuf.p0.o(r4, r6, r3)
                return r3
            L82:
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.F
        public final void a(long r3, java.lang.Object r5) {
                r2 = this;
                com.google.crypto.tink.shaded.protobuf.p0$e r2 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
                java.lang.Object r2 = r2.i(r3, r5)
                java.util.List r2 = (java.util.List) r2
                boolean r0 = r2 instanceof com.google.crypto.tink.shaded.protobuf.E
                if (r0 == 0) goto L13
                com.google.crypto.tink.shaded.protobuf.E r2 = (com.google.crypto.tink.shaded.protobuf.E) r2
                com.google.crypto.tink.shaded.protobuf.E r2 = r2.o()
                goto L38
            L13:
                java.lang.Class r0 = r2.getClass()
                java.lang.Class<?> r1 = com.google.crypto.tink.shaded.protobuf.F.a.f55383c
                boolean r0 = r1.isAssignableFrom(r0)
                if (r0 == 0) goto L20
                goto L33
            L20:
                boolean r0 = r2 instanceof com.google.crypto.tink.shaded.protobuf.Z
                if (r0 == 0) goto L34
                boolean r0 = r2 instanceof com.google.crypto.tink.shaded.protobuf.C4873y.d
                if (r0 == 0) goto L34
                com.google.crypto.tink.shaded.protobuf.y$d r2 = (com.google.crypto.tink.shaded.protobuf.C4873y.d) r2
                boolean r3 = r2.j()
                if (r3 == 0) goto L33
                r2.i()
            L33:
                return
            L34:
                java.util.List r2 = java.util.Collections.unmodifiableList(r2)
            L38:
                com.google.crypto.tink.shaded.protobuf.p0.o(r3, r5, r2)
                return
        }

        @Override // com.google.crypto.tink.shaded.protobuf.F
        public final void b(com.google.crypto.tink.shaded.protobuf.AbstractC4871w r3, com.google.crypto.tink.shaded.protobuf.AbstractC4871w r4, long r5) {
                r2 = this;
                com.google.crypto.tink.shaded.protobuf.p0$e r2 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
                java.lang.Object r2 = r2.i(r5, r4)
                java.util.List r2 = (java.util.List) r2
                int r4 = r2.size()
                java.util.List r4 = d(r4, r5, r3)
                int r0 = r4.size()
                int r1 = r2.size()
                if (r0 <= 0) goto L1f
                if (r1 <= 0) goto L1f
                r4.addAll(r2)
            L1f:
                if (r0 <= 0) goto L22
                r2 = r4
            L22:
                com.google.crypto.tink.shaded.protobuf.p0.o(r5, r3, r2)
                return
        }

        @Override // com.google.crypto.tink.shaded.protobuf.F
        public final java.util.List c(long r1, java.lang.Object r3) {
                r0 = this;
                r0 = 10
                java.util.List r0 = d(r0, r1, r3)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.google.crypto.tink.shaded.protobuf.F {
        @Override // com.google.crypto.tink.shaded.protobuf.F
        public final void a(long r1, java.lang.Object r3) {
                r0 = this;
                com.google.crypto.tink.shaded.protobuf.p0$e r0 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
                java.lang.Object r0 = r0.i(r1, r3)
                com.google.crypto.tink.shaded.protobuf.y$d r0 = (com.google.crypto.tink.shaded.protobuf.C4873y.d) r0
                r0.i()
                return
        }

        @Override // com.google.crypto.tink.shaded.protobuf.F
        public final void b(com.google.crypto.tink.shaded.protobuf.AbstractC4871w r4, com.google.crypto.tink.shaded.protobuf.AbstractC4871w r5, long r6) {
                r3 = this;
                com.google.crypto.tink.shaded.protobuf.p0$e r3 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
                java.lang.Object r0 = r3.i(r6, r4)
                com.google.crypto.tink.shaded.protobuf.y$d r0 = (com.google.crypto.tink.shaded.protobuf.C4873y.d) r0
                java.lang.Object r3 = r3.i(r6, r5)
                com.google.crypto.tink.shaded.protobuf.y$d r3 = (com.google.crypto.tink.shaded.protobuf.C4873y.d) r3
                int r5 = r0.size()
                int r1 = r3.size()
                if (r5 <= 0) goto L28
                if (r1 <= 0) goto L28
                boolean r2 = r0.j()
                if (r2 != 0) goto L25
                int r1 = r1 + r5
                com.google.crypto.tink.shaded.protobuf.y$d r0 = r0.k(r1)
            L25:
                r0.addAll(r3)
            L28:
                if (r5 <= 0) goto L2b
                r3 = r0
            L2b:
                com.google.crypto.tink.shaded.protobuf.p0.o(r6, r4, r3)
                return
        }

        @Override // com.google.crypto.tink.shaded.protobuf.F
        public final java.util.List c(long r2, java.lang.Object r4) {
                r1 = this;
                com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
                java.lang.Object r1 = r1.i(r2, r4)
                com.google.crypto.tink.shaded.protobuf.y$d r1 = (com.google.crypto.tink.shaded.protobuf.C4873y.d) r1
                boolean r0 = r1.j()
                if (r0 != 0) goto L20
                int r0 = r1.size()
                if (r0 != 0) goto L17
                r0 = 10
                goto L19
            L17:
                int r0 = r0 * 2
            L19:
                com.google.crypto.tink.shaded.protobuf.y$d r1 = r1.k(r0)
                com.google.crypto.tink.shaded.protobuf.p0.o(r2, r4, r1)
            L20:
                return r1
        }
    }

    static {
            com.google.crypto.tink.shaded.protobuf.F$a r0 = new com.google.crypto.tink.shaded.protobuf.F$a
            r0.<init>()
            com.google.crypto.tink.shaded.protobuf.F.f55381a = r0
            com.google.crypto.tink.shaded.protobuf.F$b r0 = new com.google.crypto.tink.shaded.protobuf.F$b
            r0.<init>()
            com.google.crypto.tink.shaded.protobuf.F.f55382b = r0
            return
    }

    public abstract void a(long r1, java.lang.Object r3);

    public abstract void b(com.google.crypto.tink.shaded.protobuf.AbstractC4871w r1, com.google.crypto.tink.shaded.protobuf.AbstractC4871w r2, long r3);

    public abstract java.util.List c(long r1, java.lang.Object r3);
}
