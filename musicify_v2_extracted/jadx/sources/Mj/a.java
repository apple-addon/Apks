package Mj;

import J3.C1366x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12591a;

    public a() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f12591a == ((a) obj).f12591a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12591a);
    }

    public final String toString() {
        return C1366x.d(new StringBuilder("DeltaCounter(count="), this.f12591a, ')');
    }

    public a(int i10) {
        this.f12591a = 0;
    }
}
