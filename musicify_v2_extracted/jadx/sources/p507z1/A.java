package p507z1;

import F1.a;
import F9.h;
import O1.p;
import O1.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f86232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f86233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86234c;

    public A(int i10, long j10, long j11) {
        this.f86232a = j10;
        this.f86233b = j11;
        this.f86234c = i10;
        r[] rVarArr = p.f14408b;
        if ((j10 & 1095216660480L) == 0) {
            a.a("width cannot be TextUnit.Unspecified");
        }
        if ((1095216660480L & j11) == 0) {
            a.a("height cannot be TextUnit.Unspecified");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a10 = (A) obj;
        return p.a(this.f86232a, a10.f86232a) && p.a(this.f86233b, a10.f86233b) && this.f86234c == a10.f86234c;
    }

    public final int hashCode() {
        r[] rVarArr = p.f14408b;
        return Integer.hashCode(this.f86234c) + h.b(Long.hashCode(this.f86232a) * 31, 31, this.f86233b);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Placeholder(width=");
        sb2.append((Object) p.e(this.f86232a));
        sb2.append(", height=");
        sb2.append((Object) p.e(this.f86233b));
        sb2.append(", placeholderVerticalAlign=");
        int i10 = this.f86234c;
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
