package N;

import G4.C1135c;
import V0.C2558y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f12596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f12597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f12598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f12599e;

    public d(long j10, long j11, long j12, long j13, long j14) {
        this.f12595a = j10;
        this.f12596b = j11;
        this.f12597c = j12;
        this.f12598d = j13;
        this.f12599e = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return C2558y.c(this.f12595a, dVar.f12595a) && C2558y.c(this.f12596b, dVar.f12596b) && C2558y.c(this.f12597c, dVar.f12597c) && C2558y.c(this.f12598d, dVar.f12598d) && C2558y.c(this.f12599e, dVar.f12599e);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f12599e) + F9.h.b(F9.h.b(F9.h.b(Long.hashCode(this.f12595a) * 31, 31, this.f12596b), 31, this.f12597c), 31, this.f12598d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ContextMenuColors(backgroundColor=");
        C1135c.f(this.f12595a, ", textColor=", sb2);
        C1135c.f(this.f12596b, ", iconColor=", sb2);
        C1135c.f(this.f12597c, ", disabledTextColor=", sb2);
        C1135c.f(this.f12598d, ", disabledIconColor=", sb2);
        sb2.append((Object) C2558y.i(this.f12599e));
        sb2.append(')');
        return sb2.toString();
    }
}
