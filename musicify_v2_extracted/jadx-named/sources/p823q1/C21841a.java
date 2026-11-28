package p823q1;

import bi.C10076o;
import bi.C10083v;
import bi.C10085x;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC19983n;
import p337Q1.C4719a;
import p419U0.C6543c;
import p803oi.InterfaceC21222a;
import p921w1.C24245D;
import p921w1.C24263d;
import p921w1.C24264e;
import p921w1.C24277r;
import p921w1.C24284y;
import p965y2.C25281j;

/* JADX INFO: renamed from: q1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21841a {

    /* JADX INFO: renamed from: q1.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<Boolean> {

        /* JADX INFO: renamed from: a */
        public static final a f71055a = new a(0);

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m28505a(ArrayList arrayList) {
        List list;
        long j10;
        if (arrayList.size() >= 2) {
            if (arrayList.size() <= 1) {
                list = C10085x.f36819a;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int iM14389s = C10076o.m14389s(arrayList);
                int i10 = 0;
                while (i10 < iM14389s) {
                    i10++;
                    Object obj2 = arrayList.get(i10);
                    C24284y c24284y = (C24284y) obj2;
                    C24284y c24284y2 = (C24284y) obj;
                    arrayList2.add(new C6543c((((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (c24284y2.m30501g().m8822d() >> 32)) - Float.intBitsToFloat((int) (c24284y.m30501g().m8822d() >> 32))))) << 32) | (((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (c24284y2.m30501g().m8822d() & 4294967295L)) - Float.intBitsToFloat((int) (c24284y.m30501g().m8822d() & 4294967295L))))) & 4294967295L)));
                    obj = obj2;
                }
                list = arrayList2;
            }
            if (list.size() == 1) {
                j10 = ((C6543c) C10083v.m14446b0(list)).f22019a;
            } else {
                if (list.isEmpty()) {
                    C4719a.m7010d("Empty collection can't be reduced.");
                }
                Object objM14446b0 = C10083v.m14446b0(list);
                int iM14389s2 = C10076o.m14389s(list);
                if (1 <= iM14389s2) {
                    int i11 = 1;
                    while (true) {
                        objM14446b0 = new C6543c(C6543c.m8816f(((C6543c) objM14446b0).f22019a, ((C6543c) list.get(i11)).f22019a));
                        if (i11 == iM14389s2) {
                            break;
                        }
                        i11++;
                    }
                }
                j10 = ((C6543c) objM14446b0).f22019a;
            }
            if (Float.intBitsToFloat((int) (4294967295L & j10)) >= Float.intBitsToFloat((int) (j10 >> 32))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final void m28506b(C24284y c24284y, C25281j c25281j) {
        C24263d c24263d = (C24263d) C24277r.m30491a(c24284y.m30504k(), C24245D.f81894f);
        if (c24263d != null) {
            c25281j.m31343i(C25281j.d.m31355a(c24263d.f81957a, c24263d.f81958b, 0));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (C24277r.m30491a(c24284y.m30504k(), C24245D.f81893e) != null) {
            List listM30494j = C24284y.m30494j(4, c24284y);
            int size = listM30494j.size();
            for (int i10 = 0; i10 < size; i10++) {
                C24284y c24284y2 = (C24284y) listM30494j.get(i10);
                if (c24284y2.m30504k().f82005a.m2070b(C24245D.f81881I)) {
                    arrayList.add(c24284y2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean zM28505a = m28505a(arrayList);
        c25281j.m31343i(C25281j.d.m31355a(zM28505a ? 1 : arrayList.size(), zM28505a ? arrayList.size() : 1, 0));
    }

    /* JADX INFO: renamed from: c */
    public static final void m28507c(C24284y c24284y, C25281j c25281j) {
        if (((C24264e) C24277r.m30491a(c24284y.m30504k(), C24245D.f81895g)) != null) {
            c25281j.m31344j(C25281j.e.m31356a(0, 0, 0, 0, false, ((Boolean) c24284y.m30504k().m30489q(C24245D.f81881I, C21842b.f71056a)).booleanValue()));
        }
        C24284y c24284yM30505l = c24284y.m30505l();
        if (c24284yM30505l == null || C24277r.m30491a(c24284yM30505l.m30504k(), C24245D.f81893e) == null) {
            return;
        }
        C24263d c24263d = (C24263d) C24277r.m30491a(c24284yM30505l.m30504k(), C24245D.f81894f);
        if (c24263d == null || (c24263d.f81957a >= 0 && c24263d.f81958b >= 0)) {
            if (c24284y.m30504k().f82005a.m2070b(C24245D.f81881I)) {
                ArrayList arrayList = new ArrayList();
                List listM30494j = C24284y.m30494j(4, c24284yM30505l);
                int size = listM30494j.size();
                int i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    C24284y c24284y2 = (C24284y) listM30494j.get(i11);
                    if (c24284y2.m30504k().f82005a.m2070b(C24245D.f81881I)) {
                        arrayList.add(c24284y2);
                        if (c24284y2.f82015c.m27564I() < c24284y.f82015c.m27564I()) {
                            i10++;
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                boolean zM28505a = m28505a(arrayList);
                c25281j.m31344j(C25281j.e.m31356a(zM28505a ? 0 : i10, 1, zM28505a ? i10 : 0, 1, false, ((Boolean) c24284y.m30504k().m30489q(C24245D.f81881I, a.f71055a)).booleanValue()));
            }
        }
    }
}
