package p089E1;

import p195J3.C2533x;
import p902ui.C23539j;

/* JADX INFO: renamed from: E1.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0947G implements InterfaceC0975j {

    /* JADX INFO: renamed from: a */
    public final int f3066a;

    /* JADX INFO: renamed from: b */
    public final int f3067b;

    public C0947G(int i10, int i11) {
        this.f3066a = i10;
        this.f3067b = i11;
    }

    @Override // p089E1.InterfaceC0975j
    /* JADX INFO: renamed from: a */
    public final void mo1659a(C0978m c0978m) {
        if (c0978m.m1691e()) {
            c0978m.f3145d = -1;
            c0978m.f3146e = -1;
        }
        C0943C c0943c = c0978m.f3142a;
        int iM29860h = C23539j.m29860h(this.f3066a, 0, c0943c.m1646a());
        int iM29860h2 = C23539j.m29860h(this.f3067b, 0, c0943c.m1646a());
        if (iM29860h != iM29860h2) {
            if (iM29860h < iM29860h2) {
                c0978m.m1693g(iM29860h, iM29860h2);
            } else {
                c0978m.m1693g(iM29860h2, iM29860h);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0947G)) {
            return false;
        }
        C0947G c0947g = (C0947G) obj;
        return this.f3066a == c0947g.f3066a && this.f3067b == c0947g.f3067b;
    }

    public final int hashCode() {
        return (this.f3066a * 31) + this.f3067b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SetComposingRegionCommand(start=");
        sb2.append(this.f3066a);
        sb2.append(", end=");
        return C2533x.m4043d(sb2, this.f3067b, ')');
    }
}
