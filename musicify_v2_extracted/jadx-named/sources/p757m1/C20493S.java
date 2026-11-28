package p757m1;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p022B0.C0212c;
import p108F.C1184K;
import p295O1.C4287a;
import p295O1.EnumC4300n;
import p786o1.C20956E;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: m1.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20493S extends C20956E.e {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20488P f66554b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21237p<InterfaceC20485N0, C4287a, InterfaceC20510b0> f66555c;

    /* JADX INFO: renamed from: m1.S$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC20510b0 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC20510b0 f66556a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20488P f66557b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f66558c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC20510b0 f66559d;

        public a(InterfaceC20510b0 interfaceC20510b0, C20488P c20488p, int i10, InterfaceC20510b0 interfaceC20510b1) {
            this.f66557b = c20488p;
            this.f66558c = i10;
            this.f66559d = interfaceC20510b1;
            this.f66556a = interfaceC20510b0;
        }

        @Override // p757m1.InterfaceC20510b0
        /* JADX INFO: renamed from: e */
        public final int mo8763e() {
            return this.f66556a.mo8763e();
        }

        @Override // p757m1.InterfaceC20510b0
        /* JADX INFO: renamed from: g */
        public final int mo8764g() {
            return this.f66556a.mo8764g();
        }

        @Override // p757m1.InterfaceC20510b0
        /* JADX INFO: renamed from: j */
        public final Map<AbstractC20507a, Integer> mo8765j() {
            return this.f66556a.mo8765j();
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0073 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:24:0x0075 A[LOOP:0: B:5:0x0017->B:24:0x0075, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:28:0x0078 A[EDGE_INSN: B:28:0x0078->B:25:0x0078 BREAK  A[LOOP:0: B:5:0x0017->B:24:0x0075], SYNTHETIC] */
        @Override // p757m1.InterfaceC20510b0
        /* JADX INFO: renamed from: n */
        public final void mo8766n() {
            C20488P c20488p = this.f66557b;
            c20488p.f66520e = this.f66558c;
            this.f66559d.mo8766n();
            C1184K<Object, C20483M0.b> c1184k = c20488p.f66527x;
            long[] jArr = c1184k.f3557a;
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
                                Object obj = c1184k.f3558b[i13];
                                C20483M0.b bVar = (C20483M0.b) c1184k.f3559c[i13];
                                C0212c<Object> c0212c = c20488p.f66528y;
                                int iM410r = c0212c.m410r(obj);
                                if (iM410r < 0 || iM410r >= c20488p.f66520e) {
                                    if (iM410r >= 0) {
                                        Object obj2 = C20479K0.f66494b;
                                        Object[] objArr = c0212c.f732a;
                                        Object obj3 = objArr[iM410r];
                                        objArr[iM410r] = obj2;
                                    }
                                    if (c20488p.f66525k.m2069a(obj)) {
                                        bVar.dispose();
                                    }
                                    c1184k.m2045l(i13);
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
            c20488p.m27042h(c20488p.f66519d);
        }

        @Override // p757m1.InterfaceC20510b0
        /* JADX INFO: renamed from: o */
        public final InterfaceC21233l<InterfaceC20473H0, Unit> mo8804o() {
            return this.f66556a.mo8804o();
        }
    }

    /* JADX INFO: renamed from: m1.S$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC20510b0 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC20510b0 f66560a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20488P f66561b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f66562c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC20510b0 f66563d;

        public b(InterfaceC20510b0 interfaceC20510b0, C20488P c20488p, int i10, InterfaceC20510b0 interfaceC20510b1) {
            this.f66561b = c20488p;
            this.f66562c = i10;
            this.f66563d = interfaceC20510b1;
            this.f66560a = interfaceC20510b0;
        }

        @Override // p757m1.InterfaceC20510b0
        /* JADX INFO: renamed from: e */
        public final int mo8763e() {
            return this.f66560a.mo8763e();
        }

        @Override // p757m1.InterfaceC20510b0
        /* JADX INFO: renamed from: g */
        public final int mo8764g() {
            return this.f66560a.mo8764g();
        }

        @Override // p757m1.InterfaceC20510b0
        /* JADX INFO: renamed from: j */
        public final Map<AbstractC20507a, Integer> mo8765j() {
            return this.f66560a.mo8765j();
        }

        @Override // p757m1.InterfaceC20510b0
        /* JADX INFO: renamed from: n */
        public final void mo8766n() {
            C20488P c20488p = this.f66561b;
            c20488p.f66519d = this.f66562c;
            this.f66563d.mo8766n();
            if (c20488p.f66516a.f68164j == null) {
                c20488p.m27042h(c20488p.f66519d);
            }
        }

        @Override // p757m1.InterfaceC20510b0
        /* JADX INFO: renamed from: o */
        public final InterfaceC21233l<InterfaceC20473H0, Unit> mo8804o() {
            return this.f66560a.mo8804o();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C20493S(C20488P c20488p, InterfaceC21237p<? super InterfaceC20485N0, ? super C4287a, ? extends InterfaceC20510b0> interfaceC21237p, String str) {
        super(str);
        this.f66554b = c20488p;
        this.f66555c = interfaceC21237p;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
        C20488P c20488p = this.f66554b;
        EnumC4300n layoutDirection = interfaceC20514d0.getLayoutDirection();
        C20488P.c cVar = c20488p.f66523h;
        cVar.f66539a = layoutDirection;
        cVar.f66540b = interfaceC20514d0.getDensity();
        cVar.f66541c = interfaceC20514d0.mo6325y1();
        boolean zMo9773k0 = interfaceC20514d0.mo9773k0();
        InterfaceC21237p<InterfaceC20485N0, C4287a, InterfaceC20510b0> interfaceC21237p = this.f66555c;
        if (zMo9773k0 || c20488p.f66516a.f68164j == null) {
            c20488p.f66519d = 0;
            InterfaceC20510b0 interfaceC20510b0Invoke = interfaceC21237p.invoke(cVar, new C4287a(j10));
            return new b(interfaceC20510b0Invoke, c20488p, c20488p.f66519d, interfaceC20510b0Invoke);
        }
        c20488p.f66520e = 0;
        InterfaceC20510b0 interfaceC20510b0Invoke2 = interfaceC21237p.invoke(c20488p.f66524j, new C4287a(j10));
        return new a(interfaceC20510b0Invoke2, c20488p, c20488p.f66520e, interfaceC20510b0Invoke2);
    }
}
