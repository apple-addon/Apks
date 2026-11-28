package xk;

import java.io.EOFException;
import java.util.ArrayList;
import p042bi.s;
import p042bi.v;
import wk.C6716f;
import wk.C6719i;
import wk.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C6719i f84141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C6719i f84142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C6719i f84143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C6719i f84144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C6719i f84145e;

    static {
        C6719i c6719i = C6719i.f82416d;
        f84141a = C6719i.a.c("/");
        f84142b = C6719i.a.c("\\");
        f84143c = C6719i.a.c("/\\");
        f84144d = C6719i.a.c(".");
        f84145e = C6719i.a.c("..");
    }

    public static final int a(z zVar) {
        if (zVar.f82456a.n() != 0) {
            C6719i c6719i = zVar.f82456a;
            if (c6719i.s(0) != 47) {
                if (c6719i.s(0) == 92) {
                    if (c6719i.n() > 2 && c6719i.s(1) == 92) {
                        C6719i other = f84142b;
                        kotlin.jvm.internal.l.g(other, "other");
                        int iP = c6719i.p(2, other.f82417a);
                        return iP == -1 ? c6719i.n() : iP;
                    }
                } else if (c6719i.n() > 2 && c6719i.s(1) == 58 && c6719i.s(2) == 92) {
                    char cS = (char) c6719i.s(0);
                    if ('a' <= cS && cS < '{') {
                        return 3;
                    }
                    if ('A' <= cS && cS < '[') {
                        return 3;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    public static final z b(z zVar, z child, boolean z10) {
        kotlin.jvm.internal.l.g(zVar, "<this>");
        kotlin.jvm.internal.l.g(child, "child");
        if (a(child) != -1 || child.q() != null) {
            return child;
        }
        C6719i c6719iC = c(zVar);
        if (c6719iC == null && (c6719iC = c(child)) == null) {
            c6719iC = f(z.f82455b);
        }
        C6716f c6716f = new C6716f();
        c6716f.e0(zVar.f82456a);
        if (c6716f.f82414b > 0) {
            c6716f.e0(c6719iC);
        }
        c6716f.e0(child.f82456a);
        return d(c6716f, z10);
    }

    public static final C6719i c(z zVar) {
        C6719i c6719i = zVar.f82456a;
        C6719i c6719i2 = f84141a;
        if (C6719i.q(c6719i, c6719i2) != -1) {
            return c6719i2;
        }
        C6719i c6719i3 = f84142b;
        if (C6719i.q(zVar.f82456a, c6719i3) != -1) {
            return c6719i3;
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
    public static final z d(C6716f c6716f, boolean z10) throws EOFException {
        C6719i c6719i;
        long j10;
        char cI;
        boolean z11;
        ArrayList arrayList;
        boolean zH;
        C6719i c6719i2;
        int size;
        int i10;
        long j11;
        C6719i c6719iO;
        C6719i c6719i3;
        C6716f c6716f2 = new C6716f();
        C6719i c6719iE = null;
        int i11 = 0;
        while (true) {
            if (!c6716f.k(f84141a)) {
                c6719i = f84142b;
                if (!c6716f.k(c6719i)) {
                    break;
                }
            }
            byte bM = c6716f.m();
            if (c6719iE == null) {
                c6719iE = e(bM);
            }
            i11++;
        }
        boolean z12 = i11 >= 2 && kotlin.jvm.internal.l.c(c6719iE, c6719i);
        C6719i c6719i4 = f84143c;
        if (z12) {
            kotlin.jvm.internal.l.d(c6719iE);
            c6716f2.e0(c6719iE);
            c6716f2.e0(c6719iE);
        } else {
            if (i11 <= 0) {
                long j12 = c6716f.j(c6719i4);
                if (c6719iE == null) {
                    c6719iE = j12 == -1 ? f(z.f82455b) : e(c6716f.i(j12));
                }
                if (kotlin.jvm.internal.l.c(c6719iE, c6719i) && c6716f.f82414b >= 2) {
                    j10 = -1;
                    if (c6716f.i(1L) == 58 && (('a' <= (cI = (char) c6716f.i(0L)) && cI < '{') || ('A' <= cI && cI < '['))) {
                        if (j12 == 2) {
                            c6716f2.a0(c6716f, 3L);
                        } else {
                            c6716f2.a0(c6716f, 2L);
                        }
                    }
                }
                if (c6716f2.f82414b > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                arrayList = new ArrayList();
                while (true) {
                    zH = c6716f.h();
                    c6719i2 = f84144d;
                    if (!zH) {
                        break;
                    }
                    j11 = c6716f.j(c6719i4);
                    if (j11 == j10) {
                        c6719iO = c6716f.o(c6716f.f82414b);
                    } else {
                        c6719iO = c6716f.o(j11);
                        c6716f.m();
                    }
                    c6719i3 = f84145e;
                    if (kotlin.jvm.internal.l.c(c6719iO, c6719i3)) {
                        if (z11 || !arrayList.isEmpty()) {
                            if (z10 || (!z11 && (arrayList.isEmpty() || kotlin.jvm.internal.l.c(v.l0(arrayList), c6719i3)))) {
                                arrayList.add(c6719iO);
                            } else if (!z12 || arrayList.size() != 1) {
                                s.N(arrayList);
                            }
                        }
                    } else if (kotlin.jvm.internal.l.c(c6719iO, c6719i2) && !kotlin.jvm.internal.l.c(c6719iO, C6719i.f82416d)) {
                        arrayList.add(c6719iO);
                    }
                }
                size = arrayList.size();
                for (i10 = 0; i10 < size; i10++) {
                    if (i10 > 0) {
                        c6716f2.e0(c6719iE);
                    }
                    c6716f2.e0((C6719i) arrayList.get(i10));
                }
                if (c6716f2.f82414b == 0) {
                    c6716f2.e0(c6719i2);
                }
                return new z(c6716f2.o(c6716f2.f82414b));
            }
            kotlin.jvm.internal.l.d(c6719iE);
            c6716f2.e0(c6719iE);
        }
        j10 = -1;
        if (c6716f2.f82414b > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        arrayList = new ArrayList();
        while (true) {
            zH = c6716f.h();
            c6719i2 = f84144d;
            if (!zH) {
                break;
                break;
            }
            j11 = c6716f.j(c6719i4);
            if (j11 == j10) {
                c6719iO = c6716f.o(c6716f.f82414b);
            } else {
                c6719iO = c6716f.o(j11);
                c6716f.m();
            }
            c6719i3 = f84145e;
            if (kotlin.jvm.internal.l.c(c6719iO, c6719i3)) {
                if (z11) {
                }
                if (z10) {
                }
                arrayList.add(c6719iO);
            } else if (kotlin.jvm.internal.l.c(c6719iO, c6719i2)) {
            }
        }
        size = arrayList.size();
        while (i10 < size) {
            if (i10 > 0) {
                c6716f2.e0(c6719iE);
            }
            c6716f2.e0((C6719i) arrayList.get(i10));
        }
        if (c6716f2.f82414b == 0) {
            c6716f2.e0(c6719i2);
        }
        return new z(c6716f2.o(c6716f2.f82414b));
    }

    public static final C6719i e(byte b10) {
        if (b10 == 47) {
            return f84141a;
        }
        if (b10 == 92) {
            return f84142b;
        }
        throw new IllegalArgumentException(F9.c.a(b10, "not a directory separator: "));
    }

    public static final C6719i f(String str) {
        if (kotlin.jvm.internal.l.c(str, "/")) {
            return f84141a;
        }
        if (kotlin.jvm.internal.l.c(str, "\\")) {
            return f84142b;
        }
        throw new IllegalArgumentException(A.b.e("not a directory separator: ", str));
    }
}
