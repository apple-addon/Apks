package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.b0 f55416c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.crypto.tink.shaded.protobuf.H f55417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap f55418b;

    static {
            com.google.crypto.tink.shaded.protobuf.b0 r0 = new com.google.crypto.tink.shaded.protobuf.b0
            r0.<init>()
            com.google.crypto.tink.shaded.protobuf.b0.f55416c = r0
            return
    }

    public b0() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.f55418b = r0
            com.google.crypto.tink.shaded.protobuf.H r0 = new com.google.crypto.tink.shaded.protobuf.H
            r0.<init>()
            r1.f55417a = r0
            return
    }

    public final <T> com.google.crypto.tink.shaded.protobuf.f0<T> a(java.lang.Class<T> r9) {
            r8 = this;
            java.lang.String r0 = "messageType"
            com.google.crypto.tink.shaded.protobuf.C4873y.a(r9, r0)
            java.util.concurrent.ConcurrentHashMap r0 = r8.f55418b
            java.lang.Object r1 = r0.get(r9)
            com.google.crypto.tink.shaded.protobuf.f0 r1 = (com.google.crypto.tink.shaded.protobuf.f0) r1
            if (r1 != 0) goto Lcc
            com.google.crypto.tink.shaded.protobuf.H r8 = r8.f55417a
            r8.getClass()
            java.lang.Class<?> r1 = com.google.crypto.tink.shaded.protobuf.g0.f55438a
            java.lang.Class<com.google.crypto.tink.shaded.protobuf.w> r1 = com.google.crypto.tink.shaded.protobuf.AbstractC4871w.class
            boolean r2 = r1.isAssignableFrom(r9)
            if (r2 != 0) goto L31
            java.lang.Class<?> r2 = com.google.crypto.tink.shaded.protobuf.g0.f55438a
            if (r2 == 0) goto L31
            boolean r2 = r2.isAssignableFrom(r9)
            if (r2 == 0) goto L29
            goto L31
        L29:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Message classes must extend GeneratedMessage or GeneratedMessageLite"
            r8.<init>(r9)
            throw r8
        L31:
            com.google.crypto.tink.shaded.protobuf.H$b r8 = r8.f55387a
            com.google.crypto.tink.shaded.protobuf.N r2 = r8.a(r9)
            boolean r8 = r2.a()
            java.lang.String r3 = "Protobuf runtime is not correctly loaded."
            if (r8 == 0) goto L6a
            boolean r8 = r1.isAssignableFrom(r9)
            if (r8 == 0) goto L54
            com.google.crypto.tink.shaded.protobuf.n0 r8 = com.google.crypto.tink.shaded.protobuf.g0.f55441d
            com.google.crypto.tink.shaded.protobuf.q r1 = com.google.crypto.tink.shaded.protobuf.r.f55519a
            com.google.crypto.tink.shaded.protobuf.P r2 = r2.b()
            com.google.crypto.tink.shaded.protobuf.U r3 = new com.google.crypto.tink.shaded.protobuf.U
            r3.<init>(r8, r1, r2)
            goto Lc2
        L54:
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r8 = com.google.crypto.tink.shaded.protobuf.g0.f55439b
            com.google.crypto.tink.shaded.protobuf.p<?> r1 = com.google.crypto.tink.shaded.protobuf.r.f55520b
            if (r1 == 0) goto L64
            com.google.crypto.tink.shaded.protobuf.P r2 = r2.b()
            com.google.crypto.tink.shaded.protobuf.U r3 = new com.google.crypto.tink.shaded.protobuf.U
            r3.<init>(r8, r1, r2)
            goto Lc2
        L64:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r3)
            throw r8
        L6a:
            boolean r8 = r1.isAssignableFrom(r9)
            if (r8 == 0) goto L95
            com.google.crypto.tink.shaded.protobuf.a0 r8 = r2.c()
            com.google.crypto.tink.shaded.protobuf.a0 r1 = com.google.crypto.tink.shaded.protobuf.a0.PROTO2
            if (r8 != r1) goto L87
            com.google.crypto.tink.shaded.protobuf.W r3 = com.google.crypto.tink.shaded.protobuf.X.f55415b
            com.google.crypto.tink.shaded.protobuf.F$b r4 = com.google.crypto.tink.shaded.protobuf.F.f55382b
            com.google.crypto.tink.shaded.protobuf.n0 r5 = com.google.crypto.tink.shaded.protobuf.g0.f55441d
            com.google.crypto.tink.shaded.protobuf.q r6 = com.google.crypto.tink.shaded.protobuf.r.f55519a
            com.google.crypto.tink.shaded.protobuf.L r7 = com.google.crypto.tink.shaded.protobuf.M.f55392b
            com.google.crypto.tink.shaded.protobuf.T r3 = com.google.crypto.tink.shaded.protobuf.T.z(r2, r3, r4, r5, r6, r7)
            goto Lc2
        L87:
            com.google.crypto.tink.shaded.protobuf.W r3 = com.google.crypto.tink.shaded.protobuf.X.f55415b
            com.google.crypto.tink.shaded.protobuf.F$b r4 = com.google.crypto.tink.shaded.protobuf.F.f55382b
            com.google.crypto.tink.shaded.protobuf.n0 r5 = com.google.crypto.tink.shaded.protobuf.g0.f55441d
            com.google.crypto.tink.shaded.protobuf.L r7 = com.google.crypto.tink.shaded.protobuf.M.f55392b
            r6 = 0
            com.google.crypto.tink.shaded.protobuf.T r3 = com.google.crypto.tink.shaded.protobuf.T.z(r2, r3, r4, r5, r6, r7)
            goto Lc2
        L95:
            com.google.crypto.tink.shaded.protobuf.a0 r8 = r2.c()
            com.google.crypto.tink.shaded.protobuf.a0 r1 = com.google.crypto.tink.shaded.protobuf.a0.PROTO2
            if (r8 != r1) goto Lb5
            r8 = r3
            com.google.crypto.tink.shaded.protobuf.V r3 = com.google.crypto.tink.shaded.protobuf.X.f55414a
            com.google.crypto.tink.shaded.protobuf.F$a r4 = com.google.crypto.tink.shaded.protobuf.F.f55381a
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r5 = com.google.crypto.tink.shaded.protobuf.g0.f55439b
            com.google.crypto.tink.shaded.protobuf.p<?> r6 = com.google.crypto.tink.shaded.protobuf.r.f55520b
            if (r6 == 0) goto Laf
            com.google.crypto.tink.shaded.protobuf.K r7 = com.google.crypto.tink.shaded.protobuf.M.f55391a
            com.google.crypto.tink.shaded.protobuf.T r3 = com.google.crypto.tink.shaded.protobuf.T.z(r2, r3, r4, r5, r6, r7)
            goto Lc2
        Laf:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r8)
            throw r9
        Lb5:
            com.google.crypto.tink.shaded.protobuf.V r3 = com.google.crypto.tink.shaded.protobuf.X.f55414a
            com.google.crypto.tink.shaded.protobuf.F$a r4 = com.google.crypto.tink.shaded.protobuf.F.f55381a
            com.google.crypto.tink.shaded.protobuf.l0<?, ?> r5 = com.google.crypto.tink.shaded.protobuf.g0.f55440c
            com.google.crypto.tink.shaded.protobuf.K r7 = com.google.crypto.tink.shaded.protobuf.M.f55391a
            r6 = 0
            com.google.crypto.tink.shaded.protobuf.T r3 = com.google.crypto.tink.shaded.protobuf.T.z(r2, r3, r4, r5, r6, r7)
        Lc2:
            java.lang.Object r8 = r0.putIfAbsent(r9, r3)
            com.google.crypto.tink.shaded.protobuf.f0 r8 = (com.google.crypto.tink.shaded.protobuf.f0) r8
            if (r8 == 0) goto Lcb
            return r8
        Lcb:
            return r3
        Lcc:
            return r1
    }
}
