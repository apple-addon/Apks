package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.protobuf.S.a f55815a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.protobuf.S.b f55816b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.protobuf.S {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final java.lang.Class<?> f55817c = null;

        static {
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                java.lang.Class r0 = r0.getClass()
                com.google.protobuf.S.a.f55817c = r0
                return
        }

        public static java.util.List d(int r3, long r4, java.lang.Object r6) {
                com.google.protobuf.R0$e r0 = com.google.protobuf.R0.f55808c
                java.lang.Object r0 = r0.k(r4, r6)
                java.util.List r0 = (java.util.List) r0
                boolean r1 = r0.isEmpty()
                if (r1 == 0) goto L30
                boolean r1 = r0 instanceof com.google.protobuf.Q
                if (r1 == 0) goto L18
                com.google.protobuf.P r0 = new com.google.protobuf.P
                r0.<init>(r3)
                goto L2c
            L18:
                boolean r1 = r0 instanceof com.google.protobuf.InterfaceC4914t0
                if (r1 == 0) goto L27
                boolean r1 = r0 instanceof com.google.protobuf.K.j
                if (r1 == 0) goto L27
                com.google.protobuf.K$j r0 = (com.google.protobuf.K.j) r0
                com.google.protobuf.K$j r0 = r0.k(r3)
                goto L2c
            L27:
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>(r3)
            L2c:
                com.google.protobuf.R0.p(r4, r6, r0)
                return r0
            L30:
                java.lang.Class r1 = r0.getClass()
                java.lang.Class<?> r2 = com.google.protobuf.S.a.f55817c
                boolean r1 = r2.isAssignableFrom(r1)
                if (r1 == 0) goto L4d
                java.util.ArrayList r1 = new java.util.ArrayList
                int r2 = r0.size()
                int r2 = r2 + r3
                r1.<init>(r2)
                r1.addAll(r0)
                com.google.protobuf.R0.p(r4, r6, r1)
                return r1
            L4d:
                boolean r1 = r0 instanceof com.google.protobuf.Q0
                if (r1 == 0) goto L64
                com.google.protobuf.P r1 = new com.google.protobuf.P
                int r2 = r0.size()
                int r2 = r2 + r3
                r1.<init>(r2)
                com.google.protobuf.Q0 r0 = (com.google.protobuf.Q0) r0
                r1.addAll(r0)
                com.google.protobuf.R0.p(r4, r6, r1)
                return r1
            L64:
                boolean r1 = r0 instanceof com.google.protobuf.InterfaceC4914t0
                if (r1 == 0) goto L82
                boolean r1 = r0 instanceof com.google.protobuf.K.j
                if (r1 == 0) goto L82
                r1 = r0
                com.google.protobuf.K$j r1 = (com.google.protobuf.K.j) r1
                boolean r2 = r1.j()
                if (r2 != 0) goto L82
                int r0 = r0.size()
                int r0 = r0 + r3
                com.google.protobuf.K$j r3 = r1.k(r0)
                com.google.protobuf.R0.p(r4, r6, r3)
                return r3
            L82:
                return r0
        }

        @Override // com.google.protobuf.S
        public final void a(long r3, java.lang.Object r5) {
                r2 = this;
                com.google.protobuf.R0$e r2 = com.google.protobuf.R0.f55808c
                java.lang.Object r2 = r2.k(r3, r5)
                java.util.List r2 = (java.util.List) r2
                boolean r0 = r2 instanceof com.google.protobuf.Q
                if (r0 == 0) goto L13
                com.google.protobuf.Q r2 = (com.google.protobuf.Q) r2
                com.google.protobuf.Q r2 = r2.o()
                goto L38
            L13:
                java.lang.Class r0 = r2.getClass()
                java.lang.Class<?> r1 = com.google.protobuf.S.a.f55817c
                boolean r0 = r1.isAssignableFrom(r0)
                if (r0 == 0) goto L20
                goto L33
            L20:
                boolean r0 = r2 instanceof com.google.protobuf.InterfaceC4914t0
                if (r0 == 0) goto L34
                boolean r0 = r2 instanceof com.google.protobuf.K.j
                if (r0 == 0) goto L34
                com.google.protobuf.K$j r2 = (com.google.protobuf.K.j) r2
                boolean r3 = r2.j()
                if (r3 == 0) goto L33
                r2.i()
            L33:
                return
            L34:
                java.util.List r2 = java.util.Collections.unmodifiableList(r2)
            L38:
                com.google.protobuf.R0.p(r3, r5, r2)
                return
        }

        @Override // com.google.protobuf.S
        public final void b(long r3, java.lang.Object r5, java.lang.Object r6) {
                r2 = this;
                com.google.protobuf.R0$e r2 = com.google.protobuf.R0.f55808c
                java.lang.Object r2 = r2.k(r3, r6)
                java.util.List r2 = (java.util.List) r2
                int r6 = r2.size()
                java.util.List r6 = d(r6, r3, r5)
                int r0 = r6.size()
                int r1 = r2.size()
                if (r0 <= 0) goto L1f
                if (r1 <= 0) goto L1f
                r6.addAll(r2)
            L1f:
                if (r0 <= 0) goto L22
                r2 = r6
            L22:
                com.google.protobuf.R0.p(r3, r5, r2)
                return
        }

        @Override // com.google.protobuf.S
        public final java.util.List c(long r1, java.lang.Object r3) {
                r0 = this;
                r0 = 10
                java.util.List r0 = d(r0, r1, r3)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.google.protobuf.S {
        @Override // com.google.protobuf.S
        public final void a(long r1, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.R0$e r0 = com.google.protobuf.R0.f55808c
                java.lang.Object r0 = r0.k(r1, r3)
                com.google.protobuf.K$j r0 = (com.google.protobuf.K.j) r0
                r0.i()
                return
        }

        @Override // com.google.protobuf.S
        public final void b(long r4, java.lang.Object r6, java.lang.Object r7) {
                r3 = this;
                com.google.protobuf.R0$e r3 = com.google.protobuf.R0.f55808c
                java.lang.Object r0 = r3.k(r4, r6)
                com.google.protobuf.K$j r0 = (com.google.protobuf.K.j) r0
                java.lang.Object r3 = r3.k(r4, r7)
                com.google.protobuf.K$j r3 = (com.google.protobuf.K.j) r3
                int r7 = r0.size()
                int r1 = r3.size()
                if (r7 <= 0) goto L28
                if (r1 <= 0) goto L28
                boolean r2 = r0.j()
                if (r2 != 0) goto L25
                int r1 = r1 + r7
                com.google.protobuf.K$j r0 = r0.k(r1)
            L25:
                r0.addAll(r3)
            L28:
                if (r7 <= 0) goto L2b
                r3 = r0
            L2b:
                com.google.protobuf.R0.p(r4, r6, r3)
                return
        }

        @Override // com.google.protobuf.S
        public final java.util.List c(long r2, java.lang.Object r4) {
                r1 = this;
                com.google.protobuf.R0$e r1 = com.google.protobuf.R0.f55808c
                java.lang.Object r1 = r1.k(r2, r4)
                com.google.protobuf.K$j r1 = (com.google.protobuf.K.j) r1
                boolean r0 = r1.j()
                if (r0 != 0) goto L20
                int r0 = r1.size()
                if (r0 != 0) goto L17
                r0 = 10
                goto L19
            L17:
                int r0 = r0 * 2
            L19:
                com.google.protobuf.K$j r1 = r1.k(r0)
                com.google.protobuf.R0.p(r2, r4, r1)
            L20:
                return r1
        }
    }

    static {
            com.google.protobuf.S$a r0 = new com.google.protobuf.S$a
            r0.<init>()
            com.google.protobuf.S.f55815a = r0
            com.google.protobuf.S$b r0 = new com.google.protobuf.S$b
            r0.<init>()
            com.google.protobuf.S.f55816b = r0
            return
    }

    public abstract void a(long r1, java.lang.Object r3);

    public abstract void b(long r1, java.lang.Object r3, java.lang.Object r4);

    public abstract java.util.List c(long r1, java.lang.Object r3);
}
