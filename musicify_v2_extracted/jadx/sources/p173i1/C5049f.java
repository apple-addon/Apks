package p173i1;

import B0.c;
import F.E;
import F.H;
import O0.i;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p252m1.A;

/* JADX INFO: renamed from: i1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5049f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f59482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f59483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f59484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f59485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f59486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final H<i.c> f59487f = new H<>((Object) null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C5057n f59488g = new C5057n();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final E<H<C5056m>> f59489h = new E<>(10);

    /* JADX INFO: renamed from: i1.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ i.c f59491b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(i.c cVar) {
            super(0);
            this.f59491b = cVar;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            C5049f.this.d(this.f59491b);
            return Unit.f62964a;
        }
    }

    public C5049f(A a10) {
        this.f59482a = a10;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f  */
    public final void a(long j10, List<? extends i.c> list, boolean z10) {
        E<H<C5056m>> e10;
        long[] jArr;
        C5056m c5056m;
        H<C5056m> hB;
        C5056m c5056m2;
        C5057n c5057n = this.f59488g;
        int size = list.size();
        C5057n c5057n2 = c5057n;
        boolean z11 = true;
        int i10 = 0;
        while (true) {
            e10 = this.f59489h;
            if (i10 >= size) {
                break;
            }
            i.c cVar = list.get(i10);
            if (cVar.f14366H) {
                cVar.f14378y = new a(cVar);
                if (z11) {
                    c<C5056m> cVar2 = c5057n2.f59516a;
                    C5056m[] c5056mArr = cVar2.f755a;
                    int i11 = cVar2.f757c;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= i11) {
                            c5056m2 = null;
                            break;
                        }
                        c5056m2 = c5056mArr[i12];
                        if (l.c(c5056m2.f59508c, cVar)) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                    c5056m = c5056m2;
                    if (c5056m != null) {
                        c5056m.f59514i = true;
                        c5056m.f59509d.a(j10);
                        if (z10) {
                            H<C5056m> hB2 = e10.b(j10);
                            if (hB2 == null) {
                                hB2 = new H<>((Object) null);
                                e10.g(j10, hB2);
                            }
                            hB2.g(c5056m);
                        }
                    } else {
                        z11 = false;
                        c5056m = new C5056m(cVar);
                        c5056m.f59509d.a(j10);
                        if (z10) {
                            hB = e10.b(j10);
                            if (hB == null) {
                                hB = new H<>((Object) null);
                                e10.g(j10, hB);
                            }
                            hB.g(c5056m);
                        }
                        c5057n2.f59516a.e(c5056m);
                    }
                } else {
                    c5056m = new C5056m(cVar);
                    c5056m.f59509d.a(j10);
                    if (z10) {
                        hB = e10.b(j10);
                        if (hB == null) {
                            hB = new H<>((Object) null);
                            e10.g(j10, hB);
                        }
                        hB.g(c5056m);
                    }
                    c5057n2.f59516a.e(c5056m);
                }
                c5057n2 = c5056m;
            }
            i10++;
        }
        if (z10) {
            long[] jArr2 = e10.f3664b;
            Object[] objArr = e10.f3665c;
            long[] jArr3 = e10.f3663a;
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
                                H<C5056m> h3 = (H) objArr[i17];
                                c<C5056m> cVar3 = c5057n.f59516a;
                                C5056m[] c5056mArr2 = cVar3.f755a;
                                int i18 = cVar3.f757c;
                                for (int i19 = 0; i19 < i18; i19++) {
                                    c5056mArr2[i19].f(j12, h3);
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
        e10.c();
    }

    public final boolean b(C5053j c5053j, boolean z10) {
        C5057n c5057n = this.f59488g;
        if (!c5057n.a(c5053j.f59497a, this.f59482a, c5053j, z10)) {
            return false;
        }
        boolean z11 = true;
        this.f59483b = true;
        c<C5056m> cVar = c5057n.f59516a;
        C5056m[] c5056mArr = cVar.f755a;
        int i10 = cVar.f757c;
        boolean z12 = false;
        for (int i11 = 0; i11 < i10; i11++) {
            z12 = c5056mArr[i11].e(c5053j, z10) || z12;
        }
        C5056m[] c5056mArr2 = cVar.f755a;
        int i12 = cVar.f757c;
        boolean z13 = false;
        for (int i13 = 0; i13 < i12; i13++) {
            z13 = c5056mArr2[i13].d(c5053j) || z13;
        }
        c5057n.b(c5053j);
        if (!z13 && !z12) {
            z11 = false;
        }
        this.f59483b = false;
        if (this.f59486e) {
            this.f59486e = false;
            H<i.c> h3 = this.f59487f;
            int i14 = h3.f3527b;
            for (int i15 = 0; i15 < i14; i15++) {
                d(h3.b(i15));
            }
            h3.j();
        }
        if (this.f59484c) {
            this.f59484c = false;
            c();
        }
        if (this.f59485d) {
            this.f59485d = false;
            c5057n.f59516a.o();
        }
        return z11;
    }

    public final void c() {
        if (this.f59483b) {
            this.f59484c = true;
            return;
        }
        C5057n c5057n = this.f59488g;
        c<C5056m> cVar = c5057n.f59516a;
        C5056m[] c5056mArr = cVar.f755a;
        int i10 = cVar.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            c5056mArr[i11].c();
        }
        if (this.f59485d) {
            this.f59485d = true;
        } else {
            c5057n.f59516a.o();
        }
    }

    public final void d(i.c cVar) {
        if (this.f59483b) {
            this.f59486e = true;
            this.f59487f.g(cVar);
            return;
        }
        C5057n c5057n = this.f59488g;
        H<C5057n> h3 = c5057n.f59517b;
        h3.j();
        h3.g(c5057n);
        while (h3.e()) {
            C5057n c5057nL = h3.l(h3.f3527b - 1);
            int i10 = 0;
            while (true) {
                c<C5056m> cVar2 = c5057nL.f59516a;
                if (i10 < cVar2.f757c) {
                    C5056m c5056m = cVar2.f755a[i10];
                    if (l.c(c5056m.f59508c, cVar)) {
                        c5057nL.f59516a.s(c5056m);
                        c5056m.c();
                    } else {
                        h3.g(c5056m);
                        i10++;
                    }
                }
            }
        }
    }
}
