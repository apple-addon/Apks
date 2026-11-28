package K3;

import C3.d0;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T extends A3.m {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10295n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f10296o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10297p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f10298q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte[] f10300s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public byte[] f10303v;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f10299r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f10301t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f10302u = 0;
    public final long l = 100000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f10291i = 0.2f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f10294m = 2000000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f10293k = 10;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final short f10292j = 1024;

    public T() {
        byte[] bArr = d0.f1725f;
        this.f10300s = bArr;
        this.f10303v = bArr;
    }

    @Override // A3.m
    public final A3.l.a d(A3.l.a aVar) throws A3.l.c {
        if (aVar.f205c == 2) {
            return aVar.f203a == -1 ? A3.l.a.f202e : aVar;
        }
        throw new A3.l.c(aVar);
    }

    @Override // A3.m
    public final void e() {
        if (isActive()) {
            A3.l.a aVar = this.f209b;
            int i10 = aVar.f204b * 2;
            this.f10295n = i10;
            int i11 = ((((int) ((this.l * ((long) aVar.f203a)) / 1000000)) / 2) / i10) * i10 * 2;
            if (this.f10300s.length != i11) {
                this.f10300s = new byte[i11];
                this.f10303v = new byte[i11];
            }
        }
        this.f10297p = 0;
        this.f10298q = 0L;
        this.f10299r = 0;
        this.f10301t = 0;
        this.f10302u = 0;
    }

    @Override // A3.m
    public final void f() {
        if (this.f10302u > 0) {
            j(true);
            this.f10299r = 0;
        }
    }

    @Override // A3.m
    public final void g() {
        this.f10296o = false;
        byte[] bArr = d0.f1725f;
        this.f10300s = bArr;
        this.f10303v = bArr;
    }

    public final int i(int i10) {
        int length = ((((int) ((this.f10294m * ((long) this.f209b.f203a)) / 1000000)) - this.f10299r) * this.f10295n) - (this.f10300s.length / 2);
        F3.m.y(length >= 0);
        int iMin = (int) Math.min((i10 * this.f10291i) + 0.5f, length);
        int i11 = this.f10295n;
        return (iMin / i11) * i11;
    }

    @Override // A3.m, A3.l
    public final boolean isActive() {
        return super.isActive() && this.f10296o;
    }

    public final void j(boolean z10) {
        int length;
        int i10;
        int i11 = this.f10302u;
        byte[] bArr = this.f10300s;
        if (i11 == bArr.length || z10) {
            if (this.f10299r == 0) {
                if (z10) {
                    k(i11, 3);
                    length = i11;
                } else {
                    F3.m.y(i11 >= bArr.length / 2);
                    length = this.f10300s.length / 2;
                    k(length, 0);
                }
                i10 = length;
            } else if (z10) {
                int length2 = i11 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int i12 = i(length2) + (this.f10300s.length / 2);
                k(i12, 2);
                i10 = i12;
                length = length3;
            } else {
                length = i11 - (bArr.length / 2);
                i10 = i(length);
                k(i10, 1);
            }
            if (!(length % this.f10295n == 0)) {
                throw new IllegalStateException(Bd.c.k("bytesConsumed is not aligned to frame size: %s", Integer.valueOf(length)));
            }
            F3.m.y(i11 >= i10);
            this.f10302u -= length;
            int i13 = this.f10301t + length;
            this.f10301t = i13;
            this.f10301t = i13 % this.f10300s.length;
            int i14 = this.f10299r;
            int i15 = this.f10295n;
            this.f10299r = (i10 / i15) + i14;
            this.f10298q += (long) ((length - i10) / i15);
        }
    }

    public final void k(int i10, int i11) {
        if (i10 == 0) {
            return;
        }
        F3.m.n(this.f10302u >= i10);
        if (i11 == 2) {
            int i12 = this.f10301t;
            int i13 = this.f10302u;
            int i14 = i12 + i13;
            byte[] bArr = this.f10300s;
            if (i14 <= bArr.length) {
                System.arraycopy(bArr, i14 - i10, this.f10303v, 0, i10);
            } else {
                int length = i13 - (bArr.length - i12);
                if (length >= i10) {
                    System.arraycopy(bArr, length - i10, this.f10303v, 0, i10);
                } else {
                    int i15 = i10 - length;
                    System.arraycopy(bArr, bArr.length - i15, this.f10303v, 0, i15);
                    System.arraycopy(this.f10300s, 0, this.f10303v, i15, length);
                }
            }
        } else {
            int i16 = this.f10301t;
            int i17 = i16 + i10;
            byte[] bArr2 = this.f10300s;
            if (i17 <= bArr2.length) {
                System.arraycopy(bArr2, i16, this.f10303v, 0, i10);
            } else {
                int length2 = bArr2.length - i16;
                System.arraycopy(bArr2, i16, this.f10303v, 0, length2);
                System.arraycopy(this.f10300s, 0, this.f10303v, length2, i10 - length2);
            }
        }
        F3.m.k(i10, "sizeToOutput is not aligned to frame size: %s", i10 % this.f10295n == 0);
        F3.m.y(this.f10301t < this.f10300s.length);
        byte[] bArr3 = this.f10303v;
        F3.m.k(i10, "byteOutput size is not aligned to frame size %s", i10 % this.f10295n == 0);
        if (i11 != 3) {
            for (int i18 = 0; i18 < i10; i18 += 2) {
                int i19 = i18 + 1;
                int i20 = (bArr3[i19] << 8) | (bArr3[i18] & 255);
                int i21 = this.f10293k;
                if (i11 == 0) {
                    i21 = ((((i18 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE) / (i10 - 1)) * (i21 - 100)) / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE) + 100;
                } else if (i11 == 2) {
                    i21 += (((i18 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE) * (100 - i21)) / (i10 - 1)) / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                }
                int i22 = (i20 * i21) / 100;
                if (i22 >= 32767) {
                    bArr3[i18] = -1;
                    bArr3[i19] = 127;
                } else if (i22 <= -32768) {
                    bArr3[i18] = 0;
                    bArr3[i19] = -128;
                } else {
                    bArr3[i18] = (byte) (i22 & 255);
                    bArr3[i19] = (byte) (i22 >> 8);
                }
            }
        }
        h(i10).put(bArr3, 0, i10).flip();
    }

    @Override // A3.l
    public final void queueInput(ByteBuffer byteBuffer) {
        int iLimit;
        int iPosition;
        while (byteBuffer.hasRemaining() && !this.f214g.hasRemaining()) {
            int i10 = this.f10297p;
            short s10 = this.f10292j;
            if (i10 == 0) {
                int iLimit2 = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit2, byteBuffer.position() + this.f10300s.length));
                int iLimit3 = byteBuffer.limit() - 1;
                while (true) {
                    if (iLimit3 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(iLimit3) << 8) | (byteBuffer.get(iLimit3 - 1) & 255)) > s10) {
                        int i11 = this.f10295n;
                        iPosition = J3.J.b(iLimit3, i11, i11, i11);
                        break;
                    }
                    iLimit3 -= 2;
                }
                if (iPosition == byteBuffer.position()) {
                    this.f10297p = 1;
                } else {
                    byteBuffer.limit(Math.min(iPosition, byteBuffer.capacity()));
                    h(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(iLimit2);
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException();
                }
                F3.m.y(this.f10301t < this.f10300s.length);
                int iLimit4 = byteBuffer.limit();
                int iPosition2 = byteBuffer.position() + 1;
                while (true) {
                    if (iPosition2 >= byteBuffer.limit()) {
                        iLimit = byteBuffer.limit();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(iPosition2) << 8) | (byteBuffer.get(iPosition2 - 1) & 255)) > s10) {
                        int i12 = this.f10295n;
                        iLimit = (iPosition2 / i12) * i12;
                        break;
                    }
                    iPosition2 += 2;
                }
                int iPosition3 = iLimit - byteBuffer.position();
                int length = this.f10301t;
                int i13 = this.f10302u;
                int length2 = length + i13;
                byte[] bArr = this.f10300s;
                if (length2 < bArr.length) {
                    length = bArr.length;
                } else {
                    length2 = i13 - (bArr.length - length);
                }
                int i14 = length - length2;
                boolean z10 = iLimit < iLimit4;
                int iMin = Math.min(iPosition3, i14);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBuffer.get(this.f10300s, length2, iMin);
                int i15 = this.f10302u + iMin;
                this.f10302u = i15;
                F3.m.y(i15 <= this.f10300s.length);
                boolean z11 = z10 && iPosition3 < i14;
                j(z11);
                if (z11) {
                    this.f10297p = 0;
                    this.f10299r = 0;
                }
                byteBuffer.limit(iLimit4);
            }
        }
    }
}
