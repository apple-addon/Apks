package E1;

import J3.C1366x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G implements InterfaceC1051j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3064b;

    public G(int i10, int i11) {
        this.f3063a = i10;
        this.f3064b = i11;
    }

    @Override // E1.InterfaceC1051j
    public final void a(C1054m c1054m) {
        if (c1054m.e()) {
            c1054m.f3140d = -1;
            c1054m.f3141e = -1;
        }
        C c10 = c1054m.f3137a;
        int iH = p425ui.j.h(this.f3063a, 0, c10.a());
        int iH2 = p425ui.j.h(this.f3064b, 0, c10.a());
        if (iH != iH2) {
            if (iH < iH2) {
                c1054m.g(iH, iH2);
            } else {
                c1054m.g(iH2, iH);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g10 = (G) obj;
        return this.f3063a == g10.f3063a && this.f3064b == g10.f3064b;
    }

    public final int hashCode() {
        return (this.f3063a * 31) + this.f3064b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SetComposingRegionCommand(start=");
        sb2.append(this.f3063a);
        sb2.append(", end=");
        return C1366x.d(sb2, this.f3064b, ')');
    }
}
