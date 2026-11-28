package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4897k0 {

    /* JADX INFO: renamed from: com.google.protobuf.k0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f55903a = null;

        static {
                com.google.protobuf.q$g$c[] r0 = com.google.protobuf.C4908q.g.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.google.protobuf.C4897k0.a.f55903a = r0
                com.google.protobuf.q$g$c r1 = com.google.protobuf.C4908q.g.c.GROUP     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.google.protobuf.C4897k0.a.f55903a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.google.protobuf.q$g$c r1 = com.google.protobuf.C4908q.g.c.MESSAGE     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.google.protobuf.C4897k0.a.f55903a     // Catch: java.lang.NoSuchFieldError -> L28
                com.google.protobuf.q$g$c r1 = com.google.protobuf.C4908q.g.c.ENUM     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                return
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.k0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements com.google.protobuf.C4897k0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.protobuf.AbstractC4876a.AbstractC0645a f55904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f55905b;

        public b(com.google.protobuf.AbstractC4876a.AbstractC0645a r2) {
                r1 = this;
                r1.<init>()
                r0 = 1
                r1.f55905b = r0
                r1.f55904a = r2
                return
        }

        @Override // com.google.protobuf.C4897k0.e
        public final void a(com.google.protobuf.AbstractC4892i r3, com.google.protobuf.C4919x r4, com.google.protobuf.C4908q.g r5) throws java.io.IOException {
                r2 = this;
                boolean r0 = r5.i()
                com.google.protobuf.a$a r1 = r2.f55904a
                if (r0 != 0) goto L35
                boolean r0 = r1.hasField(r5)
                if (r0 == 0) goto L26
                com.google.protobuf.d0$a r0 = r2.g(r5)
                if (r0 == 0) goto L18
                r3.w(r0, r4)
                return
            L18:
                com.google.protobuf.d0$a r0 = r1.newBuilderForField(r5)
                java.lang.Object r1 = r1.getField(r5)
                com.google.protobuf.d0 r1 = (com.google.protobuf.InterfaceC4883d0) r1
                r0.mergeFrom(r1)
                goto L2a
            L26:
                com.google.protobuf.d0$a r0 = r1.newBuilderForField(r5)
            L2a:
                r3.w(r0, r4)
                com.google.protobuf.d0 r3 = r0.buildPartial()
                r2.setField(r5, r3)
                return
            L35:
                com.google.protobuf.d0$a r0 = r1.newBuilderForField(r5)
                r3.w(r0, r4)
                com.google.protobuf.d0 r3 = r0.buildPartial()
                r2.addRepeatedField(r5, r3)
                return
        }

        @Override // com.google.protobuf.C4897k0.e
        public final com.google.protobuf.C4897k0.e addRepeatedField(com.google.protobuf.C4908q.g r2, java.lang.Object r3) {
                r1 = this;
                boolean r0 = r3 instanceof com.google.protobuf.InterfaceC4889g0.a
                if (r0 == 0) goto La
                com.google.protobuf.g0$a r3 = (com.google.protobuf.InterfaceC4889g0.a) r3
                com.google.protobuf.g0 r3 = r3.buildPartial()
            La:
                com.google.protobuf.a$a r0 = r1.f55904a
                r0.addRepeatedField(r2, r3)
                return r1
        }

        @Override // com.google.protobuf.C4897k0.e
        public final com.google.protobuf.C4917v.b b(com.google.protobuf.C4917v r1, com.google.protobuf.C4908q.b r2, int r3) {
                r0 = this;
                com.google.protobuf.v$b r0 = r1.b(r2, r3)
                return r0
        }

        @Override // com.google.protobuf.C4897k0.e
        public final boolean c() {
                r1 = this;
                com.google.protobuf.a$a r1 = r1.f55904a
                r0 = 0
                boolean r1 = r1.hasField(r0)
                return r1
        }

        @Override // com.google.protobuf.C4897k0.e
        public final com.google.protobuf.T0.d d(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                boolean r0 = r1.w()
                if (r0 == 0) goto L9
                com.google.protobuf.T0$d r0 = com.google.protobuf.T0.d.STRICT
                return r0
            L9:
                r1.i()
                com.google.protobuf.T0$d r0 = com.google.protobuf.T0.d.LOOSE
                return r0
        }

        @Override // com.google.protobuf.C4897k0.e
        public final void e(com.google.protobuf.AbstractC4892i r4, com.google.protobuf.C4919x r5, com.google.protobuf.C4908q.g r6) throws java.io.IOException {
                r3 = this;
                boolean r0 = r6.i()
                com.google.protobuf.p$g r1 = r6.f56419b
                com.google.protobuf.a$a r2 = r3.f55904a
                if (r0 != 0) goto L3b
                boolean r0 = r2.hasField(r6)
                if (r0 == 0) goto L2a
                com.google.protobuf.d0$a r0 = r3.g(r6)
                if (r0 == 0) goto L1c
                int r3 = r1.f56119c
                r4.s(r3, r0, r5)
                return
            L1c:
                com.google.protobuf.d0$a r0 = r2.newBuilderForField(r6)
                java.lang.Object r2 = r2.getField(r6)
                com.google.protobuf.d0 r2 = (com.google.protobuf.InterfaceC4883d0) r2
                r0.mergeFrom(r2)
                goto L2e
            L2a:
                com.google.protobuf.d0$a r0 = r2.newBuilderForField(r6)
            L2e:
                int r1 = r1.f56119c
                r4.s(r1, r0, r5)
                com.google.protobuf.d0 r4 = r0.buildPartial()
                r3.setField(r6, r4)
                return
            L3b:
                com.google.protobuf.d0$a r0 = r2.newBuilderForField(r6)
                int r1 = r1.f56119c
                r4.s(r1, r0, r5)
                com.google.protobuf.d0 r4 = r0.buildPartial()
                r3.addRepeatedField(r6, r4)
                return
        }

        @Override // com.google.protobuf.C4897k0.e
        public final com.google.protobuf.InterfaceC4883d0 f(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.f55904a
                r1 = 0
                r0.newBuilderForField(r1)
                throw r1
        }

        public final com.google.protobuf.InterfaceC4883d0.a g(com.google.protobuf.C4908q.g r2) {
                r1 = this;
                boolean r0 = r1.f55905b
                if (r0 == 0) goto Le
                com.google.protobuf.a$a r0 = r1.f55904a     // Catch: java.lang.UnsupportedOperationException -> Lb
                com.google.protobuf.d0$a r1 = r0.getFieldBuilder(r2)     // Catch: java.lang.UnsupportedOperationException -> Lb
                return r1
            Lb:
                r2 = 0
                r1.f55905b = r2
            Le:
                r1 = 0
                return r1
        }

        @Override // com.google.protobuf.C4897k0.e
        public final com.google.protobuf.C4897k0.e.a getContainerType() {
                r0 = this;
                com.google.protobuf.k0$e$a r0 = com.google.protobuf.C4897k0.e.a.MESSAGE
                return r0
        }

        @Override // com.google.protobuf.C4897k0.e
        public final com.google.protobuf.C4897k0.e setField(com.google.protobuf.C4908q.g r3, java.lang.Object r4) {
                r2 = this;
                boolean r0 = r3.i()
                com.google.protobuf.a$a r1 = r2.f55904a
                if (r0 != 0) goto L1c
                boolean r0 = r4 instanceof com.google.protobuf.InterfaceC4889g0.a
                if (r0 == 0) goto L1c
                com.google.protobuf.d0$a r0 = r2.g(r3)
                if (r4 == r0) goto L1b
                com.google.protobuf.g0$a r4 = (com.google.protobuf.InterfaceC4889g0.a) r4
                com.google.protobuf.g0 r4 = r4.buildPartial()
                r1.setField(r3, r4)
            L1b:
                return r2
            L1c:
                r1.setField(r3, r4)
                return r2
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.k0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements com.google.protobuf.C4897k0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.protobuf.D<com.google.protobuf.C4908q.g> f55906a;

        public c(com.google.protobuf.D<com.google.protobuf.C4908q.g> r1) {
                r0 = this;
                r0.<init>()
                r0.f55906a = r1
                return
        }

        @Override // com.google.protobuf.C4897k0.e
        public final void a(com.google.protobuf.AbstractC4892i r3, com.google.protobuf.C4919x r4, com.google.protobuf.C4908q.g r5) throws java.io.IOException {
                r2 = this;
                boolean r0 = r5.i()
                r1 = 0
                if (r0 != 0) goto L25
                com.google.protobuf.D<com.google.protobuf.q$g> r2 = r2.f55906a
                boolean r0 = r2.l(r5)
                if (r0 == 0) goto L24
                java.lang.Object r0 = r2.h(r5)
                com.google.protobuf.g0 r0 = (com.google.protobuf.InterfaceC4889g0) r0
                com.google.protobuf.g0$a r0 = r0.toBuilder()
                r3.w(r0, r4)
                com.google.protobuf.g0 r3 = r0.buildPartial()
                r2.s(r5, r3)
                return
            L24:
                throw r1
            L25:
                throw r1
        }

        @Override // com.google.protobuf.C4897k0.e
        public final com.google.protobuf.C4897k0.e addRepeatedField(com.google.protobuf.C4908q.g r3, java.lang.Object r4) {
                r2 = this;
                com.google.protobuf.D<com.google.protobuf.q$g> r0 = r2.f55906a
                r0.getClass()
                boolean r1 = r3.i()
                if (r1 == 0) goto L25
                com.google.protobuf.D.t(r3, r4)
                java.lang.Object r1 = r0.h(r3)
                if (r1 != 0) goto L1f
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                com.google.protobuf.E0<T extends com.google.protobuf.D$c<T>, java.lang.Object> r0 = r0.f55637a
                r0.i(r3, r1)
                goto L21
            L1f:
                java.util.List r1 = (java.util.List) r1
            L21:
                r1.add(r4)
                return r2
            L25:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "addRepeatedField() can only be called on repeated fields."
                r2.<init>(r3)
                throw r2
        }

        @Override // com.google.protobuf.C4897k0.e
        public final com.google.protobuf.C4917v.b b(com.google.protobuf.C4917v r1, com.google.protobuf.C4908q.b r2, int r3) {
                r0 = this;
                com.google.protobuf.v$b r0 = r1.b(r2, r3)
                return r0
        }

        @Override // com.google.protobuf.C4897k0.e
        public final boolean c() {
                r1 = this;
                com.google.protobuf.D<com.google.protobuf.q$g> r1 = r1.f55906a
                r0 = 0
                r1.l(r0)
                throw r0
        }

        @Override // com.google.protobuf.C4897k0.e
        public final com.google.protobuf.T0.d d(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                boolean r0 = r1.w()
                if (r0 == 0) goto L9
                com.google.protobuf.T0$d r0 = com.google.protobuf.T0.d.STRICT
                return r0
            L9:
                com.google.protobuf.T0$d r0 = com.google.protobuf.T0.d.LOOSE
                return r0
        }

        @Override // com.google.protobuf.C4897k0.e
        public final void e(com.google.protobuf.AbstractC4892i r4, com.google.protobuf.C4919x r5, com.google.protobuf.C4908q.g r6) throws java.io.IOException {
                r3 = this;
                boolean r0 = r6.i()
                com.google.protobuf.p$g r1 = r6.f56419b
                r2 = 0
                if (r0 != 0) goto L29
                com.google.protobuf.D<com.google.protobuf.q$g> r3 = r3.f55906a
                boolean r0 = r3.l(r6)
                if (r0 == 0) goto L28
                java.lang.Object r0 = r3.h(r6)
                com.google.protobuf.g0 r0 = (com.google.protobuf.InterfaceC4889g0) r0
                com.google.protobuf.g0$a r0 = r0.toBuilder()
                int r1 = r1.f56119c
                r4.s(r1, r0, r5)
                com.google.protobuf.g0 r4 = r0.buildPartial()
                r3.s(r6, r4)
                return
            L28:
                throw r2
            L29:
                throw r2
        }

        @Override // com.google.protobuf.C4897k0.e
        public final com.google.protobuf.InterfaceC4883d0 f(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // com.google.protobuf.C4897k0.e
        public final com.google.protobuf.C4897k0.e.a getContainerType() {
                r0 = this;
                com.google.protobuf.k0$e$a r0 = com.google.protobuf.C4897k0.e.a.EXTENSION_SET
                return r0
        }

        @Override // com.google.protobuf.C4897k0.e
        public final com.google.protobuf.C4897k0.e setField(com.google.protobuf.C4908q.g r2, java.lang.Object r3) {
                r1 = this;
                com.google.protobuf.D<com.google.protobuf.q$g> r0 = r1.f55906a
                r0.s(r2, r3)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.k0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements com.google.protobuf.C4897k0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.protobuf.D.b<com.google.protobuf.C4908q.g> f55907a;

        public d(com.google.protobuf.D.b<com.google.protobuf.C4908q.g> r1) {
                r0 = this;
                r0.<init>()
                r0.f55907a = r1
                return
        }

        @Override // com.google.protobuf.C4897k0.e
        public final void a(com.google.protobuf.AbstractC4892i r3, com.google.protobuf.C4919x r4, com.google.protobuf.C4908q.g r5) throws java.io.IOException {
                r2 = this;
                boolean r0 = r5.i()
                r1 = 0
                if (r0 != 0) goto L28
                com.google.protobuf.D$b<com.google.protobuf.q$g> r2 = r2.f55907a
                boolean r0 = r2.h(r5)
                if (r0 == 0) goto L27
                java.lang.Object r0 = r2.f(r5)
                boolean r1 = r0 instanceof com.google.protobuf.InterfaceC4889g0.a
                if (r1 == 0) goto L1a
                com.google.protobuf.g0$a r0 = (com.google.protobuf.InterfaceC4889g0.a) r0
                goto L23
            L1a:
                com.google.protobuf.g0 r0 = (com.google.protobuf.InterfaceC4889g0) r0
                com.google.protobuf.g0$a r0 = r0.toBuilder()
                r2.o(r5, r0)
            L23:
                r3.w(r0, r4)
                return
            L27:
                throw r1
            L28:
                throw r1
        }

        @Override // com.google.protobuf.C4897k0.e
        public final com.google.protobuf.C4897k0.e addRepeatedField(com.google.protobuf.C4908q.g r2, java.lang.Object r3) {
                r1 = this;
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r1.f55907a
                r0.a(r2, r3)
                return r1
        }

        @Override // com.google.protobuf.C4897k0.e
        public final com.google.protobuf.C4917v.b b(com.google.protobuf.C4917v r1, com.google.protobuf.C4908q.b r2, int r3) {
                r0 = this;
                com.google.protobuf.v$b r0 = r1.b(r2, r3)
                return r0
        }

        @Override // com.google.protobuf.C4897k0.e
        public final boolean c() {
                r1 = this;
                com.google.protobuf.D$b<com.google.protobuf.q$g> r1 = r1.f55907a
                r0 = 0
                r1.h(r0)
                throw r0
        }

        @Override // com.google.protobuf.C4897k0.e
        public final com.google.protobuf.T0.d d(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                boolean r0 = r1.w()
                if (r0 == 0) goto L9
                com.google.protobuf.T0$d r0 = com.google.protobuf.T0.d.STRICT
                return r0
            L9:
                com.google.protobuf.T0$d r0 = com.google.protobuf.T0.d.LOOSE
                return r0
        }

        @Override // com.google.protobuf.C4897k0.e
        public final void e(com.google.protobuf.AbstractC4892i r4, com.google.protobuf.C4919x r5, com.google.protobuf.C4908q.g r6) throws java.io.IOException {
                r3 = this;
                boolean r0 = r6.i()
                com.google.protobuf.p$g r1 = r6.f56419b
                r2 = 0
                if (r0 != 0) goto L2c
                com.google.protobuf.D$b<com.google.protobuf.q$g> r3 = r3.f55907a
                boolean r0 = r3.h(r6)
                if (r0 == 0) goto L2b
                java.lang.Object r0 = r3.f(r6)
                boolean r2 = r0 instanceof com.google.protobuf.InterfaceC4889g0.a
                if (r2 == 0) goto L1c
                com.google.protobuf.g0$a r0 = (com.google.protobuf.InterfaceC4889g0.a) r0
                goto L25
            L1c:
                com.google.protobuf.g0 r0 = (com.google.protobuf.InterfaceC4889g0) r0
                com.google.protobuf.g0$a r0 = r0.toBuilder()
                r3.o(r6, r0)
            L25:
                int r3 = r1.f56119c
                r4.s(r3, r0, r5)
                return
            L2b:
                throw r2
            L2c:
                throw r2
        }

        @Override // com.google.protobuf.C4897k0.e
        public final com.google.protobuf.InterfaceC4883d0 f(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // com.google.protobuf.C4897k0.e
        public final com.google.protobuf.C4897k0.e.a getContainerType() {
                r0 = this;
                com.google.protobuf.k0$e$a r0 = com.google.protobuf.C4897k0.e.a.EXTENSION_SET
                return r0
        }

        @Override // com.google.protobuf.C4897k0.e
        public final com.google.protobuf.C4897k0.e setField(com.google.protobuf.C4908q.g r2, java.lang.Object r3) {
                r1 = this;
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r1.f55907a
                r0.o(r2, r3)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.k0$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {

        /* JADX INFO: renamed from: com.google.protobuf.k0$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final enum a extends java.lang.Enum<com.google.protobuf.C4897k0.e.a> {
            private static final /* synthetic */ com.google.protobuf.C4897k0.e.a[] $VALUES = null;
            public static final com.google.protobuf.C4897k0.e.a EXTENSION_SET = null;
            public static final com.google.protobuf.C4897k0.e.a MESSAGE = null;

            static {
                    com.google.protobuf.k0$e$a r0 = new com.google.protobuf.k0$e$a
                    java.lang.String r1 = "MESSAGE"
                    r2 = 0
                    r0.<init>(r1, r2)
                    com.google.protobuf.C4897k0.e.a.MESSAGE = r0
                    com.google.protobuf.k0$e$a r1 = new com.google.protobuf.k0$e$a
                    java.lang.String r2 = "EXTENSION_SET"
                    r3 = 1
                    r1.<init>(r2, r3)
                    com.google.protobuf.C4897k0.e.a.EXTENSION_SET = r1
                    com.google.protobuf.k0$e$a[] r0 = new com.google.protobuf.C4897k0.e.a[]{r0, r1}
                    com.google.protobuf.C4897k0.e.a.$VALUES = r0
                    return
            }

            public a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public static com.google.protobuf.C4897k0.e.a valueOf(java.lang.String r1) {
                    java.lang.Class<com.google.protobuf.k0$e$a> r0 = com.google.protobuf.C4897k0.e.a.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    com.google.protobuf.k0$e$a r1 = (com.google.protobuf.C4897k0.e.a) r1
                    return r1
            }

            public static com.google.protobuf.C4897k0.e.a[] values() {
                    com.google.protobuf.k0$e$a[] r0 = com.google.protobuf.C4897k0.e.a.$VALUES
                    java.lang.Object r0 = r0.clone()
                    com.google.protobuf.k0$e$a[] r0 = (com.google.protobuf.C4897k0.e.a[]) r0
                    return r0
            }
        }

        void a(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2, com.google.protobuf.C4908q.g r3) throws java.io.IOException;

        com.google.protobuf.C4897k0.e addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2);

        com.google.protobuf.C4917v.b b(com.google.protobuf.C4917v r1, com.google.protobuf.C4908q.b r2, int r3);

        boolean c();

        com.google.protobuf.T0.d d(com.google.protobuf.C4908q.g r1);

        void e(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2, com.google.protobuf.C4908q.g r3) throws java.io.IOException;

        com.google.protobuf.InterfaceC4883d0 f(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws java.io.IOException;

        com.google.protobuf.C4897k0.e.a getContainerType();

        com.google.protobuf.C4897k0.e setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2);
    }

    public static java.lang.String a(java.util.List<java.lang.String> r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        L9:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L24
            java.lang.Object r1 = r3.next()
            java.lang.String r1 = (java.lang.String) r1
            int r2 = r0.length()
            if (r2 <= 0) goto L20
            java.lang.String r2 = ", "
            r0.append(r2)
        L20:
            r0.append(r1)
            goto L9
        L24:
            java.lang.String r3 = r0.toString()
            return r3
    }

    public static void b(com.google.protobuf.InterfaceC4895j0 r6, java.lang.String r7, java.util.ArrayList r8) {
            com.google.protobuf.q$b r0 = r6.getDescriptorForType()
            java.util.List r0 = r0.s()
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L39
            java.lang.Object r1 = r0.next()
            com.google.protobuf.q$g r1 = (com.google.protobuf.C4908q.g) r1
            boolean r2 = r1.v()
            if (r2 == 0) goto Lc
            boolean r2 = r6.hasField(r1)
            if (r2 != 0) goto Lc
            java.lang.StringBuilder r2 = G3.f.c(r7)
            com.google.protobuf.p$g r1 = r1.f56419b
            java.lang.String r1 = r1.getName()
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r8.add(r1)
            goto Lc
        L39:
            java.util.Map r0 = r6.getAllFields()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L45:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L9a
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            com.google.protobuf.q$g r2 = (com.google.protobuf.C4908q.g) r2
            java.lang.Object r1 = r1.getValue()
            com.google.protobuf.q$g$c r3 = r2.f56424g
            com.google.protobuf.q$g$b r3 = r3.e()
            com.google.protobuf.q$g$b r4 = com.google.protobuf.C4908q.g.b.MESSAGE
            if (r3 != r4) goto L45
            boolean r3 = r2.i()
            if (r3 == 0) goto L89
            java.util.List r1 = (java.util.List) r1
            java.util.Iterator r1 = r1.iterator()
            r3 = 0
        L72:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L45
            java.lang.Object r4 = r1.next()
            com.google.protobuf.j0 r4 = (com.google.protobuf.InterfaceC4895j0) r4
            int r5 = r3 + 1
            java.lang.String r3 = e(r7, r2, r3)
            b(r4, r3, r8)
            r3 = r5
            goto L72
        L89:
            boolean r3 = r6.hasField(r2)
            if (r3 == 0) goto L45
            com.google.protobuf.j0 r1 = (com.google.protobuf.InterfaceC4895j0) r1
            r3 = -1
            java.lang.String r2 = e(r7, r2, r3)
            b(r1, r2, r8)
            goto L45
        L9a:
            return
    }

    public static int c(com.google.protobuf.AbstractC4876a r6, java.util.Map r7) {
            com.google.protobuf.q$b r0 = r6.getDescriptorForType()
            com.google.protobuf.p$a r0 = r0.f56386a
            com.google.protobuf.p$k r0 = r0.a()
            boolean r0 = r0.f56243c
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
            r1 = 0
        L15:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L61
            java.lang.Object r2 = r7.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            com.google.protobuf.q$g r3 = (com.google.protobuf.C4908q.g) r3
            java.lang.Object r2 = r2.getValue()
            if (r0 == 0) goto L5c
            com.google.protobuf.p$g r4 = r3.f56419b
            boolean r4 = r4.g()
            if (r4 == 0) goto L5c
            com.google.protobuf.q$g$c r4 = r3.f56424g
            com.google.protobuf.q$g$c r5 = com.google.protobuf.C4908q.g.c.MESSAGE
            if (r4 != r5) goto L5c
            boolean r4 = r3.i()
            if (r4 != 0) goto L5c
            com.google.protobuf.p$g r3 = r3.f56419b
            int r3 = r3.f56119c
            com.google.protobuf.d0 r2 = (com.google.protobuf.InterfaceC4883d0) r2
            r4 = 1
            int r4 = com.google.protobuf.AbstractC4896k.q(r4)
            r5 = 2
            int r4 = r4 * r5
            int r3 = com.google.protobuf.AbstractC4896k.r(r5, r3)
            int r3 = r3 + r4
            r4 = 3
            int r2 = com.google.protobuf.AbstractC4896k.o(r4, r2)
            int r2 = r2 + r3
        L59:
            int r2 = r2 + r1
            r1 = r2
            goto L15
        L5c:
            int r2 = com.google.protobuf.D.f(r3, r2)
            goto L59
        L61:
            com.google.protobuf.M0 r6 = r6.getUnknownFields()
            if (r0 == 0) goto L6d
            int r6 = r6.a()
        L6b:
            int r6 = r6 + r1
            return r6
        L6d:
            int r6 = r6.getSerializedSize()
            goto L6b
    }

    public static boolean d(com.google.protobuf.AbstractC4892i r8, com.google.protobuf.M0.a r9, com.google.protobuf.C4919x r10, com.google.protobuf.C4908q.b r11, com.google.protobuf.C4897k0.e r12, int r13) throws java.io.IOException {
            r0 = 3
            com.google.protobuf.p$a r1 = r11.f56386a
            com.google.protobuf.p$k r1 = r1.a()
            boolean r1 = r1.f56243c
            r2 = 0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L7f
            r1 = 11
            if (r13 != r1) goto L7f
            r13 = r2
            r0 = r13
        L14:
            int r1 = r8.F()
            if (r1 != 0) goto L1b
            goto L47
        L1b:
            r5 = 16
            if (r1 != r5) goto L32
            int r1 = r8.G()
            if (r1 == 0) goto L30
            boolean r4 = r10 instanceof com.google.protobuf.C4917v
            if (r4 == 0) goto L30
            r0 = r10
            com.google.protobuf.v r0 = (com.google.protobuf.C4917v) r0
            com.google.protobuf.v$b r0 = r12.b(r0, r11, r1)
        L30:
            r4 = r1
            goto L14
        L32:
            r5 = 26
            if (r1 != r5) goto L41
            if (r4 == 0) goto L3c
            if (r0 == 0) goto L3c
            com.google.protobuf.x r13 = com.google.protobuf.C4919x.f56479b
        L3c:
            com.google.protobuf.h$h r13 = r8.m()
            goto L14
        L41:
            boolean r1 = r8.I(r1)
            if (r1 != 0) goto L14
        L47:
            r11 = 12
            r8.a(r11)
            if (r13 == 0) goto L181
            if (r4 == 0) goto L181
            if (r0 == 0) goto L6b
            boolean r8 = r12.c()
            if (r8 != 0) goto L63
            com.google.protobuf.x r8 = com.google.protobuf.C4919x.f56479b
            com.google.protobuf.N r8 = new com.google.protobuf.N
            r8.<init>(r13, r10)
            r12.setField(r2, r8)
            return r3
        L63:
            com.google.protobuf.d0 r8 = r12.f(r13, r10)
            r12.setField(r2, r8)
            return r3
        L6b:
            if (r9 == 0) goto L181
            int r8 = com.google.protobuf.M0.b.f55782f
            com.google.protobuf.M0$b$a r8 = new com.google.protobuf.M0$b$a
            r8.<init>()
            r8.a(r13)
            com.google.protobuf.M0$b r8 = r8.c()
            r9.c(r4, r8)
            return r3
        L7f:
            r1 = r13 & 7
            int r5 = r13 >>> 3
            int[] r6 = r11.f56395k
            int r6 = java.util.Arrays.binarySearch(r6, r5)
            if (r6 >= 0) goto L8d
            int r6 = ~r6
            int r6 = r6 - r3
        L8d:
            if (r6 < 0) goto La4
            int[] r7 = r11.l
            r6 = r7[r6]
            if (r5 >= r6) goto La4
            boolean r6 = r10 instanceof com.google.protobuf.C4917v
            if (r6 == 0) goto Lb0
            r6 = r10
            com.google.protobuf.v r6 = (com.google.protobuf.C4917v) r6
            com.google.protobuf.v$b r11 = r12.b(r6, r11, r5)
            if (r11 != 0) goto La3
            goto Lb0
        La3:
            throw r2
        La4:
            com.google.protobuf.k0$e$a r6 = r12.getContainerType()
            com.google.protobuf.k0$e$a r7 = com.google.protobuf.C4897k0.e.a.MESSAGE
            if (r6 != r7) goto Lb0
            com.google.protobuf.q$g r2 = r11.q(r5)
        Lb0:
            r11 = 2
            if (r2 != 0) goto Lb6
        Lb3:
            r1 = r4
            r4 = r3
            goto Ld0
        Lb6:
            com.google.protobuf.T0$b r6 = r2.j()
            com.google.protobuf.D r7 = com.google.protobuf.D.f55636d
            int r6 = r6.e()
            if (r1 != r6) goto Lc4
            r1 = r4
            goto Ld0
        Lc4:
            boolean r6 = r2.u()
            if (r6 == 0) goto Lb3
            r2.j()
            if (r1 != r11) goto Lb3
            r1 = r3
        Ld0:
            if (r4 == 0) goto Lde
            if (r9 == 0) goto Ld9
            boolean r8 = r9.e(r13, r8)
            return r8
        Ld9:
            boolean r8 = r8.I(r13)
            return r8
        Lde:
            if (r1 == 0) goto L13e
            int r10 = r8.x()
            int r10 = r8.k(r10)
            com.google.protobuf.T0$b r11 = r2.j()
            com.google.protobuf.T0$b r13 = com.google.protobuf.T0.b.ENUM
            if (r11 != r13) goto L124
        Lf0:
            int r11 = r8.e()
            if (r11 <= 0) goto L13a
            int r11 = r8.o()
            com.google.protobuf.q$h r13 = r2.f56421d
            com.google.protobuf.q$h$a r13 = r13.r()
            com.google.protobuf.q$h$a r0 = com.google.protobuf.C4908q.h.a.PROTO3
            if (r13 != r0) goto L110
            com.google.protobuf.q$e r13 = r2.q()
            com.google.protobuf.q$f r11 = r13.p(r11)
            r12.addRepeatedField(r2, r11)
            goto Lf0
        L110:
            com.google.protobuf.q$e r13 = r2.q()
            com.google.protobuf.q$f r13 = r13.o(r11)
            if (r13 != 0) goto L120
            if (r9 == 0) goto Lf0
            r9.h(r5, r11)
            goto Lf0
        L120:
            r12.addRepeatedField(r2, r13)
            goto Lf0
        L124:
            int r9 = r8.e()
            if (r9 <= 0) goto L13a
            com.google.protobuf.T0$b r9 = r2.j()
            com.google.protobuf.T0$d r11 = r12.d(r2)
            java.lang.Object r9 = com.google.protobuf.T0.a(r8, r9, r11)
            r12.addRepeatedField(r2, r9)
            goto L124
        L13a:
            r8.j(r10)
            return r3
        L13e:
            int[] r13 = com.google.protobuf.C4897k0.a.f55903a
            com.google.protobuf.q$g$c r1 = r2.f56424g
            int r1 = r1.ordinal()
            r13 = r13[r1]
            if (r13 == r3) goto L195
            if (r13 == r11) goto L191
            if (r13 == r0) goto L15b
            com.google.protobuf.T0$b r9 = r2.j()
            com.google.protobuf.T0$d r10 = r12.d(r2)
            java.lang.Object r8 = com.google.protobuf.T0.a(r8, r9, r10)
            goto L183
        L15b:
            int r8 = r8.o()
            com.google.protobuf.q$h r10 = r2.f56421d
            com.google.protobuf.q$h$a r10 = r10.r()
            com.google.protobuf.q$h$a r11 = com.google.protobuf.C4908q.h.a.PROTO3
            if (r10 != r11) goto L172
            com.google.protobuf.q$e r9 = r2.q()
            com.google.protobuf.q$f r8 = r9.p(r8)
            goto L183
        L172:
            com.google.protobuf.q$e r10 = r2.q()
            com.google.protobuf.q$f r10 = r10.o(r8)
            if (r10 != 0) goto L182
            if (r9 == 0) goto L181
            r9.h(r5, r8)
        L181:
            return r3
        L182:
            r8 = r10
        L183:
            boolean r9 = r2.i()
            if (r9 == 0) goto L18d
            r12.addRepeatedField(r2, r8)
            return r3
        L18d:
            r12.setField(r2, r8)
            return r3
        L191:
            r12.a(r8, r10, r2)
            return r3
        L195:
            r12.e(r8, r10, r2)
            return r3
    }

    public static java.lang.String e(java.lang.String r1, com.google.protobuf.C4908q.g r2, int r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            com.google.protobuf.p$g r1 = r2.f56419b
            boolean r1 = r1.g()
            if (r1 == 0) goto L1d
            r1 = 40
            r0.append(r1)
            java.lang.String r1 = r2.f56420c
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            goto L26
        L1d:
            com.google.protobuf.p$g r1 = r2.f56419b
            java.lang.String r1 = r1.getName()
            r0.append(r1)
        L26:
            r1 = -1
            if (r3 == r1) goto L36
            r1 = 91
            r0.append(r1)
            r0.append(r3)
            r1 = 93
            r0.append(r1)
        L36:
            r1 = 46
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static void f(com.google.protobuf.AbstractC4876a r5, java.util.Map r6, com.google.protobuf.AbstractC4896k r7) throws java.io.IOException {
            com.google.protobuf.q$b r0 = r5.getDescriptorForType()
            com.google.protobuf.p$a r0 = r0.f56386a
            com.google.protobuf.p$k r0 = r0.a()
            boolean r0 = r0.f56243c
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L14:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L4e
            java.lang.Object r1 = r6.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            com.google.protobuf.q$g r2 = (com.google.protobuf.C4908q.g) r2
            java.lang.Object r1 = r1.getValue()
            if (r0 == 0) goto L4a
            com.google.protobuf.p$g r3 = r2.f56419b
            boolean r3 = r3.g()
            if (r3 == 0) goto L4a
            com.google.protobuf.q$g$c r3 = r2.f56424g
            com.google.protobuf.q$g$c r4 = com.google.protobuf.C4908q.g.c.MESSAGE
            if (r3 != r4) goto L4a
            boolean r3 = r2.i()
            if (r3 != 0) goto L4a
            com.google.protobuf.p$g r2 = r2.f56419b
            int r2 = r2.f56119c
            com.google.protobuf.d0 r1 = (com.google.protobuf.InterfaceC4883d0) r1
            r7.M(r2, r1)
            goto L14
        L4a:
            com.google.protobuf.D.w(r2, r1, r7)
            goto L14
        L4e:
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            if (r0 == 0) goto L58
            r5.b(r7)
            return
        L58:
            r5.writeTo(r7)
            return
    }
}
