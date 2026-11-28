package K3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X extends A3.m {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10306i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10307j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10308k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f10309m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10310n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f10311o;

    @Override // A3.l
    public final long b(long r3) {
            r2 = this;
            int r0 = r2.f10307j
            int r1 = r2.f10306i
            int r0 = r0 + r1
            long r0 = (long) r0
            A3.l$a r2 = r2.f209b
            int r2 = r2.f203a
            long r0 = C3.d0.T(r2, r0)
            long r3 = r3 - r0
            r0 = 0
            long r2 = java.lang.Math.max(r0, r3)
            return r2
    }

    @Override // A3.m
    public final A3.l.a d(A3.l.a r2) throws A3.l.c {
            r1 = this;
            int r0 = r2.f205c
            boolean r0 = C3.d0.I(r0)
            if (r0 == 0) goto L18
            r0 = 1
            r1.f10308k = r0
            int r0 = r1.f10306i
            if (r0 != 0) goto L17
            int r1 = r1.f10307j
            if (r1 == 0) goto L14
            goto L17
        L14:
            A3.l$a r1 = A3.l.a.f202e
            return r1
        L17:
            return r2
        L18:
            A3.l$c r1 = new A3.l$c
            r1.<init>(r2)
            throw r1
    }

    @Override // A3.m
    public final void e() {
            r3 = this;
            boolean r0 = r3.f10308k
            r1 = 0
            if (r0 == 0) goto L17
            r3.f10308k = r1
            int r0 = r3.f10307j
            A3.l$a r2 = r3.f209b
            int r2 = r2.f206d
            int r0 = r0 * r2
            byte[] r0 = new byte[r0]
            r3.f10309m = r0
            int r0 = r3.f10306i
            int r0 = r0 * r2
            r3.l = r0
        L17:
            r3.f10310n = r1
            return
    }

    @Override // A3.m
    public final void f() {
            r5 = this;
            boolean r0 = r5.f10308k
            if (r0 == 0) goto L16
            int r0 = r5.f10310n
            if (r0 <= 0) goto L13
            long r1 = r5.f10311o
            A3.l$a r3 = r5.f209b
            int r3 = r3.f206d
            int r0 = r0 / r3
            long r3 = (long) r0
            long r1 = r1 + r3
            r5.f10311o = r1
        L13:
            r0 = 0
            r5.f10310n = r0
        L16:
            return
    }

    @Override // A3.m
    public final void g() {
            r1 = this;
            byte[] r0 = C3.d0.f1725f
            r1.f10309m = r0
            return
    }

    @Override // A3.m, A3.l
    public final java.nio.ByteBuffer getOutput() {
            r4 = this;
            boolean r0 = super.isEnded()
            if (r0 == 0) goto L1c
            int r0 = r4.f10310n
            if (r0 <= 0) goto L1c
            java.nio.ByteBuffer r0 = r4.h(r0)
            byte[] r1 = r4.f10309m
            int r2 = r4.f10310n
            r3 = 0
            java.nio.ByteBuffer r0 = r0.put(r1, r3, r2)
            r0.flip()
            r4.f10310n = r3
        L1c:
            java.nio.ByteBuffer r4 = super.getOutput()
            return r4
    }

    @Override // A3.m, A3.l
    public final boolean isEnded() {
            r1 = this;
            boolean r0 = super.isEnded()
            if (r0 == 0) goto Lc
            int r1 = r1.f10310n
            if (r1 != 0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    @Override // A3.l
    public final void queueInput(java.nio.ByteBuffer r9) {
            r8 = this;
            int r0 = r9.position()
            int r1 = r9.limit()
            int r2 = r1 - r0
            if (r2 != 0) goto Ld
            goto L2c
        Ld:
            int r3 = r8.l
            int r3 = java.lang.Math.min(r2, r3)
            long r4 = r8.f10311o
            A3.l$a r6 = r8.f209b
            int r6 = r6.f206d
            int r6 = r3 / r6
            long r6 = (long) r6
            long r4 = r4 + r6
            r8.f10311o = r4
            int r4 = r8.l
            int r4 = r4 - r3
            r8.l = r4
            int r0 = r0 + r3
            r9.position(r0)
            int r0 = r8.l
            if (r0 <= 0) goto L2d
        L2c:
            return
        L2d:
            int r2 = r2 - r3
            int r0 = r8.f10310n
            int r0 = r0 + r2
            byte[] r3 = r8.f10309m
            int r3 = r3.length
            int r0 = r0 - r3
            java.nio.ByteBuffer r3 = r8.h(r0)
            int r4 = r8.f10310n
            r5 = 0
            int r4 = C3.d0.j(r0, r5, r4)
            byte[] r6 = r8.f10309m
            r3.put(r6, r5, r4)
            int r0 = r0 - r4
            int r0 = C3.d0.j(r0, r5, r2)
            int r6 = r9.position()
            int r6 = r6 + r0
            r9.limit(r6)
            r3.put(r9)
            r9.limit(r1)
            int r2 = r2 - r0
            int r0 = r8.f10310n
            int r0 = r0 - r4
            r8.f10310n = r0
            byte[] r1 = r8.f10309m
            java.lang.System.arraycopy(r1, r4, r1, r5, r0)
            byte[] r0 = r8.f10309m
            int r1 = r8.f10310n
            r9.get(r0, r1, r2)
            int r9 = r8.f10310n
            int r9 = r9 + r2
            r8.f10310n = r9
            r3.flip()
            return
    }
}
