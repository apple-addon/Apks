package p389Sb;

import android.content.res.Configuration;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5642x0;
import p397T.C6218a;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p656g8.C18688a;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.a6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6010a6 {
    /* JADX INFO: renamed from: a */
    public static final void m8388a(InterfaceC4280i.a aVar, final long j10, final C18688a c18688a, final String buttonText, final int i10, final InterfaceC21222a onButtonClicked, InterfaceC25604n interfaceC25604n, final int i11) {
        InterfaceC4280i.a aVar2;
        final InterfaceC4280i.a aVar3;
        C19981l.m26525g(buttonText, "buttonText");
        C19981l.m26525g(onButtonClicked, "onButtonClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1047217251);
        int i12 = i11 | 6 | (c25613qMo31819i.mo31816f(j10) ? 32 : 16) | (c25613qMo31819i.mo31797C(c18688a) ? 256 : 128) | (c25613qMo31819i.mo31809O(buttonText) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(onButtonClicked) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i12) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar3 = aVar;
        } else {
            c25613qMo31819i.m31941z0();
            int i13 = i11 & 1;
            InterfaceC4280i.a aVar4 = InterfaceC4280i.a.f14547a;
            if (i13 == 0 || c25613qMo31819i.m31925g0()) {
                aVar2 = aVar4;
            } else {
                c25613qMo31819i.mo31803I();
                aVar2 = aVar;
            }
            c25613qMo31819i.m31918Z();
            float f10 = 2;
            float f11 = ((((Configuration) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).screenWidthDp - (((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b * f10)) - C6018b6.f20311a) / f10;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar2, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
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
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            int i14 = ((i12 >> 9) & 14) | ((i12 >> 12) & 112) | 3072;
            int i15 = i12 << 12;
            C6152u1.m8442a(buttonText, onButtonClicked, C5589f1.m8208s(aVar4, f11), Integer.valueOf(i10), 0L, j10, c18688a, false, c25613qMo31819i, i14 | (458752 & i15) | (i15 & 3670016), 144);
            c25613qMo31819i.m31917Y(true);
            aVar3 = aVar2;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(j10, c18688a, buttonText, i10, onButtonClicked, i11) { // from class: Sb.Z5

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ long f20262b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C18688a f20263c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ String f20264d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f20265e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC21222a f20266f;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(24577);
                    C18688a c18688a2 = this.f20263c;
                    int i16 = this.f20265e;
                    InterfaceC21222a interfaceC21222a = this.f20266f;
                    C6010a6.m8388a(this.f20261a, this.f20262b, c18688a2, this.f20264d, i16, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:35:0x0085  */
    /* JADX WARN: Code duplicated, block: B:38:0x008e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0091  */
    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:68:0x011d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0121  */
    /* JADX WARN: Code duplicated, block: B:73:0x014d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0159  */
    /* JADX WARN: Code duplicated, block: B:77:0x015c  */
    /* JADX WARN: Code duplicated, block: B:81:0x019f  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:90:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m8389b(InterfaceC4280i interfaceC4280i, long j10, C18688a c18688a, final String leftButtonText, final String rightButtonText, final int i10, final int i11, final InterfaceC21222a<Unit> onLeftButtonClicked, final InterfaceC21222a<Unit> onRightButtonClicked, InterfaceC25604n interfaceC25604n, final int i12, final int i13) {
        final InterfaceC4280i interfaceC4280i2;
        int i14;
        long j11;
        C18688a c18688a2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        InterfaceC4280i.a aVar;
        C20956E.a aVar2;
        float f10;
        float f11;
        final long j12;
        final C18688a c18688a3;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(leftButtonText, "leftButtonText");
        C19981l.m26525g(rightButtonText, "rightButtonText");
        C19981l.m26525g(onLeftButtonClicked, "onLeftButtonClicked");
        C19981l.m26525g(onRightButtonClicked, "onRightButtonClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1122581035);
        int i21 = i13 & 1;
        if (i21 != 0) {
            i14 = i12 | 6;
            interfaceC4280i2 = interfaceC4280i;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i14 = i12 | (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 4 : 2);
        }
        if ((i13 & 2) == 0) {
            j11 = j10;
            int i22 = c25613qMo31819i.mo31816f(j11) ? 32 : 16;
            int i23 = i14 | i22;
            if ((i13 & 4) == 0) {
                c18688a2 = c18688a;
                int i24 = c25613qMo31819i.mo31797C(c18688a2) ? 256 : 128;
                int i25 = i23 | i24;
                if (c25613qMo31819i.mo31809O(leftButtonText)) {
                    i15 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i15 = 1024;
                }
                int i26 = i25 | i15;
                if (c25613qMo31819i.mo31809O(rightButtonText)) {
                    i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                int i27 = i26 | i16;
                if (c25613qMo31819i.mo31797C(onLeftButtonClicked)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                int i28 = i27 | i17;
                if (c25613qMo31819i.mo31797C(onRightButtonClicked)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i19 = i28 | i18;
                if ((38347923 & i19) == 38347922 || !c25613qMo31819i.mo31820j()) {
                    c25613qMo31819i.m31941z0();
                    i20 = i12 & 1;
                    aVar = InterfaceC4280i.a.f14547a;
                    if (i20 != 0 || c25613qMo31819i.m31925g0()) {
                        if (i21 != 0) {
                            interfaceC4280i2 = aVar;
                        }
                        if ((i13 & 2) != 0) {
                            j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36214x;
                            i19 &= -113;
                        }
                        if ((i13 & 4) != 0) {
                            i19 &= -897;
                            c18688a2 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36267u;
                        }
                    } else {
                        c25613qMo31819i.mo31803I();
                        if ((i13 & 2) != 0) {
                            i19 &= -113;
                        }
                        if ((i13 & 4) != 0) {
                            i19 &= -897;
                        }
                    }
                    InterfaceC4280i interfaceC4280i3 = interfaceC4280i2;
                    int i29 = i19;
                    C18688a c18688a4 = c18688a2;
                    long j13 = j11;
                    c25613qMo31819i.m31918Z();
                    C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, c25613qMo31819i, 0);
                    int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i3, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar2 = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                    C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                    if (1.0f <= 0.0d) {
                        C6218a.m8500a("invalid weight; must be greater than zero");
                    }
                    if (1.0f > Float.MAX_VALUE) {
                        f10 = Float.MAX_VALUE;
                    } else {
                        f10 = 1.0f;
                    }
                    int i30 = i29 << 12;
                    int i31 = i30 & 458752;
                    int i32 = i30 & 3670016;
                    C6152u1.m8442a(leftButtonText, onLeftButtonClicked, new C5642x0(f10, true), Integer.valueOf(i10), 0L, j13, c18688a4, false, c25613qMo31819i, ((i29 >> 9) & 14) | ((i29 >> 18) & 112) | 3072 | i31 | i32, 144);
                    C0953M.m1662c(C5589f1.m8208s(aVar, C6018b6.f20311a), c25613qMo31819i);
                    if (1.0f <= 0.0d) {
                        C6218a.m8500a("invalid weight; must be greater than zero");
                    }
                    if (1.0f > Float.MAX_VALUE) {
                        f11 = Float.MAX_VALUE;
                    } else {
                        f11 = 1.0f;
                    }
                    C6152u1.m8442a(rightButtonText, onRightButtonClicked, new C5642x0(f11, true), Integer.valueOf(i11), 0L, j13, c18688a4, false, c25613qMo31819i, ((i29 >> 12) & 14) | ((i29 >> 21) & 112) | 3072 | i31 | i32, 144);
                    c25613qMo31819i.m31917Y(true);
                    j12 = j13;
                    c18688a3 = c18688a4;
                    interfaceC4280i2 = interfaceC4280i3;
                } else {
                    c25613qMo31819i.mo31803I();
                    j12 = j11;
                    c18688a3 = c18688a2;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p(j12, c18688a3, leftButtonText, rightButtonText, i10, i11, onLeftButtonClicked, onRightButtonClicked, i12, i13) { // from class: Sb.Y5

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ long f20234b;

                        /* JADX INFO: renamed from: c */
                        public final /* synthetic */ C18688a f20235c;

                        /* JADX INFO: renamed from: d */
                        public final /* synthetic */ String f20236d;

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ String f20237e;

                        /* JADX INFO: renamed from: f */
                        public final /* synthetic */ int f20238f;

                        /* JADX INFO: renamed from: g */
                        public final /* synthetic */ int f20239g;

                        /* JADX INFO: renamed from: h */
                        public final /* synthetic */ InterfaceC21222a f20240h;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ InterfaceC21222a f20241j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ int f20242k;

                        {
                            this.f20242k = i13;
                        }

                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(1769473);
                            InterfaceC21222a interfaceC21222a = this.f20241j;
                            int i33 = this.f20242k;
                            C6010a6.m8389b(this.f20233a, this.f20234b, this.f20235c, this.f20236d, this.f20237e, this.f20238f, this.f20239g, this.f20240h, interfaceC21222a, (InterfaceC25604n) obj, iM16738m, i33);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            c18688a2 = c18688a;
            int i210 = i23 | i24;
            if (c25613qMo31819i.mo31809O(leftButtonText)) {
                i15 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i15 = 1024;
            }
            int i211 = i210 | i15;
            if (c25613qMo31819i.mo31809O(rightButtonText)) {
                i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            int i212 = i211 | i16;
            if (c25613qMo31819i.mo31797C(onLeftButtonClicked)) {
                i17 = 8388608;
            } else {
                i17 = 4194304;
            }
            int i213 = i212 | i17;
            if (c25613qMo31819i.mo31797C(onRightButtonClicked)) {
                i18 = 67108864;
            } else {
                i18 = 33554432;
            }
            i19 = i213 | i18;
            if ((38347923 & i19) == 38347922) {
                c25613qMo31819i.m31941z0();
                i20 = i12 & 1;
                aVar = InterfaceC4280i.a.f14547a;
                if (i20 != 0) {
                    if (i21 != 0) {
                        interfaceC4280i2 = aVar;
                    }
                    if ((i13 & 2) != 0) {
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36214x;
                        i19 &= -113;
                    }
                    if ((i13 & 4) != 0) {
                        i19 &= -897;
                        c18688a2 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36267u;
                    }
                } else {
                    if (i21 != 0) {
                        interfaceC4280i2 = aVar;
                    }
                    if ((i13 & 2) != 0) {
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36214x;
                        i19 &= -113;
                    }
                    if ((i13 & 4) != 0) {
                        i19 &= -897;
                        c18688a2 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36267u;
                    }
                }
                InterfaceC4280i interfaceC4280i4 = interfaceC4280i2;
                int i214 = i19;
                C18688a c18688a5 = c18688a2;
                long j14 = j11;
                c25613qMo31819i.m31918Z();
                C5574a1 c5574a1M8172a2 = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, c25613qMo31819i, 0);
                int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280i4, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5574a1M8172a2, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T2, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f10 = Float.MAX_VALUE;
                } else {
                    f10 = 1.0f;
                }
                int i33 = i214 << 12;
                int i34 = i33 & 458752;
                int i35 = i33 & 3670016;
                C6152u1.m8442a(leftButtonText, onLeftButtonClicked, new C5642x0(f10, true), Integer.valueOf(i10), 0L, j14, c18688a5, false, c25613qMo31819i, ((i214 >> 9) & 14) | ((i214 >> 18) & 112) | 3072 | i34 | i35, 144);
                C0953M.m1662c(C5589f1.m8208s(aVar, C6018b6.f20311a), c25613qMo31819i);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f11 = Float.MAX_VALUE;
                } else {
                    f11 = 1.0f;
                }
                C6152u1.m8442a(rightButtonText, onRightButtonClicked, new C5642x0(f11, true), Integer.valueOf(i11), 0L, j14, c18688a5, false, c25613qMo31819i, ((i214 >> 12) & 14) | ((i214 >> 21) & 112) | 3072 | i34 | i35, 144);
                c25613qMo31819i.m31917Y(true);
                j12 = j14;
                c18688a3 = c18688a5;
                interfaceC4280i2 = interfaceC4280i4;
            } else {
                c25613qMo31819i.m31941z0();
                i20 = i12 & 1;
                aVar = InterfaceC4280i.a.f14547a;
                if (i20 != 0) {
                    if (i21 != 0) {
                        interfaceC4280i2 = aVar;
                    }
                    if ((i13 & 2) != 0) {
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36214x;
                        i19 &= -113;
                    }
                    if ((i13 & 4) != 0) {
                        i19 &= -897;
                        c18688a2 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36267u;
                    }
                } else {
                    if (i21 != 0) {
                        interfaceC4280i2 = aVar;
                    }
                    if ((i13 & 2) != 0) {
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36214x;
                        i19 &= -113;
                    }
                    if ((i13 & 4) != 0) {
                        i19 &= -897;
                        c18688a2 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36267u;
                    }
                }
                InterfaceC4280i interfaceC4280i5 = interfaceC4280i2;
                int i215 = i19;
                C18688a c18688a6 = c18688a2;
                long j15 = j11;
                c25613qMo31819i.m31918Z();
                C5574a1 c5574a1M8172a3 = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, c25613qMo31819i, 0);
                int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280i5, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5574a1M8172a3, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T3, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode3), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c3, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f10 = Float.MAX_VALUE;
                } else {
                    f10 = 1.0f;
                }
                int i36 = i215 << 12;
                int i37 = i36 & 458752;
                int i38 = i36 & 3670016;
                C6152u1.m8442a(leftButtonText, onLeftButtonClicked, new C5642x0(f10, true), Integer.valueOf(i10), 0L, j15, c18688a6, false, c25613qMo31819i, ((i215 >> 9) & 14) | ((i215 >> 18) & 112) | 3072 | i37 | i38, 144);
                C0953M.m1662c(C5589f1.m8208s(aVar, C6018b6.f20311a), c25613qMo31819i);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f11 = Float.MAX_VALUE;
                } else {
                    f11 = 1.0f;
                }
                C6152u1.m8442a(rightButtonText, onRightButtonClicked, new C5642x0(f11, true), Integer.valueOf(i11), 0L, j15, c18688a6, false, c25613qMo31819i, ((i215 >> 12) & 14) | ((i215 >> 21) & 112) | 3072 | i37 | i38, 144);
                c25613qMo31819i.m31917Y(true);
                j12 = j15;
                c18688a3 = c18688a6;
                interfaceC4280i2 = interfaceC4280i5;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p(j12, c18688a3, leftButtonText, rightButtonText, i10, i11, onLeftButtonClicked, onRightButtonClicked, i12, i13) { // from class: Sb.Y5

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ long f20234b;

                    /* JADX INFO: renamed from: c */
                    public final /* synthetic */ C18688a f20235c;

                    /* JADX INFO: renamed from: d */
                    public final /* synthetic */ String f20236d;

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ String f20237e;

                    /* JADX INFO: renamed from: f */
                    public final /* synthetic */ int f20238f;

                    /* JADX INFO: renamed from: g */
                    public final /* synthetic */ int f20239g;

                    /* JADX INFO: renamed from: h */
                    public final /* synthetic */ InterfaceC21222a f20240h;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ InterfaceC21222a f20241j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ int f20242k;

                    {
                        this.f20242k = i13;
                    }

                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(1769473);
                        InterfaceC21222a interfaceC21222a = this.f20241j;
                        int i39 = this.f20242k;
                        C6010a6.m8389b(this.f20233a, this.f20234b, this.f20235c, this.f20236d, this.f20237e, this.f20238f, this.f20239g, this.f20240h, interfaceC21222a, (InterfaceC25604n) obj, iM16738m, i39);
                        return Unit.f64582a;
                    }
                };
            }
        }
        j11 = j10;
        int i216 = i14 | i22;
        if ((i13 & 4) == 0) {
            c18688a2 = c18688a;
            if (c25613qMo31819i.mo31797C(c18688a2)) {
            }
            int i217 = i216 | i24;
            if (c25613qMo31819i.mo31809O(leftButtonText)) {
                i15 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i15 = 1024;
            }
            int i218 = i217 | i15;
            if (c25613qMo31819i.mo31809O(rightButtonText)) {
                i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            int i219 = i218 | i16;
            if (c25613qMo31819i.mo31797C(onLeftButtonClicked)) {
                i17 = 8388608;
            } else {
                i17 = 4194304;
            }
            int i2110 = i219 | i17;
            if (c25613qMo31819i.mo31797C(onRightButtonClicked)) {
                i18 = 67108864;
            } else {
                i18 = 33554432;
            }
            i19 = i2110 | i18;
            if ((38347923 & i19) == 38347922) {
                c25613qMo31819i.m31941z0();
                i20 = i12 & 1;
                aVar = InterfaceC4280i.a.f14547a;
                if (i20 != 0) {
                    if (i21 != 0) {
                        interfaceC4280i2 = aVar;
                    }
                    if ((i13 & 2) != 0) {
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36214x;
                        i19 &= -113;
                    }
                    if ((i13 & 4) != 0) {
                        i19 &= -897;
                        c18688a2 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36267u;
                    }
                } else {
                    if (i21 != 0) {
                        interfaceC4280i2 = aVar;
                    }
                    if ((i13 & 2) != 0) {
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36214x;
                        i19 &= -113;
                    }
                    if ((i13 & 4) != 0) {
                        i19 &= -897;
                        c18688a2 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36267u;
                    }
                }
                InterfaceC4280i interfaceC4280i6 = interfaceC4280i2;
                int i2111 = i19;
                C18688a c18688a7 = c18688a2;
                long j16 = j11;
                c25613qMo31819i.m31918Z();
                C5574a1 c5574a1M8172a4 = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, c25613qMo31819i, 0);
                int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280i6, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5574a1M8172a4, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T4, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode4), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c4, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f10 = Float.MAX_VALUE;
                } else {
                    f10 = 1.0f;
                }
                int i39 = i2111 << 12;
                int i310 = i39 & 458752;
                int i311 = i39 & 3670016;
                C6152u1.m8442a(leftButtonText, onLeftButtonClicked, new C5642x0(f10, true), Integer.valueOf(i10), 0L, j16, c18688a7, false, c25613qMo31819i, ((i2111 >> 9) & 14) | ((i2111 >> 18) & 112) | 3072 | i310 | i311, 144);
                C0953M.m1662c(C5589f1.m8208s(aVar, C6018b6.f20311a), c25613qMo31819i);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f11 = Float.MAX_VALUE;
                } else {
                    f11 = 1.0f;
                }
                C6152u1.m8442a(rightButtonText, onRightButtonClicked, new C5642x0(f11, true), Integer.valueOf(i11), 0L, j16, c18688a7, false, c25613qMo31819i, ((i2111 >> 12) & 14) | ((i2111 >> 21) & 112) | 3072 | i310 | i311, 144);
                c25613qMo31819i.m31917Y(true);
                j12 = j16;
                c18688a3 = c18688a7;
                interfaceC4280i2 = interfaceC4280i6;
            } else {
                c25613qMo31819i.m31941z0();
                i20 = i12 & 1;
                aVar = InterfaceC4280i.a.f14547a;
                if (i20 != 0) {
                    if (i21 != 0) {
                        interfaceC4280i2 = aVar;
                    }
                    if ((i13 & 2) != 0) {
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36214x;
                        i19 &= -113;
                    }
                    if ((i13 & 4) != 0) {
                        i19 &= -897;
                        c18688a2 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36267u;
                    }
                } else {
                    if (i21 != 0) {
                        interfaceC4280i2 = aVar;
                    }
                    if ((i13 & 2) != 0) {
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36214x;
                        i19 &= -113;
                    }
                    if ((i13 & 4) != 0) {
                        i19 &= -897;
                        c18688a2 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36267u;
                    }
                }
                InterfaceC4280i interfaceC4280i7 = interfaceC4280i2;
                int i2112 = i19;
                C18688a c18688a8 = c18688a2;
                long j17 = j11;
                c25613qMo31819i.m31918Z();
                C5574a1 c5574a1M8172a5 = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, c25613qMo31819i, 0);
                int iHashCode5 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T5 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c5 = C4279h.m6435c(interfaceC4280i7, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5574a1M8172a5, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T5, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode5), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c5, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f10 = Float.MAX_VALUE;
                } else {
                    f10 = 1.0f;
                }
                int i312 = i2112 << 12;
                int i313 = i312 & 458752;
                int i314 = i312 & 3670016;
                C6152u1.m8442a(leftButtonText, onLeftButtonClicked, new C5642x0(f10, true), Integer.valueOf(i10), 0L, j17, c18688a8, false, c25613qMo31819i, ((i2112 >> 9) & 14) | ((i2112 >> 18) & 112) | 3072 | i313 | i314, 144);
                C0953M.m1662c(C5589f1.m8208s(aVar, C6018b6.f20311a), c25613qMo31819i);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f11 = Float.MAX_VALUE;
                } else {
                    f11 = 1.0f;
                }
                C6152u1.m8442a(rightButtonText, onRightButtonClicked, new C5642x0(f11, true), Integer.valueOf(i11), 0L, j17, c18688a8, false, c25613qMo31819i, ((i2112 >> 12) & 14) | ((i2112 >> 21) & 112) | 3072 | i313 | i314, 144);
                c25613qMo31819i.m31917Y(true);
                j12 = j17;
                c18688a3 = c18688a8;
                interfaceC4280i2 = interfaceC4280i7;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p(j12, c18688a3, leftButtonText, rightButtonText, i10, i11, onLeftButtonClicked, onRightButtonClicked, i12, i13) { // from class: Sb.Y5

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ long f20234b;

                    /* JADX INFO: renamed from: c */
                    public final /* synthetic */ C18688a f20235c;

                    /* JADX INFO: renamed from: d */
                    public final /* synthetic */ String f20236d;

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ String f20237e;

                    /* JADX INFO: renamed from: f */
                    public final /* synthetic */ int f20238f;

                    /* JADX INFO: renamed from: g */
                    public final /* synthetic */ int f20239g;

                    /* JADX INFO: renamed from: h */
                    public final /* synthetic */ InterfaceC21222a f20240h;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ InterfaceC21222a f20241j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ int f20242k;

                    {
                        this.f20242k = i13;
                    }

                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(1769473);
                        InterfaceC21222a interfaceC21222a = this.f20241j;
                        int i315 = this.f20242k;
                        C6010a6.m8389b(this.f20233a, this.f20234b, this.f20235c, this.f20236d, this.f20237e, this.f20238f, this.f20239g, this.f20240h, interfaceC21222a, (InterfaceC25604n) obj, iM16738m, i315);
                        return Unit.f64582a;
                    }
                };
            }
        }
        c18688a2 = c18688a;
        int i2113 = i216 | i24;
        if (c25613qMo31819i.mo31809O(leftButtonText)) {
            i15 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        } else {
            i15 = 1024;
        }
        int i2114 = i2113 | i15;
        if (c25613qMo31819i.mo31809O(rightButtonText)) {
            i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        } else {
            i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i2115 = i2114 | i16;
        if (c25613qMo31819i.mo31797C(onLeftButtonClicked)) {
            i17 = 8388608;
        } else {
            i17 = 4194304;
        }
        int i2116 = i2115 | i17;
        if (c25613qMo31819i.mo31797C(onRightButtonClicked)) {
            i18 = 67108864;
        } else {
            i18 = 33554432;
        }
        i19 = i2116 | i18;
        if ((38347923 & i19) == 38347922) {
            c25613qMo31819i.m31941z0();
            i20 = i12 & 1;
            aVar = InterfaceC4280i.a.f14547a;
            if (i20 != 0) {
                if (i21 != 0) {
                    interfaceC4280i2 = aVar;
                }
                if ((i13 & 2) != 0) {
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36214x;
                    i19 &= -113;
                }
                if ((i13 & 4) != 0) {
                    i19 &= -897;
                    c18688a2 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36267u;
                }
            } else {
                if (i21 != 0) {
                    interfaceC4280i2 = aVar;
                }
                if ((i13 & 2) != 0) {
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36214x;
                    i19 &= -113;
                }
                if ((i13 & 4) != 0) {
                    i19 &= -897;
                    c18688a2 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36267u;
                }
            }
            InterfaceC4280i interfaceC4280i8 = interfaceC4280i2;
            int i2117 = i19;
            C18688a c18688a9 = c18688a2;
            long j18 = j11;
            c25613qMo31819i.m31918Z();
            C5574a1 c5574a1M8172a6 = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, c25613qMo31819i, 0);
            int iHashCode6 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T6 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c6 = C4279h.m6435c(interfaceC4280i8, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a6, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T6, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode6), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c6, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            if (1.0f > Float.MAX_VALUE) {
                f10 = Float.MAX_VALUE;
            } else {
                f10 = 1.0f;
            }
            int i315 = i2117 << 12;
            int i316 = i315 & 458752;
            int i317 = i315 & 3670016;
            C6152u1.m8442a(leftButtonText, onLeftButtonClicked, new C5642x0(f10, true), Integer.valueOf(i10), 0L, j18, c18688a9, false, c25613qMo31819i, ((i2117 >> 9) & 14) | ((i2117 >> 18) & 112) | 3072 | i316 | i317, 144);
            C0953M.m1662c(C5589f1.m8208s(aVar, C6018b6.f20311a), c25613qMo31819i);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            if (1.0f > Float.MAX_VALUE) {
                f11 = Float.MAX_VALUE;
            } else {
                f11 = 1.0f;
            }
            C6152u1.m8442a(rightButtonText, onRightButtonClicked, new C5642x0(f11, true), Integer.valueOf(i11), 0L, j18, c18688a9, false, c25613qMo31819i, ((i2117 >> 12) & 14) | ((i2117 >> 21) & 112) | 3072 | i316 | i317, 144);
            c25613qMo31819i.m31917Y(true);
            j12 = j18;
            c18688a3 = c18688a9;
            interfaceC4280i2 = interfaceC4280i8;
        } else {
            c25613qMo31819i.m31941z0();
            i20 = i12 & 1;
            aVar = InterfaceC4280i.a.f14547a;
            if (i20 != 0) {
                if (i21 != 0) {
                    interfaceC4280i2 = aVar;
                }
                if ((i13 & 2) != 0) {
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36214x;
                    i19 &= -113;
                }
                if ((i13 & 4) != 0) {
                    i19 &= -897;
                    c18688a2 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36267u;
                }
            } else {
                if (i21 != 0) {
                    interfaceC4280i2 = aVar;
                }
                if ((i13 & 2) != 0) {
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36214x;
                    i19 &= -113;
                }
                if ((i13 & 4) != 0) {
                    i19 &= -897;
                    c18688a2 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36267u;
                }
            }
            InterfaceC4280i interfaceC4280i9 = interfaceC4280i2;
            int i2118 = i19;
            C18688a c18688a10 = c18688a2;
            long j19 = j11;
            c25613qMo31819i.m31918Z();
            C5574a1 c5574a1M8172a7 = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, c25613qMo31819i, 0);
            int iHashCode7 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T7 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c7 = C4279h.m6435c(interfaceC4280i9, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a7, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T7, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode7), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c7, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            if (1.0f > Float.MAX_VALUE) {
                f10 = Float.MAX_VALUE;
            } else {
                f10 = 1.0f;
            }
            int i318 = i2118 << 12;
            int i319 = i318 & 458752;
            int i3110 = i318 & 3670016;
            C6152u1.m8442a(leftButtonText, onLeftButtonClicked, new C5642x0(f10, true), Integer.valueOf(i10), 0L, j19, c18688a10, false, c25613qMo31819i, ((i2118 >> 9) & 14) | ((i2118 >> 18) & 112) | 3072 | i319 | i3110, 144);
            C0953M.m1662c(C5589f1.m8208s(aVar, C6018b6.f20311a), c25613qMo31819i);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            if (1.0f > Float.MAX_VALUE) {
                f11 = Float.MAX_VALUE;
            } else {
                f11 = 1.0f;
            }
            C6152u1.m8442a(rightButtonText, onRightButtonClicked, new C5642x0(f11, true), Integer.valueOf(i11), 0L, j19, c18688a10, false, c25613qMo31819i, ((i2118 >> 12) & 14) | ((i2118 >> 21) & 112) | 3072 | i319 | i3110, 144);
            c25613qMo31819i.m31917Y(true);
            j12 = j19;
            c18688a3 = c18688a10;
            interfaceC4280i2 = interfaceC4280i9;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(j12, c18688a3, leftButtonText, rightButtonText, i10, i11, onLeftButtonClicked, onRightButtonClicked, i12, i13) { // from class: Sb.Y5

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ long f20234b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C18688a f20235c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ String f20236d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ String f20237e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ int f20238f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ int f20239g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ InterfaceC21222a f20240h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC21222a f20241j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ int f20242k;

                {
                    this.f20242k = i13;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1769473);
                    InterfaceC21222a interfaceC21222a = this.f20241j;
                    int i3111 = this.f20242k;
                    C6010a6.m8389b(this.f20233a, this.f20234b, this.f20235c, this.f20236d, this.f20237e, this.f20238f, this.f20239g, this.f20240h, interfaceC21222a, (InterfaceC25604n) obj, iM16738m, i3111);
                    return Unit.f64582a;
                }
            };
        }
    }
}
