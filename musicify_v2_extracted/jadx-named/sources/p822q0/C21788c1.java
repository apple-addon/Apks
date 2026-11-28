package p822q0;

import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1360f;
import p151H0.C1852h;
import p151H0.C1853i;
import p212K.C2980U;
import p212K.C3058w;
import p228Kf.C3300f;
import p292Nj.C4060K;
import p293O.C4203d;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p335Q.InterfaceC4709k;
import p377S.C5605l;
import p378S0.C5673w;
import p438V0.C6981a0;
import p438V0.C7017y;
import p438V0.InterfaceC6991f0;
import p683i1.C19051M;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p921w1.C24281v;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25545P0;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: q0.c1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21788c1 {
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x010b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0116  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m28482a(final InterfaceC4280i interfaceC4280i, InterfaceC6991f0 interfaceC6991f0, final long j10, final long j11, float f10, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC6991f0 interfaceC6991f1;
        int i13;
        int i14;
        float f11;
        int i15;
        C1852h c1852h2;
        boolean z10;
        final float f12;
        final InterfaceC6991f0 interfaceC6991f2;
        C25550S0 c25550s0M31919a0;
        InterfaceC6991f0 interfaceC6991f3;
        final float f13;
        final InterfaceC6991f0 interfaceC6991f4;
        int i16;
        int i17;
        int i18;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(174096871);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 == 0) {
            if ((i10 & 48) == 0) {
                interfaceC6991f1 = interfaceC6991f0;
                i12 |= c25613qMo31819i.mo31809O(interfaceC6991f1) ? 32 : 16;
            }
            if ((i10 & C13449BR.showDescription) == 0) {
                if (c25613qMo31819i.mo31816f(j10)) {
                    i18 = 256;
                } else {
                    i18 = 128;
                }
                i12 |= i18;
            }
            if ((i10 & 3072) == 0) {
                if (c25613qMo31819i.mo31816f(j11)) {
                    i17 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i17 = 1024;
                }
                i12 |= i17;
            }
            i13 = i12 | 24576;
            i14 = i11 & 32;
            if (i14 != 0) {
                if ((196608 & i10) == 0) {
                    f11 = f10;
                    if (c25613qMo31819i.mo31814d(f11)) {
                        i15 = 131072;
                    } else {
                        i15 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i13 |= i15;
                }
                if ((1572864 & i10) == 0) {
                    c1852h2 = c1852h;
                    if (c25613qMo31819i.mo31797C(c1852h2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i13 |= i16;
                } else {
                    c1852h2 = c1852h;
                }
                if ((599187 & i13) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c25613qMo31819i.mo31829s(i13 & 1, z10)) {
                    c25613qMo31819i.m31941z0();
                    if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                        if (i19 != 0) {
                            interfaceC6991f3 = C6981a0.f23513a;
                        } else {
                            interfaceC6991f3 = interfaceC6991f1;
                        }
                        if (i14 != 0) {
                            f11 = 0;
                        }
                        f13 = f11;
                        interfaceC6991f4 = interfaceC6991f3;
                    } else {
                        c25613qMo31819i.mo31803I();
                        f13 = f11;
                        interfaceC6991f4 = interfaceC6991f1;
                    }
                    c25613qMo31819i.m31918Z();
                    C25551T c25551t = C21761Q.f70696b;
                    final float f14 = ((C4292f) c25613qMo31819i.mo31835y(c25551t)).f14580a + f13;
                    final C1852h c1852h3 = c1852h2;
                    C25520F.m31682b(new C25545P0[]{C21835x.f71034a.mo31680b(new C7017y(j11)), c25551t.mo31680b(new C4292f(f14))}, C1853i.m3073c(-2004281689, true, new InterfaceC21237p() { // from class: q0.X0
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                                InterfaceC4280i interfaceC4280iM28484c = C21788c1.m28484c(f13, C21788c1.m28485d(j10, (InterfaceC21759P) interfaceC25604n2.mo31835y(C21761Q.f70695a), f14, interfaceC25604n2), interfaceC4280i, interfaceC6991f4);
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                                if (objMo31795A == c26305a) {
                                    objMo31795A = new C4203d(8);
                                    interfaceC25604n2.mo31830t(objMo31795A);
                                }
                                InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM28484c, false, (InterfaceC21233l) objMo31795A);
                                Unit unit = Unit.f64582a;
                                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                                if (objMo31795A2 == c26305a) {
                                    objMo31795A2 = C21785b1.f70801a;
                                    interfaceC25604n2.mo31830t(objMo31795A2);
                                }
                                InterfaceC4280i interfaceC4280iM25265b = C19051M.m25265b(interfaceC4280iM30493b, unit, (PointerInputEventHandler) objMo31795A2);
                                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, true);
                                int iM31805K = interfaceC25604n2.m31805K();
                                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM25265b, interfaceC25604n2);
                                InterfaceC21000g.f68439I.getClass();
                                C20956E.a aVar = InterfaceC21000g.a.f68441b;
                                if (interfaceC25604n2.mo31821k() == null) {
                                    C4060K.m6155g();
                                    throw null;
                                }
                                interfaceC25604n2.mo31801G();
                                if (interfaceC25604n2.mo31817g()) {
                                    interfaceC25604n2.mo31802H(aVar);
                                } else {
                                    interfaceC25604n2.mo31828r();
                                }
                                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                                InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                                if (interfaceC25604n2.mo31817g() || !C19981l.m26521c(interfaceC25604n2.mo31795A(), Integer.valueOf(iM31805K))) {
                                    C1360f.m2288d(iM31805K, interfaceC25604n2, iM31805K, bVar);
                                }
                                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                                c1852h3.invoke(interfaceC25604n2, 0);
                                interfaceC25604n2.mo31831u();
                            } else {
                                interfaceC25604n2.mo31803I();
                            }
                            return Unit.f64582a;
                        }
                    }, c25613qMo31819i), c25613qMo31819i, 56);
                    interfaceC6991f2 = interfaceC6991f4;
                    f12 = f13;
                } else {
                    c25613qMo31819i.mo31803I();
                    f12 = f11;
                    interfaceC6991f2 = interfaceC6991f1;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: q0.Y0
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            C1852h c1852h4 = c1852h;
                            C21788c1.m28482a(interfaceC4280i, interfaceC6991f2, j10, j11, f12, c1852h4, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i13 = 221184 | i12;
            f11 = f10;
            if ((1572864 & i10) == 0) {
                c1852h2 = c1852h;
                if (c25613qMo31819i.mo31797C(c1852h2)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i13 |= i16;
            } else {
                c1852h2 = c1852h;
            }
            if ((599187 & i13) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c25613qMo31819i.mo31829s(i13 & 1, z10)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        interfaceC6991f3 = C6981a0.f23513a;
                    } else {
                        interfaceC6991f3 = interfaceC6991f1;
                    }
                    if (i14 != 0) {
                        f11 = 0;
                    }
                    f13 = f11;
                    interfaceC6991f4 = interfaceC6991f3;
                } else {
                    if (i19 != 0) {
                        interfaceC6991f3 = C6981a0.f23513a;
                    } else {
                        interfaceC6991f3 = interfaceC6991f1;
                    }
                    if (i14 != 0) {
                        f11 = 0;
                    }
                    f13 = f11;
                    interfaceC6991f4 = interfaceC6991f3;
                }
                c25613qMo31819i.m31918Z();
                C25551T c25551t2 = C21761Q.f70696b;
                final float f15 = ((C4292f) c25613qMo31819i.mo31835y(c25551t2)).f14580a + f13;
                final C1852h c1852h4 = c1852h2;
                C25520F.m31682b(new C25545P0[]{C21835x.f71034a.mo31680b(new C7017y(j11)), c25551t2.mo31680b(new C4292f(f15))}, C1853i.m3073c(-2004281689, true, new InterfaceC21237p() { // from class: q0.X0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                            InterfaceC4280i interfaceC4280iM28484c = C21788c1.m28484c(f13, C21788c1.m28485d(j10, (InterfaceC21759P) interfaceC25604n2.mo31835y(C21761Q.f70695a), f15, interfaceC25604n2), interfaceC4280i, interfaceC6991f4);
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                            if (objMo31795A == c26305a) {
                                objMo31795A = new C4203d(8);
                                interfaceC25604n2.mo31830t(objMo31795A);
                            }
                            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM28484c, false, (InterfaceC21233l) objMo31795A);
                            Unit unit = Unit.f64582a;
                            Object objMo31795A2 = interfaceC25604n2.mo31795A();
                            if (objMo31795A2 == c26305a) {
                                objMo31795A2 = C21785b1.f70801a;
                                interfaceC25604n2.mo31830t(objMo31795A2);
                            }
                            InterfaceC4280i interfaceC4280iM25265b = C19051M.m25265b(interfaceC4280iM30493b, unit, (PointerInputEventHandler) objMo31795A2);
                            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, true);
                            int iM31805K = interfaceC25604n2.m31805K();
                            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM25265b, interfaceC25604n2);
                            InterfaceC21000g.f68439I.getClass();
                            C20956E.a aVar = InterfaceC21000g.a.f68441b;
                            if (interfaceC25604n2.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n2.mo31801G();
                            if (interfaceC25604n2.mo31817g()) {
                                interfaceC25604n2.mo31802H(aVar);
                            } else {
                                interfaceC25604n2.mo31828r();
                            }
                            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                            if (interfaceC25604n2.mo31817g() || !C19981l.m26521c(interfaceC25604n2.mo31795A(), Integer.valueOf(iM31805K))) {
                                C1360f.m2288d(iM31805K, interfaceC25604n2, iM31805K, bVar);
                            }
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                            c1852h4.invoke(interfaceC25604n2, 0);
                            interfaceC25604n2.mo31831u();
                        } else {
                            interfaceC25604n2.mo31803I();
                        }
                        return Unit.f64582a;
                    }
                }, c25613qMo31819i), c25613qMo31819i, 56);
                interfaceC6991f2 = interfaceC6991f4;
                f12 = f13;
            } else {
                c25613qMo31819i.mo31803I();
                f12 = f11;
                interfaceC6991f2 = interfaceC6991f1;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: q0.Y0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h5 = c1852h;
                        C21788c1.m28482a(interfaceC4280i, interfaceC6991f2, j10, j11, f12, c1852h5, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 48;
        interfaceC6991f1 = interfaceC6991f0;
        if ((i10 & C13449BR.showDescription) == 0) {
            if (c25613qMo31819i.mo31816f(j10)) {
                i18 = 256;
            } else {
                i18 = 128;
            }
            i12 |= i18;
        }
        if ((i10 & 3072) == 0) {
            if (c25613qMo31819i.mo31816f(j11)) {
                i17 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i17 = 1024;
            }
            i12 |= i17;
        }
        i13 = i12 | 24576;
        i14 = i11 & 32;
        if (i14 != 0) {
            if ((196608 & i10) == 0) {
                f11 = f10;
                if (c25613qMo31819i.mo31814d(f11)) {
                    i15 = 131072;
                } else {
                    i15 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i13 |= i15;
            }
            if ((1572864 & i10) == 0) {
                c1852h2 = c1852h;
                if (c25613qMo31819i.mo31797C(c1852h2)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i13 |= i16;
            } else {
                c1852h2 = c1852h;
            }
            if ((599187 & i13) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c25613qMo31819i.mo31829s(i13 & 1, z10)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        interfaceC6991f3 = C6981a0.f23513a;
                    } else {
                        interfaceC6991f3 = interfaceC6991f1;
                    }
                    if (i14 != 0) {
                        f11 = 0;
                    }
                    f13 = f11;
                    interfaceC6991f4 = interfaceC6991f3;
                } else {
                    if (i19 != 0) {
                        interfaceC6991f3 = C6981a0.f23513a;
                    } else {
                        interfaceC6991f3 = interfaceC6991f1;
                    }
                    if (i14 != 0) {
                        f11 = 0;
                    }
                    f13 = f11;
                    interfaceC6991f4 = interfaceC6991f3;
                }
                c25613qMo31819i.m31918Z();
                C25551T c25551t3 = C21761Q.f70696b;
                final float f16 = ((C4292f) c25613qMo31819i.mo31835y(c25551t3)).f14580a + f13;
                final C1852h c1852h5 = c1852h2;
                C25520F.m31682b(new C25545P0[]{C21835x.f71034a.mo31680b(new C7017y(j11)), c25551t3.mo31680b(new C4292f(f16))}, C1853i.m3073c(-2004281689, true, new InterfaceC21237p() { // from class: q0.X0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                            InterfaceC4280i interfaceC4280iM28484c = C21788c1.m28484c(f13, C21788c1.m28485d(j10, (InterfaceC21759P) interfaceC25604n2.mo31835y(C21761Q.f70695a), f16, interfaceC25604n2), interfaceC4280i, interfaceC6991f4);
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                            if (objMo31795A == c26305a) {
                                objMo31795A = new C4203d(8);
                                interfaceC25604n2.mo31830t(objMo31795A);
                            }
                            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM28484c, false, (InterfaceC21233l) objMo31795A);
                            Unit unit = Unit.f64582a;
                            Object objMo31795A2 = interfaceC25604n2.mo31795A();
                            if (objMo31795A2 == c26305a) {
                                objMo31795A2 = C21785b1.f70801a;
                                interfaceC25604n2.mo31830t(objMo31795A2);
                            }
                            InterfaceC4280i interfaceC4280iM25265b = C19051M.m25265b(interfaceC4280iM30493b, unit, (PointerInputEventHandler) objMo31795A2);
                            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, true);
                            int iM31805K = interfaceC25604n2.m31805K();
                            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM25265b, interfaceC25604n2);
                            InterfaceC21000g.f68439I.getClass();
                            C20956E.a aVar = InterfaceC21000g.a.f68441b;
                            if (interfaceC25604n2.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n2.mo31801G();
                            if (interfaceC25604n2.mo31817g()) {
                                interfaceC25604n2.mo31802H(aVar);
                            } else {
                                interfaceC25604n2.mo31828r();
                            }
                            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                            if (interfaceC25604n2.mo31817g() || !C19981l.m26521c(interfaceC25604n2.mo31795A(), Integer.valueOf(iM31805K))) {
                                C1360f.m2288d(iM31805K, interfaceC25604n2, iM31805K, bVar);
                            }
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                            c1852h5.invoke(interfaceC25604n2, 0);
                            interfaceC25604n2.mo31831u();
                        } else {
                            interfaceC25604n2.mo31803I();
                        }
                        return Unit.f64582a;
                    }
                }, c25613qMo31819i), c25613qMo31819i, 56);
                interfaceC6991f2 = interfaceC6991f4;
                f12 = f13;
            } else {
                c25613qMo31819i.mo31803I();
                f12 = f11;
                interfaceC6991f2 = interfaceC6991f1;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: q0.Y0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h6 = c1852h;
                        C21788c1.m28482a(interfaceC4280i, interfaceC6991f2, j10, j11, f12, c1852h6, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i13 = 221184 | i12;
        f11 = f10;
        if ((1572864 & i10) == 0) {
            c1852h2 = c1852h;
            if (c25613qMo31819i.mo31797C(c1852h2)) {
                i16 = 1048576;
            } else {
                i16 = 524288;
            }
            i13 |= i16;
        } else {
            c1852h2 = c1852h;
        }
        if ((599187 & i13) != 599186) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c25613qMo31819i.mo31829s(i13 & 1, z10)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                if (i19 != 0) {
                    interfaceC6991f3 = C6981a0.f23513a;
                } else {
                    interfaceC6991f3 = interfaceC6991f1;
                }
                if (i14 != 0) {
                    f11 = 0;
                }
                f13 = f11;
                interfaceC6991f4 = interfaceC6991f3;
            } else {
                if (i19 != 0) {
                    interfaceC6991f3 = C6981a0.f23513a;
                } else {
                    interfaceC6991f3 = interfaceC6991f1;
                }
                if (i14 != 0) {
                    f11 = 0;
                }
                f13 = f11;
                interfaceC6991f4 = interfaceC6991f3;
            }
            c25613qMo31819i.m31918Z();
            C25551T c25551t4 = C21761Q.f70696b;
            final float f17 = ((C4292f) c25613qMo31819i.mo31835y(c25551t4)).f14580a + f13;
            final C1852h c1852h6 = c1852h2;
            C25520F.m31682b(new C25545P0[]{C21835x.f71034a.mo31680b(new C7017y(j11)), c25551t4.mo31680b(new C4292f(f17))}, C1853i.m3073c(-2004281689, true, new InterfaceC21237p() { // from class: q0.X0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        InterfaceC4280i interfaceC4280iM28484c = C21788c1.m28484c(f13, C21788c1.m28485d(j10, (InterfaceC21759P) interfaceC25604n2.mo31835y(C21761Q.f70695a), f17, interfaceC25604n2), interfaceC4280i, interfaceC6991f4);
                        Object objMo31795A = interfaceC25604n2.mo31795A();
                        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                        if (objMo31795A == c26305a) {
                            objMo31795A = new C4203d(8);
                            interfaceC25604n2.mo31830t(objMo31795A);
                        }
                        InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM28484c, false, (InterfaceC21233l) objMo31795A);
                        Unit unit = Unit.f64582a;
                        Object objMo31795A2 = interfaceC25604n2.mo31795A();
                        if (objMo31795A2 == c26305a) {
                            objMo31795A2 = C21785b1.f70801a;
                            interfaceC25604n2.mo31830t(objMo31795A2);
                        }
                        InterfaceC4280i interfaceC4280iM25265b = C19051M.m25265b(interfaceC4280iM30493b, unit, (PointerInputEventHandler) objMo31795A2);
                        InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, true);
                        int iM31805K = interfaceC25604n2.m31805K();
                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM25265b, interfaceC25604n2);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar = InterfaceC21000g.a.f68441b;
                        if (interfaceC25604n2.mo31821k() == null) {
                            C4060K.m6155g();
                            throw null;
                        }
                        interfaceC25604n2.mo31801G();
                        if (interfaceC25604n2.mo31817g()) {
                            interfaceC25604n2.mo31802H(aVar);
                        } else {
                            interfaceC25604n2.mo31828r();
                        }
                        C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                        InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                        if (interfaceC25604n2.mo31817g() || !C19981l.m26521c(interfaceC25604n2.mo31795A(), Integer.valueOf(iM31805K))) {
                            C1360f.m2288d(iM31805K, interfaceC25604n2, iM31805K, bVar);
                        }
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                        c1852h6.invoke(interfaceC25604n2, 0);
                        interfaceC25604n2.mo31831u();
                    } else {
                        interfaceC25604n2.mo31803I();
                    }
                    return Unit.f64582a;
                }
            }, c25613qMo31819i), c25613qMo31819i, 56);
            interfaceC6991f2 = interfaceC6991f4;
            f12 = f13;
        } else {
            c25613qMo31819i.mo31803I();
            f12 = f11;
            interfaceC6991f2 = interfaceC6991f1;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: q0.Y0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h7 = c1852h;
                    C21788c1.m28482a(interfaceC4280i, interfaceC6991f2, j10, j11, f12, c1852h7, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x015a  */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:95:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0108  */
    /* JADX WARN: Code duplicated, block: B:98:0x0150  */
    /* JADX INFO: renamed from: b */
    public static final void m28483b(final InterfaceC21222a interfaceC21222a, final InterfaceC4280i interfaceC4280i, boolean z10, final InterfaceC6991f0 interfaceC6991f0, final long j10, final long j11, final float f10, final InterfaceC4709k interfaceC4709k, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        InterfaceC21222a interfaceC21222a2;
        int i12;
        boolean z11;
        int i13;
        InterfaceC4709k interfaceC4709k2;
        C1852h c1852h2;
        boolean z12;
        final boolean z13;
        C25550S0 c25550s0M31919a0;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2141308794);
        if ((i10 & 6) == 0) {
            interfaceC21222a2 = interfaceC21222a;
            i12 = (c25613qMo31819i.mo31797C(interfaceC21222a2) ? 4 : 2) | i10;
        } else {
            interfaceC21222a2 = interfaceC21222a;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        int i20 = i11 & 4;
        if (i20 == 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                z11 = z10;
                i12 |= c25613qMo31819i.mo31813c(z11) ? 256 : 128;
            }
            if ((i10 & 3072) == 0) {
                if (c25613qMo31819i.mo31809O(interfaceC6991f0)) {
                    i19 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i19 = 1024;
                }
                i12 |= i19;
            }
            if ((i10 & 24576) == 0) {
                if (c25613qMo31819i.mo31816f(j10)) {
                    i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i18;
            }
            if ((196608 & i10) == 0) {
                if (c25613qMo31819i.mo31816f(j11)) {
                    i17 = 131072;
                } else {
                    i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i17;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c25613qMo31819i.mo31809O(null)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i12 |= i13;
            }
            if ((12582912 & i10) == 0) {
                if (c25613qMo31819i.mo31814d(f10)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i12 |= i16;
            }
            if ((100663296 & i10) == 0) {
                interfaceC4709k2 = interfaceC4709k;
                if (c25613qMo31819i.mo31809O(interfaceC4709k2)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i12 |= i15;
            } else {
                interfaceC4709k2 = interfaceC4709k;
            }
            if ((805306368 & i10) == 0) {
                c1852h2 = c1852h;
                if (c25613qMo31819i.mo31797C(c1852h2)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i12 |= i14;
            } else {
                c1852h2 = c1852h;
            }
            if ((306783379 & i12) != 306783378) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (c25613qMo31819i.mo31829s(i12 & 1, z12)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) == 0 && !c25613qMo31819i.m31925g0()) {
                    c25613qMo31819i.mo31803I();
                } else if (i20 != 0) {
                    z11 = true;
                }
                final boolean z14 = z11;
                c25613qMo31819i.m31918Z();
                C25551T c25551t = C21761Q.f70696b;
                final float f11 = ((C4292f) c25613qMo31819i.mo31835y(c25551t)).f14580a + f10;
                final InterfaceC21222a interfaceC21222a3 = interfaceC21222a2;
                final InterfaceC4709k interfaceC4709k3 = interfaceC4709k2;
                final C1852h c1852h3 = c1852h2;
                C25520F.m31682b(new C25545P0[]{C21835x.f71034a.mo31680b(new C7017y(j11)), c25551t.mo31680b(new C4292f(f11))}, C1853i.m3073c(-1766606150, true, new InterfaceC21237p() { // from class: q0.Z0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                            C25519E1 c25519e1 = C21790d0.f70823a;
                            InterfaceC4280i interfaceC4280iM4800b = C2980U.m4800b(C21788c1.m28484c(f10, C21788c1.m28485d(j10, (InterfaceC21759P) interfaceC25604n2.mo31835y(C21761Q.f70695a), f11, interfaceC25604n2), interfaceC4280i.mo6436d1(C21802h0.f70879a), interfaceC6991f0), interfaceC4709k3, C21822q0.m28501a(), z14, null, interfaceC21222a3, 24);
                            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, true);
                            int iM31805K = interfaceC25604n2.m31805K();
                            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4800b, interfaceC25604n2);
                            InterfaceC21000g.f68439I.getClass();
                            C20956E.a aVar = InterfaceC21000g.a.f68441b;
                            if (interfaceC25604n2.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n2.mo31801G();
                            if (interfaceC25604n2.mo31817g()) {
                                interfaceC25604n2.mo31802H(aVar);
                            } else {
                                interfaceC25604n2.mo31828r();
                            }
                            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                            if (interfaceC25604n2.mo31817g() || !C19981l.m26521c(interfaceC25604n2.mo31795A(), Integer.valueOf(iM31805K))) {
                                C1360f.m2288d(iM31805K, interfaceC25604n2, iM31805K, bVar);
                            }
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                            c1852h3.invoke(interfaceC25604n2, 0);
                            interfaceC25604n2.mo31831u();
                        } else {
                            interfaceC25604n2.mo31803I();
                        }
                        return Unit.f64582a;
                    }
                }, c25613qMo31819i), c25613qMo31819i, 56);
                z13 = z14;
            } else {
                c25613qMo31819i.mo31803I();
                z13 = z11;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: q0.a1
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h4 = c1852h;
                        int i21 = i11;
                        C21788c1.m28483b(interfaceC21222a, interfaceC4280i, z13, interfaceC6991f0, j10, j11, f10, interfaceC4709k, c1852h4, (InterfaceC25604n) obj, iM16738m, i21);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        z11 = z10;
        if ((i10 & 3072) == 0) {
            if (c25613qMo31819i.mo31809O(interfaceC6991f0)) {
                i19 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i19 = 1024;
            }
            i12 |= i19;
        }
        if ((i10 & 24576) == 0) {
            if (c25613qMo31819i.mo31816f(j10)) {
                i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 |= i18;
        }
        if ((196608 & i10) == 0) {
            if (c25613qMo31819i.mo31816f(j11)) {
                i17 = 131072;
            } else {
                i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i12 |= i17;
        }
        if ((i11 & 64) != 0) {
            i12 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            if (c25613qMo31819i.mo31809O(null)) {
                i13 = 1048576;
            } else {
                i13 = 524288;
            }
            i12 |= i13;
        }
        if ((12582912 & i10) == 0) {
            if (c25613qMo31819i.mo31814d(f10)) {
                i16 = 8388608;
            } else {
                i16 = 4194304;
            }
            i12 |= i16;
        }
        if ((100663296 & i10) == 0) {
            interfaceC4709k2 = interfaceC4709k;
            if (c25613qMo31819i.mo31809O(interfaceC4709k2)) {
                i15 = 67108864;
            } else {
                i15 = 33554432;
            }
            i12 |= i15;
        } else {
            interfaceC4709k2 = interfaceC4709k;
        }
        if ((805306368 & i10) == 0) {
            c1852h2 = c1852h;
            if (c25613qMo31819i.mo31797C(c1852h2)) {
                i14 = 536870912;
            } else {
                i14 = 268435456;
            }
            i12 |= i14;
        } else {
            c1852h2 = c1852h;
        }
        if ((306783379 & i12) != 306783378) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, z12)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0) {
                if (i20 != 0) {
                    z11 = true;
                }
            } else if (i20 != 0) {
                z11 = true;
            }
            final boolean z15 = z11;
            c25613qMo31819i.m31918Z();
            C25551T c25551t2 = C21761Q.f70696b;
            final float f12 = ((C4292f) c25613qMo31819i.mo31835y(c25551t2)).f14580a + f10;
            final InterfaceC21222a interfaceC21222a4 = interfaceC21222a2;
            final InterfaceC4709k interfaceC4709k4 = interfaceC4709k2;
            final C1852h c1852h4 = c1852h2;
            C25520F.m31682b(new C25545P0[]{C21835x.f71034a.mo31680b(new C7017y(j11)), c25551t2.mo31680b(new C4292f(f12))}, C1853i.m3073c(-1766606150, true, new InterfaceC21237p() { // from class: q0.Z0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        C25519E1 c25519e1 = C21790d0.f70823a;
                        InterfaceC4280i interfaceC4280iM4800b = C2980U.m4800b(C21788c1.m28484c(f10, C21788c1.m28485d(j10, (InterfaceC21759P) interfaceC25604n2.mo31835y(C21761Q.f70695a), f12, interfaceC25604n2), interfaceC4280i.mo6436d1(C21802h0.f70879a), interfaceC6991f0), interfaceC4709k4, C21822q0.m28501a(), z15, null, interfaceC21222a4, 24);
                        InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, true);
                        int iM31805K = interfaceC25604n2.m31805K();
                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4800b, interfaceC25604n2);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar = InterfaceC21000g.a.f68441b;
                        if (interfaceC25604n2.mo31821k() == null) {
                            C4060K.m6155g();
                            throw null;
                        }
                        interfaceC25604n2.mo31801G();
                        if (interfaceC25604n2.mo31817g()) {
                            interfaceC25604n2.mo31802H(aVar);
                        } else {
                            interfaceC25604n2.mo31828r();
                        }
                        C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                        InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                        if (interfaceC25604n2.mo31817g() || !C19981l.m26521c(interfaceC25604n2.mo31795A(), Integer.valueOf(iM31805K))) {
                            C1360f.m2288d(iM31805K, interfaceC25604n2, iM31805K, bVar);
                        }
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                        c1852h4.invoke(interfaceC25604n2, 0);
                        interfaceC25604n2.mo31831u();
                    } else {
                        interfaceC25604n2.mo31803I();
                    }
                    return Unit.f64582a;
                }
            }, c25613qMo31819i), c25613qMo31819i, 56);
            z13 = z15;
        } else {
            c25613qMo31819i.mo31803I();
            z13 = z11;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: q0.a1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h5 = c1852h;
                    int i21 = i11;
                    C21788c1.m28483b(interfaceC21222a, interfaceC4280i, z13, interfaceC6991f0, j10, j11, f10, interfaceC4709k, c1852h5, (InterfaceC25604n) obj, iM16738m, i21);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC4280i m28484c(float f10, long j10, InterfaceC4280i interfaceC4280i, InterfaceC6991f0 interfaceC6991f0) {
        return C3300f.m5179f(C3058w.m4886b(C5673w.m8268a(interfaceC4280i, f10, interfaceC6991f0, false, 0L, 24).mo6436d1(InterfaceC4280i.a.f14547a), j10, interfaceC6991f0), interfaceC6991f0);
    }

    /* JADX INFO: renamed from: d */
    public static final long m28485d(long j10, InterfaceC21759P interfaceC21759P, float f10, InterfaceC25604n interfaceC25604n) {
        if (!C7017y.m9470c(j10, ((C21817o) interfaceC25604n.mo31835y(C21819p.f70954a)).m28496c()) || interfaceC21759P == null) {
            interfaceC25604n.mo31810P(-1124546347);
            interfaceC25604n.mo31804J();
            return j10;
        }
        interfaceC25604n.mo31810P(-1124614454);
        long jMo28461a = interfaceC21759P.mo28461a(j10, f10, interfaceC25604n, 0);
        interfaceC25604n.mo31804J();
        return jMo28461a;
    }
}
