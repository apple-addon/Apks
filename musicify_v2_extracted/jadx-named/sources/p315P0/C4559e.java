package p315P0;

import ni.InterfaceC20884b;
import p195J3.C2533x;

/* JADX INFO: renamed from: P0.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C4559e implements InterfaceC4567m {

    /* JADX INFO: renamed from: a */
    public final int f15452a;

    public final boolean equals(Object obj) {
        if (obj instanceof C4559e) {
            return this.f15452a == ((C4559e) obj).f15452a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f15452a);
    }

    public final String toString() {
        return C2533x.m4043d(new StringBuilder("AndroidContentDataType(androidAutofillType="), this.f15452a, ')');
    }
}
