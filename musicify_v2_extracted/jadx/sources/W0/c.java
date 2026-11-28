package W0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24661c;

    public c(int i10, long j10, String str) {
        this.f24659a = str;
        this.f24660b = j10;
        this.f24661c = i10;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i10 < -1 || i10 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    public abstract float[] a(float[] fArr);

    public abstract float b(int i10);

    public abstract float c(int i10);

    public boolean d() {
        return false;
    }

    public long e(float f10, float f11, float f12) {
        float[] fArrF = f(new float[]{f10, f11, f12});
        return (((long) Float.floatToRawIntBits(fArrF[0])) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fArrF[1])));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f24661c == cVar.f24661c && kotlin.jvm.internal.l.c(this.f24659a, cVar.f24659a)) {
            return b.a(this.f24660b, cVar.f24660b);
        }
        return false;
    }

    public abstract float[] f(float[] fArr);

    public float g(float f10, float f11, float f12) {
        return f(new float[]{f10, f11, f12})[2];
    }

    public long h(float f10, float f11, float f12, float f13, c cVar) {
        int i10 = b.f24658e;
        float[] fArr = new float[(int) (this.f24660b >> 32)];
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
        float[] fArrA = a(fArr);
        return F3.m.b(fArrA[0], fArrA[1], fArrA[2], f13, cVar);
    }

    public int hashCode() {
        int iHashCode = this.f24659a.hashCode() * 31;
        int i10 = b.f24658e;
        return F9.h.b(iHashCode, 31, this.f24660b) + this.f24661c;
    }

    public final String toString() {
        return this.f24659a + " (id=" + this.f24661c + ", model=" + ((Object) b.b(this.f24660b)) + ')';
    }
}
