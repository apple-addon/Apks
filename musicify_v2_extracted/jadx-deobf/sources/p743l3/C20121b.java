package p743l3;

import ni.InterfaceC20884b;
import p195J3.C2533x;

/* JADX INFO: renamed from: l3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C20121b {

    /* JADX INFO: renamed from: a */
    public final int f65032a;

    public final boolean equals(Object obj) {
        if (obj instanceof C20121b) {
            return this.f65032a == ((C20121b) obj).f65032a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f65032a);
    }

    public final String toString() {
        return C2533x.m4043d(new StringBuilder("FontWeight(value="), this.f65032a, ')');
    }
}
