package p208jg;

import com.apple.mediaservices.amskit.bindings.IMescalProvider;
import com.google.android.exoplayer2.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h implements n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f61219c = k(new byte[]{101, 120, 112, 97, 110, IMescalProvider.accountCreate, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f61220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61221b;

    public h(byte[] bArr, int i10) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f61220a = k(bArr);
        this.f61221b = i10;
    }

    public static void i(int i10, int i11, int i12, int i13, int[] iArr) {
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

    public static void j(int[] iArr) {
        for (int i10 = 0; i10 < 10; i10++) {
            i(0, 4, 8, 12, iArr);
            i(1, 5, 9, 13, iArr);
            i(2, 6, 10, 14, iArr);
            i(3, 7, 11, 15, iArr);
            i(0, 5, 10, 15, iArr);
            i(1, 6, 11, 12, iArr);
            i(2, 7, 8, 13, iArr);
            i(3, 4, 9, 14, iArr);
        }
    }

    public static int[] k(byte[] bArr) {
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }

    @Override // p208jg.n
    public final byte[] a(byte[] bArr) throws GeneralSecurityException {
        if (bArr.length > Log.LOG_LEVEL_OFF - g()) {
            throw new GeneralSecurityException("plaintext too long");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(g() + bArr.length);
        f(byteBufferAllocate, bArr);
        return byteBufferAllocate.array();
    }

    @Override // p208jg.n
    public final byte[] b(byte[] bArr) throws GeneralSecurityException {
        return e(ByteBuffer.wrap(bArr));
    }

    public final ByteBuffer c(int i10, byte[] bArr) {
        int[] iArrD = d(i10, k(bArr));
        int[] iArr = (int[]) iArrD.clone();
        j(iArr);
        for (int i11 = 0; i11 < iArrD.length; i11++) {
            iArrD[i11] = iArrD[i11] + iArr[i11];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrD, 0, 16);
        return byteBufferOrder;
    }

    public abstract int[] d(int i10, int[] iArr);

    public final byte[] e(ByteBuffer byteBuffer) throws GeneralSecurityException {
        if (byteBuffer.remaining() < g()) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr = new byte[g()];
        byteBuffer.get(bArr);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        h(bArr, byteBufferAllocate, byteBuffer);
        return byteBufferAllocate.array();
    }

    public final void f(ByteBuffer byteBuffer, byte[] bArr) throws GeneralSecurityException {
        if (byteBuffer.remaining() - g() < bArr.length) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        byte[] bArrA = r.a(g());
        byteBuffer.put(bArrA);
        h(bArrA, byteBuffer, ByteBuffer.wrap(bArr));
    }

    public abstract int g();

    public final void h(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws GeneralSecurityException {
        int iRemaining = byteBuffer2.remaining();
        int i10 = iRemaining / 64;
        int i11 = i10 + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            ByteBuffer byteBufferC = c(this.f61221b + i12, bArr);
            if (i12 == i10) {
                f.c(byteBuffer, byteBuffer2, byteBufferC, iRemaining % 64);
            } else {
                f.c(byteBuffer, byteBuffer2, byteBufferC, 64);
            }
        }
    }
}
