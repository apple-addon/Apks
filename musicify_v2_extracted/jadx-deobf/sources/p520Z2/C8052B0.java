package p520Z2;

import p195J3.C2533x;

/* JADX INFO: renamed from: Z2.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8052B0 {

    /* JADX INFO: renamed from: a */
    public final int f28016a;

    public C8052B0(int i10) {
        this.f28016a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8052B0) && this.f28016a == ((C8052B0) obj).f28016a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f28016a);
    }

    public final String toString() {
        return C2533x.m4043d(new StringBuilder("LayoutInfo(layoutId="), this.f28016a, ')');
    }
}
