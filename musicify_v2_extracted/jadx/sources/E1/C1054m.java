package E1;

import J3.C1334e;
import Nj.C1727u0;
import com.apple.android.music.library3.Q0;
import p507z1.C7015c;

/* JADX INFO: renamed from: E1.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1054m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f3137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3141e;

    public C1054m(C7015c c7015c, long j10) {
        String str = c7015c.f86347b;
        C c10 = new C();
        c10.f3050a = str;
        c10.f3052c = -1;
        c10.f3053d = -1;
        this.f3137a = c10;
        this.f3138b = p507z1.W.g(j10);
        this.f3139c = p507z1.W.f(j10);
        this.f3140d = -1;
        this.f3141e = -1;
        int iG = p507z1.W.g(j10);
        int iF = p507z1.W.f(j10);
        String str2 = c7015c.f86347b;
        if (iG < 0 || iG > str2.length()) {
            StringBuilder sbC = C1334e.c(iG, "start (", ") offset is outside of text region ");
            sbC.append(str2.length());
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        if (iF < 0 || iF > str2.length()) {
            StringBuilder sbC2 = C1334e.c(iF, "end (", ") offset is outside of text region ");
            sbC2.append(str2.length());
            throw new IndexOutOfBoundsException(sbC2.toString());
        }
        if (iG > iF) {
            throw new IllegalArgumentException(J3.r.d(iG, iF, "Do not set reversed range: ", " > "));
        }
    }

    public final void a(int i10, int i11) {
        long jD = C1727u0.d(i10, i11);
        this.f3137a.b(i10, i11, "");
        long jI = Q0.I(C1727u0.d(this.f3138b, this.f3139c), jD);
        j(p507z1.W.g(jI));
        i(p507z1.W.f(jI));
        if (e()) {
            long jI2 = Q0.I(C1727u0.d(this.f3140d, this.f3141e), jD);
            if (p507z1.W.d(jI2)) {
                this.f3140d = -1;
                this.f3141e = -1;
            } else {
                this.f3140d = p507z1.W.g(jI2);
                this.f3141e = p507z1.W.f(jI2);
            }
        }
    }

    public final char b(int i10) {
        C c10 = this.f3137a;
        C1056o c1056o = c10.f3051b;
        if (c1056o == null) {
            return c10.f3050a.charAt(i10);
        }
        if (i10 < c10.f3052c) {
            return c10.f3050a.charAt(i10);
        }
        int iA = c1056o.f3142a - c1056o.a();
        int i11 = c10.f3052c;
        if (i10 >= iA + i11) {
            return c10.f3050a.charAt(i10 - ((iA - c10.f3053d) + i11));
        }
        int i12 = i10 - i11;
        int i13 = c1056o.f3144c;
        return i12 < i13 ? c1056o.f3143b[i12] : c1056o.f3143b[(i12 - i13) + c1056o.f3145d];
    }

    public final p507z1.W c() {
        if (e()) {
            return new p507z1.W(C1727u0.d(this.f3140d, this.f3141e));
        }
        return null;
    }

    public final int d() {
        int i10 = this.f3138b;
        int i11 = this.f3139c;
        if (i10 == i11) {
            return i11;
        }
        return -1;
    }

    public final boolean e() {
        return this.f3140d != -1;
    }

    public final void f(int i10, int i11, String str) {
        C c10 = this.f3137a;
        if (i10 < 0 || i10 > c10.a()) {
            StringBuilder sbC = C1334e.c(i10, "start (", ") offset is outside of text region ");
            sbC.append(c10.a());
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        if (i11 < 0 || i11 > c10.a()) {
            StringBuilder sbC2 = C1334e.c(i11, "end (", ") offset is outside of text region ");
            sbC2.append(c10.a());
            throw new IndexOutOfBoundsException(sbC2.toString());
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(J3.r.d(i10, i11, "Do not set reversed range: ", " > "));
        }
        c10.b(i10, i11, str);
        j(str.length() + i10);
        i(str.length() + i10);
        this.f3140d = -1;
        this.f3141e = -1;
    }

    public final void g(int i10, int i11) {
        C c10 = this.f3137a;
        if (i10 < 0 || i10 > c10.a()) {
            StringBuilder sbC = C1334e.c(i10, "start (", ") offset is outside of text region ");
            sbC.append(c10.a());
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        if (i11 < 0 || i11 > c10.a()) {
            StringBuilder sbC2 = C1334e.c(i11, "end (", ") offset is outside of text region ");
            sbC2.append(c10.a());
            throw new IndexOutOfBoundsException(sbC2.toString());
        }
        if (i10 >= i11) {
            throw new IllegalArgumentException(J3.r.d(i10, i11, "Do not set reversed or empty range: ", " > "));
        }
        this.f3140d = i10;
        this.f3141e = i11;
    }

    public final void h(int i10, int i11) {
        C c10 = this.f3137a;
        if (i10 < 0 || i10 > c10.a()) {
            StringBuilder sbC = C1334e.c(i10, "start (", ") offset is outside of text region ");
            sbC.append(c10.a());
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        if (i11 < 0 || i11 > c10.a()) {
            StringBuilder sbC2 = C1334e.c(i11, "end (", ") offset is outside of text region ");
            sbC2.append(c10.a());
            throw new IndexOutOfBoundsException(sbC2.toString());
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(J3.r.d(i10, i11, "Do not set reversed range: ", " > "));
        }
        j(i10);
        i(i11);
    }

    public final void i(int i10) {
        if (!(i10 >= 0)) {
            F1.a.a("Cannot set selectionEnd to a negative value: " + i10);
        }
        this.f3139c = i10;
    }

    public final void j(int i10) {
        if (!(i10 >= 0)) {
            F1.a.a("Cannot set selectionStart to a negative value: " + i10);
        }
        this.f3138b = i10;
    }

    public final String toString() {
        return this.f3137a.toString();
    }
}
