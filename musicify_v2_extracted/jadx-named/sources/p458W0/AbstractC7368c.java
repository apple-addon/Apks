package p458W0;

import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p118F9.C1362h;

/* JADX INFO: renamed from: W0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7368c {

    /* JADX INFO: renamed from: a */
    public final String f24981a;

    /* JADX INFO: renamed from: b */
    public final long f24982b;

    /* JADX INFO: renamed from: c */
    public final int f24983c;

    public AbstractC7368c(int i10, long j10, String str) {
        this.f24981a = str;
        this.f24982b = j10;
        this.f24983c = i10;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i10 < -1 || i10 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract float[] mo9810a(float[] fArr);

    /* JADX INFO: renamed from: b */
    public abstract float mo9811b(int i10);

    /* JADX INFO: renamed from: c */
    public abstract float mo9812c(int i10);

    /* JADX INFO: renamed from: d */
    public boolean mo9813d() {
        return false;
    }

    /* JADX INFO: renamed from: e */
    public long mo9814e(float f10, float f11, float f12) {
        float[] fArrMo9815f = mo9815f(new float[]{f10, f11, f12});
        return (((long) Float.floatToRawIntBits(fArrMo9815f[0])) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fArrMo9815f[1])));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC7368c abstractC7368c = (AbstractC7368c) obj;
        if (this.f24983c == abstractC7368c.f24983c && C19981l.m26521c(this.f24981a, abstractC7368c.f24981a)) {
            return C7367b.m9808a(this.f24982b, abstractC7368c.f24982b);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract float[] mo9815f(float[] fArr);

    /* JADX INFO: renamed from: g */
    public float mo9816g(float f10, float f11, float f12) {
        return mo9815f(new float[]{f10, f11, f12})[2];
    }

    /* JADX INFO: renamed from: h */
    public long mo9817h(float f10, float f11, float f12, float f13, AbstractC7368c abstractC7368c) {
        int i10 = C7367b.f24980e;
        float[] fArr = new float[(int) (this.f24982b >> 32)];
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
        float[] fArrMo9810a = mo9810a(fArr);
        return C1255m.m2188b(fArrMo9810a[0], fArrMo9810a[1], fArrMo9810a[2], f13, abstractC7368c);
    }

    public int hashCode() {
        int iHashCode = this.f24981a.hashCode() * 31;
        int i10 = C7367b.f24980e;
        return C1362h.m2292b(iHashCode, 31, this.f24982b) + this.f24983c;
    }

    public final String toString() {
        return this.f24981a + " (id=" + this.f24983c + ", model=" + ((Object) C7367b.m9809b(this.f24982b)) + ')';
    }
}
