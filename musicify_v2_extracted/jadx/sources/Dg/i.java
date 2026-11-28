package Dg;

import F3.m;
import Qj.y0;
import Qj.z0;
import Re.M;
import Uf.E;
import Uf.l0;
import androidx.room.C2983q;
import androidx.room.K;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements T3.a, p450w4.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2889a;

    public /* synthetic */ i(Object obj) {
        this.f2889a = obj;
    }

    @Override // T3.a
    public E a(long j10) {
        int iG = g(j10);
        if (iG == 0) {
            E.b bVar = E.f22670b;
            return l0.f22820e;
        }
        p450w4.c cVar = (p450w4.c) ((ArrayList) this.f2889a).get(iG - 1);
        long j11 = cVar.f80213d;
        if (j11 == C.TIME_UNSET || j10 < j11) {
            return cVar.f80210a;
        }
        E.b bVar2 = E.f22670b;
        return l0.f22820e;
    }

    @Override // T3.a
    public long b(long j10) {
        ArrayList arrayList = (ArrayList) this.f2889a;
        if (arrayList.isEmpty() || j10 < ((p450w4.c) arrayList.get(0)).f80211b) {
            return C.TIME_UNSET;
        }
        for (int i10 = 1; i10 < arrayList.size(); i10++) {
            long j11 = ((p450w4.c) arrayList.get(i10)).f80211b;
            if (j10 == j11) {
                return j11;
            }
            if (j10 < j11) {
                p450w4.c cVar = (p450w4.c) arrayList.get(i10 - 1);
                long j12 = cVar.f80213d;
                return (j12 == C.TIME_UNSET || j12 > j10) ? cVar.f80211b : j12;
            }
        }
        p450w4.c cVar2 = (p450w4.c) M.d(arrayList);
        long j13 = cVar2.f80213d;
        return (j13 == C.TIME_UNSET || j10 < j13) ? cVar2.f80211b : j13;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    @Override // T3.a
    public boolean c(p450w4.c cVar, long j10) {
        boolean z10;
        long j11 = cVar.f80211b;
        m.n(j11 != C.TIME_UNSET);
        if (j11 <= j10) {
            long j12 = cVar.f80213d;
            if (j12 == C.TIME_UNSET || j10 < j12) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        ArrayList arrayList = (ArrayList) this.f2889a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j11 >= ((p450w4.c) arrayList.get(size)).f80211b) {
                arrayList.add(size + 1, cVar);
                return z10;
            }
            if (((p450w4.c) arrayList.get(size)).f80211b <= j10) {
                z10 = false;
            }
        }
        arrayList.add(0, cVar);
        return z10;
    }

    @Override // T3.a
    public void clear() {
        ((ArrayList) this.f2889a).clear();
    }

    @Override // T3.a
    public long d(long j10) {
        ArrayList arrayList = (ArrayList) this.f2889a;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j10 < ((p450w4.c) arrayList.get(0)).f80211b) {
            return ((p450w4.c) arrayList.get(0)).f80211b;
        }
        for (int i10 = 1; i10 < arrayList.size(); i10++) {
            p450w4.c cVar = (p450w4.c) arrayList.get(i10);
            if (j10 < cVar.f80211b) {
                long j11 = ((p450w4.c) arrayList.get(i10 - 1)).f80213d;
                long j12 = cVar.f80211b;
                return (j11 == C.TIME_UNSET || j11 <= j10 || j11 >= j12) ? j12 : j11;
            }
        }
        long j13 = ((p450w4.c) M.d(arrayList)).f80213d;
        if (j13 == C.TIME_UNSET || j10 >= j13) {
            return Long.MIN_VALUE;
        }
        return j13;
    }

    @Override // T3.a
    public void e(long j10) {
        int iG = g(j10);
        if (iG == 0) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.f2889a;
        long j11 = ((p450w4.c) arrayList.get(iG - 1)).f80213d;
        if (j11 == C.TIME_UNSET || j11 >= j10) {
            iG--;
        }
        arrayList.subList(0, iG).clear();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public p129fi.a f(K.b bVar, p150gi.c cVar) {
        C2983q c2983q;
        if (cVar instanceof C2983q) {
            c2983q = (C2983q) cVar;
            int i10 = c2983q.f33799c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2983q.f33799c = i10 - Integer.MIN_VALUE;
            } else {
                c2983q = new C2983q(this, cVar);
            }
        } else {
            c2983q = new C2983q(this, cVar);
        }
        Object obj = c2983q.f33797a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c2983q.f33799c;
        if (i11 == 0) {
            r.b(obj);
            c2983q.f33799c = 1;
            if (((y0) this.f2889a).collect(bVar, c2983q) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        throw new p020ai.h();
    }

    public int g(long j10) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) this.f2889a;
            if (i10 >= arrayList.size()) {
                return arrayList.size();
            }
            if (j10 < ((p450w4.c) arrayList.get(i10)).f80211b) {
                return i10;
            }
            i10++;
        }
    }

    @Override // p450w4.h
    public List getCues(long j10) {
        return j10 >= 0 ? (List) this.f2889a : Collections.EMPTY_LIST;
    }

    @Override // p450w4.h
    public long getEventTime(int i10) {
        m.n(i10 == 0);
        return 0L;
    }

    @Override // p450w4.h
    public int getEventTimeCount() {
        return 1;
    }

    @Override // p450w4.h
    public int getNextEventTimeIndex(long j10) {
        return j10 < 0 ? 0 : -1;
    }

    public void h(Set tableIds) {
        y0 y0Var;
        Object value;
        int[] iArr;
        kotlin.jvm.internal.l.g(tableIds, "tableIds");
        if (tableIds.isEmpty()) {
            return;
        }
        do {
            y0Var = (y0) this.f2889a;
            value = y0Var.getValue();
            int[] iArr2 = (int[]) value;
            int length = iArr2.length;
            iArr = new int[length];
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = tableIds.contains(Integer.valueOf(i10)) ? iArr2[i10] + 1 : iArr2[i10];
            }
        } while (!y0Var.compareAndSet(value, iArr));
    }

    public i() {
        this.f2889a = new ArrayList();
    }

    public i(int i10) {
        this.f2889a = z0.a(new int[i10]);
    }
}
