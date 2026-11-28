package Gj;

import I.AbstractC1262s;
import Nj.C1706j0;
import Re.Q;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.L5;
import com.google.android.gms.internal.measurement.P5;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p268mh.C5525w;
import p291o1.E;
import p291o1.N;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class r implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5571a;

    public /* synthetic */ r(int i10) {
        this.f5571a = i10;
    }

    public static void b(StringBuilder sb2, Object obj, p308oi.l lVar) {
        kotlin.jvm.internal.l.g(sb2, "<this>");
        if (lVar != null) {
            sb2.append((CharSequence) lVar.invoke(obj));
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

    public static final O0.i c(O0.i iVar, C5525w c5525w, p397t7.d layer) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        kotlin.jvm.internal.l.g(layer, "layer");
        return f.k(iVar, c5525w, layer.ordinal(), 4);
    }

    public static final int d(long[] jArr, long j10) {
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

    public static final AbstractC1262s e(AbstractC1262s abstractC1262s) {
        AbstractC1262s abstractC1262sC = abstractC1262s.c();
        int iB = abstractC1262sC.b();
        for (int i10 = 0; i10 < iB; i10++) {
            abstractC1262sC.e(abstractC1262s.a(i10), i10);
        }
        return abstractC1262sC;
    }

    public static final int f(p523zi.h hVar) {
        kotlin.jvm.internal.l.g(hVar, "<this>");
        return hVar.b().size();
    }

    public static final N g(N n10) {
        E e10 = n10.f66571M.f66708M;
        while (true) {
            E eH = e10.H();
            E e11 = null;
            if ((eH != null ? eH.f66495j : null) == null) {
                N nL1 = e10.f66494i0.f66678d.l1();
                kotlin.jvm.internal.l.d(nL1);
                return nL1;
            }
            E eH2 = e10.H();
            if (eH2 != null) {
                e11 = eH2.f66495j;
            }
            kotlin.jvm.internal.l.d(e11);
            E eH3 = e10.H();
            kotlin.jvm.internal.l.d(eH3);
            e10 = eH3.f66495j;
            kotlin.jvm.internal.l.d(e10);
        }
    }

    public static final C1706j0 h(final String str) {
        final AtomicInteger atomicInteger = new AtomicInteger();
        return new C1706j0(Executors.unconfigurableExecutorService(Executors.newScheduledThreadPool(1, new ThreadFactory(str, atomicInteger) { // from class: Nj.O0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f13575a;

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, this.f13575a);
                thread.setDaemon(true);
                return thread;
            }
        })));
    }

    public static final Long i(Long l) {
        if (l == null || l.longValue() <= 0) {
            return null;
        }
        return l;
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f5571a) {
            case 5:
                return Boolean.valueOf(((P5) L5.f53551b.get()).d());
            default:
                return Integer.valueOf((int) ((L4) I4.f53457b.get()).l());
        }
    }
}
