package X1;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f25485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f25486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f25488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f25489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25490f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f25491g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f25492h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25493i;

    public final void a(float f10, int i10) {
        int i11 = this.f25490f;
        int[] iArr = this.f25488d;
        if (i11 >= iArr.length) {
            this.f25488d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f25489e;
            this.f25489e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f25488d;
        int i12 = this.f25490f;
        iArr2[i12] = i10;
        float[] fArr2 = this.f25489e;
        this.f25490f = i12 + 1;
        fArr2[i12] = f10;
    }

    public final void b(int i10, int i11) {
        int i12 = this.f25487c;
        int[] iArr = this.f25485a;
        if (i12 >= iArr.length) {
            this.f25485a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f25486b;
            this.f25486b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f25485a;
        int i13 = this.f25487c;
        iArr3[i13] = i10;
        int[] iArr4 = this.f25486b;
        this.f25487c = i13 + 1;
        iArr4[i13] = i11;
    }

    public final void c(int i10, String str) {
        int i11 = this.f25493i;
        int[] iArr = this.f25491g;
        if (i11 >= iArr.length) {
            this.f25491g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f25492h;
            this.f25492h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f25491g;
        int i12 = this.f25493i;
        iArr2[i12] = i10;
        String[] strArr2 = this.f25492h;
        this.f25493i = i12 + 1;
        strArr2[i12] = str;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TypedBundle{mCountInt=");
        sb2.append(this.f25487c);
        sb2.append(", mCountFloat=");
        sb2.append(this.f25490f);
        sb2.append(", mCountString=");
        return G8.m.b(this.f25493i, ", mCountBoolean=0}", sb2);
    }
}
