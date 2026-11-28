package p272Mj;

import p195J3.C2533x;

/* JADX INFO: renamed from: Mj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3768a {

    /* JADX INFO: renamed from: a */
    public int f12744a;

    public C3768a() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3768a) && this.f12744a == ((C3768a) obj).f12744a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12744a);
    }

    public final String toString() {
        return C2533x.m4043d(new StringBuilder("DeltaCounter(count="), this.f12744a, ')');
    }

    public C3768a(int i10) {
        this.f12744a = 0;
    }
}
