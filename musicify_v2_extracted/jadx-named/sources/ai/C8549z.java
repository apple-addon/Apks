package ai;

import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;
import p089E1.C0953M;

/* JADX INFO: renamed from: ai.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC20884b
public final class C8549z implements Comparable<C8549z> {

    /* JADX INFO: renamed from: a */
    public final long f29544a;

    public /* synthetic */ C8549z(long j10) {
        this.f29544a = j10;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C8549z c8549z) {
        return C19981l.m26527i(this.f29544a ^ Long.MIN_VALUE, c8549z.f29544a ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8549z) {
            return this.f29544a == ((C8549z) obj).f29544a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f29544a);
    }

    public final String toString() {
        return C0953M.m1680u(10, this.f29544a);
    }
}
