package E1;

import J3.C1366x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I implements InterfaceC1051j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3068b;

    public I(int i10, int i11) {
        this.f3067a = i10;
        this.f3068b = i11;
    }

    @Override // E1.InterfaceC1051j
    public final void a(C1054m c1054m) {
        int iH = p425ui.j.h(this.f3067a, 0, c1054m.f3137a.a());
        int iH2 = p425ui.j.h(this.f3068b, 0, c1054m.f3137a.a());
        if (iH < iH2) {
            c1054m.h(iH, iH2);
        } else {
            c1054m.h(iH2, iH);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i10 = (I) obj;
        return this.f3067a == i10.f3067a && this.f3068b == i10.f3068b;
    }

    public final int hashCode() {
        return (this.f3067a * 31) + this.f3068b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SetSelectionCommand(start=");
        sb2.append(this.f3067a);
        sb2.append(", end=");
        return C1366x.d(sb2, this.f3068b, ')');
    }
}
