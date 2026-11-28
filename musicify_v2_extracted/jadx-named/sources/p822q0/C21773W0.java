package p822q0;

import com.apple.android.music.browse.C10647k;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0104j;
import p010Aa.C0109o;
import p112F3.C1255m;
import p118F9.C1356b;
import p134G4.C1521c;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2044B0;
import p212K.C2995b;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5605l;
import p438V0.C7017y;
import p457W.C7361x0;
import p539a0.AbstractC8358a;
import p539a0.C8364g;
import p561b3.C9766i;
import p757m1.C20464D;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: q0.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21773W0 {

    /* JADX INFO: renamed from: c */
    public static final float f70737c;

    /* JADX INFO: renamed from: e */
    public static final float f70739e;

    /* JADX INFO: renamed from: a */
    public static final float f70735a = 30;

    /* JADX INFO: renamed from: b */
    public static final float f70736b = 16;

    /* JADX INFO: renamed from: d */
    public static final float f70738d = 6;

    /* JADX INFO: renamed from: f */
    public static final float f70740f = 48;

    /* JADX INFO: renamed from: g */
    public static final float f70741g = 68;

    static {
        float f10 = 8;
        f70737c = f10;
        f70739e = f10;
    }

    /* JADX INFO: renamed from: a */
    public static final void m28474a(C1852h c1852h, C1852h c1852h2, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1302703572);
        int i11 = (c25613qMo31819i.mo31797C(c1852h) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(c1852h2) ? 32 : 16);
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 19) != 18)) {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar, f70736b, 0.0f, f70737c, 0.0f, 10);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C21767T0();
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC20508a0 interfaceC20508a0 = (InterfaceC20508a0) objMo31795A;
            int iM31805K = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K))) {
                C1356b.m2281b(iM31805K, c25613qMo31819i, iM31805K, bVar);
            }
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C20464D.m27011b(aVar, MimeTypes.BASE_TYPE_TEXT), 0.0f, f70738d, 1);
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iM31805K2 = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K2))) {
                C1356b.m2281b(iM31805K2, c25613qMo31819i, iM31805K2, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            C2044B0.m3393g(i11 & 14, c1852h, c25613qMo31819i, true);
            InterfaceC4280i interfaceC4280iM27011b = C20464D.m27011b(aVar, "action");
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
            int iM31805K3 = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM27011b, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K3))) {
                C1356b.m2281b(iM31805K3, c25613qMo31819i, iM31805K3, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
            C1521c.m2625e((i11 >> 3) & 14, c1852h2, c25613qMo31819i, true, true);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10647k(c1852h, c1852h2, i10, 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m28475b(final InterfaceC4280i interfaceC4280i, final C1852h c1852h, final AbstractC8358a abstractC8358a, final long j10, final long j11, final float f10, final C1852h c1852h2, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-662779944);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31813c(false) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(abstractC8358a) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j11) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i10 & 1572864) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h2) ? 8388608 : 4194304;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (4793491 & i11) != 4793490)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            int i12 = i11 >> 6;
            c25613q = c25613qMo31819i;
            C21788c1.m28482a(interfaceC4280i, abstractC8358a, j10, j11, f10, C1853i.m3073c(-1429068516, true, new C9766i(c1852h, 1, c1852h2), c25613qMo31819i), c25613q, (i11 & 14) | 1572864 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | ((i11 >> 3) & 458752), 16);
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: q0.R0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h3 = c1852h2;
                    C21773W0.m28475b(interfaceC4280i, c1852h, abstractC8358a, j10, j11, f10, c1852h3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final void m28476c(final InterfaceC21738E0 interfaceC21738E0, InterfaceC4280i interfaceC4280i, AbstractC8358a abstractC8358a, long j10, long j11, long j12, float f10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613q;
        final InterfaceC4280i interfaceC4280i2;
        final AbstractC8358a abstractC8358a2;
        final long j13;
        final long j14;
        final long j15;
        final float f11;
        InterfaceC4280i interfaceC4280i3;
        final long jM2176A;
        int i12;
        AbstractC8358a abstractC8358a3;
        long j16;
        float f12;
        long j17;
        C1852h c1852hM3073c;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(258660814);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(interfaceC21738E0) : c25613qMo31819i.mo31797C(interfaceC21738E0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i13 = i11 | C13449BR.textColorOverride;
        if ((i10 & 3072) == 0) {
            i13 = i11 | 1456;
        }
        if ((i10 & 24576) == 0) {
            i13 |= C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i13 |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i13 |= 524288;
        }
        int i14 = 12582912;
        int i15 = i13 | 12582912;
        if (c25613qMo31819i.mo31829s(i15 & 1, (4793491 & i15) != 4793490)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                C8364g c8364g = ((C21734C0) c25613qMo31819i.mo31835y(C21736D0.f70637a)).f70631a;
                C25519E1 c25519e1 = C21819p.f70954a;
                long jM2176A2 = C1255m.m2176A(C7017y.m9469b(((C21817o) c25613qMo31819i.mo31835y(c25519e1)).m28494a(), 0.8f), ((C21817o) c25613qMo31819i.mo31835y(c25519e1)).m28496c());
                long jM28496c = ((C21817o) c25613qMo31819i.mo31835y(c25519e1)).m28496c();
                C21817o c21817o = (C21817o) c25613qMo31819i.mo31835y(c25519e1);
                if (c21817o.m28497d()) {
                    jM2176A = C1255m.m2176A(C7017y.m9469b(c21817o.m28496c(), 0.6f), c21817o.m28495b());
                } else {
                    jM2176A = ((C7017y) c21817o.f70940b.getValue()).f23614a;
                }
                i12 = (-4193281) & i15;
                abstractC8358a3 = c8364g;
                j16 = jM28496c;
                f12 = 6;
                j17 = jM2176A2;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC4280i3 = interfaceC4280i;
                abstractC8358a3 = abstractC8358a;
                j17 = j10;
                j16 = j11;
                f12 = f10;
                i14 = 12582912;
                i12 = i15 & (-4193281);
                jM2176A = j12;
            }
            c25613qMo31819i.m31918Z();
            final String strM28462a = interfaceC21738E0.m28462a();
            if (strM28462a != null) {
                c25613qMo31819i.mo31810P(593497188);
                c1852hM3073c = C1853i.m3073c(1843479216, true, new InterfaceC21237p() { // from class: q0.P0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int i16 = 2;
                        InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                            float f13 = C21809k.f70912a;
                            long j18 = C7017y.f23611h;
                            C25519E1 c25519e2 = C21819p.f70954a;
                            long jM28494a = ((C21817o) interfaceC25604n2.mo31835y(c25519e2)).m28494a();
                            long j19 = ((C7017y) interfaceC25604n2.mo31835y(C21835x.f71034a)).f23614a;
                            if (((C21817o) interfaceC25604n2.mo31835y(c25519e2)).m28497d()) {
                                C1255m.m2179D(j19);
                            } else {
                                C1255m.m2179D(j19);
                            }
                            C21837y c21837y = new C21837y(j18, jM2176A, j18, C7017y.m9469b(jM28494a, 0.38f));
                            InterfaceC21738E0 interfaceC21738E1 = interfaceC21738E0;
                            boolean zMo31797C = interfaceC25604n2.mo31797C(interfaceC21738E1);
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                                objMo31795A = new C2995b(interfaceC21738E1, 5);
                                interfaceC25604n2.mo31830t(objMo31795A);
                            }
                            C21815n.m28493a((InterfaceC21222a) objMo31795A, InterfaceC4280i.a.f14547a, null, ((C21734C0) interfaceC25604n2.mo31835y(C21736D0.f70637a)).f70631a, c21837y, C21809k.f70914c, C1853i.m3073c(-929149933, true, new C0104j(strM28462a, i16), interfaceC25604n2), interfaceC25604n2, C16311C.ENCODING_PCM_32BIT);
                        } else {
                            interfaceC25604n2.mo31803I();
                        }
                        return Unit.f64582a;
                    }
                }, c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(593796152);
                c25613qMo31819i.m31917Y(false);
                c1852hM3073c = null;
            }
            c25613q = c25613qMo31819i;
            m28475b(C5550O0.m8148f(interfaceC4280i3, 12), c1852hM3073c, abstractC8358a3, j17, j16, f12, C1853i.m3073c(-261845785, true, new C0109o(interfaceC21738E0, 5), c25613qMo31819i), c25613q, (i12 & 896) | i14 | ((i12 >> 3) & 3670016));
            j15 = jM2176A;
            interfaceC4280i2 = interfaceC4280i3;
            abstractC8358a2 = abstractC8358a3;
            j13 = j17;
            j14 = j16;
            f11 = f12;
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
            abstractC8358a2 = abstractC8358a;
            j13 = j10;
            j14 = j11;
            j15 = j12;
            f11 = f10;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: q0.Q0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    long j18 = j15;
                    float f13 = f11;
                    C21773W0.m28476c(interfaceC21738E0, interfaceC4280i2, abstractC8358a2, j13, j14, j18, f13, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m28477d(C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(343813818);
        int i11 = (c25613qMo31819i.mo31797C(c1852h) ? 4 : 2) | i10;
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 3) != 2)) {
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C21771V0.f70731a;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC20508a0 interfaceC20508a0 = (InterfaceC20508a0) objMo31795A;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            int iM31805K = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K))) {
                C1356b.m2281b(iM31805K, c25613qMo31819i, iM31805K, bVar);
            }
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(aVar, f70736b, f70738d);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iM31805K2 = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8149g, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K2))) {
                C1356b.m2281b(iM31805K2, c25613qMo31819i, iM31805K2, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            C1521c.m2625e(i11 & 14, c1852h, c25613qMo31819i, true, true);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C7361x0(c1852h, i10, 1);
        }
    }
}
