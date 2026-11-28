package p040bg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p187ig.C f36132a;

    public g(p187ig.C r1) {
            r0 = this;
            r0.<init>()
            r0.f36132a = r1
            return
    }

    public static final p040bg.g b(p127fg.d r3, p127fg.b r4) throws java.security.GeneralSecurityException, java.io.IOException {
            byte[] r3 = r3.a()
            com.google.crypto.tink.shaded.protobuf.o r0 = com.google.crypto.tink.shaded.protobuf.C4864o.a()
            ig.t r3 = p187ig.t.u(r3, r0)
            com.google.crypto.tink.shaded.protobuf.h r0 = r3.s()
            int r0 = r0.size()
            java.lang.String r1 = "empty keyset"
            if (r0 == 0) goto L49
            bg.g r0 = new bg.g
            com.google.crypto.tink.shaded.protobuf.h r3 = r3.s()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L41
            byte[] r3 = r3.y()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L41
            r2 = 0
            byte[] r2 = new byte[r2]     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L41
            byte[] r3 = r4.b(r3, r2)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L41
            com.google.crypto.tink.shaded.protobuf.o r4 = com.google.crypto.tink.shaded.protobuf.C4864o.a()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L41
            ig.C r3 = p187ig.C.x(r3, r4)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L41
            int r4 = r3.t()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L41
            if (r4 <= 0) goto L3b
            r0.<init>(r3)
            return r0
        L3b:
            java.security.GeneralSecurityException r3 = new java.security.GeneralSecurityException     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L41
            r3.<init>(r1)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L41
            throw r3     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L41
        L41:
            java.security.GeneralSecurityException r3 = new java.security.GeneralSecurityException
            java.lang.String r4 = "invalid keyset, corrupted key material"
            r3.<init>(r4)
            throw r3
        L49:
            java.security.GeneralSecurityException r3 = new java.security.GeneralSecurityException
            r3.<init>(r1)
            throw r3
    }

    public final <P> P a(java.lang.Class<P> r14) throws java.security.GeneralSecurityException {
            r13 = this;
            r0 = 1
            java.util.concurrent.ConcurrentHashMap r1 = p040bg.p.f36148e
            java.lang.Object r1 = r1.get(r14)
            bg.m r1 = (p040bg.m) r1
            if (r1 != 0) goto Ld
            r1 = 0
            goto L11
        Ld:
            java.lang.Class r1 = r1.b()
        L11:
            java.lang.String r2 = "No wrapper found for "
            if (r1 == 0) goto L21a
            int r3 = p040bg.q.f36149a
            ig.C r13 = r13.f36132a
            int r3 = r13.v()
            java.util.List r4 = r13.u()
            java.util.Iterator r4 = r4.iterator()
            r5 = 0
            r8 = r0
            r6 = r5
            r7 = r6
        L29:
            boolean r9 = r4.hasNext()
            if (r9 == 0) goto Lbd
            java.lang.Object r9 = r4.next()
            ig.C$c r9 = (ig.C.c) r9
            ig.z r10 = r9.x()
            ig.z r11 = p187ig.z.ENABLED
            if (r10 == r11) goto L3e
            goto L29
        L3e:
            boolean r10 = r9.y()
            if (r10 == 0) goto La5
            ig.I r10 = r9.w()
            ig.I r11 = p187ig.I.UNKNOWN_PREFIX
            if (r10 == r11) goto L8d
            ig.z r10 = r9.x()
            ig.z r11 = p187ig.z.UNKNOWN_STATUS
            if (r10 == r11) goto L75
            int r10 = r9.v()
            if (r10 != r3) goto L66
            if (r7 != 0) goto L5e
            r7 = r0
            goto L66
        L5e:
            java.security.GeneralSecurityException r13 = new java.security.GeneralSecurityException
            java.lang.String r14 = "keyset contains multiple primary keys"
            r13.<init>(r14)
            throw r13
        L66:
            ig.y r9 = r9.u()
            ig.y$c r9 = r9.u()
            ig.y$c r10 = ig.y.c.ASYMMETRIC_PUBLIC
            if (r9 == r10) goto L73
            r8 = r5
        L73:
            int r6 = r6 + r0
            goto L29
        L75:
            java.security.GeneralSecurityException r13 = new java.security.GeneralSecurityException
            int r14 = r9.v()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object[] r14 = new java.lang.Object[]{r14}
            java.lang.String r0 = "key %d has unknown status"
            java.lang.String r14 = java.lang.String.format(r0, r14)
            r13.<init>(r14)
            throw r13
        L8d:
            java.security.GeneralSecurityException r13 = new java.security.GeneralSecurityException
            int r14 = r9.v()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object[] r14 = new java.lang.Object[]{r14}
            java.lang.String r0 = "key %d has unknown prefix"
            java.lang.String r14 = java.lang.String.format(r0, r14)
            r13.<init>(r14)
            throw r13
        La5:
            java.security.GeneralSecurityException r13 = new java.security.GeneralSecurityException
            int r14 = r9.v()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object[] r14 = new java.lang.Object[]{r14}
            java.lang.String r0 = "key %d has no key data"
            java.lang.String r14 = java.lang.String.format(r0, r14)
            r13.<init>(r14)
            throw r13
        Lbd:
            if (r6 == 0) goto L212
            if (r7 != 0) goto Lcc
            if (r8 == 0) goto Lc4
            goto Lcc
        Lc4:
            java.security.GeneralSecurityException r13 = new java.security.GeneralSecurityException
            java.lang.String r14 = "keyset doesn't contain a valid primary key"
            r13.<init>(r14)
            throw r13
        Lcc:
            bg.l r3 = new bg.l
            r3.<init>(r1)
            java.util.List r4 = r13.u()
            java.util.Iterator r4 = r4.iterator()
        Ld9:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L1c9
            java.lang.Object r6 = r4.next()
            ig.C$c r6 = (ig.C.c) r6
            ig.z r7 = r6.x()
            ig.z r8 = p187ig.z.ENABLED
            if (r7 != r8) goto Ld9
            ig.y r7 = r6.u()
            java.lang.String r7 = r7.v()
            ig.y r9 = r6.u()
            com.google.crypto.tink.shaded.protobuf.h r9 = r9.w()
            java.lang.Object r7 = p040bg.p.d(r7, r9, r1)
            ig.z r9 = r6.x()
            if (r9 != r8) goto L1c1
            bg.l$a r9 = new bg.l$a
            int[] r10 = bg.b.a.f36121a
            ig.I r11 = r6.w()
            int r11 = r11.ordinal()
            r10 = r10[r11]
            r11 = 5
            if (r10 == r0) goto L141
            r12 = 2
            if (r10 == r12) goto L141
            r12 = 3
            if (r10 == r12) goto L12c
            r11 = 4
            if (r10 != r11) goto L124
            byte[] r10 = p040bg.b.f36120a
            goto L155
        L124:
            java.security.GeneralSecurityException r13 = new java.security.GeneralSecurityException
            java.lang.String r14 = "unknown output prefix type"
            r13.<init>(r14)
            throw r13
        L12c:
            java.nio.ByteBuffer r10 = java.nio.ByteBuffer.allocate(r11)
            java.nio.ByteBuffer r10 = r10.put(r0)
            int r11 = r6.v()
            java.nio.ByteBuffer r10 = r10.putInt(r11)
            byte[] r10 = r10.array()
            goto L155
        L141:
            java.nio.ByteBuffer r10 = java.nio.ByteBuffer.allocate(r11)
            java.nio.ByteBuffer r10 = r10.put(r5)
            int r11 = r6.v()
            java.nio.ByteBuffer r10 = r10.putInt(r11)
            byte[] r10 = r10.array()
        L155:
            ig.z r11 = r6.x()
            ig.I r12 = r6.w()
            r9.<init>(r7, r10, r11, r12)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r7.add(r9)
            bg.l$b r10 = new bg.l$b
            byte[] r11 = r9.a()
            r10.<init>(r11)
            java.util.concurrent.ConcurrentHashMap r11 = r3.f36135a
            java.util.List r7 = java.util.Collections.unmodifiableList(r7)
            java.lang.Object r7 = r11.put(r10, r7)
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto L191
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            r12.addAll(r7)
            r12.add(r9)
            java.util.List r7 = java.util.Collections.unmodifiableList(r12)
            r11.put(r10, r7)
        L191:
            int r6 = r6.v()
            int r7 = r13.v()
            if (r6 != r7) goto Ld9
            ig.z r6 = r9.f36140c
            if (r6 != r8) goto L1b9
            byte[] r6 = r9.a()
            java.util.List r6 = r3.a(r6)
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L1b1
            r3.f36136b = r9
            goto Ld9
        L1b1:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "the primary entry cannot be set to an entry which is not held by this primitive set"
            r13.<init>(r14)
            throw r13
        L1b9:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "the primary entry has to be ENABLED"
            r13.<init>(r14)
            throw r13
        L1c1:
            java.security.GeneralSecurityException r13 = new java.security.GeneralSecurityException
            java.lang.String r14 = "only ENABLED key is allowed"
            r13.<init>(r14)
            throw r13
        L1c9:
            java.util.concurrent.ConcurrentHashMap r13 = p040bg.p.f36148e
            java.lang.Object r13 = r13.get(r14)
            bg.m r13 = (p040bg.m) r13
            java.lang.Class<P> r14 = r3.f36137c
            if (r13 == 0) goto L204
            java.lang.Class r0 = r13.b()
            boolean r0 = r0.equals(r14)
            if (r0 == 0) goto L1e4
            java.lang.Object r13 = r13.a(r3)
            return r13
        L1e4:
            java.security.GeneralSecurityException r0 = new java.security.GeneralSecurityException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Wrong input primitive class, expected "
            r1.<init>(r2)
            java.lang.Class r13 = r13.b()
            r1.append(r13)
            java.lang.String r13 = ", got "
            r1.append(r13)
            r1.append(r14)
            java.lang.String r13 = r1.toString()
            r0.<init>(r13)
            throw r0
        L204:
            java.security.GeneralSecurityException r13 = new java.security.GeneralSecurityException
            java.lang.String r14 = r14.getName()
            java.lang.String r14 = r2.concat(r14)
            r13.<init>(r14)
            throw r13
        L212:
            java.security.GeneralSecurityException r13 = new java.security.GeneralSecurityException
            java.lang.String r14 = "keyset must contain at least one ENABLED key"
            r13.<init>(r14)
            throw r13
        L21a:
            java.security.GeneralSecurityException r13 = new java.security.GeneralSecurityException
            java.lang.String r14 = r14.getName()
            java.lang.String r14 = r2.concat(r14)
            r13.<init>(r14)
            throw r13
    }

    public final java.lang.String toString() {
            r0 = this;
            ig.C r0 = r0.f36132a
            ig.D r0 = p040bg.q.a(r0)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
