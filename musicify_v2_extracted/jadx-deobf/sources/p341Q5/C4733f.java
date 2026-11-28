package p341Q5;

import p118F9.C1364j;
import p179I8.C2316a;

/* JADX INFO: renamed from: Q5.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4733f {

    /* JADX INFO: renamed from: a */
    public final boolean f15867a;

    /* JADX INFO: renamed from: b */
    public final boolean f15868b;

    /* JADX INFO: renamed from: c */
    public final boolean f15869c;

    /* JADX INFO: renamed from: d */
    public final boolean f15870d;

    /* JADX INFO: renamed from: e */
    public final boolean f15871e;

    public C4733f(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f15867a = z10;
        this.f15868b = z11;
        this.f15869c = z12;
        this.f15870d = z13;
        this.f15871e = z14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4733f)) {
            return false;
        }
        C4733f c4733f = (C4733f) obj;
        return this.f15867a == c4733f.f15867a && this.f15868b == c4733f.f15868b && this.f15869c == c4733f.f15869c && this.f15870d == c4733f.f15870d && this.f15871e == c4733f.f15871e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f15871e) + C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(Boolean.hashCode(this.f15867a) * 31, 31, this.f15868b), 31, this.f15869c), 31, this.f15870d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NetworkState(isConnected=");
        sb2.append(this.f15867a);
        sb2.append(", isValidated=");
        sb2.append(this.f15868b);
        sb2.append(", isMetered=");
        sb2.append(this.f15869c);
        sb2.append(", isNotRoaming=");
        sb2.append(this.f15870d);
        sb2.append(", isBlocked=");
        return C2316a.m3648a(sb2, this.f15871e, ')');
    }
}
