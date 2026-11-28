package G0;

import J3.C1366x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4530a;

    public a() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f4530a == ((a) obj).f4530a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4530a);
    }

    public final String toString() {
        return C1366x.d(new StringBuilder("DeltaCounter(count="), this.f4530a, ')');
    }

    public a(int i10) {
        this.f4530a = 0;
    }
}
