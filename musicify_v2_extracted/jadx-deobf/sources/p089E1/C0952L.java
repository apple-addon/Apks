package p089E1;

import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p234L0.C3428u;
import p292Nj.C4130u0;
import p985z1.C25664W;
import p985z1.C25672c;

/* JADX INFO: renamed from: E1.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0952L {

    /* JADX INFO: renamed from: d */
    public static final C3428u f3073d = new C3428u(new C0950J(), new C0951K(0));

    /* JADX INFO: renamed from: a */
    public final C25672c f3074a;

    /* JADX INFO: renamed from: b */
    public final long f3075b;

    /* JADX INFO: renamed from: c */
    public final C25664W f3076c;

    public C0952L(C25672c c25672c, long j10, C25664W c25664w) {
        this.f3074a = c25672c;
        this.f3075b = C4130u0.m6264h(c25672c.f88265b.length(), j10);
        this.f3076c = c25664w != null ? new C25664W(C4130u0.m6264h(c25672c.f88265b.length(), c25664w.f88247a)) : null;
    }

    /* JADX INFO: renamed from: a */
    public static C0952L m1660a(C0952L c0952l, C25672c c25672c, long j10, int i10) {
        if ((i10 & 1) != 0) {
            c25672c = c0952l.f3074a;
        }
        if ((i10 & 2) != 0) {
            j10 = c0952l.f3075b;
        }
        C25664W c25664w = (i10 & 4) != 0 ? c0952l.f3076c : null;
        c0952l.getClass();
        return new C0952L(c25672c, j10, c25664w);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0952L)) {
            return false;
        }
        C0952L c0952l = (C0952L) obj;
        return C25664W.m31987c(this.f3075b, c0952l.f3075b) && C19981l.m26521c(this.f3076c, c0952l.f3076c) && C19981l.m26521c(this.f3074a, c0952l.f3074a);
    }

    public final int hashCode() {
        int iHashCode = this.f3074a.hashCode() * 31;
        int i10 = C25664W.f88246c;
        int iM2292b = C1362h.m2292b(iHashCode, 31, this.f3075b);
        C25664W c25664w = this.f3076c;
        return iM2292b + (c25664w != null ? Long.hashCode(c25664w.f88247a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.f3074a) + "', selection=" + ((Object) C25664W.m31993i(this.f3075b)) + ", composition=" + this.f3076c + ')';
    }

    public C0952L(int i10, long j10, String str) {
        this(new C25672c((i10 & 1) != 0 ? "" : str), (i10 & 2) != 0 ? C25664W.f88245b : j10, (C25664W) null);
    }
}
