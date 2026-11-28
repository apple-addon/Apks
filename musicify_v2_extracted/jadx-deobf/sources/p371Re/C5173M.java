package p371Re;

import android.widget.RemoteViews;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17291y5;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17284x5;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19981l;
import p195J3.C2533x;
import p292Nj.C4130u0;
import p294O0.InterfaceC4280i;
import p388Sa.C5820y;
import p413Tf.InterfaceC6468j;
import p520Z2.C8096Y;
import p520Z2.C8144o1;
import p723k0.C19631a;
import p902ui.C23539j;
import p941x0.C24791S;
import p985z1.C25664W;

/* JADX INFO: renamed from: Re.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C5173M implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17701a;

    public /* synthetic */ C5173M(int i10) {
        this.f17701a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final long m7509b(int i10, int i11, long j10, int i12) {
        int i13;
        int iM31991g = C25664W.m31991g(j10);
        int iM31990f = C25664W.m31990f(j10);
        if (iM31990f < i10) {
            return j10;
        }
        if (iM31991g <= i10 && i11 <= iM31990f) {
            i13 = i12 - (i11 - i10);
            if (iM31991g == iM31990f) {
            }
            i10 = iM31990f + i13;
            return C4130u0.m6260d(iM31991g, i10);
        }
        if (iM31991g > i10 && iM31990f < i11) {
            i10 += i12;
            iM31991g = i10;
        } else if (iM31991g >= i11) {
            i13 = i12 - (i11 - i10);
        } else if (i10 < iM31991g) {
            iM31991g = i10 + i12;
            i10 = (i12 - (i11 - i10)) + iM31990f;
        }
        return C4130u0.m6260d(iM31991g, i10);
        iM31991g += i13;
        i10 = iM31990f + i13;
        return C4130u0.m6260d(iM31991g, i10);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC4280i m7510c(InterfaceC4280i interfaceC4280i) {
        return interfaceC4280i.mo6436d1(new C24791S(new C5820y(5)));
    }

    /* JADX INFO: renamed from: d */
    public static Object m7511d(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return C2533x.m4042b(1, list);
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    /* JADX INFO: renamed from: e */
    public static final int m7512e(RemoteViews remoteViews, C8144o1 c8144o1, int i10, int i11, Integer num) {
        int iIntValue;
        if (i10 == -1) {
            throw new IllegalArgumentException("viewStubId must not be View.NO_ID");
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            int iIncrementAndGet = c8144o1.f28240g.incrementAndGet();
            if (iIncrementAndGet >= C8096Y.f28095j) {
                throw new IllegalStateException("There are too many views");
            }
            iIntValue = iIncrementAndGet + C8096Y.f28094i;
        }
        if (iIntValue != -1) {
            C19981l.m26525g(remoteViews, "<this>");
            remoteViews.setInt(i10, "setInflatedId", iIntValue);
        }
        if (i11 != 0) {
            C19981l.m26525g(remoteViews, "<this>");
            remoteViews.setInt(i10, "setLayoutResource", i11);
        }
        remoteViews.setViewVisibility(i10, 0);
        return iIntValue;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ int m7513f(RemoteViews remoteViews, C8144o1 c8144o1, int i10, int i11, int i12) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return m7512e(remoteViews, c8144o1, i10, i11, null);
    }

    /* JADX INFO: renamed from: g */
    public static final void m7514g(C19631a c19631a, int i10, int i11) {
        c19631a.m26200f(C4130u0.m6260d(C23539j.m29860h(i10, 0, c19631a.f63332b.length()), C23539j.m29860h(i11, 0, c19631a.f63332b.length())));
    }

    /* JADX INFO: renamed from: h */
    public static void m7515h(List list, InterfaceC6468j interfaceC6468j, int i10, int i11) {
        for (int size = list.size() - 1; size > i11; size--) {
            if (interfaceC6468j.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            list.remove(i12);
        }
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f17701a) {
            case 0:
                return Boolean.valueOf(((InterfaceC17284x5) C17291y5.f55375b.get()).mo20733a());
            default:
                return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20898L());
        }
    }
}
