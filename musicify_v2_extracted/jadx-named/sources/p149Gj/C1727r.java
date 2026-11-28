package p149Gj;

import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17013L5;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17041P5;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p1001zi.InterfaceC25939h;
import p170I.AbstractC2146s;
import p292Nj.C4108j0;
import p294O0.InterfaceC4280i;
import p371Re.InterfaceC5193Q;
import p786o1.AbstractC20974N;
import p786o1.C20956E;
import p803oi.InterfaceC21233l;
import p880t7.EnumC23294d;

/* JADX INFO: renamed from: Gj.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1727r implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5617a;

    public /* synthetic */ C1727r(int i10) {
        this.f5617a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static void m2952b(StringBuilder sb2, Object obj, InterfaceC21233l interfaceC21233l) {
        C19981l.m26525g(sb2, "<this>");
        if (interfaceC21233l != null) {
            sb2.append((CharSequence) interfaceC21233l.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb2.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb2.append(((Character) obj).charValue());
        } else {
            sb2.append((CharSequence) obj.toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC4280i m2953c(InterfaceC4280i interfaceC4280i, C20704w c20704w, EnumC23294d layer) {
        C19981l.m26525g(interfaceC4280i, "<this>");
        C19981l.m26525g(layer, "layer");
        return C1715f.m2925k(interfaceC4280i, c20704w, layer.ordinal(), 4);
    }

    /* JADX INFO: renamed from: d */
    public static final int m2954d(long[] jArr, long j10) {
        int length = jArr.length - 1;
        int i10 = 0;
        while (i10 <= length) {
            int i11 = (i10 + length) >>> 1;
            long j11 = jArr[i11];
            if (j10 > j11) {
                i10 = i11 + 1;
            } else {
                if (j10 >= j11) {
                    return i11;
                }
                length = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC2146s m2955e(AbstractC2146s abstractC2146s) {
        AbstractC2146s abstractC2146sMo3516c = abstractC2146s.mo3516c();
        int iMo3515b = abstractC2146sMo3516c.mo3515b();
        for (int i10 = 0; i10 < iMo3515b; i10++) {
            abstractC2146sMo3516c.mo3518e(abstractC2146s.mo3514a(i10), i10);
        }
        return abstractC2146sMo3516c;
    }

    /* JADX INFO: renamed from: f */
    public static final int m2956f(InterfaceC25939h interfaceC25939h) {
        C19981l.m26525g(interfaceC25939h, "<this>");
        return interfaceC25939h.mo32298b().size();
    }

    /* JADX INFO: renamed from: g */
    public static final AbstractC20974N m2957g(AbstractC20974N abstractC20974N) {
        C20956E c20956e = abstractC20974N.f68243M.f68382M;
        while (true) {
            C20956E c20956eM27563H = c20956e.m27563H();
            C20956E c20956e2 = null;
            if ((c20956eM27563H != null ? c20956eM27563H.f68164j : null) == null) {
                AbstractC20974N abstractC20974NMo27547l1 = c20956e.f68163i0.f68352d.mo27547l1();
                C19981l.m26522d(abstractC20974NMo27547l1);
                return abstractC20974NMo27547l1;
            }
            C20956E c20956eM27563H2 = c20956e.m27563H();
            if (c20956eM27563H2 != null) {
                c20956e2 = c20956eM27563H2.f68164j;
            }
            C19981l.m26522d(c20956e2);
            C20956E c20956eM27563H3 = c20956e.m27563H();
            C19981l.m26522d(c20956eM27563H3);
            c20956e = c20956eM27563H3.f68164j;
            C19981l.m26522d(c20956e);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final C4108j0 m2958h(final String str) {
        final AtomicInteger atomicInteger = new AtomicInteger();
        return new C4108j0(Executors.unconfigurableExecutorService(Executors.newScheduledThreadPool(1, new ThreadFactory(str, atomicInteger) { // from class: Nj.O0

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ String f13749a;

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, this.f13749a);
                thread.setDaemon(true);
                return thread;
            }
        })));
    }

    /* JADX INFO: renamed from: i */
    public static final Long m2959i(Long l) {
        if (l == null || l.longValue() <= 0) {
            return null;
        }
        return l;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f5617a) {
            case 5:
                return Boolean.valueOf(((InterfaceC17041P5) C17013L5.f54994b.get()).mo21016d());
            default:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20935l());
        }
    }
}
