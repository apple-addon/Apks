package p424U5;

import kotlin.jvm.internal.C19981l;
import p195J3.C2533x;

/* JADX INFO: renamed from: U5.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6657r {

    /* JADX INFO: renamed from: a */
    public final String f22438a;

    /* JADX INFO: renamed from: b */
    public final int f22439b;

    public C6657r(String workSpecId, int i10) {
        C19981l.m26525g(workSpecId, "workSpecId");
        this.f22438a = workSpecId;
        this.f22439b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6657r)) {
            return false;
        }
        C6657r c6657r = (C6657r) obj;
        return C19981l.m26521c(this.f22438a, c6657r.f22438a) && this.f22439b == c6657r.f22439b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f22439b) + (this.f22438a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WorkGenerationalId(workSpecId=");
        sb2.append(this.f22438a);
        sb2.append(", generation=");
        return C2533x.m4043d(sb2, this.f22439b, ')');
    }
}
