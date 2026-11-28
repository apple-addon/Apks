package p064Ck;

import com.apple.android.music.library3.C12957W;
import com.apple.android.music.library3.C12960X0;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0314f0;
import p048C4.C0558f;
import p151H0.C1852h;
import p170I.C2128m;
import p292Nj.InterfaceC4052G;
import p293O.EnumC4150D0;
import p294O0.InterfaceC4280i;
import p295O1.C4296j;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p377S.C5550O0;
import p377S.C5559T0;
import p437V.C6924Z;
import p437V.InterfaceC6950v;
import p438V0.C6966L;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;
import p808p1.C21471o0;
import p984z0.C25538M;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25579e1;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ck.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0676Y {

    /* JADX INFO: renamed from: Ck.Y$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2290a;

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
            f2290a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:45:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:63:0x011a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0130  */
    /* JADX WARN: Code duplicated, block: B:66:0x0132  */
    /* JADX WARN: Code duplicated, block: B:69:0x0139 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x013b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0151  */
    /* JADX WARN: Code duplicated, block: B:74:0x015d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0173  */
    /* JADX WARN: Code duplicated, block: B:77:0x0175  */
    /* JADX WARN: Code duplicated, block: B:80:0x017c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:81:0x017e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0194  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m1262a(final InterfaceC6950v interfaceC6950v, final C0683c0 state, final String key, InterfaceC4280i interfaceC4280i, boolean z10, InterfaceC4280i interfaceC4280i2, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i3;
        int i13;
        C1852h c1852h2;
        int i14;
        InterfaceC4280i.a aVar;
        int i15;
        int i16;
        InterfaceC4280i interfaceC4280i4;
        InterfaceC4280i interfaceC4280i5;
        final boolean z11;
        boolean zBooleanValue;
        InterfaceC4280i interfaceC4280iM9336a;
        boolean z12;
        Object objMo31795A;
        final InterfaceC4280i interfaceC4280i6;
        final InterfaceC4280i interfaceC4280i7;
        boolean z13;
        Object objMo31795A2;
        C25550S0 c25550s0M31919a0;
        int i17;
        C19981l.m26525g(interfaceC6950v, "<this>");
        C19981l.m26525g(state, "state");
        C19981l.m26525g(key, "key");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1321412952);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC6950v) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(state) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(key) ? 256 : 128;
        }
        int i18 = i11 & 4;
        if (i18 == 0) {
            if ((i10 & 3072) == 0) {
                interfaceC4280i3 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i3) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            i13 = i12 | 24576;
            if ((196608 & i10) == 0) {
                i13 = 90112 | i12;
            }
            if ((1572864 & i10) == 0) {
                c1852h2 = c1852h;
                if (c25613qMo31819i.mo31797C(c1852h2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i13 |= i17;
            } else {
                c1852h2 = c1852h;
            }
            if ((599187 & i13) == 599186 || !c25613qMo31819i.mo31820j()) {
                c25613qMo31819i.m31941z0();
                i14 = i10 & 1;
                aVar = InterfaceC4280i.a.f14547a;
                if (i14 != 0 || c25613qMo31819i.m31925g0()) {
                    if (i18 != 0) {
                        interfaceC4280i3 = aVar;
                    }
                    i15 = 32;
                    long j10 = 1;
                    InterfaceC4280i interfaceC4280iMo9328a = interfaceC6950v.mo9328a(C2128m.m3508e(0.0f, 400.0f, null, 5), C2128m.m3508e(0.0f, 400.0f, new C4296j((j10 << 32) | (j10 & 4294967295L)), 1), C2128m.m3508e(0.0f, 400.0f, null, 5));
                    i16 = i13 & (-458753);
                    interfaceC4280i4 = interfaceC4280i3;
                    interfaceC4280i5 = interfaceC4280iMo9328a;
                    z11 = true;
                } else {
                    c25613qMo31819i.mo31803I();
                    interfaceC4280i5 = interfaceC4280i2;
                    i16 = i13 & (-458753);
                    interfaceC4280i4 = interfaceC4280i3;
                    i15 = 32;
                    z11 = z10;
                }
                c25613qMo31819i.m31918Z();
                C25538M c25538mM1091f = C0558f.m1091f(new C0657E(key, 0, state));
                zBooleanValue = ((Boolean) c25538mM1091f.getValue()).booleanValue();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zBooleanValue) {
                    c25613qMo31819i.mo31810P(-16669332);
                    InterfaceC4280i interfaceC4280iM16708j = C12960X0.m16708j(aVar);
                    c25613qMo31819i.mo31810P(-1663103542);
                    if ((i16 & 112) == i15) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (z13 || objMo31795A2 == c26305a) {
                        objMo31795A2 = new C0314f0(state, 1);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    c25613qMo31819i.m31917Y(false);
                    interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM16708j, (InterfaceC21233l) objMo31795A2);
                    c25613qMo31819i.m31917Y(false);
                } else if (key.equals(state.f2234s.getValue())) {
                    c25613qMo31819i.mo31810P(-16414264);
                    InterfaceC4280i interfaceC4280iM16708j2 = C12960X0.m16708j(aVar);
                    c25613qMo31819i.mo31810P(-1663095314);
                    if ((i16 & 112) == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z12 || objMo31795A == c26305a) {
                        objMo31795A = new C0674W(state, 0);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM16708j2, (InterfaceC21233l) objMo31795A);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(-16142952);
                    c25613qMo31819i.m31917Y(false);
                    interfaceC4280iM9336a = interfaceC4280i5;
                }
                C0728z.m1298a(state, key, interfaceC4280i4.mo6436d1(interfaceC4280iM9336a), z11, ((Boolean) c25538mM1091f.getValue()).booleanValue(), c1852h2, c25613qMo31819i, (i16 >> 3) & 466046);
                interfaceC4280i6 = interfaceC4280i4;
                interfaceC4280i7 = interfaceC4280i5;
            } else {
                c25613qMo31819i.mo31803I();
                z11 = z10;
                interfaceC4280i7 = interfaceC4280i2;
                interfaceC4280i6 = interfaceC4280i3;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ck.X
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h3 = c1852h;
                        C0676Y.m1262a(interfaceC6950v, state, key, interfaceC4280i6, z11, interfaceC4280i7, c1852h3, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 3072;
        interfaceC4280i3 = interfaceC4280i;
        i13 = i12 | 24576;
        if ((196608 & i10) == 0) {
            i13 = 90112 | i12;
        }
        if ((1572864 & i10) == 0) {
            c1852h2 = c1852h;
            if (c25613qMo31819i.mo31797C(c1852h2)) {
                i17 = 1048576;
            } else {
                i17 = 524288;
            }
            i13 |= i17;
        } else {
            c1852h2 = c1852h;
        }
        if ((599187 & i13) == 599186) {
            c25613qMo31819i.m31941z0();
            i14 = i10 & 1;
            aVar = InterfaceC4280i.a.f14547a;
            if (i14 != 0) {
                if (i18 != 0) {
                    interfaceC4280i3 = aVar;
                }
                i15 = 32;
                long j11 = 1;
                InterfaceC4280i interfaceC4280iMo9328a2 = interfaceC6950v.mo9328a(C2128m.m3508e(0.0f, 400.0f, null, 5), C2128m.m3508e(0.0f, 400.0f, new C4296j((j11 << 32) | (j11 & 4294967295L)), 1), C2128m.m3508e(0.0f, 400.0f, null, 5));
                i16 = i13 & (-458753);
                interfaceC4280i4 = interfaceC4280i3;
                interfaceC4280i5 = interfaceC4280iMo9328a2;
                z11 = true;
            } else {
                if (i18 != 0) {
                    interfaceC4280i3 = aVar;
                }
                i15 = 32;
                long j12 = 1;
                InterfaceC4280i interfaceC4280iMo9328a3 = interfaceC6950v.mo9328a(C2128m.m3508e(0.0f, 400.0f, null, 5), C2128m.m3508e(0.0f, 400.0f, new C4296j((j12 << 32) | (j12 & 4294967295L)), 1), C2128m.m3508e(0.0f, 400.0f, null, 5));
                i16 = i13 & (-458753);
                interfaceC4280i4 = interfaceC4280i3;
                interfaceC4280i5 = interfaceC4280iMo9328a3;
                z11 = true;
            }
            c25613qMo31819i.m31918Z();
            C25538M c25538mM1091f2 = C0558f.m1091f(new C0657E(key, 0, state));
            zBooleanValue = ((Boolean) c25538mM1091f2.getValue()).booleanValue();
            InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
            if (zBooleanValue) {
                c25613qMo31819i.mo31810P(-16669332);
                InterfaceC4280i interfaceC4280iM16708j3 = C12960X0.m16708j(aVar);
                c25613qMo31819i.mo31810P(-1663103542);
                if ((i16 & 112) == i15) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z13) {
                    objMo31795A2 = new C0314f0(state, 1);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new C0314f0(state, 1);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM16708j3, (InterfaceC21233l) objMo31795A2);
                c25613qMo31819i.m31917Y(false);
            } else if (key.equals(state.f2234s.getValue())) {
                c25613qMo31819i.mo31810P(-16414264);
                InterfaceC4280i interfaceC4280iM16708j4 = C12960X0.m16708j(aVar);
                c25613qMo31819i.mo31810P(-1663095314);
                if ((i16 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z12) {
                    objMo31795A = new C0674W(state, 0);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C0674W(state, 0);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM16708j4, (InterfaceC21233l) objMo31795A);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-16142952);
                c25613qMo31819i.m31917Y(false);
                interfaceC4280iM9336a = interfaceC4280i5;
            }
            C0728z.m1298a(state, key, interfaceC4280i4.mo6436d1(interfaceC4280iM9336a), z11, ((Boolean) c25538mM1091f2.getValue()).booleanValue(), c1852h2, c25613qMo31819i, (i16 >> 3) & 466046);
            interfaceC4280i6 = interfaceC4280i4;
            interfaceC4280i7 = interfaceC4280i5;
        } else {
            c25613qMo31819i.m31941z0();
            i14 = i10 & 1;
            aVar = InterfaceC4280i.a.f14547a;
            if (i14 != 0) {
                if (i18 != 0) {
                    interfaceC4280i3 = aVar;
                }
                i15 = 32;
                long j13 = 1;
                InterfaceC4280i interfaceC4280iMo9328a4 = interfaceC6950v.mo9328a(C2128m.m3508e(0.0f, 400.0f, null, 5), C2128m.m3508e(0.0f, 400.0f, new C4296j((j13 << 32) | (j13 & 4294967295L)), 1), C2128m.m3508e(0.0f, 400.0f, null, 5));
                i16 = i13 & (-458753);
                interfaceC4280i4 = interfaceC4280i3;
                interfaceC4280i5 = interfaceC4280iMo9328a4;
                z11 = true;
            } else {
                if (i18 != 0) {
                    interfaceC4280i3 = aVar;
                }
                i15 = 32;
                long j14 = 1;
                InterfaceC4280i interfaceC4280iMo9328a5 = interfaceC6950v.mo9328a(C2128m.m3508e(0.0f, 400.0f, null, 5), C2128m.m3508e(0.0f, 400.0f, new C4296j((j14 << 32) | (j14 & 4294967295L)), 1), C2128m.m3508e(0.0f, 400.0f, null, 5));
                i16 = i13 & (-458753);
                interfaceC4280i4 = interfaceC4280i3;
                interfaceC4280i5 = interfaceC4280iMo9328a5;
                z11 = true;
            }
            c25613qMo31819i.m31918Z();
            C25538M c25538mM1091f3 = C0558f.m1091f(new C0657E(key, 0, state));
            zBooleanValue = ((Boolean) c25538mM1091f3.getValue()).booleanValue();
            InterfaceC25604n.a.C26305a c26305a3 = InterfaceC25604n.a.f87992a;
            if (zBooleanValue) {
                c25613qMo31819i.mo31810P(-16669332);
                InterfaceC4280i interfaceC4280iM16708j5 = C12960X0.m16708j(aVar);
                c25613qMo31819i.mo31810P(-1663103542);
                if ((i16 & 112) == i15) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z13) {
                    objMo31795A2 = new C0314f0(state, 1);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new C0314f0(state, 1);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM16708j5, (InterfaceC21233l) objMo31795A2);
                c25613qMo31819i.m31917Y(false);
            } else if (key.equals(state.f2234s.getValue())) {
                c25613qMo31819i.mo31810P(-16414264);
                InterfaceC4280i interfaceC4280iM16708j6 = C12960X0.m16708j(aVar);
                c25613qMo31819i.mo31810P(-1663095314);
                if ((i16 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z12) {
                    objMo31795A = new C0674W(state, 0);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C0674W(state, 0);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM16708j6, (InterfaceC21233l) objMo31795A);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-16142952);
                c25613qMo31819i.m31917Y(false);
                interfaceC4280iM9336a = interfaceC4280i5;
            }
            C0728z.m1298a(state, key, interfaceC4280i4.mo6436d1(interfaceC4280iM9336a), z11, ((Boolean) c25538mM1091f3.getValue()).booleanValue(), c1852h2, c25613qMo31819i, (i16 >> 3) & 466046);
            interfaceC4280i6 = interfaceC4280i4;
            interfaceC4280i7 = interfaceC4280i5;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ck.X
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h3 = c1852h;
                    C0676Y.m1262a(interfaceC6950v, state, key, interfaceC4280i6, z11, interfaceC4280i7, c1852h3, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C0683c0 m1263b(C6924Z lazyGridState, InterfaceC21239r onMove, InterfaceC25604n interfaceC25604n) {
        int i10 = 0;
        C19981l.m26525g(lazyGridState, "lazyGridState");
        C19981l.m26525g(onMove, "onMove");
        interfaceC25604n.mo31810P(1209098259);
        float f10 = 0;
        C5559T0 c5559t0 = new C5559T0(f10, f10, f10, f10);
        float f11 = C0718u.f2410a;
        Object obj = InterfaceC25604n.a.f87992a;
        interfaceC25604n.mo31810P(-1246997158);
        boolean zMo31809O = interfaceC25604n.mo31809O(lazyGridState);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A == obj) {
            objMo31795A = new C0673V(lazyGridState, i10);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C0719u0 scroller = C12957W.m16699d(lazyGridState, (InterfaceC21222a) objMo31795A, interfaceC25604n);
        EnumC0717t0 scrollMoveMode = EnumC0717t0.SWAP;
        InterfaceC4289c interfaceC4289c = (InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h);
        float fMo6312A1 = interfaceC4289c.mo6312A1(f11);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == obj) {
            C25549S c25549s = C25555V.f87862a;
            Object c25579e1 = new C25579e1(interfaceC25604n.mo31826p());
            interfaceC25604n.mo31830t(c25579e1);
            objMo31795A2 = c25579e1;
        }
        InterfaceC4052G scope = (InterfaceC4052G) objMo31795A2;
        InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(onMove, interfaceC25604n);
        EnumC4300n layoutDirection = (EnumC4300n) interfaceC25604n.mo31835y(C21471o0.f69657n);
        C0678a c0678a = new C0678a(interfaceC4289c.mo6312A1(C5550O0.m8146d(c5559t0, layoutDirection)), interfaceC4289c.mo6312A1(C5550O0.m8145c(c5559t0, layoutDirection)), interfaceC4289c.mo6312A1(f10), interfaceC4289c.mo6312A1(f10));
        interfaceC25604n.mo31810P(-1246964004);
        boolean zMo31809O2 = interfaceC25604n.mo31809O(scope) | interfaceC25604n.mo31809O(lazyGridState) | interfaceC25604n.mo31814d(f11) | interfaceC25604n.mo31809O(c5559t0) | interfaceC25604n.mo31809O(scroller);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31809O2 || objMo31795A3 == obj) {
            C19981l.m26525g(scope, "scope");
            C19981l.m26525g(scroller, "scroller");
            C19981l.m26525g(scrollMoveMode, "scrollMoveMode");
            C19981l.m26525g(layoutDirection, "layoutDirection");
            Object c0683c0 = new C0683c0(new C0681b0(lazyGridState), scope, interfaceC25623t0M1095j, fMo6312A1, c0678a, scroller, scrollMoveMode, layoutDirection, null, 768);
            interfaceC25604n.mo31830t(c0683c0);
            objMo31795A3 = c0683c0;
        }
        C0683c0 c0683c1 = (C0683c0) objMo31795A3;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31804J();
        return c0683c1;
    }
}
