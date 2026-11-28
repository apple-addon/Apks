package p961xk;

import bi.C10080s;
import bi.C10083v;
import java.io.EOFException;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p118F9.C1357c;
import p939wk.C24742f;
import p939wk.C24745i;
import p939wk.C24762z;

/* JADX INFO: renamed from: xk.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25209c {

    /* JADX INFO: renamed from: a */
    public static final C24745i f86003a;

    /* JADX INFO: renamed from: b */
    public static final C24745i f86004b;

    /* JADX INFO: renamed from: c */
    public static final C24745i f86005c;

    /* JADX INFO: renamed from: d */
    public static final C24745i f86006d;

    /* JADX INFO: renamed from: e */
    public static final C24745i f86007e;

    static {
        C24745i c24745i = C24745i.f84261d;
        f86003a = C24745i.a.m30820c("/");
        f86004b = C24745i.a.m30820c("\\");
        f86005c = C24745i.a.m30820c("/\\");
        f86006d = C24745i.a.m30820c(".");
        f86007e = C24745i.a.m30820c("..");
    }

    /* JADX INFO: renamed from: a */
    public static final int m31315a(C24762z c24762z) {
        if (c24762z.f84301a.mo30760n() != 0) {
            C24745i c24745i = c24762z.f84301a;
            if (c24745i.mo30764s(0) != 47) {
                if (c24745i.mo30764s(0) == 92) {
                    if (c24745i.mo30760n() > 2 && c24745i.mo30764s(1) == 92) {
                        C24745i other = f86004b;
                        C19981l.m26525g(other, "other");
                        int iMo30762p = c24745i.mo30762p(2, other.f84262a);
                        return iMo30762p == -1 ? c24745i.mo30760n() : iMo30762p;
                    }
                } else if (c24745i.mo30760n() > 2 && c24745i.mo30764s(1) == 58 && c24745i.mo30764s(2) == 92) {
                    char cMo30764s = (char) c24745i.mo30764s(0);
                    if ('a' <= cMo30764s && cMo30764s < '{') {
                        return 3;
                    }
                    if ('A' <= cMo30764s && cMo30764s < '[') {
                        return 3;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static final C24762z m31316b(C24762z c24762z, C24762z child, boolean z10) {
        C19981l.m26525g(c24762z, "<this>");
        C19981l.m26525g(child, "child");
        if (m31315a(child) != -1 || child.m30847q() != null) {
            return child;
        }
        C24745i c24745iM31317c = m31317c(c24762z);
        if (c24745iM31317c == null && (c24745iM31317c = m31317c(child)) == null) {
            c24745iM31317c = m31320f(C24762z.f84300b);
        }
        C24742f c24742f = new C24742f();
        c24742f.m30794e0(c24762z.f84301a);
        if (c24742f.f84259b > 0) {
            c24742f.m30794e0(c24745iM31317c);
        }
        c24742f.m30794e0(child.f84301a);
        return m31318d(c24742f, z10);
    }

    /* JADX INFO: renamed from: c */
    public static final C24745i m31317c(C24762z c24762z) {
        C24745i c24745i = c24762z.f84301a;
        C24745i c24745i2 = f86003a;
        if (C24745i.m30813q(c24745i, c24745i2) != -1) {
            return c24745i2;
        }
        C24745i c24745i3 = f86004b;
        if (C24745i.m30813q(c24762z.f84301a, c24745i3) != -1) {
            return c24745i3;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:83:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0119  */
    /* JADX WARN: Code duplicated, block: B:88:0x012e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0110 A[EDGE_INSN: B:98:0x0110->B:81:0x0110 BREAK  A[LOOP:1: B:53:0x00ab->B:112:0x00ab], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00fe A[SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final C24762z m31318d(C24742f c24742f, boolean z10) throws EOFException {
        C24745i c24745i;
        long j10;
        char cM30797i;
        boolean z11;
        ArrayList arrayList;
        boolean zM30796h;
        C24745i c24745i2;
        int size;
        int i10;
        long jM30798j;
        C24745i c24745iM30803o;
        C24745i c24745i3;
        C24742f c24742f2 = new C24742f();
        C24745i c24745iM31319e = null;
        int i11 = 0;
        while (true) {
            if (!c24742f.m30799k(f86003a)) {
                c24745i = f86004b;
                if (!c24742f.m30799k(c24745i)) {
                    break;
                }
            }
            byte bM30801m = c24742f.m30801m();
            if (c24745iM31319e == null) {
                c24745iM31319e = m31319e(bM30801m);
            }
            i11++;
        }
        boolean z12 = i11 >= 2 && C19981l.m26521c(c24745iM31319e, c24745i);
        C24745i c24745i4 = f86005c;
        if (z12) {
            C19981l.m26522d(c24745iM31319e);
            c24742f2.m30794e0(c24745iM31319e);
            c24742f2.m30794e0(c24745iM31319e);
        } else {
            if (i11 <= 0) {
                long jM30798j2 = c24742f.m30798j(c24745i4);
                if (c24745iM31319e == null) {
                    c24745iM31319e = jM30798j2 == -1 ? m31320f(C24762z.f84300b) : m31319e(c24742f.m30797i(jM30798j2));
                }
                if (C19981l.m26521c(c24745iM31319e, c24745i) && c24742f.f84259b >= 2) {
                    j10 = -1;
                    if (c24742f.m30797i(1L) == 58 && (('a' <= (cM30797i = (char) c24742f.m30797i(0L)) && cM30797i < '{') || ('A' <= cM30797i && cM30797i < '['))) {
                        if (jM30798j2 == 2) {
                            c24742f2.mo10959a0(c24742f, 3L);
                        } else {
                            c24742f2.mo10959a0(c24742f, 2L);
                        }
                    }
                }
                if (c24742f2.f84259b > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                arrayList = new ArrayList();
                while (true) {
                    zM30796h = c24742f.m30796h();
                    c24745i2 = f86006d;
                    if (!zM30796h) {
                        break;
                    }
                    jM30798j = c24742f.m30798j(c24745i4);
                    if (jM30798j == j10) {
                        c24745iM30803o = c24742f.m30803o(c24742f.f84259b);
                    } else {
                        c24745iM30803o = c24742f.m30803o(jM30798j);
                        c24742f.m30801m();
                    }
                    c24745i3 = f86007e;
                    if (C19981l.m26521c(c24745iM30803o, c24745i3)) {
                        if (z11 || !arrayList.isEmpty()) {
                            if (z10 || (!z11 && (arrayList.isEmpty() || C19981l.m26521c(C10083v.m14456l0(arrayList), c24745i3)))) {
                                arrayList.add(c24745iM30803o);
                            } else if (!z12 || arrayList.size() != 1) {
                                C10080s.m14410N(arrayList);
                            }
                        }
                    } else if (C19981l.m26521c(c24745iM30803o, c24745i2) && !C19981l.m26521c(c24745iM30803o, C24745i.f84261d)) {
                        arrayList.add(c24745iM30803o);
                    }
                }
                size = arrayList.size();
                for (i10 = 0; i10 < size; i10++) {
                    if (i10 > 0) {
                        c24742f2.m30794e0(c24745iM31319e);
                    }
                    c24742f2.m30794e0((C24745i) arrayList.get(i10));
                }
                if (c24742f2.f84259b == 0) {
                    c24742f2.m30794e0(c24745i2);
                }
                return new C24762z(c24742f2.m30803o(c24742f2.f84259b));
            }
            C19981l.m26522d(c24745iM31319e);
            c24742f2.m30794e0(c24745iM31319e);
        }
        j10 = -1;
        if (c24742f2.f84259b > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        arrayList = new ArrayList();
        while (true) {
            zM30796h = c24742f.m30796h();
            c24745i2 = f86006d;
            if (!zM30796h) {
                break;
                break;
            }
            jM30798j = c24742f.m30798j(c24745i4);
            if (jM30798j == j10) {
                c24745iM30803o = c24742f.m30803o(c24742f.f84259b);
            } else {
                c24745iM30803o = c24742f.m30803o(jM30798j);
                c24742f.m30801m();
            }
            c24745i3 = f86007e;
            if (C19981l.m26521c(c24745iM30803o, c24745i3)) {
                if (z11) {
                }
                if (z10) {
                }
                arrayList.add(c24745iM30803o);
            } else if (C19981l.m26521c(c24745iM30803o, c24745i2)) {
            }
        }
        size = arrayList.size();
        while (i10 < size) {
            if (i10 > 0) {
                c24742f2.m30794e0(c24745iM31319e);
            }
            c24742f2.m30794e0((C24745i) arrayList.get(i10));
        }
        if (c24742f2.f84259b == 0) {
            c24742f2.m30794e0(c24745i2);
        }
        return new C24762z(c24742f2.m30803o(c24742f2.f84259b));
    }

    /* JADX INFO: renamed from: e */
    public static final C24745i m31319e(byte b10) {
        if (b10 == 47) {
            return f86003a;
        }
        if (b10 == 92) {
            return f86004b;
        }
        throw new IllegalArgumentException(C1357c.m2282a(b10, "not a directory separator: "));
    }

    /* JADX INFO: renamed from: f */
    public static final C24745i m31320f(String str) {
        if (C19981l.m26521c(str, "/")) {
            return f86003a;
        }
        if (C19981l.m26521c(str, "\\")) {
            return f86004b;
        }
        throw new IllegalArgumentException(C0001b.m5e("not a directory separator: ", str));
    }
}
