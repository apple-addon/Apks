package p020ai;

import E1.M;
import kotlin.jvm.internal.l;
import p287ni.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@b
public final class z implements Comparable<z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f29130a;

    public /* synthetic */ z(long j10) {
        this.f29130a = j10;
    }

    @Override // java.lang.Comparable
    public final int compareTo(z zVar) {
        return l.i(this.f29130a ^ Long.MIN_VALUE, zVar.f29130a ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z) {
            return this.f29130a == ((z) obj).f29130a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f29130a);
    }

    public final String toString() {
        return M.u(10, this.f29130a);
    }
}
