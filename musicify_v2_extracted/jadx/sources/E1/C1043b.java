package E1;

import J3.C1366x;
import p507z1.C7015c;

/* JADX INFO: renamed from: E1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1043b implements InterfaceC1051j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C7015c f3107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3108b;

    public C1043b(C7015c c7015c, int i10) {
        this.f3107a = c7015c;
        this.f3108b = i10;
    }

    @Override // E1.InterfaceC1051j
    public final void a(C1054m c1054m) {
        boolean zE = c1054m.e();
        C7015c c7015c = this.f3107a;
        if (zE) {
            c1054m.f(c1054m.f3140d, c1054m.f3141e, c7015c.f86347b);
        } else {
            c1054m.f(c1054m.f3138b, c1054m.f3139c, c7015c.f86347b);
        }
        int iD = c1054m.d();
        int i10 = this.f3108b;
        int iH = p425ui.j.h(i10 > 0 ? (iD + i10) - 1 : (iD + i10) - c7015c.f86347b.length(), 0, c1054m.f3137a.a());
        c1054m.h(iH, iH);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1043b)) {
            return false;
        }
        C1043b c1043b = (C1043b) obj;
        return kotlin.jvm.internal.l.c(this.f3107a.f86347b, c1043b.f3107a.f86347b) && this.f3108b == c1043b.f3108b;
    }

    public final int hashCode() {
        return (this.f3107a.f86347b.hashCode() * 31) + this.f3108b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CommitTextCommand(text='");
        sb2.append(this.f3107a.f86347b);
        sb2.append("', newCursorPosition=");
        return C1366x.d(sb2, this.f3108b, ')');
    }

    public C1043b(String str, int i10) {
        this(new C7015c(str), i10);
    }
}
