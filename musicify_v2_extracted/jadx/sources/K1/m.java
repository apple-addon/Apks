package K1;

import O1.p;
import O1.q;
import O1.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f9884c = new m(q.k(0), q.k(0));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9886b;

    public m(long j10, long j11) {
        this.f9885a = j10;
        this.f9886b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return p.a(this.f9885a, mVar.f9885a) && p.a(this.f9886b, mVar.f9886b);
    }

    public final int hashCode() {
        r[] rVarArr = p.f14408b;
        return Long.hashCode(this.f9886b) + (Long.hashCode(this.f9885a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) p.e(this.f9885a)) + ", restLine=" + ((Object) p.e(this.f9886b)) + ')';
    }
}
