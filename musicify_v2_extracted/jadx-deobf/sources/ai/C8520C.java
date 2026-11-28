package ai;

import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;

/* JADX INFO: renamed from: ai.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC20884b
public final class C8520C implements Comparable<C8520C> {

    /* JADX INFO: renamed from: a */
    public final short f29507a;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(C8520C c8520c) {
        return C19981l.m26526h(this.f29507a & 65535, c8520c.f29507a & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8520C) {
            return this.f29507a == ((C8520C) obj).f29507a;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.f29507a);
    }

    public final String toString() {
        return String.valueOf(this.f29507a & 65535);
    }
}
