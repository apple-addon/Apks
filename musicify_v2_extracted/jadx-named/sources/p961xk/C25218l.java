package p961xk;

import bi.C10056H;
import bi.C10083v;
import java.io.IOException;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19963E;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p118F9.C1357c;
import p149Gj.C1708A;
import p149Gj.C1710a;
import p149Gj.C1732w;
import p803oi.InterfaceC21237p;
import p939wk.C24728C;
import p939wk.C24742f;
import p939wk.C24747k;
import p939wk.C24762z;

/* JADX INFO: renamed from: xk.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25218l {
    /* JADX INFO: renamed from: a */
    public static final LinkedHashMap m31322a(ArrayList arrayList) {
        String str = C24762z.f84300b;
        C24762z c24762zM30848a = C24762z.a.m30848a("/");
        LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(new Pair(c24762zM30848a, new C25214h(c24762zM30848a)));
        for (C25214h c25214h : C10083v.m14418E0(arrayList, new C25215i())) {
            if (((C25214h) linkedHashMapM14325t.put(c25214h.f86018a, c25214h)) == null) {
                while (true) {
                    C24762z c24762z = c25214h.f86018a;
                    C24762z c24762zM30842e = c24762z.m30842e();
                    if (c24762zM30842e == null) {
                        break;
                    }
                    C25214h c25214h2 = (C25214h) linkedHashMapM14325t.get(c24762zM30842e);
                    if (c25214h2 != null) {
                        c25214h2.f86025h.add(c24762z);
                        break;
                    }
                    C25214h c25214h3 = new C25214h(c24762zM30842e);
                    linkedHashMapM14325t.put(c24762zM30842e, c25214h3);
                    c25214h3.f86025h.add(c24762z);
                    c25214h = c25214h3;
                }
            }
        }
        return linkedHashMapM14325t;
    }

    /* JADX INFO: renamed from: b */
    public static final String m31323b(int i10) {
        C1710a.m2894h(16);
        String string = Integer.toString(i10, 16);
        C19981l.m26524f(string, "toString(...)");
        return "0x".concat(string);
    }

    /* JADX INFO: renamed from: c */
    public static final C25214h m31324c(C24728C c24728c) throws IOException {
        Long lValueOf;
        int iM30738j = c24728c.m30738j();
        if (iM30738j != 33639248) {
            throw new IOException("bad zip: expected " + m31323b(33639248) + " but was " + m31323b(iM30738j));
        }
        c24728c.m30745r(4L);
        short sM30741m = c24728c.m30741m();
        int i10 = sM30741m & 65535;
        if ((sM30741m & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + m31323b(i10));
        }
        int iM30741m = c24728c.m30741m() & 65535;
        short sM30741m2 = c24728c.m30741m();
        int i11 = sM30741m2 & 65535;
        short sM30741m3 = c24728c.m30741m();
        int i12 = sM30741m3 & 65535;
        if (i11 == -1) {
            lValueOf = null;
        } else {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.set(14, 0);
            gregorianCalendar.set(((i12 >> 9) & 127) + 1980, ((i12 >> 5) & 15) - 1, sM30741m3 & 31, (i11 >> 11) & 31, (i11 >> 5) & 63, (sM30741m2 & 31) << 1);
            lValueOf = Long.valueOf(gregorianCalendar.getTime().getTime());
        }
        Long l = lValueOf;
        c24728c.m30738j();
        C19963E c19963e = new C19963E();
        c19963e.f64586a = ((long) c24728c.m30738j()) & 4294967295L;
        C19963E c19963e2 = new C19963E();
        c19963e2.f64586a = ((long) c24728c.m30738j()) & 4294967295L;
        int iM30741m2 = c24728c.m30741m() & 65535;
        int iM30741m3 = c24728c.m30741m() & 65535;
        int iM30741m4 = c24728c.m30741m() & 65535;
        c24728c.m30745r(8L);
        C19963E c19963e3 = new C19963E();
        c19963e3.f64586a = ((long) c24728c.m30738j()) & 4294967295L;
        String strM30742n = c24728c.m30742n(iM30741m2);
        if (C1708A.m2850G(strM30742n, (char) 0)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j10 = c19963e2.f64586a == 4294967295L ? 8 : 0L;
        if (c19963e.f64586a == 4294967295L) {
            j10 += (long) 8;
        }
        if (c19963e3.f64586a == 4294967295L) {
            j10 += (long) 8;
        }
        C19960B c19960b = new C19960B();
        m31325d(c24728c, iM30741m3, new C25216j(c19960b, j10, c19963e2, c24728c, c19963e, c19963e3));
        if (j10 > 0 && !c19960b.f64583a) {
            throw new IOException("bad zip: zip64 extra required but absent");
        }
        String strM30742n2 = c24728c.m30742n(iM30741m4);
        String str = C24762z.f84300b;
        return new C25214h(C24762z.a.m30848a("/").m30844n(strM30742n), C1732w.m2979x(strM30742n, "/", false), strM30742n2, c19963e.f64586a, c19963e2.f64586a, iM30741m, l, c19963e3.f64586a);
    }

    /* JADX INFO: renamed from: d */
    public static final void m31325d(C24728C c24728c, int i10, InterfaceC21237p interfaceC21237p) throws IOException {
        long j10 = i10;
        while (j10 != 0) {
            if (j10 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iM30741m = c24728c.m30741m() & 65535;
            long jM30741m = ((long) c24728c.m30741m()) & 65535;
            long j11 = j10 - ((long) 4);
            if (j11 < jM30741m) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            c24728c.m30744p(jM30741m);
            C24742f c24742f = c24728c.f84221b;
            long j12 = c24742f.f84259b;
            interfaceC21237p.invoke(Integer.valueOf(iM30741m), Long.valueOf(jM30741m));
            long j13 = (c24742f.f84259b + jM30741m) - j12;
            if (j13 < 0) {
                throw new IOException(C1357c.m2282a(iM30741m, "unsupported zip: too many bytes processed for "));
            }
            if (j13 > 0) {
                c24742f.m30783C(j13);
            }
            j10 = j11 - jM30741m;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static final C24747k m31326e(C24728C c24728c, C24747k c24747k) throws IOException {
        C19964F c19964f = new C19964F();
        c19964f.f64587a = c24747k != null ? c24747k.f84276f : 0;
        C19964F c19964f2 = new C19964F();
        C19964F c19964f3 = new C19964F();
        int iM30738j = c24728c.m30738j();
        if (iM30738j != 67324752) {
            throw new IOException("bad zip: expected " + m31323b(67324752) + " but was " + m31323b(iM30738j));
        }
        c24728c.m30745r(2L);
        short sM30741m = c24728c.m30741m();
        int i10 = sM30741m & 65535;
        if ((sM30741m & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + m31323b(i10));
        }
        c24728c.m30745r(18L);
        long jM30741m = ((long) c24728c.m30741m()) & 65535;
        int iM30741m = c24728c.m30741m() & 65535;
        c24728c.m30745r(jM30741m);
        if (c24747k == null) {
            c24728c.m30745r(iM30741m);
            return null;
        }
        m31325d(c24728c, iM30741m, new C25217k(c24728c, c19964f, c19964f2, c19964f3));
        return new C24747k(c24747k.f84271a, c24747k.f84272b, null, c24747k.f84274d, (Long) c19964f3.f64587a, (Long) c19964f.f64587a, (Long) c19964f2.f64587a);
    }
}
