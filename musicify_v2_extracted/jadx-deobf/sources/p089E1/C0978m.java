package p089E1;

import com.apple.android.music.library3.C12947Q0;
import p110F1.C1235a;
import p195J3.C2495e;
import p195J3.C2521r;
import p292Nj.C4130u0;
import p985z1.C25664W;
import p985z1.C25672c;

/* JADX INFO: renamed from: E1.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0978m {

    /* JADX INFO: renamed from: a */
    public final C0943C f3142a;

    /* JADX INFO: renamed from: b */
    public int f3143b;

    /* JADX INFO: renamed from: c */
    public int f3144c;

    /* JADX INFO: renamed from: d */
    public int f3145d;

    /* JADX INFO: renamed from: e */
    public int f3146e;

    public C0978m(C25672c c25672c, long j10) {
        String str = c25672c.f88265b;
        C0943C c0943c = new C0943C();
        c0943c.f3053a = str;
        c0943c.f3055c = -1;
        c0943c.f3056d = -1;
        this.f3142a = c0943c;
        this.f3143b = C25664W.m31991g(j10);
        this.f3144c = C25664W.m31990f(j10);
        this.f3145d = -1;
        this.f3146e = -1;
        int iM31991g = C25664W.m31991g(j10);
        int iM31990f = C25664W.m31990f(j10);
        String str2 = c25672c.f88265b;
        if (iM31991g < 0 || iM31991g > str2.length()) {
            StringBuilder sbM3981c = C2495e.m3981c(iM31991g, "start (", ") offset is outside of text region ");
            sbM3981c.append(str2.length());
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        if (iM31990f < 0 || iM31990f > str2.length()) {
            StringBuilder sbM3981c2 = C2495e.m3981c(iM31990f, "end (", ") offset is outside of text region ");
            sbM3981c2.append(str2.length());
            throw new IndexOutOfBoundsException(sbM3981c2.toString());
        }
        if (iM31991g > iM31990f) {
            throw new IllegalArgumentException(C2521r.m4025d(iM31991g, iM31990f, "Do not set reversed range: ", " > "));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1687a(int i10, int i11) {
        long jM6260d = C4130u0.m6260d(i10, i11);
        this.f3142a.m1647b(i10, i11, "");
        long jM16671I = C12947Q0.m16671I(C4130u0.m6260d(this.f3143b, this.f3144c), jM6260d);
        m1696j(C25664W.m31991g(jM16671I));
        m1695i(C25664W.m31990f(jM16671I));
        if (m1691e()) {
            long jM16671I2 = C12947Q0.m16671I(C4130u0.m6260d(this.f3145d, this.f3146e), jM6260d);
            if (C25664W.m31988d(jM16671I2)) {
                this.f3145d = -1;
                this.f3146e = -1;
            } else {
                this.f3145d = C25664W.m31991g(jM16671I2);
                this.f3146e = C25664W.m31990f(jM16671I2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final char m1688b(int i10) {
        C0943C c0943c = this.f3142a;
        C0980o c0980o = c0943c.f3054b;
        if (c0980o == null) {
            return c0943c.f3053a.charAt(i10);
        }
        if (i10 < c0943c.f3055c) {
            return c0943c.f3053a.charAt(i10);
        }
        int iM1697a = c0980o.f3147a - c0980o.m1697a();
        int i11 = c0943c.f3055c;
        if (i10 >= iM1697a + i11) {
            return c0943c.f3053a.charAt(i10 - ((iM1697a - c0943c.f3056d) + i11));
        }
        int i12 = i10 - i11;
        int i13 = c0980o.f3149c;
        return i12 < i13 ? c0980o.f3148b[i12] : c0980o.f3148b[(i12 - i13) + c0980o.f3150d];
    }

    /* JADX INFO: renamed from: c */
    public final C25664W m1689c() {
        if (m1691e()) {
            return new C25664W(C4130u0.m6260d(this.f3145d, this.f3146e));
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final int m1690d() {
        int i10 = this.f3143b;
        int i11 = this.f3144c;
        if (i10 == i11) {
            return i11;
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1691e() {
        return this.f3145d != -1;
    }

    /* JADX INFO: renamed from: f */
    public final void m1692f(int i10, int i11, String str) {
        C0943C c0943c = this.f3142a;
        if (i10 < 0 || i10 > c0943c.m1646a()) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "start (", ") offset is outside of text region ");
            sbM3981c.append(c0943c.m1646a());
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        if (i11 < 0 || i11 > c0943c.m1646a()) {
            StringBuilder sbM3981c2 = C2495e.m3981c(i11, "end (", ") offset is outside of text region ");
            sbM3981c2.append(c0943c.m1646a());
            throw new IndexOutOfBoundsException(sbM3981c2.toString());
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(C2521r.m4025d(i10, i11, "Do not set reversed range: ", " > "));
        }
        c0943c.m1647b(i10, i11, str);
        m1696j(str.length() + i10);
        m1695i(str.length() + i10);
        this.f3145d = -1;
        this.f3146e = -1;
    }

    /* JADX INFO: renamed from: g */
    public final void m1693g(int i10, int i11) {
        C0943C c0943c = this.f3142a;
        if (i10 < 0 || i10 > c0943c.m1646a()) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "start (", ") offset is outside of text region ");
            sbM3981c.append(c0943c.m1646a());
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        if (i11 < 0 || i11 > c0943c.m1646a()) {
            StringBuilder sbM3981c2 = C2495e.m3981c(i11, "end (", ") offset is outside of text region ");
            sbM3981c2.append(c0943c.m1646a());
            throw new IndexOutOfBoundsException(sbM3981c2.toString());
        }
        if (i10 >= i11) {
            throw new IllegalArgumentException(C2521r.m4025d(i10, i11, "Do not set reversed or empty range: ", " > "));
        }
        this.f3145d = i10;
        this.f3146e = i11;
    }

    /* JADX INFO: renamed from: h */
    public final void m1694h(int i10, int i11) {
        C0943C c0943c = this.f3142a;
        if (i10 < 0 || i10 > c0943c.m1646a()) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "start (", ") offset is outside of text region ");
            sbM3981c.append(c0943c.m1646a());
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        if (i11 < 0 || i11 > c0943c.m1646a()) {
            StringBuilder sbM3981c2 = C2495e.m3981c(i11, "end (", ") offset is outside of text region ");
            sbM3981c2.append(c0943c.m1646a());
            throw new IndexOutOfBoundsException(sbM3981c2.toString());
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(C2521r.m4025d(i10, i11, "Do not set reversed range: ", " > "));
        }
        m1696j(i10);
        m1695i(i11);
    }

    /* JADX INFO: renamed from: i */
    public final void m1695i(int i10) {
        if (!(i10 >= 0)) {
            C1235a.m2146a("Cannot set selectionEnd to a negative value: " + i10);
        }
        this.f3144c = i10;
    }

    /* JADX INFO: renamed from: j */
    public final void m1696j(int i10) {
        if (!(i10 >= 0)) {
            C1235a.m2146a("Cannot set selectionStart to a negative value: " + i10);
        }
        this.f3143b = i10;
    }

    public final String toString() {
        return this.f3142a.toString();
    }
}
