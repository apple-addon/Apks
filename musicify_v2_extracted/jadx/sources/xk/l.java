package xk;

import Gj.A;
import Gj.C1149a;
import Gj.w;
import java.io.IOException;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.F;
import p042bi.H;
import p042bi.v;
import p308oi.p;
import wk.C;
import wk.C6716f;
import wk.C6721k;
import wk.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l {
    public static final LinkedHashMap a(ArrayList arrayList) {
        String str = z.f82455b;
        z zVarA = z.a.a("/");
        LinkedHashMap linkedHashMapT = H.t(new Pair(zVarA, new h(zVarA)));
        for (h hVar : v.E0(arrayList, new i())) {
            if (((h) linkedHashMapT.put(hVar.f84156a, hVar)) == null) {
                while (true) {
                    z zVar = hVar.f84156a;
                    z zVarE = zVar.e();
                    if (zVarE == null) {
                        break;
                    }
                    h hVar2 = (h) linkedHashMapT.get(zVarE);
                    if (hVar2 != null) {
                        hVar2.f84163h.add(zVar);
                        break;
                    }
                    h hVar3 = new h(zVarE);
                    linkedHashMapT.put(zVarE, hVar3);
                    hVar3.f84163h.add(zVar);
                    hVar = hVar3;
                }
            }
        }
        return linkedHashMapT;
    }

    public static final String b(int i10) {
        C1149a.h(16);
        String string = Integer.toString(i10, 16);
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return "0x".concat(string);
    }

    public static final h c(C c10) throws IOException {
        Long lValueOf;
        int iJ = c10.j();
        if (iJ != 33639248) {
            throw new IOException("bad zip: expected " + b(33639248) + " but was " + b(iJ));
        }
        c10.r(4L);
        short sM = c10.m();
        int i10 = sM & 65535;
        if ((sM & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + b(i10));
        }
        int iM = c10.m() & 65535;
        short sM2 = c10.m();
        int i11 = sM2 & 65535;
        short sM3 = c10.m();
        int i12 = sM3 & 65535;
        if (i11 == -1) {
            lValueOf = null;
        } else {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.set(14, 0);
            gregorianCalendar.set(((i12 >> 9) & 127) + 1980, ((i12 >> 5) & 15) - 1, sM3 & 31, (i11 >> 11) & 31, (i11 >> 5) & 63, (sM2 & 31) << 1);
            lValueOf = Long.valueOf(gregorianCalendar.getTime().getTime());
        }
        Long l = lValueOf;
        c10.j();
        E e10 = new E();
        e10.f62968a = ((long) c10.j()) & 4294967295L;
        E e11 = new E();
        e11.f62968a = ((long) c10.j()) & 4294967295L;
        int iM2 = c10.m() & 65535;
        int iM3 = c10.m() & 65535;
        int iM4 = c10.m() & 65535;
        c10.r(8L);
        E e12 = new E();
        e12.f62968a = ((long) c10.j()) & 4294967295L;
        String strN = c10.n(iM2);
        if (A.G(strN, (char) 0)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j10 = e11.f62968a == 4294967295L ? 8 : 0L;
        if (e10.f62968a == 4294967295L) {
            j10 += (long) 8;
        }
        if (e12.f62968a == 4294967295L) {
            j10 += (long) 8;
        }
        B b10 = new B();
        d(c10, iM3, new j(b10, j10, e11, c10, e10, e12));
        if (j10 > 0 && !b10.f62965a) {
            throw new IOException("bad zip: zip64 extra required but absent");
        }
        String strN2 = c10.n(iM4);
        String str = z.f82455b;
        return new h(z.a.a("/").n(strN), w.x(strN, "/", false), strN2, e10.f62968a, e11.f62968a, iM, l, e12.f62968a);
    }

    public static final void d(C c10, int i10, p pVar) throws IOException {
        long j10 = i10;
        while (j10 != 0) {
            if (j10 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iM = c10.m() & 65535;
            long jM = ((long) c10.m()) & 65535;
            long j11 = j10 - ((long) 4);
            if (j11 < jM) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            c10.p(jM);
            C6716f c6716f = c10.f82377b;
            long j12 = c6716f.f82414b;
            pVar.invoke(Integer.valueOf(iM), Long.valueOf(jM));
            long j13 = (c6716f.f82414b + jM) - j12;
            if (j13 < 0) {
                throw new IOException(F9.c.a(iM, "unsupported zip: too many bytes processed for "));
            }
            if (j13 > 0) {
                c6716f.C(j13);
            }
            j10 = j11 - jM;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C6721k e(C c10, C6721k c6721k) throws IOException {
        F f10 = new F();
        f10.f62969a = c6721k != null ? c6721k.f82431f : 0;
        F f11 = new F();
        F f12 = new F();
        int iJ = c10.j();
        if (iJ != 67324752) {
            throw new IOException("bad zip: expected " + b(67324752) + " but was " + b(iJ));
        }
        c10.r(2L);
        short sM = c10.m();
        int i10 = sM & 65535;
        if ((sM & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + b(i10));
        }
        c10.r(18L);
        long jM = ((long) c10.m()) & 65535;
        int iM = c10.m() & 65535;
        c10.r(jM);
        if (c6721k == null) {
            c10.r(iM);
            return null;
        }
        d(c10, iM, new k(c10, f10, f11, f12));
        return new C6721k(c6721k.f82426a, c6721k.f82427b, null, c6721k.f82429d, (Long) f12.f62969a, (Long) f10.f62969a, (Long) f11.f62969a);
    }
}
