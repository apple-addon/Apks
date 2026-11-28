package kg;

import androidx.glance.appwidget.protobuf.AbstractC9094i;
import com.google.android.gms.internal.measurement.C17157f5;
import com.google.android.gms.internal.measurement.InterfaceC17149e5;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import p017Ah.InterfaceC0136b;
import p022B0.C0212c;
import p039Bh.C0407e;
import p047C3.C0514b;
import p105Eh.EnumC1101b;
import p149Gj.C1710a;
import p195J3.C2497f;
import p195J3.C2505j;
import p295O1.C4297k;
import p371Re.InterfaceC5193Q;
import p455Vh.C7220a;
import p786o1.AbstractC20995d0;
import p803oi.InterfaceC21237p;
import p906v1.C23630h;
import p906v1.C23634l;
import p921w1.C24244C;
import p921w1.C24245D;
import p921w1.C24252K;
import p921w1.C24273n;
import p921w1.C24275p;
import p921w1.C24276q;
import p921w1.C24277r;
import p921w1.C24284y;

/* JADX INFO: renamed from: kg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19941b implements InterfaceC5193Q {
    /* JADX INFO: renamed from: b */
    public static String m26409b(AbstractC9094i abstractC9094i) {
        StringBuilder sb2 = new StringBuilder(abstractC9094i.size());
        for (int i10 = 0; i10 < abstractC9094i.size(); i10++) {
            byte bMo12526d = abstractC9094i.mo12526d(i10);
            if (bMo12526d == 34) {
                sb2.append("\\\"");
            } else if (bMo12526d == 39) {
                sb2.append("\\'");
            } else if (bMo12526d != 92) {
                switch (bMo12526d) {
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
                        if (bMo12526d < 32 || bMo12526d > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bMo12526d >>> 6) & 3) + 48));
                            sb2.append((char) (((bMo12526d >>> 3) & 7) + 48));
                            sb2.append((char) ((bMo12526d & 7) + 48));
                        } else {
                            sb2.append((char) bMo12526d);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static void m26410c(Class cls) {
        String name = cls.getName();
        C7220a.m9702a(new C0407e(C2505j.m3999e("It is not allowed to subscribe with a(n) ", name, " multiple times. Please create a fresh instance of ", name, " and subscribe that to the target source instead.")));
    }

    /* JADX INFO: renamed from: d */
    public static void m26411d(AtomicReference atomicReference, InterfaceC0136b interfaceC0136b, Class cls) {
        Objects.requireNonNull(interfaceC0136b, "next is null");
        while (!atomicReference.compareAndSet(null, interfaceC0136b)) {
            if (atomicReference.get() != null) {
                interfaceC0136b.dispose();
                if (atomicReference.get() != EnumC1101b.DISPOSED) {
                    m26410c(cls);
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m26412e(C24284y c24284y, int i10, C23630h c23630h) {
        C0212c c0212c = new C0212c(0, new C24284y[16]);
        List listM30503i = c24284y.m30503i(false, false);
        while (true) {
            c0212c.m405g(c0212c.f734c, listM30503i);
            while (true) {
                int i11 = c0212c.f734c;
                if (i11 == 0) {
                    return;
                }
                C24284y c24284y2 = (C24284y) c0212c.m412t(i11 - 1);
                if (!C24244C.m30459c(c24284y2)) {
                    C24252K<Unit> c24252k = C24245D.f81897i;
                    C24276q c24276q = c24284y2.f82016d;
                    if (c24276q.f82005a.m2070b(c24252k)) {
                        continue;
                    } else {
                        AbstractC20995d0 abstractC20995d0M30498d = c24284y2.m30498d();
                        if (abstractC20995d0M30498d == null) {
                            throw C2497f.m3983a("Expected semantics node to have a coordinator.");
                        }
                        C4297k c4297kM953l = C0514b.m953l(C1710a.m2893g(abstractC20995d0M30498d, true));
                        if (c4297kM953l.f14585a < c4297kM953l.f14587c && c4297kM953l.f14586b < c4297kM953l.f14588d) {
                            InterfaceC21237p interfaceC21237p = (InterfaceC21237p) C24277r.m30491a(c24276q, C24275p.f81982e);
                            C24273n c24273n = (C24273n) C24277r.m30491a(c24276q, C24245D.f81910v);
                            if (interfaceC21237p == null || c24273n == null || c24273n.f81973b.invoke().floatValue() <= 0.0f) {
                                listM30503i = c24284y2.m30503i(false, false);
                            } else {
                                int i12 = 1 + i10;
                                c23630h.invoke(new C23634l(c24284y2, i12, c4297kM953l, abstractC20995d0M30498d));
                                m26412e(c24284y2, i12, c23630h);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        return Boolean.valueOf(((InterfaceC17149e5) C17157f5.f55187b.get()).mo21444a());
    }
}
