package p245Lc;

/* JADX INFO: renamed from: Lc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3495d implements InterfaceC3492a<byte[]> {
    @Override // p245Lc.InterfaceC3492a
    /* JADX INFO: renamed from: a */
    public final int mo5412a() {
        return 1;
    }

    @Override // p245Lc.InterfaceC3492a
    /* JADX INFO: renamed from: b */
    public final int mo5413b(byte[] bArr) {
        return bArr.length;
    }

    @Override // p245Lc.InterfaceC3492a
    public final String getTag() {
        return "ByteArrayPool";
    }

    @Override // p245Lc.InterfaceC3492a
    public final byte[] newArray(int i10) {
        return new byte[i10];
    }
}
