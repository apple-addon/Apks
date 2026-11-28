package E1;

import Nj.C1727u0;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final L0.u f3070d = new L0.u(new J(), new K(0));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C7015c f3071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p507z1.W f3073c;

    public L(C7015c c7015c, long j10, p507z1.W w) {
        this.f3071a = c7015c;
        this.f3072b = C1727u0.h(c7015c.f86347b.length(), j10);
        this.f3073c = w != null ? new p507z1.W(C1727u0.h(c7015c.f86347b.length(), w.f86329a)) : null;
    }

    public static L a(L l, C7015c c7015c, long j10, int i10) {
        if ((i10 & 1) != 0) {
            c7015c = l.f3071a;
        }
        if ((i10 & 2) != 0) {
            j10 = l.f3072b;
        }
        p507z1.W w = (i10 & 4) != 0 ? l.f3073c : null;
        l.getClass();
        return new L(c7015c, j10, w);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l = (L) obj;
        return p507z1.W.c(this.f3072b, l.f3072b) && kotlin.jvm.internal.l.c(this.f3073c, l.f3073c) && kotlin.jvm.internal.l.c(this.f3071a, l.f3071a);
    }

    public final int hashCode() {
        int iHashCode = this.f3071a.hashCode() * 31;
        int i10 = p507z1.W.f86328c;
        int iB = F9.h.b(iHashCode, 31, this.f3072b);
        p507z1.W w = this.f3073c;
        return iB + (w != null ? Long.hashCode(w.f86329a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.f3071a) + "', selection=" + ((Object) p507z1.W.i(this.f3072b)) + ", composition=" + this.f3073c + ')';
    }

    public L(int i10, long j10, String str) {
        this(new C7015c((i10 & 1) != 0 ? "" : str), (i10 & 2) != 0 ? p507z1.W.f86327b : j10, (p507z1.W) null);
    }
}
