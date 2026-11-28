package S;

import J3.C1366x;

/* JADX INFO: renamed from: S.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2081n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18823d;

    public C2081n0(int i10, int i11, int i12, int i13) {
        this.f18820a = i10;
        this.f18821b = i11;
        this.f18822c = i12;
        this.f18823d = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2081n0)) {
            return false;
        }
        C2081n0 c2081n0 = (C2081n0) obj;
        return this.f18820a == c2081n0.f18820a && this.f18821b == c2081n0.f18821b && this.f18822c == c2081n0.f18822c && this.f18823d == c2081n0.f18823d;
    }

    public final int hashCode() {
        return (((((this.f18820a * 31) + this.f18821b) * 31) + this.f18822c) * 31) + this.f18823d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InsetsValues(left=");
        sb2.append(this.f18820a);
        sb2.append(", top=");
        sb2.append(this.f18821b);
        sb2.append(", right=");
        sb2.append(this.f18822c);
        sb2.append(", bottom=");
        return C1366x.d(sb2, this.f18823d, ')');
    }
}
