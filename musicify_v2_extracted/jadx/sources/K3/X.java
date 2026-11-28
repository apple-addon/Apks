package K3;

import C3.d0;
import java.nio.ByteBuffer;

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
    public final long b(long j10) {
        return Math.max(0L, j10 - d0.T(this.f209b.f203a, this.f10307j + this.f10306i));
    }

    @Override // A3.m
    public final A3.l.a d(A3.l.a aVar) throws A3.l.c {
        if (!d0.I(aVar.f205c)) {
            throw new A3.l.c(aVar);
        }
        this.f10308k = true;
        return (this.f10306i == 0 && this.f10307j == 0) ? A3.l.a.f202e : aVar;
    }

    @Override // A3.m
    public final void e() {
        if (this.f10308k) {
            this.f10308k = false;
            int i10 = this.f10307j;
            int i11 = this.f209b.f206d;
            this.f10309m = new byte[i10 * i11];
            this.l = this.f10306i * i11;
        }
        this.f10310n = 0;
    }

    @Override // A3.m
    public final void f() {
        if (this.f10308k) {
            int i10 = this.f10310n;
            if (i10 > 0) {
                this.f10311o += (long) (i10 / this.f209b.f206d);
            }
            this.f10310n = 0;
        }
    }

    @Override // A3.m
    public final void g() {
        this.f10309m = d0.f1725f;
    }

    @Override // A3.m, A3.l
    public final ByteBuffer getOutput() {
        int i10;
        if (super.isEnded() && (i10 = this.f10310n) > 0) {
            h(i10).put(this.f10309m, 0, this.f10310n).flip();
            this.f10310n = 0;
        }
        return super.getOutput();
    }

    @Override // A3.m, A3.l
    public final boolean isEnded() {
        return super.isEnded() && this.f10310n == 0;
    }

    @Override // A3.l
    public final void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        if (i10 == 0) {
            return;
        }
        int iMin = Math.min(i10, this.l);
        this.f10311o += (long) (iMin / this.f209b.f206d);
        this.l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.l > 0) {
            return;
        }
        int i11 = i10 - iMin;
        int length = (this.f10310n + i11) - this.f10309m.length;
        ByteBuffer byteBufferH = h(length);
        int iJ = d0.j(length, 0, this.f10310n);
        byteBufferH.put(this.f10309m, 0, iJ);
        int iJ2 = d0.j(length - iJ, 0, i11);
        byteBuffer.limit(byteBuffer.position() + iJ2);
        byteBufferH.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i12 = i11 - iJ2;
        int i13 = this.f10310n - iJ;
        this.f10310n = i13;
        byte[] bArr = this.f10309m;
        System.arraycopy(bArr, iJ, bArr, 0, i13);
        byteBuffer.get(this.f10309m, this.f10310n, i12);
        this.f10310n += i12;
        byteBufferH.flip();
    }
}
