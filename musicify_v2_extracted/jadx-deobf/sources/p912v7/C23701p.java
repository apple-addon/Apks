package p912v7;

import android.view.animation.PathInterpolator;
import bi.C10086y;
import com.apple.android.music.collection.mediaapi.fragment.C10984h0;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p029B7.InterfaceC0256a;
import p032Ba.C0300X;
import p089E1.C0953M;
import p149Gj.C1727r;
import p170I.C2097b1;
import p195J3.C2444A;
import p195J3.C2533x;
import p212K.C2949E;
import p212K.C3058w;
import p228Kf.C3300f;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.C4295i;
import p368Rb.C5057c;
import p368Rb.C5058d;
import p368Rb.C5068n;
import p377S.C5516B0;
import p377S.C5540J0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p378S0.C5656f;
import p378S0.C5662l;
import p378S0.C5673w;
import p389Sb.C5858F0;
import p389Sb.C5970V1;
import p389Sb.EnumC5922O1;
import p424U5.C6630N;
import p424U5.C6637V;
import p438V0.AbstractC7014v;
import p438V0.C6966L;
import p438V0.C6968N;
import p438V0.C6972S;
import p438V0.C6981a0;
import p438V0.C7017y;
import p449Vb.C7086A0;
import p478X0.InterfaceC7568e;
import p498Y0.C7880e;
import p503Y5.C7919b;
import p518Z0.AbstractC8041c;
import p539a0.C8364g;
import p539a0.C8365h;
import p568bc.C9916a;
import p581cb.C10220a1;
import p757m1.AbstractC20556y0;
import p757m1.C20486O;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p837qi.C22829a;
import p880t7.C23293c;
import p880t7.EnumC23294d;
import p888u1.C23398c;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: v7.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23701p {

    /* JADX INFO: renamed from: a */
    public static final PathInterpolator f79281a = new PathInterpolator(0.49f, 0.0f, 0.65f, 1.0f);

    /* JADX INFO: renamed from: a */
    public static final void m30056a(final InterfaceC4280i interfaceC4280i, final String str, final float f10, final int i10, final C7017y c7017y, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        String str2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2021219502);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            str2 = str;
            i12 |= c25613qMo31819i.mo31809O(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31814d(f10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31815e(i10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c7017y) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC20527k.a.e eVar = InterfaceC20527k.a.f66631b;
            c25613qMo31819i.mo31810P(1933717696);
            int i13 = i12 & 112;
            boolean z10 = i13 == 32;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C10984h0(5);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            m30057b(interfaceC4280i, str2, f10, eVar, c7017y, i10, (InterfaceC21233l) objMo31795A, c25613qMo31819i, (i12 & 14) | 3072 | i13 | (i12 & 896) | (57344 & i12) | ((i12 << 6) & 458752), 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: v7.f
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    int i14 = i10;
                    C7017y c7017y2 = c7017y;
                    C23701p.m30056a(interfaceC4280i, str, f10, i14, c7017y2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:56:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x0096  */
    /* JADX WARN: Code duplicated, block: B:60:0x009a  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:89:0x0102  */
    /* JADX WARN: Code duplicated, block: B:91:0x0114  */
    /* JADX WARN: Code duplicated, block: B:93:0x011c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0121  */
    /* JADX WARN: Code duplicated, block: B:99:0x0167  */
    /* JADX INFO: renamed from: b */
    public static final void m30057b(final InterfaceC4280i interfaceC4280i, final String str, final float f10, InterfaceC20527k interfaceC20527k, final C7017y c7017y, int i10, InterfaceC21233l<? super C7919b.b.C26068b, Unit> interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        int i13;
        InterfaceC20527k interfaceC20527k2;
        int i14;
        int i15;
        int i16;
        int i17;
        InterfaceC21233l<? super C7919b.b.C26068b, Unit> interfaceC21233l2;
        int i18;
        int i19;
        InterfaceC21233l<? super C7919b.b.C26068b, Unit> interfaceC21233l3;
        AbstractC8041c abstractC8041cM29691a;
        C6981a0.a aVar;
        long j10;
        int i20;
        final InterfaceC20527k interfaceC20527k3;
        final InterfaceC21233l<? super C7919b.b.C26068b, Unit> interfaceC21233l4;
        final int i21;
        long j11;
        C25550S0 c25550s0M31919a0;
        int i22;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1122797217);
        if ((i11 & 6) == 0) {
            i13 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31809O(str) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31814d(f10) ? 256 : 128;
        }
        int i23 = i12 & 8;
        if (i23 == 0) {
            if ((i11 & 3072) == 0) {
                interfaceC20527k2 = interfaceC20527k;
                i13 |= c25613qMo31819i.mo31809O(interfaceC20527k2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i11 & 24576) == 0) {
                if (c25613qMo31819i.mo31809O(c7017y)) {
                    i22 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i22 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i13 |= i22;
            }
            i14 = i12 & 32;
            if (i14 != 0) {
                if ((196608 & i11) == 0) {
                    i15 = i10;
                    if (c25613qMo31819i.mo31815e(i15)) {
                        i16 = 131072;
                    } else {
                        i16 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i13 |= i16;
                }
                i17 = i12 & 64;
                if (i17 != 0) {
                    if ((i11 & 1572864) == 0) {
                        interfaceC21233l2 = interfaceC21233l;
                        if (c25613qMo31819i.mo31797C(interfaceC21233l2)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i13 |= i18;
                    }
                    if ((599187 & i13) == 599186 || !c25613qMo31819i.mo31820j()) {
                        if (i23 != 0) {
                            interfaceC20527k2 = InterfaceC20527k.a.f66630a;
                        }
                        if (i14 != 0) {
                            i19 = 0;
                        } else {
                            i19 = i15;
                        }
                        if (i17 != 0) {
                            interfaceC21233l3 = null;
                        } else {
                            interfaceC21233l3 = interfaceC21233l2;
                        }
                        c25613qMo31819i.mo31810P(-634623615);
                        abstractC8041cM29691a = i19 != 0 ? C23398c.m29691a(i19, c25613qMo31819i, (i13 >> 15) & 14) : null;
                        c25613qMo31819i.m31917Y(false);
                        aVar = C6981a0.f23513a;
                        if (str == null) {
                            c25613qMo31819i.mo31810P(1801638895);
                            c25613qMo31819i.mo31810P(-634614821);
                            if (c7017y == null) {
                                j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                            } else {
                                j11 = c7017y.f23614a;
                            }
                            c25613qMo31819i.m31917Y(false);
                            C5605l.m8222a(C3058w.m4886b(interfaceC4280i, j11, aVar), c25613qMo31819i, 0);
                            c25613qMo31819i.m31917Y(false);
                            i20 = i19;
                        } else {
                            c25613qMo31819i.mo31810P(1801862684);
                            if (c7017y != null) {
                                j10 = c7017y.f23614a;
                            } else {
                                j10 = C7017y.f23611h;
                            }
                            interfaceC20527k2 = interfaceC20527k2;
                            i20 = i19;
                            C5858F0.m8328a(C3058w.m4886b(interfaceC4280i, j10, aVar), f10, str, null, null, interfaceC20527k2, null, null, 0, null, abstractC8041cM29691a, null, interfaceC21233l3, c25613qMo31819i, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                            c25613qMo31819i.m31917Y(false);
                        }
                        interfaceC20527k3 = interfaceC20527k2;
                        interfaceC21233l4 = interfaceC21233l3;
                        i21 = i20;
                    } else {
                        c25613qMo31819i.mo31803I();
                        interfaceC20527k3 = interfaceC20527k2;
                        i21 = i15;
                        interfaceC21233l4 = interfaceC21233l2;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: v7.j
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM16738m = C13017o.m16738m(i11 | 1);
                                InterfaceC21233l interfaceC21233l5 = interfaceC21233l4;
                                C23701p.m30057b(interfaceC4280i, str, f10, interfaceC20527k3, c7017y, i21, interfaceC21233l5, (InterfaceC25604n) obj, iM16738m, i12);
                                return Unit.f64582a;
                            }
                        };
                    }
                }
                i13 |= 1572864;
                interfaceC21233l2 = interfaceC21233l;
                if ((599187 & i13) == 599186) {
                    if (i23 != 0) {
                        interfaceC20527k2 = InterfaceC20527k.a.f66630a;
                    }
                    if (i14 != 0) {
                        i19 = 0;
                    } else {
                        i19 = i15;
                    }
                    if (i17 != 0) {
                        interfaceC21233l3 = null;
                    } else {
                        interfaceC21233l3 = interfaceC21233l2;
                    }
                    c25613qMo31819i.mo31810P(-634623615);
                    abstractC8041cM29691a = i19 != 0 ? C23398c.m29691a(i19, c25613qMo31819i, (i13 >> 15) & 14) : null;
                    c25613qMo31819i.m31917Y(false);
                    aVar = C6981a0.f23513a;
                    if (str == null) {
                        c25613qMo31819i.mo31810P(1801638895);
                        c25613qMo31819i.mo31810P(-634614821);
                        if (c7017y == null) {
                            j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                        } else {
                            j11 = c7017y.f23614a;
                        }
                        c25613qMo31819i.m31917Y(false);
                        C5605l.m8222a(C3058w.m4886b(interfaceC4280i, j11, aVar), c25613qMo31819i, 0);
                        c25613qMo31819i.m31917Y(false);
                        i20 = i19;
                    } else {
                        c25613qMo31819i.mo31810P(1801862684);
                        if (c7017y != null) {
                            j10 = c7017y.f23614a;
                        } else {
                            j10 = C7017y.f23611h;
                        }
                        interfaceC20527k2 = interfaceC20527k2;
                        i20 = i19;
                        C5858F0.m8328a(C3058w.m4886b(interfaceC4280i, j10, aVar), f10, str, null, null, interfaceC20527k2, null, null, 0, null, abstractC8041cM29691a, null, interfaceC21233l3, c25613qMo31819i, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                        c25613qMo31819i.m31917Y(false);
                    }
                    interfaceC20527k3 = interfaceC20527k2;
                    interfaceC21233l4 = interfaceC21233l3;
                    i21 = i20;
                } else {
                    if (i23 != 0) {
                        interfaceC20527k2 = InterfaceC20527k.a.f66630a;
                    }
                    if (i14 != 0) {
                        i19 = 0;
                    } else {
                        i19 = i15;
                    }
                    if (i17 != 0) {
                        interfaceC21233l3 = null;
                    } else {
                        interfaceC21233l3 = interfaceC21233l2;
                    }
                    c25613qMo31819i.mo31810P(-634623615);
                    abstractC8041cM29691a = i19 != 0 ? C23398c.m29691a(i19, c25613qMo31819i, (i13 >> 15) & 14) : null;
                    c25613qMo31819i.m31917Y(false);
                    aVar = C6981a0.f23513a;
                    if (str == null) {
                        c25613qMo31819i.mo31810P(1801638895);
                        c25613qMo31819i.mo31810P(-634614821);
                        if (c7017y == null) {
                            j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                        } else {
                            j11 = c7017y.f23614a;
                        }
                        c25613qMo31819i.m31917Y(false);
                        C5605l.m8222a(C3058w.m4886b(interfaceC4280i, j11, aVar), c25613qMo31819i, 0);
                        c25613qMo31819i.m31917Y(false);
                        i20 = i19;
                    } else {
                        c25613qMo31819i.mo31810P(1801862684);
                        if (c7017y != null) {
                            j10 = c7017y.f23614a;
                        } else {
                            j10 = C7017y.f23611h;
                        }
                        interfaceC20527k2 = interfaceC20527k2;
                        i20 = i19;
                        C5858F0.m8328a(C3058w.m4886b(interfaceC4280i, j10, aVar), f10, str, null, null, interfaceC20527k2, null, null, 0, null, abstractC8041cM29691a, null, interfaceC21233l3, c25613qMo31819i, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                        c25613qMo31819i.m31917Y(false);
                    }
                    interfaceC20527k3 = interfaceC20527k2;
                    interfaceC21233l4 = interfaceC21233l3;
                    i21 = i20;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: v7.j
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i11 | 1);
                            InterfaceC21233l interfaceC21233l5 = interfaceC21233l4;
                            C23701p.m30057b(interfaceC4280i, str, f10, interfaceC20527k3, c7017y, i21, interfaceC21233l5, (InterfaceC25604n) obj, iM16738m, i12);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i13 |= 196608;
            i15 = i10;
            i17 = i12 & 64;
            if (i17 != 0) {
                if ((i11 & 1572864) == 0) {
                    interfaceC21233l2 = interfaceC21233l;
                    if (c25613qMo31819i.mo31797C(interfaceC21233l2)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i13 |= i18;
                }
                if ((599187 & i13) == 599186) {
                    if (i23 != 0) {
                        interfaceC20527k2 = InterfaceC20527k.a.f66630a;
                    }
                    if (i14 != 0) {
                        i19 = 0;
                    } else {
                        i19 = i15;
                    }
                    if (i17 != 0) {
                        interfaceC21233l3 = null;
                    } else {
                        interfaceC21233l3 = interfaceC21233l2;
                    }
                    c25613qMo31819i.mo31810P(-634623615);
                    abstractC8041cM29691a = i19 != 0 ? C23398c.m29691a(i19, c25613qMo31819i, (i13 >> 15) & 14) : null;
                    c25613qMo31819i.m31917Y(false);
                    aVar = C6981a0.f23513a;
                    if (str == null) {
                        c25613qMo31819i.mo31810P(1801638895);
                        c25613qMo31819i.mo31810P(-634614821);
                        if (c7017y == null) {
                            j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                        } else {
                            j11 = c7017y.f23614a;
                        }
                        c25613qMo31819i.m31917Y(false);
                        C5605l.m8222a(C3058w.m4886b(interfaceC4280i, j11, aVar), c25613qMo31819i, 0);
                        c25613qMo31819i.m31917Y(false);
                        i20 = i19;
                    } else {
                        c25613qMo31819i.mo31810P(1801862684);
                        if (c7017y != null) {
                            j10 = c7017y.f23614a;
                        } else {
                            j10 = C7017y.f23611h;
                        }
                        interfaceC20527k2 = interfaceC20527k2;
                        i20 = i19;
                        C5858F0.m8328a(C3058w.m4886b(interfaceC4280i, j10, aVar), f10, str, null, null, interfaceC20527k2, null, null, 0, null, abstractC8041cM29691a, null, interfaceC21233l3, c25613qMo31819i, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                        c25613qMo31819i.m31917Y(false);
                    }
                    interfaceC20527k3 = interfaceC20527k2;
                    interfaceC21233l4 = interfaceC21233l3;
                    i21 = i20;
                } else {
                    if (i23 != 0) {
                        interfaceC20527k2 = InterfaceC20527k.a.f66630a;
                    }
                    if (i14 != 0) {
                        i19 = 0;
                    } else {
                        i19 = i15;
                    }
                    if (i17 != 0) {
                        interfaceC21233l3 = null;
                    } else {
                        interfaceC21233l3 = interfaceC21233l2;
                    }
                    c25613qMo31819i.mo31810P(-634623615);
                    abstractC8041cM29691a = i19 != 0 ? C23398c.m29691a(i19, c25613qMo31819i, (i13 >> 15) & 14) : null;
                    c25613qMo31819i.m31917Y(false);
                    aVar = C6981a0.f23513a;
                    if (str == null) {
                        c25613qMo31819i.mo31810P(1801638895);
                        c25613qMo31819i.mo31810P(-634614821);
                        if (c7017y == null) {
                            j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                        } else {
                            j11 = c7017y.f23614a;
                        }
                        c25613qMo31819i.m31917Y(false);
                        C5605l.m8222a(C3058w.m4886b(interfaceC4280i, j11, aVar), c25613qMo31819i, 0);
                        c25613qMo31819i.m31917Y(false);
                        i20 = i19;
                    } else {
                        c25613qMo31819i.mo31810P(1801862684);
                        if (c7017y != null) {
                            j10 = c7017y.f23614a;
                        } else {
                            j10 = C7017y.f23611h;
                        }
                        interfaceC20527k2 = interfaceC20527k2;
                        i20 = i19;
                        C5858F0.m8328a(C3058w.m4886b(interfaceC4280i, j10, aVar), f10, str, null, null, interfaceC20527k2, null, null, 0, null, abstractC8041cM29691a, null, interfaceC21233l3, c25613qMo31819i, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                        c25613qMo31819i.m31917Y(false);
                    }
                    interfaceC20527k3 = interfaceC20527k2;
                    interfaceC21233l4 = interfaceC21233l3;
                    i21 = i20;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: v7.j
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i11 | 1);
                            InterfaceC21233l interfaceC21233l5 = interfaceC21233l4;
                            C23701p.m30057b(interfaceC4280i, str, f10, interfaceC20527k3, c7017y, i21, interfaceC21233l5, (InterfaceC25604n) obj, iM16738m, i12);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i13 |= 1572864;
            interfaceC21233l2 = interfaceC21233l;
            if ((599187 & i13) == 599186) {
                if (i23 != 0) {
                    interfaceC20527k2 = InterfaceC20527k.a.f66630a;
                }
                if (i14 != 0) {
                    i19 = 0;
                } else {
                    i19 = i15;
                }
                if (i17 != 0) {
                    interfaceC21233l3 = null;
                } else {
                    interfaceC21233l3 = interfaceC21233l2;
                }
                c25613qMo31819i.mo31810P(-634623615);
                abstractC8041cM29691a = i19 != 0 ? C23398c.m29691a(i19, c25613qMo31819i, (i13 >> 15) & 14) : null;
                c25613qMo31819i.m31917Y(false);
                aVar = C6981a0.f23513a;
                if (str == null) {
                    c25613qMo31819i.mo31810P(1801638895);
                    c25613qMo31819i.mo31810P(-634614821);
                    if (c7017y == null) {
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                    } else {
                        j11 = c7017y.f23614a;
                    }
                    c25613qMo31819i.m31917Y(false);
                    C5605l.m8222a(C3058w.m4886b(interfaceC4280i, j11, aVar), c25613qMo31819i, 0);
                    c25613qMo31819i.m31917Y(false);
                    i20 = i19;
                } else {
                    c25613qMo31819i.mo31810P(1801862684);
                    if (c7017y != null) {
                        j10 = c7017y.f23614a;
                    } else {
                        j10 = C7017y.f23611h;
                    }
                    interfaceC20527k2 = interfaceC20527k2;
                    i20 = i19;
                    C5858F0.m8328a(C3058w.m4886b(interfaceC4280i, j10, aVar), f10, str, null, null, interfaceC20527k2, null, null, 0, null, abstractC8041cM29691a, null, interfaceC21233l3, c25613qMo31819i, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                    c25613qMo31819i.m31917Y(false);
                }
                interfaceC20527k3 = interfaceC20527k2;
                interfaceC21233l4 = interfaceC21233l3;
                i21 = i20;
            } else {
                if (i23 != 0) {
                    interfaceC20527k2 = InterfaceC20527k.a.f66630a;
                }
                if (i14 != 0) {
                    i19 = 0;
                } else {
                    i19 = i15;
                }
                if (i17 != 0) {
                    interfaceC21233l3 = null;
                } else {
                    interfaceC21233l3 = interfaceC21233l2;
                }
                c25613qMo31819i.mo31810P(-634623615);
                abstractC8041cM29691a = i19 != 0 ? C23398c.m29691a(i19, c25613qMo31819i, (i13 >> 15) & 14) : null;
                c25613qMo31819i.m31917Y(false);
                aVar = C6981a0.f23513a;
                if (str == null) {
                    c25613qMo31819i.mo31810P(1801638895);
                    c25613qMo31819i.mo31810P(-634614821);
                    if (c7017y == null) {
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                    } else {
                        j11 = c7017y.f23614a;
                    }
                    c25613qMo31819i.m31917Y(false);
                    C5605l.m8222a(C3058w.m4886b(interfaceC4280i, j11, aVar), c25613qMo31819i, 0);
                    c25613qMo31819i.m31917Y(false);
                    i20 = i19;
                } else {
                    c25613qMo31819i.mo31810P(1801862684);
                    if (c7017y != null) {
                        j10 = c7017y.f23614a;
                    } else {
                        j10 = C7017y.f23611h;
                    }
                    interfaceC20527k2 = interfaceC20527k2;
                    i20 = i19;
                    C5858F0.m8328a(C3058w.m4886b(interfaceC4280i, j10, aVar), f10, str, null, null, interfaceC20527k2, null, null, 0, null, abstractC8041cM29691a, null, interfaceC21233l3, c25613qMo31819i, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                    c25613qMo31819i.m31917Y(false);
                }
                interfaceC20527k3 = interfaceC20527k2;
                interfaceC21233l4 = interfaceC21233l3;
                i21 = i20;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: v7.j
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i11 | 1);
                        InterfaceC21233l interfaceC21233l5 = interfaceC21233l4;
                        C23701p.m30057b(interfaceC4280i, str, f10, interfaceC20527k3, c7017y, i21, interfaceC21233l5, (InterfaceC25604n) obj, iM16738m, i12);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i13 |= 3072;
        interfaceC20527k2 = interfaceC20527k;
        if ((i11 & 24576) == 0) {
            if (c25613qMo31819i.mo31809O(c7017y)) {
                i22 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i22 = C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            i13 |= i22;
        }
        i14 = i12 & 32;
        if (i14 != 0) {
            if ((196608 & i11) == 0) {
                i15 = i10;
                if (c25613qMo31819i.mo31815e(i15)) {
                    i16 = 131072;
                } else {
                    i16 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i13 |= i16;
            }
            i17 = i12 & 64;
            if (i17 != 0) {
                if ((i11 & 1572864) == 0) {
                    interfaceC21233l2 = interfaceC21233l;
                    if (c25613qMo31819i.mo31797C(interfaceC21233l2)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i13 |= i18;
                }
                if ((599187 & i13) == 599186) {
                    if (i23 != 0) {
                        interfaceC20527k2 = InterfaceC20527k.a.f66630a;
                    }
                    if (i14 != 0) {
                        i19 = 0;
                    } else {
                        i19 = i15;
                    }
                    if (i17 != 0) {
                        interfaceC21233l3 = null;
                    } else {
                        interfaceC21233l3 = interfaceC21233l2;
                    }
                    c25613qMo31819i.mo31810P(-634623615);
                    abstractC8041cM29691a = i19 != 0 ? C23398c.m29691a(i19, c25613qMo31819i, (i13 >> 15) & 14) : null;
                    c25613qMo31819i.m31917Y(false);
                    aVar = C6981a0.f23513a;
                    if (str == null) {
                        c25613qMo31819i.mo31810P(1801638895);
                        c25613qMo31819i.mo31810P(-634614821);
                        if (c7017y == null) {
                            j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                        } else {
                            j11 = c7017y.f23614a;
                        }
                        c25613qMo31819i.m31917Y(false);
                        C5605l.m8222a(C3058w.m4886b(interfaceC4280i, j11, aVar), c25613qMo31819i, 0);
                        c25613qMo31819i.m31917Y(false);
                        i20 = i19;
                    } else {
                        c25613qMo31819i.mo31810P(1801862684);
                        if (c7017y != null) {
                            j10 = c7017y.f23614a;
                        } else {
                            j10 = C7017y.f23611h;
                        }
                        interfaceC20527k2 = interfaceC20527k2;
                        i20 = i19;
                        C5858F0.m8328a(C3058w.m4886b(interfaceC4280i, j10, aVar), f10, str, null, null, interfaceC20527k2, null, null, 0, null, abstractC8041cM29691a, null, interfaceC21233l3, c25613qMo31819i, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                        c25613qMo31819i.m31917Y(false);
                    }
                    interfaceC20527k3 = interfaceC20527k2;
                    interfaceC21233l4 = interfaceC21233l3;
                    i21 = i20;
                } else {
                    if (i23 != 0) {
                        interfaceC20527k2 = InterfaceC20527k.a.f66630a;
                    }
                    if (i14 != 0) {
                        i19 = 0;
                    } else {
                        i19 = i15;
                    }
                    if (i17 != 0) {
                        interfaceC21233l3 = null;
                    } else {
                        interfaceC21233l3 = interfaceC21233l2;
                    }
                    c25613qMo31819i.mo31810P(-634623615);
                    abstractC8041cM29691a = i19 != 0 ? C23398c.m29691a(i19, c25613qMo31819i, (i13 >> 15) & 14) : null;
                    c25613qMo31819i.m31917Y(false);
                    aVar = C6981a0.f23513a;
                    if (str == null) {
                        c25613qMo31819i.mo31810P(1801638895);
                        c25613qMo31819i.mo31810P(-634614821);
                        if (c7017y == null) {
                            j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                        } else {
                            j11 = c7017y.f23614a;
                        }
                        c25613qMo31819i.m31917Y(false);
                        C5605l.m8222a(C3058w.m4886b(interfaceC4280i, j11, aVar), c25613qMo31819i, 0);
                        c25613qMo31819i.m31917Y(false);
                        i20 = i19;
                    } else {
                        c25613qMo31819i.mo31810P(1801862684);
                        if (c7017y != null) {
                            j10 = c7017y.f23614a;
                        } else {
                            j10 = C7017y.f23611h;
                        }
                        interfaceC20527k2 = interfaceC20527k2;
                        i20 = i19;
                        C5858F0.m8328a(C3058w.m4886b(interfaceC4280i, j10, aVar), f10, str, null, null, interfaceC20527k2, null, null, 0, null, abstractC8041cM29691a, null, interfaceC21233l3, c25613qMo31819i, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                        c25613qMo31819i.m31917Y(false);
                    }
                    interfaceC20527k3 = interfaceC20527k2;
                    interfaceC21233l4 = interfaceC21233l3;
                    i21 = i20;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: v7.j
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i11 | 1);
                            InterfaceC21233l interfaceC21233l5 = interfaceC21233l4;
                            C23701p.m30057b(interfaceC4280i, str, f10, interfaceC20527k3, c7017y, i21, interfaceC21233l5, (InterfaceC25604n) obj, iM16738m, i12);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i13 |= 1572864;
            interfaceC21233l2 = interfaceC21233l;
            if ((599187 & i13) == 599186) {
                if (i23 != 0) {
                    interfaceC20527k2 = InterfaceC20527k.a.f66630a;
                }
                if (i14 != 0) {
                    i19 = 0;
                } else {
                    i19 = i15;
                }
                if (i17 != 0) {
                    interfaceC21233l3 = null;
                } else {
                    interfaceC21233l3 = interfaceC21233l2;
                }
                c25613qMo31819i.mo31810P(-634623615);
                abstractC8041cM29691a = i19 != 0 ? C23398c.m29691a(i19, c25613qMo31819i, (i13 >> 15) & 14) : null;
                c25613qMo31819i.m31917Y(false);
                aVar = C6981a0.f23513a;
                if (str == null) {
                    c25613qMo31819i.mo31810P(1801638895);
                    c25613qMo31819i.mo31810P(-634614821);
                    if (c7017y == null) {
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                    } else {
                        j11 = c7017y.f23614a;
                    }
                    c25613qMo31819i.m31917Y(false);
                    C5605l.m8222a(C3058w.m4886b(interfaceC4280i, j11, aVar), c25613qMo31819i, 0);
                    c25613qMo31819i.m31917Y(false);
                    i20 = i19;
                } else {
                    c25613qMo31819i.mo31810P(1801862684);
                    if (c7017y != null) {
                        j10 = c7017y.f23614a;
                    } else {
                        j10 = C7017y.f23611h;
                    }
                    interfaceC20527k2 = interfaceC20527k2;
                    i20 = i19;
                    C5858F0.m8328a(C3058w.m4886b(interfaceC4280i, j10, aVar), f10, str, null, null, interfaceC20527k2, null, null, 0, null, abstractC8041cM29691a, null, interfaceC21233l3, c25613qMo31819i, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                    c25613qMo31819i.m31917Y(false);
                }
                interfaceC20527k3 = interfaceC20527k2;
                interfaceC21233l4 = interfaceC21233l3;
                i21 = i20;
            } else {
                if (i23 != 0) {
                    interfaceC20527k2 = InterfaceC20527k.a.f66630a;
                }
                if (i14 != 0) {
                    i19 = 0;
                } else {
                    i19 = i15;
                }
                if (i17 != 0) {
                    interfaceC21233l3 = null;
                } else {
                    interfaceC21233l3 = interfaceC21233l2;
                }
                c25613qMo31819i.mo31810P(-634623615);
                abstractC8041cM29691a = i19 != 0 ? C23398c.m29691a(i19, c25613qMo31819i, (i13 >> 15) & 14) : null;
                c25613qMo31819i.m31917Y(false);
                aVar = C6981a0.f23513a;
                if (str == null) {
                    c25613qMo31819i.mo31810P(1801638895);
                    c25613qMo31819i.mo31810P(-634614821);
                    if (c7017y == null) {
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                    } else {
                        j11 = c7017y.f23614a;
                    }
                    c25613qMo31819i.m31917Y(false);
                    C5605l.m8222a(C3058w.m4886b(interfaceC4280i, j11, aVar), c25613qMo31819i, 0);
                    c25613qMo31819i.m31917Y(false);
                    i20 = i19;
                } else {
                    c25613qMo31819i.mo31810P(1801862684);
                    if (c7017y != null) {
                        j10 = c7017y.f23614a;
                    } else {
                        j10 = C7017y.f23611h;
                    }
                    interfaceC20527k2 = interfaceC20527k2;
                    i20 = i19;
                    C5858F0.m8328a(C3058w.m4886b(interfaceC4280i, j10, aVar), f10, str, null, null, interfaceC20527k2, null, null, 0, null, abstractC8041cM29691a, null, interfaceC21233l3, c25613qMo31819i, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                    c25613qMo31819i.m31917Y(false);
                }
                interfaceC20527k3 = interfaceC20527k2;
                interfaceC21233l4 = interfaceC21233l3;
                i21 = i20;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: v7.j
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i11 | 1);
                        InterfaceC21233l interfaceC21233l5 = interfaceC21233l4;
                        C23701p.m30057b(interfaceC4280i, str, f10, interfaceC20527k3, c7017y, i21, interfaceC21233l5, (InterfaceC25604n) obj, iM16738m, i12);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i13 |= 196608;
        i15 = i10;
        i17 = i12 & 64;
        if (i17 != 0) {
            if ((i11 & 1572864) == 0) {
                interfaceC21233l2 = interfaceC21233l;
                if (c25613qMo31819i.mo31797C(interfaceC21233l2)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i13 |= i18;
            }
            if ((599187 & i13) == 599186) {
                if (i23 != 0) {
                    interfaceC20527k2 = InterfaceC20527k.a.f66630a;
                }
                if (i14 != 0) {
                    i19 = 0;
                } else {
                    i19 = i15;
                }
                if (i17 != 0) {
                    interfaceC21233l3 = null;
                } else {
                    interfaceC21233l3 = interfaceC21233l2;
                }
                c25613qMo31819i.mo31810P(-634623615);
                abstractC8041cM29691a = i19 != 0 ? C23398c.m29691a(i19, c25613qMo31819i, (i13 >> 15) & 14) : null;
                c25613qMo31819i.m31917Y(false);
                aVar = C6981a0.f23513a;
                if (str == null) {
                    c25613qMo31819i.mo31810P(1801638895);
                    c25613qMo31819i.mo31810P(-634614821);
                    if (c7017y == null) {
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                    } else {
                        j11 = c7017y.f23614a;
                    }
                    c25613qMo31819i.m31917Y(false);
                    C5605l.m8222a(C3058w.m4886b(interfaceC4280i, j11, aVar), c25613qMo31819i, 0);
                    c25613qMo31819i.m31917Y(false);
                    i20 = i19;
                } else {
                    c25613qMo31819i.mo31810P(1801862684);
                    if (c7017y != null) {
                        j10 = c7017y.f23614a;
                    } else {
                        j10 = C7017y.f23611h;
                    }
                    interfaceC20527k2 = interfaceC20527k2;
                    i20 = i19;
                    C5858F0.m8328a(C3058w.m4886b(interfaceC4280i, j10, aVar), f10, str, null, null, interfaceC20527k2, null, null, 0, null, abstractC8041cM29691a, null, interfaceC21233l3, c25613qMo31819i, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                    c25613qMo31819i.m31917Y(false);
                }
                interfaceC20527k3 = interfaceC20527k2;
                interfaceC21233l4 = interfaceC21233l3;
                i21 = i20;
            } else {
                if (i23 != 0) {
                    interfaceC20527k2 = InterfaceC20527k.a.f66630a;
                }
                if (i14 != 0) {
                    i19 = 0;
                } else {
                    i19 = i15;
                }
                if (i17 != 0) {
                    interfaceC21233l3 = null;
                } else {
                    interfaceC21233l3 = interfaceC21233l2;
                }
                c25613qMo31819i.mo31810P(-634623615);
                abstractC8041cM29691a = i19 != 0 ? C23398c.m29691a(i19, c25613qMo31819i, (i13 >> 15) & 14) : null;
                c25613qMo31819i.m31917Y(false);
                aVar = C6981a0.f23513a;
                if (str == null) {
                    c25613qMo31819i.mo31810P(1801638895);
                    c25613qMo31819i.mo31810P(-634614821);
                    if (c7017y == null) {
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                    } else {
                        j11 = c7017y.f23614a;
                    }
                    c25613qMo31819i.m31917Y(false);
                    C5605l.m8222a(C3058w.m4886b(interfaceC4280i, j11, aVar), c25613qMo31819i, 0);
                    c25613qMo31819i.m31917Y(false);
                    i20 = i19;
                } else {
                    c25613qMo31819i.mo31810P(1801862684);
                    if (c7017y != null) {
                        j10 = c7017y.f23614a;
                    } else {
                        j10 = C7017y.f23611h;
                    }
                    interfaceC20527k2 = interfaceC20527k2;
                    i20 = i19;
                    C5858F0.m8328a(C3058w.m4886b(interfaceC4280i, j10, aVar), f10, str, null, null, interfaceC20527k2, null, null, 0, null, abstractC8041cM29691a, null, interfaceC21233l3, c25613qMo31819i, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                    c25613qMo31819i.m31917Y(false);
                }
                interfaceC20527k3 = interfaceC20527k2;
                interfaceC21233l4 = interfaceC21233l3;
                i21 = i20;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: v7.j
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i11 | 1);
                        InterfaceC21233l interfaceC21233l5 = interfaceC21233l4;
                        C23701p.m30057b(interfaceC4280i, str, f10, interfaceC20527k3, c7017y, i21, interfaceC21233l5, (InterfaceC25604n) obj, iM16738m, i12);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i13 |= 1572864;
        interfaceC21233l2 = interfaceC21233l;
        if ((599187 & i13) == 599186) {
            if (i23 != 0) {
                interfaceC20527k2 = InterfaceC20527k.a.f66630a;
            }
            if (i14 != 0) {
                i19 = 0;
            } else {
                i19 = i15;
            }
            if (i17 != 0) {
                interfaceC21233l3 = null;
            } else {
                interfaceC21233l3 = interfaceC21233l2;
            }
            c25613qMo31819i.mo31810P(-634623615);
            abstractC8041cM29691a = i19 != 0 ? C23398c.m29691a(i19, c25613qMo31819i, (i13 >> 15) & 14) : null;
            c25613qMo31819i.m31917Y(false);
            aVar = C6981a0.f23513a;
            if (str == null) {
                c25613qMo31819i.mo31810P(1801638895);
                c25613qMo31819i.mo31810P(-634614821);
                if (c7017y == null) {
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                } else {
                    j11 = c7017y.f23614a;
                }
                c25613qMo31819i.m31917Y(false);
                C5605l.m8222a(C3058w.m4886b(interfaceC4280i, j11, aVar), c25613qMo31819i, 0);
                c25613qMo31819i.m31917Y(false);
                i20 = i19;
            } else {
                c25613qMo31819i.mo31810P(1801862684);
                if (c7017y != null) {
                    j10 = c7017y.f23614a;
                } else {
                    j10 = C7017y.f23611h;
                }
                interfaceC20527k2 = interfaceC20527k2;
                i20 = i19;
                C5858F0.m8328a(C3058w.m4886b(interfaceC4280i, j10, aVar), f10, str, null, null, interfaceC20527k2, null, null, 0, null, abstractC8041cM29691a, null, interfaceC21233l3, c25613qMo31819i, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                c25613qMo31819i.m31917Y(false);
            }
            interfaceC20527k3 = interfaceC20527k2;
            interfaceC21233l4 = interfaceC21233l3;
            i21 = i20;
        } else {
            if (i23 != 0) {
                interfaceC20527k2 = InterfaceC20527k.a.f66630a;
            }
            if (i14 != 0) {
                i19 = 0;
            } else {
                i19 = i15;
            }
            if (i17 != 0) {
                interfaceC21233l3 = null;
            } else {
                interfaceC21233l3 = interfaceC21233l2;
            }
            c25613qMo31819i.mo31810P(-634623615);
            abstractC8041cM29691a = i19 != 0 ? C23398c.m29691a(i19, c25613qMo31819i, (i13 >> 15) & 14) : null;
            c25613qMo31819i.m31917Y(false);
            aVar = C6981a0.f23513a;
            if (str == null) {
                c25613qMo31819i.mo31810P(1801638895);
                c25613qMo31819i.mo31810P(-634614821);
                if (c7017y == null) {
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                } else {
                    j11 = c7017y.f23614a;
                }
                c25613qMo31819i.m31917Y(false);
                C5605l.m8222a(C3058w.m4886b(interfaceC4280i, j11, aVar), c25613qMo31819i, 0);
                c25613qMo31819i.m31917Y(false);
                i20 = i19;
            } else {
                c25613qMo31819i.mo31810P(1801862684);
                if (c7017y != null) {
                    j10 = c7017y.f23614a;
                } else {
                    j10 = C7017y.f23611h;
                }
                interfaceC20527k2 = interfaceC20527k2;
                i20 = i19;
                C5858F0.m8328a(C3058w.m4886b(interfaceC4280i, j10, aVar), f10, str, null, null, interfaceC20527k2, null, null, 0, null, abstractC8041cM29691a, null, interfaceC21233l3, c25613qMo31819i, ((i13 >> 3) & 112) | 1572864 | ((i13 << 3) & 896) | (458752 & (i13 << 6)), 8 | ((i13 >> 12) & 896), 2968);
                c25613qMo31819i.m31917Y(false);
            }
            interfaceC20527k3 = interfaceC20527k2;
            interfaceC21233l4 = interfaceC21233l3;
            i21 = i20;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: v7.j
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    InterfaceC21233l interfaceC21233l5 = interfaceC21233l4;
                    C23701p.m30057b(interfaceC4280i, str, f10, interfaceC20527k3, c7017y, i21, interfaceC21233l5, (InterfaceC25604n) obj, iM16738m, i12);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m30058c(final InterfaceC4280i interfaceC4280i, final String str, final String str2, final C7017y c7017y, final float f10, final String str3, final String str4, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        String str5;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1939318580);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            str5 = str2;
            i11 |= c25613qMo31819i.mo31809O(str5) ? 256 : 128;
        } else {
            str5 = str2;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c7017y) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i10 & 196608) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str3) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str4) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O("EditorialHero") ? 8388608 : 4194304;
        }
        if ((4793491 & i11) == 4793490 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C5620q c5620q = C5620q.f19077a;
            int i12 = i11 >> 6;
            m30057b(c5620q.m8229b(), str, f10, InterfaceC20527k.a.f66630a, c7017y, 0, null, c25613qMo31819i, (i11 & 112) | 3072 | (i12 & 896) | ((i11 << 3) & 57344), 96);
            C5970V1.m8369a(c5620q.m8229b(), str5, str4, str3, "EditorialHero", EnumC5922O1.PlainTexture, null, c25613qMo31819i, ((i11 >> 3) & 112) | 196608 | ((i11 >> 12) & 896) | (i12 & 7168) | ((i11 >> 9) & 57344), 64);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: v7.g
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    String str6 = str2;
                    String str7 = str3;
                    String str8 = str4;
                    C23701p.m30058c(interfaceC4280i, str, str6, c7017y, f10, str7, str8, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m30059d(final long j10, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-877713383);
        int i11 = (c25613qMo31819i.mo31816f(j10) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f);
            c25613qMo31819i.mo31810P(-784024548);
            boolean z10 = (i11 & 14) == 4;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21233l() { // from class: v7.o
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C5656f drawWithCache = (C5656f) obj;
                        C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                        return drawWithCache.m8253b(new C5516B0(AbstractC7014v.a.m9463f(new Pair[]{new Pair(Float.valueOf(0.5f), new C7017y(j10)), new Pair(Float.valueOf(1.0f), new C7017y(C7017y.f23611h))}, 0L, 0.0f, 14), 7));
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C0953M.m1662c(C5662l.m8257b(interfaceC4280iM8193d, (InterfaceC21233l) objMo31795A), c25613qMo31819i);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(j10, i10) { // from class: v7.b

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ long f79215a;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C23701p.m30059d(this.f79215a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m30060e(final InterfaceC4280i interfaceC4280i, final InterfaceC0256a interfaceC0256a, final float f10, final String str, final String str2, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(863418171);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c25613qMo31819i.mo31809O(interfaceC0256a) : c25613qMo31819i.mo31797C(interfaceC0256a) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O("EditorialHero") ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i11) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else if (interfaceC0256a instanceof InterfaceC0256a.a) {
            c25613qMo31819i.mo31810P(1332907855);
            InterfaceC0256a.a aVar = (InterfaceC0256a.a) interfaceC0256a;
            int i12 = i11 & 14;
            int i13 = i11 << 6;
            m30058c(interfaceC4280i, aVar.f902b, aVar.f901a, aVar.f903c, f10, str, str2, c25613qMo31819i, i12 | (57344 & i13) | (458752 & i13) | (3670016 & i13) | (i13 & 29360128));
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(false);
        } else {
            if (!(interfaceC0256a instanceof InterfaceC0256a.b)) {
                throw C2444A.m3845a(1332906190, c25613qMo31819i, false);
            }
            c25613qMo31819i.mo31810P(1332920754);
            InterfaceC0256a.b bVar = (InterfaceC0256a.b) interfaceC0256a;
            m30056a(interfaceC4280i, bVar.f904a, f10, bVar.f905b, bVar.f906c, c25613qMo31819i, i11 & 910);
            c25613qMo31819i.m31917Y(false);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: v7.c
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC0256a interfaceC0256a2 = interfaceC0256a;
                    String str3 = str;
                    String str4 = str2;
                    C23701p.m30060e(interfaceC4280i, interfaceC0256a2, f10, str3, str4, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m30061f(final InterfaceC4280i interfaceC4280i, final InterfaceC0256a interfaceC0256a, final float f10, final float f11, long j10, final InterfaceC21222a scrollEffect, final C20704w c20704w, final boolean z10, final String str, final String str2, String str3, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        float f12;
        boolean z11;
        final String str4;
        long j11 = j10;
        C19981l.m26525g(scrollEffect, "scrollEffect");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(767585437);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c25613qMo31819i.mo31809O(interfaceC0256a) : c25613qMo31819i.mo31797C(interfaceC0256a) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            f12 = f11;
            i11 |= c25613qMo31819i.mo31814d(f12) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            f12 = f11;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j11) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i10 & 196608) == 0) {
            i11 |= c25613qMo31819i.mo31797C(scrollEffect) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c20704w) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str) ? 67108864 : 33554432;
        }
        if ((i10 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str2) ? 536870912 : 268435456;
        }
        if ((i11 & 306783379) == 306783378 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            str4 = str3;
        } else {
            c25613qMo31819i.mo31810P(336684209);
            boolean z12 = (i11 & 7168) == 2048;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z12 || objMo31795A == c26305a) {
                objMo31795A = C8365h.m10884a(f12);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C8364g c8364g = (C8364g) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            C5058d c5058dM7359b = C5057c.m7359b(c25613qMo31819i);
            final float f13 = z10 ? 2.0f : 1.0f;
            int i12 = i11;
            C19981l.m26525g(interfaceC4280i, "<this>");
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280i, new C6637V(scrollEffect, 8));
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM9336a, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            C5620q c5620q = C5620q.f19077a;
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM2953c = C1727r.m2953c(C20486O.m27037a(c5620q.m8229b(), new InterfaceC21238q() { // from class: v7.d
                @Override // p803oi.InterfaceC21238q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    InterfaceC20514d0 layout = (InterfaceC20514d0) obj;
                    InterfaceC20506Z measurable = (InterfaceC20506Z) obj2;
                    final C4287a c4287a = (C4287a) obj3;
                    C19981l.m26525g(layout, "$this$layout");
                    C19981l.m26525g(measurable, "measurable");
                    float fM6453h = C4287a.m6453h(c4287a.f14574a);
                    float f14 = f13;
                    final int iM29134b = C22829a.m29134b(fM6453h * f14);
                    long j12 = c4287a.f14574a;
                    final int iM29134b2 = C22829a.m29134b(C4287a.m6452g(j12) * f14);
                    if (!((iM29134b2 >= 0) & (iM29134b >= 0))) {
                        C4295i.m6479a("width and height must be >= 0");
                    }
                    final AbstractC20556y0 abstractC20556y0Mo27057z = measurable.mo27057z(C4288b.m6466h(iM29134b, iM29134b, iM29134b2, iM29134b2));
                    return layout.mo9770G0(C4287a.m6453h(j12), C4287a.m6452g(j12), C10086y.f36820a, new InterfaceC21233l() { // from class: v7.h
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj4) {
                            AbstractC20556y0.a layout2 = (AbstractC20556y0.a) obj4;
                            C19981l.m26525g(layout2, "$this$layout");
                            C4287a c4287a2 = c4287a;
                            layout2.m27094h(abstractC20556y0Mo27057z, (C4287a.m6453h(c4287a2.f14574a) - iM29134b) / 2, (C4287a.m6452g(c4287a2.f14574a) - iM29134b2) / 2, 0.0f);
                            return Unit.f64582a;
                        }
                    });
                }
            }), c20704w, EnumC23294d.Artwork);
            C19981l.m26525g(interfaceC4280iM2953c, "<this>");
            InterfaceC4280i interfaceC4280iM9336a2 = C6966L.m9336a(interfaceC4280iM2953c, new C0300X(scrollEffect, 11));
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM9336a2, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            float f14 = f13;
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-226618376);
            if (z10) {
                z11 = false;
                m30059d(c5058dM7359b.f17211e, c25613qMo31819i, 0);
            } else {
                z11 = false;
            }
            c25613qMo31819i.m31917Y(z11);
            c25613qMo31819i.mo31810P(-226611281);
            boolean z13 = (i12 & 458752) == 131072;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z13 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C10220a1(1, scrollEffect);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-347674231);
            c25613qMo31819i.mo31810P(-1569240149);
            boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC21222a);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A3 == c26305a) {
                objMo31795A3 = new C7086A0(interfaceC21222a, 6);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a3 = C6966L.m9336a(aVar2, (InterfaceC21233l) objMo31795A3);
            c25613qMo31819i.m31917Y(false);
            j11 = j10;
            int i13 = i12 >> 15;
            m30060e(C3300f.m5179f(C2949E.m4782a(1, j11, C5673w.m8268a(C5589f1.m8193d(interfaceC4280iM9336a3, 1.0f / f14), f10, c8364g, false, C7017y.f23605b, 12), c8364g), c8364g), interfaceC0256a, 1.0f, str, str2, c25613qMo31819i, (i12 & 112) | C13449BR.showDescription | (i13 & 7168) | (i13 & 57344) | 196608);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(true);
            str4 = "EditorialHero";
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final long j12 = j11;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: v7.i
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC0256a interfaceC0256a2 = interfaceC0256a;
                    C20704w c20704w2 = c20704w;
                    String str5 = str2;
                    String str6 = str4;
                    C23701p.m30061f(interfaceC4280i, interfaceC0256a2, f10, f11, j12, scrollEffect, c20704w2, z10, str, str5, str6, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m30062g(final InterfaceC0256a interfaceC0256a, final InterfaceC21222a scrollEffect, final C20704w c20704w, final InterfaceC4280i interfaceC4280i, final String str, final String str2, String str3, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        String str4;
        C19981l.m26525g(scrollEffect, "scrollEffect");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2018458950);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(interfaceC0256a) : c25613qMo31819i.mo31797C(interfaceC0256a) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(scrollEffect) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c20704w) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i12 = i11 | 24576;
        if ((196608 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str2) ? 1048576 : 524288;
        }
        int i13 = i12 | 12582912;
        if ((4793491 & i13) == 4793490 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            str4 = str3;
        } else {
            C7880e c7880eM9359a = C6968N.m9359a(c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8258c = C5662l.m8258c(C1727r.m2953c(interfaceC4280i, c20704w, EnumC23294d.Artwork), new C2097b1(7));
            C19981l.m26525g(interfaceC4280iM8258c, "<this>");
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM8258c, new C0300X(scrollEffect, 11));
            C19981l.m26525g(interfaceC4280iM9336a, "<this>");
            InterfaceC4280i interfaceC4280iM9336a2 = C6966L.m9336a(interfaceC4280iM9336a, new C23293c(0, scrollEffect));
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM9336a2, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8136a = C5540J0.m8136a(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), 0.75f, false);
            c25613qMo31819i.mo31810P(68751766);
            boolean zMo31797C = c25613qMo31819i.mo31797C(c7880eM9359a) | ((i13 & 57344) == 16384);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C6630N(c7880eM9359a, 8);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8257b = C5662l.m8257b(interfaceC4280iM8136a, (InterfaceC21233l) objMo31795A);
            int i14 = ((i13 << 3) & 112) | C13449BR.showDescription;
            int i15 = i13 >> 6;
            m30060e(interfaceC4280iM8257b, interfaceC0256a, 0.75f, str, str2, c25613qMo31819i, i14 | (i15 & 7168) | (i15 & 57344) | (i15 & 458752));
            c25613qMo31819i.m31917Y(true);
            str4 = "EditorialHero";
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final String str5 = str4;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: v7.k
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC0256a interfaceC0256a2 = interfaceC0256a;
                    C20704w c20704w2 = c20704w;
                    String str6 = str2;
                    String str7 = str5;
                    C23701p.m30062g(interfaceC0256a2, scrollEffect, c20704w2, interfaceC4280i, str, str6, str7, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m30063h(final InterfaceC4280i interfaceC4280i, final long j10, final float f10, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1510819711);
        int i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10 | (c25613qMo31819i.mo31816f(j10) ? 32 : 16) | C13449BR.showDescription;
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            f10 = C23686a.f79214a;
            c25613qMo31819i.mo31810P(1072156612);
            boolean z10 = (i11 & 112) == 32;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21233l() { // from class: v7.l
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C5656f drawWithCache = (C5656f) obj;
                        C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                        float density = drawWithCache.getDensity() * f10;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() & 4294967295L));
                        if (density > fIntBitsToFloat) {
                            density = fIntBitsToFloat;
                        }
                        Pair[] pairArr = new Pair[20];
                        for (int i12 = 0; i12 < 20; i12++) {
                            float f11 = i12 / (20 - 1.0f);
                            Float fValueOf = Float.valueOf(f11);
                            long j11 = j10;
                            pairArr[i12] = new Pair(fValueOf, new C7017y(C7017y.m9469b(j11, C23701p.f79281a.getInterpolation(f11) * C7017y.m9471d(j11))));
                        }
                        final C6972S c6972sM9465h = AbstractC7014v.a.m9465h((Pair[]) Arrays.copyOf(pairArr, 20), Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() & 4294967295L)) - density, Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() & 4294967295L)), 8);
                        final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() & 4294967295L)) - density)) & 4294967295L);
                        final long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(density)) & 4294967295L);
                        return drawWithCache.m8253b(new InterfaceC21233l() { // from class: v7.e
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj2) {
                                InterfaceC7568e onDrawBehind = (InterfaceC7568e) obj2;
                                C19981l.m26525g(onDrawBehind, "$this$onDrawBehind");
                                InterfaceC7568e.m10037J1(onDrawBehind, c6972sM9465h, jFloatToRawIntBits, jFloatToRawIntBits2, 0.0f, null, null, 0, 120);
                                return Unit.f64582a;
                            }
                        });
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C0953M.m1662c(C5662l.m8257b(interfaceC4280i, (InterfaceC21233l) objMo31795A), c25613qMo31819i);
        }
        final float f11 = f10;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(j10, f11, i10) { // from class: v7.m

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ long f79276b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ float f79277c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    long j11 = this.f79276b;
                    float f12 = this.f79277c;
                    C23701p.m30063h(this.f79275a, j11, f12, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
