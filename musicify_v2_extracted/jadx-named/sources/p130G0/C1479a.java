package p130G0;

import p195J3.C2533x;

/* JADX INFO: renamed from: G0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1479a {

    /* JADX INFO: renamed from: a */
    public int f4550a;

    public C1479a() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1479a) && this.f4550a == ((C1479a) obj).f4550a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4550a);
    }

    public final String toString() {
        return C2533x.m4043d(new StringBuilder("DeltaCounter(count="), this.f4550a, ')');
    }

    public C1479a(int i10) {
        this.f4550a = 0;
    }
}
