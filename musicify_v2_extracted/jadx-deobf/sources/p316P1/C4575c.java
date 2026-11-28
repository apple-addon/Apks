package p316P1;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: P1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4575c implements InterfaceC4573a {

    /* JADX INFO: renamed from: a */
    public final float[] f15470a;

    /* JADX INFO: renamed from: b */
    public final float[] f15471b;

    /* JADX INFO: renamed from: P1.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static final float m6884a(float f10, float[] fArr, float[] fArr2) {
            float f11;
            float f12;
            float f13;
            float f14;
            float fAbs = Math.abs(f10);
            float fSignum = Math.signum(f10);
            int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
            if (iBinarySearch >= 0) {
                return fSignum * fArr2[iBinarySearch];
            }
            int i10 = -(iBinarySearch + 1);
            int i11 = i10 - 1;
            if (i11 >= fArr.length - 1) {
                float f15 = fArr[fArr.length - 1];
                float f16 = fArr2[fArr.length - 1];
                if (f15 == 0.0f) {
                    return 0.0f;
                }
                return (f16 / f15) * f10;
            }
            if (i11 == -1) {
                float f17 = fArr[0];
                f13 = fArr2[0];
                f14 = f17;
                f12 = 0.0f;
                f11 = 0.0f;
            } else {
                float f18 = fArr[i11];
                float f19 = fArr[i10];
                f11 = fArr2[i11];
                f12 = f18;
                f13 = fArr2[i10];
                f14 = f19;
            }
            return (((f13 - f11) * Math.max(0.0f, Math.min(1.0f, f12 == f14 ? 0.0f : (fAbs - f12) / (f14 - f12)))) + f11) * fSignum;
        }
    }

    public C4575c(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
        this.f15470a = fArr;
        this.f15471b = fArr2;
    }

    @Override // p316P1.InterfaceC4573a
    /* JADX INFO: renamed from: a */
    public final float mo6496a(float f10) {
        return a.m6884a(f10, this.f15471b, this.f15470a);
    }

    @Override // p316P1.InterfaceC4573a
    /* JADX INFO: renamed from: b */
    public final float mo6497b(float f10) {
        return a.m6884a(f10, this.f15470a, this.f15471b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4575c)) {
            return false;
        }
        C4575c c4575c = (C4575c) obj;
        return Arrays.equals(this.f15470a, c4575c.f15470a) && Arrays.equals(this.f15471b, c4575c.f15471b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f15471b) + (Arrays.hashCode(this.f15470a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FontScaleConverter{fromSpValues=");
        String string = Arrays.toString(this.f15470a);
        C19981l.m26524f(string, "toString(...)");
        sb2.append(string);
        sb2.append(", toDpValues=");
        String string2 = Arrays.toString(this.f15471b);
        C19981l.m26524f(string2, "toString(...)");
        sb2.append(string2);
        sb2.append('}');
        return sb2.toString();
    }
}
