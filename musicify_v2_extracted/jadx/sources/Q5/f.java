package Q5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f15671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f15674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f15675e;

    public f(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f15671a = z10;
        this.f15672b = z11;
        this.f15673c = z12;
        this.f15674d = z13;
        this.f15675e = z14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f15671a == fVar.f15671a && this.f15672b == fVar.f15672b && this.f15673c == fVar.f15673c && this.f15674d == fVar.f15674d && this.f15675e == fVar.f15675e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f15675e) + F9.j.b(F9.j.b(F9.j.b(Boolean.hashCode(this.f15671a) * 31, 31, this.f15672b), 31, this.f15673c), 31, this.f15674d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NetworkState(isConnected=");
        sb2.append(this.f15671a);
        sb2.append(", isValidated=");
        sb2.append(this.f15672b);
        sb2.append(", isMetered=");
        sb2.append(this.f15673c);
        sb2.append(", isNotRoaming=");
        sb2.append(this.f15674d);
        sb2.append(", isBlocked=");
        return I8.a.a(sb2, this.f15675e, ')');
    }
}
