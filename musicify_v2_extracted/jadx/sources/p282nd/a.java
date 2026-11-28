package p282nd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f65856c = {8000, 8000, 2000, 2000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f65857d = {4000, 4000, 200, 200};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[][] f65858a = new byte[4][];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[][] f65859b = new char[4][];

    public final byte[] a(int i10) {
        int i11 = f65856c[i10];
        if (i11 <= 0) {
            i11 = 0;
        }
        byte[][] bArr = this.f65858a;
        byte[] bArr2 = bArr[i10];
        if (bArr2 == null || bArr2.length < i11) {
            return new byte[i11];
        }
        bArr[i10] = null;
        return bArr2;
    }
}
