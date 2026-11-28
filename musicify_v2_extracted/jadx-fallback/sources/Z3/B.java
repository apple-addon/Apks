package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f27956a;

    public B() {
            r2 = this;
            r2.<init>()
            C3.K r0 = new C3.K
            r1 = 10
            r0.<init>(r1)
            r2.f27956a = r0
            return
    }

    public final p509z3.z a(Z3.C2802j r12, n4.g.a r13, int r14) throws java.io.IOException {
            r11 = this;
            r0 = 0
            r1 = 0
            r2 = r0
        L3:
            r3 = r0
        L4:
            int r4 = r3 % 10
            int r5 = r4 + 10
            r6 = 10
            C3.K r7 = r11.f27956a
            if (r4 != 0) goto L17
            if (r3 == 0) goto L17
            byte[] r8 = r7.f1638a
            r9 = 9
            java.lang.System.arraycopy(r8, r6, r8, r0, r9)
        L17:
            if (r3 != 0) goto L1b
            r8 = r6
            goto L1c
        L1b:
            r8 = 1
        L1c:
            byte[] r9 = r7.f1638a     // Catch: java.io.EOFException -> L9b
            int r10 = r5 - r8
            r12.peekFully(r9, r10, r8, r0)     // Catch: java.io.EOFException -> L9b
            r7.N(r4)
            r7.M(r5)
            int r4 = r7.a()
            r5 = 3
            if (r4 < r5) goto L7b
            int r4 = r7.D()
            int r8 = r7.f1639b
            int r8 = r8 - r5
            r7.f1639b = r8
            r5 = 4801587(0x494433, float:6.728456E-39)
            if (r4 != r5) goto L63
            r3 = 6
            r7.O(r3)
            int r3 = r7.z()
            int r4 = r3 + 10
            if (r1 != 0) goto L5e
            byte[] r1 = new byte[r4]
            byte[] r5 = r7.f1638a
            java.lang.System.arraycopy(r5, r8, r1, r0, r6)
            r12.peekFully(r1, r6, r3, r0)
            n4.g r3 = new n4.g
            r3.<init>(r13)
            z3.z r1 = r3.h1(r4, r1)
            goto L61
        L5e:
            r12.c(r3, r0)
        L61:
            int r2 = r2 + r4
            goto L3
        L63:
            int r4 = r7.i()
            int r4 = Z3.D.a(r4)
            r5 = -1
            if (r4 == r5) goto L6f
            goto L9b
        L6f:
            if (r3 != 0) goto L76
            r4 = 20
            r7.c(r4)
        L76:
            int r3 = r3 + 1
            if (r3 <= r14) goto L4
            goto L9b
        L7b:
            java.lang.IndexOutOfBoundsException r11 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "position="
            r12.<init>(r13)
            int r13 = r7.f1639b
            r12.append(r13)
            java.lang.String r13 = ", limit="
            r12.append(r13)
            int r13 = r7.f1640c
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        L9b:
            r12.f28094f = r0
            r12.c(r2, r0)
            return r1
    }
}
