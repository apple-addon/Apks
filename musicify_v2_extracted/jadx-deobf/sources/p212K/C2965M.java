package p212K;

import p195J3.C2519q;
import p295O1.C4292f;
import p438V0.C6997i0;

/* JADX INFO: renamed from: K.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2965M {

    /* JADX INFO: renamed from: a */
    public final float f9596a;

    /* JADX INFO: renamed from: b */
    public final C6997i0 f9597b;

    public C2965M(float f10, C6997i0 c6997i0) {
        this.f9596a = f10;
        this.f9597b = c6997i0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2965M)) {
            return false;
        }
        C2965M c2965m = (C2965M) obj;
        return C4292f.m6472e(this.f9596a, c2965m.f9596a) && this.f9597b.equals(c2965m.f9597b);
    }

    public final int hashCode() {
        return this.f9597b.hashCode() + (Float.hashCode(this.f9596a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BorderStroke(width=");
        C2519q.m4022e(this.f9596a, ", brush=", sb2);
        sb2.append(this.f9597b);
        sb2.append(')');
        return sb2.toString();
    }
}
