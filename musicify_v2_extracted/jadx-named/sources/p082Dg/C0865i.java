package p082Dg;

import ai.C8531h;
import ai.C8541r;
import androidx.room.C9468K;
import androidx.room.C9498q;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p371Re.C5173M;
import p401T3.InterfaceC6277a;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p924w4.C24297c;
import p924w4.InterfaceC24302h;

/* JADX INFO: renamed from: Dg.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0865i implements InterfaceC6277a, InterfaceC24302h {

    /* JADX INFO: renamed from: a */
    public final Object f2891a;

    public /* synthetic */ C0865i(Object obj) {
        this.f2891a = obj;
    }

    @Override // p401T3.InterfaceC6277a
    /* JADX INFO: renamed from: a */
    public AbstractC6765E mo1526a(long j10) {
        int iM1532g = m1532g(j10);
        if (iM1532g == 0) {
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            return C6809l0.f23112e;
        }
        C24297c c24297c = (C24297c) ((ArrayList) this.f2891a).get(iM1532g - 1);
        long j11 = c24297c.f82040d;
        if (j11 == C16311C.TIME_UNSET || j10 < j11) {
            return c24297c.f82037a;
        }
        AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
        return C6809l0.f23112e;
    }

    @Override // p401T3.InterfaceC6277a
    /* JADX INFO: renamed from: b */
    public long mo1527b(long j10) {
        ArrayList arrayList = (ArrayList) this.f2891a;
        if (arrayList.isEmpty() || j10 < ((C24297c) arrayList.get(0)).f82038b) {
            return C16311C.TIME_UNSET;
        }
        for (int i10 = 1; i10 < arrayList.size(); i10++) {
            long j11 = ((C24297c) arrayList.get(i10)).f82038b;
            if (j10 == j11) {
                return j11;
            }
            if (j10 < j11) {
                C24297c c24297c = (C24297c) arrayList.get(i10 - 1);
                long j12 = c24297c.f82040d;
                return (j12 == C16311C.TIME_UNSET || j12 > j10) ? c24297c.f82038b : j12;
            }
        }
        C24297c c24297c2 = (C24297c) C5173M.m7511d(arrayList);
        long j13 = c24297c2.f82040d;
        return (j13 == C16311C.TIME_UNSET || j10 < j13) ? c24297c2.f82038b : j13;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    @Override // p401T3.InterfaceC6277a
    /* JADX INFO: renamed from: c */
    public boolean mo1528c(C24297c c24297c, long j10) {
        boolean z10;
        long j11 = c24297c.f82038b;
        C1255m.m2200n(j11 != C16311C.TIME_UNSET);
        if (j11 <= j10) {
            long j12 = c24297c.f82040d;
            if (j12 == C16311C.TIME_UNSET || j10 < j12) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        ArrayList arrayList = (ArrayList) this.f2891a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j11 >= ((C24297c) arrayList.get(size)).f82038b) {
                arrayList.add(size + 1, c24297c);
                return z10;
            }
            if (((C24297c) arrayList.get(size)).f82038b <= j10) {
                z10 = false;
            }
        }
        arrayList.add(0, c24297c);
        return z10;
    }

    @Override // p401T3.InterfaceC6277a
    public void clear() {
        ((ArrayList) this.f2891a).clear();
    }

    @Override // p401T3.InterfaceC6277a
    /* JADX INFO: renamed from: d */
    public long mo1529d(long j10) {
        ArrayList arrayList = (ArrayList) this.f2891a;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j10 < ((C24297c) arrayList.get(0)).f82038b) {
            return ((C24297c) arrayList.get(0)).f82038b;
        }
        for (int i10 = 1; i10 < arrayList.size(); i10++) {
            C24297c c24297c = (C24297c) arrayList.get(i10);
            if (j10 < c24297c.f82038b) {
                long j11 = ((C24297c) arrayList.get(i10 - 1)).f82040d;
                long j12 = c24297c.f82038b;
                return (j11 == C16311C.TIME_UNSET || j11 <= j10 || j11 >= j12) ? j12 : j11;
            }
        }
        long j13 = ((C24297c) C5173M.m7511d(arrayList)).f82040d;
        if (j13 == C16311C.TIME_UNSET || j10 >= j13) {
            return Long.MIN_VALUE;
        }
        return j13;
    }

    @Override // p401T3.InterfaceC6277a
    /* JADX INFO: renamed from: e */
    public void mo1530e(long j10) {
        int iM1532g = m1532g(j10);
        if (iM1532g == 0) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.f2891a;
        long j11 = ((C24297c) arrayList.get(iM1532g - 1)).f82040d;
        if (j11 == C16311C.TIME_UNSET || j11 >= j10) {
            iM1532g--;
        }
        arrayList.subList(0, iM1532g).clear();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public EnumC18475a m1531f(C9468K.b bVar, AbstractC18775c abstractC18775c) {
        C9498q c9498q;
        if (abstractC18775c instanceof C9498q) {
            c9498q = (C9498q) abstractC18775c;
            int i10 = c9498q.f34314c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9498q.f34314c = i10 - Integer.MIN_VALUE;
            } else {
                c9498q = new C9498q(this, abstractC18775c);
            }
        } else {
            c9498q = new C9498q(this, abstractC18775c);
        }
        Object obj = c9498q.f34312a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9498q.f34314c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c9498q.f34314c = 1;
            if (((C4901y0) this.f2891a).collect(bVar, c9498q) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }

    /* JADX INFO: renamed from: g */
    public int m1532g(long j10) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) this.f2891a;
            if (i10 >= arrayList.size()) {
                return arrayList.size();
            }
            if (j10 < ((C24297c) arrayList.get(i10)).f82038b) {
                return i10;
            }
            i10++;
        }
    }

    @Override // p924w4.InterfaceC24302h
    public List getCues(long j10) {
        return j10 >= 0 ? (List) this.f2891a : Collections.EMPTY_LIST;
    }

    @Override // p924w4.InterfaceC24302h
    public long getEventTime(int i10) {
        C1255m.m2200n(i10 == 0);
        return 0L;
    }

    @Override // p924w4.InterfaceC24302h
    public int getEventTimeCount() {
        return 1;
    }

    @Override // p924w4.InterfaceC24302h
    public int getNextEventTimeIndex(long j10) {
        return j10 < 0 ? 0 : -1;
    }

    /* JADX INFO: renamed from: h */
    public void m1533h(Set tableIds) {
        C4901y0 c4901y0;
        Object value;
        int[] iArr;
        C19981l.m26525g(tableIds, "tableIds");
        if (tableIds.isEmpty()) {
            return;
        }
        do {
            c4901y0 = (C4901y0) this.f2891a;
            value = c4901y0.getValue();
            int[] iArr2 = (int[]) value;
            int length = iArr2.length;
            iArr = new int[length];
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = tableIds.contains(Integer.valueOf(i10)) ? iArr2[i10] + 1 : iArr2[i10];
            }
        } while (!c4901y0.compareAndSet(value, iArr));
    }

    public C0865i() {
        this.f2891a = new ArrayList();
    }

    public C0865i(int i10) {
        this.f2891a = C4903z0.m7132a(new int[i10]);
    }
}
