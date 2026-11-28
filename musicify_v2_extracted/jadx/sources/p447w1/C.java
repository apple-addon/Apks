package p447w1;

import C3.C0984b;
import F.B;
import F.C1104l;
import F.K;
import Gj.C1149a;
import O0.i;
import O1.k;
import U0.d;
import android.graphics.Region;
import android.os.Trace;
import java.util.List;
import kotlin.Unit;
import p291o1.AbstractC5558d0;
import p291o1.C5571k;
import p291o1.E;
import p291o1.G0;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f80049a = new d(0.0f, 0.0f, 10.0f, 10.0f);

    public static final B a(B b10, l lVar) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            y yVarA = b10.a();
            E e10 = yVarA.f80188c;
            if (e10.h() && e10.b()) {
                B b11 = new B(48);
                C6560o c6560o = new C6560o();
                c6560o.b(C0984b.l(yVarA.g()));
                b(c6560o, yVarA, b11, lVar, yVarA, new C6560o());
                return b11;
            }
            B b12 = C1104l.f3644a;
            kotlin.jvm.internal.l.e(b12, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.emptyIntObjectMap>");
            return b12;
        } finally {
            Trace.endSection();
        }
    }

    public static final void b(C6560o c6560o, y yVar, B b10, l lVar, y yVar2, C6560o c6560o2) {
        d dVarA2;
        E e10;
        y yVar3;
        B b11;
        l lVar2;
        C6560o c6560o3;
        boolean zH = yVar2.f80188c.h();
        E e11 = yVar2.f80188c;
        boolean z10 = (zH && e11.b()) ? false : true;
        Region region = c6560o.f80149a;
        boolean zIsEmpty = region.isEmpty();
        int i10 = yVar.f80192g;
        int i11 = yVar2.f80192g;
        if (!zIsEmpty || i11 == i10) {
            if (!z10 || yVar2.f80190e) {
                G0 g0F = yVar2.f();
                if (g0F == null) {
                    dVarA2 = e11.f66494i0.f66677c.a2();
                } else {
                    i.c cVarG = g0F.g();
                    boolean z11 = r.a(yVar2.f80189d, C6561p.f80154b) != null;
                    if (!cVarG.f14367a.f14366H) {
                        dVarA2 = d.f21744e;
                    } else if (z11) {
                        dVarA2 = C5571k.e(cVarG, 8).a2();
                    } else {
                        AbstractC5558d0 abstractC5558d0E = C5571k.e(cVarG, 8);
                        dVarA2 = C1149a.m(abstractC5558d0E).N(abstractC5558d0E, true);
                    }
                }
                k kVarL = C0984b.l(dVarA2);
                c6560o2.b(kVarL);
                if (i11 == i10) {
                    i11 = -1;
                }
                if (!c6560o2.f80149a.op(region, Region.Op.INTERSECT)) {
                    if (yVar2.f80190e) {
                        y yVarL = yVar2.l();
                        b10.i(i11, new A(yVar2, C0984b.l((yVarL == null || (e10 = yVarL.f80188c) == null || !e10.h()) ? f80049a : yVarL.g())));
                        return;
                    } else {
                        if (i11 == -1) {
                            b10.i(i11, new A(yVar2, c6560o2.a()));
                            return;
                        }
                        return;
                    }
                }
                b10.i(i11, new A(yVar2, c6560o2.a()));
                List listJ = y.j(4, yVar2);
                int size = listJ.size() - 1;
                while (-1 < size) {
                    if (((Boolean) lVar.invoke(listJ.get(size))).booleanValue()) {
                        yVar3 = yVar;
                        b11 = b10;
                        lVar2 = lVar;
                        c6560o3 = c6560o2;
                    } else {
                        yVar3 = yVar;
                        b11 = b10;
                        lVar2 = lVar;
                        c6560o3 = c6560o2;
                        b(c6560o, yVar3, b11, lVar2, (y) listJ.get(size), c6560o3);
                    }
                    size--;
                    yVar = yVar3;
                    b10 = b11;
                    lVar = lVar2;
                    c6560o2 = c6560o3;
                }
                if (d(yVar2)) {
                    region.op(kVarL.f14402a, kVarL.f14403b, kVarL.f14404c, kVarL.f14405d, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final boolean c(y yVar) {
        AbstractC5558d0 abstractC5558d0D = yVar.d();
        if (abstractC5558d0D != null ? abstractC5558d0D.D1() : false) {
            return true;
        }
        K<List<String>> k10 = D.f80066a;
        K<Unit> k11 = D.f80080p;
        C6562q c6562q = yVar.f80189d;
        if (c6562q.f80178a.b(k11)) {
            return true;
        }
        return c6562q.f80178a.b(D.f80079o);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[LOOP:0: B:9:0x001b->B:21:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x005b A[SYNTHETIC] */
    public static final boolean d(y yVar) {
        if (!c(yVar)) {
            C6562q c6562q = yVar.f80189d;
            if (c6562q.f80180c) {
                return true;
            }
            K<K<?>, Object> k10 = c6562q.f80178a;
            Object[] objArr = k10.f3548b;
            Object[] objArr2 = k10.f3549c;
            long[] jArr = k10.f3547a;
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
                                if (((K) obj).f80116c) {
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
