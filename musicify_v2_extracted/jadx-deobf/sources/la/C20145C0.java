package la;

import com.apple.android.music.R;
import com.apple.android.music.common.coil.EnumC11823a;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20689h;
import mh.C20704w;
import mh.C20705x;
import mh.C20707z;
import p089E1.C0953M;
import p116F7.C1329l;
import p116F7.C1331n;
import p116F7.C1332o;
import p116F7.C1333p;
import p149Gj.C1708A;
import p149Gj.C1715f;
import p151H0.C1853i;
import p170I.C2084W;
import p195J3.C2533x;
import p212K.C2942A0;
import p212K.C2962K0;
import p212K.C3058w;
import p228Kf.C3300f;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.C4303q;
import p298O4.C4388u;
import p363R6.C5033b;
import p368Rb.C5054I;
import p368Rb.C5055a;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5570Z;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5647z;
import p378S0.C5674x;
import p389Sb.C5858F0;
import p389Sb.C6036e0;
import p438V0.C6966L;
import p438V0.C6981a0;
import p438V0.C7010r;
import p438V0.C7017y;
import p539a0.C8365h;
import p568bc.C9927l;
import p709j7.EnumC19326a;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p888u1.C23398c;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: la.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20145C0 {

    /* JADX INFO: renamed from: la.C0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f65118a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f65119b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f65120c;

        public a(int i10, long j10, String str) {
            this.f65118a = i10;
            this.f65119b = str;
            this.f65120c = j10;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C2942A0.m4779a(C23398c.m29691a(this.f65118a, interfaceC25604n2, 0), this.f65119b, null, null, InterfaceC20527k.a.f66631b, 0.0f, new C7010r(this.f65120c, 5), interfaceC25604n2, 24584, 44);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0128  */
    /* JADX WARN: Code duplicated, block: B:104:0x013b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0142  */
    /* JADX WARN: Code duplicated, block: B:109:0x0150  */
    /* JADX WARN: Code duplicated, block: B:110:0x0171  */
    /* JADX WARN: Code duplicated, block: B:113:0x0176  */
    /* JADX WARN: Code duplicated, block: B:117:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x0109  */
    /* JADX WARN: Code duplicated, block: B:90:0x010c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0115 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x011c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0123 A[ADDED_TO_REGION] */
    /* JADX INFO: renamed from: a */
    public static final void m26676a(final C20704w c20704w, final InterfaceC21222a<Unit> interfaceC21222a, final int i10, final String str, final float f10, final long j10, final long j11, boolean z10, boolean z11, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        int i13;
        boolean z12;
        int i14;
        int i15;
        boolean z13;
        boolean z14;
        boolean z15;
        long jM9469b;
        float f11;
        boolean z16;
        boolean z17;
        InterfaceC4280i interfaceC4280iM4886b;
        InterfaceC4280i interfaceC4280iM2925k;
        InterfaceC4280i interfaceC4280iMo6436d1;
        InterfaceC4280i interfaceC4280i;
        final boolean z18;
        C25613q c25613q;
        final boolean z19;
        C25550S0 c25550s0M31919a0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1872415497);
        if ((i11 & 6) == 0) {
            i13 = (c25613qMo31819i.mo31809O(c20704w) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31815e(i10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c25613qMo31819i.mo31809O(str) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= c25613qMo31819i.mo31814d(f10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            i13 |= c25613qMo31819i.mo31816f(j10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i11) == 0) {
            i13 |= c25613qMo31819i.mo31816f(j11) ? 1048576 : 524288;
        }
        int i16 = i12 & 128;
        if (i16 == 0) {
            if ((12582912 & i11) == 0) {
                z12 = z10;
                i13 |= c25613qMo31819i.mo31813c(z12) ? 8388608 : 4194304;
            }
            i14 = i12 & 256;
            if (i14 != 0) {
                i13 |= 100663296;
            } else if ((i11 & 100663296) == 0) {
                if (c25613qMo31819i.mo31813c(z11)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i13 |= i15;
            }
            if ((i13 & 38347923) == 38347922 || !c25613qMo31819i.mo31820j()) {
                if (i16 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                if (i14 != 0) {
                    z14 = true;
                } else {
                    z14 = z11;
                }
                long jM9469b2 = C7017y.m9469b(C7017y.f23608e, 0.04f);
                int i17 = i13;
                z15 = z14;
                jM9469b = C7017y.m9469b(j11, 0.08f);
                if (z15) {
                    f11 = 1.0f;
                } else {
                    f11 = 0.35f;
                }
                boolean zM7349e = C5054I.m7349e(c25613qMo31819i);
                if (z13 && zM7349e) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                z17 = z13;
                interfaceC4280iM4886b = InterfaceC4280i.a.f14547a;
                if (!z17 || zM7349e) {
                    InterfaceC4280i interfaceC4280iMo6436d2 = C5033b.m7328d(interfaceC4280iM4886b, f11).mo6436d1(new C5674x(C8365h.f29043a, C20148D0.f65136l));
                    if (z16) {
                        interfaceC4280iM2925k = C1715f.m2925k(interfaceC4280iM4886b, c20704w, 0.0f, 6);
                    } else {
                        interfaceC4280iM2925k = interfaceC4280iM4886b;
                    }
                    interfaceC4280iMo6436d1 = interfaceC4280iMo6436d2.mo6436d1(interfaceC4280iM2925k);
                } else {
                    interfaceC4280iMo6436d1 = null;
                }
                InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(interfaceC4280iM4886b, C8365h.f29043a);
                if (z16) {
                    interfaceC4280i = interfaceC4280iMo6436d1;
                    interfaceC4280iM4886b = C20689h.m27240b(interfaceC4280iM4886b, c20704w, new C20705x(C7017y.f23611h, new C20707z(jM9469b, 17, null), C20148D0.f65134j, 0.0f, 16), null, 4);
                } else {
                    interfaceC4280i = interfaceC4280iMo6436d1;
                    if (!z17) {
                        interfaceC4280iM4886b = C3058w.m4886b(interfaceC4280iM4886b, jM9469b, C6981a0.f23513a);
                    }
                }
                z18 = z15;
                c25613q = c25613qMo31819i;
                C6036e0.m8393a(C5033b.m7328d(interfaceC4280iM5179f.mo6436d1(interfaceC4280iM4886b), f11), interfaceC4280i, f10, z18, interfaceC21222a, j11, jM9469b2, C20148D0.f65135k, 1, C20148D0.f65137m, C1853i.m3073c(1995404042, true, new a(i10, j10, str), c25613qMo31819i), c25613q, ((i17 >> 6) & 896) | 819462144 | ((i17 >> 15) & 7168) | ((i17 << 9) & 57344) | ((i17 >> 3) & 458752), 0);
                z19 = z17;
            } else {
                c25613qMo31819i.mo31803I();
                z18 = z11;
                c25613q = c25613qMo31819i;
                z19 = z12;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.w0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i11 | 1);
                        C20704w c20704w2 = c20704w;
                        boolean z20 = z18;
                        int i18 = i12;
                        C20145C0.m26676a(c20704w2, interfaceC21222a, i10, str, f10, j10, j11, z19, z20, (InterfaceC25604n) obj, iM16738m, i18);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i13 |= 12582912;
        z12 = z10;
        i14 = i12 & 256;
        if (i14 != 0) {
            i13 |= 100663296;
        } else if ((i11 & 100663296) == 0) {
            if (c25613qMo31819i.mo31813c(z11)) {
                i15 = 67108864;
            } else {
                i15 = 33554432;
            }
            i13 |= i15;
        }
        if ((i13 & 38347923) == 38347922) {
            if (i16 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            if (i14 != 0) {
                z14 = true;
            } else {
                z14 = z11;
            }
            long jM9469b3 = C7017y.m9469b(C7017y.f23608e, 0.04f);
            int i18 = i13;
            z15 = z14;
            jM9469b = C7017y.m9469b(j11, 0.08f);
            if (z15) {
                f11 = 1.0f;
            } else {
                f11 = 0.35f;
            }
            boolean zM7349e2 = C5054I.m7349e(c25613qMo31819i);
            if (z13) {
                z16 = false;
            } else {
                z16 = false;
            }
            z17 = z13;
            interfaceC4280iM4886b = InterfaceC4280i.a.f14547a;
            if (z17) {
                InterfaceC4280i interfaceC4280iMo6436d3 = C5033b.m7328d(interfaceC4280iM4886b, f11).mo6436d1(new C5674x(C8365h.f29043a, C20148D0.f65136l));
                if (z16) {
                    interfaceC4280iM2925k = C1715f.m2925k(interfaceC4280iM4886b, c20704w, 0.0f, 6);
                } else {
                    interfaceC4280iM2925k = interfaceC4280iM4886b;
                }
                interfaceC4280iMo6436d1 = interfaceC4280iMo6436d3.mo6436d1(interfaceC4280iM2925k);
            } else {
                InterfaceC4280i interfaceC4280iMo6436d4 = C5033b.m7328d(interfaceC4280iM4886b, f11).mo6436d1(new C5674x(C8365h.f29043a, C20148D0.f65136l));
                if (z16) {
                    interfaceC4280iM2925k = C1715f.m2925k(interfaceC4280iM4886b, c20704w, 0.0f, 6);
                } else {
                    interfaceC4280iM2925k = interfaceC4280iM4886b;
                }
                interfaceC4280iMo6436d1 = interfaceC4280iMo6436d4.mo6436d1(interfaceC4280iM2925k);
            }
            InterfaceC4280i interfaceC4280iM5179f2 = C3300f.m5179f(interfaceC4280iM4886b, C8365h.f29043a);
            if (z16) {
                interfaceC4280i = interfaceC4280iMo6436d1;
                interfaceC4280iM4886b = C20689h.m27240b(interfaceC4280iM4886b, c20704w, new C20705x(C7017y.f23611h, new C20707z(jM9469b, 17, null), C20148D0.f65134j, 0.0f, 16), null, 4);
            } else {
                interfaceC4280i = interfaceC4280iMo6436d1;
                if (!z17) {
                    interfaceC4280iM4886b = C3058w.m4886b(interfaceC4280iM4886b, jM9469b, C6981a0.f23513a);
                }
            }
            z18 = z15;
            c25613q = c25613qMo31819i;
            C6036e0.m8393a(C5033b.m7328d(interfaceC4280iM5179f2.mo6436d1(interfaceC4280iM4886b), f11), interfaceC4280i, f10, z18, interfaceC21222a, j11, jM9469b3, C20148D0.f65135k, 1, C20148D0.f65137m, C1853i.m3073c(1995404042, true, new a(i10, j10, str), c25613qMo31819i), c25613q, ((i18 >> 6) & 896) | 819462144 | ((i18 >> 15) & 7168) | ((i18 << 9) & 57344) | ((i18 >> 3) & 458752), 0);
            z19 = z17;
        } else {
            if (i16 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            if (i14 != 0) {
                z14 = true;
            } else {
                z14 = z11;
            }
            long jM9469b4 = C7017y.m9469b(C7017y.f23608e, 0.04f);
            int i19 = i13;
            z15 = z14;
            jM9469b = C7017y.m9469b(j11, 0.08f);
            if (z15) {
                f11 = 1.0f;
            } else {
                f11 = 0.35f;
            }
            boolean zM7349e3 = C5054I.m7349e(c25613qMo31819i);
            if (z13) {
                z16 = false;
            } else {
                z16 = false;
            }
            z17 = z13;
            interfaceC4280iM4886b = InterfaceC4280i.a.f14547a;
            if (z17) {
                InterfaceC4280i interfaceC4280iMo6436d5 = C5033b.m7328d(interfaceC4280iM4886b, f11).mo6436d1(new C5674x(C8365h.f29043a, C20148D0.f65136l));
                if (z16) {
                    interfaceC4280iM2925k = C1715f.m2925k(interfaceC4280iM4886b, c20704w, 0.0f, 6);
                } else {
                    interfaceC4280iM2925k = interfaceC4280iM4886b;
                }
                interfaceC4280iMo6436d1 = interfaceC4280iMo6436d5.mo6436d1(interfaceC4280iM2925k);
            } else {
                InterfaceC4280i interfaceC4280iMo6436d6 = C5033b.m7328d(interfaceC4280iM4886b, f11).mo6436d1(new C5674x(C8365h.f29043a, C20148D0.f65136l));
                if (z16) {
                    interfaceC4280iM2925k = C1715f.m2925k(interfaceC4280iM4886b, c20704w, 0.0f, 6);
                } else {
                    interfaceC4280iM2925k = interfaceC4280iM4886b;
                }
                interfaceC4280iMo6436d1 = interfaceC4280iMo6436d6.mo6436d1(interfaceC4280iM2925k);
            }
            InterfaceC4280i interfaceC4280iM5179f3 = C3300f.m5179f(interfaceC4280iM4886b, C8365h.f29043a);
            if (z16) {
                interfaceC4280i = interfaceC4280iMo6436d1;
                interfaceC4280iM4886b = C20689h.m27240b(interfaceC4280iM4886b, c20704w, new C20705x(C7017y.f23611h, new C20707z(jM9469b, 17, null), C20148D0.f65134j, 0.0f, 16), null, 4);
            } else {
                interfaceC4280i = interfaceC4280iMo6436d1;
                if (!z17) {
                    interfaceC4280iM4886b = C3058w.m4886b(interfaceC4280iM4886b, jM9469b, C6981a0.f23513a);
                }
            }
            z18 = z15;
            c25613q = c25613qMo31819i;
            C6036e0.m8393a(C5033b.m7328d(interfaceC4280iM5179f3.mo6436d1(interfaceC4280iM4886b), f11), interfaceC4280i, f10, z18, interfaceC21222a, j11, jM9469b4, C20148D0.f65135k, 1, C20148D0.f65137m, C1853i.m3073c(1995404042, true, new a(i10, j10, str), c25613qMo31819i), c25613q, ((i19 >> 6) & 896) | 819462144 | ((i19 >> 15) & 7168) | ((i19 << 9) & 57344) | ((i19 >> 3) & 458752), 0);
            z19 = z17;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.w0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    C20704w c20704w2 = c20704w;
                    boolean z20 = z18;
                    int i110 = i12;
                    C20145C0.m26676a(c20704w2, interfaceC21222a, i10, str, f10, j10, j11, z19, z20, (InterfaceC25604n) obj, iM16738m, i110);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m26677b(C20292v0 headerInfo, final InterfaceC4280i.a aVar, float f10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        String str;
        final C20292v0 c20292v0;
        final float f11;
        C19981l.m26525g(headerInfo, "headerInfo");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-975658960);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(headerInfo) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i12 = i11 | 48;
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31814d(f10) ? 256 : 128;
        }
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c20292v0 = headerInfo;
            f11 = f10;
        } else {
            aVar = InterfaceC4280i.a.f14547a;
            String str2 = headerInfo.f65831b;
            boolean z10 = ((str2 == null || C1708A.m2860Q(str2)) && ((str = headerInfo.f65833d) == null || C1708A.m2860Q(str))) ? false : true;
            c25613qMo31819i.mo31810P(1588971654);
            long jM7350a = z10 ? C5055a.m7350a(0L, c25613qMo31819i, 1) : C7017y.f23611h;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8211v = C5589f1.m8211v(C5589f1.m8194e(aVar, 1.0f), null, 3);
            c25613qMo31819i.mo31810P(1588978803);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C5570Z(5);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM8211v, (InterfaceC21233l) objMo31795A);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM9336a, c25613qMo31819i);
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
            c20292v0 = headerInfo;
            f11 = f10;
            C20274p0.m26758a(c20292v0, jM7350a, C5589f1.m8194e(C3058w.m4886b(aVar, jM7350a, C6981a0.f23513a), 1.0f), false, f11, null, c25613qMo31819i, (i12 & 14) | ((i12 << 6) & 57344), 40);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.x0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC4280i.a aVar3 = aVar;
                    float f12 = f11;
                    C20145C0.m26677b(c20292v0, aVar3, f12, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m26678c(InterfaceC4280i.a aVar, final C20704w c20704w, final boolean z10, final long j10, final InterfaceC21222a interfaceC21222a, final InterfaceC21222a interfaceC21222a2, final InterfaceC21222a interfaceC21222a3, final boolean z11, final boolean z12, InterfaceC25604n interfaceC25604n, final int i10) {
        final InterfaceC4280i.a aVar2;
        int i11;
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-393121021);
        int i13 = i10 | 6;
        if ((i10 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31809O(c20704w) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31813c(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i13 |= c25613qMo31819i.mo31816f(j10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i13 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i13 |= c25613qMo31819i.mo31797C(interfaceC21222a2) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i13 |= c25613qMo31819i.mo31797C(interfaceC21222a3) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i13 |= c25613qMo31819i.mo31813c(z11) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i13 |= c25613qMo31819i.mo31813c(z12) ? 67108864 : 33554432;
        }
        if ((38347923 & i13) == 38347922 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            long jM9469b = C7017y.m9469b(C7017y.f23608e, 0.02f);
            long jM9469b2 = C7017y.m9469b(j10, 0.02f);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar3, 1.0f);
            int i14 = i13;
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18976e, InterfaceC4274c.a.f14530k, c25613qMo31819i, 54);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar4);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.ax_artist_information_button);
            aVar2 = aVar3;
            float f10 = C20148D0.f65125a;
            int i15 = (i14 >> 3) & 14;
            int i16 = (i14 << 6) & 458752;
            m26676a(c20704w, interfaceC21222a, R.drawable.artist_headerbutton_info, strM6520s, f10, j10, jM9469b, false, z11, c25613qMo31819i, i15 | 24960 | ((i14 >> 9) & 112) | i16 | ((i14 << 3) & 234881024), 128);
            float f11 = C20148D0.f65127c;
            C0953M.m1662c(C5589f1.m8208s(aVar2, f11), c25613qMo31819i);
            m26676a(c20704w, interfaceC21222a2, R.drawable.artist_headerbutton_play, C4303q.m6520s(c25613qMo31819i, R.string.play_button), C20148D0.f65126b, j10, jM9469b2, true, false, c25613qMo31819i, 12607872 | i15 | ((i14 >> 12) & 112) | i16, 256);
            C0953M.m1662c(C5589f1.m8208s(aVar2, f11), c25613qMo31819i);
            int i17 = z10 ? R.drawable.ic_navbar_favorite_selected : R.drawable.ic_navbar_favorite;
            if (z10) {
                i11 = 360890436;
                i12 = R.string.undo_favorite_button;
            } else {
                i11 = 360972617;
                i12 = R.string.favorite_button;
            }
            m26676a(c20704w, interfaceC21222a3, i17, C2084W.m3471c(c25613qMo31819i, i11, i12, c25613qMo31819i, false), f10, j10, jM9469b, false, z12, c25613qMo31819i, i15 | 24576 | ((i14 >> 15) & 112) | i16 | (i14 & 234881024), 128);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.B0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C20704w c20704w2 = c20704w;
                    boolean z13 = z11;
                    boolean z14 = z12;
                    C20145C0.m26678c(aVar2, c20704w2, z10, j10, interfaceC21222a, interfaceC21222a2, interfaceC21222a3, z13, z14, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m26679d(final C20292v0 c20292v0, C20704w c20704w, InterfaceC4280i.a aVar, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC21000g.a.C26255a c26255a;
        C25613q c25613q;
        C20956E.a aVar2;
        boolean z10;
        final InterfaceC4280i.a aVar3;
        C25613q c25613q2;
        final C20704w c20704w2 = c20704w;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1560292976);
        int i11 = (c25613qMo31819i.mo31809O(c20292v0) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(c20704w2) ? 32 : 16) | C13449BR.showDescription;
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar3 = aVar;
            c25613q2 = c25613qMo31819i;
        } else {
            InterfaceC4280i.a aVar4 = InterfaceC4280i.a.f14547a;
            long jM7351b = C5055a.m7351b(c25613qMo31819i);
            String str = c20292v0.f65834e;
            boolean z11 = str == null || C1708A.m2860Q(str);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar4, 1.0f);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar5 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar5);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a2 = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a2);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            C0953M.m1662c(C5589f1.m8195f(aVar4, C20167J1.f65226a), c25613qMo31819i);
            c25613qMo31819i.mo31810P(-683968654);
            String str2 = c20292v0.f65843n;
            if (str2 != null) {
                c25613q = c25613qMo31819i;
                aVar2 = aVar5;
                c26255a = c26255a2;
                C20286t0.m26772c(null, str2, c20704w, c20292v0.f65844o, c25613q, (i11 << 3) & 896);
                C0953M.m1662c(C5589f1.m8195f(aVar4, !z11 ? C20148D0.f65130f : C20148D0.f65131g), c25613q);
            } else {
                c26255a = c26255a2;
                c25613q = c25613qMo31819i;
                aVar2 = aVar5;
            }
            c25613q.m31917Y(false);
            if (z11) {
                z10 = false;
                String str3 = c20292v0.f65836g;
                if (str3 == null || C1708A.m2860Q(str3)) {
                    c25613q.mo31810P(273455889);
                    c25613q.m31917Y(false);
                } else {
                    c25613q.mo31810P(273190653);
                    InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(aVar4, ((C9927l) c25613q.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2);
                    InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                    int iHashCode2 = Long.hashCode(c25613q.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613q.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8150h, c25613q);
                    c25613q.mo31801G();
                    if (c25613q.f88052S) {
                        c25613q.mo31802H(aVar2);
                    } else {
                        c25613q.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613q);
                    C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613q);
                    C2533x.m4044f(iHashCode2, c25613q, bVar, c25613q, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613q);
                    C20286t0.m26771b(0, null, str3, c25613q);
                    c25613q.m31917Y(true);
                    c25613q.m31917Y(false);
                }
            } else {
                c25613q.mo31810P(272408833);
                z10 = false;
                C5858F0.m8328a(C5589f1.m8197h(C5589f1.m8208s(aVar4, C20148D0.f65128d), 0.0f, C20148D0.f65129e, 1), 3.0f, c20292v0.f65834e, EnumC19326a.BOUNDED_BOX.m25649a(), EnumC11823a.PNG.m16011a(), InterfaceC20527k.a.f66631b, null, null, 0, null, null, null, null, c25613q, 221238, 0, 8128);
                c25613q.m31917Y(false);
            }
            C0953M.m1662c(C5589f1.m8195f(aVar4, C20167J1.f65227b), c25613q);
            c25613q.mo31810P(-683906825);
            int i12 = i11 & 14;
            boolean z12 = i12 == 4 ? true : z10;
            Object objMo31795A = c25613q.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z12 || objMo31795A == c26305a) {
                objMo31795A = new C2962K0(c20292v0, 7);
                c25613q.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            c25613q.m31917Y(z10);
            c25613q.mo31810P(-683904713);
            boolean z13 = i12 == 4 ? true : z10;
            Object objMo31795A2 = c25613q.mo31795A();
            if (z13 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C4388u(c20292v0, 9);
                c25613q.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A2;
            c25613q.m31917Y(z10);
            c25613q.mo31810P(-683902469);
            boolean z14 = i12 == 4 ? true : z10;
            Object objMo31795A3 = c25613q.mo31795A();
            if (z14 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C1329l(c20292v0, 12);
                c25613q.mo31830t(objMo31795A3);
            }
            c25613q.m31917Y(z10);
            aVar3 = aVar4;
            C25613q c25613q3 = c25613q;
            c20704w2 = c20704w;
            m26678c(null, c20704w2, c20292v0.f65840k, jM7351b, interfaceC21222a, interfaceC21222a2, (InterfaceC21222a) objMo31795A3, c20292v0.f65841l, c20292v0.f65842m, c25613q3, i11 & 112);
            c25613q2 = c25613q3;
            c25613q2.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q2.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c20704w2, aVar3, i10) { // from class: la.y0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C20704w f65908b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC4280i.a f65909c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C20145C0.m26679d(this.f65907a, this.f65908b, this.f65909c, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m26680e(final MediaEntity mediaEntity, final String str, final String str2, final float f10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(617060247);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(mediaEntity) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            String id2 = mediaEntity != null ? mediaEntity.getId() : null;
            Attributes attributes = mediaEntity != null ? mediaEntity.getAttributes() : null;
            c25613qMo31819i.mo31810P(2084757416);
            boolean zMo31809O = ((i11 & 112) == 32) | c25613qMo31819i.mo31809O(id2) | c25613qMo31819i.mo31809O(attributes) | ((i11 & 896) == 256);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C20292v0(mediaEntity != null ? mediaEntity.getId() : null, str, null, str2, null, mediaEntity != null ? mediaEntity.getTitle() : null, null, null, null, false, false, false, null, null, 32660);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            m26677b((C20292v0) objMo31795A, null, f10, c25613qMo31819i, (i11 >> 3) & 896);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.A0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    String str3 = str2;
                    float f11 = f10;
                    C20145C0.m26680e(mediaEntity, str, str3, f11, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m26681f(final C20292v0 c20292v0, C20704w c20704w, final float f10, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC21000g.a.e eVar;
        C25613q c25613q;
        InterfaceC4280i.a aVar;
        boolean z10;
        C25613q c25613q2;
        final C20704w c20704w2 = c20704w;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1712987804);
        int i11 = (c25613qMo31819i.mo31809O(c20292v0) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(c20704w2) ? 32 : 16) | (c25613qMo31819i.mo31814d(f10) ? 256 : 128);
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q2 = c25613qMo31819i;
        } else {
            String str = c20292v0.f65834e;
            boolean z11 = str == null || C1708A.m2860Q(str);
            long jM7351b = C5055a.m7351b(c25613qMo31819i);
            C4292f c4292f = new C4292f(C20148D0.f65133i + f10 + C20148D0.f65126b);
            C4292f c4292f2 = new C4292f(C20148D0.f65138n);
            if (c4292f.compareTo(c4292f2) < 0) {
                c4292f = c4292f2;
            }
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(C5589f1.m8194e(aVar2, 1.0f), c4292f.f14580a);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18975d, InterfaceC4274c.a.f14533n, c25613qMo31819i, 54);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8195f, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar2 = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar2, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(2040259198);
            String str2 = c20292v0.f65843n;
            if (str2 != null) {
                c25613q = c25613qMo31819i;
                aVar = aVar2;
                eVar = eVar2;
                C20286t0.m26772c(null, str2, c20704w, c20292v0.f65844o, c25613q, (i11 << 3) & 896);
                C0953M.m1662c(C5589f1.m8195f(aVar, !z11 ? C20148D0.f65130f : C20148D0.f65131g), c25613q);
            } else {
                eVar = eVar2;
                c25613q = c25613qMo31819i;
                aVar = aVar2;
            }
            c25613q.m31917Y(false);
            if (z11) {
                String str3 = c20292v0.f65836g;
                if (str3 == null || C1708A.m2860Q(str3)) {
                    z10 = true;
                    c25613q.mo31810P(-1174691118);
                    c25613q.m31917Y(false);
                } else {
                    c25613q.mo31810P(-1174956354);
                    InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(aVar, ((C9927l) c25613q.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2);
                    InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                    int iHashCode2 = Long.hashCode(c25613q.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613q.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8150h, c25613q);
                    c25613q.mo31801G();
                    if (c25613q.f88052S) {
                        c25613q.mo31802H(aVar3);
                    } else {
                        c25613q.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613q);
                    C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613q);
                    C2533x.m4044f(iHashCode2, c25613q, bVar, c25613q, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613q);
                    C20286t0.m26771b(0, null, str3, c25613q);
                    z10 = true;
                    c25613q.m31917Y(true);
                    c25613q.m31917Y(false);
                }
            } else {
                c25613q.mo31810P(-1175738174);
                InterfaceC4280i interfaceC4280iM8197h = C5589f1.m8197h(C5589f1.m8208s(aVar, C20148D0.f65128d), 0.0f, C20148D0.f65129e, 1);
                InterfaceC20527k.a.e eVar3 = InterfaceC20527k.a.f66631b;
                C5858F0.m8328a(interfaceC4280iM8197h, 3.0f, c20292v0.f65834e, EnumC19326a.BOUNDED_BOX.m25649a(), EnumC11823a.PNG.m16011a(), eVar3, null, null, 0, null, null, null, null, c25613q, 221238, 0, 8128);
                c25613q.m31917Y(false);
                z10 = true;
            }
            C0953M.m1662c(C5589f1.m8195f(aVar, C20148D0.f65132h), c25613q);
            c25613q.mo31810P(2040325366);
            int i12 = i11 & 14;
            boolean z12 = i12 == 4 ? z10 : false;
            Object objMo31795A = c25613q.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z12 || objMo31795A == c26305a) {
                objMo31795A = new C1331n(c20292v0, 9);
                c25613q.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            c25613q.m31917Y(false);
            c25613q.mo31810P(2040327478);
            boolean z13 = i12 == 4 ? z10 : false;
            Object objMo31795A2 = c25613q.mo31795A();
            if (z13 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C1332o(c20292v0, 5);
                c25613q.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A2;
            c25613q.m31917Y(false);
            c25613q.mo31810P(2040329722);
            boolean z14 = i12 == 4 ? z10 : false;
            Object objMo31795A3 = c25613q.mo31795A();
            if (z14 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C1333p(c20292v0, 5);
                c25613q.mo31830t(objMo31795A3);
            }
            c25613q.m31917Y(false);
            c20704w2 = c20704w;
            C25613q c25613q3 = c25613q;
            m26678c(null, c20704w2, c20292v0.f65840k, jM7351b, interfaceC21222a, interfaceC21222a2, (InterfaceC21222a) objMo31795A3, c20292v0.f65841l, c20292v0.f65842m, c25613q3, i11 & 112);
            c25613q2 = c25613q3;
            c25613q2.m31917Y(z10);
        }
        C25550S0 c25550s0M31919a0 = c25613q2.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c20704w2, f10, i10) { // from class: la.z0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C20704w f65924b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ float f65925c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C20145C0.m26681f(this.f65923a, this.f65924b, this.f65925c, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
