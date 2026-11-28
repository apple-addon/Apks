package p394t4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.UUID f76009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f76010b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f76011c;

        public a(java.util.UUID r1, int r2, byte[] r3, java.util.UUID[] r4) {
                r0 = this;
                r0.<init>()
                r0.f76009a = r1
                r0.f76010b = r2
                r0.f76011c = r3
                return
        }
    }

    public static byte[] a(java.util.UUID r5, byte[] r6) {
            r0 = 0
            if (r6 == 0) goto L5
            int r1 = r6.length
            goto L6
        L5:
            r1 = r0
        L6:
            int r1 = r1 + 32
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r1)
            r2.putInt(r1)
            r1 = 1886614376(0x70737368, float:3.013775E29)
            r2.putInt(r1)
            r2.putInt(r0)
            long r3 = r5.getMostSignificantBits()
            r2.putLong(r3)
            long r3 = r5.getLeastSignificantBits()
            r2.putLong(r3)
            if (r6 == 0) goto L33
            int r5 = r6.length
            if (r5 == 0) goto L33
            int r5 = r6.length
            r2.putInt(r5)
            r2.put(r6)
            goto L36
        L33:
            r2.putInt(r0)
        L36:
            byte[] r5 = r2.array()
            return r5
    }

    public static byte[] b(byte[] r4) {
            t4.i$a r0 = c(r4)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r2 = r0.f76010b
            if (r2 == 0) goto Ld
            return r1
        Ld:
            java.util.UUID r0 = r0.f76009a
            java.util.UUID r2 = p509z3.C7048k.f86768e
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L18
            return r1
        L18:
            r0 = 16
            byte[] r1 = new byte[r0]
            int r2 = r4.length
            int r2 = r2 + (-22)
            r3 = 0
            java.lang.System.arraycopy(r4, r2, r1, r3, r0)
            return r1
    }

    public static t4.i.a c(byte[] r12) {
            C3.K r0 = new C3.K
            r0.<init>(r12)
            int r12 = r0.f1640c
            r1 = 32
            r2 = 0
            if (r12 >= r1) goto Ld
            return r2
        Ld:
            r12 = 0
            r0.N(r12)
            int r1 = r0.a()
            int r3 = r0.m()
            if (r3 == r1) goto L35
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "Advertised atom size ("
            r12.<init>(r0)
            r12.append(r3)
            java.lang.String r0 = ") does not match buffer size: "
            r12.append(r0)
            r12.append(r1)
            java.lang.String r12 = r12.toString()
            C3.C1005x.g(r12)
            return r2
        L35:
            int r1 = r0.m()
            r3 = 1886614376(0x70737368, float:3.013775E29)
            if (r1 == r3) goto L44
            java.lang.String r12 = "Atom type is not pssh: "
            A3.f.f(r1, r12)
            return r2
        L44:
            int r1 = r0.m()
            int r1 = p394t4.b.e(r1)
            r3 = 1
            if (r1 <= r3) goto L55
            java.lang.String r12 = "Unsupported pssh version: "
            A3.f.f(r1, r12)
            return r2
        L55:
            java.util.UUID r4 = new java.util.UUID
            long r5 = r0.u()
            long r7 = r0.u()
            r4.<init>(r5, r7)
            if (r1 != r3) goto L7f
            int r3 = r0.E()
            java.util.UUID[] r5 = new java.util.UUID[r3]
            r6 = r12
        L6b:
            if (r6 >= r3) goto L80
            java.util.UUID r7 = new java.util.UUID
            long r8 = r0.u()
            long r10 = r0.u()
            r7.<init>(r8, r10)
            r5[r6] = r7
            int r6 = r6 + 1
            goto L6b
        L7f:
            r5 = r2
        L80:
            int r3 = r0.E()
            int r6 = r0.a()
            if (r3 == r6) goto La4
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "Atom data size ("
            r12.<init>(r0)
            r12.append(r3)
            java.lang.String r0 = ") does not match the bytes left: "
            r12.append(r0)
            r12.append(r6)
            java.lang.String r12 = r12.toString()
            C3.C1005x.g(r12)
            return r2
        La4:
            byte[] r2 = new byte[r3]
            r0.k(r2, r12, r3)
            t4.i$a r12 = new t4.i$a
            r12.<init>(r4, r1, r2, r5)
            return r12
    }

    public static byte[] d(byte[] r3, java.util.UUID r4) {
            t4.i$a r3 = c(r3)
            r0 = 0
            if (r3 != 0) goto L8
            return r0
        L8:
            java.util.UUID r1 = r3.f76009a
            boolean r2 = r4.equals(r1)
            if (r2 != 0) goto L2f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r2 = "UUID mismatch. Expected: "
            r3.<init>(r2)
            r3.append(r4)
            java.lang.String r4 = ", got: "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r4 = "."
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            C3.C1005x.g(r3)
            return r0
        L2f:
            byte[] r3 = r3.f76011c
            return r3
    }
}
