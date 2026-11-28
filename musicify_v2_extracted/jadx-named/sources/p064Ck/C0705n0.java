package p064Ck;

import com.apple.android.music.library3.C12960X0;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p151H0.C1852h;
import p195J3.C2444A;
import p293O.EnumC4150D0;
import p294O0.InterfaceC4280i;
import p418U.InterfaceC6518d;
import p438V0.C6966L;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25538M;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Ck.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0705n0 {

    /* JADX INFO: renamed from: Ck.n0$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2383a;

        static {
            int[] iArr = new int[EnumC4150D0.values().length];
            try {
                iArr[EnumC4150D0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4150D0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2383a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m1288a(final InterfaceC6518d interfaceC6518d, final C0713r0 state, final Integer num, InterfaceC4280i interfaceC4280i, boolean z10, final InterfaceC4280i interfaceC4280i2, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C1852h c1852h2;
        InterfaceC4280i interfaceC4280i3;
        boolean z11;
        InterfaceC4280i interfaceC4280iMo6436d1;
        boolean z12;
        InterfaceC4280i interfaceC4280iM9336a;
        final boolean z13;
        final InterfaceC4280i interfaceC4280i4;
        boolean z14;
        InterfaceC4280i interfaceC4280iM9336a2;
        C19981l.m26525g(interfaceC6518d, "<this>");
        C19981l.m26525g(state, "state");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1460064126);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC6518d) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(state) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(num) ? 256 : 128;
        }
        int i12 = i11 | 27648;
        if ((196608 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            c1852h2 = c1852h;
            i12 |= c25613qMo31819i.mo31797C(c1852h2) ? 1048576 : 524288;
        } else {
            c1852h2 = c1852h;
        }
        if ((599187 & i12) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i4 = interfaceC4280i;
            z13 = z10;
        } else {
            c25613qMo31819i.m31941z0();
            int i13 = i10 & 1;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            if (i13 == 0 || c25613qMo31819i.m31925g0()) {
                interfaceC4280i3 = aVar;
                z11 = true;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC4280i3 = interfaceC4280i;
                z11 = z10;
            }
            c25613qMo31819i.m31918Z();
            c25613qMo31819i.mo31810P(-1662944388);
            int i14 = i12 & 112;
            boolean z15 = i14 == 32;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z15 || objMo31795A == c26305a) {
                objMo31795A = new C0693h0(state, 0);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C25538M c25538mM1091f = C0558f.m1091f((InterfaceC21222a) objMo31795A);
            C25538M c25538mM1091f2 = C0558f.m1091f(new C0657E(num, 0, state));
            if (((Boolean) c25538mM1091f2.getValue()).booleanValue()) {
                c25613qMo31819i.mo31810P(-11550209);
                InterfaceC4280i interfaceC4280iM16708j = C12960X0.m16708j(aVar);
                int i15 = a.f2383a[((EnumC4150D0) c25538mM1091f.getValue()).ordinal()];
                if (i15 == 1) {
                    c25613qMo31819i.mo31810P(-1662936154);
                    c25613qMo31819i.mo31810P(-1662935720);
                    boolean z16 = i14 == 32;
                    Object objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (z16 || objMo31795A2 == c26305a) {
                        objMo31795A2 = new C0695i0(state, 0);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    z14 = false;
                    c25613qMo31819i.m31917Y(false);
                    interfaceC4280iM9336a2 = C6966L.m9336a(aVar, (InterfaceC21233l) objMo31795A2);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    if (i15 != 2) {
                        throw C2444A.m3845a(-1662938162, c25613qMo31819i, false);
                    }
                    c25613qMo31819i.mo31810P(-1662931418);
                    c25613qMo31819i.mo31810P(-1662930984);
                    boolean z17 = i14 == 32;
                    Object objMo31795A3 = c25613qMo31819i.mo31795A();
                    if (z17 || objMo31795A3 == c26305a) {
                        objMo31795A3 = new C0697j0(state, 0);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    }
                    z14 = false;
                    c25613qMo31819i.m31917Y(false);
                    interfaceC4280iM9336a2 = C6966L.m9336a(aVar, (InterfaceC21233l) objMo31795A3);
                    c25613qMo31819i.m31917Y(false);
                }
                interfaceC4280iMo6436d1 = interfaceC4280iM16708j.mo6436d1(interfaceC4280iM9336a2);
                c25613qMo31819i.m31917Y(z14);
            } else if (num.equals(state.f2234s.getValue())) {
                c25613qMo31819i.mo31810P(-11093021);
                InterfaceC4280i interfaceC4280iM16708j2 = C12960X0.m16708j(aVar);
                int i16 = a.f2383a[((EnumC4150D0) c25538mM1091f.getValue()).ordinal()];
                if (i16 == 1) {
                    c25613qMo31819i.mo31810P(-1662921420);
                    c25613qMo31819i.mo31810P(-1662920986);
                    boolean z18 = i14 == 32;
                    Object objMo31795A4 = c25613qMo31819i.mo31795A();
                    if (z18 || objMo31795A4 == c26305a) {
                        objMo31795A4 = new C0699k0(state, 0);
                        c25613qMo31819i.mo31830t(objMo31795A4);
                    }
                    z12 = false;
                    c25613qMo31819i.m31917Y(false);
                    interfaceC4280iM9336a = C6966L.m9336a(aVar, (InterfaceC21233l) objMo31795A4);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    if (i16 != 2) {
                        throw C2444A.m3845a(-1662923414, c25613qMo31819i, false);
                    }
                    c25613qMo31819i.mo31810P(-1662916236);
                    c25613qMo31819i.mo31810P(-1662915802);
                    boolean z19 = i14 == 32;
                    Object objMo31795A5 = c25613qMo31819i.mo31795A();
                    if (z19 || objMo31795A5 == c26305a) {
                        objMo31795A5 = new C0701l0(state, 0);
                        c25613qMo31819i.mo31830t(objMo31795A5);
                    }
                    z12 = false;
                    c25613qMo31819i.m31917Y(false);
                    interfaceC4280iM9336a = C6966L.m9336a(aVar, (InterfaceC21233l) objMo31795A5);
                    c25613qMo31819i.m31917Y(false);
                }
                interfaceC4280iMo6436d1 = interfaceC4280iM16708j2.mo6436d1(interfaceC4280iM9336a);
                c25613qMo31819i.m31917Y(z12);
            } else {
                c25613qMo31819i.mo31810P(-10663144);
                c25613qMo31819i.m31917Y(false);
                interfaceC4280iMo6436d1 = interfaceC4280i2;
            }
            z13 = z11;
            C0728z.m1298a(state, num, interfaceC4280i3.mo6436d1(interfaceC4280iMo6436d1), z13, ((Boolean) c25538mM1091f2.getValue()).booleanValue(), c1852h2, c25613qMo31819i, (i12 >> 3) & 466046);
            interfaceC4280i4 = interfaceC4280i3;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ck.m0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    Integer num2 = num;
                    C1852h c1852h3 = c1852h;
                    C0705n0.m1288a(interfaceC6518d, state, num2, interfaceC4280i4, z13, interfaceC4280i2, c1852h3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
