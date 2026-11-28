package U5;

import J3.C1366x;

/* JADX INFO: renamed from: U5.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2439m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22147c;

    public C2439m(String workSpecId, int i10, int i11) {
        kotlin.jvm.internal.l.g(workSpecId, "workSpecId");
        this.f22145a = workSpecId;
        this.f22146b = i10;
        this.f22147c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2439m)) {
            return false;
        }
        C2439m c2439m = (C2439m) obj;
        return kotlin.jvm.internal.l.c(this.f22145a, c2439m.f22145a) && this.f22146b == c2439m.f22146b && this.f22147c == c2439m.f22147c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f22147c) + I.W.a(this.f22146b, this.f22145a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SystemIdInfo(workSpecId=");
        sb2.append(this.f22145a);
        sb2.append(", generation=");
        sb2.append(this.f22146b);
        sb2.append(", systemId=");
        return C1366x.d(sb2, this.f22147c, ')');
    }
}
