package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements wk.InterfaceC6717g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wk.G f82373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wk.C6716f f82374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f82375c;

    public B(wk.G r2) {
            r1 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f82373a = r2
            wk.f r2 = new wk.f
            r2.<init>()
            r1.f82374b = r2
            return
    }

    @Override // wk.InterfaceC6717g
    public final wk.InterfaceC6717g P(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "string"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.f82375c
            if (r0 != 0) goto L12
            wk.f r0 = r1.f82374b
            r0.M0(r2)
            r1.a()
            return r1
        L12:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "closed"
            r1.<init>(r2)
            throw r1
    }

    @Override // wk.InterfaceC6717g
    public final wk.InterfaceC6717g W(byte[] r3) {
            r2 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r2.f82375c
            if (r0 != 0) goto L16
            wk.f r0 = r2.f82374b
            r0.getClass()
            int r1 = r3.length
            r0.c0(r1, r3)
            r2.a()
            return r2
        L16:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "closed"
            r2.<init>(r3)
            throw r2
    }

    @Override // wk.InterfaceC6717g
    public final wk.InterfaceC6717g X(wk.C6719i r2) {
            r1 = this;
            java.lang.String r0 = "byteString"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.f82375c
            if (r0 != 0) goto L12
            wk.f r0 = r1.f82374b
            r0.e0(r2)
            r1.a()
            return r1
        L12:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "closed"
            r1.<init>(r2)
            throw r1
    }

    @Override // wk.InterfaceC6717g
    public final wk.InterfaceC6717g Z(long r2) {
            r1 = this;
            boolean r0 = r1.f82375c
            if (r0 != 0) goto Ld
            wk.f r0 = r1.f82374b
            r0.v0(r2)
            r1.a()
            return r1
        Ld:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "closed"
            r1.<init>(r2)
            throw r1
    }

    public final wk.InterfaceC6717g a() {
            r5 = this;
            boolean r0 = r5.f82375c
            if (r0 != 0) goto L16
            wk.f r0 = r5.f82374b
            long r1 = r0.b()
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L15
            wk.G r3 = r5.f82373a
            r3.a0(r0, r1)
        L15:
            return r5
        L16:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "closed"
            r5.<init>(r0)
            throw r5
    }

    @Override // wk.G
    public final void a0(wk.C6716f r2, long r3) {
            r1 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.f82375c
            if (r0 != 0) goto L12
            wk.f r0 = r1.f82374b
            r0.a0(r2, r3)
            r1.a()
            return
        L12:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "closed"
            r1.<init>(r2)
            throw r1
    }

    public final wk.InterfaceC6717g b(int r2) {
            r1 = this;
            boolean r0 = r1.f82375c
            if (r0 != 0) goto Ld
            wk.f r0 = r1.f82374b
            r0.D0(r2)
            r1.a()
            return r1
        Ld:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "closed"
            r1.<init>(r2)
            throw r1
    }

    @Override // wk.G, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r6 = this;
            wk.G r0 = r6.f82373a
            boolean r1 = r6.f82375c
            if (r1 != 0) goto L25
            wk.f r1 = r6.f82374b     // Catch: java.lang.Throwable -> L15
            long r2 = r1.f82414b     // Catch: java.lang.Throwable -> L15
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 <= 0) goto L13
            r0.a0(r1, r2)     // Catch: java.lang.Throwable -> L15
        L13:
            r1 = 0
            goto L16
        L15:
            r1 = move-exception
        L16:
            r0.close()     // Catch: java.lang.Throwable -> L1a
            goto L1e
        L1a:
            r0 = move-exception
            if (r1 != 0) goto L1e
            r1 = r0
        L1e:
            r0 = 1
            r6.f82375c = r0
            if (r1 != 0) goto L24
            goto L25
        L24:
            throw r1
        L25:
            return
    }

    @Override // wk.G, java.io.Flushable
    public final void flush() {
            r5 = this;
            boolean r0 = r5.f82375c
            if (r0 != 0) goto L17
            wk.f r0 = r5.f82374b
            long r1 = r0.f82414b
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            wk.G r5 = r5.f82373a
            if (r3 <= 0) goto L13
            r5.a0(r0, r1)
        L13:
            r5.flush()
            return
        L17:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "closed"
            r5.<init>(r0)
            throw r5
    }

    @Override // wk.InterfaceC6717g
    public final wk.C6716f g() {
            r0 = this;
            wk.f r0 = r0.f82374b
            return r0
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
            r0 = this;
            boolean r0 = r0.f82375c
            r0 = r0 ^ 1
            return r0
    }

    @Override // wk.InterfaceC6717g
    public final wk.InterfaceC6717g k0(int r2) {
            r1 = this;
            boolean r0 = r1.f82375c
            if (r0 != 0) goto Ld
            wk.f r0 = r1.f82374b
            r0.o0(r2)
            r1.a()
            return r1
        Ld:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "closed"
            r1.<init>(r2)
            throw r1
    }

    @Override // wk.G
    public final wk.J q() {
            r0 = this;
            wk.G r0 = r0.f82373a
            wk.J r0 = r0.q()
            return r0
    }

    @Override // wk.InterfaceC6717g
    public final wk.InterfaceC6717g t0(int r2, byte[] r3) {
            r1 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r1.f82375c
            if (r0 != 0) goto L12
            wk.f r0 = r1.f82374b
            r0.c0(r2, r3)
            r1.a()
            return r1
        L12:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "closed"
            r1.<init>(r2)
            throw r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "buffer("
            r0.<init>(r1)
            wk.G r2 = r2.f82373a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(java.nio.ByteBuffer r2) {
            r1 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.f82375c
            if (r0 != 0) goto L13
            wk.f r0 = r1.f82374b
            int r2 = r0.write(r2)
            r1.a()
            return r2
        L13:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "closed"
            r1.<init>(r2)
            throw r1
    }
}
