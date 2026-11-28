package Bd;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s extends com.fasterxml.jackson.core.f {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p185id.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1283a;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f1283a) {
                return;
            }
            this.f1283a = true;
        }
    }

    static {
        com.fasterxml.jackson.core.f.b.a();
    }

    @Override // com.fasterxml.jackson.core.f
    public final void C(short s10) throws IOException {
        com.fasterxml.jackson.core.k kVar = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void G(char c10) throws IOException {
        throw new UnsupportedOperationException("Called operation not supported for TokenBuffer");
    }

    @Override // com.fasterxml.jackson.core.f
    public final void L(String str) throws IOException {
        throw new UnsupportedOperationException("Called operation not supported for TokenBuffer");
    }

    @Override // com.fasterxml.jackson.core.f
    public final void S(p205jd.e eVar) throws IOException {
        throw new UnsupportedOperationException("Called operation not supported for TokenBuffer");
    }

    @Override // com.fasterxml.jackson.core.f
    public final p226kd.c c() {
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void c0(char[] cArr, int i10) throws IOException {
        throw new UnsupportedOperationException("Called operation not supported for TokenBuffer");
    }

    @Override // com.fasterxml.jackson.core.f
    public final void d0(String str) throws IOException {
        com.fasterxml.jackson.core.k kVar = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void e0() throws IOException {
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void f0() throws IOException {
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final int i(com.fasterxml.jackson.core.a aVar, f fVar, int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.fasterxml.jackson.core.f
    public final void j(com.fasterxml.jackson.core.a aVar, byte[] bArr, int i10, int i11) throws IOException {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        if (bArr2.getClass() == byte[].class || (bArr2 instanceof o)) {
            com.fasterxml.jackson.core.k kVar = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
            throw null;
        }
        com.fasterxml.jackson.core.k kVar2 = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void k(boolean z10) throws IOException {
        com.fasterxml.jackson.core.k kVar = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void l() throws IOException {
        com.fasterxml.jackson.core.k kVar = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void l0(Object obj) throws IOException {
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void m() throws IOException {
        com.fasterxml.jackson.core.k kVar = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void n(String str) throws IOException {
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void o(p205jd.e eVar) throws IOException {
        eVar.getClass();
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void o0(String str) throws IOException {
        if (str == null) {
            com.fasterxml.jackson.core.k kVar = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
            throw null;
        }
        com.fasterxml.jackson.core.k kVar2 = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void p() throws IOException {
        com.fasterxml.jackson.core.k kVar = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void r(double d10) throws IOException {
        com.fasterxml.jackson.core.k kVar = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void t(float f10) throws IOException {
        com.fasterxml.jackson.core.k kVar = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
        throw null;
    }

    public final String toString() {
        return "[TokenBuffer: ]";
    }

    @Override // com.fasterxml.jackson.core.f
    public final void u(int i10) throws IOException {
        com.fasterxml.jackson.core.k kVar = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void v(long j10) throws IOException {
        com.fasterxml.jackson.core.k kVar = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void v0(p205jd.e eVar) throws IOException {
        if (eVar == null) {
            com.fasterxml.jackson.core.k kVar = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
            throw null;
        }
        com.fasterxml.jackson.core.k kVar2 = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void w(String str) throws IOException {
        com.fasterxml.jackson.core.k kVar = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void x(BigDecimal bigDecimal) throws IOException {
        if (bigDecimal == null) {
            com.fasterxml.jackson.core.k kVar = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
            throw null;
        }
        com.fasterxml.jackson.core.k kVar2 = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void z(BigInteger bigInteger) throws IOException {
        if (bigInteger == null) {
            com.fasterxml.jackson.core.k kVar = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
            throw null;
        }
        com.fasterxml.jackson.core.k kVar2 = com.fasterxml.jackson.core.k.NOT_AVAILABLE;
        throw null;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void z0(char[] cArr, int i10, int i11) throws IOException {
        o0(new String(cArr, i10, i11));
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
    }
}
