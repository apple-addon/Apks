package p921w1;

import android.graphics.Region;
import android.os.Trace;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p047C3.C0514b;
import p108F.C1175B;
import p108F.C1184K;
import p108F.C1217l;
import p149Gj.C1710a;
import p294O0.InterfaceC4280i;
import p295O1.C4297k;
import p419U0.C6544d;
import p786o1.AbstractC20995d0;
import p786o1.C20956E;
import p786o1.C21008k;
import p786o1.InterfaceC20961G0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w1.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24244C {

    /* JADX INFO: renamed from: a */
    public static final C6544d f81872a = new C6544d(0.0f, 0.0f, 10.0f, 10.0f);

    /* JADX INFO: renamed from: a */
    public static final C1175B m30457a(C24243B c24243b, InterfaceC21233l interfaceC21233l) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            C24284y c24284yM30456a = c24243b.m30456a();
            C20956E c20956e = c24284yM30456a.f82015c;
            if (c20956e.mo27015h() && c20956e.mo27013b()) {
                C1175B c1175b = new C1175B(48);
                C24274o c24274o = new C24274o();
                c24274o.m30485b(C0514b.m953l(c24284yM30456a.m30501g()));
                m30458b(c24274o, c24284yM30456a, c1175b, interfaceC21233l, c24284yM30456a, new C24274o());
                return c1175b;
            }
            C1175B c1175b2 = C1217l.f3654a;
            C19981l.m26523e(c1175b2, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.emptyIntObjectMap>");
            return c1175b2;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30458b(C24274o c24274o, C24284y c24284y, C1175B c1175b, InterfaceC21233l interfaceC21233l, C24284y c24284y2, C24274o c24274o2) {
        C6544d c6544dM27734a2;
        C20956E c20956e;
        C24284y c24284y3;
        C1175B c1175b2;
        InterfaceC21233l interfaceC21233l2;
        C24274o c24274o3;
        boolean zMo27015h = c24284y2.f82015c.mo27015h();
        C20956E c20956e2 = c24284y2.f82015c;
        boolean z10 = (zMo27015h && c20956e2.mo27013b()) ? false : true;
        Region region = c24274o.f81974a;
        boolean zIsEmpty = region.isEmpty();
        int i10 = c24284y.f82019g;
        int i11 = c24284y2.f82019g;
        if (!zIsEmpty || i11 == i10) {
            if (!z10 || c24284y2.f82017e) {
                InterfaceC20961G0 interfaceC20961G0M30500f = c24284y2.m30500f();
                if (interfaceC20961G0M30500f == null) {
                    c6544dM27734a2 = c20956e2.f68163i0.f68351c.m27734a2();
                } else {
                    InterfaceC4280i.c cVarMo6438g = interfaceC20961G0M30500f.mo6438g();
                    boolean z11 = C24277r.m30491a(c24284y2.f82016d, C24275p.f81979b) != null;
                    if (!cVarMo6438g.f14549a.f14548H) {
                        c6544dM27734a2 = C6544d.f22020e;
                    } else if (z11) {
                        c6544dM27734a2 = C21008k.m27768e(cVarMo6438g, 8).m27734a2();
                    } else {
                        AbstractC20995d0 abstractC20995d0M27768e = C21008k.m27768e(cVarMo6438g, 8);
                        c6544dM27734a2 = C1710a.m2899m(abstractC20995d0M27768e).mo26996N(abstractC20995d0M27768e, true);
                    }
                }
                C4297k c4297kM953l = C0514b.m953l(c6544dM27734a2);
                c24274o2.m30485b(c4297kM953l);
                if (i11 == i10) {
                    i11 = -1;
                }
                if (!c24274o2.f81974a.op(region, Region.Op.INTERSECT)) {
                    if (c24284y2.f82017e) {
                        C24284y c24284yM30505l = c24284y2.m30505l();
                        c1175b.m2002i(i11, new C24242A(c24284y2, C0514b.m953l((c24284yM30505l == null || (c20956e = c24284yM30505l.f82015c) == null || !c20956e.mo27015h()) ? f81872a : c24284yM30505l.m30501g())));
                        return;
                    } else {
                        if (i11 == -1) {
                            c1175b.m2002i(i11, new C24242A(c24284y2, c24274o2.m30484a()));
                            return;
                        }
                        return;
                    }
                }
                c1175b.m2002i(i11, new C24242A(c24284y2, c24274o2.m30484a()));
                List listM30494j = C24284y.m30494j(4, c24284y2);
                int size = listM30494j.size() - 1;
                while (-1 < size) {
                    if (((Boolean) interfaceC21233l.invoke(listM30494j.get(size))).booleanValue()) {
                        c24284y3 = c24284y;
                        c1175b2 = c1175b;
                        interfaceC21233l2 = interfaceC21233l;
                        c24274o3 = c24274o2;
                    } else {
                        c24284y3 = c24284y;
                        c1175b2 = c1175b;
                        interfaceC21233l2 = interfaceC21233l;
                        c24274o3 = c24274o2;
                        m30458b(c24274o, c24284y3, c1175b2, interfaceC21233l2, (C24284y) listM30494j.get(size), c24274o3);
                    }
                    size--;
                    c24284y = c24284y3;
                    c1175b = c1175b2;
                    interfaceC21233l = interfaceC21233l2;
                    c24274o2 = c24274o3;
                }
                if (m30460d(c24284y2)) {
                    region.op(c4297kM953l.f14585a, c4297kM953l.f14586b, c4297kM953l.f14587c, c4297kM953l.f14588d, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m30459c(C24284y c24284y) {
        AbstractC20995d0 abstractC20995d0M30498d = c24284y.m30498d();
        if (abstractC20995d0M30498d != null ? abstractC20995d0M30498d.m27718D1() : false) {
            return true;
        }
        C24252K<List<String>> c24252k = C24245D.f81889a;
        C24252K<Unit> c24252k2 = C24245D.f81904p;
        C24276q c24276q = c24284y.f82016d;
        if (c24276q.f82005a.m2070b(c24252k2)) {
            return true;
        }
        return c24276q.f82005a.m2070b(C24245D.f81903o);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[LOOP:0: B:9:0x001b->B:21:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x005b A[SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final boolean m30460d(C24284y c24284y) {
        if (!m30459c(c24284y)) {
            C24276q c24276q = c24284y.f82016d;
            if (c24276q.f82007c) {
                return true;
            }
            C1184K<C24252K<?>, Object> c1184k = c24276q.f82005a;
            Object[] objArr = c1184k.f3558b;
            Object[] objArr2 = c1184k.f3559c;
            long[] jArr = c1184k.f3557a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                int i13 = (i10 << 3) + i12;
                                Object obj = objArr[i13];
                                Object obj2 = objArr2[i13];
                                if (((C24252K) obj).f81941c) {
                                    return true;
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i11 == 8) {
                            if (i10 != length) {
                                i10++;
                            }
                        }
                    } else if (i10 != length) {
                        i10++;
                    }
                }
            }
        }
        return false;
    }
}
