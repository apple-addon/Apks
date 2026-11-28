package p274N0;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: N0.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3799o {

    /* JADX INFO: renamed from: a */
    public final int f12811a;

    /* JADX INFO: renamed from: b */
    public final Integer f12812b;

    public C3799o(int i10, Integer num) {
        this.f12811a = i10;
        this.f12812b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3799o)) {
            return false;
        }
        C3799o c3799o = (C3799o) obj;
        return this.f12811a == c3799o.f12811a && C19981l.m26521c(this.f12812b, c3799o.f12812b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f12811a) * 31;
        Integer num = this.f12812b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ObjectLocation(group=" + this.f12811a + ", dataOffset=" + this.f12812b + ')';
    }
}
