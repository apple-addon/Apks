package E1;

import J3.C1366x;

/* JADX INFO: renamed from: E1.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1049h implements InterfaceC1051j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3129b;

    public C1049h(int i10, int i11) {
        this.f3128a = i10;
        this.f3129b = i11;
        if (i10 >= 0 && i11 >= 0) {
            return;
        }
        F1.a.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.");
    }

    @Override // E1.InterfaceC1051j
    public final void a(C1054m c1054m) {
        int i10 = c1054m.f3139c;
        int i11 = this.f3129b;
        int iA = i10 + i11;
        int i12 = (i10 ^ iA) & (i11 ^ iA);
        C c10 = c1054m.f3137a;
        if (i12 < 0) {
            iA = c10.a();
        }
        c1054m.a(c1054m.f3139c, Math.min(iA, c10.a()));
        int i13 = c1054m.f3138b;
        int i14 = this.f3128a;
        int i15 = i13 - i14;
        if (((i14 ^ i13) & (i13 ^ i15)) < 0) {
            i15 = 0;
        }
        c1054m.a(Math.max(0, i15), c1054m.f3138b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1049h)) {
            return false;
        }
        C1049h c1049h = (C1049h) obj;
        return this.f3128a == c1049h.f3128a && this.f3129b == c1049h.f3129b;
    }

    public final int hashCode() {
        return (this.f3128a * 31) + this.f3129b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        sb2.append(this.f3128a);
        sb2.append(", lengthAfterCursor=");
        return C1366x.d(sb2, this.f3129b, ')');
    }
}
