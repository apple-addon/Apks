package Lc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Lc.a<byte[]> {
    @Override // Lc.a
    public final int a() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // Lc.a
    public final int b(byte[] r1) {
            r0 = this;
            byte[] r1 = (byte[]) r1
            int r0 = r1.length
            return r0
    }

    @Override // Lc.a
    public final java.lang.String getTag() {
            r0 = this;
            java.lang.String r0 = "ByteArrayPool"
            return r0
    }

    @Override // Lc.a
    public final byte[] newArray(int r1) {
            r0 = this;
            byte[] r0 = new byte[r1]
            return r0
    }
}
