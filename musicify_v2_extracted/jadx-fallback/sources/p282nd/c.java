package p282nd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends java.io.OutputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f65863f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p282nd.a f65864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedList<byte[]> f65865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f65866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f65867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f65868e;

    static {
            r0 = 0
            byte[] r0 = new byte[r0]
            p282nd.c.f65863f = r0
            return
    }

    public c(p282nd.a r2) {
            r1 = this;
            r1.<init>()
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r1.f65865b = r0
            r1.f65864a = r2
            if (r2 != 0) goto L13
            r2 = 500(0x1f4, float:7.0E-43)
            byte[] r2 = new byte[r2]
            goto L18
        L13:
            r0 = 2
            byte[] r2 = r2.a(r0)
        L18:
            r1.f65867d = r2
            return
    }

    public final void a() {
            r3 = this;
            int r0 = r3.f65866c
            byte[] r1 = r3.f65867d
            int r1 = r1.length
            int r0 = r0 + r1
            if (r0 < 0) goto L26
            r3.f65866c = r0
            int r0 = r0 >> 1
            r1 = 1000(0x3e8, float:1.401E-42)
            int r0 = java.lang.Math.max(r0, r1)
            r1 = 262144(0x40000, float:3.67342E-40)
            if (r0 <= r1) goto L17
            r0 = r1
        L17:
            java.util.LinkedList<byte[]> r1 = r3.f65865b
            byte[] r2 = r3.f65867d
            r1.add(r2)
            byte[] r0 = new byte[r0]
            r3.f65867d = r0
            r0 = 0
            r3.f65868e = r0
            return
        L26:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Maximum Java array size (2GB) exceeded by `ByteArrayBuilder`"
            r3.<init>(r0)
            throw r3
    }

    public final void b(int r4) {
            r3 = this;
            int r0 = r3.f65868e
            byte[] r1 = r3.f65867d
            int r1 = r1.length
            if (r0 < r1) goto La
            r3.a()
        La:
            byte[] r0 = r3.f65867d
            int r1 = r3.f65868e
            int r2 = r1 + 1
            r3.f65868e = r2
            byte r3 = (byte) r4
            r0[r1] = r3
            return
    }

    public final byte[] c() {
            r8 = this;
            int r0 = r8.f65866c
            int r1 = r8.f65868e
            int r0 = r0 + r1
            if (r0 != 0) goto La
            byte[] r8 = p282nd.c.f65863f
            return r8
        La:
            byte[] r1 = new byte[r0]
            java.util.LinkedList<byte[]> r2 = r8.f65865b
            java.util.Iterator r3 = r2.iterator()
            r4 = 0
            r5 = r4
        L14:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L26
            java.lang.Object r6 = r3.next()
            byte[] r6 = (byte[]) r6
            int r7 = r6.length
            java.lang.System.arraycopy(r6, r4, r1, r5, r7)
            int r5 = r5 + r7
            goto L14
        L26:
            byte[] r3 = r8.f65867d
            int r6 = r8.f65868e
            java.lang.System.arraycopy(r3, r4, r1, r5, r6)
            int r3 = r8.f65868e
            int r5 = r5 + r3
            if (r5 != r0) goto L3c
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L3b
            r8.reset()
        L3b:
            return r1
        L3c:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException
            java.lang.String r1 = "Internal error: total len assumed to be "
            java.lang.String r2 = ", copied "
            java.lang.String r3 = " bytes"
            java.lang.String r0 = B3.b.a(r1, r0, r2, r5, r3)
            r8.<init>(r0)
            throw r8
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r0 = this;
            return
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
            r0 = this;
            return
    }

    public final void reset() {
            r1 = this;
            r0 = 0
            r1.f65866c = r0
            r1.f65868e = r0
            java.util.LinkedList<byte[]> r1 = r1.f65865b
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L10
            r1.clear()
        L10:
            return
    }

    @Override // java.io.OutputStream
    public final void write(int r1) {
            r0 = this;
            r0.b(r1)
            return
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r3) {
            r2 = this;
            int r0 = r3.length
            r1 = 0
            r2.write(r3, r1, r0)
            return
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r4, int r5, int r6) {
            r3 = this;
        L0:
            byte[] r0 = r3.f65867d
            int r0 = r0.length
            int r1 = r3.f65868e
            int r0 = r0 - r1
            int r0 = java.lang.Math.min(r0, r6)
            if (r0 <= 0) goto L1a
            byte[] r1 = r3.f65867d
            int r2 = r3.f65868e
            java.lang.System.arraycopy(r4, r5, r1, r2, r0)
            int r5 = r5 + r0
            int r1 = r3.f65868e
            int r1 = r1 + r0
            r3.f65868e = r1
            int r6 = r6 - r0
        L1a:
            if (r6 > 0) goto L1d
            return
        L1d:
            r3.a()
            goto L0
    }
}
