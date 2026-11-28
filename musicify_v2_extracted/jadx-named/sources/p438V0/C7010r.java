package p438V0;

import android.graphics.BlendModeColorFilter;
import p112F3.C1255m;
import p134G4.C1521c;

/* JADX INFO: renamed from: V0.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7010r extends C7018z {

    /* JADX INFO: renamed from: b */
    public final long f23595b;

    /* JADX INFO: renamed from: c */
    public final int f23596c;

    public C7010r(long j10, int i10) {
        super(new BlendModeColorFilter(C1255m.m2187L(j10), C6980a.m9405a(i10)));
        this.f23595b = j10;
        this.f23596c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7010r)) {
            return false;
        }
        C7010r c7010r = (C7010r) obj;
        if (C7017y.m9470c(this.f23595b, c7010r.f23595b)) {
            return this.f23596c == c7010r.f23596c;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Integer.hashCode(this.f23596c) + (Long.hashCode(this.f23595b) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BlendModeColorFilter(color=");
        C1521c.m2626f(this.f23595b, ", blendMode=", sb2);
        sb2.append((Object) C7009q.m9457b(this.f23596c));
        sb2.append(')');
        return sb2.toString();
    }
}
