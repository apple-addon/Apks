package p389Sb;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p195J3.C2444A;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5055a;
import p368Rb.C5068n;
import p377S.C5589f1;
import p377S.C5605l;
import p568bc.C9916a;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p888u1.C23401f;
import p920w0.C23984R1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.z3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6189z3 {

    /* JADX INFO: renamed from: Sb.z3$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20869a;

        static {
            int[] iArr = new int[EnumC5826A3.values().length];
            try {
                iArr[EnumC5826A3.PopularityIcon.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5826A3.FavoriteIcon.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC5826A3.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20869a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m8453a(InterfaceC4280i interfaceC4280i, long j10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final InterfaceC4280i interfaceC4280i2;
        final long j11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1470572494);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
            j11 = j10;
        } else {
            int i12 = i11 << 6;
            interfaceC4280i2 = interfaceC4280i;
            j11 = j10;
            C23984R1.m30322c(C23401f.m29694b(R.drawable.list_item_favorite_icon, c25613qMo31819i, 54), null, interfaceC4280i2, j11, c25613qMo31819i, (i12 & 896) | 48 | (i12 & 7168), 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.y3
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C6189z3.m8453a(interfaceC4280i2, j11, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m8454b(InterfaceC4280i interfaceC4280i, long j10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final InterfaceC4280i interfaceC4280i2;
        final long j11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-646469785);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
            j11 = j10;
        } else {
            int i12 = i11 << 6;
            interfaceC4280i2 = interfaceC4280i;
            j11 = j10;
            C23984R1.m30322c(C23401f.m29694b(R.drawable.ic_track_popular, c25613qMo31819i, 54), null, interfaceC4280i2, j11, c25613qMo31819i, (i12 & 896) | 48 | (i12 & 7168), 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.x3
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C6189z3.m8454b(interfaceC4280i2, j11, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:49:0x009b  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:62:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0113  */
    /* JADX WARN: Code duplicated, block: B:65:0x0116  */
    /* JADX WARN: Code duplicated, block: B:66:0x0121  */
    /* JADX WARN: Code duplicated, block: B:68:0x012a  */
    /* JADX WARN: Code duplicated, block: B:69:0x013c  */
    /* JADX WARN: Code duplicated, block: B:73:0x015a  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static final void m8455c(InterfaceC4280i interfaceC4280i, InterfaceC4280i interfaceC4280i2, final EnumC5826A3 spacerIcon, long j10, long j11, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        InterfaceC4280i interfaceC4280i3;
        int i12;
        long jM7354e;
        long j12;
        int i13;
        int i14;
        InterfaceC4280i.a aVar;
        InterfaceC4280i interfaceC4280iM8203n;
        C20956E.a aVar2;
        int i15;
        final InterfaceC4280i interfaceC4280i4;
        final InterfaceC4280i interfaceC4280i5;
        final long j13;
        final long j14;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(spacerIcon, "spacerIcon");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-783972353);
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 = i10 | 6;
            interfaceC4280i3 = interfaceC4280i;
        } else {
            interfaceC4280i3 = interfaceC4280i;
            i12 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i3) ? 4 : 2);
        }
        int i17 = i12 | 48 | (c25613qMo31819i.mo31809O(spacerIcon) ? 256 : 128);
        if ((i11 & 8) == 0) {
            jM7354e = j10;
            int i18 = c25613qMo31819i.mo31816f(jM7354e) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            int i19 = i17 | i18;
            if ((i11 & 16) == 0) {
                j12 = j11;
                if (c25613qMo31819i.mo31816f(j12)) {
                    i13 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                }
                i14 = i19 | i13;
                if ((i14 & 9363) == 9362 || !c25613qMo31819i.mo31820j()) {
                    c25613qMo31819i.m31941z0();
                    if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                        aVar = InterfaceC4280i.a.f14547a;
                        if (i16 != 0) {
                            interfaceC4280i3 = aVar;
                        }
                        interfaceC4280iM8203n = C5589f1.m8203n(aVar, C6161v3.f20773a);
                        if ((i11 & 8) != 0) {
                            jM7354e = C5055a.m7354e(c25613qMo31819i);
                            i14 &= -7169;
                        }
                        if ((i11 & 16) != 0) {
                            j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                            i14 &= -57345;
                        }
                    } else {
                        c25613qMo31819i.mo31803I();
                        if ((i11 & 8) != 0) {
                            i14 &= -7169;
                        }
                        if ((i11 & 16) != 0) {
                            i14 &= -57345;
                        }
                        interfaceC4280iM8203n = interfaceC4280i2;
                    }
                    c25613qMo31819i.m31918Z();
                    InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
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
                    C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                    C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                    i15 = a.f20869a[spacerIcon.ordinal()];
                    if (i15 == 1) {
                        c25613qMo31819i.mo31810P(1876531584);
                        m8454b(interfaceC4280iM8203n, j12, c25613qMo31819i, ((i14 >> 9) & 112) | 6);
                        c25613qMo31819i.m31917Y(false);
                    } else if (i15 == 2) {
                        c25613qMo31819i.mo31810P(1876730852);
                        m8453a(interfaceC4280iM8203n, jM7354e, c25613qMo31819i, ((i14 >> 6) & 112) | 6);
                        c25613qMo31819i.m31917Y(false);
                    } else {
                        if (i15 != 3) {
                            throw C2444A.m3845a(1307457629, c25613qMo31819i, false);
                        }
                        c25613qMo31819i.mo31810P(1876917782);
                        c25613qMo31819i.m31917Y(false);
                    }
                    c25613qMo31819i.m31917Y(true);
                    interfaceC4280i4 = interfaceC4280iM8203n;
                } else {
                    c25613qMo31819i.mo31803I();
                    interfaceC4280i4 = interfaceC4280i2;
                }
                interfaceC4280i5 = interfaceC4280i3;
                j13 = jM7354e;
                j14 = j12;
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p(interfaceC4280i4, spacerIcon, j13, j14, i10, i11) { // from class: Sb.w3

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ InterfaceC4280i f20796b;

                        /* JADX INFO: renamed from: c */
                        public final /* synthetic */ EnumC5826A3 f20797c;

                        /* JADX INFO: renamed from: d */
                        public final /* synthetic */ long f20798d;

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ long f20799e;

                        /* JADX INFO: renamed from: f */
                        public final /* synthetic */ int f20800f;

                        {
                            this.f20800f = i11;
                        }

                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(1);
                            long j15 = this.f20799e;
                            int i20 = this.f20800f;
                            C6189z3.m8455c(this.f20795a, this.f20796b, this.f20797c, this.f20798d, j15, (InterfaceC25604n) obj, iM16738m, i20);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            j12 = j11;
            i13 = C16311C.ROLE_FLAG_EASY_TO_READ;
            i14 = i19 | i13;
            if ((i14 & 9363) == 9362) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    aVar = InterfaceC4280i.a.f14547a;
                    if (i16 != 0) {
                        interfaceC4280i3 = aVar;
                    }
                    interfaceC4280iM8203n = C5589f1.m8203n(aVar, C6161v3.f20773a);
                    if ((i11 & 8) != 0) {
                        jM7354e = C5055a.m7354e(c25613qMo31819i);
                        i14 &= -7169;
                    }
                    if ((i11 & 16) != 0) {
                        j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                        i14 &= -57345;
                    }
                } else {
                    aVar = InterfaceC4280i.a.f14547a;
                    if (i16 != 0) {
                        interfaceC4280i3 = aVar;
                    }
                    interfaceC4280iM8203n = C5589f1.m8203n(aVar, C6161v3.f20773a);
                    if ((i11 & 8) != 0) {
                        jM7354e = C5055a.m7354e(c25613qMo31819i);
                        i14 &= -7169;
                    }
                    if ((i11 & 16) != 0) {
                        j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                        i14 &= -57345;
                    }
                }
                c25613qMo31819i.m31918Z();
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280i3, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d2, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T2, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                i15 = a.f20869a[spacerIcon.ordinal()];
                if (i15 == 1) {
                    c25613qMo31819i.mo31810P(1876531584);
                    m8454b(interfaceC4280iM8203n, j12, c25613qMo31819i, ((i14 >> 9) & 112) | 6);
                    c25613qMo31819i.m31917Y(false);
                } else if (i15 == 2) {
                    c25613qMo31819i.mo31810P(1876730852);
                    m8453a(interfaceC4280iM8203n, jM7354e, c25613qMo31819i, ((i14 >> 6) & 112) | 6);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    if (i15 != 3) {
                        throw C2444A.m3845a(1307457629, c25613qMo31819i, false);
                    }
                    c25613qMo31819i.mo31810P(1876917782);
                    c25613qMo31819i.m31917Y(false);
                }
                c25613qMo31819i.m31917Y(true);
                interfaceC4280i4 = interfaceC4280iM8203n;
            } else {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    aVar = InterfaceC4280i.a.f14547a;
                    if (i16 != 0) {
                        interfaceC4280i3 = aVar;
                    }
                    interfaceC4280iM8203n = C5589f1.m8203n(aVar, C6161v3.f20773a);
                    if ((i11 & 8) != 0) {
                        jM7354e = C5055a.m7354e(c25613qMo31819i);
                        i14 &= -7169;
                    }
                    if ((i11 & 16) != 0) {
                        j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                        i14 &= -57345;
                    }
                } else {
                    aVar = InterfaceC4280i.a.f14547a;
                    if (i16 != 0) {
                        interfaceC4280i3 = aVar;
                    }
                    interfaceC4280iM8203n = C5589f1.m8203n(aVar, C6161v3.f20773a);
                    if ((i11 & 8) != 0) {
                        jM7354e = C5055a.m7354e(c25613qMo31819i);
                        i14 &= -7169;
                    }
                    if ((i11 & 16) != 0) {
                        j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                        i14 &= -57345;
                    }
                }
                c25613qMo31819i.m31918Z();
                InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280i3, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d3, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T3, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode3), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c3, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                i15 = a.f20869a[spacerIcon.ordinal()];
                if (i15 == 1) {
                    c25613qMo31819i.mo31810P(1876531584);
                    m8454b(interfaceC4280iM8203n, j12, c25613qMo31819i, ((i14 >> 9) & 112) | 6);
                    c25613qMo31819i.m31917Y(false);
                } else if (i15 == 2) {
                    c25613qMo31819i.mo31810P(1876730852);
                    m8453a(interfaceC4280iM8203n, jM7354e, c25613qMo31819i, ((i14 >> 6) & 112) | 6);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    if (i15 != 3) {
                        throw C2444A.m3845a(1307457629, c25613qMo31819i, false);
                    }
                    c25613qMo31819i.mo31810P(1876917782);
                    c25613qMo31819i.m31917Y(false);
                }
                c25613qMo31819i.m31917Y(true);
                interfaceC4280i4 = interfaceC4280iM8203n;
            }
            interfaceC4280i5 = interfaceC4280i3;
            j13 = jM7354e;
            j14 = j12;
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p(interfaceC4280i4, spacerIcon, j13, j14, i10, i11) { // from class: Sb.w3

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ InterfaceC4280i f20796b;

                    /* JADX INFO: renamed from: c */
                    public final /* synthetic */ EnumC5826A3 f20797c;

                    /* JADX INFO: renamed from: d */
                    public final /* synthetic */ long f20798d;

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ long f20799e;

                    /* JADX INFO: renamed from: f */
                    public final /* synthetic */ int f20800f;

                    {
                        this.f20800f = i11;
                    }

                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(1);
                        long j15 = this.f20799e;
                        int i20 = this.f20800f;
                        C6189z3.m8455c(this.f20795a, this.f20796b, this.f20797c, this.f20798d, j15, (InterfaceC25604n) obj, iM16738m, i20);
                        return Unit.f64582a;
                    }
                };
            }
        }
        jM7354e = j10;
        int i110 = i17 | i18;
        if ((i11 & 16) == 0) {
            j12 = j11;
            if (c25613qMo31819i.mo31816f(j12)) {
                i13 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            i14 = i110 | i13;
            if ((i14 & 9363) == 9362) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    aVar = InterfaceC4280i.a.f14547a;
                    if (i16 != 0) {
                        interfaceC4280i3 = aVar;
                    }
                    interfaceC4280iM8203n = C5589f1.m8203n(aVar, C6161v3.f20773a);
                    if ((i11 & 8) != 0) {
                        jM7354e = C5055a.m7354e(c25613qMo31819i);
                        i14 &= -7169;
                    }
                    if ((i11 & 16) != 0) {
                        j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                        i14 &= -57345;
                    }
                } else {
                    aVar = InterfaceC4280i.a.f14547a;
                    if (i16 != 0) {
                        interfaceC4280i3 = aVar;
                    }
                    interfaceC4280iM8203n = C5589f1.m8203n(aVar, C6161v3.f20773a);
                    if ((i11 & 8) != 0) {
                        jM7354e = C5055a.m7354e(c25613qMo31819i);
                        i14 &= -7169;
                    }
                    if ((i11 & 16) != 0) {
                        j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                        i14 &= -57345;
                    }
                }
                c25613qMo31819i.m31918Z();
                InterfaceC20508a0 interfaceC20508a0M8225d4 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280i3, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d4, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T4, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode4), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c4, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                i15 = a.f20869a[spacerIcon.ordinal()];
                if (i15 == 1) {
                    c25613qMo31819i.mo31810P(1876531584);
                    m8454b(interfaceC4280iM8203n, j12, c25613qMo31819i, ((i14 >> 9) & 112) | 6);
                    c25613qMo31819i.m31917Y(false);
                } else if (i15 == 2) {
                    c25613qMo31819i.mo31810P(1876730852);
                    m8453a(interfaceC4280iM8203n, jM7354e, c25613qMo31819i, ((i14 >> 6) & 112) | 6);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    if (i15 != 3) {
                        throw C2444A.m3845a(1307457629, c25613qMo31819i, false);
                    }
                    c25613qMo31819i.mo31810P(1876917782);
                    c25613qMo31819i.m31917Y(false);
                }
                c25613qMo31819i.m31917Y(true);
                interfaceC4280i4 = interfaceC4280iM8203n;
            } else {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    aVar = InterfaceC4280i.a.f14547a;
                    if (i16 != 0) {
                        interfaceC4280i3 = aVar;
                    }
                    interfaceC4280iM8203n = C5589f1.m8203n(aVar, C6161v3.f20773a);
                    if ((i11 & 8) != 0) {
                        jM7354e = C5055a.m7354e(c25613qMo31819i);
                        i14 &= -7169;
                    }
                    if ((i11 & 16) != 0) {
                        j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                        i14 &= -57345;
                    }
                } else {
                    aVar = InterfaceC4280i.a.f14547a;
                    if (i16 != 0) {
                        interfaceC4280i3 = aVar;
                    }
                    interfaceC4280iM8203n = C5589f1.m8203n(aVar, C6161v3.f20773a);
                    if ((i11 & 8) != 0) {
                        jM7354e = C5055a.m7354e(c25613qMo31819i);
                        i14 &= -7169;
                    }
                    if ((i11 & 16) != 0) {
                        j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                        i14 &= -57345;
                    }
                }
                c25613qMo31819i.m31918Z();
                InterfaceC20508a0 interfaceC20508a0M8225d5 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode5 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T5 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c5 = C4279h.m6435c(interfaceC4280i3, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d5, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T5, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode5), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c5, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                i15 = a.f20869a[spacerIcon.ordinal()];
                if (i15 == 1) {
                    c25613qMo31819i.mo31810P(1876531584);
                    m8454b(interfaceC4280iM8203n, j12, c25613qMo31819i, ((i14 >> 9) & 112) | 6);
                    c25613qMo31819i.m31917Y(false);
                } else if (i15 == 2) {
                    c25613qMo31819i.mo31810P(1876730852);
                    m8453a(interfaceC4280iM8203n, jM7354e, c25613qMo31819i, ((i14 >> 6) & 112) | 6);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    if (i15 != 3) {
                        throw C2444A.m3845a(1307457629, c25613qMo31819i, false);
                    }
                    c25613qMo31819i.mo31810P(1876917782);
                    c25613qMo31819i.m31917Y(false);
                }
                c25613qMo31819i.m31917Y(true);
                interfaceC4280i4 = interfaceC4280iM8203n;
            }
            interfaceC4280i5 = interfaceC4280i3;
            j13 = jM7354e;
            j14 = j12;
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p(interfaceC4280i4, spacerIcon, j13, j14, i10, i11) { // from class: Sb.w3

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ InterfaceC4280i f20796b;

                    /* JADX INFO: renamed from: c */
                    public final /* synthetic */ EnumC5826A3 f20797c;

                    /* JADX INFO: renamed from: d */
                    public final /* synthetic */ long f20798d;

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ long f20799e;

                    /* JADX INFO: renamed from: f */
                    public final /* synthetic */ int f20800f;

                    {
                        this.f20800f = i11;
                    }

                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(1);
                        long j15 = this.f20799e;
                        int i20 = this.f20800f;
                        C6189z3.m8455c(this.f20795a, this.f20796b, this.f20797c, this.f20798d, j15, (InterfaceC25604n) obj, iM16738m, i20);
                        return Unit.f64582a;
                    }
                };
            }
        }
        j12 = j11;
        i13 = C16311C.ROLE_FLAG_EASY_TO_READ;
        i14 = i110 | i13;
        if ((i14 & 9363) == 9362) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                aVar = InterfaceC4280i.a.f14547a;
                if (i16 != 0) {
                    interfaceC4280i3 = aVar;
                }
                interfaceC4280iM8203n = C5589f1.m8203n(aVar, C6161v3.f20773a);
                if ((i11 & 8) != 0) {
                    jM7354e = C5055a.m7354e(c25613qMo31819i);
                    i14 &= -7169;
                }
                if ((i11 & 16) != 0) {
                    j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                    i14 &= -57345;
                }
            } else {
                aVar = InterfaceC4280i.a.f14547a;
                if (i16 != 0) {
                    interfaceC4280i3 = aVar;
                }
                interfaceC4280iM8203n = C5589f1.m8203n(aVar, C6161v3.f20773a);
                if ((i11 & 8) != 0) {
                    jM7354e = C5055a.m7354e(c25613qMo31819i);
                    i14 &= -7169;
                }
                if ((i11 & 16) != 0) {
                    j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                    i14 &= -57345;
                }
            }
            c25613qMo31819i.m31918Z();
            InterfaceC20508a0 interfaceC20508a0M8225d6 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode6 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T6 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c6 = C4279h.m6435c(interfaceC4280i3, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d6, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T6, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode6), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c6, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            i15 = a.f20869a[spacerIcon.ordinal()];
            if (i15 == 1) {
                c25613qMo31819i.mo31810P(1876531584);
                m8454b(interfaceC4280iM8203n, j12, c25613qMo31819i, ((i14 >> 9) & 112) | 6);
                c25613qMo31819i.m31917Y(false);
            } else if (i15 == 2) {
                c25613qMo31819i.mo31810P(1876730852);
                m8453a(interfaceC4280iM8203n, jM7354e, c25613qMo31819i, ((i14 >> 6) & 112) | 6);
                c25613qMo31819i.m31917Y(false);
            } else {
                if (i15 != 3) {
                    throw C2444A.m3845a(1307457629, c25613qMo31819i, false);
                }
                c25613qMo31819i.mo31810P(1876917782);
                c25613qMo31819i.m31917Y(false);
            }
            c25613qMo31819i.m31917Y(true);
            interfaceC4280i4 = interfaceC4280iM8203n;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                aVar = InterfaceC4280i.a.f14547a;
                if (i16 != 0) {
                    interfaceC4280i3 = aVar;
                }
                interfaceC4280iM8203n = C5589f1.m8203n(aVar, C6161v3.f20773a);
                if ((i11 & 8) != 0) {
                    jM7354e = C5055a.m7354e(c25613qMo31819i);
                    i14 &= -7169;
                }
                if ((i11 & 16) != 0) {
                    j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                    i14 &= -57345;
                }
            } else {
                aVar = InterfaceC4280i.a.f14547a;
                if (i16 != 0) {
                    interfaceC4280i3 = aVar;
                }
                interfaceC4280iM8203n = C5589f1.m8203n(aVar, C6161v3.f20773a);
                if ((i11 & 8) != 0) {
                    jM7354e = C5055a.m7354e(c25613qMo31819i);
                    i14 &= -7169;
                }
                if ((i11 & 16) != 0) {
                    j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                    i14 &= -57345;
                }
            }
            c25613qMo31819i.m31918Z();
            InterfaceC20508a0 interfaceC20508a0M8225d7 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode7 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T7 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c7 = C4279h.m6435c(interfaceC4280i3, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d7, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T7, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode7), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c7, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            i15 = a.f20869a[spacerIcon.ordinal()];
            if (i15 == 1) {
                c25613qMo31819i.mo31810P(1876531584);
                m8454b(interfaceC4280iM8203n, j12, c25613qMo31819i, ((i14 >> 9) & 112) | 6);
                c25613qMo31819i.m31917Y(false);
            } else if (i15 == 2) {
                c25613qMo31819i.mo31810P(1876730852);
                m8453a(interfaceC4280iM8203n, jM7354e, c25613qMo31819i, ((i14 >> 6) & 112) | 6);
                c25613qMo31819i.m31917Y(false);
            } else {
                if (i15 != 3) {
                    throw C2444A.m3845a(1307457629, c25613qMo31819i, false);
                }
                c25613qMo31819i.mo31810P(1876917782);
                c25613qMo31819i.m31917Y(false);
            }
            c25613qMo31819i.m31917Y(true);
            interfaceC4280i4 = interfaceC4280iM8203n;
        }
        interfaceC4280i5 = interfaceC4280i3;
        j13 = jM7354e;
        j14 = j12;
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(interfaceC4280i4, spacerIcon, j13, j14, i10, i11) { // from class: Sb.w3

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC4280i f20796b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ EnumC5826A3 f20797c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ long f20798d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ long f20799e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ int f20800f;

                {
                    this.f20800f = i11;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    long j15 = this.f20799e;
                    int i20 = this.f20800f;
                    C6189z3.m8455c(this.f20795a, this.f20796b, this.f20797c, this.f20798d, j15, (InterfaceC25604n) obj, iM16738m, i20);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final EnumC5826A3 m8456d(boolean z10, boolean z11) {
        if (z10 || z11) {
            return z11 ? EnumC5826A3.FavoriteIcon : EnumC5826A3.PopularityIcon;
        }
        return EnumC5826A3.None;
    }
}
