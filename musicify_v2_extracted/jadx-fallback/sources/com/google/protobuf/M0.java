package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M0 implements com.google.protobuf.InterfaceC4889g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.protobuf.M0 f55778b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.protobuf.M0.c f55779c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.TreeMap<java.lang.Integer, com.google.protobuf.M0.b> f55780a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.google.protobuf.InterfaceC4889g0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.TreeMap<java.lang.Integer, com.google.protobuf.M0.b.a> f55781a;

        public a() {
                r1 = this;
                r1.<init>()
                java.util.TreeMap r0 = new java.util.TreeMap
                r0.<init>()
                r1.f55781a = r0
                return
        }

        public final com.google.protobuf.M0 a() {
                r3 = this;
                java.util.TreeMap<java.lang.Integer, com.google.protobuf.M0$b$a> r3 = r3.f55781a
                boolean r0 = r3.isEmpty()
                if (r0 == 0) goto Lb
                com.google.protobuf.M0 r3 = com.google.protobuf.M0.f55778b
                return r3
            Lb:
                java.util.TreeMap r0 = new java.util.TreeMap
                r0.<init>()
                java.util.Set r3 = r3.entrySet()
                java.util.Iterator r3 = r3.iterator()
            L18:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L36
                java.lang.Object r1 = r3.next()
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r2 = r1.getKey()
                java.lang.Object r1 = r1.getValue()
                com.google.protobuf.M0$b$a r1 = (com.google.protobuf.M0.b.a) r1
                com.google.protobuf.M0$b r1 = r1.c()
                r0.put(r2, r1)
                goto L18
            L36:
                com.google.protobuf.M0 r3 = new com.google.protobuf.M0
                r3.<init>(r0)
                return r3
        }

        public final com.google.protobuf.M0.b.a b(int r2) {
                r1 = this;
                if (r2 != 0) goto L4
                r1 = 0
                return r1
            L4:
                java.util.TreeMap<java.lang.Integer, com.google.protobuf.M0$b$a> r1 = r1.f55781a
                java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                java.lang.Object r0 = r1.get(r0)
                com.google.protobuf.M0$b$a r0 = (com.google.protobuf.M0.b.a) r0
                if (r0 != 0) goto L20
                int r0 = com.google.protobuf.M0.b.f55782f
                com.google.protobuf.M0$b$a r0 = new com.google.protobuf.M0$b$a
                r0.<init>()
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r1.put(r2, r0)
            L20:
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public final /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.google.protobuf.M0 r0 = r0.a()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public final com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.google.protobuf.M0 r0 = r0.a()
                return r0
        }

        public final void c(int r4, com.google.protobuf.M0.b r5) {
                r3 = this;
                java.lang.String r0 = " is not a valid field number."
                if (r4 <= 0) goto L41
                java.util.TreeMap<java.lang.Integer, com.google.protobuf.M0$b$a> r1 = r3.f55781a
                java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
                boolean r2 = r1.containsKey(r2)
                if (r2 == 0) goto L18
                com.google.protobuf.M0$b$a r3 = r3.b(r4)
                r3.e(r5)
                return
            L18:
                if (r4 <= 0) goto L2c
                java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
                int r4 = com.google.protobuf.M0.b.f55782f
                com.google.protobuf.M0$b$a r4 = new com.google.protobuf.M0$b$a
                r4.<init>()
                r4.e(r5)
                r1.put(r3, r4)
                return
            L2c:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                r5.append(r4)
                r5.append(r0)
                java.lang.String r4 = r5.toString()
                r3.<init>(r4)
                throw r3
            L41:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                r5.append(r4)
                r5.append(r0)
                java.lang.String r4 = r5.toString()
                r3.<init>(r4)
                throw r3
        }

        public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r4 = this;
                com.google.protobuf.M0 r0 = com.google.protobuf.M0.f55778b
                com.google.protobuf.M0$a r0 = new com.google.protobuf.M0$a
                r0.<init>()
                java.util.TreeMap<java.lang.Integer, com.google.protobuf.M0$b$a> r4 = r4.f55781a
                java.util.Set r4 = r4.entrySet()
                java.util.Iterator r4 = r4.iterator()
            L11:
                boolean r1 = r4.hasNext()
                if (r1 == 0) goto L33
                java.lang.Object r1 = r4.next()
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r2 = r1.getKey()
                java.lang.Integer r2 = (java.lang.Integer) r2
                java.lang.Object r1 = r1.getValue()
                com.google.protobuf.M0$b$a r1 = (com.google.protobuf.M0.b.a) r1
                java.util.TreeMap<java.lang.Integer, com.google.protobuf.M0$b$a> r3 = r0.f55781a
                com.google.protobuf.M0$b$a r1 = r1.d()
                r3.put(r2, r1)
                goto L11
            L33:
                return r0
        }

        public final boolean e(int r5, com.google.protobuf.AbstractC4892i r6) throws java.io.IOException {
                r4 = this;
                r0 = 3
                int r1 = r5 >>> 3
                r5 = r5 & 7
                r2 = 1
                if (r5 == 0) goto L93
                if (r5 == r2) goto L72
                r3 = 2
                if (r5 == r3) goto L66
                if (r5 == r0) goto L3d
                r0 = 4
                if (r5 == r0) goto L3b
                r0 = 5
                if (r5 != r0) goto L36
                com.google.protobuf.M0$b$a r4 = r4.b(r1)
                int r5 = r6.p()
                com.google.protobuf.M0$b r6 = r4.f55788a
                java.util.List<java.lang.Integer> r0 = r6.f55784b
                if (r0 != 0) goto L2a
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r6.f55784b = r0
            L2a:
                com.google.protobuf.M0$b r4 = r4.f55788a
                java.util.List<java.lang.Integer> r4 = r4.f55784b
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                r4.add(r5)
                return r2
            L36:
                com.google.protobuf.L$a r4 = com.google.protobuf.L.d()
                throw r4
            L3b:
                r4 = 0
                return r4
            L3d:
                com.google.protobuf.M0 r5 = com.google.protobuf.M0.f55778b
                com.google.protobuf.M0$a r5 = new com.google.protobuf.M0$a
                r5.<init>()
                com.google.protobuf.v r0 = com.google.protobuf.C4917v.f56468h
                r6.s(r1, r5, r0)
                com.google.protobuf.M0$b$a r4 = r4.b(r1)
                com.google.protobuf.M0 r5 = r5.a()
                com.google.protobuf.M0$b r6 = r4.f55788a
                java.util.List<com.google.protobuf.M0> r0 = r6.f55787e
                if (r0 != 0) goto L5e
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r6.f55787e = r0
            L5e:
                com.google.protobuf.M0$b r4 = r4.f55788a
                java.util.List<com.google.protobuf.M0> r4 = r4.f55787e
                r4.add(r5)
                return r2
            L66:
                com.google.protobuf.M0$b$a r4 = r4.b(r1)
                com.google.protobuf.h$h r5 = r6.m()
                r4.a(r5)
                return r2
            L72:
                com.google.protobuf.M0$b$a r4 = r4.b(r1)
                long r5 = r6.q()
                com.google.protobuf.M0$b r0 = r4.f55788a
                java.util.List<java.lang.Long> r1 = r0.f55785c
                if (r1 != 0) goto L87
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r0.f55785c = r1
            L87:
                com.google.protobuf.M0$b r4 = r4.f55788a
                java.util.List<java.lang.Long> r4 = r4.f55785c
                java.lang.Long r5 = java.lang.Long.valueOf(r5)
                r4.add(r5)
                return r2
            L93:
                com.google.protobuf.M0$b$a r4 = r4.b(r1)
                long r5 = r6.u()
                r4.b(r5)
                return r2
        }

        public final void f(com.google.protobuf.AbstractC4892i r2) throws java.io.IOException {
                r1 = this;
            L0:
                int r0 = r2.F()
                if (r0 == 0) goto Lc
                boolean r0 = r1.e(r0, r2)
                if (r0 != 0) goto L0
            Lc:
                return
        }

        public final void g(com.google.protobuf.M0 r3) {
                r2 = this;
                com.google.protobuf.M0 r0 = com.google.protobuf.M0.f55778b
                if (r3 == r0) goto L2e
                java.util.TreeMap<java.lang.Integer, com.google.protobuf.M0$b> r3 = r3.f55780a
                java.util.Set r3 = r3.entrySet()
                java.util.Iterator r3 = r3.iterator()
            Le:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L2e
                java.lang.Object r0 = r3.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r1 = r0.getKey()
                java.lang.Integer r1 = (java.lang.Integer) r1
                int r1 = r1.intValue()
                java.lang.Object r0 = r0.getValue()
                com.google.protobuf.M0$b r0 = (com.google.protobuf.M0.b) r0
                r2.c(r1, r0)
                goto Le
            L2e:
                return
        }

        public final void h(int r1, int r2) {
                r0 = this;
                if (r1 <= 0) goto Lb
                com.google.protobuf.M0$b$a r0 = r0.b(r1)
                long r1 = (long) r2
                r0.b(r1)
                return
            Lb:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r1)
                java.lang.String r1 = " is not a valid field number."
                r2.append(r1)
                java.lang.String r1 = r2.toString()
                r0.<init>(r1)
                throw r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a
        public final com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                r0.f(r1)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a
        public final com.google.protobuf.InterfaceC4889g0.a mergeFrom(byte[] r3) throws com.google.protobuf.L {
                r2 = this;
                int r0 = r3.length     // Catch: java.io.IOException -> Ld com.google.protobuf.L -> Lf
                r1 = 0
                com.google.protobuf.i$a r3 = com.google.protobuf.AbstractC4892i.h(r3, r1, r0, r1)     // Catch: java.io.IOException -> Ld com.google.protobuf.L -> Lf
                r2.f(r3)     // Catch: java.io.IOException -> Ld com.google.protobuf.L -> Lf
                r3.a(r1)     // Catch: java.io.IOException -> Ld com.google.protobuf.L -> Lf
                return r2
            Ld:
                r2 = move-exception
                goto L11
            Lf:
                r2 = move-exception
                goto L19
            L11:
                java.lang.RuntimeException r3 = new java.lang.RuntimeException
                java.lang.String r0 = "Reading from a byte array threw an IOException (should never happen)."
                r3.<init>(r0, r2)
                throw r3
            L19:
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f55782f = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.List<java.lang.Long> f55783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.List<java.lang.Integer> f55784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.util.List<java.lang.Long> f55785c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.util.List<com.google.protobuf.AbstractC4890h> f55786d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.util.List<com.google.protobuf.M0> f55787e;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public com.google.protobuf.M0.b f55788a;

            public a() {
                    r1 = this;
                    r1.<init>()
                    com.google.protobuf.M0$b r0 = new com.google.protobuf.M0$b
                    r0.<init>()
                    r1.f55788a = r0
                    return
            }

            public final void a(com.google.protobuf.AbstractC4890h r3) {
                    r2 = this;
                    com.google.protobuf.M0$b r0 = r2.f55788a
                    java.util.List<com.google.protobuf.h> r1 = r0.f55786d
                    if (r1 != 0) goto Ld
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    r0.f55786d = r1
                Ld:
                    com.google.protobuf.M0$b r2 = r2.f55788a
                    java.util.List<com.google.protobuf.h> r2 = r2.f55786d
                    r2.add(r3)
                    return
            }

            public final void b(long r3) {
                    r2 = this;
                    com.google.protobuf.M0$b r0 = r2.f55788a
                    java.util.List<java.lang.Long> r1 = r0.f55783a
                    if (r1 != 0) goto Ld
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    r0.f55783a = r1
                Ld:
                    com.google.protobuf.M0$b r2 = r2.f55788a
                    java.util.List<java.lang.Long> r2 = r2.f55783a
                    java.lang.Long r3 = java.lang.Long.valueOf(r3)
                    r2.add(r3)
                    return
            }

            public final com.google.protobuf.M0.b c() {
                    r3 = this;
                    com.google.protobuf.M0$b r0 = new com.google.protobuf.M0$b
                    r0.<init>()
                    com.google.protobuf.M0$b r1 = r3.f55788a
                    java.util.List<java.lang.Long> r1 = r1.f55783a
                    if (r1 != 0) goto L10
                    java.util.List r1 = java.util.Collections.EMPTY_LIST
                    r0.f55783a = r1
                    goto L1f
                L10:
                    java.util.ArrayList r1 = new java.util.ArrayList
                    com.google.protobuf.M0$b r2 = r3.f55788a
                    java.util.List<java.lang.Long> r2 = r2.f55783a
                    r1.<init>(r2)
                    java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                    r0.f55783a = r1
                L1f:
                    com.google.protobuf.M0$b r1 = r3.f55788a
                    java.util.List<java.lang.Integer> r1 = r1.f55784b
                    if (r1 != 0) goto L2a
                    java.util.List r1 = java.util.Collections.EMPTY_LIST
                    r0.f55784b = r1
                    goto L39
                L2a:
                    java.util.ArrayList r1 = new java.util.ArrayList
                    com.google.protobuf.M0$b r2 = r3.f55788a
                    java.util.List<java.lang.Integer> r2 = r2.f55784b
                    r1.<init>(r2)
                    java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                    r0.f55784b = r1
                L39:
                    com.google.protobuf.M0$b r1 = r3.f55788a
                    java.util.List<java.lang.Long> r1 = r1.f55785c
                    if (r1 != 0) goto L44
                    java.util.List r1 = java.util.Collections.EMPTY_LIST
                    r0.f55785c = r1
                    goto L53
                L44:
                    java.util.ArrayList r1 = new java.util.ArrayList
                    com.google.protobuf.M0$b r2 = r3.f55788a
                    java.util.List<java.lang.Long> r2 = r2.f55785c
                    r1.<init>(r2)
                    java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                    r0.f55785c = r1
                L53:
                    com.google.protobuf.M0$b r1 = r3.f55788a
                    java.util.List<com.google.protobuf.h> r1 = r1.f55786d
                    if (r1 != 0) goto L5e
                    java.util.List r1 = java.util.Collections.EMPTY_LIST
                    r0.f55786d = r1
                    goto L6d
                L5e:
                    java.util.ArrayList r1 = new java.util.ArrayList
                    com.google.protobuf.M0$b r2 = r3.f55788a
                    java.util.List<com.google.protobuf.h> r2 = r2.f55786d
                    r1.<init>(r2)
                    java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                    r0.f55786d = r1
                L6d:
                    com.google.protobuf.M0$b r1 = r3.f55788a
                    java.util.List<com.google.protobuf.M0> r1 = r1.f55787e
                    if (r1 != 0) goto L78
                    java.util.List r3 = java.util.Collections.EMPTY_LIST
                    r0.f55787e = r3
                    return r0
                L78:
                    java.util.ArrayList r1 = new java.util.ArrayList
                    com.google.protobuf.M0$b r3 = r3.f55788a
                    java.util.List<com.google.protobuf.M0> r3 = r3.f55787e
                    r1.<init>(r3)
                    java.util.List r3 = java.util.Collections.unmodifiableList(r1)
                    r0.f55787e = r3
                    return r0
            }

            public final /* bridge */ /* synthetic */ java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                    r0 = this;
                    com.google.protobuf.M0$b$a r0 = r0.d()
                    return r0
            }

            public final com.google.protobuf.M0.b.a d() {
                    r4 = this;
                    com.google.protobuf.M0$b r0 = new com.google.protobuf.M0$b
                    r0.<init>()
                    com.google.protobuf.M0$b r1 = r4.f55788a
                    java.util.List<java.lang.Long> r1 = r1.f55783a
                    r2 = 0
                    if (r1 != 0) goto Lf
                    r0.f55783a = r2
                    goto L1a
                Lf:
                    java.util.ArrayList r1 = new java.util.ArrayList
                    com.google.protobuf.M0$b r3 = r4.f55788a
                    java.util.List<java.lang.Long> r3 = r3.f55783a
                    r1.<init>(r3)
                    r0.f55783a = r1
                L1a:
                    com.google.protobuf.M0$b r1 = r4.f55788a
                    java.util.List<java.lang.Integer> r1 = r1.f55784b
                    if (r1 != 0) goto L23
                    r0.f55784b = r2
                    goto L2e
                L23:
                    java.util.ArrayList r1 = new java.util.ArrayList
                    com.google.protobuf.M0$b r3 = r4.f55788a
                    java.util.List<java.lang.Integer> r3 = r3.f55784b
                    r1.<init>(r3)
                    r0.f55784b = r1
                L2e:
                    com.google.protobuf.M0$b r1 = r4.f55788a
                    java.util.List<java.lang.Long> r1 = r1.f55785c
                    if (r1 != 0) goto L37
                    r0.f55785c = r2
                    goto L42
                L37:
                    java.util.ArrayList r1 = new java.util.ArrayList
                    com.google.protobuf.M0$b r3 = r4.f55788a
                    java.util.List<java.lang.Long> r3 = r3.f55785c
                    r1.<init>(r3)
                    r0.f55785c = r1
                L42:
                    com.google.protobuf.M0$b r1 = r4.f55788a
                    java.util.List<com.google.protobuf.h> r1 = r1.f55786d
                    if (r1 != 0) goto L4b
                    r0.f55786d = r2
                    goto L56
                L4b:
                    java.util.ArrayList r1 = new java.util.ArrayList
                    com.google.protobuf.M0$b r3 = r4.f55788a
                    java.util.List<com.google.protobuf.h> r3 = r3.f55786d
                    r1.<init>(r3)
                    r0.f55786d = r1
                L56:
                    com.google.protobuf.M0$b r1 = r4.f55788a
                    java.util.List<com.google.protobuf.M0> r1 = r1.f55787e
                    if (r1 != 0) goto L5f
                    r0.f55787e = r2
                    goto L6a
                L5f:
                    java.util.ArrayList r1 = new java.util.ArrayList
                    com.google.protobuf.M0$b r4 = r4.f55788a
                    java.util.List<com.google.protobuf.M0> r4 = r4.f55787e
                    r1.<init>(r4)
                    r0.f55787e = r1
                L6a:
                    com.google.protobuf.M0$b$a r4 = new com.google.protobuf.M0$b$a
                    r4.<init>()
                    r4.f55788a = r0
                    return r4
            }

            public final void e(com.google.protobuf.M0.b r3) {
                    r2 = this;
                    java.util.List<java.lang.Long> r0 = r3.f55783a
                    boolean r0 = r0.isEmpty()
                    if (r0 != 0) goto L1e
                    com.google.protobuf.M0$b r0 = r2.f55788a
                    java.util.List<java.lang.Long> r1 = r0.f55783a
                    if (r1 != 0) goto L15
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    r0.f55783a = r1
                L15:
                    com.google.protobuf.M0$b r0 = r2.f55788a
                    java.util.List<java.lang.Long> r0 = r0.f55783a
                    java.util.List<java.lang.Long> r1 = r3.f55783a
                    r0.addAll(r1)
                L1e:
                    java.util.List<java.lang.Integer> r0 = r3.f55784b
                    boolean r0 = r0.isEmpty()
                    if (r0 != 0) goto L3c
                    com.google.protobuf.M0$b r0 = r2.f55788a
                    java.util.List<java.lang.Integer> r1 = r0.f55784b
                    if (r1 != 0) goto L33
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    r0.f55784b = r1
                L33:
                    com.google.protobuf.M0$b r0 = r2.f55788a
                    java.util.List<java.lang.Integer> r0 = r0.f55784b
                    java.util.List<java.lang.Integer> r1 = r3.f55784b
                    r0.addAll(r1)
                L3c:
                    java.util.List<java.lang.Long> r0 = r3.f55785c
                    boolean r0 = r0.isEmpty()
                    if (r0 != 0) goto L5a
                    com.google.protobuf.M0$b r0 = r2.f55788a
                    java.util.List<java.lang.Long> r1 = r0.f55785c
                    if (r1 != 0) goto L51
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    r0.f55785c = r1
                L51:
                    com.google.protobuf.M0$b r0 = r2.f55788a
                    java.util.List<java.lang.Long> r0 = r0.f55785c
                    java.util.List<java.lang.Long> r1 = r3.f55785c
                    r0.addAll(r1)
                L5a:
                    java.util.List<com.google.protobuf.h> r0 = r3.f55786d
                    boolean r0 = r0.isEmpty()
                    if (r0 != 0) goto L78
                    com.google.protobuf.M0$b r0 = r2.f55788a
                    java.util.List<com.google.protobuf.h> r1 = r0.f55786d
                    if (r1 != 0) goto L6f
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    r0.f55786d = r1
                L6f:
                    com.google.protobuf.M0$b r0 = r2.f55788a
                    java.util.List<com.google.protobuf.h> r0 = r0.f55786d
                    java.util.List<com.google.protobuf.h> r1 = r3.f55786d
                    r0.addAll(r1)
                L78:
                    java.util.List<com.google.protobuf.M0> r0 = r3.f55787e
                    boolean r0 = r0.isEmpty()
                    if (r0 != 0) goto L96
                    com.google.protobuf.M0$b r0 = r2.f55788a
                    java.util.List<com.google.protobuf.M0> r1 = r0.f55787e
                    if (r1 != 0) goto L8d
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    r0.f55787e = r1
                L8d:
                    com.google.protobuf.M0$b r2 = r2.f55788a
                    java.util.List<com.google.protobuf.M0> r2 = r2.f55787e
                    java.util.List<com.google.protobuf.M0> r3 = r3.f55787e
                    r2.addAll(r3)
                L96:
                    return
            }
        }

        static {
                com.google.protobuf.M0$b$a r0 = new com.google.protobuf.M0$b$a
                r0.<init>()
                r0.c()
                return
        }

        public b() {
                r0 = this;
                r0.<init>()
                return
        }

        public static void a(com.google.protobuf.M0.b r2, int r3, com.google.protobuf.U0 r4) throws java.io.IOException {
                r2.getClass()
                com.google.protobuf.l r4 = (com.google.protobuf.C4898l) r4
                r4.getClass()
                com.google.protobuf.U0$a r0 = com.google.protobuf.U0.a.ASCENDING
                com.google.protobuf.U0$a r1 = com.google.protobuf.U0.a.DESCENDING
                if (r0 != r1) goto L26
                java.util.List<com.google.protobuf.h> r2 = r2.f55786d
                int r0 = r2.size()
                java.util.ListIterator r2 = r2.listIterator(r0)
            L18:
                boolean r0 = r2.hasPrevious()
                if (r0 == 0) goto L3c
                java.lang.Object r0 = r2.previous()
                r4.o(r3, r0)
                goto L18
            L26:
                java.util.List<com.google.protobuf.h> r2 = r2.f55786d
                java.util.Iterator r2 = r2.iterator()
            L2c:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L3c
                java.lang.Object r0 = r2.next()
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r4.o(r3, r0)
                goto L2c
            L3c:
                return
        }

        public final void b(int r6, com.google.protobuf.U0 r7) throws java.io.IOException {
                r5 = this;
                java.util.List<java.lang.Long> r0 = r5.f55783a
                com.google.protobuf.l r7 = (com.google.protobuf.C4898l) r7
                r1 = 0
                r7.m(r6, r0, r1)
                java.util.List<java.lang.Integer> r0 = r5.f55784b
                r7.f(r6, r0, r1)
                java.util.List<java.lang.Long> r0 = r5.f55785c
                r7.h(r6, r0, r1)
                java.util.List<com.google.protobuf.h> r0 = r5.f55786d
                r2 = r1
            L15:
                int r3 = r0.size()
                com.google.protobuf.k r4 = r7.f55908a
                if (r2 >= r3) goto L29
                java.lang.Object r3 = r0.get(r2)
                com.google.protobuf.h r3 = (com.google.protobuf.AbstractC4890h) r3
                r4.z(r6, r3)
                int r2 = r2 + 1
                goto L15
            L29:
                java.util.List<com.google.protobuf.M0> r0 = r5.f55787e
                int r0 = r0.size()
                if (r1 >= r0) goto L47
                r0 = 3
                r4.Q(r6, r0)
                java.util.List<com.google.protobuf.M0> r0 = r5.f55787e
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.M0 r0 = (com.google.protobuf.M0) r0
                r0.c(r7)
                r0 = 4
                r4.Q(r6, r0)
                int r1 = r1 + 1
                goto L29
            L47:
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                if (r4 != r5) goto L4
                r4 = 1
                return r4
            L4:
                boolean r0 = r5 instanceof com.google.protobuf.M0.b
                if (r0 != 0) goto La
                r4 = 0
                return r4
            La:
                java.util.List<java.lang.Long> r0 = r4.f55783a
                java.util.List<java.lang.Integer> r1 = r4.f55784b
                java.util.List<java.lang.Long> r2 = r4.f55785c
                java.util.List<com.google.protobuf.h> r3 = r4.f55786d
                java.util.List<com.google.protobuf.M0> r4 = r4.f55787e
                java.lang.Object[] r4 = new java.lang.Object[]{r0, r1, r2, r3, r4}
                com.google.protobuf.M0$b r5 = (com.google.protobuf.M0.b) r5
                java.util.List<java.lang.Long> r0 = r5.f55783a
                java.util.List<java.lang.Integer> r1 = r5.f55784b
                java.util.List<java.lang.Long> r2 = r5.f55785c
                java.util.List<com.google.protobuf.h> r3 = r5.f55786d
                java.util.List<com.google.protobuf.M0> r5 = r5.f55787e
                java.lang.Object[] r5 = new java.lang.Object[]{r0, r1, r2, r3, r5}
                boolean r4 = java.util.Arrays.equals(r4, r5)
                return r4
        }

        public final int hashCode() {
                r4 = this;
                java.util.List<java.lang.Long> r0 = r4.f55783a
                java.util.List<java.lang.Integer> r1 = r4.f55784b
                java.util.List<java.lang.Long> r2 = r4.f55785c
                java.util.List<com.google.protobuf.h> r3 = r4.f55786d
                java.util.List<com.google.protobuf.M0> r4 = r4.f55787e
                java.lang.Object[] r4 = new java.lang.Object[]{r0, r1, r2, r3, r4}
                int r4 = java.util.Arrays.hashCode(r4)
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends com.google.protobuf.AbstractC4880c<com.google.protobuf.M0> {
        @Override // com.google.protobuf.InterfaceC4912s0
        public final java.lang.Object parsePartialFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.M0$a r0 = new com.google.protobuf.M0$a
                r0.<init>()
                r0.f(r1)     // Catch: java.io.IOException -> Ld com.google.protobuf.L -> L1a
                com.google.protobuf.M0 r0 = r0.a()
                return r0
            Ld:
                r1 = move-exception
                com.google.protobuf.L r2 = new com.google.protobuf.L
                r2.<init>(r1)
                com.google.protobuf.M0 r0 = r0.a()
                r2.f55777a = r0
                throw r2
            L1a:
                r1 = move-exception
                com.google.protobuf.M0 r0 = r0.a()
                r1.f55777a = r0
                throw r1
        }
    }

    static {
            com.google.protobuf.M0 r0 = new com.google.protobuf.M0
            java.util.TreeMap r1 = new java.util.TreeMap
            r1.<init>()
            r0.<init>(r1)
            com.google.protobuf.M0.f55778b = r0
            com.google.protobuf.M0$c r0 = new com.google.protobuf.M0$c
            r0.<init>()
            com.google.protobuf.M0.f55779c = r0
            return
    }

    public M0(java.util.TreeMap<java.lang.Integer, com.google.protobuf.M0.b> r1) {
            r0 = this;
            r0.<init>()
            r0.f55780a = r1
            return
    }

    public final int a() {
            r8 = this;
            java.util.TreeMap<java.lang.Integer, com.google.protobuf.M0$b> r8 = r8.f55780a
            java.util.Set r8 = r8.entrySet()
            java.util.Iterator r8 = r8.iterator()
            r0 = 0
            r1 = r0
        Lc:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L51
            java.lang.Object r2 = r8.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getValue()
            com.google.protobuf.M0$b r3 = (com.google.protobuf.M0.b) r3
            java.lang.Object r2 = r2.getKey()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.util.List<com.google.protobuf.h> r3 = r3.f55786d
            java.util.Iterator r3 = r3.iterator()
            r4 = r0
        L2f:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L4f
            java.lang.Object r5 = r3.next()
            com.google.protobuf.h r5 = (com.google.protobuf.AbstractC4890h) r5
            r6 = 1
            int r6 = com.google.protobuf.AbstractC4896k.q(r6)
            r7 = 2
            int r6 = r6 * r7
            int r7 = com.google.protobuf.AbstractC4896k.r(r7, r2)
            int r7 = r7 + r6
            r6 = 3
            int r5 = com.google.protobuf.AbstractC4896k.c(r6, r5)
            int r5 = r5 + r7
            int r4 = r4 + r5
            goto L2f
        L4f:
            int r1 = r1 + r4
            goto Lc
        L51:
            return r1
    }

    public final void b(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
            r3 = this;
            java.util.TreeMap<java.lang.Integer, com.google.protobuf.M0$b> r3 = r3.f55780a
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        La:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getValue()
            com.google.protobuf.M0$b r1 = (com.google.protobuf.M0.b) r1
            java.lang.Object r0 = r0.getKey()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            java.util.List<com.google.protobuf.h> r1 = r1.f55786d
            java.util.Iterator r1 = r1.iterator()
        L2c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto La
            java.lang.Object r2 = r1.next()
            com.google.protobuf.h r2 = (com.google.protobuf.AbstractC4890h) r2
            r4.N(r0, r2)
            goto L2c
        L3c:
            return
    }

    public final void c(com.google.protobuf.U0 r3) throws java.io.IOException {
            r2 = this;
            r0 = r3
            com.google.protobuf.l r0 = (com.google.protobuf.C4898l) r0
            r0.getClass()
            com.google.protobuf.U0$a r0 = com.google.protobuf.U0.a.ASCENDING
            com.google.protobuf.U0$a r1 = com.google.protobuf.U0.a.DESCENDING
            java.util.TreeMap<java.lang.Integer, com.google.protobuf.M0$b> r2 = r2.f55780a
            if (r0 != r1) goto L3a
            java.util.NavigableMap r2 = r2.descendingMap()
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L1a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L62
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getValue()
            com.google.protobuf.M0$b r1 = (com.google.protobuf.M0.b) r1
            java.lang.Object r0 = r0.getKey()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r1.b(r0, r3)
            goto L1a
        L3a:
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L42:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L62
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getValue()
            com.google.protobuf.M0$b r1 = (com.google.protobuf.M0.b) r1
            java.lang.Object r0 = r0.getKey()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r1.b(r0, r3)
            goto L42
        L62:
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r2 != r3) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof com.google.protobuf.M0
            if (r1 == 0) goto L15
            com.google.protobuf.M0 r3 = (com.google.protobuf.M0) r3
            java.util.TreeMap<java.lang.Integer, com.google.protobuf.M0$b> r3 = r3.f55780a
            java.util.TreeMap<java.lang.Integer, com.google.protobuf.M0$b> r2 = r2.f55780a
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L15
            return r0
        L15:
            r2 = 0
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.google.protobuf.M0 r0 = com.google.protobuf.M0.f55778b
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public final com.google.protobuf.InterfaceC4912s0 getParserForType() {
            r0 = this;
            com.google.protobuf.M0$c r0 = com.google.protobuf.M0.f55779c
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public final int getSerializedSize() {
            r8 = this;
            java.util.TreeMap<java.lang.Integer, com.google.protobuf.M0$b> r8 = r8.f55780a
            boolean r0 = r8.isEmpty()
            r1 = 0
            if (r0 != 0) goto Lbc
            java.util.Set r8 = r8.entrySet()
            java.util.Iterator r8 = r8.iterator()
            r0 = r1
        L12:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto Lbb
            java.lang.Object r2 = r8.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getValue()
            com.google.protobuf.M0$b r3 = (com.google.protobuf.M0.b) r3
            java.lang.Object r2 = r2.getKey()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.util.List<java.lang.Long> r4 = r3.f55783a
            java.util.Iterator r4 = r4.iterator()
            r5 = r1
        L35:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L4b
            java.lang.Object r6 = r4.next()
            java.lang.Long r6 = (java.lang.Long) r6
            long r6 = r6.longValue()
            int r6 = com.google.protobuf.AbstractC4896k.t(r2, r6)
            int r5 = r5 + r6
            goto L35
        L4b:
            java.util.List<java.lang.Integer> r4 = r3.f55784b
            java.util.Iterator r4 = r4.iterator()
        L51:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L66
            java.lang.Object r6 = r4.next()
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            int r6 = com.google.protobuf.AbstractC4896k.g(r2)
            int r5 = r5 + r6
            goto L51
        L66:
            java.util.List<java.lang.Long> r4 = r3.f55785c
            java.util.Iterator r4 = r4.iterator()
        L6c:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L81
            java.lang.Object r6 = r4.next()
            java.lang.Long r6 = (java.lang.Long) r6
            r6.getClass()
            int r6 = com.google.protobuf.AbstractC4896k.h(r2)
            int r5 = r5 + r6
            goto L6c
        L81:
            java.util.List<com.google.protobuf.h> r4 = r3.f55786d
            java.util.Iterator r4 = r4.iterator()
        L87:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L99
            java.lang.Object r6 = r4.next()
            com.google.protobuf.h r6 = (com.google.protobuf.AbstractC4890h) r6
            int r6 = com.google.protobuf.AbstractC4896k.c(r2, r6)
            int r5 = r5 + r6
            goto L87
        L99:
            java.util.List<com.google.protobuf.M0> r3 = r3.f55787e
            java.util.Iterator r3 = r3.iterator()
        L9f:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto Lb8
            java.lang.Object r4 = r3.next()
            com.google.protobuf.M0 r4 = (com.google.protobuf.M0) r4
            int r6 = com.google.protobuf.AbstractC4896k.q(r2)
            int r6 = r6 * 2
            int r4 = r4.getSerializedSize()
            int r4 = r4 + r6
            int r5 = r5 + r4
            goto L9f
        Lb8:
            int r0 = r0 + r5
            goto L12
        Lbb:
            return r0
        Lbc:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            java.util.TreeMap<java.lang.Integer, com.google.protobuf.M0$b> r1 = r1.f55780a
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto La
            r1 = 0
            return r1
        La:
            int r1 = r1.hashCode()
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.google.protobuf.M0$a r0 = new com.google.protobuf.M0$a
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r1 = this;
            com.google.protobuf.M0$a r0 = new com.google.protobuf.M0$a
            r0.<init>()
            r0.g(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public final byte[] toByteArray() {
            r3 = this;
            int r0 = r3.getSerializedSize()     // Catch: java.io.IOException -> L1f
            byte[] r1 = new byte[r0]     // Catch: java.io.IOException -> L1f
            java.util.logging.Logger r2 = com.google.protobuf.AbstractC4896k.f55893b     // Catch: java.io.IOException -> L1f
            com.google.protobuf.k$b r2 = new com.google.protobuf.k$b     // Catch: java.io.IOException -> L1f
            r2.<init>(r1, r0)     // Catch: java.io.IOException -> L1f
            r3.writeTo(r2)     // Catch: java.io.IOException -> L1f
            int r3 = r2.V()     // Catch: java.io.IOException -> L1f
            if (r3 != 0) goto L17
            return r1
        L17:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.io.IOException -> L1f
            java.lang.String r0 = "Did not write as much data as expected."
            r3.<init>(r0)     // Catch: java.io.IOException -> L1f
            throw r3     // Catch: java.io.IOException -> L1f
        L1f:
            r3 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Serializing to a byte array threw an IOException (should never happen)."
            r0.<init>(r1, r3)
            throw r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public final com.google.protobuf.AbstractC4890h toByteString() {
            r3 = this;
            int r0 = r3.getSerializedSize()     // Catch: java.io.IOException -> L26
            com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b     // Catch: java.io.IOException -> L26
            byte[] r1 = new byte[r0]     // Catch: java.io.IOException -> L26
            java.util.logging.Logger r2 = com.google.protobuf.AbstractC4896k.f55893b     // Catch: java.io.IOException -> L26
            com.google.protobuf.k$b r2 = new com.google.protobuf.k$b     // Catch: java.io.IOException -> L26
            r2.<init>(r1, r0)     // Catch: java.io.IOException -> L26
            r3.writeTo(r2)     // Catch: java.io.IOException -> L26
            int r3 = r2.V()     // Catch: java.io.IOException -> L26
            if (r3 != 0) goto L1e
            com.google.protobuf.h$h r3 = new com.google.protobuf.h$h     // Catch: java.io.IOException -> L26
            r3.<init>(r1)     // Catch: java.io.IOException -> L26
            return r3
        L1e:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.io.IOException -> L26
            java.lang.String r0 = "Did not write as much data as expected."
            r3.<init>(r0)     // Catch: java.io.IOException -> L26
            throw r3     // Catch: java.io.IOException -> L26
        L26:
            r3 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Serializing to a ByteString threw an IOException (should never happen)."
            r0.<init>(r1, r3)
            throw r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.util.logging.Logger r0 = com.google.protobuf.G0.f55686a
            com.google.protobuf.G0$c r0 = com.google.protobuf.G0.c.f55689b
            r0.getClass()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L19
            r0.<init>()     // Catch: java.io.IOException -> L19
            com.google.protobuf.G0$d r1 = new com.google.protobuf.G0$d     // Catch: java.io.IOException -> L19
            r1.<init>(r0)     // Catch: java.io.IOException -> L19
            com.google.protobuf.G0.c.e(r2, r1)     // Catch: java.io.IOException -> L19
            java.lang.String r2 = r0.toString()     // Catch: java.io.IOException -> L19
            return r2
        L19:
            r2 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r2)
            throw r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public final void writeTo(com.google.protobuf.AbstractC4896k r6) throws java.io.IOException {
            r5 = this;
            java.util.TreeMap<java.lang.Integer, com.google.protobuf.M0$b> r5 = r5.f55780a
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        La:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto La8
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getValue()
            com.google.protobuf.M0$b r1 = (com.google.protobuf.M0.b) r1
            java.lang.Object r0 = r0.getKey()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            java.util.List<java.lang.Long> r2 = r1.f55783a
            java.util.Iterator r2 = r2.iterator()
        L2c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L40
            java.lang.Object r3 = r2.next()
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            r6.T(r0, r3)
            goto L2c
        L40:
            java.util.List<java.lang.Integer> r2 = r1.f55784b
            java.util.Iterator r2 = r2.iterator()
        L46:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L5a
            java.lang.Object r3 = r2.next()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r6.C(r0, r3)
            goto L46
        L5a:
            java.util.List<java.lang.Long> r2 = r1.f55785c
            java.util.Iterator r2 = r2.iterator()
        L60:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L74
            java.lang.Object r3 = r2.next()
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            r6.E(r0, r3)
            goto L60
        L74:
            java.util.List<com.google.protobuf.h> r2 = r1.f55786d
            java.util.Iterator r2 = r2.iterator()
        L7a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L8a
            java.lang.Object r3 = r2.next()
            com.google.protobuf.h r3 = (com.google.protobuf.AbstractC4890h) r3
            r6.z(r0, r3)
            goto L7a
        L8a:
            java.util.List<com.google.protobuf.M0> r1 = r1.f55787e
            java.util.Iterator r1 = r1.iterator()
        L90:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto La
            java.lang.Object r2 = r1.next()
            com.google.protobuf.M0 r2 = (com.google.protobuf.M0) r2
            r3 = 3
            r6.Q(r0, r3)
            r2.writeTo(r6)
            r2 = 4
            r6.Q(r0, r2)
            goto L90
        La8:
            return
    }
}
