package wk;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements InterfaceC6717g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f82373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C6716f f82374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f82375c;

    public B(G sink) {
        kotlin.jvm.internal.l.g(sink, "sink");
        this.f82373a = sink;
        this.f82374b = new C6716f();
    }

    @Override // wk.InterfaceC6717g
    public final InterfaceC6717g P(String string) {
        kotlin.jvm.internal.l.g(string, "string");
        if (this.f82375c) {
            throw new IllegalStateException("closed");
        }
        this.f82374b.M0(string);
        a();
        return this;
    }

    @Override // wk.InterfaceC6717g
    public final InterfaceC6717g W(byte[] source) throws IOException {
        kotlin.jvm.internal.l.g(source, "source");
        if (this.f82375c) {
            throw new IllegalStateException("closed");
        }
        C6716f c6716f = this.f82374b;
        c6716f.getClass();
        c6716f.c0(source.length, source);
        a();
        return this;
    }

    @Override // wk.InterfaceC6717g
    public final InterfaceC6717g X(C6719i byteString) throws IOException {
        kotlin.jvm.internal.l.g(byteString, "byteString");
        if (this.f82375c) {
            throw new IllegalStateException("closed");
        }
        this.f82374b.e0(byteString);
        a();
        return this;
    }

    @Override // wk.InterfaceC6717g
    public final InterfaceC6717g Z(long j10) throws IOException {
        if (this.f82375c) {
            throw new IllegalStateException("closed");
        }
        this.f82374b.v0(j10);
        a();
        return this;
    }

    public final InterfaceC6717g a() throws IOException {
        if (this.f82375c) {
            throw new IllegalStateException("closed");
        }
        C6716f c6716f = this.f82374b;
        long jB = c6716f.b();
        if (jB > 0) {
            this.f82373a.a0(c6716f, jB);
        }
        return this;
    }

    @Override // wk.G
    public final void a0(C6716f source, long j10) throws IOException {
        kotlin.jvm.internal.l.g(source, "source");
        if (this.f82375c) {
            throw new IllegalStateException("closed");
        }
        this.f82374b.a0(source, j10);
        a();
    }

    public final InterfaceC6717g b(int i10) throws IOException {
        if (this.f82375c) {
            throw new IllegalStateException("closed");
        }
        this.f82374b.D0(i10);
        a();
        return this;
    }

    @Override // wk.G, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        G g10 = this.f82373a;
        if (this.f82375c) {
            return;
        }
        C6716f c6716f = this.f82374b;
        long j10 = c6716f.f82414b;
        if (j10 > 0) {
            g10.a0(c6716f, j10);
        }
        th = null;
        try {
            g10.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f82375c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // wk.G, java.io.Flushable
    public final void flush() {
        if (this.f82375c) {
            throw new IllegalStateException("closed");
        }
        C6716f c6716f = this.f82374b;
        long j10 = c6716f.f82414b;
        G g10 = this.f82373a;
        if (j10 > 0) {
            g10.a0(c6716f, j10);
        }
        g10.flush();
    }

    @Override // wk.InterfaceC6717g
    public final C6716f g() {
        return this.f82374b;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f82375c;
    }

    @Override // wk.InterfaceC6717g
    public final InterfaceC6717g k0(int i10) {
        if (this.f82375c) {
            throw new IllegalStateException("closed");
        }
        this.f82374b.o0(i10);
        a();
        return this;
    }

    @Override // wk.G
    public final J q() {
        return this.f82373a.q();
    }

    @Override // wk.InterfaceC6717g
    public final InterfaceC6717g t0(int i10, byte[] source) throws IOException {
        kotlin.jvm.internal.l.g(source, "source");
        if (this.f82375c) {
            throw new IllegalStateException("closed");
        }
        this.f82374b.c0(i10, source);
        a();
        return this;
    }

    public final String toString() {
        return "buffer(" + this.f82373a + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer source) throws IOException {
        kotlin.jvm.internal.l.g(source, "source");
        if (this.f82375c) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f82374b.write(source);
        a();
        return iWrite;
    }
}
