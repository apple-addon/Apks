package p216K3;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.nio.ByteBuffer;
import p003A3.AbstractC0058m;
import p003A3.InterfaceC0057l;
import p035Bd.C0354c;
import p047C3.C0519d0;
import p112F3.C1255m;
import p195J3.C2462J;

/* JADX INFO: renamed from: K3.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3171T extends AbstractC0058m {

    /* JADX INFO: renamed from: n */
    public int f10413n;

    /* JADX INFO: renamed from: o */
    public boolean f10414o;

    /* JADX INFO: renamed from: p */
    public int f10415p;

    /* JADX INFO: renamed from: q */
    public long f10416q;

    /* JADX INFO: renamed from: s */
    public byte[] f10418s;

    /* JADX INFO: renamed from: v */
    public byte[] f10421v;

    /* JADX INFO: renamed from: r */
    public int f10417r = 0;

    /* JADX INFO: renamed from: t */
    public int f10419t = 0;

    /* JADX INFO: renamed from: u */
    public int f10420u = 0;

    /* JADX INFO: renamed from: l */
    public final long f10411l = 100000;

    /* JADX INFO: renamed from: i */
    public final float f10408i = 0.2f;

    /* JADX INFO: renamed from: m */
    public final long f10412m = 2000000;

    /* JADX INFO: renamed from: k */
    public final int f10410k = 10;

    /* JADX INFO: renamed from: j */
    public final short f10409j = 1024;

    public C3171T() {
        byte[] bArr = C0519d0.f1718f;
        this.f10418s = bArr;
        this.f10421v = bArr;
    }

    @Override // p003A3.AbstractC0058m
    /* JADX INFO: renamed from: d */
    public final InterfaceC0057l.a mo151d(InterfaceC0057l.a aVar) throws InterfaceC0057l.c {
        if (aVar.f166c == 2) {
            return aVar.f164a == -1 ? InterfaceC0057l.a.f163e : aVar;
        }
        throw new InterfaceC0057l.c(aVar);
    }

    @Override // p003A3.AbstractC0058m
    /* JADX INFO: renamed from: e */
    public final void mo152e() {
        if (isActive()) {
            InterfaceC0057l.a aVar = this.f170b;
            int i10 = aVar.f165b * 2;
            this.f10413n = i10;
            int i11 = ((((int) ((this.f10411l * ((long) aVar.f164a)) / 1000000)) / 2) / i10) * i10 * 2;
            if (this.f10418s.length != i11) {
                this.f10418s = new byte[i11];
                this.f10421v = new byte[i11];
            }
        }
        this.f10415p = 0;
        this.f10416q = 0L;
        this.f10417r = 0;
        this.f10419t = 0;
        this.f10420u = 0;
    }

    @Override // p003A3.AbstractC0058m
    /* JADX INFO: renamed from: f */
    public final void mo153f() {
        if (this.f10420u > 0) {
            m5011j(true);
            this.f10417r = 0;
        }
    }

    @Override // p003A3.AbstractC0058m
    /* JADX INFO: renamed from: g */
    public final void mo154g() {
        this.f10414o = false;
        byte[] bArr = C0519d0.f1718f;
        this.f10418s = bArr;
        this.f10421v = bArr;
    }

    /* JADX INFO: renamed from: i */
    public final int m5010i(int i10) {
        int length = ((((int) ((this.f10412m * ((long) this.f170b.f164a)) / 1000000)) - this.f10417r) * this.f10413n) - (this.f10418s.length / 2);
        C1255m.m2211y(length >= 0);
        int iMin = (int) Math.min((i10 * this.f10408i) + 0.5f, length);
        int i11 = this.f10413n;
        return (iMin / i11) * i11;
    }

    @Override // p003A3.AbstractC0058m, p003A3.InterfaceC0057l
    public final boolean isActive() {
        return super.isActive() && this.f10414o;
    }

    /* JADX INFO: renamed from: j */
    public final void m5011j(boolean z10) {
        int length;
        int iM5010i;
        int i10 = this.f10420u;
        byte[] bArr = this.f10418s;
        if (i10 == bArr.length || z10) {
            if (this.f10417r == 0) {
                if (z10) {
                    m5012k(i10, 3);
                    length = i10;
                } else {
                    C1255m.m2211y(i10 >= bArr.length / 2);
                    length = this.f10418s.length / 2;
                    m5012k(length, 0);
                }
                iM5010i = length;
            } else if (z10) {
                int length2 = i10 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iM5010i2 = m5010i(length2) + (this.f10418s.length / 2);
                m5012k(iM5010i2, 2);
                iM5010i = iM5010i2;
                length = length3;
            } else {
                length = i10 - (bArr.length / 2);
                iM5010i = m5010i(length);
                m5012k(iM5010i, 1);
            }
            if (!(length % this.f10413n == 0)) {
                throw new IllegalStateException(C0354c.m567k("bytesConsumed is not aligned to frame size: %s", Integer.valueOf(length)));
            }
            C1255m.m2211y(i10 >= iM5010i);
            this.f10420u -= length;
            int i11 = this.f10419t + length;
            this.f10419t = i11;
            this.f10419t = i11 % this.f10418s.length;
            int i12 = this.f10417r;
            int i13 = this.f10413n;
            this.f10417r = (iM5010i / i13) + i12;
            this.f10416q += (long) ((length - iM5010i) / i13);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m5012k(int i10, int i11) {
        if (i10 == 0) {
            return;
        }
        C1255m.m2200n(this.f10420u >= i10);
        if (i11 == 2) {
            int i12 = this.f10419t;
            int i13 = this.f10420u;
            int i14 = i12 + i13;
            byte[] bArr = this.f10418s;
            if (i14 <= bArr.length) {
                System.arraycopy(bArr, i14 - i10, this.f10421v, 0, i10);
            } else {
                int length = i13 - (bArr.length - i12);
                if (length >= i10) {
                    System.arraycopy(bArr, length - i10, this.f10421v, 0, i10);
                } else {
                    int i15 = i10 - length;
                    System.arraycopy(bArr, bArr.length - i15, this.f10421v, 0, i15);
                    System.arraycopy(this.f10418s, 0, this.f10421v, i15, length);
                }
            }
        } else {
            int i16 = this.f10419t;
            int i17 = i16 + i10;
            byte[] bArr2 = this.f10418s;
            if (i17 <= bArr2.length) {
                System.arraycopy(bArr2, i16, this.f10421v, 0, i10);
            } else {
                int length2 = bArr2.length - i16;
                System.arraycopy(bArr2, i16, this.f10421v, 0, length2);
                System.arraycopy(this.f10418s, 0, this.f10421v, length2, i10 - length2);
            }
        }
        C1255m.m2197k(i10, "sizeToOutput is not aligned to frame size: %s", i10 % this.f10413n == 0);
        C1255m.m2211y(this.f10419t < this.f10418s.length);
        byte[] bArr3 = this.f10421v;
        C1255m.m2197k(i10, "byteOutput size is not aligned to frame size %s", i10 % this.f10413n == 0);
        if (i11 != 3) {
            for (int i18 = 0; i18 < i10; i18 += 2) {
                int i19 = i18 + 1;
                int i20 = (bArr3[i19] << 8) | (bArr3[i18] & 255);
                int i21 = this.f10410k;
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
        m155h(i10).put(bArr3, 0, i10).flip();
    }

    @Override // p003A3.InterfaceC0057l
    public final void queueInput(ByteBuffer byteBuffer) {
        int iLimit;
        int iPosition;
        while (byteBuffer.hasRemaining() && !this.f175g.hasRemaining()) {
            int i10 = this.f10415p;
            short s10 = this.f10409j;
            if (i10 == 0) {
                int iLimit2 = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit2, byteBuffer.position() + this.f10418s.length));
                int iLimit3 = byteBuffer.limit() - 1;
                while (true) {
                    if (iLimit3 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(iLimit3) << 8) | (byteBuffer.get(iLimit3 - 1) & 255)) > s10) {
                        int i11 = this.f10413n;
                        iPosition = C2462J.m3877b(iLimit3, i11, i11, i11);
                        break;
                    }
                    iLimit3 -= 2;
                }
                if (iPosition == byteBuffer.position()) {
                    this.f10415p = 1;
                } else {
                    byteBuffer.limit(Math.min(iPosition, byteBuffer.capacity()));
                    m155h(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(iLimit2);
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException();
                }
                C1255m.m2211y(this.f10419t < this.f10418s.length);
                int iLimit4 = byteBuffer.limit();
                int iPosition2 = byteBuffer.position() + 1;
                while (true) {
                    if (iPosition2 >= byteBuffer.limit()) {
                        iLimit = byteBuffer.limit();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(iPosition2) << 8) | (byteBuffer.get(iPosition2 - 1) & 255)) > s10) {
                        int i12 = this.f10413n;
                        iLimit = (iPosition2 / i12) * i12;
                        break;
                    }
                    iPosition2 += 2;
                }
                int iPosition3 = iLimit - byteBuffer.position();
                int length = this.f10419t;
                int i13 = this.f10420u;
                int length2 = length + i13;
                byte[] bArr = this.f10418s;
                if (length2 < bArr.length) {
                    length = bArr.length;
                } else {
                    length2 = i13 - (bArr.length - length);
                }
                int i14 = length - length2;
                boolean z10 = iLimit < iLimit4;
                int iMin = Math.min(iPosition3, i14);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBuffer.get(this.f10418s, length2, iMin);
                int i15 = this.f10420u + iMin;
                this.f10420u = i15;
                C1255m.m2211y(i15 <= this.f10418s.length);
                boolean z11 = z10 && iPosition3 < i14;
                m5011j(z11);
                if (z11) {
                    this.f10415p = 0;
                    this.f10417r = 0;
                }
                byteBuffer.limit(iLimit4);
            }
        }
    }
}
