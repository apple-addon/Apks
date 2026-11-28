package com.apple.android.music.player2;

import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p170I.C2044B0;
import p170I.C2098c;
import p170I.C2104e;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p368Rb.C5051F;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player2.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13914D0 {
    /* JADX WARN: Code duplicated, block: B:31:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:33:0x0074  */
    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x00be  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:56:0x0107  */
    /* JADX WARN: Code duplicated, block: B:57:0x0109  */
    /* JADX WARN: Code duplicated, block: B:60:0x0115 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x0117  */
    /* JADX WARN: Code duplicated, block: B:65:0x0158  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m17531a(final InterfaceC4280i interfaceC4280i, final boolean z10, final InterfaceC21222a onClick, final C13935H.a aVar, boolean z11, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        boolean z12;
        int i12;
        boolean z13;
        Object objMo31795A;
        InterfaceC25604n.a.C26305a c26305a;
        final InterfaceC4052G interfaceC4052G;
        Object objMo31795A2;
        final C2098c c2098c;
        boolean zMo31797C;
        Object objMo31795A3;
        final boolean z14;
        InterfaceC21222a interfaceC21222a;
        boolean zMo31797C2;
        Object objMo31795A4;
        long j10;
        boolean z15;
        boolean zMo31809O;
        Object objMo31795A5;
        C25613q c25613q;
        final boolean z16;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(183227289);
        int i13 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(onClick) ? 256 : 128) | (c25613qMo31819i.mo31809O(aVar) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        int i14 = i11 & 16;
        if (i14 == 0) {
            if ((i10 & 24576) == 0) {
                z12 = z11;
                i13 |= c25613qMo31819i.mo31813c(z12) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 = i13 | 196608;
            if ((74899 & i12) == 74898 || !c25613qMo31819i.mo31820j()) {
                if (i14 != 0) {
                    z13 = true;
                } else {
                    z13 = z12;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    C25549S c25549s = C25555V.f87862a;
                    objMo31795A = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
                }
                interfaceC4052G = (InterfaceC4052G) objMo31795A;
                c25613qMo31819i.mo31810P(297793664);
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = C2104e.m3484a(0.0f);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c2098c = (C2098c) objMo31795A2;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(297795648);
                zMo31797C = c25613qMo31819i.mo31797C(interfaceC4052G) | c25613qMo31819i.mo31797C(c2098c);
                objMo31795A3 = c25613qMo31819i.mo31795A();
                if (!zMo31797C || objMo31795A3 == c26305a) {
                    z14 = z10;
                    objMo31795A3 = new InterfaceC21222a() { // from class: com.apple.android.music.player2.x0
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            return C4101g.m6221c(interfaceC4052G, null, null, new C13912C0(c2098c, null, z14), 3);
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A3);
                } else {
                    z14 = z10;
                }
                interfaceC21222a = (InterfaceC21222a) objMo31795A3;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(297804832);
                zMo31797C2 = c25613qMo31819i.mo31797C(null) | c25613qMo31819i.mo31809O(interfaceC21222a);
                objMo31795A4 = c25613qMo31819i.mo31795A();
                if (zMo31797C2 || objMo31795A4 == c26305a) {
                    objMo31795A4 = new C14004z0(interfaceC21222a, null);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                c25613qMo31819i.m31917Y(false);
                C25555V.m31754g(null, (InterfaceC21237p) objMo31795A4, c25613qMo31819i);
                if (z13) {
                    j10 = aVar.f48545c;
                } else {
                    j10 = aVar.f48546d;
                }
                c25613qMo31819i.mo31810P(297814596);
                if ((i12 & 896) == 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zMo31809O = z15 | c25613qMo31819i.mo31809O(interfaceC21222a);
                objMo31795A5 = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A5 == c26305a) {
                    objMo31795A5 = new C5051F(onClick, 2, interfaceC21222a);
                    c25613qMo31819i.mo31830t(objMo31795A5);
                }
                c25613qMo31819i.m31917Y(false);
                c25613q = c25613qMo31819i;
                boolean z17 = z13;
                C13934G.m17542b(interfaceC4280i, aVar, (InterfaceC21222a) objMo31795A5, z17, C1853i.m3073c(-1834824, true, new C13910B0(z14, c2098c, aVar, j10), c25613qMo31819i), c25613q, (i12 & 14) | 24576 | ((i12 >> 6) & 112) | ((i12 >> 3) & 7168));
                z16 = z17;
            } else {
                c25613qMo31819i.mo31803I();
                c25613q = c25613qMo31819i;
                z16 = z12;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.player2.y0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C13935H.a aVar2 = aVar;
                        boolean z18 = z16;
                        C13914D0.m17531a(interfaceC4280i, z10, onClick, aVar2, z18, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i13 |= 24576;
        z12 = z11;
        i12 = i13 | 196608;
        if ((74899 & i12) == 74898) {
            if (i14 != 0) {
                z13 = true;
            } else {
                z13 = z12;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                C25549S c25549s2 = C25555V.f87862a;
                objMo31795A = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            interfaceC4052G = (InterfaceC4052G) objMo31795A;
            c25613qMo31819i.mo31810P(297793664);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = C2104e.m3484a(0.0f);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c2098c = (C2098c) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(297795648);
            zMo31797C = c25613qMo31819i.mo31797C(interfaceC4052G) | c25613qMo31819i.mo31797C(c2098c);
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C) {
                z14 = z10;
                objMo31795A3 = new InterfaceC21222a() { // from class: com.apple.android.music.player2.x0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return C4101g.m6221c(interfaceC4052G, null, null, new C13912C0(c2098c, null, z14), 3);
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                z14 = z10;
                objMo31795A3 = new InterfaceC21222a() { // from class: com.apple.android.music.player2.x0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return C4101g.m6221c(interfaceC4052G, null, null, new C13912C0(c2098c, null, z14), 3);
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            interfaceC21222a = (InterfaceC21222a) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(297804832);
            zMo31797C2 = c25613qMo31819i.mo31797C(null) | c25613qMo31819i.mo31809O(interfaceC21222a);
            objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C2) {
                objMo31795A4 = new C14004z0(interfaceC21222a, null);
                c25613qMo31819i.mo31830t(objMo31795A4);
            } else {
                objMo31795A4 = new C14004z0(interfaceC21222a, null);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(null, (InterfaceC21237p) objMo31795A4, c25613qMo31819i);
            if (z13) {
                j10 = aVar.f48545c;
            } else {
                j10 = aVar.f48546d;
            }
            c25613qMo31819i.mo31810P(297814596);
            if ((i12 & 896) == 256) {
                z15 = true;
            } else {
                z15 = false;
            }
            zMo31809O = z15 | c25613qMo31819i.mo31809O(interfaceC21222a);
            objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31809O) {
                objMo31795A5 = new C5051F(onClick, 2, interfaceC21222a);
                c25613qMo31819i.mo31830t(objMo31795A5);
            } else {
                objMo31795A5 = new C5051F(onClick, 2, interfaceC21222a);
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            boolean z18 = z13;
            C13934G.m17542b(interfaceC4280i, aVar, (InterfaceC21222a) objMo31795A5, z18, C1853i.m3073c(-1834824, true, new C13910B0(z14, c2098c, aVar, j10), c25613qMo31819i), c25613q, (i12 & 14) | 24576 | ((i12 >> 6) & 112) | ((i12 >> 3) & 7168));
            z16 = z18;
        } else {
            if (i14 != 0) {
                z13 = true;
            } else {
                z13 = z12;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                C25549S c25549s3 = C25555V.f87862a;
                objMo31795A = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            interfaceC4052G = (InterfaceC4052G) objMo31795A;
            c25613qMo31819i.mo31810P(297793664);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = C2104e.m3484a(0.0f);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c2098c = (C2098c) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(297795648);
            zMo31797C = c25613qMo31819i.mo31797C(interfaceC4052G) | c25613qMo31819i.mo31797C(c2098c);
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C) {
                z14 = z10;
                objMo31795A3 = new InterfaceC21222a() { // from class: com.apple.android.music.player2.x0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return C4101g.m6221c(interfaceC4052G, null, null, new C13912C0(c2098c, null, z14), 3);
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                z14 = z10;
                objMo31795A3 = new InterfaceC21222a() { // from class: com.apple.android.music.player2.x0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return C4101g.m6221c(interfaceC4052G, null, null, new C13912C0(c2098c, null, z14), 3);
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            interfaceC21222a = (InterfaceC21222a) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(297804832);
            zMo31797C2 = c25613qMo31819i.mo31797C(null) | c25613qMo31819i.mo31809O(interfaceC21222a);
            objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C2) {
                objMo31795A4 = new C14004z0(interfaceC21222a, null);
                c25613qMo31819i.mo31830t(objMo31795A4);
            } else {
                objMo31795A4 = new C14004z0(interfaceC21222a, null);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(null, (InterfaceC21237p) objMo31795A4, c25613qMo31819i);
            if (z13) {
                j10 = aVar.f48545c;
            } else {
                j10 = aVar.f48546d;
            }
            c25613qMo31819i.mo31810P(297814596);
            if ((i12 & 896) == 256) {
                z15 = true;
            } else {
                z15 = false;
            }
            zMo31809O = z15 | c25613qMo31819i.mo31809O(interfaceC21222a);
            objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31809O) {
                objMo31795A5 = new C5051F(onClick, 2, interfaceC21222a);
                c25613qMo31819i.mo31830t(objMo31795A5);
            } else {
                objMo31795A5 = new C5051F(onClick, 2, interfaceC21222a);
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            boolean z19 = z13;
            C13934G.m17542b(interfaceC4280i, aVar, (InterfaceC21222a) objMo31795A5, z19, C1853i.m3073c(-1834824, true, new C13910B0(z14, c2098c, aVar, j10), c25613qMo31819i), c25613q, (i12 & 14) | 24576 | ((i12 >> 6) & 112) | ((i12 >> 3) & 7168));
            z16 = z19;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.player2.y0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C13935H.a aVar2 = aVar;
                    boolean z110 = z16;
                    C13914D0.m17531a(interfaceC4280i, z10, onClick, aVar2, z110, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
