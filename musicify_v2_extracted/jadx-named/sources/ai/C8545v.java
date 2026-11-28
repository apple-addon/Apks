package ai;

import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;

/* JADX INFO: renamed from: ai.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC20884b
public final class C8545v implements Comparable<C8545v> {

    /* JADX INFO: renamed from: a */
    public final byte f29536a;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(C8545v c8545v) {
        return C19981l.m26526h(this.f29536a & 255, c8545v.f29536a & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8545v) {
            return this.f29536a == ((C8545v) obj).f29536a;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f29536a);
    }

    public final String toString() {
        return String.valueOf(this.f29536a & 255);
    }
}
