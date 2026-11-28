package Z2;

import J3.C1366x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27639a;

    public E(int i10) {
        this.f27639a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof E) && this.f27639a == ((E) obj).f27639a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27639a);
    }

    public final String toString() {
        return C1366x.d(new StringBuilder("ContainerInfo(layoutId="), this.f27639a, ')');
    }
}
