package E1;

import J3.C1366x;

/* JADX INFO: renamed from: E1.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1050i implements InterfaceC1051j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3131b;

    public C1050i(int i10, int i11) {
        this.f3130a = i10;
        this.f3131b = i11;
        if (i10 >= 0 && i11 >= 0) {
            return;
        }
        F1.a.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.");
    }

    @Override // E1.InterfaceC1051j
    public final void a(C1054m c1054m) {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f3130a; i11++) {
            int i12 = i10 + 1;
            int i13 = c1054m.f3138b;
            if (i13 <= i12) {
                i10 = i13;
                break;
            }
            i10 = (Character.isHighSurrogate(c1054m.b((i13 - i12) + (-1))) && Character.isLowSurrogate(c1054m.b(c1054m.f3138b - i12))) ? i10 + 2 : i12;
        }
        int iA = 0;
        for (int i14 = 0; i14 < this.f3131b; i14++) {
            int i15 = iA + 1;
            int i16 = c1054m.f3139c + i15;
            C c10 = c1054m.f3137a;
            if (i16 >= c10.a()) {
                iA = c10.a() - c1054m.f3139c;
                break;
            }
            iA = (Character.isHighSurrogate(c1054m.b((c1054m.f3139c + i15) + (-1))) && Character.isLowSurrogate(c1054m.b(c1054m.f3139c + i15))) ? iA + 2 : i15;
        }
        int i17 = c1054m.f3139c;
        c1054m.a(i17, iA + i17);
        int i18 = c1054m.f3138b;
        c1054m.a(i18 - i10, i18);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1050i)) {
            return false;
        }
        C1050i c1050i = (C1050i) obj;
        return this.f3130a == c1050i.f3130a && this.f3131b == c1050i.f3131b;
    }

    public final int hashCode() {
        return (this.f3130a * 31) + this.f3131b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb2.append(this.f3130a);
        sb2.append(", lengthAfterCursor=");
        return C1366x.d(sb2, this.f3131b, ')');
    }
}
