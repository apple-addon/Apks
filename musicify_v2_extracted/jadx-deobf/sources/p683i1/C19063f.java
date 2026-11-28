package p683i1;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p108F.C1178E;
import p108F.C1181H;
import p294O0.InterfaceC4280i;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: i1.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19063f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20458A f61044a;

    /* JADX INFO: renamed from: b */
    public boolean f61045b;

    /* JADX INFO: renamed from: c */
    public boolean f61046c;

    /* JADX INFO: renamed from: d */
    public boolean f61047d;

    /* JADX INFO: renamed from: e */
    public boolean f61048e;

    /* JADX INFO: renamed from: f */
    public final C1181H<InterfaceC4280i.c> f61049f = new C1181H<>((Object) null);

    /* JADX INFO: renamed from: g */
    public final C19071n f61050g = new C19071n();

    /* JADX INFO: renamed from: h */
    public final C1178E<C1181H<C19070m>> f61051h = new C1178E<>(10);

    /* JADX INFO: renamed from: i1.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4280i.c f61053b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC4280i.c cVar) {
            super(0);
            this.f61053b = cVar;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C19063f.this.m25278d(this.f61053b);
            return Unit.f64582a;
        }
    }

    public C19063f(InterfaceC20458A interfaceC20458A) {
        this.f61044a = interfaceC20458A;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f  */
    /* JADX INFO: renamed from: a */
    public final void m25275a(long j10, List<? extends InterfaceC4280i.c> list, boolean z10) {
        C1178E<C1181H<C19070m>> c1178e;
        long[] jArr;
        C19070m c19070m;
        C1181H<C19070m> c1181hM2122b;
        C19070m c19070m2;
        C19071n c19071n = this.f61050g;
        int size = list.size();
        C19071n c19071n2 = c19071n;
        boolean z11 = true;
        int i10 = 0;
        while (true) {
            c1178e = this.f61051h;
            if (i10 >= size) {
                break;
            }
            InterfaceC4280i.c cVar = list.get(i10);
            if (cVar.f14548H) {
                cVar.f14561y = new a(cVar);
                if (z11) {
                    C0212c<C19070m> c0212c = c19071n2.f61078a;
                    C19070m[] c19070mArr = c0212c.f732a;
                    int i11 = c0212c.f734c;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= i11) {
                            c19070m2 = null;
                            break;
                        }
                        c19070m2 = c19070mArr[i12];
                        if (C19981l.m26521c(c19070m2.f61070c, cVar)) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                    c19070m = c19070m2;
                    if (c19070m != null) {
                        c19070m.f61076i = true;
                        c19070m.f61071d.m25613a(j10);
                        if (z10) {
                            C1181H<C19070m> c1181hM2122b2 = c1178e.m2122b(j10);
                            if (c1181hM2122b2 == null) {
                                c1181hM2122b2 = new C1181H<>((Object) null);
                                c1178e.m2013g(j10, c1181hM2122b2);
                            }
                            c1181hM2122b2.m2024g(c19070m);
                        }
                    } else {
                        z11 = false;
                        c19070m = new C19070m(cVar);
                        c19070m.f61071d.m25613a(j10);
                        if (z10) {
                            c1181hM2122b = c1178e.m2122b(j10);
                            if (c1181hM2122b == null) {
                                c1181hM2122b = new C1181H<>((Object) null);
                                c1178e.m2013g(j10, c1181hM2122b);
                            }
                            c1181hM2122b.m2024g(c19070m);
                        }
                        c19071n2.f61078a.m403e(c19070m);
                    }
                } else {
                    c19070m = new C19070m(cVar);
                    c19070m.f61071d.m25613a(j10);
                    if (z10) {
                        c1181hM2122b = c1178e.m2122b(j10);
                        if (c1181hM2122b == null) {
                            c1181hM2122b = new C1181H<>((Object) null);
                            c1178e.m2013g(j10, c1181hM2122b);
                        }
                        c1181hM2122b.m2024g(c19070m);
                    }
                    c19071n2.f61078a.m403e(c19070m);
                }
                c19071n2 = c19070m;
            }
            i10++;
        }
        if (z10) {
            long[] jArr2 = c1178e.f3674b;
            Object[] objArr = c1178e.f3675c;
            long[] jArr3 = c1178e.f3673a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i13 = 0;
                while (true) {
                    long j11 = jArr3[i13];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i14 = 8;
                        int i15 = 8 - ((~(i13 - length)) >>> 31);
                        int i16 = 0;
                        while (i16 < i15) {
                            if ((255 & j11) < 128) {
                                int i17 = (i13 << 3) + i16;
                                long j12 = jArr2[i17];
                                C1181H<C19070m> c1181h = (C1181H) objArr[i17];
                                C0212c<C19070m> c0212c2 = c19071n.f61078a;
                                C19070m[] c19070mArr2 = c0212c2.f732a;
                                int i18 = c0212c2.f734c;
                                for (int i19 = 0; i19 < i18; i19++) {
                                    c19070mArr2[i19].m25293f(j12, c1181h);
                                }
                            }
                            j11 >>= i14;
                            i16++;
                            i14 = i14;
                            jArr2 = jArr2;
                        }
                        jArr = jArr2;
                        if (i15 != i14) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                    }
                    if (i13 == length) {
                        break;
                    }
                    i13++;
                    jArr2 = jArr;
                }
            }
        }
        c1178e.m2009c();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m25276b(C19067j c19067j, boolean z10) {
        C19071n c19071n = this.f61050g;
        if (!c19071n.mo25288a(c19067j.f61059a, this.f61044a, c19067j, z10)) {
            return false;
        }
        boolean z11 = true;
        this.f61045b = true;
        C0212c<C19070m> c0212c = c19071n.f61078a;
        C19070m[] c19070mArr = c0212c.f732a;
        int i10 = c0212c.f734c;
        boolean z12 = false;
        for (int i11 = 0; i11 < i10; i11++) {
            z12 = c19070mArr[i11].m25292e(c19067j, z10) || z12;
        }
        C19070m[] c19070mArr2 = c0212c.f732a;
        int i12 = c0212c.f734c;
        boolean z13 = false;
        for (int i13 = 0; i13 < i12; i13++) {
            z13 = c19070mArr2[i13].m25291d(c19067j) || z13;
        }
        c19071n.mo25289b(c19067j);
        if (!z13 && !z12) {
            z11 = false;
        }
        this.f61045b = false;
        if (this.f61048e) {
            this.f61048e = false;
            C1181H<InterfaceC4280i.c> c1181h = this.f61049f;
            int i14 = c1181h.f3537b;
            for (int i15 = 0; i15 < i14; i15++) {
                m25278d(c1181h.m2061b(i15));
            }
            c1181h.m2027j();
        }
        if (this.f61046c) {
            this.f61046c = false;
            m25277c();
        }
        if (this.f61047d) {
            this.f61047d = false;
            c19071n.f61078a.m408o();
        }
        return z11;
    }

    /* JADX INFO: renamed from: c */
    public final void m25277c() {
        if (this.f61045b) {
            this.f61046c = true;
            return;
        }
        C19071n c19071n = this.f61050g;
        C0212c<C19070m> c0212c = c19071n.f61078a;
        C19070m[] c19070mArr = c0212c.f732a;
        int i10 = c0212c.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            c19070mArr[i11].m25290c();
        }
        if (this.f61047d) {
            this.f61047d = true;
        } else {
            c19071n.f61078a.m408o();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m25278d(InterfaceC4280i.c cVar) {
        if (this.f61045b) {
            this.f61048e = true;
            this.f61049f.m2024g(cVar);
            return;
        }
        C19071n c19071n = this.f61050g;
        C1181H<C19071n> c1181h = c19071n.f61079b;
        c1181h.m2027j();
        c1181h.m2024g(c19071n);
        while (c1181h.m2064e()) {
            C19071n c19071nM2029l = c1181h.m2029l(c1181h.f3537b - 1);
            int i10 = 0;
            while (true) {
                C0212c<C19070m> c0212c = c19071nM2029l.f61078a;
                if (i10 < c0212c.f734c) {
                    C19070m c19070m = c0212c.f732a[i10];
                    if (C19981l.m26521c(c19070m.f61070c, cVar)) {
                        c19071nM2029l.f61078a.m411s(c19070m);
                        c19070m.m25290c();
                    } else {
                        c1181h.m2024g(c19070m);
                        i10++;
                    }
                }
            }
        }
    }
}
