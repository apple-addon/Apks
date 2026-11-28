package p939wk;

import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: wk.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24727B implements InterfaceC24743g {

    /* JADX INFO: renamed from: a */
    public final InterfaceC24732G f84217a;

    /* JADX INFO: renamed from: b */
    public final C24742f f84218b;

    /* JADX INFO: renamed from: c */
    public boolean f84219c;

    public C24727B(InterfaceC24732G sink) {
        C19981l.m26525g(sink, "sink");
        this.f84217a = sink;
        this.f84218b = new C24742f();
    }

    @Override // p939wk.InterfaceC24743g
    /* JADX INFO: renamed from: P */
    public final InterfaceC24743g mo30720P(String string) {
        C19981l.m26525g(string, "string");
        if (this.f84219c) {
            throw new IllegalStateException("closed");
        }
        this.f84218b.m30787M0(string);
        m30724a();
        return this;
    }

    @Override // p939wk.InterfaceC24743g
    /* JADX INFO: renamed from: W */
    public final InterfaceC24743g mo30721W(byte[] source) throws IOException {
        C19981l.m26525g(source, "source");
        if (this.f84219c) {
            throw new IllegalStateException("closed");
        }
        C24742f c24742f = this.f84218b;
        c24742f.getClass();
        c24742f.m30793c0(source.length, source);
        m30724a();
        return this;
    }

    @Override // p939wk.InterfaceC24743g
    /* JADX INFO: renamed from: X */
    public final InterfaceC24743g mo30722X(C24745i byteString) throws IOException {
        C19981l.m26525g(byteString, "byteString");
        if (this.f84219c) {
            throw new IllegalStateException("closed");
        }
        this.f84218b.m30794e0(byteString);
        m30724a();
        return this;
    }

    @Override // p939wk.InterfaceC24743g
    /* JADX INFO: renamed from: Z */
    public final InterfaceC24743g mo30723Z(long j10) throws IOException {
        if (this.f84219c) {
            throw new IllegalStateException("closed");
        }
        this.f84218b.m30809v0(j10);
        m30724a();
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC24743g m30724a() throws IOException {
        if (this.f84219c) {
            throw new IllegalStateException("closed");
        }
        C24742f c24742f = this.f84218b;
        long jM30791b = c24742f.m30791b();
        if (jM30791b > 0) {
            this.f84217a.mo10959a0(c24742f, jM30791b);
        }
        return this;
    }

    @Override // p939wk.InterfaceC24732G
    /* JADX INFO: renamed from: a0 */
    public final void mo10959a0(C24742f source, long j10) throws IOException {
        C19981l.m26525g(source, "source");
        if (this.f84219c) {
            throw new IllegalStateException("closed");
        }
        this.f84218b.mo10959a0(source, j10);
        m30724a();
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC24743g m30725b(int i10) throws IOException {
        if (this.f84219c) {
            throw new IllegalStateException("closed");
        }
        this.f84218b.m30784D0(i10);
        m30724a();
        return this;
    }

    @Override // p939wk.InterfaceC24732G, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        InterfaceC24732G interfaceC24732G = this.f84217a;
        if (this.f84219c) {
            return;
        }
        C24742f c24742f = this.f84218b;
        long j10 = c24742f.f84259b;
        if (j10 > 0) {
            interfaceC24732G.mo10959a0(c24742f, j10);
        }
        th = null;
        try {
            interfaceC24732G.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f84219c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // p939wk.InterfaceC24732G, java.io.Flushable
    public final void flush() {
        if (this.f84219c) {
            throw new IllegalStateException("closed");
        }
        C24742f c24742f = this.f84218b;
        long j10 = c24742f.f84259b;
        InterfaceC24732G interfaceC24732G = this.f84217a;
        if (j10 > 0) {
            interfaceC24732G.mo10959a0(c24742f, j10);
        }
        interfaceC24732G.flush();
    }

    @Override // p939wk.InterfaceC24743g
    /* JADX INFO: renamed from: g */
    public final C24742f mo30726g() {
        return this.f84218b;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f84219c;
    }

    @Override // p939wk.InterfaceC24743g
    /* JADX INFO: renamed from: k0 */
    public final InterfaceC24743g mo30727k0(int i10) {
        if (this.f84219c) {
            throw new IllegalStateException("closed");
        }
        this.f84218b.m30804o0(i10);
        m30724a();
        return this;
    }

    @Override // p939wk.InterfaceC24732G
    /* JADX INFO: renamed from: q */
    public final C24735J mo28326q() {
        return this.f84217a.mo28326q();
    }

    @Override // p939wk.InterfaceC24743g
    /* JADX INFO: renamed from: t0 */
    public final InterfaceC24743g mo30728t0(int i10, byte[] source) throws IOException {
        C19981l.m26525g(source, "source");
        if (this.f84219c) {
            throw new IllegalStateException("closed");
        }
        this.f84218b.m30793c0(i10, source);
        m30724a();
        return this;
    }

    public final String toString() {
        return "buffer(" + this.f84217a + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer source) throws IOException {
        C19981l.m26525g(source, "source");
        if (this.f84219c) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f84218b.write(source);
        m30724a();
        return iWrite;
    }
}
