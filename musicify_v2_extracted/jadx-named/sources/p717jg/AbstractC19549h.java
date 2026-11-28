package p717jg;

import com.apple.mediaservices.amskit.bindings.IMescalProvider;
import com.google.android.exoplayer2.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: renamed from: jg.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC19549h implements InterfaceC19555n {

    /* JADX INFO: renamed from: c */
    public static final int[] f62808c = m25930k(new byte[]{101, 120, 112, 97, 110, IMescalProvider.accountCreate, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});

    /* JADX INFO: renamed from: a */
    public final int[] f62809a;

    /* JADX INFO: renamed from: b */
    public final int f62810b;

    public AbstractC19549h(byte[] bArr, int i10) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f62809a = m25930k(bArr);
        this.f62810b = i10;
    }

    /* JADX INFO: renamed from: i */
    public static void m25928i(int i10, int i11, int i12, int i13, int[] iArr) {
        int i14 = iArr[i10] + iArr[i11];
        iArr[i10] = i14;
        int i15 = i14 ^ iArr[i13];
        int i16 = (i15 >>> (-16)) | (i15 << 16);
        iArr[i13] = i16;
        int i17 = iArr[i12] + i16;
        iArr[i12] = i17;
        int i18 = iArr[i11] ^ i17;
        int i19 = (i18 >>> (-12)) | (i18 << 12);
        iArr[i11] = i19;
        int i20 = iArr[i10] + i19;
        iArr[i10] = i20;
        int i21 = iArr[i13] ^ i20;
        int i22 = (i21 >>> (-8)) | (i21 << 8);
        iArr[i13] = i22;
        int i23 = iArr[i12] + i22;
        iArr[i12] = i23;
        int i24 = iArr[i11] ^ i23;
        iArr[i11] = (i24 >>> (-7)) | (i24 << 7);
    }

    /* JADX INFO: renamed from: j */
    public static void m25929j(int[] iArr) {
        for (int i10 = 0; i10 < 10; i10++) {
            m25928i(0, 4, 8, 12, iArr);
            m25928i(1, 5, 9, 13, iArr);
            m25928i(2, 6, 10, 14, iArr);
            m25928i(3, 7, 11, 15, iArr);
            m25928i(0, 5, 10, 15, iArr);
            m25928i(1, 6, 11, 12, iArr);
            m25928i(2, 7, 8, 13, iArr);
            m25928i(3, 4, 9, 14, iArr);
        }
    }

    /* JADX INFO: renamed from: k */
    public static int[] m25930k(byte[] bArr) {
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }

    @Override // p717jg.InterfaceC19555n
    /* JADX INFO: renamed from: a */
    public final byte[] mo25911a(byte[] bArr) throws GeneralSecurityException {
        if (bArr.length > Log.LOG_LEVEL_OFF - mo25927g()) {
            throw new GeneralSecurityException("plaintext too long");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(mo25927g() + bArr.length);
        m25933f(byteBufferAllocate, bArr);
        return byteBufferAllocate.array();
    }

    @Override // p717jg.InterfaceC19555n
    /* JADX INFO: renamed from: b */
    public final byte[] mo25912b(byte[] bArr) throws GeneralSecurityException {
        return m25932e(ByteBuffer.wrap(bArr));
    }

    /* JADX INFO: renamed from: c */
    public final ByteBuffer m25931c(int i10, byte[] bArr) {
        int[] iArrMo25926d = mo25926d(i10, m25930k(bArr));
        int[] iArr = (int[]) iArrMo25926d.clone();
        m25929j(iArr);
        for (int i11 = 0; i11 < iArrMo25926d.length; i11++) {
            iArrMo25926d[i11] = iArrMo25926d[i11] + iArr[i11];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrMo25926d, 0, 16);
        return byteBufferOrder;
    }

    /* JADX INFO: renamed from: d */
    public abstract int[] mo25926d(int i10, int[] iArr);

    /* JADX INFO: renamed from: e */
    public final byte[] m25932e(ByteBuffer byteBuffer) throws GeneralSecurityException {
        if (byteBuffer.remaining() < mo25927g()) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr = new byte[mo25927g()];
        byteBuffer.get(bArr);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        m25934h(bArr, byteBufferAllocate, byteBuffer);
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: f */
    public final void m25933f(ByteBuffer byteBuffer, byte[] bArr) throws GeneralSecurityException {
        if (byteBuffer.remaining() - mo25927g() < bArr.length) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        byte[] bArrM25939a = C19559r.m25939a(mo25927g());
        byteBuffer.put(bArrM25939a);
        m25934h(bArrM25939a, byteBuffer, ByteBuffer.wrap(bArr));
    }

    /* JADX INFO: renamed from: g */
    public abstract int mo25927g();

    /* JADX INFO: renamed from: h */
    public final void m25934h(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws GeneralSecurityException {
        int iRemaining = byteBuffer2.remaining();
        int i10 = iRemaining / 64;
        int i11 = i10 + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            ByteBuffer byteBufferM25931c = m25931c(this.f62810b + i12, bArr);
            if (i12 == i10) {
                C19547f.m25923c(byteBuffer, byteBuffer2, byteBufferM25931c, iRemaining % 64);
            } else {
                C19547f.m25923c(byteBuffer, byteBuffer2, byteBufferM25931c, 64);
            }
        }
    }
}
