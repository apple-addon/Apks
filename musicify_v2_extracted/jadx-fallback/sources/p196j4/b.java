package p196j4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends p082de.AbstractC4927f {
    @Override // p082de.AbstractC4927f
    public final p509z3.z K0(p176i4.a r14, java.nio.ByteBuffer r15) {
            r13 = this;
            byte r13 = r15.get()
            r14 = 116(0x74, float:1.63E-43)
            r0 = 0
            if (r13 != r14) goto Ldd
            C3.I r13 = new C3.I
            byte[] r14 = r15.array()
            int r15 = r15.limit()
            r13.<init>(r14, r15)
            r14 = 12
            r13.o(r14)
            int r15 = r13.g(r14)
            int r1 = r13.d()
            int r1 = r1 + r15
            r15 = 4
            int r1 = r1 - r15
            r2 = 44
            r13.o(r2)
            int r2 = r13.g(r14)
            r13.p(r2)
            r2 = 16
            r13.o(r2)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L3c:
            int r4 = r13.d()
            if (r4 >= r1) goto Ld0
            r4 = 48
            r13.o(r4)
            r4 = 8
            int r5 = r13.g(r4)
            r13.o(r15)
            int r6 = r13.g(r14)
            int r7 = r13.d()
            int r7 = r7 + r6
            r6 = r0
            r8 = r6
        L5b:
            int r9 = r13.d()
            if (r9 >= r7) goto Lb9
            int r9 = r13.g(r4)
            int r10 = r13.g(r4)
            int r11 = r13.d()
            int r11 = r11 + r10
            r12 = 2
            if (r9 != r12) goto La2
            int r9 = r13.g(r2)
            r13.o(r4)
            r10 = 3
            if (r9 != r10) goto Lb3
        L7b:
            int r9 = r13.d()
            if (r9 >= r11) goto Lb3
            int r6 = r13.g(r4)
            java.nio.charset.Charset r9 = java.nio.charset.StandardCharsets.US_ASCII
            byte[] r10 = new byte[r6]
            r13.j(r6, r10)
            java.lang.String r6 = new java.lang.String
            r6.<init>(r10, r9)
            int r9 = r13.g(r4)
            r10 = 0
        L96:
            if (r10 >= r9) goto L7b
            int r12 = r13.g(r4)
            r13.p(r12)
            int r10 = r10 + 1
            goto L96
        La2:
            r12 = 21
            if (r9 != r12) goto Lb3
            java.nio.charset.Charset r8 = java.nio.charset.StandardCharsets.US_ASCII
            byte[] r9 = new byte[r10]
            r13.j(r10, r9)
            java.lang.String r10 = new java.lang.String
            r10.<init>(r9, r8)
            r8 = r10
        Lb3:
            int r11 = r11 * 8
            r13.m(r11)
            goto L5b
        Lb9:
            int r7 = r7 * 8
            r13.m(r7)
            if (r6 == 0) goto L3c
            if (r8 == 0) goto L3c
            j4.a r4 = new j4.a
            java.lang.String r6 = r6.concat(r8)
            r4.<init>(r5, r6)
            r3.add(r4)
            goto L3c
        Ld0:
            boolean r13 = r3.isEmpty()
            if (r13 == 0) goto Ld7
            goto Ldd
        Ld7:
            z3.z r13 = new z3.z
            r13.<init>(r3)
            return r13
        Ldd:
            return r0
    }
}
