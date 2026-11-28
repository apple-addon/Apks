package p558b0;

import kotlin.jvm.internal.C19981l;
import p089E1.C0981p;
import p089E1.C0982q;
import p089E1.C0985t;
import p089E1.C0986u;
import p131G1.C1483c;
import p170I.C2084W;

/* JADX INFO: renamed from: b0.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9638T0 {

    /* JADX INFO: renamed from: g */
    public static final C9638T0 f34896g;

    /* JADX INFO: renamed from: a */
    public final int f34897a;

    /* JADX INFO: renamed from: b */
    public final Boolean f34898b;

    /* JADX INFO: renamed from: c */
    public final int f34899c;

    /* JADX INFO: renamed from: d */
    public final int f34900d;

    /* JADX INFO: renamed from: e */
    public final Boolean f34901e;

    /* JADX INFO: renamed from: f */
    public final C1483c f34902f;

    static {
        int i10 = 0;
        f34896g = new C9638T0(i10, i10, i10, 127);
    }

    public C9638T0(int i10, Boolean bool, int i11, int i12, Boolean bool2, C1483c c1483c) {
        this.f34897a = i10;
        this.f34898b = bool;
        this.f34899c = i11;
        this.f34900d = i12;
        this.f34901e = bool2;
        this.f34902f = c1483c;
    }

    /* JADX INFO: renamed from: a */
    public final int m13995a() {
        int i10 = this.f34900d;
        C0981p c0981p = new C0981p(i10);
        if (i10 == -1) {
            c0981p = null;
        }
        if (c0981p != null) {
            return c0981p.f3151a;
        }
        return 1;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m13996b() {
        return this.f34897a == -1 && this.f34898b == null && this.f34899c == 0 && this.f34900d == -1 && this.f34901e == null && this.f34902f == null;
    }

    /* JADX INFO: renamed from: c */
    public final C0982q m13997c(boolean z10) {
        int i10 = this.f34897a;
        C0985t c0985t = new C0985t(i10);
        if (i10 == -1) {
            c0985t = null;
        }
        int i11 = c0985t != null ? c0985t.f3163a : 0;
        Boolean bool = this.f34898b;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        int i12 = this.f34899c;
        C0986u c0986u = i12 != 0 ? new C0986u(i12) : null;
        int i13 = c0986u != null ? c0986u.f3164a : 1;
        int iM13995a = m13995a();
        C1483c c1483c = this.f34902f;
        if (c1483c == null) {
            c1483c = C1483c.f4557c;
        }
        return new C0982q(z10, i11, zBooleanValue, i13, iM13995a, c1483c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9638T0)) {
            return false;
        }
        C9638T0 c9638t0 = (C9638T0) obj;
        if (this.f34897a != c9638t0.f34897a || !C19981l.m26521c(this.f34898b, c9638t0.f34898b)) {
            return false;
        }
        if (this.f34899c == c9638t0.f34899c) {
            if (this.f34900d == c9638t0.f34900d) {
                c9638t0.getClass();
                return C19981l.m26521c(this.f34901e, c9638t0.f34901e) && C19981l.m26521c(this.f34902f, c9638t0.f34902f);
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f34897a) * 31;
        Boolean bool = this.f34898b;
        int iM3470a = C2084W.m3470a(this.f34900d, C2084W.m3470a(this.f34899c, (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 961);
        Boolean bool2 = this.f34901e;
        int iHashCode2 = (iM3470a + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        C1483c c1483c = this.f34902f;
        return iHashCode2 + (c1483c != null ? c1483c.f4558a.hashCode() : 0);
    }

    public final String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) C0985t.m1706a(this.f34897a)) + ", autoCorrectEnabled=" + this.f34898b + ", keyboardType=" + ((Object) C0986u.m1707a(this.f34899c)) + ", imeAction=" + ((Object) C0981p.m1698a(this.f34900d)) + ", platformImeOptions=nullshowKeyboardOnFocus=" + this.f34901e + ", hintLocales=" + this.f34902f + ')';
    }

    public /* synthetic */ C9638T0(int i10, int i11, int i12, int i13) {
        this((i13 & 1) != 0 ? -1 : i10, (i13 & 2) != 0 ? null : Boolean.FALSE, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? -1 : i12, null, null);
    }
}
