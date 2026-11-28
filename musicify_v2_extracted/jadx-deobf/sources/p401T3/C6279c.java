package p401T3;

import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import p025B3.C0229a;
import p112F3.C1255m;
import p195J3.C2509l;
import p195J3.C2511m;
import p434Uf.AbstractC6765E;
import p434Uf.C6801h0;
import p434Uf.C6809l0;
import p434Uf.C6812n;
import p434Uf.C6817p0;
import p434Uf.C6830w;
import p924w4.C24297c;

/* JADX INFO: renamed from: T3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6279c implements InterfaceC6277a {

    /* JADX INFO: renamed from: b */
    public static final C6830w f21077b;

    /* JADX INFO: renamed from: a */
    public final ArrayList f21078a = new ArrayList();

    static {
        C6801h0 c6801h0 = C6801h0.f23084a;
        C2509l c2509l = new C2509l();
        c6801h0.getClass();
        C6812n c6812n = new C6812n(c2509l, c6801h0);
        C6817p0 c6817p0 = C6817p0.f23148a;
        C2511m c2511m = new C2511m(1);
        c6817p0.getClass();
        f21077b = new C6830w(c6812n, new C6812n(c2511m, c6817p0));
    }

    @Override // p401T3.InterfaceC6277a
    /* JADX INFO: renamed from: a */
    public final AbstractC6765E<C0229a> mo1526a(long j10) {
        ArrayList arrayList = this.f21078a;
        if (!arrayList.isEmpty()) {
            if (j10 >= ((C24297c) arrayList.get(0)).f82038b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    C24297c c24297c = (C24297c) arrayList.get(i10);
                    if (j10 >= c24297c.f82038b && j10 < c24297c.f82040d) {
                        arrayList2.add(c24297c);
                    }
                    if (j10 < c24297c.f82038b) {
                        break;
                    }
                }
                C6809l0 c6809l0M9122I = AbstractC6765E.m9122I(f21077b, arrayList2);
                AbstractC6765E.a aVar = new AbstractC6765E.a();
                for (int i11 = 0; i11 < c6809l0M9122I.f23114d; i11++) {
                    aVar.m9113e(((C24297c) c6809l0M9122I.get(i11)).f82037a);
                }
                return aVar.m9128g();
            }
        }
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        return C6809l0.f23112e;
    }

    @Override // p401T3.InterfaceC6277a
    /* JADX INFO: renamed from: b */
    public final long mo1527b(long j10) {
        ArrayList arrayList = this.f21078a;
        if (arrayList.isEmpty()) {
            return C16311C.TIME_UNSET;
        }
        if (j10 < ((C24297c) arrayList.get(0)).f82038b) {
            return C16311C.TIME_UNSET;
        }
        long jMax = ((C24297c) arrayList.get(0)).f82038b;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j11 = ((C24297c) arrayList.get(i10)).f82038b;
            long j12 = ((C24297c) arrayList.get(i10)).f82040d;
            if (j12 > j10) {
                if (j11 > j10) {
                    break;
                }
                jMax = Math.max(jMax, j11);
            } else {
                jMax = Math.max(jMax, j12);
            }
        }
        return jMax;
    }

    @Override // p401T3.InterfaceC6277a
    /* JADX INFO: renamed from: c */
    public final boolean mo1528c(C24297c c24297c, long j10) {
        long j11 = c24297c.f82038b;
        C1255m.m2200n(j11 != C16311C.TIME_UNSET);
        C1255m.m2200n(c24297c.f82039c != C16311C.TIME_UNSET);
        boolean z10 = j11 <= j10 && j10 < c24297c.f82040d;
        ArrayList arrayList = this.f21078a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j11 >= ((C24297c) arrayList.get(size)).f82038b) {
                arrayList.add(size + 1, c24297c);
                return z10;
            }
        }
        arrayList.add(0, c24297c);
        return z10;
    }

    @Override // p401T3.InterfaceC6277a
    public final void clear() {
        this.f21078a.clear();
    }

    @Override // p401T3.InterfaceC6277a
    /* JADX INFO: renamed from: d */
    public final long mo1529d(long j10) {
        int i10 = 0;
        long jMin = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.f21078a;
            if (i10 >= arrayList.size()) {
                break;
            }
            long j11 = ((C24297c) arrayList.get(i10)).f82038b;
            long j12 = ((C24297c) arrayList.get(i10)).f82040d;
            if (j10 < j11) {
                if (jMin != C16311C.TIME_UNSET) {
                    jMin = Math.min(jMin, j11);
                    break;
                }
                jMin = j11;
                break;
            }
            if (j10 < j12) {
                jMin = jMin == C16311C.TIME_UNSET ? j12 : Math.min(jMin, j12);
            }
            i10++;
        }
        if (jMin != C16311C.TIME_UNSET) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // p401T3.InterfaceC6277a
    /* JADX INFO: renamed from: e */
    public final void mo1530e(long j10) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f21078a;
            if (i10 >= arrayList.size()) {
                return;
            }
            long j11 = ((C24297c) arrayList.get(i10)).f82038b;
            if (j10 > j11 && j10 > ((C24297c) arrayList.get(i10)).f82040d) {
                arrayList.remove(i10);
                i10--;
            } else if (j10 < j11) {
                return;
            }
            i10++;
        }
    }
}
