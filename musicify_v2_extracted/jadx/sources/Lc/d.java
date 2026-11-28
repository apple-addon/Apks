package Lc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements a<byte[]> {
    @Override // Lc.a
    public final int a() {
        return 1;
    }

    @Override // Lc.a
    public final int b(byte[] bArr) {
        return bArr.length;
    }

    @Override // Lc.a
    public final String getTag() {
        return "ByteArrayPool";
    }

    @Override // Lc.a
    public final byte[] newArray(int i10) {
        return new byte[i10];
    }
}
