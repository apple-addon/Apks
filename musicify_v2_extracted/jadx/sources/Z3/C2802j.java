package Z3;

import C3.d0;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: renamed from: Z3.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2802j implements InterfaceC2807o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F3.f f28090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f28091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f28092d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28095g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f28093e = new byte[com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28089a = new byte[4096];

    static {
        p509z3.x.a("media3.extractor");
    }

    public C2802j(F3.f fVar, long j10, long j11) {
        this.f28090b = fVar;
        this.f28092d = j10;
        this.f28091c = j11;
    }

    @Override // Z3.InterfaceC2807o
    public final void advancePeekPosition(int i10) throws IOException {
        c(i10, false);
    }

    public final boolean c(int i10, boolean z10) throws IOException {
        d(i10);
        int iF = this.f28095g - this.f28094f;
        while (iF < i10) {
            C2802j c2802j = this;
            int i11 = i10;
            boolean z11 = z10;
            iF = c2802j.f(this.f28093e, this.f28094f, i11, iF, z11);
            if (iF == -1) {
                return false;
            }
            c2802j.f28095g = c2802j.f28094f + iF;
            this = c2802j;
            i10 = i11;
            z10 = z11;
        }
        this.f28094f += i10;
        return true;
    }

    public final void d(int i10) {
        int i11 = this.f28094f + i10;
        byte[] bArr = this.f28093e;
        if (i11 > bArr.length) {
            this.f28093e = Arrays.copyOf(this.f28093e, d0.j(bArr.length * 2, com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE + i11, i11 + 524288));
        }
    }

    public final int e(byte[] bArr, int i10, int i11) throws IOException {
        C2802j c2802j;
        int iMin;
        d(i11);
        int i12 = this.f28095g;
        int i13 = this.f28094f;
        int i14 = i12 - i13;
        if (i14 == 0) {
            c2802j = this;
            iMin = c2802j.f(this.f28093e, i13, i11, 0, true);
            if (iMin == -1) {
                return -1;
            }
            c2802j.f28095g += iMin;
        } else {
            c2802j = this;
            iMin = Math.min(i11, i14);
        }
        System.arraycopy(c2802j.f28093e, c2802j.f28094f, bArr, i10, iMin);
        c2802j.f28094f += iMin;
        return iMin;
    }

    public final int f(byte[] bArr, int i10, int i11, int i12, boolean z10) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i13 = this.f28090b.read(bArr, i10 + i12, i11 - i12);
        if (i13 != -1) {
            return i12 + i13;
        }
        if (i12 == 0 && z10) {
            return -1;
        }
        throw new EOFException();
    }

    public final int g(int i10) throws IOException {
        C2802j c2802j;
        int iMin = Math.min(this.f28095g, i10);
        i(iMin);
        if (iMin == 0) {
            byte[] bArr = this.f28089a;
            c2802j = this;
            iMin = c2802j.f(bArr, 0, Math.min(i10, bArr.length), 0, true);
        } else {
            c2802j = this;
        }
        if (iMin != -1) {
            c2802j.f28092d += (long) iMin;
        }
        return iMin;
    }

    @Override // Z3.InterfaceC2807o
    public final long getLength() {
        return this.f28091c;
    }

    @Override // Z3.InterfaceC2807o
    public final long getPeekPosition() {
        return this.f28092d + ((long) this.f28094f);
    }

    @Override // Z3.InterfaceC2807o
    public final long getPosition() {
        return this.f28092d;
    }

    public final boolean h(int i10, boolean z10) throws IOException {
        int iMin = Math.min(this.f28095g, i10);
        i(iMin);
        int iF = iMin;
        while (iF < i10 && iF != -1) {
            byte[] bArr = this.f28089a;
            iF = f(bArr, -iF, Math.min(i10, bArr.length + iF), iF, z10);
        }
        if (iF != -1) {
            this.f28092d += (long) iF;
        }
        return iF != -1;
    }

    public final void i(int i10) {
        int i11 = this.f28095g - i10;
        this.f28095g = i11;
        this.f28094f = 0;
        byte[] bArr = this.f28093e;
        byte[] bArr2 = i11 < bArr.length - 524288 ? new byte[com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE + i11] : bArr;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this.f28093e = bArr2;
    }

    @Override // Z3.InterfaceC2807o
    public final boolean peekFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        if (!c(i11, z10)) {
            return false;
        }
        System.arraycopy(this.f28093e, this.f28094f - i11, bArr, i10, i11);
        return true;
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        C2802j c2802j;
        int i12 = this.f28095g;
        int iF = 0;
        if (i12 != 0) {
            int iMin = Math.min(i12, i11);
            System.arraycopy(this.f28093e, 0, bArr, i10, iMin);
            i(iMin);
            iF = iMin;
        }
        if (iF == 0) {
            c2802j = this;
            iF = c2802j.f(bArr, i10, i11, 0, true);
        } else {
            c2802j = this;
        }
        if (iF != -1) {
            c2802j.f28092d += (long) iF;
        }
        return iF;
    }

    @Override // Z3.InterfaceC2807o
    public final void readFully(byte[] bArr, int i10, int i11) throws IOException {
        readFully(bArr, i10, i11, false);
    }

    @Override // Z3.InterfaceC2807o
    public final void resetPeekPosition() {
        this.f28094f = 0;
    }

    @Override // Z3.InterfaceC2807o
    public final void skipFully(int i10) throws IOException {
        h(i10, false);
    }

    @Override // Z3.InterfaceC2807o
    public final boolean readFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        int iMin;
        int i12 = this.f28095g;
        if (i12 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i12, i11);
            System.arraycopy(this.f28093e, 0, bArr, i10, iMin);
            i(iMin);
        }
        int iF = iMin;
        while (iF < i11 && iF != -1) {
            iF = f(bArr, i10, i11, iF, z10);
        }
        if (iF != -1) {
            this.f28092d += (long) iF;
        }
        return iF != -1;
    }

    @Override // Z3.InterfaceC2807o
    public final void peekFully(byte[] bArr, int i10, int i11) throws IOException {
        peekFully(bArr, i10, i11, false);
    }
}
