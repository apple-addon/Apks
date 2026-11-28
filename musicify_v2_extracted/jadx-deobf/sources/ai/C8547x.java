package ai;

import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;

/* JADX INFO: renamed from: ai.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC20884b
public final class C8547x implements Comparable<C8547x> {

    /* JADX INFO: renamed from: a */
    public final int f29540a;

    public /* synthetic */ C8547x(int i10) {
        this.f29540a = i10;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C8547x c8547x) {
        return C19981l.m26526h(this.f29540a ^ Integer.MIN_VALUE, c8547x.f29540a ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8547x) {
            return this.f29540a == ((C8547x) obj).f29540a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f29540a);
    }

    public final String toString() {
        return String.valueOf(((long) this.f29540a) & 4294967295L);
    }
}
