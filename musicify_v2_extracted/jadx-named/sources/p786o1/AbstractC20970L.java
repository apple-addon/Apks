package p786o1;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import bi.C10075n;
import java.util.Arrays;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p108F.C1184K;
import p108F.C1185L;
import p295O1.C4296j;
import p295O1.C4298l;
import p741l1.C20115a;
import p757m1.AbstractC20469F0;
import p757m1.AbstractC20507a;
import p757m1.AbstractC20556y0;
import p757m1.C20491Q0;
import p757m1.C20503X;
import p757m1.C20558z0;
import p757m1.InterfaceC20458A;
import p757m1.InterfaceC20473H0;
import p757m1.InterfaceC20510b0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: o1.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20970L extends AbstractC20556y0 implements InterfaceC20984W, InterfaceC20987Z {

    /* JADX INFO: renamed from: L */
    public static final a f68218L = a.f68228a;

    /* JADX INFO: renamed from: H */
    public C1184K<AbstractC20469F0, C1185L<C20977O0<C20956E>>> f68219H;

    /* JADX INFO: renamed from: f */
    public b f68220f;

    /* JADX INFO: renamed from: g */
    public InterfaceC21233l<? super InterfaceC20473H0, Unit> f68221g;

    /* JADX INFO: renamed from: h */
    public C20953C0 f68222h;

    /* JADX INFO: renamed from: j */
    public boolean f68223j;

    /* JADX INFO: renamed from: k */
    public boolean f68224k;

    /* JADX INFO: renamed from: l */
    public boolean f68225l;

    /* JADX INFO: renamed from: x */
    public final C20503X f68226x;

    /* JADX INFO: renamed from: y */
    public C20959F0 f68227y;

    /* JADX INFO: renamed from: o1.L$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<C20953C0, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f68228a = new a(1);

        /* JADX WARN: Code duplicated, block: B:22:0x005c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:23:0x005e A[LOOP:0: B:13:0x0027->B:23:0x005e, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:29:0x0061 A[EDGE_INSN: B:29:0x0061->B:24:0x0061 BREAK  A[LOOP:0: B:13:0x0027->B:23:0x005e], SYNTHETIC] */
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(C20953C0 c20953c0) {
            C20953C0 c20953c1 = c20953c0;
            if (c20953c1.mo7156Z0()) {
                AbstractC20970L abstractC20970L = c20953c1.f68131b;
                if (!abstractC20970L.f68225l) {
                    InterfaceC21233l<InterfaceC20473H0, Unit> interfaceC21233lMo8804o = c20953c1.f68130a.mo8804o();
                    C1184K<AbstractC20469F0, C1185L<C20977O0<C20956E>>> c1184k = abstractC20970L.f68219H;
                    if (interfaceC21233lMo8804o != null) {
                        abstractC20970L.m27642l0(c20953c1, 9223372034707292159L, 0L);
                        abstractC20970L.f68221g = interfaceC21233lMo8804o;
                    } else if (c1184k != null) {
                        Object[] objArr = c1184k.f3559c;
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
                                            abstractC20970L.m27636M0((C1185L) objArr[(i10 << 3) + i12]);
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
                        c1184k.m2040g();
                    }
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: o1.L$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements InterfaceC20473H0 {

        /* JADX INFO: renamed from: a */
        public boolean f68229a;

        /* JADX INFO: renamed from: b */
        public long f68230b = 9223372034707292159L;

        /* JADX INFO: renamed from: c */
        public long f68231c = 0;

        public b() {
        }

        @Override // p757m1.InterfaceC20473H0
        /* JADX INFO: renamed from: C0 */
        public final void mo27018C0(AbstractC20469F0 abstractC20469F0, float f10) {
            AbstractC20970L abstractC20970L = AbstractC20970L.this;
            C20959F0 c20959f0 = abstractC20970L.f68227y;
            if (c20959f0 == null) {
                c20959f0 = new C20959F0();
                abstractC20970L.f68227y = c20959f0;
            }
            int iM14365Y = C10075n.m14365Y(c20959f0.f68187b, abstractC20469F0);
            if (iM14365Y >= 0) {
                float[] fArr = c20959f0.f68188c;
                if (fArr[iM14365Y] != f10) {
                    fArr[iM14365Y] = f10;
                    c20959f0.f68189d[iM14365Y] = 1;
                    return;
                } else {
                    byte[] bArr = c20959f0.f68189d;
                    if (bArr[iM14365Y] == 2) {
                        bArr[iM14365Y] = 0;
                        return;
                    }
                    return;
                }
            }
            int i10 = c20959f0.f68186a;
            AbstractC20469F0[] abstractC20469F0Arr = c20959f0.f68187b;
            if (i10 == abstractC20469F0Arr.length) {
                int i11 = i10 * 2;
                Object[] objArrCopyOf = Arrays.copyOf(abstractC20469F0Arr, i11);
                C19981l.m26524f(objArrCopyOf, "copyOf(...)");
                c20959f0.f68187b = (AbstractC20469F0[]) objArrCopyOf;
                float[] fArrCopyOf = Arrays.copyOf(c20959f0.f68188c, i11);
                C19981l.m26524f(fArrCopyOf, "copyOf(...)");
                c20959f0.f68188c = fArrCopyOf;
                byte[] bArrCopyOf = Arrays.copyOf(c20959f0.f68189d, i11);
                C19981l.m26524f(bArrCopyOf, "copyOf(...)");
                c20959f0.f68189d = bArrCopyOf;
            }
            c20959f0.f68187b[i10] = abstractC20469F0;
            c20959f0.f68189d[i10] = 3;
            c20959f0.f68188c[i10] = f10;
            c20959f0.f68186a++;
        }

        @Override // p757m1.InterfaceC20473H0
        /* JADX INFO: renamed from: e1 */
        public final InterfaceC20458A mo27019e1() {
            this.f68229a = true;
            AbstractC20970L abstractC20970L = AbstractC20970L.this;
            InterfaceC20458A interfaceC20458AMo27640e1 = abstractC20970L.mo27640e1();
            if (C4296j.m6482b(this.f68230b, 9223372034707292159L)) {
                this.f68230b = C0953M.m1678s(interfaceC20458AMo27640e1.mo27004y(0L));
                this.f68231c = interfaceC20458AMo27640e1.mo26997a();
            }
            abstractC20970L.mo27638T1().f68165j0.m27621b();
            return interfaceC20458AMo27640e1;
        }

        @Override // p295O1.InterfaceC4289c
        public final float getDensity() {
            return AbstractC20970L.this.getDensity();
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: y1 */
        public final float mo6325y1() {
            return AbstractC20970L.this.mo6325y1();
        }
    }

    /* JADX INFO: renamed from: o1.L$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f68234b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f68235c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C20953C0 f68236d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j10, long j11, C20953C0 c20953c0) {
            super(0);
            this.f68234b = j10;
            this.f68235c = j11;
            this.f68236d = c20953c0;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            AbstractC20970L abstractC20970L = AbstractC20970L.this;
            abstractC20970L.m27635I0().f68229a = false;
            abstractC20970L.m27635I0().f68230b = this.f68234b;
            abstractC20970L.m27635I0().f68231c = this.f68235c;
            InterfaceC21233l<InterfaceC20473H0, Unit> interfaceC21233lMo8804o = this.f68236d.f68130a.mo8804o();
            if (interfaceC21233lMo8804o != null) {
                interfaceC21233lMo8804o.invoke(abstractC20970L.m27635I0());
            }
            return Unit.f64582a;
        }
    }

    public AbstractC20970L() {
        C20558z0.a aVar = C20558z0.f66678a;
        this.f68226x = new C20503X(this);
    }

    /* JADX INFO: renamed from: J0 */
    public static void m27632J0(AbstractC20995d0 abstractC20995d0) {
        C20960G c20960g;
        AbstractC20995d0 abstractC20995d1 = abstractC20995d0.f68385U;
        C20956E c20956e = abstractC20995d1 != null ? abstractC20995d1.f68382M : null;
        C20956E c20956e2 = abstractC20995d0.f68382M;
        if (!C19981l.m26521c(c20956e, c20956e2)) {
            c20956e2.f68165j0.f68214p.f68305a0.m27701g();
            return;
        }
        InterfaceC20990b interfaceC20990bMo27659g = c20956e2.f68165j0.f68214p.mo27659g();
        if (interfaceC20990bMo27659g == null || (c20960g = ((C20981T) interfaceC20990bMo27659g).f68305a0) == null) {
            return;
        }
        c20960g.m27701g();
    }

    /* JADX INFO: renamed from: A0 */
    public abstract AbstractC20970L mo27633A0();

    /* JADX INFO: renamed from: B0 */
    public abstract long mo27634B0();

    /* JADX INFO: renamed from: I0 */
    public final b m27635I0() {
        b bVar = this.f68220f;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.f68220f = bVar2;
        return bVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M0 */
    public final void m27636M0(C1185L<C20977O0<C20956E>> c1185l) {
        C20956E c20956e;
        Object[] objArr = c1185l.f3565b;
        long[] jArr = c1185l.f3564a;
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
                    if ((255 & j10) < 128 && (c20956e = (C20956E) ((C20977O0) objArr[(i10 << 3) + i12]).get()) != null) {
                        if (mo9773k0()) {
                            c20956e.m27585d0(false);
                        } else {
                            c20956e.m27586f0(false);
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

    /* JADX INFO: renamed from: O0 */
    public abstract void mo27637O0();

    @Override // p786o1.InterfaceC20984W
    /* JADX INFO: renamed from: T1 */
    public abstract C20956E mo27638T1();

    /* JADX WARN: Code duplicated, block: B:47:0x0108  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c0 */
    public final void m27639c0(C20956E c20956e, AbstractC20469F0 abstractC20469F0) {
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
        C1184K<AbstractC20469F0, C1185L<C20977O0<C20956E>>> c1184k = this.f68219H;
        char c12 = 7;
        long j16 = -9187201950435737472L;
        int i14 = 8;
        if (c1184k != null) {
            Object[] objArr = c1184k.f3559c;
            long[] jArr3 = c1184k.f3557a;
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
                                C1185L c1185l = (C1185L) objArr[(i15 << 3) + i17];
                                j14 = j16;
                                Object[] objArr2 = c1185l.f3565b;
                                long[] jArr4 = c1185l.f3564a;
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
                                                    C20956E c20956e2 = (C20956E) ((C20977O0) objArr2[i23]).get();
                                                    i12 = i22;
                                                    if (c20956e2 != null) {
                                                        boolean zMo27013b = c20956e2.mo27013b();
                                                        i13 = i17;
                                                        if (zMo27013b) {
                                                        }
                                                    } else {
                                                        i13 = i17;
                                                    }
                                                    c1185l.m2056m(i23);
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
        C1184K<AbstractC20469F0, C1185L<C20977O0<C20956E>>> c1184k2 = this.f68219H;
        if (c1184k2 != null) {
            long[] jArr5 = c1184k2.f3557a;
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
                                if (((C1185L) c1184k2.f3559c[i27]).m2081b()) {
                                    c1184k2.m2045l(i27);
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
        C1184K<AbstractC20469F0, C1185L<C20977O0<C20956E>>> c1184k3 = this.f68219H;
        if (c1184k3 == null) {
            c1184k3 = new C1184K<>((Object) null);
            this.f68219H = c1184k3;
        }
        C1185L<C20977O0<C20956E>> c1185lM2072d = c1184k3.m2072d(abstractC20469F0);
        if (c1185lM2072d == null) {
            c1185lM2072d = new C1185L<>((Object) null);
            c1184k3.m2046m(abstractC20469F0, c1185lM2072d);
        }
        c1185lM2072d.m2054k(new C20977O0<>(c20956e));
    }

    /* JADX INFO: renamed from: e0 */
    public abstract int mo27543e0(AbstractC20507a abstractC20507a);

    /* JADX INFO: renamed from: e1 */
    public abstract InterfaceC20458A mo27640e1();

    @Override // p757m1.InterfaceC20514d0
    /* JADX INFO: renamed from: e2 */
    public final InterfaceC20510b0 mo9772e2(int i10, int i11, Map map, ViewTreeObserverOnGlobalLayoutListenerC8824a.a.c cVar, InterfaceC21233l interfaceC21233l) {
        if ((i10 & (-16777216)) != 0 || ((-16777216) & i11) != 0) {
            C20115a.m26657b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new C20972M(i10, i11, map, cVar, interfaceC21233l, this);
    }

    @Override // p757m1.InterfaceC20516e0
    /* JADX INFO: renamed from: h */
    public final int mo27065h(AbstractC20507a abstractC20507a) {
        int iMo27543e0;
        if (mo27645u0() && (iMo27543e0 = mo27543e0(abstractC20507a)) != Integer.MIN_VALUE) {
            return iMo27543e0 + ((int) (abstractC20507a instanceof C20491Q0 ? this.f66674e >> 32 : this.f66674e & 4294967295L));
        }
        return Integer.MIN_VALUE;
    }

    @Override // p786o1.InterfaceC20987Z
    /* JADX INFO: renamed from: k */
    public final void mo27641k(boolean z10) {
        AbstractC20970L abstractC20970LMo27633A0 = mo27633A0();
        C20956E c20956eMo27638T1 = abstractC20970LMo27633A0 != null ? abstractC20970LMo27633A0.mo27638T1() : null;
        if (C19981l.m26521c(c20956eMo27638T1, mo27638T1())) {
            this.f68223j = z10;
            return;
        }
        if ((c20956eMo27638T1 != null ? c20956eMo27638T1.f68165j0.f68202d : null) != C20956E.d.LayingOut) {
            if ((c20956eMo27638T1 != null ? c20956eMo27638T1.f68165j0.f68202d : null) != C20956E.d.LookaheadLayingOut) {
                return;
            }
        }
        this.f68223j = z10;
    }

    @Override // p757m1.InterfaceC20549v
    /* JADX INFO: renamed from: k0 */
    public boolean mo9773k0() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l0 */
    public final void m27642l0(C20953C0 c20953c0, long j10, long j11) {
        C1185L<C20977O0<C20956E>> c1185l;
        C1185L<AbstractC20469F0> c1185l2;
        boolean z10;
        char c10;
        long j12;
        long j13;
        long j14;
        C20956E c20956e;
        boolean z11;
        int i10;
        char c11;
        long j15;
        C20949A0 snapshotObserver;
        C1184K<AbstractC20469F0, C1185L<C20977O0<C20956E>>> c1184k = this.f68219H;
        C20959F0 c20959f0 = this.f68227y;
        if (c20959f0 == null) {
            c20959f0 = new C20959F0();
            this.f68227y = c20959f0;
        }
        C20959F0 c20959f1 = c20959f0;
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = mo27638T1().f68137L;
        if (viewTreeObserverOnGlobalLayoutListenerC8824a != null && (snapshotObserver = viewTreeObserverOnGlobalLayoutListenerC8824a.getSnapshotObserver()) != null) {
            snapshotObserver.f68113a.m5563c(c20953c0, f68218L, new c(j10, j11, c20953c0));
        }
        boolean zMo9773k0 = mo9773k0();
        int i11 = c20959f1.f68186a;
        int i12 = 0;
        while (true) {
            c1185l = c20959f1.f68190e;
            c1185l2 = c20959f1.f68191f;
            if (i12 >= i11) {
                break;
            }
            byte b10 = c20959f1.f68189d[i12];
            if (b10 == 3) {
                AbstractC20469F0 abstractC20469F0 = c20959f1.f68187b[i12];
                C19981l.m26522d(abstractC20469F0);
                c1185l2.m2054k(abstractC20469F0);
            } else if (b10 != 0 && c1184k != null) {
                AbstractC20469F0 abstractC20469F1 = c20959f1.f68187b[i12];
                C19981l.m26522d(abstractC20469F1);
                C1185L<C20977O0<C20956E>> c1185lM2044k = c1184k.m2044k(abstractC20469F1);
                if (c1185lM2044k != null) {
                    c1185l.m2053j(c1185lM2044k);
                }
            }
            i12++;
        }
        int i13 = c20959f1.f68186a;
        int i14 = 0;
        for (int i15 = 0; i15 < i13; i15++) {
            byte[] bArr = c20959f1.f68189d;
            if (bArr[i15] == 2) {
                i14++;
            } else if (i14 > 0) {
                AbstractC20469F0[] abstractC20469F0Arr = c20959f1.f68187b;
                abstractC20469F0Arr[i15 - i14] = abstractC20469F0Arr[i15];
            }
            bArr[i15] = 2;
        }
        int i16 = c20959f1.f68186a;
        for (int i17 = i16 - i14; i17 < i16; i17++) {
            c20959f1.f68187b[i17] = null;
        }
        c20959f1.f68186a -= i14;
        AbstractC20970L abstractC20970LMo27633A0 = mo27633A0();
        Object[] objArr = c1185l2.f3565b;
        long[] jArr = c1185l2.f3564a;
        int length = jArr.length - 2;
        char c12 = 7;
        long j16 = -9187201950435737472L;
        int i18 = 8;
        if (length >= 0) {
            j13 = 128;
            int i19 = 0;
            while (true) {
                long j17 = jArr[i19];
                j14 = 255;
                if ((((~j17) << c12) & j17 & j16) != j16) {
                    int i20 = 8 - ((~(i19 - length)) >>> 31);
                    int i21 = 0;
                    while (i21 < i20) {
                        if ((j17 & 255) < 128) {
                            c11 = c12;
                            AbstractC20469F0 abstractC20469F2 = (AbstractC20469F0) objArr[(i19 << 3) + i21];
                            j15 = j16;
                            AbstractC20970L abstractC20970L = abstractC20970LMo27633A0 == null ? this : abstractC20970LMo27633A0;
                            i10 = i18;
                            AbstractC20970L abstractC20970L2 = abstractC20970L;
                            while (true) {
                                C20959F0 c20959f2 = abstractC20970L2.f68227y;
                                if (c20959f2 != null) {
                                    z11 = zMo9773k0;
                                    if (C10075n.m14354N(c20959f2.f68187b, abstractC20469F2)) {
                                        break;
                                    } else {
                                        break;
                                    }
                                }
                                z11 = zMo9773k0;
                                AbstractC20970L abstractC20970LMo27633A1 = abstractC20970L2.mo27633A0();
                                if (abstractC20970LMo27633A1 == null) {
                                    break;
                                }
                                abstractC20970L2 = abstractC20970LMo27633A1;
                                zMo9773k0 = z11;
                            }
                            C1184K<AbstractC20469F0, C1185L<C20977O0<C20956E>>> c1184k2 = abstractC20970L2.f68219H;
                            C1185L<C20977O0<C20956E>> c1185lM2044k2 = c1184k2 != null ? c1184k2.m2044k(abstractC20469F2) : null;
                            if (c1185lM2044k2 != null) {
                                abstractC20970L.m27636M0(c1185lM2044k2);
                            }
                        } else {
                            z11 = zMo9773k0;
                            i10 = i18;
                            c11 = c12;
                            j15 = j16;
                        }
                        j17 >>= i10;
                        i21++;
                        c12 = c11;
                        j16 = j15;
                        i18 = i10;
                        zMo9773k0 = z11;
                    }
                    z10 = zMo9773k0;
                    c10 = c12;
                    j12 = j16;
                    if (i20 != i18) {
                        break;
                    }
                } else {
                    z10 = zMo9773k0;
                    c10 = c12;
                    j12 = j16;
                }
                if (i19 == length) {
                    break;
                }
                i19++;
                c12 = c10;
                j16 = j12;
                zMo9773k0 = z10;
                i18 = 8;
            }
        } else {
            z10 = zMo9773k0;
            c10 = 7;
            j12 = -9187201950435737472L;
            j13 = 128;
            j14 = 255;
        }
        c1185l2.m2048e();
        Object[] objArr2 = c1185l.f3565b;
        long[] jArr2 = c1185l.f3564a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i22 = 0;
            while (true) {
                long j18 = jArr2[i22];
                if ((((~j18) << c10) & j18 & j12) != j12) {
                    int i23 = 8 - ((~(i22 - length2)) >>> 31);
                    for (int i24 = 0; i24 < i23; i24++) {
                        if ((j18 & j14) < j13 && (c20956e = (C20956E) ((C20977O0) objArr2[(i22 << 3) + i24]).get()) != null) {
                            if (z10) {
                                c20956e.m27585d0(false);
                            } else {
                                c20956e.m27586f0(false);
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
        c1185l.m2048e();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[LOOP:0: B:11:0x001b->B:21:0x0052, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0055 A[EDGE_INSN: B:48:0x0055->B:22:0x0055 BREAK  A[LOOP:0: B:11:0x001b->B:21:0x0052], SYNTHETIC] */
    /* JADX INFO: renamed from: n0 */
    public final void m27643n0(InterfaceC20510b0 interfaceC20510b0) {
        long j10;
        long j11;
        C1184K<AbstractC20469F0, C1185L<C20977O0<C20956E>>> c1184k = this.f68219H;
        if (this.f68225l) {
            return;
        }
        InterfaceC21233l<InterfaceC20473H0, Unit> interfaceC21233lMo8804o = interfaceC20510b0.mo8804o();
        if (interfaceC21233lMo8804o != null) {
            boolean z10 = this.f68221g != interfaceC21233lMo8804o;
            if (z10 || !m27635I0().f68229a) {
                j10 = 0;
                j11 = 9223372034707292159L;
            } else {
                InterfaceC20458A interfaceC20458AMo27640e1 = mo27640e1();
                long jM1678s = C0953M.m1678s(interfaceC20458AMo27640e1.mo27004y(0L));
                long jMo26997a = interfaceC20458AMo27640e1.mo26997a();
                j11 = jM1678s;
                j10 = jMo26997a;
                z10 = (C4296j.m6482b(jM1678s, m27635I0().f68230b) && C4298l.m6491b(jMo26997a, m27635I0().f68231c)) ? false : true;
            }
            if (z10) {
                C20953C0 c20953c0 = this.f68222h;
                if (c20953c0 != null) {
                    c20953c0.f68130a = interfaceC20510b0;
                } else {
                    c20953c0 = new C20953C0(interfaceC20510b0, this);
                    this.f68222h = c20953c0;
                }
                m27642l0(c20953c0, j11, j10);
                this.f68221g = interfaceC20510b0.mo8804o();
                return;
            }
            return;
        }
        if (c1184k != null) {
            Object[] objArr = c1184k.f3559c;
            long[] jArr = c1184k.f3557a;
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
                                m27636M0((C1185L) objArr[(i10 << 3) + i12]);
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
            c1184k.m2040g();
        }
    }

    /* JADX INFO: renamed from: p0 */
    public abstract AbstractC20970L mo27644p0();

    /* JADX INFO: renamed from: u0 */
    public abstract boolean mo27645u0();

    /* JADX INFO: renamed from: w0 */
    public abstract InterfaceC20510b0 mo27646w0();
}
