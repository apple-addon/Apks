package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4911s extends com.google.protobuf.AbstractC4876a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.protobuf.C4908q.b f56457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.protobuf.D<com.google.protobuf.C4908q.g> f56458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.protobuf.C4908q.g[] f56459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.protobuf.M0 f56460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f56461e;

    /* JADX INFO: renamed from: com.google.protobuf.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends com.google.protobuf.AbstractC4880c<com.google.protobuf.C4911s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.protobuf.C4911s f56462a;

        public a(com.google.protobuf.C4911s r1) {
                r0 = this;
                r0.f56462a = r1
                r0.<init>()
                return
        }

        @Override // com.google.protobuf.InterfaceC4912s0
        public final java.lang.Object parsePartialFrom(com.google.protobuf.AbstractC4892i r2, com.google.protobuf.C4919x r3) throws com.google.protobuf.L {
                r1 = this;
                com.google.protobuf.s r1 = r1.f56462a
                com.google.protobuf.q$b r1 = r1.f56457a
                com.google.protobuf.s$c r0 = new com.google.protobuf.s$c
                r0.<init>(r1)
                r0.mergeFrom(r2, r3)     // Catch: java.io.IOException -> L11 com.google.protobuf.L -> L1e
                com.google.protobuf.s r1 = r0.b()
                return r1
            L11:
                r1 = move-exception
                com.google.protobuf.L r2 = new com.google.protobuf.L
                r2.<init>(r1)
                com.google.protobuf.s r1 = r0.b()
                r2.f55777a = r1
                throw r2
            L1e:
                r1 = move-exception
                com.google.protobuf.s r2 = r0.b()
                r1.f55777a = r2
                throw r1
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56463a = null;

        static {
                com.google.protobuf.q$g$c[] r0 = com.google.protobuf.C4908q.g.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.google.protobuf.C4911s.b.f56463a = r0
                com.google.protobuf.q$g$c r1 = com.google.protobuf.C4908q.g.c.ENUM     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.google.protobuf.C4911s.b.f56463a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.google.protobuf.q$g$c r1 = com.google.protobuf.C4908q.g.c.MESSAGE     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                return
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.s$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends com.google.protobuf.AbstractC4876a.AbstractC0645a<com.google.protobuf.C4911s.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.protobuf.C4908q.b f56464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.google.protobuf.D.b<com.google.protobuf.C4908q.g> f56465b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.google.protobuf.C4908q.g[] f56466c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public com.google.protobuf.M0 f56467d;

        public c(com.google.protobuf.C4908q.b r4) {
                r3 = this;
                r3.<init>()
                r3.f56464a = r4
                com.google.protobuf.D r0 = com.google.protobuf.D.f55636d
                com.google.protobuf.D$b r0 = new com.google.protobuf.D$b
                int r1 = com.google.protobuf.E0.f55649h
                com.google.protobuf.D0 r1 = new com.google.protobuf.D0
                r2 = 16
                r1.<init>(r2)
                r0.<init>()
                r0.f55642a = r1
                r1 = 1
                r0.f55644c = r1
                r3.f56465b = r0
                com.google.protobuf.M0 r0 = com.google.protobuf.M0.f55778b
                r3.f56467d = r0
                com.google.protobuf.p$a r4 = r4.f56386a
                java.util.List<com.google.protobuf.p$n> r4 = r4.f56004h
                int r4 = r4.size()
                com.google.protobuf.q$g[] r4 = new com.google.protobuf.C4908q.g[r4]
                r3.f56466c = r4
                return
        }

        public static com.google.protobuf.InterfaceC4883d0.a g(java.lang.Object r3) {
                boolean r0 = r3 instanceof com.google.protobuf.InterfaceC4883d0.a
                if (r0 == 0) goto L7
                com.google.protobuf.d0$a r3 = (com.google.protobuf.InterfaceC4883d0.a) r3
                return r3
            L7:
                boolean r0 = r3 instanceof com.google.protobuf.N
                if (r0 == 0) goto L15
                com.google.protobuf.N r3 = (com.google.protobuf.N) r3
                r3.getClass()
                r0 = 0
                com.google.protobuf.g0 r3 = r3.a(r0)
            L15:
                boolean r0 = r3 instanceof com.google.protobuf.InterfaceC4883d0
                if (r0 == 0) goto L20
                com.google.protobuf.d0 r3 = (com.google.protobuf.InterfaceC4883d0) r3
                com.google.protobuf.d0$a r3 = r3.toBuilder()
                return r3
            L20:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.Class r3 = r3.getClass()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Cannot convert "
                r1.<init>(r2)
                r1.append(r3)
                java.lang.String r3 = " to Message.Builder"
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                r0.<init>(r3)
                throw r0
        }

        public static void i(com.google.protobuf.C4908q.g r2, java.lang.Object r3) {
                int[] r0 = com.google.protobuf.C4911s.b.f56463a
                com.google.protobuf.q$g$c r1 = r2.f56424g
                int r1 = r1.ordinal()
                r0 = r0[r1]
                r1 = 1
                if (r0 == r1) goto L3e
                r1 = 2
                if (r0 == r1) goto L11
                goto L15
            L11:
                boolean r0 = r3 instanceof com.google.protobuf.InterfaceC4883d0.a
                if (r0 != 0) goto L16
            L15:
                return
            L16:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                com.google.protobuf.p$g r1 = r2.f56419b
                int r1 = r1.f56119c
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                com.google.protobuf.T0$b r2 = r2.j()
                com.google.protobuf.T0$c r2 = r2.a()
                java.lang.Class r3 = r3.getClass()
                java.lang.String r3 = r3.getName()
                java.lang.Object[] r2 = new java.lang.Object[]{r1, r2, r3}
                java.lang.String r3 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
                java.lang.String r2 = java.lang.String.format(r3, r2)
                r0.<init>(r2)
                throw r0
            L3e:
                java.nio.charset.Charset r2 = com.google.protobuf.K.f55772a
                r3.getClass()
                boolean r2 = r3 instanceof com.google.protobuf.C4908q.f
                if (r2 == 0) goto L48
                return
            L48:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "DynamicMessage should use EnumValueDescriptor to set Enum Value."
                r2.<init>(r3)
                throw r2
        }

        public final com.google.protobuf.C4911s a() {
                r4 = this;
                boolean r0 = r4.isInitialized()
                if (r0 == 0) goto Lb
                com.google.protobuf.s r4 = r4.b()
                return r4
            Lb:
                com.google.protobuf.s r0 = new com.google.protobuf.s
                com.google.protobuf.D$b<com.google.protobuf.q$g> r1 = r4.f56465b
                r2 = 0
                com.google.protobuf.D r1 = r1.b(r2)
                com.google.protobuf.q$g[] r2 = r4.f56466c
                int r3 = r2.length
                java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)
                com.google.protobuf.q$g[] r2 = (com.google.protobuf.C4908q.g[]) r2
                com.google.protobuf.M0 r3 = r4.f56467d
                com.google.protobuf.q$b r4 = r4.f56464a
                r0.<init>(r4, r1, r2, r3)
                com.google.protobuf.K0 r4 = com.google.protobuf.AbstractC4876a.AbstractC0645a.newUninitializedMessageException(r0)
                throw r4
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r2, java.lang.Object r3) {
                r1 = this;
                r1.h(r2)
                i(r2, r3)
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r1.f56465b
                r0.a(r2, r3)
                return r1
        }

        public final com.google.protobuf.C4911s b() {
                r5 = this;
                com.google.protobuf.q$b r0 = r5.f56464a
                com.google.protobuf.p$a r1 = r0.f56386a
                com.google.protobuf.p$k r1 = r1.a()
                boolean r1 = r1.f56246f
                if (r1 == 0) goto L50
                java.util.List r1 = r0.s()
                java.util.Iterator r1 = r1.iterator()
            L14:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L50
                java.lang.Object r2 = r1.next()
                com.google.protobuf.q$g r2 = (com.google.protobuf.C4908q.g) r2
                boolean r3 = r2.t()
                if (r3 == 0) goto L14
                com.google.protobuf.D$b<com.google.protobuf.q$g> r3 = r5.f56465b
                boolean r3 = r3.h(r2)
                if (r3 != 0) goto L14
                com.google.protobuf.q$g$c r3 = r2.f56424g
                com.google.protobuf.q$g$b r3 = r3.e()
                com.google.protobuf.q$g$b r4 = com.google.protobuf.C4908q.g.b.MESSAGE
                if (r3 != r4) goto L46
                com.google.protobuf.D$b<com.google.protobuf.q$g> r3 = r5.f56465b
                com.google.protobuf.q$b r4 = r2.r()
                com.google.protobuf.s r4 = com.google.protobuf.C4911s.a(r4)
                r3.o(r2, r4)
                goto L14
            L46:
                com.google.protobuf.D$b<com.google.protobuf.q$g> r3 = r5.f56465b
                java.lang.Object r4 = r2.p()
                r3.o(r2, r4)
                goto L14
            L50:
                com.google.protobuf.s r1 = new com.google.protobuf.s
                com.google.protobuf.D$b<com.google.protobuf.q$g> r2 = r5.f56465b
                r3 = 1
                com.google.protobuf.D r2 = r2.b(r3)
                com.google.protobuf.q$g[] r3 = r5.f56466c
                int r4 = r3.length
                java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
                com.google.protobuf.q$g[] r3 = (com.google.protobuf.C4908q.g[]) r3
                com.google.protobuf.M0 r5 = r5.f56467d
                r1.<init>(r0, r2, r3, r5)
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public final /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 build() {
                r0 = this;
                com.google.protobuf.s r0 = r0.a()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public final /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.google.protobuf.s r0 = r0.a()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public final /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 buildPartial() {
                r0 = this;
                com.google.protobuf.s r0 = r0.b()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public final /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.google.protobuf.s r0 = r0.b()
                return r0
        }

        public final com.google.protobuf.C4911s.c c() {
                r4 = this;
                com.google.protobuf.s$c r0 = new com.google.protobuf.s$c
                com.google.protobuf.q$b r1 = r4.f56464a
                r0.<init>(r1)
                com.google.protobuf.D$b<com.google.protobuf.q$g> r1 = r0.f56465b
                com.google.protobuf.D$b<com.google.protobuf.q$g> r2 = r4.f56465b
                r3 = 0
                com.google.protobuf.D r2 = r2.b(r3)
                r1.j(r2)
                com.google.protobuf.M0 r1 = r4.f56467d
                r0.f(r1)
                com.google.protobuf.q$g[] r4 = r4.f56466c
                int r1 = r4.length
                com.google.protobuf.q$g[] r2 = r0.f56466c
                java.lang.System.arraycopy(r4, r3, r2, r3, r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r3 = this;
                com.google.protobuf.D r0 = com.google.protobuf.D.f55636d
                com.google.protobuf.D$b r0 = new com.google.protobuf.D$b
                int r1 = com.google.protobuf.E0.f55649h
                com.google.protobuf.D0 r1 = new com.google.protobuf.D0
                r2 = 16
                r1.<init>(r2)
                r0.<init>()
                r0.f55642a = r1
                r1 = 1
                r0.f55644c = r1
                r3.f56465b = r0
                com.google.protobuf.M0 r0 = com.google.protobuf.M0.f55778b
                r3.f56467d = r0
                return r3
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public final com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r3 = this;
                com.google.protobuf.D r0 = com.google.protobuf.D.f55636d
                com.google.protobuf.D$b r0 = new com.google.protobuf.D$b
                int r1 = com.google.protobuf.E0.f55649h
                com.google.protobuf.D0 r1 = new com.google.protobuf.D0
                r2 = 16
                r1.<init>(r2)
                r0.<init>()
                r0.f55642a = r1
                r1 = 1
                r0.f55644c = r1
                r3.f56465b = r0
                com.google.protobuf.M0 r0 = com.google.protobuf.M0.f55778b
                r3.f56467d = r0
                return r3
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public final com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r3 = this;
                com.google.protobuf.D r0 = com.google.protobuf.D.f55636d
                com.google.protobuf.D$b r0 = new com.google.protobuf.D$b
                int r1 = com.google.protobuf.E0.f55649h
                com.google.protobuf.D0 r1 = new com.google.protobuf.D0
                r2 = 16
                r1.<init>(r2)
                r0.<init>()
                r0.f55642a = r1
                r1 = 1
                r0.f55644c = r1
                r3.f56465b = r0
                com.google.protobuf.M0 r0 = com.google.protobuf.M0.f55778b
                r3.f56467d = r0
                return r3
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r4) {
                r3 = this;
                r3.h(r4)
                com.google.protobuf.q$k r0 = r4.f56427k
                if (r0 == 0) goto L12
                com.google.protobuf.q$g[] r1 = r3.f56466c
                int r0 = r0.f56439a
                r2 = r1[r0]
                if (r2 != r4) goto L12
                r2 = 0
                r1[r0] = r2
            L12:
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r3.f56465b
                r0.c(r4)
                return r3
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r4) {
                r3 = this;
                com.google.protobuf.q$b r0 = r4.f56443e
                com.google.protobuf.q$b r1 = r3.f56464a
                if (r0 != r1) goto L24
                com.google.protobuf.q$g[] r0 = r3.f56466c
                int r4 = r4.f56439a
                r4 = r0[r4]
                if (r4 == 0) goto L23
                r3.h(r4)
                com.google.protobuf.q$k r1 = r4.f56427k
                if (r1 == 0) goto L1e
                int r1 = r1.f56439a
                r2 = r0[r1]
                if (r2 != r4) goto L1e
                r2 = 0
                r0[r1] = r2
            L1e:
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r3.f56465b
                r0.c(r4)
            L23:
                return r3
            L24:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r4 = "OneofDescriptor does not match message type."
                r3.<init>(r4)
                throw r3
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public final com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r4) {
                r3 = this;
                com.google.protobuf.q$b r0 = r4.f56443e
                com.google.protobuf.q$b r1 = r3.f56464a
                if (r0 != r1) goto L24
                com.google.protobuf.q$g[] r0 = r3.f56466c
                int r4 = r4.f56439a
                r4 = r0[r4]
                if (r4 == 0) goto L23
                r3.h(r4)
                com.google.protobuf.q$k r1 = r4.f56427k
                if (r1 == 0) goto L1e
                int r1 = r1.f56439a
                r2 = r0[r1]
                if (r2 != r4) goto L1e
                r2 = 0
                r0[r1] = r2
            L1e:
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r3.f56465b
                r0.c(r4)
            L23:
                return r3
            L24:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r4 = "OneofDescriptor does not match message type."
                r3.<init>(r4)
                throw r3
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public final /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.google.protobuf.s$c r0 = r0.c()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public final /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.google.protobuf.s$c r0 = r0.c()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public final /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.google.protobuf.s$c r0 = r0.c()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public final /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.google.protobuf.s$c r0 = r0.c()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public final /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.google.protobuf.s$c r0 = r0.c()
                return r0
        }

        public final com.google.protobuf.C4911s.c e(com.google.protobuf.InterfaceC4883d0 r6) {
                r5 = this;
                boolean r0 = r6 instanceof com.google.protobuf.C4911s
                if (r0 == 0) goto L44
                com.google.protobuf.s r6 = (com.google.protobuf.C4911s) r6
                com.google.protobuf.q$b r0 = r6.f56457a
                com.google.protobuf.q$b r1 = r5.f56464a
                if (r0 != r1) goto L3c
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r5.f56465b
                com.google.protobuf.D<com.google.protobuf.q$g> r1 = r6.f56458b
                r0.j(r1)
                com.google.protobuf.M0 r0 = r6.f56460d
                r5.f(r0)
                r0 = 0
            L19:
                com.google.protobuf.q$g[] r1 = r5.f56466c
                int r2 = r1.length
                if (r0 >= r2) goto L3b
                r2 = r1[r0]
                com.google.protobuf.q$g[] r3 = r6.f56459c
                if (r2 != 0) goto L29
                r2 = r3[r0]
                r1[r0] = r2
                goto L38
            L29:
                r4 = r3[r0]
                if (r4 == 0) goto L38
                if (r2 == r4) goto L38
                com.google.protobuf.D$b<com.google.protobuf.q$g> r4 = r5.f56465b
                r4.c(r2)
                r2 = r3[r0]
                r1[r0] = r2
            L38:
                int r0 = r0 + 1
                goto L19
            L3b:
                return r5
            L3c:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r6 = "mergeFrom(Message) can only merge messages of the same type."
                r5.<init>(r6)
                throw r5
            L44:
                com.google.protobuf.a$a r5 = super.mergeFrom(r6)
                com.google.protobuf.s$c r5 = (com.google.protobuf.C4911s.c) r5
                return r5
        }

        public final void f(com.google.protobuf.M0 r3) {
                r2 = this;
                com.google.protobuf.M0 r0 = r2.f56467d
                com.google.protobuf.M0 r1 = com.google.protobuf.M0.f55778b
                com.google.protobuf.M0$a r1 = new com.google.protobuf.M0$a
                r1.<init>()
                r1.g(r0)
                r1.g(r3)
                com.google.protobuf.M0 r3 = r1.a()
                r2.f56467d = r3
                return
        }

        @Override // com.google.protobuf.InterfaceC4895j0
        public final java.util.Map<com.google.protobuf.C4908q.g, java.lang.Object> getAllFields() {
                r0 = this;
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r0.f56465b
                java.util.Map r0 = r0.e()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = r0.f56464a
                com.google.protobuf.s r0 = com.google.protobuf.C4911s.a(r0)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = r0.f56464a
                com.google.protobuf.s r0 = com.google.protobuf.C4911s.a(r0)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = r0.f56464a
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4895j0
        public final java.lang.Object getField(com.google.protobuf.C4908q.g r2) {
                r1 = this;
                r1.h(r2)
                com.google.protobuf.D$b<com.google.protobuf.q$g> r1 = r1.f56465b
                java.lang.Object r1 = r1.f(r2)
                r0 = 1
                java.lang.Object r1 = com.google.protobuf.D.b.m(r2, r1, r0)
                if (r1 != 0) goto L30
                boolean r1 = r2.i()
                if (r1 == 0) goto L19
                java.util.List r1 = java.util.Collections.EMPTY_LIST
                return r1
            L19:
                com.google.protobuf.q$g$c r1 = r2.f56424g
                com.google.protobuf.q$g$b r1 = r1.e()
                com.google.protobuf.q$g$b r0 = com.google.protobuf.C4908q.g.b.MESSAGE
                if (r1 != r0) goto L2c
                com.google.protobuf.q$b r1 = r2.r()
                com.google.protobuf.s r1 = com.google.protobuf.C4911s.a(r1)
                return r1
            L2c:
                java.lang.Object r1 = r2.p()
            L30:
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public final com.google.protobuf.InterfaceC4883d0.a getFieldBuilder(com.google.protobuf.C4908q.g r3) {
                r2 = this;
                r2.h(r3)
                boolean r0 = r3.s()
                if (r0 != 0) goto L37
                com.google.protobuf.q$g$c r0 = r3.f56424g
                com.google.protobuf.q$g$b r0 = r0.e()
                com.google.protobuf.q$g$b r1 = com.google.protobuf.C4908q.g.b.MESSAGE
                if (r0 != r1) goto L2f
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r2.f56465b
                java.lang.Object r0 = r0.f(r3)
                if (r0 != 0) goto L25
                com.google.protobuf.s$c r0 = new com.google.protobuf.s$c
                com.google.protobuf.q$b r1 = r3.r()
                r0.<init>(r1)
                goto L29
            L25:
                com.google.protobuf.d0$a r0 = g(r0)
            L29:
                com.google.protobuf.D$b<com.google.protobuf.q$g> r2 = r2.f56465b
                r2.o(r3, r0)
                return r0
            L2f:
                java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
                java.lang.String r3 = "getFieldBuilder() called on a non-Message type."
                r2.<init>(r3)
                throw r2
            L37:
                java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
                java.lang.String r3 = "Nested builder not supported for map fields."
                r2.<init>(r3)
                throw r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r3) {
                r2 = this;
                com.google.protobuf.q$b r0 = r3.f56443e
                com.google.protobuf.q$b r1 = r2.f56464a
                if (r0 != r1) goto Ld
                com.google.protobuf.q$g[] r2 = r2.f56466c
                int r3 = r3.f56439a
                r2 = r2[r3]
                return r2
            Ld:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "OneofDescriptor does not match message type."
                r2.<init>(r3)
                throw r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.google.protobuf.InterfaceC4883d0.a getRepeatedFieldBuilder(com.google.protobuf.C4908q.g r3, int r4) {
                r2 = this;
                r2.h(r3)
                boolean r0 = r3.s()
                if (r0 != 0) goto L2b
                com.google.protobuf.q$g$c r0 = r3.f56424g
                com.google.protobuf.q$g$b r0 = r0.e()
                com.google.protobuf.q$g$b r1 = com.google.protobuf.C4908q.g.b.MESSAGE
                if (r0 != r1) goto L23
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r2.f56465b
                java.lang.Object r0 = r0.g(r3, r4)
                com.google.protobuf.d0$a r0 = g(r0)
                com.google.protobuf.D$b<com.google.protobuf.q$g> r2 = r2.f56465b
                r2.p(r3, r4, r0)
                return r0
            L23:
                java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
                java.lang.String r3 = "getRepeatedFieldBuilder() called on a non-Message type."
                r2.<init>(r3)
                throw r2
            L2b:
                java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
                java.lang.String r3 = "Map fields cannot be repeated"
                r2.<init>(r3)
                throw r2
        }

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final com.google.protobuf.M0 getUnknownFields() {
                r0 = this;
                com.google.protobuf.M0 r0 = r0.f56467d
                return r0
        }

        public final void h(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.q$b r1 = r1.f56425h
                com.google.protobuf.q$b r0 = r0.f56464a
                if (r1 != r0) goto L7
                return
            L7:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "FieldDescriptor does not match message type."
                r0.<init>(r1)
                throw r0
        }

        @Override // com.google.protobuf.InterfaceC4895j0
        public final boolean hasField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                r0.h(r1)
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r0.f56465b
                boolean r0 = r0.h(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final boolean hasOneof(com.google.protobuf.C4908q.k r3) {
                r2 = this;
                com.google.protobuf.q$b r0 = r3.f56443e
                com.google.protobuf.q$b r1 = r2.f56464a
                if (r0 != r1) goto L12
                com.google.protobuf.q$g[] r2 = r2.f56466c
                int r3 = r3.f56439a
                r2 = r2[r3]
                if (r2 != 0) goto L10
                r2 = 0
                return r2
            L10:
                r2 = 1
                return r2
            L12:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "OneofDescriptor does not match message type."
                r2.<init>(r3)
                throw r2
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r3 = this;
                com.google.protobuf.q$b r0 = r3.f56464a
                java.util.List r0 = r0.s()
                java.util.Iterator r0 = r0.iterator()
            La:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L26
                java.lang.Object r1 = r0.next()
                com.google.protobuf.q$g r1 = (com.google.protobuf.C4908q.g) r1
                boolean r2 = r1.v()
                if (r2 == 0) goto La
                com.google.protobuf.D$b<com.google.protobuf.q$g> r2 = r3.f56465b
                boolean r1 = r2.h(r1)
                if (r1 != 0) goto La
                r3 = 0
                return r3
            L26:
                com.google.protobuf.D$b<com.google.protobuf.q$g> r3 = r3.f56465b
                boolean r3 = r3.i()
                return r3
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public final /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.google.protobuf.s$c r0 = r0.e(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public final /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.google.protobuf.s$c r0 = r0.e(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                r0.f(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                r0.f(r1)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final com.google.protobuf.InterfaceC4883d0.a newBuilderForField(com.google.protobuf.C4908q.g r2) {
                r1 = this;
                r1.h(r2)
                com.google.protobuf.q$g$c r1 = r2.f56424g
                com.google.protobuf.q$g$b r1 = r1.e()
                com.google.protobuf.q$g$b r0 = com.google.protobuf.C4908q.g.b.MESSAGE
                if (r1 != r0) goto L17
                com.google.protobuf.s$c r1 = new com.google.protobuf.s$c
                com.google.protobuf.q$b r2 = r2.r()
                r1.<init>(r2)
                return r1
            L17:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "newBuilderForField is only valid for fields with message type."
                r1.<init>(r2)
                throw r1
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r5, java.lang.Object r6) {
                r4 = this;
                r4.h(r5)
                boolean r0 = r5.i()
                if (r0 == 0) goto L1e
                r0 = r6
                java.util.List r0 = (java.util.List) r0
                java.util.Iterator r0 = r0.iterator()
            L10:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L21
                java.lang.Object r1 = r0.next()
                i(r5, r1)
                goto L10
            L1e:
                i(r5, r6)
            L21:
                com.google.protobuf.q$k r0 = r5.f56427k
                if (r0 == 0) goto L37
                com.google.protobuf.q$g[] r1 = r4.f56466c
                int r0 = r0.f56439a
                r2 = r1[r0]
                if (r2 == 0) goto L34
                if (r2 == r5) goto L34
                com.google.protobuf.D$b<com.google.protobuf.q$g> r3 = r4.f56465b
                r3.c(r2)
            L34:
                r1[r0] = r5
                goto L61
            L37:
                com.google.protobuf.q$h r0 = r5.f56421d
                com.google.protobuf.q$h$a r0 = r0.r()
                com.google.protobuf.q$h$a r1 = com.google.protobuf.C4908q.h.a.PROTO3
                if (r0 != r1) goto L61
                boolean r0 = r5.i()
                if (r0 != 0) goto L61
                com.google.protobuf.q$g$c r0 = r5.f56424g
                com.google.protobuf.q$g$b r0 = r0.e()
                com.google.protobuf.q$g$b r1 = com.google.protobuf.C4908q.g.b.MESSAGE
                if (r0 == r1) goto L61
                java.lang.Object r0 = r5.p()
                boolean r0 = r6.equals(r0)
                if (r0 == 0) goto L61
                com.google.protobuf.D$b<com.google.protobuf.q$g> r6 = r4.f56465b
                r6.c(r5)
                return r4
            L61:
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r4.f56465b
                r0.o(r5, r6)
                return r4
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                r0.f56467d = r1
                return r0
        }
    }

    public C4911s(com.google.protobuf.C4908q.b r2, com.google.protobuf.D<com.google.protobuf.C4908q.g> r3, com.google.protobuf.C4908q.g[] r4, com.google.protobuf.M0 r5) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f56461e = r0
            r1.f56457a = r2
            r1.f56458b = r3
            r1.f56459c = r4
            r1.f56460d = r5
            return
    }

    public static com.google.protobuf.C4911s a(com.google.protobuf.C4908q.b r4) {
            com.google.protobuf.p$a r0 = r4.f56386a
            java.util.List<com.google.protobuf.p$n> r0 = r0.f56004h
            int r0 = r0.size()
            com.google.protobuf.q$g[] r0 = new com.google.protobuf.C4908q.g[r0]
            com.google.protobuf.s r1 = new com.google.protobuf.s
            com.google.protobuf.D r2 = com.google.protobuf.D.f55636d
            com.google.protobuf.M0 r3 = com.google.protobuf.M0.f55778b
            r1.<init>(r4, r2, r0, r3)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4895j0
    public final java.util.Map<com.google.protobuf.C4908q.g, java.lang.Object> getAllFields() {
            r0 = this;
            com.google.protobuf.D<com.google.protobuf.q$g> r0 = r0.f56458b
            java.util.Map r0 = r0.g()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.google.protobuf.q$b r0 = r0.f56457a
            com.google.protobuf.s r0 = a(r0)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.google.protobuf.q$b r0 = r0.f56457a
            com.google.protobuf.s r0 = a(r0)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.C4908q.b getDescriptorForType() {
            r0 = this;
            com.google.protobuf.q$b r0 = r0.f56457a
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4895j0
    public final java.lang.Object getField(com.google.protobuf.C4908q.g r3) {
            r2 = this;
            com.google.protobuf.q$b r0 = r3.f56425h
            com.google.protobuf.q$b r1 = r2.f56457a
            if (r0 != r1) goto L2f
            com.google.protobuf.D<com.google.protobuf.q$g> r2 = r2.f56458b
            java.lang.Object r2 = r2.h(r3)
            if (r2 != 0) goto L2e
            boolean r2 = r3.i()
            if (r2 == 0) goto L17
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            return r2
        L17:
            com.google.protobuf.q$g$c r2 = r3.f56424g
            com.google.protobuf.q$g$b r2 = r2.e()
            com.google.protobuf.q$g$b r0 = com.google.protobuf.C4908q.g.b.MESSAGE
            if (r2 != r0) goto L2a
            com.google.protobuf.q$b r2 = r3.r()
            com.google.protobuf.s r2 = a(r2)
            return r2
        L2a:
            java.lang.Object r2 = r3.p()
        L2e:
            return r2
        L2f:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "FieldDescriptor does not match message type."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.google.protobuf.AbstractC4876a
    public final com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r3) {
            r2 = this;
            com.google.protobuf.q$b r0 = r3.f56443e
            com.google.protobuf.q$b r1 = r2.f56457a
            if (r0 != r1) goto Ld
            com.google.protobuf.q$g[] r2 = r2.f56459c
            int r3 = r3.f56439a
            r2 = r2[r3]
            return r2
        Ld:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "OneofDescriptor does not match message type."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public final com.google.protobuf.InterfaceC4912s0<com.google.protobuf.C4911s> getParserForType() {
            r1 = this;
            com.google.protobuf.s$a r0 = new com.google.protobuf.s$a
            r0.<init>(r1)
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public final int getSerializedSize() {
            r3 = this;
            int r0 = r3.f56461e
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            com.google.protobuf.q$b r0 = r3.f56457a
            com.google.protobuf.p$a r0 = r0.f56386a
            com.google.protobuf.p$k r0 = r0.a()
            boolean r0 = r0.f56243c
            com.google.protobuf.M0 r1 = r3.f56460d
            com.google.protobuf.D<com.google.protobuf.q$g> r2 = r3.f56458b
            if (r0 == 0) goto L20
            int r0 = r2.i()
            int r1 = r1.a()
        L1e:
            int r1 = r1 + r0
            goto L29
        L20:
            int r0 = r2.k()
            int r1 = r1.getSerializedSize()
            goto L1e
        L29:
            r3.f56461e = r1
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.f56460d
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4895j0
    public final boolean hasField(com.google.protobuf.C4908q.g r3) {
            r2 = this;
            com.google.protobuf.q$b r0 = r3.f56425h
            com.google.protobuf.q$b r1 = r2.f56457a
            if (r0 != r1) goto Ld
            com.google.protobuf.D<com.google.protobuf.q$g> r2 = r2.f56458b
            boolean r2 = r2.l(r3)
            return r2
        Ld:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "FieldDescriptor does not match message type."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.google.protobuf.AbstractC4876a
    public final boolean hasOneof(com.google.protobuf.C4908q.k r3) {
            r2 = this;
            com.google.protobuf.q$b r0 = r3.f56443e
            com.google.protobuf.q$b r1 = r2.f56457a
            if (r0 != r1) goto L12
            com.google.protobuf.q$g[] r2 = r2.f56459c
            int r3 = r3.f56439a
            r2 = r2[r3]
            if (r2 != 0) goto L10
            r2 = 0
            return r2
        L10:
            r2 = 1
            return r2
        L12:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "OneofDescriptor does not match message type."
            r2.<init>(r3)
            throw r2
    }

    @Override // com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
            r4 = this;
            com.google.protobuf.q$b r0 = r4.f56457a
            java.util.List r0 = r0.s()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            com.google.protobuf.D<com.google.protobuf.q$g> r2 = r4.f56458b
            if (r1 == 0) goto L26
            java.lang.Object r1 = r0.next()
            com.google.protobuf.q$g r1 = (com.google.protobuf.C4908q.g) r1
            boolean r3 = r1.v()
            if (r3 == 0) goto La
            boolean r1 = r2.l(r1)
            if (r1 != 0) goto La
            r4 = 0
            return r4
        L26:
            boolean r4 = r2.m()
            return r4
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r1 = this;
            com.google.protobuf.s$c r0 = new com.google.protobuf.s$c
            com.google.protobuf.q$b r1 = r1.f56457a
            r0.<init>(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r1 = this;
            com.google.protobuf.s$c r0 = new com.google.protobuf.s$c
            com.google.protobuf.q$b r1 = r1.f56457a
            r0.<init>(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r2 = this;
            com.google.protobuf.s$c r0 = new com.google.protobuf.s$c
            com.google.protobuf.q$b r1 = r2.f56457a
            r0.<init>(r1)
            com.google.protobuf.s$c r2 = r0.e(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r2 = this;
            com.google.protobuf.s$c r0 = new com.google.protobuf.s$c
            com.google.protobuf.q$b r1 = r2.f56457a
            r0.<init>(r1)
            com.google.protobuf.s$c r2 = r0.e(r2)
            return r2
    }

    @Override // com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public final void writeTo(com.google.protobuf.AbstractC4896k r5) throws java.io.IOException {
            r4 = this;
            com.google.protobuf.q$b r0 = r4.f56457a
            com.google.protobuf.p$a r0 = r0.f56386a
            com.google.protobuf.p$k r0 = r0.a()
            boolean r0 = r0.f56243c
            com.google.protobuf.M0 r1 = r4.f56460d
            r2 = 0
            com.google.protobuf.D<com.google.protobuf.q$g> r4 = r4.f56458b
            if (r0 == 0) goto L41
        L11:
            com.google.protobuf.E0<T extends com.google.protobuf.D$c<T>, java.lang.Object> r0 = r4.f55637a
            java.util.List<com.google.protobuf.E0<K, V>$d> r3 = r0.f55651b
            int r3 = r3.size()
            if (r2 >= r3) goto L25
            java.util.Map$Entry r0 = r0.c(r2)
            com.google.protobuf.D.x(r0, r5)
            int r2 = r2 + 1
            goto L11
        L25:
            java.lang.Iterable r4 = r0.d()
            java.util.Iterator r4 = r4.iterator()
        L2d:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L3d
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            com.google.protobuf.D.x(r0, r5)
            goto L2d
        L3d:
            r1.b(r5)
            return
        L41:
            com.google.protobuf.E0<T extends com.google.protobuf.D$c<T>, java.lang.Object> r0 = r4.f55637a
            java.util.List<com.google.protobuf.E0<K, V>$d> r3 = r0.f55651b
            int r3 = r3.size()
            if (r2 >= r3) goto L5f
            java.util.Map$Entry r0 = r0.c(r2)
            java.lang.Object r3 = r0.getKey()
            com.google.protobuf.D$c r3 = (com.google.protobuf.D.c) r3
            java.lang.Object r0 = r0.getValue()
            com.google.protobuf.D.w(r3, r0, r5)
            int r2 = r2 + 1
            goto L41
        L5f:
            java.lang.Iterable r4 = r0.d()
            java.util.Iterator r4 = r4.iterator()
        L67:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L81
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            com.google.protobuf.D$c r2 = (com.google.protobuf.D.c) r2
            java.lang.Object r0 = r0.getValue()
            com.google.protobuf.D.w(r2, r0, r5)
            goto L67
        L81:
            r1.writeTo(r5)
            return
    }
}
