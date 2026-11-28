package Re;

import J3.C1366x;
import Nj.C1727u0;
import Sa.C2150y;
import android.widget.RemoteViews;
import com.google.android.gms.internal.measurement.C4732y5;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.InterfaceC4725x5;
import com.google.android.gms.internal.measurement.L4;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class M implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17476a;

    public /* synthetic */ M(int i10) {
        this.f17476a = i10;
    }

    public static final long b(int i10, int i11, long j10, int i12) {
        int i13;
        int iG = p507z1.W.g(j10);
        int iF = p507z1.W.f(j10);
        if (iF < i10) {
            return j10;
        }
        if (iG <= i10 && i11 <= iF) {
            i13 = i12 - (i11 - i10);
            if (iG == iF) {
            }
            i10 = iF + i13;
            return C1727u0.d(iG, i10);
        }
        if (iG > i10 && iF < i11) {
            i10 += i12;
            iG = i10;
        } else if (iG >= i11) {
            i13 = i12 - (i11 - i10);
        } else if (i10 < iG) {
            iG = i10 + i12;
            i10 = (i12 - (i11 - i10)) + iF;
        }
        return C1727u0.d(iG, i10);
        iG += i13;
        i10 = iF + i13;
        return C1727u0.d(iG, i10);
    }

    public static O0.i c(O0.i iVar) {
        return iVar.d1(new p466x0.S(new C2150y(5)));
    }

    public static Object d(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return C1366x.b(1, list);
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static final int e(RemoteViews remoteViews, Z2.o1 o1Var, int i10, int i11, Integer num) {
        int iIntValue;
        if (i10 == -1) {
            throw new IllegalArgumentException("viewStubId must not be View.NO_ID");
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            int iIncrementAndGet = o1Var.f27847g.incrementAndGet();
            if (iIncrementAndGet >= Z2.Y.f27703j) {
                throw new IllegalStateException("There are too many views");
            }
            iIntValue = iIncrementAndGet + Z2.Y.f27702i;
        }
        if (iIntValue != -1) {
            kotlin.jvm.internal.l.g(remoteViews, "<this>");
            remoteViews.setInt(i10, "setInflatedId", iIntValue);
        }
        if (i11 != 0) {
            kotlin.jvm.internal.l.g(remoteViews, "<this>");
            remoteViews.setInt(i10, "setLayoutResource", i11);
        }
        remoteViews.setViewVisibility(i10, 0);
        return iIntValue;
    }

    public static /* synthetic */ int f(RemoteViews remoteViews, Z2.o1 o1Var, int i10, int i11, int i12) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return e(remoteViews, o1Var, i10, i11, null);
    }

    public static final void g(p213k0.a aVar, int i10, int i11) {
        aVar.f(C1727u0.d(p425ui.j.h(i10, 0, aVar.f61730b.length()), p425ui.j.h(i11, 0, aVar.f61730b.length())));
    }

    public static void h(List list, Tf.j jVar, int i10, int i11) {
        for (int size = list.size() - 1; size > i11; size--) {
            if (jVar.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            list.remove(i12);
        }
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f17476a) {
            case 0:
                return Boolean.valueOf(((InterfaceC4725x5) C4732y5.f53930b.get()).a());
            default:
                return Long.valueOf(((L4) I4.f53457b.get()).L());
        }
    }
}
