package p424U5;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: U5.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6646g {

    /* JADX INFO: renamed from: a */
    public final String f22421a;

    /* JADX INFO: renamed from: b */
    public final Long f22422b;

    public C6646g(String str, Long l) {
        this.f22421a = str;
        this.f22422b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6646g)) {
            return false;
        }
        C6646g c6646g = (C6646g) obj;
        return C19981l.m26521c(this.f22421a, c6646g.f22421a) && C19981l.m26521c(this.f22422b, c6646g.f22422b);
    }

    public final int hashCode() {
        int iHashCode = this.f22421a.hashCode() * 31;
        Long l = this.f22422b;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Preference(key=" + this.f22421a + ", value=" + this.f22422b + ')';
    }
}
