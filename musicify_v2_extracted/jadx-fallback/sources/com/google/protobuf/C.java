package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C implements java.lang.Comparable<com.google.protobuf.C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.reflect.Field f55619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.protobuf.E f55620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Class<?> f55621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.reflect.Field f55623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f55624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f55625g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f55626h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.protobuf.C4910r0 f55627j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.lang.reflect.Field f55628k;
    public final java.lang.Class<?> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.lang.Object f55629x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final com.google.protobuf.K.e f55630y;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f55631a = null;

        static {
                com.google.protobuf.E[] r0 = com.google.protobuf.E.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.google.protobuf.C.a.f55631a = r0
                com.google.protobuf.E r1 = com.google.protobuf.E.MESSAGE     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.google.protobuf.C.a.f55631a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.google.protobuf.E r1 = com.google.protobuf.E.GROUP     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.google.protobuf.C.a.f55631a     // Catch: java.lang.NoSuchFieldError -> L28
                com.google.protobuf.E r1 = com.google.protobuf.E.MESSAGE_LIST     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = com.google.protobuf.C.a.f55631a     // Catch: java.lang.NoSuchFieldError -> L33
                com.google.protobuf.E r1 = com.google.protobuf.E.GROUP_LIST     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                return
        }
    }

    public C(java.lang.reflect.Field r1, int r2, com.google.protobuf.E r3, java.lang.Class<?> r4, java.lang.reflect.Field r5, int r6, boolean r7, boolean r8, com.google.protobuf.C4910r0 r9, java.lang.Class<?> r10, java.lang.Object r11, com.google.protobuf.K.e r12, java.lang.reflect.Field r13) {
            r0 = this;
            r0.<init>()
            r0.f55619a = r1
            r0.f55620b = r3
            r0.f55621c = r4
            r0.f55622d = r2
            r0.f55623e = r5
            r0.f55624f = r6
            r0.f55625g = r7
            r0.f55626h = r8
            r0.f55627j = r9
            r0.l = r10
            r0.f55629x = r11
            r0.f55630y = r12
            r0.f55628k = r13
            return
    }

    public static void a(int r2) {
            if (r2 <= 0) goto L3
            return
        L3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "fieldNumber must be positive: "
            java.lang.String r2 = F9.c.a(r2, r1)
            r0.<init>(r2)
            throw r0
    }

    public static com.google.protobuf.C e(java.lang.reflect.Field r14, int r15, com.google.protobuf.E r16, boolean r17) {
            r3 = r16
            a(r15)
            java.lang.String r0 = "field"
            com.google.protobuf.K.a(r14, r0)
            java.lang.String r0 = "fieldType"
            com.google.protobuf.K.a(r3, r0)
            com.google.protobuf.E r0 = com.google.protobuf.E.MESSAGE_LIST
            if (r3 == r0) goto L2a
            com.google.protobuf.E r0 = com.google.protobuf.E.GROUP_LIST
            if (r3 == r0) goto L2a
            com.google.protobuf.C r0 = new com.google.protobuf.C
            r10 = 0
            r11 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r9 = 0
            r12 = 0
            r13 = 0
            r1 = r14
            r2 = r15
            r8 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
        L2a:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "Shouldn't be called for repeated message fields."
            r14.<init>(r15)
            throw r14
    }

    public static com.google.protobuf.C g(java.lang.reflect.Field r15, int r16, java.lang.Object r17, com.google.protobuf.K.e r18) {
            java.lang.String r0 = "mapDefaultEntry"
            r12 = r17
            com.google.protobuf.K.a(r12, r0)
            a(r16)
            java.lang.String r0 = "field"
            com.google.protobuf.K.a(r15, r0)
            com.google.protobuf.C r1 = new com.google.protobuf.C
            com.google.protobuf.E r4 = com.google.protobuf.E.MAP
            r9 = 1
            r10 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r11 = 0
            r14 = 0
            r2 = r15
            r3 = r16
            r13 = r18
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r1
    }

    public static com.google.protobuf.C n(java.lang.reflect.Field r14, int r15, com.google.protobuf.E r16, java.lang.reflect.Field r17) {
            r3 = r16
            a(r15)
            java.lang.String r0 = "field"
            com.google.protobuf.K.a(r14, r0)
            java.lang.String r0 = "fieldType"
            com.google.protobuf.K.a(r3, r0)
            com.google.protobuf.E r0 = com.google.protobuf.E.MESSAGE_LIST
            if (r3 == r0) goto L2a
            com.google.protobuf.E r0 = com.google.protobuf.E.GROUP_LIST
            if (r3 == r0) goto L2a
            com.google.protobuf.C r0 = new com.google.protobuf.C
            r9 = 0
            r10 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r11 = 0
            r12 = 0
            r1 = r14
            r2 = r15
            r13 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
        L2a:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "Shouldn't be called for repeated message fields."
            r14.<init>(r15)
            throw r14
    }

    public static com.google.protobuf.C o(java.lang.reflect.Field r15, int r16, com.google.protobuf.E r17, java.lang.Class<?> r18) {
            a(r16)
            java.lang.String r0 = "field"
            com.google.protobuf.K.a(r15, r0)
            java.lang.String r0 = "fieldType"
            r4 = r17
            com.google.protobuf.K.a(r4, r0)
            java.lang.String r0 = "messageClass"
            r5 = r18
            com.google.protobuf.K.a(r5, r0)
            com.google.protobuf.C r1 = new com.google.protobuf.C
            r11 = 0
            r12 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r13 = 0
            r14 = 0
            r2 = r15
            r3 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r1
    }

    @Override // java.lang.Comparable
    public final int compareTo(com.google.protobuf.C r1) {
            r0 = this;
            com.google.protobuf.C r1 = (com.google.protobuf.C) r1
            int r0 = r0.f55622d
            int r1 = r1.f55622d
            int r0 = r0 - r1
            return r0
    }
}
