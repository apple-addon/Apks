package U5;

import J3.C1366x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22156b;

    public r(String workSpecId, int i10) {
        kotlin.jvm.internal.l.g(workSpecId, "workSpecId");
        this.f22155a = workSpecId;
        this.f22156b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.l.c(this.f22155a, rVar.f22155a) && this.f22156b == rVar.f22156b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f22156b) + (this.f22155a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WorkGenerationalId(workSpecId=");
        sb2.append(this.f22155a);
        sb2.append(", generation=");
        return C1366x.d(sb2, this.f22156b, ')');
    }
}
