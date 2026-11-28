package p780nd;

/* JADX INFO: renamed from: nd.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20797a {

    /* JADX INFO: renamed from: c */
    public static final int[] f67512c = {8000, 8000, 2000, 2000};

    /* JADX INFO: renamed from: d */
    public static final int[] f67513d = {4000, 4000, 200, 200};

    /* JADX INFO: renamed from: a */
    public final byte[][] f67514a = new byte[4][];

    /* JADX INFO: renamed from: b */
    public final char[][] f67515b = new char[4][];

    /* JADX INFO: renamed from: a */
    public final byte[] m27376a(int i10) {
        int i11 = f67512c[i10];
        if (i11 <= 0) {
            i11 = 0;
        }
        byte[][] bArr = this.f67514a;
        byte[] bArr2 = bArr[i10];
        if (bArr2 == null || bArr2.length < i11) {
            return new byte[i11];
        }
        bArr[i10] = null;
        return bArr2;
    }
}
