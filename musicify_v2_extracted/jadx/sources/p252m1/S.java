package p252m1;

import B0.c;
import F.K;
import O1.n;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p291o1.E;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S extends E.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P f64903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p<N0, O1.a, InterfaceC5436b0> f64904c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC5436b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC5436b0 f64905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ P f64906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f64907c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC5436b0 f64908d;

        public a(InterfaceC5436b0 interfaceC5436b0, P p8, int i10, InterfaceC5436b0 interfaceC5436b1) {
            this.f64906b = p8;
            this.f64907c = i10;
            this.f64908d = interfaceC5436b1;
            this.f64905a = interfaceC5436b0;
        }

        @Override // p252m1.InterfaceC5436b0
        public final int e() {
            return this.f64905a.e();
        }

        @Override // p252m1.InterfaceC5436b0
        public final int g() {
            return this.f64905a.g();
        }

        @Override // p252m1.InterfaceC5436b0
        public final Map<AbstractC5433a, Integer> j() {
            return this.f64905a.j();
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0073 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:24:0x0075 A[LOOP:0: B:5:0x0017->B:24:0x0075, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:28:0x0078 A[EDGE_INSN: B:28:0x0078->B:25:0x0078 BREAK  A[LOOP:0: B:5:0x0017->B:24:0x0075], SYNTHETIC] */
        @Override // p252m1.InterfaceC5436b0
        public final void n() {
            P p8 = this.f64906b;
            p8.f64870e = this.f64907c;
            this.f64908d.n();
            K<Object, M0.b> k10 = p8.f64876x;
            long[] jArr = k10.f3547a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length) {
                            break;
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                int i13 = (i10 << 3) + i12;
                                Object obj = k10.f3548b[i13];
                                M0.b bVar = (M0.b) k10.f3549c[i13];
                                c<Object> cVar = p8.f64877y;
                                int iR = cVar.r(obj);
                                if (iR < 0 || iR >= p8.f64870e) {
                                    if (iR >= 0) {
                                        Object obj2 = K0.f64844b;
                                        Object[] objArr = cVar.f755a;
                                        Object obj3 = objArr[iR];
                                        objArr[iR] = obj2;
                                    }
                                    if (p8.f64875k.a(obj)) {
                                        bVar.dispose();
                                    }
                                    k10.l(i13);
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 != length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
            p8.h(p8.f64869d);
        }

        @Override // p252m1.InterfaceC5436b0
        public final l<H0, Unit> o() {
            return this.f64905a.o();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC5436b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC5436b0 f64909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ P f64910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f64911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC5436b0 f64912d;

        public b(InterfaceC5436b0 interfaceC5436b0, P p8, int i10, InterfaceC5436b0 interfaceC5436b1) {
            this.f64910b = p8;
            this.f64911c = i10;
            this.f64912d = interfaceC5436b1;
            this.f64909a = interfaceC5436b0;
        }

        @Override // p252m1.InterfaceC5436b0
        public final int e() {
            return this.f64909a.e();
        }

        @Override // p252m1.InterfaceC5436b0
        public final int g() {
            return this.f64909a.g();
        }

        @Override // p252m1.InterfaceC5436b0
        public final Map<AbstractC5433a, Integer> j() {
            return this.f64909a.j();
        }

        @Override // p252m1.InterfaceC5436b0
        public final void n() {
            P p8 = this.f64910b;
            p8.f64869d = this.f64911c;
            this.f64912d.n();
            if (p8.f64866a.f66495j == null) {
                p8.h(p8.f64869d);
            }
        }

        @Override // p252m1.InterfaceC5436b0
        public final l<H0, Unit> o() {
            return this.f64909a.o();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public S(P p8, p<? super N0, ? super O1.a, ? extends InterfaceC5436b0> pVar, String str) {
        super(str);
        this.f64903b = p8;
        this.f64904c = pVar;
    }

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10) {
        P p8 = this.f64903b;
        n layoutDirection = interfaceC5440d0.getLayoutDirection();
        P.c cVar = p8.f64873h;
        cVar.f64888a = layoutDirection;
        cVar.f64889b = interfaceC5440d0.getDensity();
        cVar.f64890c = interfaceC5440d0.y1();
        boolean zK0 = interfaceC5440d0.k0();
        p<N0, O1.a, InterfaceC5436b0> pVar = this.f64904c;
        if (zK0 || p8.f64866a.f66495j == null) {
            p8.f64869d = 0;
            InterfaceC5436b0 interfaceC5436b0Invoke = pVar.invoke(cVar, new O1.a(j10));
            return new b(interfaceC5436b0Invoke, p8, p8.f64869d, interfaceC5436b0Invoke);
        }
        p8.f64870e = 0;
        InterfaceC5436b0 interfaceC5436b0Invoke2 = pVar.invoke(p8.f64874j, new O1.a(j10));
        return new a(interfaceC5436b0Invoke2, p8, p8.f64870e, interfaceC5436b0Invoke2);
    }
}
