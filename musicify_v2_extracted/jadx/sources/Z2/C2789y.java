package Z2;

import p135g3.C4987a;

/* JADX INFO: renamed from: Z2.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2789y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G0 f27927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27929c;

    public C2789y(G0 g10, int i10, int i11) {
        this.f27927a = g10;
        this.f27928b = i10;
        this.f27929c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2789y)) {
            return false;
        }
        C2789y c2789y = (C2789y) obj;
        return this.f27927a == c2789y.f27927a && this.f27928b == c2789y.f27928b && this.f27929c == c2789y.f27929c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27929c) + I.W.a(this.f27928b, this.f27927a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "BoxChildSelector(type=" + this.f27927a + ", horizontalAlignment=" + ((Object) C4987a.C0691a.b(this.f27928b)) + ", verticalAlignment=" + ((Object) C4987a.b.b(this.f27929c)) + ')';
    }
}
