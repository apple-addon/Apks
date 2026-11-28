package p924w4;

import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p025B3.C0229a;
import p047C3.C0519d0;
import p047C3.C0550x;
import p112F3.C1255m;
import p118F9.C1362h;
import p434Uf.AbstractC6765E;
import p434Uf.C6801h0;
import p434Uf.C6809l0;
import p434Uf.C6812n;

/* JADX INFO: renamed from: w4.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24298d implements InterfaceC24302h {

    /* JADX INFO: renamed from: c */
    public static final C6812n f82041c;

    /* JADX INFO: renamed from: a */
    public final AbstractC6765E<AbstractC6765E<C0229a>> f82042a;

    /* JADX INFO: renamed from: b */
    public final long[] f82043b;

    static {
        C6801h0 c6801h0 = C6801h0.f23084a;
        C1362h c1362h = new C1362h(5);
        c6801h0.getClass();
        f82041c = new C6812n(c1362h, c6801h0);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00f0  */
    public C24298d(C6809l0 c6809l0) {
        int i10 = 0;
        boolean z10 = true;
        int i11 = c6809l0.f23114d;
        if (i11 == 1) {
            AbstractC6765E.b bVarListIterator = c6809l0.listIterator(0);
            Object next = bVarListIterator.next();
            if (bVarListIterator.hasNext()) {
                StringBuilder sb2 = new StringBuilder("expected one element but was: <");
                sb2.append(next);
                while (i10 < 4 && bVarListIterator.hasNext()) {
                    sb2.append(", ");
                    sb2.append(bVarListIterator.next());
                    i10++;
                }
                if (bVarListIterator.hasNext()) {
                    sb2.append(", ...");
                }
                sb2.append('>');
                throw new IllegalArgumentException(sb2.toString());
            }
            C24297c c24297c = (C24297c) next;
            long j10 = c24297c.f82038b;
            long j11 = j10 == C16311C.TIME_UNSET ? 0L : j10;
            long j12 = c24297c.f82039c;
            AbstractC6765E<C0229a> abstractC6765E = c24297c.f82037a;
            if (j12 == C16311C.TIME_UNSET) {
                this.f82042a = AbstractC6765E.m9119E(abstractC6765E);
                this.f82043b = new long[]{j11};
                return;
            } else {
                AbstractC6765E.b bVar = AbstractC6765E.f22962b;
                this.f82042a = AbstractC6765E.m9120F(abstractC6765E, C6809l0.f23112e);
                this.f82043b = new long[]{j11, j12 + j11};
                return;
            }
        }
        long[] jArr = new long[i11 * 2];
        this.f82043b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        C6809l0 c6809l0M9122I = AbstractC6765E.m9122I(f82041c, c6809l0);
        int i12 = 0;
        while (i10 < c6809l0M9122I.f23114d) {
            C24297c c24297c2 = (C24297c) c6809l0M9122I.get(i10);
            long j13 = c24297c2.f82038b;
            j13 = j13 == C16311C.TIME_UNSET ? 0L : j13;
            long j14 = c24297c2.f82039c;
            long j15 = j13 + j14;
            AbstractC6765E<C0229a> abstractC6765E2 = c24297c2.f82037a;
            boolean z11 = z10;
            if (i12 != 0) {
                int i13 = i12 - 1;
                long j16 = this.f82043b[i13];
                if (j16 < j13) {
                    this.f82043b[i12] = j13;
                    arrayList.add(abstractC6765E2);
                    i12++;
                } else if (j16 == j13 && ((AbstractC6765E) arrayList.get(i13)).isEmpty()) {
                    arrayList.set(i13, abstractC6765E2);
                } else {
                    C0550x.m1062g("Truncating unsupported overlapping cues.");
                    this.f82043b[i13] = j13;
                    arrayList.set(i13, abstractC6765E2);
                }
            } else {
                this.f82043b[i12] = j13;
                arrayList.add(abstractC6765E2);
                i12++;
            }
            if (j14 != C16311C.TIME_UNSET) {
                this.f82043b[i12] = j15;
                arrayList.add(C6809l0.f23112e);
                i12++;
            }
            i10++;
            z10 = z11;
        }
        this.f82042a = AbstractC6765E.m9125y(arrayList);
    }

    @Override // p924w4.InterfaceC24302h
    public final List getCues(long j10) {
        int iM992f = C0519d0.m992f(this.f82043b, j10, false);
        if (iM992f != -1) {
            return this.f82042a.get(iM992f);
        }
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        return C6809l0.f23112e;
    }

    @Override // p924w4.InterfaceC24302h
    public final long getEventTime(int i10) {
        C1255m.m2200n(i10 < this.f82042a.size());
        return this.f82043b[i10];
    }

    @Override // p924w4.InterfaceC24302h
    public final int getEventTimeCount() {
        return this.f82042a.size();
    }

    @Override // p924w4.InterfaceC24302h
    public final int getNextEventTimeIndex(long j10) {
        int iM984b = C0519d0.m984b(this.f82043b, j10, false);
        if (iM984b < this.f82042a.size()) {
            return iM984b;
        }
        return -1;
    }
}
