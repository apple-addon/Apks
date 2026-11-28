package Sb;

import V0.C2558y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class X5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p507z1.X f19956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19957d;

    public X5(String text, long j10, p507z1.X style, int i10) {
        kotlin.jvm.internal.l.g(text, "text");
        kotlin.jvm.internal.l.g(style, "style");
        this.f19954a = text;
        this.f19955b = j10;
        this.f19956c = style;
        this.f19957d = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X5)) {
            return false;
        }
        X5 x10 = (X5) obj;
        return kotlin.jvm.internal.l.c(this.f19954a, x10.f19954a) && C2558y.c(this.f19955b, x10.f19955b) && kotlin.jvm.internal.l.c(this.f19956c, x10.f19956c) && this.f19957d == x10.f19957d;
    }

    public final int hashCode() {
        int iHashCode = this.f19954a.hashCode() * 31;
        int i10 = C2558y.f23312j;
        return Integer.hashCode(this.f19957d) + J3.C.c(F9.h.b(iHashCode, 31, this.f19955b), 31, this.f19956c);
    }

    public final String toString() {
        String strI = C2558y.i(this.f19955b);
        StringBuilder sb2 = new StringBuilder("TrackTextStyle(text=");
        G4.A.c(sb2, this.f19954a, ", textColor=", strI, ", style=");
        sb2.append(this.f19956c);
        sb2.append(", maxLines=");
        return G8.m.b(this.f19957d, ")", sb2);
    }
}
