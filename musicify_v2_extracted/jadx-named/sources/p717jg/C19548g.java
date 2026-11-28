package p717jg;

/* JADX INFO: renamed from: jg.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19548g extends AbstractC19549h {
    @Override // p717jg.AbstractC19549h
    /* JADX INFO: renamed from: d */
    public final int[] mo25926d(int i10, int[] iArr) {
        if (iArr.length != 3) {
            throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr2 = new int[16];
        int[] iArr3 = this.f62809a;
        int[] iArr4 = AbstractC19549h.f62808c;
        System.arraycopy(iArr4, 0, iArr2, 0, iArr4.length);
        System.arraycopy(iArr3, 0, iArr2, iArr4.length, 8);
        iArr2[12] = i10;
        System.arraycopy(iArr, 0, iArr2, 13, iArr.length);
        return iArr2;
    }

    @Override // p717jg.AbstractC19549h
    /* JADX INFO: renamed from: g */
    public final int mo25927g() {
        return 12;
    }
}
