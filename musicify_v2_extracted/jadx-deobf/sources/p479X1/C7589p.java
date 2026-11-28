package p479X1;

import java.util.Arrays;
import p138G8.C1592m;

/* JADX INFO: renamed from: X1.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7589p {

    /* JADX INFO: renamed from: a */
    public int[] f25830a;

    /* JADX INFO: renamed from: b */
    public int[] f25831b;

    /* JADX INFO: renamed from: c */
    public int f25832c;

    /* JADX INFO: renamed from: d */
    public int[] f25833d;

    /* JADX INFO: renamed from: e */
    public float[] f25834e;

    /* JADX INFO: renamed from: f */
    public int f25835f;

    /* JADX INFO: renamed from: g */
    public int[] f25836g;

    /* JADX INFO: renamed from: h */
    public String[] f25837h;

    /* JADX INFO: renamed from: i */
    public int f25838i;

    /* JADX INFO: renamed from: a */
    public final void m10090a(float f10, int i10) {
        int i11 = this.f25835f;
        int[] iArr = this.f25833d;
        if (i11 >= iArr.length) {
            this.f25833d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f25834e;
            this.f25834e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f25833d;
        int i12 = this.f25835f;
        iArr2[i12] = i10;
        float[] fArr2 = this.f25834e;
        this.f25835f = i12 + 1;
        fArr2[i12] = f10;
    }

    /* JADX INFO: renamed from: b */
    public final void m10091b(int i10, int i11) {
        int i12 = this.f25832c;
        int[] iArr = this.f25830a;
        if (i12 >= iArr.length) {
            this.f25830a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f25831b;
            this.f25831b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f25830a;
        int i13 = this.f25832c;
        iArr3[i13] = i10;
        int[] iArr4 = this.f25831b;
        this.f25832c = i13 + 1;
        iArr4[i13] = i11;
    }

    /* JADX INFO: renamed from: c */
    public final void m10092c(int i10, String str) {
        int i11 = this.f25838i;
        int[] iArr = this.f25836g;
        if (i11 >= iArr.length) {
            this.f25836g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f25837h;
            this.f25837h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f25836g;
        int i12 = this.f25838i;
        iArr2[i12] = i10;
        String[] strArr2 = this.f25837h;
        this.f25838i = i12 + 1;
        strArr2[i12] = str;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TypedBundle{mCountInt=");
        sb2.append(this.f25832c);
        sb2.append(", mCountFloat=");
        sb2.append(this.f25835f);
        sb2.append(", mCountString=");
        return C1592m.m2677b(this.f25838i, ", mCountBoolean=0}", sb2);
    }
}
