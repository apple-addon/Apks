package Z3;

/* JADX INFO: renamed from: Z3.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2802j implements Z3.InterfaceC2807o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F3.f f28090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f28091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f28092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f28093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28095g;

    static {
            java.lang.String r0 = "media3.extractor"
            p509z3.x.a(r0)
            return
    }

    public C2802j(F3.f r1, long r2, long r4) {
            r0 = this;
            r0.<init>()
            r0.f28090b = r1
            r0.f28092d = r2
            r0.f28091c = r4
            r1 = 65536(0x10000, float:9.1835E-41)
            byte[] r1 = new byte[r1]
            r0.f28093e = r1
            r1 = 4096(0x1000, float:5.74E-42)
            byte[] r1 = new byte[r1]
            r0.f28089a = r1
            return
    }

    @Override // Z3.InterfaceC2807o
    public final void advancePeekPosition(int r2) throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.c(r2, r0)
            return
    }

    public final boolean c(int r8, boolean r9) throws java.io.IOException {
            r7 = this;
            r7.d(r8)
            int r0 = r7.f28095g
            int r1 = r7.f28094f
            int r0 = r0 - r1
            r5 = r0
        L9:
            if (r5 >= r8) goto L24
            byte[] r2 = r7.f28093e
            int r3 = r7.f28094f
            r1 = r7
            r4 = r8
            r6 = r9
            int r5 = r1.f(r2, r3, r4, r5, r6)
            r7 = -1
            if (r5 != r7) goto L1b
            r7 = 0
            return r7
        L1b:
            int r7 = r1.f28094f
            int r7 = r7 + r5
            r1.f28095g = r7
            r7 = r1
            r8 = r4
            r9 = r6
            goto L9
        L24:
            r1 = r7
            r4 = r8
            int r7 = r1.f28094f
            int r7 = r7 + r4
            r1.f28094f = r7
            r7 = 1
            return r7
    }

    public final void d(int r4) {
            r3 = this;
            int r0 = r3.f28094f
            int r0 = r0 + r4
            byte[] r4 = r3.f28093e
            int r1 = r4.length
            if (r0 <= r1) goto L1d
            int r4 = r4.length
            int r4 = r4 * 2
            r1 = 65536(0x10000, float:9.1835E-41)
            int r1 = r1 + r0
            r2 = 524288(0x80000, float:7.34684E-40)
            int r0 = r0 + r2
            int r4 = C3.d0.j(r4, r1, r0)
            byte[] r0 = r3.f28093e
            byte[] r4 = java.util.Arrays.copyOf(r0, r4)
            r3.f28093e = r4
        L1d:
            return
    }

    public final int e(byte[] r8, int r9, int r10) throws java.io.IOException {
            r7 = this;
            r7.d(r10)
            int r0 = r7.f28095g
            int r3 = r7.f28094f
            int r0 = r0 - r3
            if (r0 != 0) goto L1e
            byte[] r2 = r7.f28093e
            r5 = 0
            r6 = 1
            r1 = r7
            r4 = r10
            int r7 = r1.f(r2, r3, r4, r5, r6)
            r10 = -1
            if (r7 != r10) goto L18
            return r10
        L18:
            int r10 = r1.f28095g
            int r10 = r10 + r7
            r1.f28095g = r10
            goto L24
        L1e:
            r1 = r7
            r4 = r10
            int r7 = java.lang.Math.min(r4, r0)
        L24:
            byte[] r10 = r1.f28093e
            int r0 = r1.f28094f
            java.lang.System.arraycopy(r10, r0, r8, r9, r7)
            int r8 = r1.f28094f
            int r8 = r8 + r7
            r1.f28094f = r8
            return r7
    }

    public final int f(byte[] r2, int r3, int r4, int r5, boolean r6) throws java.io.IOException {
            r1 = this;
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L1e
            int r3 = r3 + r5
            int r4 = r4 - r5
            F3.f r1 = r1.f28090b
            int r1 = r1.read(r2, r3, r4)
            r2 = -1
            if (r1 != r2) goto L1c
            if (r5 != 0) goto L16
            if (r6 == 0) goto L16
            return r2
        L16:
            java.io.EOFException r1 = new java.io.EOFException
            r1.<init>()
            throw r1
        L1c:
            int r5 = r5 + r1
            return r5
        L1e:
            java.io.InterruptedIOException r1 = new java.io.InterruptedIOException
            r1.<init>()
            throw r1
    }

    public final int g(int r8) throws java.io.IOException {
            r7 = this;
            int r0 = r7.f28095g
            int r0 = java.lang.Math.min(r0, r8)
            r7.i(r0)
            if (r0 != 0) goto L1b
            byte[] r2 = r7.f28089a
            int r0 = r2.length
            int r4 = java.lang.Math.min(r8, r0)
            r6 = 1
            r3 = 0
            r5 = 0
            r1 = r7
            int r0 = r1.f(r2, r3, r4, r5, r6)
            goto L1c
        L1b:
            r1 = r7
        L1c:
            r7 = -1
            if (r0 == r7) goto L25
            long r7 = r1.f28092d
            long r2 = (long) r0
            long r7 = r7 + r2
            r1.f28092d = r7
        L25:
            return r0
    }

    @Override // Z3.InterfaceC2807o
    public final long getLength() {
            r2 = this;
            long r0 = r2.f28091c
            return r0
    }

    @Override // Z3.InterfaceC2807o
    public final long getPeekPosition() {
            r4 = this;
            long r0 = r4.f28092d
            int r4 = r4.f28094f
            long r2 = (long) r4
            long r0 = r0 + r2
            return r0
    }

    @Override // Z3.InterfaceC2807o
    public final long getPosition() {
            r2 = this;
            long r0 = r2.f28092d
            return r0
    }

    public final boolean h(int r8, boolean r9) throws java.io.IOException {
            r7 = this;
            int r0 = r7.f28095g
            int r0 = java.lang.Math.min(r0, r8)
            r7.i(r0)
            r5 = r0
        La:
            r0 = -1
            if (r5 >= r8) goto L1f
            if (r5 == r0) goto L1f
            byte[] r2 = r7.f28089a
            int r0 = r2.length
            int r0 = r0 + r5
            int r4 = java.lang.Math.min(r8, r0)
            int r3 = -r5
            r1 = r7
            r6 = r9
            int r5 = r1.f(r2, r3, r4, r5, r6)
            goto La
        L1f:
            r1 = r7
            if (r5 == r0) goto L28
            long r7 = r1.f28092d
            long r2 = (long) r5
            long r7 = r7 + r2
            r1.f28092d = r7
        L28:
            if (r5 == r0) goto L2c
            r7 = 1
            return r7
        L2c:
            r7 = 0
            return r7
    }

    public final void i(int r6) {
            r5 = this;
            int r0 = r5.f28095g
            int r0 = r0 - r6
            r5.f28095g = r0
            r1 = 0
            r5.f28094f = r1
            byte[] r2 = r5.f28093e
            int r3 = r2.length
            r4 = 524288(0x80000, float:7.34684E-40)
            int r3 = r3 - r4
            if (r0 >= r3) goto L16
            r3 = 65536(0x10000, float:9.1835E-41)
            int r3 = r3 + r0
            byte[] r3 = new byte[r3]
            goto L17
        L16:
            r3 = r2
        L17:
            java.lang.System.arraycopy(r2, r6, r3, r1, r0)
            r5.f28093e = r3
            return
    }

    @Override // Z3.InterfaceC2807o
    public final void peekFully(byte[] r2, int r3, int r4) throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.peekFully(r2, r3, r4, r0)
            return
    }

    @Override // Z3.InterfaceC2807o
    public final boolean peekFully(byte[] r1, int r2, int r3, boolean r4) throws java.io.IOException {
            r0 = this;
            boolean r4 = r0.c(r3, r4)
            if (r4 != 0) goto L8
            r0 = 0
            return r0
        L8:
            byte[] r4 = r0.f28093e
            int r0 = r0.f28094f
            int r0 = r0 - r3
            java.lang.System.arraycopy(r4, r0, r1, r2, r3)
            r0 = 1
            return r0
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] r9, int r10, int r11) throws java.io.IOException {
            r8 = this;
            int r0 = r8.f28095g
            r1 = 0
            if (r0 != 0) goto L6
            goto L13
        L6:
            int r0 = java.lang.Math.min(r0, r11)
            byte[] r2 = r8.f28093e
            java.lang.System.arraycopy(r2, r1, r9, r10, r0)
            r8.i(r0)
            r1 = r0
        L13:
            if (r1 != 0) goto L20
            r6 = 0
            r7 = 1
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            int r1 = r2.f(r3, r4, r5, r6, r7)
            goto L21
        L20:
            r2 = r8
        L21:
            r8 = -1
            if (r1 == r8) goto L2a
            long r8 = r2.f28092d
            long r10 = (long) r1
            long r8 = r8 + r10
            r2.f28092d = r8
        L2a:
            return r1
    }

    @Override // Z3.InterfaceC2807o
    public final void readFully(byte[] r2, int r3, int r4) throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.readFully(r2, r3, r4, r0)
            return
    }

    @Override // Z3.InterfaceC2807o
    public final boolean readFully(byte[] r9, int r10, int r11, boolean r12) throws java.io.IOException {
            r8 = this;
            int r0 = r8.f28095g
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto L13
        L7:
            int r0 = java.lang.Math.min(r0, r11)
            byte[] r2 = r8.f28093e
            java.lang.System.arraycopy(r2, r1, r9, r10, r0)
            r8.i(r0)
        L13:
            r6 = r0
        L14:
            r0 = -1
            if (r6 >= r11) goto L23
            if (r6 == r0) goto L23
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r7 = r12
            int r6 = r2.f(r3, r4, r5, r6, r7)
            goto L14
        L23:
            r2 = r8
            if (r6 == r0) goto L2c
            long r8 = r2.f28092d
            long r10 = (long) r6
            long r8 = r8 + r10
            r2.f28092d = r8
        L2c:
            if (r6 == r0) goto L30
            r8 = 1
            return r8
        L30:
            return r1
    }

    @Override // Z3.InterfaceC2807o
    public final void resetPeekPosition() {
            r1 = this;
            r0 = 0
            r1.f28094f = r0
            return
    }

    @Override // Z3.InterfaceC2807o
    public final void skipFully(int r2) throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.h(r2, r0)
            return
    }
}
