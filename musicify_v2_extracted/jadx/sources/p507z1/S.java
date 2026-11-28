package p507z1;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L f86319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L f86320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final L f86321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final L f86322d;

    public S() {
        this(null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof S)) {
            return false;
        }
        S s10 = (S) obj;
        return l.c(this.f86319a, s10.f86319a) && l.c(this.f86320b, s10.f86320b) && l.c(this.f86321c, s10.f86321c) && l.c(this.f86322d, s10.f86322d);
    }

    public final int hashCode() {
        L l = this.f86319a;
        int iHashCode = (l != null ? l.hashCode() : 0) * 31;
        L l10 = this.f86320b;
        int iHashCode2 = (iHashCode + (l10 != null ? l10.hashCode() : 0)) * 31;
        L l11 = this.f86321c;
        int iHashCode3 = (iHashCode2 + (l11 != null ? l11.hashCode() : 0)) * 31;
        L l12 = this.f86322d;
        return iHashCode3 + (l12 != null ? l12.hashCode() : 0);
    }

    public S(L l, L l10, L l11, L l12) {
        this.f86319a = l;
        this.f86320b = l10;
        this.f86321c = l11;
        this.f86322d = l12;
    }

    public /* synthetic */ S(L l, int i10) {
        this((i10 & 1) != 0 ? null : l, null, null, null);
    }
}
