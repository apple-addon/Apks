package p501yg;

import J3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A extends F.e.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85265a;

    public A(String str) {
        this.f85265a = str;
    }

    @Override // yg.F.e.f
    public final String a() {
        return this.f85265a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.f) {
            return this.f85265a.equals(((F.e.f) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f85265a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return B.a(new StringBuilder("User{identifier="), this.f85265a, "}");
    }
}
