package p047C3;

/* JADX INFO: renamed from: C3.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0528i {

    /* JADX INFO: renamed from: b */
    public int f1752b;

    /* JADX INFO: renamed from: c */
    public int f1753c;

    /* JADX INFO: renamed from: d */
    public int f1754d = 7;

    /* JADX INFO: renamed from: a */
    public int[] f1751a = new int[8];

    /* JADX INFO: renamed from: a */
    public final void m1021a(int i10) {
        int[] iArr = this.f1751a;
        int i11 = this.f1753c;
        iArr[i11] = i10;
        int i12 = this.f1754d & (i11 + 1);
        this.f1753c = i12;
        int i13 = this.f1752b;
        if (i12 == i13) {
            int length = iArr.length;
            int i14 = length - i13;
            int i15 = length << 1;
            int[] iArr2 = new int[i15];
            System.arraycopy(iArr, i13, iArr2, 0, i14);
            System.arraycopy(this.f1751a, 0, iArr2, i14, this.f1752b);
            this.f1751a = iArr2;
            this.f1752b = 0;
            this.f1753c = length;
            this.f1754d = i15 - 1;
        }
    }
}
