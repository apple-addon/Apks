package R3;

import C3.d0;
import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V3.b f16591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.K f16593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f16594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f16595e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f16596f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f16597g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f16598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f16599b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public V3.a f16600c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public a f16601d;

        public a(long j10, int i10) {
            F3.m.y(this.f16600c == null);
            this.f16598a = j10;
            this.f16599b = j10 + ((long) i10);
        }
    }

    public H(V3.b bVar) {
        this.f16591a = bVar;
        int individualAllocationLength = bVar.getIndividualAllocationLength();
        this.f16592b = individualAllocationLength;
        this.f16593c = new C3.K(32);
        a aVar = new a(0L, individualAllocationLength);
        this.f16594d = aVar;
        this.f16595e = aVar;
        this.f16596f = aVar;
    }

    public static a c(a aVar, long j10, ByteBuffer byteBuffer, int i10) {
        while (j10 >= aVar.f16599b) {
            aVar = aVar.f16601d;
        }
        while (i10 > 0) {
            int iMin = Math.min(i10, (int) (aVar.f16599b - j10));
            V3.a aVar2 = aVar.f16600c;
            byteBuffer.put(aVar2.f23370a, ((int) (j10 - aVar.f16598a)) + aVar2.f23371b, iMin);
            i10 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVar.f16599b) {
                aVar = aVar.f16601d;
            }
        }
        return aVar;
    }

    public static a d(a aVar, long j10, byte[] bArr, int i10) {
        while (j10 >= aVar.f16599b) {
            aVar = aVar.f16601d;
        }
        int i11 = i10;
        while (i11 > 0) {
            int iMin = Math.min(i11, (int) (aVar.f16599b - j10));
            V3.a aVar2 = aVar.f16600c;
            System.arraycopy(aVar2.f23370a, ((int) (j10 - aVar.f16598a)) + aVar2.f23371b, bArr, i10 - i11, iMin);
            i11 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVar.f16599b) {
                aVar = aVar.f16601d;
            }
        }
        return aVar;
    }

    public static a e(a aVar, H3.f fVar, I.a aVar2, C3.K k10) {
        int iH;
        if (fVar.e(com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED)) {
            long j10 = aVar2.f16636b;
            k10.K(1);
            a aVarD = d(aVar, j10, k10.f1638a, 1);
            long j11 = j10 + 1;
            byte b10 = k10.f1638a[0];
            boolean z10 = (b10 & 128) != 0;
            int i10 = b10 & 127;
            H3.c cVar = fVar.f6067c;
            byte[] bArr = cVar.f6054a;
            if (bArr == null) {
                cVar.f6054a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            aVar = d(aVarD, j11, cVar.f6054a, i10);
            long j12 = j11 + ((long) i10);
            if (z10) {
                k10.K(2);
                aVar = d(aVar, j12, k10.f1638a, 2);
                j12 += 2;
                iH = k10.H();
            } else {
                iH = 1;
            }
            int[] iArr = cVar.f6057d;
            if (iArr == null || iArr.length < iH) {
                iArr = new int[iH];
            }
            int[] iArr2 = cVar.f6058e;
            if (iArr2 == null || iArr2.length < iH) {
                iArr2 = new int[iH];
            }
            if (z10) {
                int i11 = iH * 6;
                k10.K(i11);
                aVar = d(aVar, j12, k10.f1638a, i11);
                j12 += (long) i11;
                k10.N(0);
                for (int i12 = 0; i12 < iH; i12++) {
                    iArr[i12] = k10.H();
                    iArr2[i12] = k10.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = aVar2.f16635a - ((int) (j12 - aVar2.f16636b));
            }
            Z3.M.a aVar3 = aVar2.f16637c;
            int i13 = d0.f1720a;
            byte[] bArr2 = aVar3.f27996b;
            byte[] bArr3 = cVar.f6054a;
            cVar.f6059f = iH;
            cVar.f6057d = iArr;
            cVar.f6058e = iArr2;
            cVar.f6055b = bArr2;
            cVar.f6054a = bArr3;
            int i14 = aVar3.f27995a;
            cVar.f6056c = i14;
            int i15 = aVar3.f27997c;
            cVar.f6060g = i15;
            int i16 = aVar3.f27998d;
            cVar.f6061h = i16;
            MediaCodec.CryptoInfo cryptoInfo = cVar.f6062i;
            cryptoInfo.numSubSamples = iH;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i14;
            H3.c.a aVar4 = cVar.f6063j;
            aVar4.getClass();
            MediaCodec.CryptoInfo.Pattern pattern = aVar4.f6065b;
            pattern.set(i15, i16);
            aVar4.f6064a.setPattern(pattern);
            long j13 = aVar2.f16636b;
            int i17 = (int) (j12 - j13);
            aVar2.f16636b = j13 + ((long) i17);
            aVar2.f16635a -= i17;
        }
        if (!fVar.e(268435456)) {
            fVar.o(aVar2.f16635a);
            return c(aVar, aVar2.f16636b, fVar.f6068d, aVar2.f16635a);
        }
        k10.K(4);
        a aVarD2 = d(aVar, aVar2.f16636b, k10.f1638a, 4);
        int iE = k10.E();
        aVar2.f16636b += 4;
        aVar2.f16635a -= 4;
        fVar.o(iE);
        a aVarC = c(aVarD2, aVar2.f16636b, fVar.f6068d, iE);
        aVar2.f16636b += (long) iE;
        int i18 = aVar2.f16635a - iE;
        aVar2.f16635a = i18;
        ByteBuffer byteBuffer = fVar.f6071g;
        if (byteBuffer == null || byteBuffer.capacity() < i18) {
            fVar.f6071g = ByteBuffer.allocate(i18);
        } else {
            fVar.f6071g.clear();
        }
        return c(aVarC, aVar2.f16636b, fVar.f6071g, aVar2.f16635a);
    }

    public final void a(long j10) {
        a aVar;
        if (j10 == -1) {
            return;
        }
        while (true) {
            aVar = this.f16594d;
            if (j10 < aVar.f16599b) {
                break;
            }
            this.f16591a.a(aVar.f16600c);
            a aVar2 = this.f16594d;
            aVar2.f16600c = null;
            a aVar3 = aVar2.f16601d;
            aVar2.f16601d = null;
            this.f16594d = aVar3;
        }
        if (this.f16595e.f16598a < aVar.f16598a) {
            this.f16595e = aVar;
        }
    }

    public final int b(int i10) {
        a aVar = this.f16596f;
        if (aVar.f16600c == null) {
            V3.a aVarAllocate = this.f16591a.allocate();
            a aVar2 = new a(this.f16596f.f16599b, this.f16592b);
            aVar.f16600c = aVarAllocate;
            aVar.f16601d = aVar2;
        }
        return Math.min(i10, (int) (this.f16596f.f16599b - this.f16597g));
    }
}
