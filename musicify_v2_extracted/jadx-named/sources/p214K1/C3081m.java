package p214K1;

import p295O1.C4302p;
import p295O1.C4303q;
import p295O1.C4304r;

/* JADX INFO: renamed from: K1.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3081m {

    /* JADX INFO: renamed from: c */
    public static final C3081m f9996c = new C3081m(C4303q.m6512k(0), C4303q.m6512k(0));

    /* JADX INFO: renamed from: a */
    public final long f9997a;

    /* JADX INFO: renamed from: b */
    public final long f9998b;

    public C3081m(long j10, long j11) {
        this.f9997a = j10;
        this.f9998b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3081m)) {
            return false;
        }
        C3081m c3081m = (C3081m) obj;
        return C4302p.m6498a(this.f9997a, c3081m.f9997a) && C4302p.m6498a(this.f9998b, c3081m.f9998b);
    }

    public final int hashCode() {
        C4304r[] c4304rArr = C4302p.f14591b;
        return Long.hashCode(this.f9998b) + (Long.hashCode(this.f9997a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) C4302p.m6502e(this.f9997a)) + ", restLine=" + ((Object) C4302p.m6502e(this.f9998b)) + ')';
    }
}
