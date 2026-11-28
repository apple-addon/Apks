package p520Z2;

import p195J3.C2533x;

/* JADX INFO: renamed from: Z2.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8057E {

    /* JADX INFO: renamed from: a */
    public final int f28031a;

    public C8057E(int i10) {
        this.f28031a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8057E) && this.f28031a == ((C8057E) obj).f28031a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f28031a);
    }

    public final String toString() {
        return C2533x.m4043d(new StringBuilder("ContainerInfo(layoutId="), this.f28031a, ')');
    }
}
