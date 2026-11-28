package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.protobuf.v0 f56475c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.protobuf.U f56476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap f56477b;

    static {
            com.google.protobuf.v0 r0 = new com.google.protobuf.v0
            r0.<init>()
            com.google.protobuf.v0.f56475c = r0
            return
    }

    public v0() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.f56477b = r0
            com.google.protobuf.U r0 = new com.google.protobuf.U
            r0.<init>()
            r1.f56476a = r0
            return
    }

    public final <T> com.google.protobuf.A0<T> a(java.lang.Class<T> r9) {
            r8 = this;
            java.lang.String r0 = "messageType"
            com.google.protobuf.K.a(r9, r0)
            java.util.concurrent.ConcurrentHashMap r0 = r8.f56477b
            java.lang.Object r1 = r0.get(r9)
            com.google.protobuf.A0 r1 = (com.google.protobuf.A0) r1
            if (r1 != 0) goto Lcc
            com.google.protobuf.U r8 = r8.f56476a
            r8.getClass()
            java.lang.Class<?> r1 = com.google.protobuf.B0.f55615a
            java.lang.Class<com.google.protobuf.H> r1 = com.google.protobuf.H.class
            boolean r2 = r1.isAssignableFrom(r9)
            if (r2 != 0) goto L31
            java.lang.Class<?> r2 = com.google.protobuf.B0.f55615a
            if (r2 == 0) goto L31
            boolean r2 = r2.isAssignableFrom(r9)
            if (r2 == 0) goto L29
            goto L31
        L29:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Message classes must extend GeneratedMessageV3 or GeneratedMessageLite"
            r8.<init>(r9)
            throw r8
        L31:
            com.google.protobuf.U$b r8 = r8.f55824a
            com.google.protobuf.e0 r2 = r8.a(r9)
            boolean r8 = r2.a()
            java.lang.String r3 = "Protobuf runtime is not correctly loaded."
            if (r8 == 0) goto L6a
            boolean r8 = r1.isAssignableFrom(r9)
            if (r8 == 0) goto L54
            com.google.protobuf.O0 r8 = com.google.protobuf.B0.f55618d
            com.google.protobuf.A r1 = com.google.protobuf.B.f55613a
            com.google.protobuf.g0 r2 = r2.b()
            com.google.protobuf.m0 r3 = new com.google.protobuf.m0
            r3.<init>(r8, r1, r2)
            goto Lc2
        L54:
            com.google.protobuf.L0<?, ?> r8 = com.google.protobuf.B0.f55616b
            com.google.protobuf.y<?> r1 = com.google.protobuf.B.f55614b
            if (r1 == 0) goto L64
            com.google.protobuf.g0 r2 = r2.b()
            com.google.protobuf.m0 r3 = new com.google.protobuf.m0
            r3.<init>(r8, r1, r2)
            goto Lc2
        L64:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r3)
            throw r8
        L6a:
            boolean r8 = r1.isAssignableFrom(r9)
            if (r8 == 0) goto L95
            com.google.protobuf.u0 r8 = r2.c()
            com.google.protobuf.u0 r1 = com.google.protobuf.EnumC4916u0.PROTO2
            if (r8 != r1) goto L87
            com.google.protobuf.p0 r3 = com.google.protobuf.C4909q0.f56451b
            com.google.protobuf.S$b r4 = com.google.protobuf.S.f55816b
            com.google.protobuf.O0 r5 = com.google.protobuf.B0.f55618d
            com.google.protobuf.A r6 = com.google.protobuf.B.f55613a
            com.google.protobuf.b0 r7 = com.google.protobuf.C4881c0.f55847b
            com.google.protobuf.l0 r3 = com.google.protobuf.C4899l0.B(r2, r3, r4, r5, r6, r7)
            goto Lc2
        L87:
            com.google.protobuf.p0 r3 = com.google.protobuf.C4909q0.f56451b
            com.google.protobuf.S$b r4 = com.google.protobuf.S.f55816b
            com.google.protobuf.O0 r5 = com.google.protobuf.B0.f55618d
            com.google.protobuf.b0 r7 = com.google.protobuf.C4881c0.f55847b
            r6 = 0
            com.google.protobuf.l0 r3 = com.google.protobuf.C4899l0.B(r2, r3, r4, r5, r6, r7)
            goto Lc2
        L95:
            com.google.protobuf.u0 r8 = r2.c()
            com.google.protobuf.u0 r1 = com.google.protobuf.EnumC4916u0.PROTO2
            if (r8 != r1) goto Lb5
            r8 = r3
            com.google.protobuf.n0 r3 = com.google.protobuf.C4909q0.f56450a
            com.google.protobuf.S$a r4 = com.google.protobuf.S.f55815a
            com.google.protobuf.L0<?, ?> r5 = com.google.protobuf.B0.f55616b
            com.google.protobuf.y<?> r6 = com.google.protobuf.B.f55614b
            if (r6 == 0) goto Laf
            com.google.protobuf.Z r7 = com.google.protobuf.C4881c0.f55846a
            com.google.protobuf.l0 r3 = com.google.protobuf.C4899l0.B(r2, r3, r4, r5, r6, r7)
            goto Lc2
        Laf:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r8)
            throw r9
        Lb5:
            com.google.protobuf.n0 r3 = com.google.protobuf.C4909q0.f56450a
            com.google.protobuf.S$a r4 = com.google.protobuf.S.f55815a
            com.google.protobuf.L0<?, ?> r5 = com.google.protobuf.B0.f55617c
            com.google.protobuf.Z r7 = com.google.protobuf.C4881c0.f55846a
            r6 = 0
            com.google.protobuf.l0 r3 = com.google.protobuf.C4899l0.B(r2, r3, r4, r5, r6, r7)
        Lc2:
            java.lang.Object r8 = r0.putIfAbsent(r9, r3)
            com.google.protobuf.A0 r8 = (com.google.protobuf.A0) r8
            if (r8 == 0) goto Lcb
            return r8
        Lcb:
            return r3
        Lcc:
            return r1
    }
}
