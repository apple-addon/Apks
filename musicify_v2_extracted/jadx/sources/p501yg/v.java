package p501yg;

import J3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends F.e.d.AbstractC0905d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85613a;

    public v(String str) {
        this.f85613a = str;
    }

    @Override // yg.F.e.d.AbstractC0905d
    public final String a() {
        return this.f85613a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.d.AbstractC0905d) {
            return this.f85613a.equals(((F.e.d.AbstractC0905d) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f85613a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return B.a(new StringBuilder("Log{content="), this.f85613a, "}");
    }
}
