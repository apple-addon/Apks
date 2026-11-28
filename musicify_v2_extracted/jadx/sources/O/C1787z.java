package O;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: O.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1787z<T> implements Y<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f14325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f14326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14327c;

    public C1787z(List<? extends T> list, float[] fArr) {
        this.f14325a = list;
        this.f14326b = fArr;
        if (list.size() != fArr.length) {
            R.d.a("DraggableAnchors were constructed with inconsistent key-value sizes. Keys: " + list + " | Anchors: " + p042bi.n.j0(fArr));
        }
        this.f14327c = fArr.length;
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, java.util.List] */
    @Override // O.Y
    public final T a(float f10, boolean z10) {
        float[] fArr = this.f14326b;
        int length = fArr.length;
        int i10 = 0;
        int i11 = -1;
        float f11 = Float.POSITIVE_INFINITY;
        int i12 = 0;
        while (i10 < length) {
            float f12 = fArr[i10];
            int i13 = i12 + 1;
            float f13 = z10 ? f12 - f10 : f10 - f12;
            if (f13 < 0.0f) {
                f13 = Float.POSITIVE_INFINITY;
            }
            if (f13 <= f11) {
                i11 = i12;
                f11 = f13;
            }
            i10++;
            i12 = i13;
        }
        if (i11 == -1) {
            return null;
        }
        return (T) this.f14325a.get(i11);
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, java.util.List] */
    @Override // O.Y
    public final T b(float f10) {
        float[] fArr = this.f14326b;
        int length = fArr.length;
        float f11 = Float.POSITIVE_INFINITY;
        int i10 = 0;
        int i11 = -1;
        int i12 = 0;
        while (i10 < length) {
            int i13 = i12 + 1;
            float fAbs = Math.abs(f10 - fArr[i10]);
            if (fAbs <= f11) {
                i11 = i12;
                f11 = fAbs;
            }
            i10++;
            i12 = i13;
        }
        if (i11 == -1) {
            return null;
        }
        return (T) this.f14325a.get(i11);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // O.Y
    public final float c(T t9) {
        int iIndexOf = this.f14325a.indexOf(t9);
        if (iIndexOf < 0) {
            return Float.NaN;
        }
        float[] fArr = this.f14326b;
        if (iIndexOf < fArr.length) {
            return fArr[iIndexOf];
        }
        return Float.NaN;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // O.Y
    public final boolean d(T t9) {
        return this.f14325a.indexOf(t9) != -1;
    }

    @Override // O.Y
    public final float e() {
        float[] fArr = this.f14326b;
        if (fArr.length == 0) {
            return Float.NaN;
        }
        float fMin = fArr[0];
        int i10 = 1;
        int length = fArr.length - 1;
        if (1 <= length) {
            while (true) {
                fMin = Math.min(fMin, fArr[i10]);
                if (i10 == length) {
                    break;
                }
                i10++;
            }
        }
        return fMin;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1787z)) {
            return false;
        }
        C1787z c1787z = (C1787z) obj;
        return kotlin.jvm.internal.l.c(this.f14325a, c1787z.f14325a) && Arrays.equals(this.f14326b, c1787z.f14326b) && this.f14327c == c1787z.f14327c;
    }

    @Override // O.Y
    public final float f() {
        float[] fArr = this.f14326b;
        if (fArr.length == 0) {
            return Float.NaN;
        }
        float fMax = fArr[0];
        int i10 = 1;
        int length = fArr.length - 1;
        if (1 <= length) {
            while (true) {
                fMax = Math.max(fMax, fArr[i10]);
                if (i10 == length) {
                    break;
                }
                i10++;
            }
        }
        return fMax;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.f14326b) + (this.f14325a.hashCode() * 31)) * 31) + this.f14327c;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, java.util.List] */
    public final String toString() {
        float f10;
        StringBuilder sb2 = new StringBuilder("DraggableAnchors(anchors={");
        int i10 = 0;
        while (true) {
            int i11 = this.f14327c;
            if (i10 >= i11) {
                sb2.append("})");
                String string = sb2.toString();
                kotlin.jvm.internal.l.f(string, "toString(...)");
                return string;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(p042bi.v.e0(i10, this.f14325a));
            sb3.append('=');
            if (i10 >= 0) {
                float[] fArr = this.f14326b;
                if (i10 < fArr.length) {
                    f10 = fArr[i10];
                } else {
                    f10 = Float.NaN;
                }
            } else {
                f10 = Float.NaN;
            }
            sb3.append(f10);
            sb2.append(sb3.toString());
            if (i10 < i11 - 1) {
                sb2.append(", ");
            }
            i10++;
        }
    }
}
