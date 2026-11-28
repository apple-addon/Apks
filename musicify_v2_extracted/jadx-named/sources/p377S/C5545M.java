package p377S;

import ai.C8537n;
import kotlin.jvm.internal.C19981l;
import p108F.C1213h;
import p295O1.C4287a;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;

/* JADX INFO: renamed from: S.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5545M {

    /* JADX INFO: renamed from: a */
    public final C5564W f18856a;

    /* JADX INFO: renamed from: b */
    public final long f18857b;

    /* JADX INFO: renamed from: c */
    public final int f18858c;

    /* JADX INFO: renamed from: d */
    public final int f18859d;

    /* JADX INFO: renamed from: e */
    public final int f18860e;

    /* JADX INFO: renamed from: S.M$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC20506Z f18861a;

        /* JADX INFO: renamed from: b */
        public final AbstractC20556y0 f18862b;

        /* JADX INFO: renamed from: c */
        public final long f18863c;

        /* JADX INFO: renamed from: d */
        public boolean f18864d = true;

        public a(InterfaceC20506Z interfaceC20506Z, AbstractC20556y0 abstractC20556y0, long j10) {
            this.f18861a = interfaceC20506Z;
            this.f18862b = abstractC20556y0;
            this.f18863c = j10;
        }
    }

    /* JADX INFO: renamed from: S.M$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final boolean f18865a;

        /* JADX INFO: renamed from: b */
        public final boolean f18866b;

        public b(boolean z10, boolean z11) {
            this.f18865a = z10;
            this.f18866b = z11;
        }
    }

    public C5545M(C5564W c5564w, long j10, int i10, int i11, int i12) {
        this.f18856a = c5564w;
        this.f18857b = j10;
        this.f18858c = i10;
        this.f18859d = i11;
        this.f18860e = i12;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    /* JADX INFO: renamed from: a */
    public final a m8141a(b bVar, boolean z10, int i10, int i11, int i12, int i13) {
        a aVar;
        InterfaceC20506Z interfaceC20506Z;
        C1213h c1213h;
        AbstractC20556y0 abstractC20556y0;
        if (bVar.f18866b) {
            C5564W c5564w = this.f18856a;
            c5564w.getClass();
            int i14 = C5564W.a.f18931a[c5564w.f18924a.ordinal()];
            boolean z11 = true;
            if (i14 == 1 || i14 == 2) {
                aVar = null;
            } else {
                if (i14 != 3 && i14 != 4) {
                    throw new C8537n();
                }
                if (z10) {
                    interfaceC20506Z = c5564w.f18925b;
                    c1213h = c5564w.f18929f;
                    abstractC20556y0 = c5564w.f18926c;
                } else {
                    interfaceC20506Z = (i10 < -1 || i11 < 0) ? null : c5564w.f18927d;
                    c1213h = c5564w.f18930g;
                    abstractC20556y0 = c5564w.f18928e;
                }
                if (interfaceC20506Z == null) {
                    aVar = null;
                } else {
                    C19981l.m26522d(c1213h);
                    aVar = new a(interfaceC20506Z, abstractC20556y0, c1213h.f3645a);
                }
            }
            if (aVar != null) {
                if (i10 < 0 || (i13 != 0 && (i12 - ((int) (aVar.f18863c >> 32)) < 0 || i13 >= Integer.MAX_VALUE))) {
                    z11 = false;
                }
                aVar.f18864d = z11;
                return aVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005a, code lost:
    
        if ((((int) (r22 >> 32)) - ((int) (r12 >> 32))) < 0) goto L24;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b m8142b(boolean z10, int i10, long j10, C1213h c1213h, int i11, int i12, int i13, boolean z11, boolean z12) {
        long j11;
        int i14 = i12 + i13;
        if (c1213h == null) {
            return new b(true, true);
        }
        C5564W c5564w = this.f18856a;
        AbstractC5558T.a aVar = c5564w.f18924a;
        AbstractC5558T.a aVar2 = AbstractC5558T.a.Visible;
        long j12 = c1213h.f3645a;
        if (aVar != aVar2 && (i11 >= this.f18858c || ((int) (j10 & 4294967295L)) - ((int) (j12 & 4294967295L)) < 0)) {
            return new b(true, true);
        }
        int i15 = this.f18859d;
        int i16 = this.f18860e;
        long j13 = this.f18857b;
        if (i10 != 0) {
            if (i10 >= Integer.MAX_VALUE) {
                j11 = 4294967295L;
            } else {
                j11 = 4294967295L;
            }
            return z11 ? new b(true, true) : new b(true, m8142b(z10, 0, C1213h.m2113a(C4287a.m6453h(j13), (((int) (j10 & j11)) - i16) - i13), new C1213h(C1213h.m2113a(((int) (j12 >> 32)) - i15, (int) (j12 & j11))), i11 + 1, i14, 0, true, false).f18866b);
        }
        j11 = 4294967295L;
        int i17 = (int) (j12 & j11);
        int iMax = Math.max(i13, i17) + i12;
        C1213h c1213hM8161a = z12 ? null : c5564w.m8161a(i11, iMax, z10);
        if (c1213hM8161a == null || (i10 + 1 < Integer.MAX_VALUE && ((((int) (j10 >> 32)) - ((int) (j12 >> 32))) - i15) - ((int) (c1213hM8161a.f3645a >> 32)) >= 0)) {
            return new b(false, false);
        }
        if (z12) {
            return new b(true, true);
        }
        boolean z13 = m8142b(false, 0, C1213h.m2113a(C4287a.m6453h(j13), (((int) (j10 & j11)) - i16) - Math.max(i13, i17)), c1213hM8161a, i11 + 1, iMax, 0, true, true).f18866b;
        return new b(z13, z13);
    }
}
