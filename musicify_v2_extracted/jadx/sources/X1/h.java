package X1;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f25442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f25443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double[] f25444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f25445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25446e;

    public final void a(double d10, float f10) {
        int length = this.f25442a.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.f25443b, d10);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f25443b = Arrays.copyOf(this.f25443b, length);
        this.f25442a = Arrays.copyOf(this.f25442a, length);
        this.f25444c = new double[length];
        double[] dArr = this.f25443b;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.f25443b[iBinarySearch] = d10;
        this.f25442a[iBinarySearch] = f10;
    }

    public final String toString() {
        return "pos =" + Arrays.toString(this.f25443b) + " period=" + Arrays.toString(this.f25442a);
    }
}
