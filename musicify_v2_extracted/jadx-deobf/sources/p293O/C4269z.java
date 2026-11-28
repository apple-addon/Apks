package p293O;

import bi.C10075n;
import bi.C10083v;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p356R.C4907d;

/* JADX INFO: renamed from: O.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4269z<T> implements InterfaceC4190Y<T> {

    /* JADX INFO: renamed from: a */
    public final Object f14506a;

    /* JADX INFO: renamed from: b */
    public final float[] f14507b;

    /* JADX INFO: renamed from: c */
    public final int f14508c;

    public C4269z(List<? extends T> list, float[] fArr) {
        this.f14506a = list;
        this.f14507b = fArr;
        if (list.size() != fArr.length) {
            C4907d.m7139a("DraggableAnchors were constructed with inconsistent key-value sizes. Keys: " + list + " | Anchors: " + C10075n.m14376j0(fArr));
        }
        this.f14508c = fArr.length;
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, java.util.List] */
    @Override // p293O.InterfaceC4190Y
    /* JADX INFO: renamed from: a */
    public final T mo6359a(float f10, boolean z10) {
        float[] fArr = this.f14507b;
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
        return (T) this.f14506a.get(i11);
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, java.util.List] */
    @Override // p293O.InterfaceC4190Y
    /* JADX INFO: renamed from: b */
    public final T mo6360b(float f10) {
        float[] fArr = this.f14507b;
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
        return (T) this.f14506a.get(i11);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // p293O.InterfaceC4190Y
    /* JADX INFO: renamed from: c */
    public final float mo6361c(T t9) {
        int iIndexOf = this.f14506a.indexOf(t9);
        if (iIndexOf < 0) {
            return Float.NaN;
        }
        float[] fArr = this.f14507b;
        if (iIndexOf < fArr.length) {
            return fArr[iIndexOf];
        }
        return Float.NaN;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // p293O.InterfaceC4190Y
    /* JADX INFO: renamed from: d */
    public final boolean mo6362d(T t9) {
        return this.f14506a.indexOf(t9) != -1;
    }

    @Override // p293O.InterfaceC4190Y
    /* JADX INFO: renamed from: e */
    public final float mo6363e() {
        float[] fArr = this.f14507b;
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
        if (!(obj instanceof C4269z)) {
            return false;
        }
        C4269z c4269z = (C4269z) obj;
        return C19981l.m26521c(this.f14506a, c4269z.f14506a) && Arrays.equals(this.f14507b, c4269z.f14507b) && this.f14508c == c4269z.f14508c;
    }

    @Override // p293O.InterfaceC4190Y
    /* JADX INFO: renamed from: f */
    public final float mo6364f() {
        float[] fArr = this.f14507b;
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
        return ((Arrays.hashCode(this.f14507b) + (this.f14506a.hashCode() * 31)) * 31) + this.f14508c;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, java.util.List] */
    public final String toString() {
        float f10;
        StringBuilder sb2 = new StringBuilder("DraggableAnchors(anchors={");
        int i10 = 0;
        while (true) {
            int i11 = this.f14508c;
            if (i10 >= i11) {
                sb2.append("})");
                String string = sb2.toString();
                C19981l.m26524f(string, "toString(...)");
                return string;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(C10083v.m14449e0(i10, this.f14506a));
            sb3.append('=');
            if (i10 >= 0) {
                float[] fArr = this.f14507b;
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
