package p717jg;

import java.util.Arrays;

/* JADX INFO: renamed from: jg.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19561t extends AbstractC19549h {
    @Override // p717jg.AbstractC19549h
    /* JADX INFO: renamed from: d */
    public final int[] mo25926d(int i10, int[] iArr) {
        if (iArr.length != 6) {
            throw new IllegalArgumentException(String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr2 = new int[16];
        int[] iArr3 = new int[16];
        int[] iArr4 = this.f62809a;
        int[] iArr5 = AbstractC19549h.f62808c;
        System.arraycopy(iArr5, 0, iArr3, 0, iArr5.length);
        System.arraycopy(iArr4, 0, iArr3, iArr5.length, 8);
        iArr3[12] = iArr[0];
        iArr3[13] = iArr[1];
        iArr3[14] = iArr[2];
        iArr3[15] = iArr[3];
        AbstractC19549h.m25929j(iArr3);
        iArr3[4] = iArr3[12];
        iArr3[5] = iArr3[13];
        iArr3[6] = iArr3[14];
        iArr3[7] = iArr3[15];
        int[] iArrCopyOf = Arrays.copyOf(iArr3, 8);
        System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
        System.arraycopy(iArrCopyOf, 0, iArr2, iArr5.length, 8);
        iArr2[12] = i10;
        iArr2[13] = 0;
        iArr2[14] = iArr[4];
        iArr2[15] = iArr[5];
        return iArr2;
    }

    @Override // p717jg.AbstractC19549h
    /* JADX INFO: renamed from: g */
    public final int mo25927g() {
        return 24;
    }
}
