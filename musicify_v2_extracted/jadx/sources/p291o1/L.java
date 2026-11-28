package p291o1;

import E1.M;
import F.K;
import O1.j;
import java.util.Arrays;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p252m1.A;
import p252m1.AbstractC5433a;
import p252m1.F0;
import p252m1.H0;
import p252m1.InterfaceC5436b0;
import p252m1.Q0;
import p252m1.X;
import p252m1.y0;
import p252m1.z0;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class L extends y0 implements W, Z {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final a f66547L = a.f66556a;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public K<F0, F.L<O0<E>>> f66548H;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f66549f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l<? super H0, Unit> f66550g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0 f66551h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f66552j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f66553k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final X f66554x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public F0 f66555y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements l<C0, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f66556a = new a(1);

        /* JADX WARN: Code duplicated, block: B:22:0x005c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:23:0x005e A[LOOP:0: B:13:0x0027->B:23:0x005e, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:29:0x0061 A[EDGE_INSN: B:29:0x0061->B:24:0x0061 BREAK  A[LOOP:0: B:13:0x0027->B:23:0x005e], SYNTHETIC] */
        @Override // p308oi.l
        public final Unit invoke(C0 c10) {
            C0 c11 = c10;
            if (c11.Z0()) {
                L l = c11.f66462b;
                if (!l.l) {
                    l<H0, Unit> lVarO = c11.f66461a.o();
                    K<F0, F.L<O0<E>>> k10 = l.f66548H;
                    if (lVarO != null) {
                        l.l0(c11, 9223372034707292159L, 0L);
                        l.f66550g = lVarO;
                    } else if (k10 != null) {
                        Object[] objArr = k10.f3549c;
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
                                            l.M0((F.L) objArr[(i10 << 3) + i12]);
                                        }
                                        j10 >>= 8;
                                    }
                                    if (i11 != 8) {
                                        break;
                                    }
                                    if (i10 != length) {
                                        break;
                                    }
                                    i10++;
                                }
                            }
                        }
                        k10.g();
                    }
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements H0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f66557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f66558b = 9223372034707292159L;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f66559c = 0;

        public b() {
        }

        @Override // p252m1.H0
        public final void C0(F0 f10, float f11) {
            L l = L.this;
            F0 f12 = l.f66555y;
            if (f12 == null) {
                f12 = new F0();
                l.f66555y = f12;
            }
            int iY = p042bi.n.Y(f12.f66517b, f10);
            if (iY >= 0) {
                float[] fArr = f12.f66518c;
                if (fArr[iY] != f11) {
                    fArr[iY] = f11;
                    f12.f66519d[iY] = 1;
                    return;
                } else {
                    byte[] bArr = f12.f66519d;
                    if (bArr[iY] == 2) {
                        bArr[iY] = 0;
                        return;
                    }
                    return;
                }
            }
            int i10 = f12.f66516a;
            F0[] f0Arr = f12.f66517b;
            if (i10 == f0Arr.length) {
                int i11 = i10 * 2;
                Object[] objArrCopyOf = Arrays.copyOf(f0Arr, i11);
                kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
                f12.f66517b = (F0[]) objArrCopyOf;
                float[] fArrCopyOf = Arrays.copyOf(f12.f66518c, i11);
                kotlin.jvm.internal.l.f(fArrCopyOf, "copyOf(...)");
                f12.f66518c = fArrCopyOf;
                byte[] bArrCopyOf = Arrays.copyOf(f12.f66519d, i11);
                kotlin.jvm.internal.l.f(bArrCopyOf, "copyOf(...)");
                f12.f66519d = bArrCopyOf;
            }
            f12.f66517b[i10] = f10;
            f12.f66519d[i10] = 3;
            f12.f66518c[i10] = f11;
            f12.f66516a++;
        }

        @Override // p252m1.H0
        public final A e1() {
            this.f66557a = true;
            L l = L.this;
            A aE1 = l.e1();
            if (j.b(this.f66558b, 9223372034707292159L)) {
                this.f66558b = M.s(aE1.y(0L));
                this.f66559c = aE1.a();
            }
            l.T1().f66496j0.b();
            return aE1;
        }

        @Override // O1.c
        public final float getDensity() {
            return L.this.getDensity();
        }

        @Override // O1.c
        public final float y1() {
            return L.this.y1();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f66562b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f66563c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C0 f66564d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j10, long j11, C0 c10) {
            super(0);
            this.f66562b = j10;
            this.f66563c = j11;
            this.f66564d = c10;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            L l = L.this;
            l.I0().f66557a = false;
            l.I0().f66558b = this.f66562b;
            l.I0().f66559c = this.f66563c;
            l<H0, Unit> lVarO = this.f66564d.f66461a.o();
            if (lVarO != null) {
                lVarO.invoke(l.I0());
            }
            return Unit.f62964a;
        }
    }

    public L() {
        z0.a aVar = z0.f65027a;
        this.f66554x = new X(this);
    }

    public static void J0(AbstractC5558d0 abstractC5558d0) {
        G g10;
        AbstractC5558d0 abstractC5558d1 = abstractC5558d0.f66711U;
        E e10 = abstractC5558d1 != null ? abstractC5558d1.f66708M : null;
        E e11 = abstractC5558d0.f66708M;
        if (!kotlin.jvm.internal.l.c(e10, e11)) {
            e11.f66496j0.f66543p.f66632a0.g();
            return;
        }
        InterfaceC5553b interfaceC5553bG = e11.f66496j0.f66543p.g();
        if (interfaceC5553bG == null || (g10 = ((T) interfaceC5553bG).f66632a0) == null) {
            return;
        }
        g10.g();
    }

    public abstract L A0();

    public abstract long B0();

    public final b I0() {
        b bVar = this.f66549f;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.f66549f = bVar2;
        return bVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M0(F.L<O0<E>> l) {
        E e10;
        Object[] objArr = l.f3555b;
        long[] jArr = l.f3554a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128 && (e10 = (E) ((O0) objArr[(i10 << 3) + i12]).get()) != null) {
                        if (k0()) {
                            e10.d0(false);
                        } else {
                            e10.f0(false);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public abstract void O0();

    @Override // p291o1.W
    public abstract E T1();

    /* JADX WARN: Code duplicated, block: B:47:0x0108  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void c0(E e10, F0 f10) {
        char c10;
        long j10;
        long j11;
        long j12;
        long[] jArr;
        long[] jArr2;
        long j13;
        int i10;
        char c11;
        long j14;
        long j15;
        int i11;
        int i12;
        int i13;
        K<F0, F.L<O0<E>>> k10 = this.f66548H;
        char c12 = 7;
        long j16 = -9187201950435737472L;
        int i14 = 8;
        if (k10 != null) {
            Object[] objArr = k10.f3549c;
            long[] jArr3 = k10.f3547a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i15 = 0;
                long j17 = 128;
                while (true) {
                    long j18 = jArr3[i15];
                    j11 = 255;
                    if ((((~j18) << c12) & j18 & j16) != j16) {
                        int i16 = 8 - ((~(i15 - length)) >>> 31);
                        int i17 = 0;
                        while (i17 < i16) {
                            if ((j18 & 255) < j17) {
                                c11 = c12;
                                F.L l = (F.L) objArr[(i15 << 3) + i17];
                                j14 = j16;
                                Object[] objArr2 = l.f3555b;
                                long[] jArr4 = l.f3554a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j15 = j17;
                                    int i18 = 0;
                                    int i19 = i14;
                                    while (true) {
                                        int i20 = length2;
                                        long j19 = jArr4[i18];
                                        jArr2 = jArr3;
                                        j13 = j18;
                                        if ((((~j19) << c11) & j19 & j14) != j14) {
                                            int i21 = 8 - ((~(i18 - i20)) >>> 31);
                                            int i22 = 0;
                                            while (i22 < i21) {
                                                if ((j19 & 255) < j15) {
                                                    int i23 = (i18 << 3) + i22;
                                                    E e11 = (E) ((O0) objArr2[i23]).get();
                                                    i12 = i22;
                                                    if (e11 != null) {
                                                        boolean zB = e11.b();
                                                        i13 = i17;
                                                        if (zB) {
                                                        }
                                                    } else {
                                                        i13 = i17;
                                                    }
                                                    l.m(i23);
                                                } else {
                                                    i12 = i22;
                                                    i13 = i17;
                                                }
                                                j19 >>= i19;
                                                i22 = i12 + 1;
                                                i17 = i13;
                                            }
                                            i10 = i17;
                                            if (i21 != i19) {
                                                break;
                                            }
                                        } else {
                                            i10 = i17;
                                        }
                                        length2 = i20;
                                        if (i18 == length2) {
                                            break;
                                        }
                                        i18++;
                                        jArr3 = jArr2;
                                        j18 = j13;
                                        i17 = i10;
                                        i19 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j13 = j18;
                                    i10 = i17;
                                    j15 = j17;
                                }
                                i11 = 8;
                            } else {
                                jArr2 = jArr3;
                                j13 = j18;
                                i10 = i17;
                                c11 = c12;
                                j14 = j16;
                                j15 = j17;
                                i11 = i14;
                            }
                            i14 = i11;
                            j18 = j13 >> i11;
                            c12 = c11;
                            j16 = j14;
                            j17 = j15;
                            i17 = i10 + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        c10 = c12;
                        j10 = j16;
                        j12 = j17;
                        if (i16 != i14) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        c10 = c12;
                        j10 = j16;
                        j12 = j17;
                    }
                    if (i15 == length) {
                        break;
                    }
                    i15++;
                    c12 = c10;
                    j16 = j10;
                    j17 = j12;
                    jArr3 = jArr;
                    i14 = 8;
                }
            } else {
                c10 = 7;
                j10 = -9187201950435737472L;
                j11 = 255;
                j12 = 128;
            }
        } else {
            c10 = 7;
            j10 = -9187201950435737472L;
            j11 = 255;
            j12 = 128;
        }
        K<F0, F.L<O0<E>>> k11 = this.f66548H;
        if (k11 != null) {
            long[] jArr5 = k11.f3547a;
            int length3 = jArr5.length - 2;
            if (length3 >= 0) {
                int i24 = 0;
                while (true) {
                    long j20 = jArr5[i24];
                    if ((((~j20) << c10) & j20 & j10) != j10) {
                        int i25 = 8 - ((~(i24 - length3)) >>> 31);
                        for (int i26 = 0; i26 < i25; i26++) {
                            if ((j20 & j11) < j12) {
                                int i27 = (i24 << 3) + i26;
                                if (((F.L) k11.f3549c[i27]).b()) {
                                    k11.l(i27);
                                }
                            }
                            j20 >>= 8;
                        }
                        if (i25 != 8) {
                            break;
                        }
                    }
                    if (i24 == length3) {
                        break;
                    } else {
                        i24++;
                    }
                }
            }
        }
        K<F0, F.L<O0<E>>> k12 = this.f66548H;
        if (k12 == null) {
            k12 = new K<>((Object) null);
            this.f66548H = k12;
        }
        F.L<O0<E>> lD = k12.d(f10);
        if (lD == null) {
            lD = new F.L<>((Object) null);
            k12.m(f10, lD);
        }
        lD.k(new O0<>(e10));
    }

    public abstract int e0(AbstractC5433a abstractC5433a);

    public abstract A e1();

    @Override // p252m1.InterfaceC5440d0
    public final InterfaceC5436b0 e2(int i10, int i11, Map map, androidx.compose.ui.platform.a.C0347a.c cVar, l lVar) {
        if ((i10 & (-16777216)) != 0 || ((-16777216) & i11) != 0) {
            p234l1.a.b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new M(i10, i11, map, cVar, lVar, this);
    }

    @Override // p252m1.InterfaceC5442e0
    public final int h(AbstractC5433a abstractC5433a) {
        int iE0;
        if (u0() && (iE0 = e0(abstractC5433a)) != Integer.MIN_VALUE) {
            return iE0 + ((int) (abstractC5433a instanceof Q0 ? this.f65023e >> 32 : this.f65023e & 4294967295L));
        }
        return Integer.MIN_VALUE;
    }

    @Override // p291o1.Z
    public final void k(boolean z10) {
        L lA0 = A0();
        E eT1 = lA0 != null ? lA0.T1() : null;
        if (kotlin.jvm.internal.l.c(eT1, T1())) {
            this.f66552j = z10;
            return;
        }
        if ((eT1 != null ? eT1.f66496j0.f66532d : null) != E.d.LayingOut) {
            if ((eT1 != null ? eT1.f66496j0.f66532d : null) != E.d.LookaheadLayingOut) {
                return;
            }
        }
        this.f66552j = z10;
    }

    @Override // p252m1.InterfaceC5474v
    public boolean k0() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0(C0 c10, long j10, long j11) {
        F.L<O0<E>> l;
        F.L<F0> l10;
        boolean z10;
        char c11;
        long j12;
        long j13;
        long j14;
        E e10;
        boolean z11;
        int i10;
        char c12;
        long j15;
        A0 snapshotObserver;
        K<F0, F.L<O0<E>>> k10 = this.f66548H;
        F0 f10 = this.f66555y;
        if (f10 == null) {
            f10 = new F0();
            this.f66555y = f10;
        }
        F0 f11 = f10;
        androidx.compose.ui.platform.a aVar = T1().f66468L;
        if (aVar != null && (snapshotObserver = aVar.getSnapshotObserver()) != null) {
            snapshotObserver.f66444a.c(c10, f66547L, new c(j10, j11, c10));
        }
        boolean zK0 = k0();
        int i11 = f11.f66516a;
        int i12 = 0;
        while (true) {
            l = f11.f66520e;
            l10 = f11.f66521f;
            if (i12 >= i11) {
                break;
            }
            byte b10 = f11.f66519d[i12];
            if (b10 == 3) {
                F0 f12 = f11.f66517b[i12];
                kotlin.jvm.internal.l.d(f12);
                l10.k(f12);
            } else if (b10 != 0 && k10 != null) {
                F0 f13 = f11.f66517b[i12];
                kotlin.jvm.internal.l.d(f13);
                F.L<O0<E>> lK = k10.k(f13);
                if (lK != null) {
                    l.j(lK);
                }
            }
            i12++;
        }
        int i13 = f11.f66516a;
        int i14 = 0;
        for (int i15 = 0; i15 < i13; i15++) {
            byte[] bArr = f11.f66519d;
            if (bArr[i15] == 2) {
                i14++;
            } else if (i14 > 0) {
                F0[] f0Arr = f11.f66517b;
                f0Arr[i15 - i14] = f0Arr[i15];
            }
            bArr[i15] = 2;
        }
        int i16 = f11.f66516a;
        for (int i17 = i16 - i14; i17 < i16; i17++) {
            f11.f66517b[i17] = null;
        }
        f11.f66516a -= i14;
        L lA0 = A0();
        Object[] objArr = l10.f3555b;
        long[] jArr = l10.f3554a;
        int length = jArr.length - 2;
        char c13 = 7;
        long j16 = -9187201950435737472L;
        int i18 = 8;
        if (length >= 0) {
            j13 = 128;
            int i19 = 0;
            while (true) {
                long j17 = jArr[i19];
                j14 = 255;
                if ((((~j17) << c13) & j17 & j16) != j16) {
                    int i20 = 8 - ((~(i19 - length)) >>> 31);
                    int i21 = 0;
                    while (i21 < i20) {
                        if ((j17 & 255) < 128) {
                            c12 = c13;
                            F0 f14 = (F0) objArr[(i19 << 3) + i21];
                            j15 = j16;
                            L l11 = lA0 == null ? this : lA0;
                            i10 = i18;
                            L l12 = l11;
                            while (true) {
                                F0 f15 = l12.f66555y;
                                if (f15 != null) {
                                    z11 = zK0;
                                    if (p042bi.n.N(f15.f66517b, f14)) {
                                        break;
                                    } else {
                                        break;
                                    }
                                }
                                z11 = zK0;
                                L lA1 = l12.A0();
                                if (lA1 == null) {
                                    break;
                                }
                                l12 = lA1;
                                zK0 = z11;
                            }
                            K<F0, F.L<O0<E>>> k11 = l12.f66548H;
                            F.L<O0<E>> lK2 = k11 != null ? k11.k(f14) : null;
                            if (lK2 != null) {
                                l11.M0(lK2);
                            }
                        } else {
                            z11 = zK0;
                            i10 = i18;
                            c12 = c13;
                            j15 = j16;
                        }
                        j17 >>= i10;
                        i21++;
                        c13 = c12;
                        j16 = j15;
                        i18 = i10;
                        zK0 = z11;
                    }
                    z10 = zK0;
                    c11 = c13;
                    j12 = j16;
                    if (i20 != i18) {
                        break;
                    }
                } else {
                    z10 = zK0;
                    c11 = c13;
                    j12 = j16;
                }
                if (i19 == length) {
                    break;
                }
                i19++;
                c13 = c11;
                j16 = j12;
                zK0 = z10;
                i18 = 8;
            }
        } else {
            z10 = zK0;
            c11 = 7;
            j12 = -9187201950435737472L;
            j13 = 128;
            j14 = 255;
        }
        l10.e();
        Object[] objArr2 = l.f3555b;
        long[] jArr2 = l.f3554a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i22 = 0;
            while (true) {
                long j18 = jArr2[i22];
                if ((((~j18) << c11) & j18 & j12) != j12) {
                    int i23 = 8 - ((~(i22 - length2)) >>> 31);
                    for (int i24 = 0; i24 < i23; i24++) {
                        if ((j18 & j14) < j13 && (e10 = (E) ((O0) objArr2[(i22 << 3) + i24]).get()) != null) {
                            if (z10) {
                                e10.d0(false);
                            } else {
                                e10.f0(false);
                            }
                        }
                        j18 >>= 8;
                    }
                    if (i23 != 8) {
                        break;
                    }
                }
                if (i22 == length2) {
                    break;
                } else {
                    i22++;
                }
            }
        }
        l.e();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[LOOP:0: B:11:0x001b->B:21:0x0052, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0055 A[EDGE_INSN: B:48:0x0055->B:22:0x0055 BREAK  A[LOOP:0: B:11:0x001b->B:21:0x0052], SYNTHETIC] */
    public final void n0(InterfaceC5436b0 interfaceC5436b0) {
        long j10;
        long j11;
        K<F0, F.L<O0<E>>> k10 = this.f66548H;
        if (this.l) {
            return;
        }
        l<H0, Unit> lVarO = interfaceC5436b0.o();
        if (lVarO != null) {
            boolean z10 = this.f66550g != lVarO;
            if (z10 || !I0().f66557a) {
                j10 = 0;
                j11 = 9223372034707292159L;
            } else {
                A aE1 = e1();
                long jS = M.s(aE1.y(0L));
                long jA = aE1.a();
                j11 = jS;
                j10 = jA;
                z10 = (j.b(jS, I0().f66558b) && O1.l.b(jA, I0().f66559c)) ? false : true;
            }
            if (z10) {
                C0 c10 = this.f66551h;
                if (c10 != null) {
                    c10.f66461a = interfaceC5436b0;
                } else {
                    c10 = new C0(interfaceC5436b0, this);
                    this.f66551h = c10;
                }
                l0(c10, j11, j10);
                this.f66550g = interfaceC5436b0.o();
                return;
            }
            return;
        }
        if (k10 != null) {
            Object[] objArr = k10.f3549c;
            long[] jArr = k10.f3547a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j12 = jArr[i10];
                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length) {
                            break;
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j12) < 128) {
                                M0((F.L) objArr[(i10 << 3) + i12]);
                            }
                            j12 >>= 8;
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
            k10.g();
        }
    }

    public abstract L p0();

    public abstract boolean u0();

    public abstract InterfaceC5436b0 w0();
}
