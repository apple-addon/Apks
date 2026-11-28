package p414u4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f76444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f76445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f76446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f76447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f76448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3.K f76449g;

    public e() {
            r2 = this;
            r2.<init>()
            r0 = 255(0xff, float:3.57E-43)
            int[] r1 = new int[r0]
            r2.f76448f = r1
            C3.K r1 = new C3.K
            r1.<init>(r0)
            r2.f76449g = r1
            return
    }

    public final boolean a(Z3.C2802j r7, boolean r8) throws java.io.IOException {
            r6 = this;
            r0 = 0
            r6.f76443a = r0
            r1 = 0
            r6.f76444b = r1
            r6.f76445c = r0
            r6.f76446d = r0
            r6.f76447e = r0
            C3.K r1 = r6.f76449g
            r2 = 27
            r1.K(r2)
            byte[] r3 = r1.f1638a
            boolean r2 = r7.peekFully(r3, r0, r2, r8)     // Catch: java.io.EOFException -> L1b
            goto L1f
        L1b:
            r2 = move-exception
            if (r8 == 0) goto L87
            r2 = r0
        L1f:
            if (r2 == 0) goto L86
            long r2 = r1.C()
            r4 = 1332176723(0x4f676753, double:6.58182753E-315)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L2d
            goto L86
        L2d:
            int r2 = r1.A()
            if (r2 == 0) goto L3d
            if (r8 == 0) goto L36
            goto L86
        L36:
            java.lang.String r6 = "unsupported bit stream revision"
            z3.B r6 = p509z3.B.c(r6)
            throw r6
        L3d:
            int r2 = r1.A()
            r6.f76443a = r2
            long r2 = r1.p()
            r6.f76444b = r2
            r1.r()
            r1.r()
            r1.r()
            int r2 = r1.A()
            r6.f76445c = r2
            int r3 = r2 + 27
            r6.f76446d = r3
            r1.K(r2)
            byte[] r2 = r1.f1638a
            int r3 = r6.f76445c
            boolean r7 = r7.peekFully(r2, r0, r3, r8)     // Catch: java.io.EOFException -> L68
            goto L6c
        L68:
            r7 = move-exception
            if (r8 == 0) goto L85
            r7 = r0
        L6c:
            if (r7 != 0) goto L6f
            goto L86
        L6f:
            int r7 = r6.f76445c
            if (r0 >= r7) goto L83
            int r7 = r1.A()
            int[] r8 = r6.f76448f
            r8[r0] = r7
            int r8 = r6.f76447e
            int r8 = r8 + r7
            r6.f76447e = r8
            int r0 = r0 + 1
            goto L6f
        L83:
            r6 = 1
            return r6
        L85:
            throw r7
        L86:
            return r0
        L87:
            throw r2
    }

    public final boolean b(Z3.C2802j r9, long r10) throws java.io.IOException {
            r8 = this;
            long r0 = r9.f28092d
            long r2 = r9.getPeekPosition()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 != 0) goto Le
            r0 = r2
            goto Lf
        Le:
            r0 = r1
        Lf:
            F3.m.n(r0)
            C3.K r8 = r8.f76449g
            r0 = 4
            r8.K(r0)
        L18:
            r3 = -1
            int r3 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r3 == 0) goto L27
            long r4 = r9.f28092d
            r6 = 4
            long r4 = r4 + r6
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 >= 0) goto L46
        L27:
            byte[] r4 = r8.f1638a
            boolean r4 = r9.peekFully(r4, r1, r0, r2)     // Catch: java.io.EOFException -> L2e
            goto L2f
        L2e:
            r4 = r1
        L2f:
            if (r4 == 0) goto L46
            r8.N(r1)
            long r3 = r8.C()
            r5 = 1332176723(0x4f676753, double:6.58182753E-315)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L42
            r9.f28094f = r1
            return r2
        L42:
            r9.h(r2, r1)
            goto L18
        L46:
            if (r3 == 0) goto L4e
            long r4 = r9.f28092d
            int r8 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r8 >= 0) goto L56
        L4e:
            int r8 = r9.g(r2)
            r0 = -1
            if (r8 == r0) goto L56
            goto L46
        L56:
            return r1
    }
}
