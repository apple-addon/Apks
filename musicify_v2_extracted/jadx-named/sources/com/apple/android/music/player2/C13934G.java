package com.apple.android.music.player2;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2044B0;
import p195J3.C2505j;
import p212K.C2980U;
import p212K.C3058w;
import p228Kf.C3300f;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p377S.C5589f1;
import p377S.C5605l;
import p539a0.C8364g;
import p539a0.C8365h;
import p559b1.C9743d;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p888u1.C23401f;
import p920w0.C23882C3;
import p920w0.C23889D3;
import p920w0.C23984R1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player2.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13934G {

    /* JADX INFO: renamed from: com.apple.android.music.player2.G$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f48538a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f48539b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C13935H.a f48540c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f48541d;

        public a(int i10, boolean z10, C13935H.a aVar, String str) {
            this.f48538a = i10;
            this.f48539b = z10;
            this.f48540c = aVar;
            this.f48541d = str;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C9743d c9743dM29694b = C23401f.m29694b(this.f48538a, interfaceC25604n2, 6);
                C13935H.a aVar = this.f48540c;
                C23984R1.m30322c(c9743dM29694b, this.f48541d, C5589f1.m8203n(InterfaceC4280i.a.f14547a, aVar.f48544b), this.f48539b ? aVar.f48545c : aVar.f48546d, interfaceC25604n2, 0, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x0089  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00de  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m17541a(InterfaceC4280i interfaceC4280i, final int i10, final C13935H.a aVar, InterfaceC21222a<Unit> interfaceC21222a, boolean z10, final String contentDescription, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        int i13;
        boolean z11;
        InterfaceC21222a<Unit> interfaceC21222a2;
        final InterfaceC4280i interfaceC4280i2;
        final InterfaceC21222a<Unit> interfaceC21222a3;
        final boolean z12;
        C25550S0 c25550s0M31919a0;
        int i14;
        C19981l.m26525g(contentDescription, "contentDescription");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2034664030);
        int i15 = i12 & 1;
        if (i15 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31815e(i10) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31809O(aVar) ? 256 : 128;
        }
        int i16 = i12 & 8;
        if (i16 != 0) {
            i13 |= 3072;
        } else if ((i11 & 3072) == 0) {
            i13 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i17 = i12 & 16;
        if (i17 == 0) {
            if ((i11 & 24576) == 0) {
                z11 = z10;
                i13 |= c25613qMo31819i.mo31813c(z11) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((196608 & i11) == 0) {
                if (c25613qMo31819i.mo31809O(contentDescription)) {
                    i14 = 131072;
                } else {
                    i14 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i13 |= i14;
            }
            if ((74899 & i13) == 74898 || !c25613qMo31819i.mo31820j()) {
                if (i15 != 0) {
                    interfaceC4280i = InterfaceC4280i.a.f14547a;
                }
                InterfaceC4280i interfaceC4280i3 = interfaceC4280i;
                if (i16 != 0) {
                    interfaceC21222a2 = null;
                } else {
                    interfaceC21222a2 = interfaceC21222a;
                }
                if (i17 != 0) {
                    z11 = true;
                }
                int i18 = (i13 & 14) | 24576;
                int i19 = i13 >> 3;
                int i20 = i18 | (i19 & 112) | (i19 & 896) | (i19 & 7168);
                InterfaceC21222a<Unit> interfaceC21222a4 = interfaceC21222a2;
                boolean z13 = z11;
                m17543c(interfaceC4280i3, aVar, interfaceC21222a4, z13, C1853i.m3073c(-100368026, true, new a(i10, z11, aVar, contentDescription), c25613qMo31819i), c25613qMo31819i, i20);
                interfaceC4280i2 = interfaceC4280i3;
                interfaceC21222a3 = interfaceC21222a4;
                z12 = z13;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC4280i2 = interfaceC4280i;
                interfaceC21222a3 = interfaceC21222a;
                z12 = z11;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.player2.D
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i11 | 1);
                        C13935H.a aVar2 = aVar;
                        String str = contentDescription;
                        C13934G.m17541a(interfaceC4280i2, i10, aVar2, interfaceC21222a3, z12, str, (InterfaceC25604n) obj, iM16738m, i12);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i13 |= 24576;
        z11 = z10;
        if ((196608 & i11) == 0) {
            if (c25613qMo31819i.mo31809O(contentDescription)) {
                i14 = 131072;
            } else {
                i14 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i13 |= i14;
        }
        if ((74899 & i13) == 74898) {
            if (i15 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            InterfaceC4280i interfaceC4280i4 = interfaceC4280i;
            if (i16 != 0) {
                interfaceC21222a2 = null;
            } else {
                interfaceC21222a2 = interfaceC21222a;
            }
            if (i17 != 0) {
                z11 = true;
            }
            int i110 = (i13 & 14) | 24576;
            int i111 = i13 >> 3;
            int i21 = i110 | (i111 & 112) | (i111 & 896) | (i111 & 7168);
            InterfaceC21222a<Unit> interfaceC21222a5 = interfaceC21222a2;
            boolean z14 = z11;
            m17543c(interfaceC4280i4, aVar, interfaceC21222a5, z14, C1853i.m3073c(-100368026, true, new a(i10, z11, aVar, contentDescription), c25613qMo31819i), c25613qMo31819i, i21);
            interfaceC4280i2 = interfaceC4280i4;
            interfaceC21222a3 = interfaceC21222a5;
            z12 = z14;
        } else {
            if (i15 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            InterfaceC4280i interfaceC4280i5 = interfaceC4280i;
            if (i16 != 0) {
                interfaceC21222a2 = null;
            } else {
                interfaceC21222a2 = interfaceC21222a;
            }
            if (i17 != 0) {
                z11 = true;
            }
            int i112 = (i13 & 14) | 24576;
            int i113 = i13 >> 3;
            int i22 = i112 | (i113 & 112) | (i113 & 896) | (i113 & 7168);
            InterfaceC21222a<Unit> interfaceC21222a6 = interfaceC21222a2;
            boolean z15 = z11;
            m17543c(interfaceC4280i5, aVar, interfaceC21222a6, z15, C1853i.m3073c(-100368026, true, new a(i10, z11, aVar, contentDescription), c25613qMo31819i), c25613qMo31819i, i22);
            interfaceC4280i2 = interfaceC4280i5;
            interfaceC21222a3 = interfaceC21222a6;
            z12 = z15;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.player2.D
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    C13935H.a aVar2 = aVar;
                    String str = contentDescription;
                    C13934G.m17541a(interfaceC4280i2, i10, aVar2, interfaceC21222a3, z12, str, (InterfaceC25604n) obj, iM16738m, i12);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m17542b(InterfaceC4280i interfaceC4280i, C13935H.a aVar, InterfaceC21222a onClick, boolean z10, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        boolean z11;
        final InterfaceC4280i interfaceC4280i2;
        final C13935H.a aVar2;
        final InterfaceC21222a interfaceC21222a;
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1669757371);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(aVar) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onClick) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            z11 = z10;
            interfaceC21222a = onClick;
            aVar2 = aVar;
            interfaceC4280i2 = interfaceC4280i;
        } else {
            z11 = z10;
            m17543c(interfaceC4280i, aVar, onClick, z11, C1853i.m3073c(-1843626239, true, new C13916F(c1852h), c25613qMo31819i), c25613qMo31819i, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168));
            interfaceC4280i2 = interfaceC4280i;
            aVar2 = aVar;
            interfaceC21222a = onClick;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final boolean z12 = z11;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.player2.C
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C13935H.a aVar3 = aVar2;
                    C1852h c1852h2 = c1852h;
                    C13934G.m17542b(interfaceC4280i2, aVar3, interfaceC21222a, z12, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m17543c(final InterfaceC4280i interfaceC4280i, final C13935H.a aVar, final InterfaceC21222a interfaceC21222a, final boolean z10, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1120047582);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(aVar) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i12 = i11;
        if ((i12 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C4276e c4276e = InterfaceC4274c.a.f14524e;
            C8364g c8364g = C8365h.f29043a;
            InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(interfaceC4280i, c8364g);
            if (interfaceC21222a != null) {
                C23889D3 c23889d3M30275a = C23882C3.m30275a(0.0f, 2, aVar.f48545c, false);
                c25613qMo31819i.mo31810P(860263455);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = C2505j.m3997c(c25613qMo31819i);
                }
                c25613qMo31819i.m31917Y(false);
                interfaceC4280iM5179f = C2980U.m4800b(interfaceC4280iM5179f, (InterfaceC4709k) objMo31795A, c23889d3M30275a, z10, null, interfaceC21222a, 24);
            }
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(C3058w.m4886b(interfaceC4280iM5179f, z10 ? aVar.f48547e.f23614a : aVar.f48548f.f23614a, c8364g), aVar.f48543a);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8203n, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C2044B0.m3393g((i12 >> 12) & 14, c1852h, c25613qMo31819i, true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.player2.E
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C13935H.a aVar3 = aVar;
                    C1852h c1852h2 = c1852h;
                    C13934G.m17543c(interfaceC4280i, aVar3, interfaceC21222a, z10, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
