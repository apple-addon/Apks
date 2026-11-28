package p089E1;

import p195J3.C2533x;
import p902ui.C23539j;

/* JADX INFO: renamed from: E1.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0949I implements InterfaceC0975j {

    /* JADX INFO: renamed from: a */
    public final int f3070a;

    /* JADX INFO: renamed from: b */
    public final int f3071b;

    public C0949I(int i10, int i11) {
        this.f3070a = i10;
        this.f3071b = i11;
    }

    @Override // p089E1.InterfaceC0975j
    /* JADX INFO: renamed from: a */
    public final void mo1659a(C0978m c0978m) {
        int iM29860h = C23539j.m29860h(this.f3070a, 0, c0978m.f3142a.m1646a());
        int iM29860h2 = C23539j.m29860h(this.f3071b, 0, c0978m.f3142a.m1646a());
        if (iM29860h < iM29860h2) {
            c0978m.m1694h(iM29860h, iM29860h2);
        } else {
            c0978m.m1694h(iM29860h2, iM29860h);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0949I)) {
            return false;
        }
        C0949I c0949i = (C0949I) obj;
        return this.f3070a == c0949i.f3070a && this.f3071b == c0949i.f3071b;
    }

    public final int hashCode() {
        return (this.f3070a * 31) + this.f3071b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SetSelectionCommand(start=");
        sb2.append(this.f3070a);
        sb2.append(", end=");
        return C2533x.m4043d(sb2, this.f3071b, ')');
    }
}
