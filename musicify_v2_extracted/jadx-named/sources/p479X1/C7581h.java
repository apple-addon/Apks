package p479X1;

import java.util.Arrays;

/* JADX INFO: renamed from: X1.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7581h {

    /* JADX INFO: renamed from: a */
    public float[] f25786a;

    /* JADX INFO: renamed from: b */
    public double[] f25787b;

    /* JADX INFO: renamed from: c */
    public double[] f25788c;

    /* JADX INFO: renamed from: d */
    public C7580g f25789d;

    /* JADX INFO: renamed from: e */
    public int f25790e;

    /* JADX INFO: renamed from: a */
    public final void m10079a(double d10, float f10) {
        int length = this.f25786a.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.f25787b, d10);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f25787b = Arrays.copyOf(this.f25787b, length);
        this.f25786a = Arrays.copyOf(this.f25786a, length);
        this.f25788c = new double[length];
        double[] dArr = this.f25787b;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.f25787b[iBinarySearch] = d10;
        this.f25786a[iBinarySearch] = f10;
    }

    public final String toString() {
        return "pos =" + Arrays.toString(this.f25787b) + " period=" + Arrays.toString(this.f25786a);
    }
}
