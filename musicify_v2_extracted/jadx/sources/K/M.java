package K;

import J3.C1358q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V0.i0 f9485b;

    public M(float f10, V0.i0 i0Var) {
        this.f9484a = f10;
        this.f9485b = i0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M)) {
            return false;
        }
        M m10 = (M) obj;
        return O1.f.e(this.f9484a, m10.f9484a) && this.f9485b.equals(m10.f9485b);
    }

    public final int hashCode() {
        return this.f9485b.hashCode() + (Float.hashCode(this.f9484a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BorderStroke(width=");
        C1358q.e(this.f9484a, ", brush=", sb2);
        sb2.append(this.f9485b);
        sb2.append(')');
        return sb2.toString();
    }
}
