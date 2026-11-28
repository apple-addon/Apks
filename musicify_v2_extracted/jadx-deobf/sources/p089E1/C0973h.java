package p089E1;

import p110F1.C1235a;
import p195J3.C2533x;

/* JADX INFO: renamed from: E1.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0973h implements InterfaceC0975j {

    /* JADX INFO: renamed from: a */
    public final int f3133a;

    /* JADX INFO: renamed from: b */
    public final int f3134b;

    public C0973h(int i10, int i11) {
        this.f3133a = i10;
        this.f3134b = i11;
        if (i10 >= 0 && i11 >= 0) {
            return;
        }
        C1235a.m2146a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.");
    }

    @Override // p089E1.InterfaceC0975j
    /* JADX INFO: renamed from: a */
    public final void mo1659a(C0978m c0978m) {
        int i10 = c0978m.f3144c;
        int i11 = this.f3134b;
        int iM1646a = i10 + i11;
        int i12 = (i10 ^ iM1646a) & (i11 ^ iM1646a);
        C0943C c0943c = c0978m.f3142a;
        if (i12 < 0) {
            iM1646a = c0943c.m1646a();
        }
        c0978m.m1687a(c0978m.f3144c, Math.min(iM1646a, c0943c.m1646a()));
        int i13 = c0978m.f3143b;
        int i14 = this.f3133a;
        int i15 = i13 - i14;
        if (((i14 ^ i13) & (i13 ^ i15)) < 0) {
            i15 = 0;
        }
        c0978m.m1687a(Math.max(0, i15), c0978m.f3143b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0973h)) {
            return false;
        }
        C0973h c0973h = (C0973h) obj;
        return this.f3133a == c0973h.f3133a && this.f3134b == c0973h.f3134b;
    }

    public final int hashCode() {
        return (this.f3133a * 31) + this.f3134b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        sb2.append(this.f3133a);
        sb2.append(", lengthAfterCursor=");
        return C2533x.m4043d(sb2, this.f3134b, ')');
    }
}
