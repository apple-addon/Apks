package p295O1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: O1.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C4292f implements Comparable<C4292f> {

    /* JADX INFO: renamed from: a */
    public final float f14580a;

    /* JADX INFO: renamed from: a */
    public static int m6471a(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            return 0;
        }
        return Float.compare(f10, f11);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m6472e(float f10, float f11) {
        return Float.compare(f10, f11) == 0;
    }

    /* JADX INFO: renamed from: g */
    public static String m6473g(float f10) {
        if (Float.isNaN(f10)) {
            return "Dp.Unspecified";
        }
        return f10 + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(C4292f c4292f) {
        return m6471a(this.f14580a, c4292f.f14580a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4292f) {
            return Float.compare(this.f14580a, ((C4292f) obj).f14580a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f14580a);
    }

    public final String toString() {
        return m6473g(this.f14580a);
    }
}
