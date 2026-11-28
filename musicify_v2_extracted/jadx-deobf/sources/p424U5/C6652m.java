package p424U5;

import kotlin.jvm.internal.C19981l;
import p170I.C2084W;
import p195J3.C2533x;

/* JADX INFO: renamed from: U5.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6652m {

    /* JADX INFO: renamed from: a */
    public final String f22428a;

    /* JADX INFO: renamed from: b */
    public final int f22429b;

    /* JADX INFO: renamed from: c */
    public final int f22430c;

    public C6652m(String workSpecId, int i10, int i11) {
        C19981l.m26525g(workSpecId, "workSpecId");
        this.f22428a = workSpecId;
        this.f22429b = i10;
        this.f22430c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6652m)) {
            return false;
        }
        C6652m c6652m = (C6652m) obj;
        return C19981l.m26521c(this.f22428a, c6652m.f22428a) && this.f22429b == c6652m.f22429b && this.f22430c == c6652m.f22430c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f22430c) + C2084W.m3470a(this.f22429b, this.f22428a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SystemIdInfo(workSpecId=");
        sb2.append(this.f22428a);
        sb2.append(", generation=");
        sb2.append(this.f22429b);
        sb2.append(", systemId=");
        return C2533x.m4043d(sb2, this.f22430c, ')');
    }
}
