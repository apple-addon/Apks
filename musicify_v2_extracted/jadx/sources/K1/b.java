package K1;

import H.C1151a;
import V0.AbstractC2555v;
import V0.C2558y;
import V0.d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f9857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9858b;

    public b(d0 d0Var, float f10) {
        this.f9857a = d0Var;
        this.f9858b = f10;
    }

    @Override // K1.k
    public final long a() {
        int i10 = C2558y.f23312j;
        return C2558y.f23311i;
    }

    @Override // K1.k
    public final AbstractC2555v d() {
        return this.f9857a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.l.c(this.f9857a, bVar.f9857a) && Float.compare(this.f9858b, bVar.f9858b) == 0;
    }

    @Override // K1.k
    public final float getAlpha() {
        return this.f9858b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9858b) + (this.f9857a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BrushStyle(value=");
        sb2.append(this.f9857a);
        sb2.append(", alpha=");
        return C1151a.e(sb2, this.f9858b, ')');
    }
}
