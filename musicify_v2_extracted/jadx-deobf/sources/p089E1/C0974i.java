package p089E1;

import p110F1.C1235a;
import p195J3.C2533x;

/* JADX INFO: renamed from: E1.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0974i implements InterfaceC0975j {

    /* JADX INFO: renamed from: a */
    public final int f3135a;

    /* JADX INFO: renamed from: b */
    public final int f3136b;

    public C0974i(int i10, int i11) {
        this.f3135a = i10;
        this.f3136b = i11;
        if (i10 >= 0 && i11 >= 0) {
            return;
        }
        C1235a.m2146a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.");
    }

    @Override // p089E1.InterfaceC0975j
    /* JADX INFO: renamed from: a */
    public final void mo1659a(C0978m c0978m) {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f3135a; i11++) {
            int i12 = i10 + 1;
            int i13 = c0978m.f3143b;
            if (i13 <= i12) {
                i10 = i13;
                break;
            }
            i10 = (Character.isHighSurrogate(c0978m.m1688b((i13 - i12) + (-1))) && Character.isLowSurrogate(c0978m.m1688b(c0978m.f3143b - i12))) ? i10 + 2 : i12;
        }
        int iM1646a = 0;
        for (int i14 = 0; i14 < this.f3136b; i14++) {
            int i15 = iM1646a + 1;
            int i16 = c0978m.f3144c + i15;
            C0943C c0943c = c0978m.f3142a;
            if (i16 >= c0943c.m1646a()) {
                iM1646a = c0943c.m1646a() - c0978m.f3144c;
                break;
            }
            iM1646a = (Character.isHighSurrogate(c0978m.m1688b((c0978m.f3144c + i15) + (-1))) && Character.isLowSurrogate(c0978m.m1688b(c0978m.f3144c + i15))) ? iM1646a + 2 : i15;
        }
        int i17 = c0978m.f3144c;
        c0978m.m1687a(i17, iM1646a + i17);
        int i18 = c0978m.f3143b;
        c0978m.m1687a(i18 - i10, i18);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0974i)) {
            return false;
        }
        C0974i c0974i = (C0974i) obj;
        return this.f3135a == c0974i.f3135a && this.f3136b == c0974i.f3136b;
    }

    public final int hashCode() {
        return (this.f3135a * 31) + this.f3136b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb2.append(this.f3135a);
        sb2.append(", lengthAfterCursor=");
        return C2533x.m4043d(sb2, this.f3136b, ')');
    }
}
