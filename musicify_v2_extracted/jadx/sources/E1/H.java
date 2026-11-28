package E1;

import J3.C1366x;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H implements InterfaceC1051j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C7015c f3065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3066b;

    public H(String str, int i10) {
        this.f3065a = new C7015c(str);
        this.f3066b = i10;
    }

    @Override // E1.InterfaceC1051j
    public final void a(C1054m c1054m) {
        boolean zE = c1054m.e();
        C7015c c7015c = this.f3065a;
        if (zE) {
            int i10 = c1054m.f3140d;
            c1054m.f(i10, c1054m.f3141e, c7015c.f86347b);
            if (c7015c.f86347b.length() > 0) {
                c1054m.g(i10, c7015c.f86347b.length() + i10);
            }
        } else {
            int i11 = c1054m.f3138b;
            c1054m.f(i11, c1054m.f3139c, c7015c.f86347b);
            if (c7015c.f86347b.length() > 0) {
                c1054m.g(i11, c7015c.f86347b.length() + i11);
            }
        }
        int iD = c1054m.d();
        int i12 = this.f3066b;
        int iH = p425ui.j.h(i12 > 0 ? (iD + i12) - 1 : (iD + i12) - c7015c.f86347b.length(), 0, c1054m.f3137a.a());
        c1054m.h(iH, iH);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h3 = (H) obj;
        return kotlin.jvm.internal.l.c(this.f3065a.f86347b, h3.f3065a.f86347b) && this.f3066b == h3.f3066b;
    }

    public final int hashCode() {
        return (this.f3065a.f86347b.hashCode() * 31) + this.f3066b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SetComposingTextCommand(text='");
        sb2.append(this.f3065a.f86347b);
        sb2.append("', newCursorPosition=");
        return C1366x.d(sb2, this.f3066b, ')');
    }
}
