package p332q1;

import U0.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.n;
import p042bi.o;
import p042bi.v;
import p042bi.x;
import p447w1.C6549d;
import p447w1.C6550e;
import p447w1.D;
import p447w1.r;
import p447w1.y;
import p488y2.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: q1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0809a extends n implements p308oi.a<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0809a f69350a = new C0809a(0);

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    public static final boolean a(ArrayList arrayList) {
        List list;
        long j10;
        if (arrayList.size() >= 2) {
            if (arrayList.size() <= 1) {
                list = x.f36258a;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int iS = o.s(arrayList);
                int i10 = 0;
                while (i10 < iS) {
                    i10++;
                    Object obj2 = arrayList.get(i10);
                    y yVar = (y) obj2;
                    y yVar2 = (y) obj;
                    arrayList2.add(new c((((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (yVar2.g().d() >> 32)) - Float.intBitsToFloat((int) (yVar.g().d() >> 32))))) << 32) | (((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (yVar2.g().d() & 4294967295L)) - Float.intBitsToFloat((int) (yVar.g().d() & 4294967295L))))) & 4294967295L)));
                    obj = obj2;
                }
                list = arrayList2;
            }
            if (list.size() == 1) {
                j10 = ((c) v.b0(list)).f21743a;
            } else {
                if (list.isEmpty()) {
                    Q1.a.d("Empty collection can't be reduced.");
                }
                Object objB0 = v.b0(list);
                int iS2 = o.s(list);
                if (1 <= iS2) {
                    int i11 = 1;
                    while (true) {
                        objB0 = new c(c.f(((c) objB0).f21743a, ((c) list.get(i11)).f21743a));
                        if (i11 == iS2) {
                            break;
                        }
                        i11++;
                    }
                }
                j10 = ((c) objB0).f21743a;
            }
            if (Float.intBitsToFloat((int) (4294967295L & j10)) >= Float.intBitsToFloat((int) (j10 >> 32))) {
                return false;
            }
        }
        return true;
    }

    public static final void b(y yVar, j jVar) {
        C6549d c6549d = (C6549d) r.a(yVar.k(), D.f80071f);
        if (c6549d != null) {
            jVar.i(j.d.a(c6549d.f80132a, c6549d.f80133b, 0));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (r.a(yVar.k(), D.f80070e) != null) {
            List listJ = y.j(4, yVar);
            int size = listJ.size();
            for (int i10 = 0; i10 < size; i10++) {
                y yVar2 = (y) listJ.get(i10);
                if (yVar2.k().f80178a.b(D.f80058I)) {
                    arrayList.add(yVar2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean zA = a(arrayList);
        jVar.i(j.d.a(zA ? 1 : arrayList.size(), zA ? arrayList.size() : 1, 0));
    }

    public static final void c(y yVar, j jVar) {
        if (((C6550e) r.a(yVar.k(), D.f80072g)) != null) {
            jVar.j(j.e.a(0, 0, 0, 0, false, ((Boolean) yVar.k().q(D.f80058I, b.f69351a)).booleanValue()));
        }
        y yVarL = yVar.l();
        if (yVarL == null || r.a(yVarL.k(), D.f80070e) == null) {
            return;
        }
        C6549d c6549d = (C6549d) r.a(yVarL.k(), D.f80071f);
        if (c6549d == null || (c6549d.f80132a >= 0 && c6549d.f80133b >= 0)) {
            if (yVar.k().f80178a.b(D.f80058I)) {
                ArrayList arrayList = new ArrayList();
                List listJ = y.j(4, yVarL);
                int size = listJ.size();
                int i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    y yVar2 = (y) listJ.get(i11);
                    if (yVar2.k().f80178a.b(D.f80058I)) {
                        arrayList.add(yVar2);
                        if (yVar2.f80188c.I() < yVar.f80188c.I()) {
                            i10++;
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                boolean zA = a(arrayList);
                jVar.j(j.e.a(zA ? 0 : i10, 1, zA ? i10 : 0, 1, false, ((Boolean) yVar.k().q(D.f80058I, C0809a.f69350a)).booleanValue()));
            }
        }
    }
}
