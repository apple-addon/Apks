package E1;

import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f3054a;

    public D() {
        this(0);
    }

    @Override // E1.Z
    public final Y a(C7015c c7015c) {
        return new Y(new C7015c(Gj.w.A(c7015c.f86347b.length(), String.valueOf(this.f3054a))), B.a.f3049a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof D) {
            return this.f3054a == ((D) obj).f3054a;
        }
        return false;
    }

    public final int hashCode() {
        return Character.hashCode(this.f3054a);
    }

    public D(int i10) {
        this.f3054a = (char) 8226;
    }
}
