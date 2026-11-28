package p229kg;

import B0.c;
import Bh.e;
import C3.C0984b;
import Gj.C1149a;
import J3.C1336f;
import J3.C1344j;
import O1.k;
import Re.Q;
import Vh.a;
import androidx.glance.appwidget.protobuf.AbstractC2886i;
import com.google.android.gms.internal.measurement.C4600f5;
import com.google.android.gms.internal.measurement.InterfaceC4593e5;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import p291o1.AbstractC5558d0;
import p308oi.p;
import p429v1.h;
import p429v1.l;
import p447w1.C;
import p447w1.C6559n;
import p447w1.C6561p;
import p447w1.C6562q;
import p447w1.D;
import p447w1.K;
import p447w1.r;
import p447w1.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Q {
    public static String b(AbstractC2886i abstractC2886i) {
        StringBuilder sb2 = new StringBuilder(abstractC2886i.size());
        for (int i10 = 0; i10 < abstractC2886i.size(); i10++) {
            byte bD = abstractC2886i.d(i10);
            if (bD == 34) {
                sb2.append("\\\"");
            } else if (bD == 39) {
                sb2.append("\\'");
            } else if (bD != 92) {
                switch (bD) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bD < 32 || bD > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bD >>> 6) & 3) + 48));
                            sb2.append((char) (((bD >>> 3) & 7) + 48));
                            sb2.append((char) ((bD & 7) + 48));
                        } else {
                            sb2.append((char) bD);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static void c(Class cls) {
        String name = cls.getName();
        a.a(new e(C1344j.e("It is not allowed to subscribe with a(n) ", name, " multiple times. Please create a fresh instance of ", name, " and subscribe that to the target source instead.")));
    }

    public static void d(AtomicReference atomicReference, Ah.b bVar, Class cls) {
        Objects.requireNonNull(bVar, "next is null");
        while (!atomicReference.compareAndSet(null, bVar)) {
            if (atomicReference.get() != null) {
                bVar.dispose();
                if (atomicReference.get() != Eh.b.DISPOSED) {
                    c(cls);
                    return;
                }
                return;
            }
        }
    }

    public static final void e(y yVar, int i10, h hVar) {
        c cVar = new c(0, new y[16]);
        List listI = yVar.i(false, false);
        while (true) {
            cVar.g(cVar.f757c, listI);
            while (true) {
                int i11 = cVar.f757c;
                if (i11 == 0) {
                    return;
                }
                y yVar2 = (y) cVar.t(i11 - 1);
                if (!C.c(yVar2)) {
                    K<Unit> k10 = D.f80074i;
                    C6562q c6562q = yVar2.f80189d;
                    if (c6562q.f80178a.b(k10)) {
                        continue;
                    } else {
                        AbstractC5558d0 abstractC5558d0D = yVar2.d();
                        if (abstractC5558d0D == null) {
                            throw C1336f.a("Expected semantics node to have a coordinator.");
                        }
                        k kVarL = C0984b.l(C1149a.g(abstractC5558d0D, true));
                        if (kVarL.f14402a < kVarL.f14404c && kVarL.f14403b < kVarL.f14405d) {
                            p pVar = (p) r.a(c6562q, C6561p.f80157e);
                            C6559n c6559n = (C6559n) r.a(c6562q, D.f80086v);
                            if (pVar == null || c6559n == null || c6559n.f80148b.invoke().floatValue() <= 0.0f) {
                                listI = yVar2.i(false, false);
                            } else {
                                int i12 = 1 + i10;
                                hVar.invoke(new l(yVar2, i12, kVarL, abstractC5558d0D));
                                e(yVar2, i12, hVar);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // Re.Q
    public Object a() {
        return Boolean.valueOf(((InterfaceC4593e5) C4600f5.f53743b.get()).a());
    }
}
