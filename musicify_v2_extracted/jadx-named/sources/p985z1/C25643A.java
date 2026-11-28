package p985z1;

import p110F1.C1235a;
import p118F9.C1362h;
import p295O1.C4302p;
import p295O1.C4304r;

/* JADX INFO: renamed from: z1.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25643A {

    /* JADX INFO: renamed from: a */
    public final long f88147a;

    /* JADX INFO: renamed from: b */
    public final long f88148b;

    /* JADX INFO: renamed from: c */
    public final int f88149c;

    public C25643A(int i10, long j10, long j11) {
        this.f88147a = j10;
        this.f88148b = j11;
        this.f88149c = i10;
        C4304r[] c4304rArr = C4302p.f14591b;
        if ((j10 & 1095216660480L) == 0) {
            C1235a.m2146a("width cannot be TextUnit.Unspecified");
        }
        if ((1095216660480L & j11) == 0) {
            C1235a.m2146a("height cannot be TextUnit.Unspecified");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25643A)) {
            return false;
        }
        C25643A c25643a = (C25643A) obj;
        return C4302p.m6498a(this.f88147a, c25643a.f88147a) && C4302p.m6498a(this.f88148b, c25643a.f88148b) && this.f88149c == c25643a.f88149c;
    }

    public final int hashCode() {
        C4304r[] c4304rArr = C4302p.f14591b;
        return Integer.hashCode(this.f88149c) + C1362h.m2292b(Long.hashCode(this.f88147a) * 31, 31, this.f88148b);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Placeholder(width=");
        sb2.append((Object) C4302p.m6502e(this.f88147a));
        sb2.append(", height=");
        sb2.append((Object) C4302p.m6502e(this.f88148b));
        sb2.append(", placeholderVerticalAlign=");
        int i10 = this.f88149c;
        if (i10 == 1) {
            str = "AboveBaseline";
        } else if (i10 == 2) {
            str = "Top";
        } else if (i10 == 3) {
            str = "Bottom";
        } else if (i10 == 4) {
            str = "Center";
        } else if (i10 == 5) {
            str = "TextTop";
        } else if (i10 == 6) {
            str = "TextBottom";
        } else {
            str = i10 == 7 ? "TextCenter" : "Invalid";
        }
        sb2.append((Object) str);
        sb2.append(')');
        return sb2.toString();
    }
}
