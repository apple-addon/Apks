package p360R3;

import android.media.MediaCodec;
import com.google.android.exoplayer2.C16311C;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p047C3.C0497K;
import p047C3.C0519d0;
import p112F3.C1255m;
import p154H3.C1887c;
import p154H3.C1890f;
import p441V3.C7027a;
import p441V3.InterfaceC7028b;
import p521Z3.InterfaceC8183M;

/* JADX INFO: renamed from: R3.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4964H {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7028b f16796a;

    /* JADX INFO: renamed from: b */
    public final int f16797b;

    /* JADX INFO: renamed from: c */
    public final C0497K f16798c;

    /* JADX INFO: renamed from: d */
    public a f16799d;

    /* JADX INFO: renamed from: e */
    public a f16800e;

    /* JADX INFO: renamed from: f */
    public a f16801f;

    /* JADX INFO: renamed from: g */
    public long f16802g;

    /* JADX INFO: renamed from: R3.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public long f16803a;

        /* JADX INFO: renamed from: b */
        public long f16804b;

        /* JADX INFO: renamed from: c */
        public C7027a f16805c;

        /* JADX INFO: renamed from: d */
        public a f16806d;

        public a(long j10, int i10) {
            C1255m.m2211y(this.f16805c == null);
            this.f16803a = j10;
            this.f16804b = j10 + ((long) i10);
        }
    }

    public C4964H(InterfaceC7028b interfaceC7028b) {
        this.f16796a = interfaceC7028b;
        int individualAllocationLength = interfaceC7028b.getIndividualAllocationLength();
        this.f16797b = individualAllocationLength;
        this.f16798c = new C0497K(32);
        a aVar = new a(0L, individualAllocationLength);
        this.f16799d = aVar;
        this.f16800e = aVar;
        this.f16801f = aVar;
    }

    /* JADX INFO: renamed from: c */
    public static a m7225c(a aVar, long j10, ByteBuffer byteBuffer, int i10) {
        while (j10 >= aVar.f16804b) {
            aVar = aVar.f16806d;
        }
        while (i10 > 0) {
            int iMin = Math.min(i10, (int) (aVar.f16804b - j10));
            C7027a c7027a = aVar.f16805c;
            byteBuffer.put(c7027a.f23673a, ((int) (j10 - aVar.f16803a)) + c7027a.f23674b, iMin);
            i10 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVar.f16804b) {
                aVar = aVar.f16806d;
            }
        }
        return aVar;
    }

    /* JADX INFO: renamed from: d */
    public static a m7226d(a aVar, long j10, byte[] bArr, int i10) {
        while (j10 >= aVar.f16804b) {
            aVar = aVar.f16806d;
        }
        int i11 = i10;
        while (i11 > 0) {
            int iMin = Math.min(i11, (int) (aVar.f16804b - j10));
            C7027a c7027a = aVar.f16805c;
            System.arraycopy(c7027a.f23673a, ((int) (j10 - aVar.f16803a)) + c7027a.f23674b, bArr, i10 - i11, iMin);
            i11 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVar.f16804b) {
                aVar = aVar.f16806d;
            }
        }
        return aVar;
    }

    /* JADX INFO: renamed from: e */
    public static a m7227e(a aVar, C1890f c1890f, C4965I.a aVar2, C0497K c0497k) {
        int iM877H;
        if (c1890f.m3177e(C16311C.BUFFER_FLAG_ENCRYPTED)) {
            long j10 = aVar2.f16843b;
            c0497k.m880K(1);
            a aVarM7226d = m7226d(aVar, j10, c0497k.f1631a, 1);
            long j11 = j10 + 1;
            byte b10 = c0497k.f1631a[0];
            boolean z10 = (b10 & 128) != 0;
            int i10 = b10 & 127;
            C1887c c1887c = c1890f.f6117c;
            byte[] bArr = c1887c.f6104a;
            if (bArr == null) {
                c1887c.f6104a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            aVar = m7226d(aVarM7226d, j11, c1887c.f6104a, i10);
            long j12 = j11 + ((long) i10);
            if (z10) {
                c0497k.m880K(2);
                aVar = m7226d(aVar, j12, c0497k.f1631a, 2);
                j12 += 2;
                iM877H = c0497k.m877H();
            } else {
                iM877H = 1;
            }
            int[] iArr = c1887c.f6107d;
            if (iArr == null || iArr.length < iM877H) {
                iArr = new int[iM877H];
            }
            int[] iArr2 = c1887c.f6108e;
            if (iArr2 == null || iArr2.length < iM877H) {
                iArr2 = new int[iM877H];
            }
            if (z10) {
                int i11 = iM877H * 6;
                c0497k.m880K(i11);
                aVar = m7226d(aVar, j12, c0497k.f1631a, i11);
                j12 += (long) i11;
                c0497k.m883N(0);
                for (int i12 = 0; i12 < iM877H; i12++) {
                    iArr[i12] = c0497k.m877H();
                    iArr2[i12] = c0497k.m874E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = aVar2.f16842a - ((int) (j12 - aVar2.f16843b));
            }
            InterfaceC8183M.a aVar3 = aVar2.f16844c;
            int i13 = C0519d0.f1713a;
            byte[] bArr2 = aVar3.f28392b;
            byte[] bArr3 = c1887c.f6104a;
            c1887c.f6109f = iM877H;
            c1887c.f6107d = iArr;
            c1887c.f6108e = iArr2;
            c1887c.f6105b = bArr2;
            c1887c.f6104a = bArr3;
            int i14 = aVar3.f28391a;
            c1887c.f6106c = i14;
            int i15 = aVar3.f28393c;
            c1887c.f6110g = i15;
            int i16 = aVar3.f28394d;
            c1887c.f6111h = i16;
            MediaCodec.CryptoInfo cryptoInfo = c1887c.f6112i;
            cryptoInfo.numSubSamples = iM877H;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i14;
            C1887c.a aVar4 = c1887c.f6113j;
            aVar4.getClass();
            MediaCodec.CryptoInfo.Pattern pattern = aVar4.f6115b;
            pattern.set(i15, i16);
            aVar4.f6114a.setPattern(pattern);
            long j13 = aVar2.f16843b;
            int i17 = (int) (j12 - j13);
            aVar2.f16843b = j13 + ((long) i17);
            aVar2.f16842a -= i17;
        }
        if (!c1890f.m3177e(268435456)) {
            c1890f.m3182o(aVar2.f16842a);
            return m7225c(aVar, aVar2.f16843b, c1890f.f6118d, aVar2.f16842a);
        }
        c0497k.m880K(4);
        a aVarM7226d2 = m7226d(aVar, aVar2.f16843b, c0497k.f1631a, 4);
        int iM874E = c0497k.m874E();
        aVar2.f16843b += 4;
        aVar2.f16842a -= 4;
        c1890f.m3182o(iM874E);
        a aVarM7225c = m7225c(aVarM7226d2, aVar2.f16843b, c1890f.f6118d, iM874E);
        aVar2.f16843b += (long) iM874E;
        int i18 = aVar2.f16842a - iM874E;
        aVar2.f16842a = i18;
        ByteBuffer byteBuffer = c1890f.f6121g;
        if (byteBuffer == null || byteBuffer.capacity() < i18) {
            c1890f.f6121g = ByteBuffer.allocate(i18);
        } else {
            c1890f.f6121g.clear();
        }
        return m7225c(aVarM7225c, aVar2.f16843b, c1890f.f6121g, aVar2.f16842a);
    }

    /* JADX INFO: renamed from: a */
    public final void m7228a(long j10) {
        a aVar;
        if (j10 == -1) {
            return;
        }
        while (true) {
            aVar = this.f16799d;
            if (j10 < aVar.f16804b) {
                break;
            }
            this.f16796a.mo9527a(aVar.f16805c);
            a aVar2 = this.f16799d;
            aVar2.f16805c = null;
            a aVar3 = aVar2.f16806d;
            aVar2.f16806d = null;
            this.f16799d = aVar3;
        }
        if (this.f16800e.f16803a < aVar.f16803a) {
            this.f16800e = aVar;
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m7229b(int i10) {
        a aVar = this.f16801f;
        if (aVar.f16805c == null) {
            C7027a c7027aAllocate = this.f16796a.allocate();
            a aVar2 = new a(this.f16801f.f16804b, this.f16797b);
            aVar.f16805c = c7027aAllocate;
            aVar.f16806d = aVar2;
        }
        return Math.min(i10, (int) (this.f16801f.f16804b - this.f16802g));
    }
}
