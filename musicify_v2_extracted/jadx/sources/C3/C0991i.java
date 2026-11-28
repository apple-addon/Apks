package C3;

/* JADX INFO: renamed from: C3.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0991i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1760d = 7;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f1757a = new int[8];

    public final void a(int i10) {
        int[] iArr = this.f1757a;
        int i11 = this.f1759c;
        iArr[i11] = i10;
        int i12 = this.f1760d & (i11 + 1);
        this.f1759c = i12;
        int i13 = this.f1758b;
        if (i12 == i13) {
            int length = iArr.length;
            int i14 = length - i13;
            int i15 = length << 1;
            int[] iArr2 = new int[i15];
            System.arraycopy(iArr, i13, iArr2, 0, i14);
            System.arraycopy(this.f1757a, 0, iArr2, i14, this.f1758b);
            this.f1757a = iArr2;
            this.f1758b = 0;
            this.f1759c = length;
            this.f1760d = i15 - 1;
        }
    }
}
