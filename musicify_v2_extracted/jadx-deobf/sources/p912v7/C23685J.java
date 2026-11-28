package p912v7;

import p985z1.C25665X;

/* JADX INFO: renamed from: v7.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23685J {

    /* JADX INFO: renamed from: a */
    public final C25665X f79213a;

    public C23685J(C25665X c25665x) {
        this.f79213a = c25665x;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C23685J) {
            return this.f79213a.equals(((C23685J) obj).f79213a);
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(2) + (this.f79213a.hashCode() * 31);
    }

    public final String toString() {
        return "CollectionHeaderTitleConfig(style=" + this.f79213a + ", maxLines=2)";
    }
}
