package p920w0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p048C4.C0558f;
import p151H0.C1852h;
import p151H0.C1853i;
import p212K.C2965M;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p438V0.InterfaceC6991f0;
import p803oi.InterfaceC21237p;
import p963y0.C25263s;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: w0.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23996T {
    /* JADX WARN: Code duplicated, block: B:100:0x0120  */
    /* JADX WARN: Code duplicated, block: B:101:0x0128  */
    /* JADX WARN: Code duplicated, block: B:104:0x014a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0194  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:94:0x0100  */
    /* JADX WARN: Code duplicated, block: B:95:0x010f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0114  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m30327a(InterfaceC4280i interfaceC4280i, InterfaceC6991f0 interfaceC6991f0, C23955N c23955n, C23969P c23969p, C2965M c2965m, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        InterfaceC4280i interfaceC4280i2;
        int i12;
        InterfaceC6991f0 interfaceC6991f1;
        C23955N c23955n2;
        C23969P c23969pM30312b;
        C2965M c2965m2;
        boolean z10;
        C25613q c25613q;
        final InterfaceC4280i interfaceC4280i3;
        final InterfaceC6991f0 interfaceC6991f2;
        final C23955N c23955n3;
        final C23969P c23969p2;
        final C2965M c2965m3;
        C25550S0 c25550s0M31919a0;
        InterfaceC4280i interfaceC4280i4;
        InterfaceC6991f0 interfaceC6991f0M30368b;
        C23955N c23955nM30313c;
        InterfaceC4280i interfaceC4280i5;
        C23969P c23969p3;
        InterfaceC6991f0 interfaceC6991f3;
        C2965M c2965m4;
        InterfaceC25604n.a.C26305a c26305a;
        Object objMo31795A;
        int i13;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1359693790);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
            interfaceC4280i2 = interfaceC4280i;
        } else if ((i10 & 6) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 4 : 2) | i10;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                interfaceC6991f1 = interfaceC6991f0;
                int i15 = c25613qMo31819i.mo31809O(interfaceC6991f1) ? 32 : 16;
                i12 |= i15;
            } else {
                interfaceC6991f1 = interfaceC6991f0;
            }
            i12 |= i15;
        } else {
            interfaceC6991f1 = interfaceC6991f0;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            if ((i11 & 4) == 0) {
                c23955n2 = c23955n;
                int i16 = c25613qMo31819i.mo31809O(c23955n2) ? 256 : 128;
                i12 |= i16;
            } else {
                c23955n2 = c23955n;
            }
            i12 |= i16;
        } else {
            c23955n2 = c23955n;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                c23969pM30312b = c23969p;
                int i17 = c25613qMo31819i.mo31809O(c23969pM30312b) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
                i12 |= i17;
            } else {
                c23969pM30312b = c23969p;
            }
            i12 |= i17;
        } else {
            c23969pM30312b = c23969p;
        }
        int i18 = i11 & 16;
        if (i18 == 0) {
            if ((i10 & 24576) == 0) {
                c2965m2 = c2965m;
                i12 |= c25613qMo31819i.mo31809O(c2965m2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((196608 & i10) == 0) {
                if (c25613qMo31819i.mo31797C(c1852h)) {
                    i13 = 131072;
                } else {
                    i13 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i13;
            }
            if ((74899 & i12) != 74898) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c25613qMo31819i.mo31829s(i12 & 1, z10)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                    if (i14 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i2;
                    }
                    if ((i11 & 2) != 0) {
                        interfaceC6991f0M30368b = C24074d4.m30368b(C25263s.f86576c, c25613qMo31819i);
                        i12 &= -113;
                    } else {
                        interfaceC6991f0M30368b = interfaceC6991f1;
                    }
                    if ((i11 & 4) != 0) {
                        c23955nM30313c = C23962O.m30313c((C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a));
                        i12 &= -897;
                    } else {
                        c23955nM30313c = c23955n2;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        c23969pM30312b = C23962O.m30312b(0.0f, 63);
                    }
                    if (i18 != 0) {
                        C23969P c23969p4 = c23969pM30312b;
                        interfaceC4280i5 = interfaceC4280i4;
                        c23969p3 = c23969p4;
                        interfaceC6991f3 = interfaceC6991f0M30368b;
                        c2965m4 = null;
                    } else {
                        C23969P c23969p5 = c23969pM30312b;
                        interfaceC4280i5 = interfaceC4280i4;
                        c23969p3 = c23969p5;
                        interfaceC6991f3 = interfaceC6991f0M30368b;
                        c2965m4 = c2965m2;
                    }
                } else {
                    c25613qMo31819i.mo31803I();
                    if ((i11 & 2) != 0) {
                        i12 &= -113;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                    }
                    interfaceC6991f3 = interfaceC6991f1;
                    c23955nM30313c = c23955n2;
                    c23969p3 = c23969pM30312b;
                    c2965m4 = c2965m2;
                    interfaceC4280i5 = interfaceC4280i2;
                }
                c25613qMo31819i.m31918Z();
                long j10 = c23955nM30313c.f80198a;
                c23969p3.getClass();
                c25613qMo31819i.mo31810P(-1763481333);
                c26305a = InterfaceC25604n.a.f87992a;
                c25613qMo31819i.mo31810P(167751211);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == c26305a) {
                    objMo31795A = C0558f.m1093h(new C4292f(c23969p3.f80233a));
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(false);
                c25613q = c25613qMo31819i;
                C24147m5.m30401a(interfaceC4280i5, interfaceC6991f3, j10, c23955nM30313c.f80199b, 0.0f, ((C4292f) ((InterfaceC25623t0) objMo31795A).getValue()).f14580a, c2965m4, C1853i.m3073c(-97109725, true, new C23989S(c1852h), c25613qMo31819i), c25613q, (i12 & 14) | 12582912 | (i12 & 112) | ((i12 << 6) & 3670016), 16);
                c23955n3 = c23955nM30313c;
                interfaceC6991f2 = interfaceC6991f3;
                c2965m3 = c2965m4;
                c23969p2 = c23969p3;
                interfaceC4280i3 = interfaceC4280i5;
            } else {
                c25613q = c25613qMo31819i;
                c25613q.mo31803I();
                interfaceC4280i3 = interfaceC4280i2;
                interfaceC6991f2 = interfaceC6991f1;
                c23955n3 = c23955n2;
                c23969p2 = c23969pM30312b;
                c2965m3 = c2965m2;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.Q
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h2 = c1852h;
                        C23996T.m30327a(interfaceC4280i3, interfaceC6991f2, c23955n3, c23969p2, c2965m3, c1852h2, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 24576;
        c2965m2 = c2965m;
        if ((196608 & i10) == 0) {
            if (c25613qMo31819i.mo31797C(c1852h)) {
                i13 = 131072;
            } else {
                i13 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i12 |= i13;
        }
        if ((74899 & i12) != 74898) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, z10)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                if (i14 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i2;
                }
                if ((i11 & 2) != 0) {
                    interfaceC6991f0M30368b = C24074d4.m30368b(C25263s.f86576c, c25613qMo31819i);
                    i12 &= -113;
                } else {
                    interfaceC6991f0M30368b = interfaceC6991f1;
                }
                if ((i11 & 4) != 0) {
                    c23955nM30313c = C23962O.m30313c((C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a));
                    i12 &= -897;
                } else {
                    c23955nM30313c = c23955n2;
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    c23969pM30312b = C23962O.m30312b(0.0f, 63);
                }
                if (i18 != 0) {
                    C23969P c23969p6 = c23969pM30312b;
                    interfaceC4280i5 = interfaceC4280i4;
                    c23969p3 = c23969p6;
                    interfaceC6991f3 = interfaceC6991f0M30368b;
                    c2965m4 = null;
                } else {
                    C23969P c23969p7 = c23969pM30312b;
                    interfaceC4280i5 = interfaceC4280i4;
                    c23969p3 = c23969p7;
                    interfaceC6991f3 = interfaceC6991f0M30368b;
                    c2965m4 = c2965m2;
                }
            } else {
                if (i14 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i2;
                }
                if ((i11 & 2) != 0) {
                    interfaceC6991f0M30368b = C24074d4.m30368b(C25263s.f86576c, c25613qMo31819i);
                    i12 &= -113;
                } else {
                    interfaceC6991f0M30368b = interfaceC6991f1;
                }
                if ((i11 & 4) != 0) {
                    c23955nM30313c = C23962O.m30313c((C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a));
                    i12 &= -897;
                } else {
                    c23955nM30313c = c23955n2;
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    c23969pM30312b = C23962O.m30312b(0.0f, 63);
                }
                if (i18 != 0) {
                    C23969P c23969p8 = c23969pM30312b;
                    interfaceC4280i5 = interfaceC4280i4;
                    c23969p3 = c23969p8;
                    interfaceC6991f3 = interfaceC6991f0M30368b;
                    c2965m4 = null;
                } else {
                    C23969P c23969p9 = c23969pM30312b;
                    interfaceC4280i5 = interfaceC4280i4;
                    c23969p3 = c23969p9;
                    interfaceC6991f3 = interfaceC6991f0M30368b;
                    c2965m4 = c2965m2;
                }
            }
            c25613qMo31819i.m31918Z();
            long j11 = c23955nM30313c.f80198a;
            c23969p3.getClass();
            c25613qMo31819i.mo31810P(-1763481333);
            c26305a = InterfaceC25604n.a.f87992a;
            c25613qMo31819i.mo31810P(167751211);
            objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(new C4292f(c23969p3.f80233a));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C24147m5.m30401a(interfaceC4280i5, interfaceC6991f3, j11, c23955nM30313c.f80199b, 0.0f, ((C4292f) ((InterfaceC25623t0) objMo31795A).getValue()).f14580a, c2965m4, C1853i.m3073c(-97109725, true, new C23989S(c1852h), c25613qMo31819i), c25613q, (i12 & 14) | 12582912 | (i12 & 112) | ((i12 << 6) & 3670016), 16);
            c23955n3 = c23955nM30313c;
            interfaceC6991f2 = interfaceC6991f3;
            c2965m3 = c2965m4;
            c23969p2 = c23969p3;
            interfaceC4280i3 = interfaceC4280i5;
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
            interfaceC4280i3 = interfaceC4280i2;
            interfaceC6991f2 = interfaceC6991f1;
            c23955n3 = c23955n2;
            c23969p2 = c23969pM30312b;
            c2965m3 = c2965m2;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.Q
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    C23996T.m30327a(interfaceC4280i3, interfaceC6991f2, c23955n3, c23969p2, c2965m3, c1852h2, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
