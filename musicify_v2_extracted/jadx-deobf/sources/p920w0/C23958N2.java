package p920w0;

import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11327J;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mli.C13360i;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.settings2.fragment.C14978z;
import com.apple.mediaservices.amskit.ageassurance.C15762a;
import com.apple.mediaservices.amsuikit.pageview.C16022d;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p025B3.C0236h;
import p034Bc.C0348a;
import p053C9.C0595k;
import p151H0.C1852h;
import p151H0.C1853i;
import p152H1.C1878n;
import p170I.C2044B0;
import p170I.C2098c;
import p170I.C2104e;
import p170I.C2110g;
import p234L0.C3411d;
import p234L0.C3428u;
import p279N5.C3886h0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p293O.C4195a0;
import p293O.C4235n1;
import p293O.EnumC4150D0;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p295O1.InterfaceC4289c;
import p377S.C5543L;
import p377S.C5589f1;
import p377S.C5620q;
import p377S.C5646y1;
import p389Sb.C6121p5;
import p429Ua.C6679D;
import p438V0.C6966L;
import p438V0.C7009q;
import p438V0.InterfaceC6967M;
import p438V0.InterfaceC6991f0;
import p457W.C7340n;
import p457W.C7352t;
import p478X0.InterfaceC7568e;
import p558b0.C9730w1;
import p663h1.C18866f;
import p663h1.InterfaceC18861a;
import p683i1.C19051M;
import p683i1.InterfaceC19043E;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p902ui.C23539j;
import p921w1.C24281v;
import p941x0.C24825n;
import p941x0.C24839u;
import p941x0.C24841v;
import p963y0.C25233L;
import p963y0.EnumC25222A;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.N2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23958N2 {

    /* JADX INFO: renamed from: a */
    public static final float f80208a = 48;

    /* JADX INFO: renamed from: b */
    public static final float f80209b = 24;

    /* JADX INFO: renamed from: c */
    public static final long f80210c = C7009q.m9456a(0.5f, 0.0f);

    /* JADX INFO: renamed from: w0.N2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21222a<Unit> f80211a;

        public a(InterfaceC21222a<Unit> interfaceC21222a) {
            this.f80211a = interfaceC21222a;
        }

        @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
        public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
            Object objM6399e = C4235n1.m6399e(interfaceC19043E, null, null, new C0595k(this.f80211a, 14), continuation, 7);
            return objM6399e == EnumC18475a.COROUTINE_SUSPENDED ? objM6399e : Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: w0.N2$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f80212a;

        static {
            int[] iArr = new int[EnumC24162o4.values().length];
            try {
                iArr[EnumC24162o4.Hidden.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC24162o4.PartiallyExpanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC24162o4.Expanded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f80212a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0144 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0146  */
    /* JADX WARN: Code duplicated, block: B:104:0x014f  */
    /* JADX WARN: Code duplicated, block: B:107:0x015e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0171  */
    /* JADX WARN: Code duplicated, block: B:111:0x0179  */
    /* JADX WARN: Code duplicated, block: B:113:0x017e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0181  */
    /* JADX WARN: Code duplicated, block: B:118:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:120:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:126:0x01dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:132:0x0206  */
    /* JADX WARN: Code duplicated, block: B:135:0x0214  */
    /* JADX WARN: Code duplicated, block: B:137:0x021a  */
    /* JADX WARN: Code duplicated, block: B:143:0x022e  */
    /* JADX WARN: Code duplicated, block: B:144:0x0231  */
    /* JADX WARN: Code duplicated, block: B:147:0x023c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x023e  */
    /* JADX WARN: Code duplicated, block: B:151:0x0252  */
    /* JADX WARN: Code duplicated, block: B:153:0x0258  */
    /* JADX WARN: Code duplicated, block: B:157:0x0262 A[PHI: r34
      0x0262: PHI (r34v5 oi.p) = (r34v2 oi.p), (r34v6 oi.p) binds: [B:156:0x0260, B:154:0x025b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:158:0x0265  */
    /* JADX WARN: Code duplicated, block: B:161:0x026b  */
    /* JADX WARN: Code duplicated, block: B:162:0x026e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0276 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:168:0x027c  */
    /* JADX WARN: Code duplicated, block: B:171:0x028e  */
    /* JADX WARN: Code duplicated, block: B:174:0x029e  */
    /* JADX WARN: Code duplicated, block: B:176:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:180:0x02ae A[PHI: r16
      0x02ae: PHI (r16v14 int) = (r16v11 int), (r16v16 int) binds: [B:179:0x02ac, B:177:0x02a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:181:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:184:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:185:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:188:0x02ca A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:189:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:192:0x0324  */
    /* JADX WARN: Code duplicated, block: B:194:0x0330  */
    /* JADX WARN: Code duplicated, block: B:196:0x0336  */
    /* JADX WARN: Code duplicated, block: B:202:0x0345  */
    /* JADX WARN: Code duplicated, block: B:204:0x0349  */
    /* JADX WARN: Code duplicated, block: B:206:0x035c  */
    /* JADX WARN: Code duplicated, block: B:208:0x0379  */
    /* JADX WARN: Code duplicated, block: B:211:0x0395  */
    /* JADX WARN: Code duplicated, block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:60:0x00af  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:85:0x0101  */
    /* JADX WARN: Code duplicated, block: B:87:0x0114  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m30303a(final InterfaceC21222a interfaceC21222a, InterfaceC4280i interfaceC4280i, C24154n4 c24154n4, float f10, boolean z10, InterfaceC6991f0 interfaceC6991f0, long j10, long j11, float f11, long j12, InterfaceC21237p interfaceC21237p, C24224x2 c24224x2, C23965O2 c23965o2, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10, final int i11, final int i12) {
        int i13;
        InterfaceC4280i interfaceC4280i2;
        int i14;
        InterfaceC6991f0 interfaceC6991f0M30368b;
        long jM30426e;
        int i15;
        int i16;
        int i17;
        int i18;
        InterfaceC21237p interfaceC21237p2;
        int i19;
        int i20;
        int i21;
        boolean z11;
        final float f12;
        final boolean z12;
        final C23965O2 c23965o3;
        final InterfaceC4280i interfaceC4280i3;
        final InterfaceC6991f0 interfaceC6991f1;
        final long j13;
        final float f13;
        final long j14;
        final C24224x2 c24224x3;
        final InterfaceC21237p interfaceC21237p3;
        final long j15;
        C25613q c25613q;
        C25550S0 c25550s0M31919a0;
        long jM30423b;
        int i22;
        long jM30259b;
        int i23;
        InterfaceC21237p interfaceC21237p4;
        boolean z13;
        float f14;
        int i24;
        C23965O2 c23965o4;
        float f15;
        C24224x2 c24224x4;
        long j16;
        InterfaceC6991f0 interfaceC6991f2;
        Object objM30346b;
        Object objM30346b2;
        Object objM30346b3;
        int i25;
        boolean z14;
        Object objMo31795A;
        Object obj;
        final C24154n4 c24154n5;
        Object objMo31795A2;
        final InterfaceC4052G interfaceC4052G;
        int i26;
        int i27;
        int i28;
        Object objMo31795A3;
        InterfaceC21237p interfaceC21237p5;
        int i29;
        int i30;
        int i31;
        Object objMo31795A4;
        Object objMo31795A5;
        final C2098c c2098c;
        int i32;
        boolean z15;
        boolean z16;
        boolean z17;
        Object objMo31795A6;
        int i33;
        int i34;
        C25613q c25613q2;
        boolean z18;
        Object objMo31795A7;
        int i35;
        int i36;
        final C24154n4 c24154n6 = c24154n4;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1904798512);
        if ((i10 & 6) == 0) {
            i13 = (c25613qMo31819i.mo31797C(interfaceC21222a) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i37 = i12 & 2;
        if (i37 == 0) {
            if ((i10 & 48) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i13 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 32 : 16;
            }
            if ((i10 & C13449BR.showDescription) == 0) {
                if (c25613qMo31819i.mo31809O(c24154n6)) {
                    i36 = 256;
                } else {
                    i36 = 128;
                }
                i13 |= i36;
            }
            i14 = i13 | 27648;
            if ((196608 & i10) == 0) {
                if ((i12 & 32) == 0) {
                    interfaceC6991f0M30368b = interfaceC6991f0;
                    if (c25613qMo31819i.mo31809O(interfaceC6991f0M30368b)) {
                        i35 = 131072;
                    }
                    i14 |= i35;
                } else {
                    interfaceC6991f0M30368b = interfaceC6991f0;
                }
                i35 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                i14 |= i35;
            } else {
                interfaceC6991f0M30368b = interfaceC6991f0;
            }
            if ((1572864 & i10) == 0) {
                if ((i12 & 64) == 0) {
                    jM30426e = j10;
                    int i38 = c25613qMo31819i.mo31816f(jM30426e) ? 1048576 : 524288;
                    i14 |= i38;
                } else {
                    jM30426e = j10;
                }
                i14 |= i38;
            } else {
                jM30426e = j10;
            }
            if ((i10 & 12582912) == 0) {
                i14 |= 4194304;
            }
            i15 = i14 | 100663296;
            if ((i10 & C16311C.ENCODING_PCM_32BIT) == 0) {
                if ((i12 & 512) == 0) {
                    i16 = 1;
                    int i39 = c25613qMo31819i.mo31816f(j12) ? 536870912 : 268435456;
                    i15 |= i39;
                } else {
                    i16 = 1;
                }
                i15 |= i39;
            } else {
                i16 = 1;
            }
            i17 = i16;
            i18 = i12 & 1024;
            if (i18 != 0) {
                interfaceC21237p2 = interfaceC21237p;
                if ((i11 & 6) == 0) {
                    if (c25613qMo31819i.mo31797C(interfaceC21237p2)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i21 = i11 | i20;
                } else {
                    i19 = i11;
                }
                int i40 = i19 | C13449BR.sidePadding;
                if ((i15 & 306783379) == 306783378 || (i40 & 1171) != 1170) {
                    z11 = i17;
                } else {
                    z11 = 0;
                }
                if (c25613qMo31819i.mo31829s(i15 & 1, z11)) {
                    c25613qMo31819i.m31941z0();
                    if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                        if (i37 != 0) {
                            interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                        }
                        float f16 = C23864A.f79702c;
                        if ((i12 & 32) != 0) {
                            C23864A c23864a = C23864A.f79700a;
                            i15 &= -458753;
                            interfaceC6991f0M30368b = C24074d4.m30368b(C25233L.f86154b, c25613qMo31819i);
                        }
                        if ((i12 & 64) != 0) {
                            C23864A c23864a2 = C23864A.f79700a;
                            jM30426e = C24173q0.m30426e(C25233L.f86153a, c25613qMo31819i);
                            i15 &= -3670017;
                        }
                        jM30423b = C24173q0.m30423b(jM30426e, c25613qMo31819i);
                        i22 = (-29360129) & i15;
                        float f17 = 0;
                        if ((i12 & 512) != 0) {
                            C23864A c23864a3 = C23864A.f79700a;
                            jM30259b = C23864A.m30259b(c25613qMo31819i);
                            i23 = (-1908408321) & i15;
                        } else {
                            jM30259b = j12;
                            i23 = i22;
                        }
                        if (i18 != 0) {
                            interfaceC21237p4 = C24180r0.f81480a;
                        } else {
                            interfaceC21237p4 = interfaceC21237p2;
                        }
                        C24224x2 c24224x5 = C24224x2.f81783a;
                        z13 = i17;
                        f14 = f17;
                        i24 = i23;
                        c23965o4 = new C23965O2(0);
                        InterfaceC6991f0 interfaceC6991f3 = interfaceC6991f0M30368b;
                        f15 = f16;
                        c24224x4 = c24224x5;
                        j16 = jM30426e;
                        interfaceC6991f2 = interfaceC6991f3;
                    } else {
                        c25613qMo31819i.mo31803I();
                        if ((i12 & 32) != 0) {
                            i15 &= -458753;
                        }
                        if ((i12 & 64) != 0) {
                            i15 &= -3670017;
                        }
                        int i41 = i15 & (-29360129);
                        if ((i12 & 512) != 0) {
                            i41 = i15 & (-1908408321);
                        }
                        z13 = z10;
                        jM30423b = j11;
                        f14 = f11;
                        jM30259b = j12;
                        c23965o4 = c23965o2;
                        i24 = i41;
                        interfaceC21237p4 = interfaceC21237p2;
                        j16 = jM30426e;
                        c24224x4 = c24224x2;
                        interfaceC6991f2 = interfaceC6991f0M30368b;
                        f15 = f10;
                    }
                    c25613qMo31819i.m31918Z();
                    EnumC25222A enumC25222A = EnumC25222A.DefaultSpatial;
                    objM30346b = C24006U2.m30346b(enumC25222A, c25613qMo31819i);
                    objM30346b2 = C24006U2.m30346b(enumC25222A, c25613qMo31819i);
                    C24224x2 c24224x6 = c24224x4;
                    objM30346b3 = C24006U2.m30346b(EnumC25222A.FastEffects, c25613qMo31819i);
                    i25 = (i24 & 896) ^ C13449BR.showDescription;
                    C23965O2 c23965o5 = c23965o4;
                    z14 = (((((i25 > 256 || !c25613qMo31819i.mo31809O(c24154n6)) && (i24 & C13449BR.showDescription) != 256) ? 0 : i17) | (c25613qMo31819i.mo31797C(objM30346b2) ? 1 : 0)) == true ? 1 : 0) | (c25613qMo31819i.mo31797C(objM30346b3) ? 1 : 0) | (c25613qMo31819i.mo31797C(objM30346b) ? 1 : 0);
                    objMo31795A = c25613qMo31819i.mo31795A();
                    obj = InterfaceC25604n.a.f87992a;
                    if (!z14 || objMo31795A == obj) {
                        objMo31795A = new C13360i(c24154n4, objM30346b2, objM30346b3, objM30346b, 1);
                        c24154n5 = c24154n4;
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        c24154n5 = c24154n4;
                    }
                    C25549S c25549s = C25555V.f87862a;
                    c25613qMo31819i.mo31798D((InterfaceC21222a) objMo31795A);
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (objMo31795A2 == obj) {
                        objMo31795A2 = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
                    }
                    interfaceC4052G = (InterfaceC4052G) objMo31795A2;
                    int i42 = (((i25 > 256 || !c25613qMo31819i.mo31809O(c24154n5)) && (i24 & C13449BR.showDescription) != 256) ? 0 : i17) | (c25613qMo31819i.mo31797C(interfaceC4052G) ? 1 : 0);
                    i26 = i24 & 14;
                    if (i26 == 4) {
                        i27 = i17;
                    } else {
                        i27 = 0;
                    }
                    i28 = i42 | i27;
                    objMo31795A3 = c25613qMo31819i.mo31795A();
                    if (i28 == 0 || objMo31795A3 == obj) {
                        objMo31795A3 = new InterfaceC21222a() { // from class: w0.u2
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                C24154n4 c24154n7 = c24154n5;
                                if (c24154n7.f81236d.f84559d.invoke(EnumC24162o4.Hidden).booleanValue()) {
                                    C4101g.m6221c(interfaceC4052G, null, null, new C23888D2(c24154n7, null), 3).mo6129G(new C14978z(c24154n7, 2, interfaceC21222a));
                                }
                                return Unit.f64582a;
                            }
                        };
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    }
                    InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A3;
                    boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC4052G);
                    if (i25 > 256 || !c25613qMo31819i.mo31809O(c24154n5)) {
                        interfaceC21237p5 = interfaceC21237p4;
                        if ((i24 & C13449BR.showDescription) != 256) {
                            i29 = 0;
                        }
                        int i43 = (zMo31797C ? 1 : 0) | i29;
                        if (i26 == 4) {
                            i30 = i17;
                        } else {
                            i30 = 0;
                        }
                        i31 = i43 | i30;
                        objMo31795A4 = c25613qMo31819i.mo31795A();
                        if (i31 == 0 || objMo31795A4 == obj) {
                            objMo31795A4 = new C9730w1(interfaceC4052G, c24154n5, interfaceC21222a, i17);
                            c25613qMo31819i.mo31830t(objMo31795A4);
                        }
                        InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A4;
                        objMo31795A5 = c25613qMo31819i.mo31795A();
                        if (objMo31795A5 == obj) {
                            objMo31795A5 = C2104e.m3484a(0.0f);
                            c25613qMo31819i.mo31830t(objMo31795A5);
                        }
                        c2098c = (C2098c) objMo31795A5;
                        if (i25 > 256 || !c25613qMo31819i.mo31809O(c24154n5)) {
                            i32 = i25;
                            if ((i24 & C13449BR.showDescription) != 256) {
                                z15 = false;
                            }
                            boolean zMo31797C2 = z15 | c25613qMo31819i.mo31797C(interfaceC4052G) | c25613qMo31819i.mo31797C(c2098c);
                            if (i26 == 4) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            z17 = zMo31797C2 | z16;
                            objMo31795A6 = c25613qMo31819i.mo31795A();
                            if (z17 || objMo31795A6 == obj) {
                                objMo31795A6 = new InterfaceC21222a() { // from class: w0.v2
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // p803oi.InterfaceC21222a
                                    public final Object invoke() {
                                        C24154n4 c24154n7 = c24154n5;
                                        EnumC24162o4 enumC24162o4 = (EnumC24162o4) c24154n7.f81236d.f84562g.getValue();
                                        EnumC24162o4 enumC24162o5 = EnumC24162o4.Expanded;
                                        InterfaceC4052G interfaceC4052G2 = interfaceC4052G;
                                        if (enumC24162o4 == enumC24162o5 && c24154n7.f81236d.m30891e().mo30881f(EnumC24162o4.PartiallyExpanded)) {
                                            C4101g.m6221c(interfaceC4052G2, null, null, new C24231y2(c2098c, null), 3);
                                            C4101g.m6221c(interfaceC4052G2, null, null, new C24238z2(c24154n7, null), 3);
                                        } else {
                                            C4101g.m6221c(interfaceC4052G2, null, null, new C23867A2(c24154n7, null), 3).mo6129G(new C15762a(1, interfaceC21222a));
                                        }
                                        return Unit.f64582a;
                                    }
                                };
                                c25613qMo31819i.mo31830t(objMo31795A6);
                            }
                            InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A6;
                            C24154n4 c24154n7 = c24154n5;
                            i33 = i24;
                            i34 = i32;
                            long j17 = jM30423b;
                            InterfaceC21237p interfaceC21237p6 = interfaceC21237p5;
                            c25613q2 = c25613qMo31819i;
                            long j18 = j16;
                            long j19 = jM30259b;
                            C23874B2 c23874b2 = new C23874B2(j19, interfaceC21222a2, c24154n7, c23965o5, c2098c, interfaceC4052G, interfaceC21233l, interfaceC4280i2, f15, z13, interfaceC6991f2, j18, j17, f14, interfaceC21237p6, c24224x6, c1852h);
                            c24154n6 = c24154n7;
                            C23992S2.m30323a(interfaceC21222a3, j17, c23965o5, c2098c, C1853i.m3073c(1010026864, true, c23874b2, c25613q2), c25613q2, 29056);
                            if (c24154n6.f81236d.m30891e().mo30881f(EnumC24162o4.Expanded)) {
                                c25613q2.mo31810P(748459762);
                                z18 = (i34 <= 256 && c25613q2.mo31809O(c24154n6)) || (i33 & C13449BR.showDescription) == 256;
                                objMo31795A7 = c25613q2.mo31795A();
                                if (z18 || objMo31795A7 == obj) {
                                    objMo31795A7 = new C23881C2(c24154n6, null);
                                    c25613q2.mo31830t(objMo31795A7);
                                }
                                C25555V.m31754g(c24154n6, (InterfaceC21237p) objMo31795A7, c25613q2);
                                c25613q2.m31917Y(false);
                            } else {
                                c25613q2.mo31810P(748521266);
                                c25613q2.m31917Y(false);
                            }
                            c23965o3 = c23965o5;
                            j13 = j18;
                            interfaceC4280i3 = interfaceC4280i2;
                            f12 = f15;
                            z12 = z13;
                            interfaceC6991f1 = interfaceC6991f2;
                            j15 = j17;
                            f13 = f14;
                            interfaceC21237p3 = interfaceC21237p6;
                            c24224x3 = c24224x6;
                            j14 = j19;
                            c25613q = c25613q2;
                        } else {
                            i32 = i25;
                        }
                        z15 = true;
                        boolean zMo31797C3 = z15 | c25613qMo31819i.mo31797C(interfaceC4052G) | c25613qMo31819i.mo31797C(c2098c);
                        if (i26 == 4) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        z17 = zMo31797C3 | z16;
                        objMo31795A6 = c25613qMo31819i.mo31795A();
                        if (z17) {
                            objMo31795A6 = new InterfaceC21222a() { // from class: w0.v2
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // p803oi.InterfaceC21222a
                                public final Object invoke() {
                                    C24154n4 c24154n8 = c24154n5;
                                    EnumC24162o4 enumC24162o4 = (EnumC24162o4) c24154n8.f81236d.f84562g.getValue();
                                    EnumC24162o4 enumC24162o5 = EnumC24162o4.Expanded;
                                    InterfaceC4052G interfaceC4052G2 = interfaceC4052G;
                                    if (enumC24162o4 == enumC24162o5 && c24154n8.f81236d.m30891e().mo30881f(EnumC24162o4.PartiallyExpanded)) {
                                        C4101g.m6221c(interfaceC4052G2, null, null, new C24231y2(c2098c, null), 3);
                                        C4101g.m6221c(interfaceC4052G2, null, null, new C24238z2(c24154n8, null), 3);
                                    } else {
                                        C4101g.m6221c(interfaceC4052G2, null, null, new C23867A2(c24154n8, null), 3).mo6129G(new C15762a(1, interfaceC21222a));
                                    }
                                    return Unit.f64582a;
                                }
                            };
                            c25613qMo31819i.mo31830t(objMo31795A6);
                        } else {
                            objMo31795A6 = new InterfaceC21222a() { // from class: w0.v2
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // p803oi.InterfaceC21222a
                                public final Object invoke() {
                                    C24154n4 c24154n8 = c24154n5;
                                    EnumC24162o4 enumC24162o4 = (EnumC24162o4) c24154n8.f81236d.f84562g.getValue();
                                    EnumC24162o4 enumC24162o5 = EnumC24162o4.Expanded;
                                    InterfaceC4052G interfaceC4052G2 = interfaceC4052G;
                                    if (enumC24162o4 == enumC24162o5 && c24154n8.f81236d.m30891e().mo30881f(EnumC24162o4.PartiallyExpanded)) {
                                        C4101g.m6221c(interfaceC4052G2, null, null, new C24231y2(c2098c, null), 3);
                                        C4101g.m6221c(interfaceC4052G2, null, null, new C24238z2(c24154n8, null), 3);
                                    } else {
                                        C4101g.m6221c(interfaceC4052G2, null, null, new C23867A2(c24154n8, null), 3).mo6129G(new C15762a(1, interfaceC21222a));
                                    }
                                    return Unit.f64582a;
                                }
                            };
                            c25613qMo31819i.mo31830t(objMo31795A6);
                        }
                        InterfaceC21222a interfaceC21222a4 = (InterfaceC21222a) objMo31795A6;
                        C24154n4 c24154n8 = c24154n5;
                        i33 = i24;
                        i34 = i32;
                        long j110 = jM30423b;
                        InterfaceC21237p interfaceC21237p7 = interfaceC21237p5;
                        c25613q2 = c25613qMo31819i;
                        long j111 = j16;
                        long j112 = jM30259b;
                        C23874B2 c23874b3 = new C23874B2(j112, interfaceC21222a2, c24154n8, c23965o5, c2098c, interfaceC4052G, interfaceC21233l, interfaceC4280i2, f15, z13, interfaceC6991f2, j111, j110, f14, interfaceC21237p7, c24224x6, c1852h);
                        c24154n6 = c24154n8;
                        C23992S2.m30323a(interfaceC21222a4, j110, c23965o5, c2098c, C1853i.m3073c(1010026864, true, c23874b3, c25613q2), c25613q2, 29056);
                        if (c24154n6.f81236d.m30891e().mo30881f(EnumC24162o4.Expanded)) {
                            c25613q2.mo31810P(748459762);
                            if (i34 <= 256) {
                            }
                            objMo31795A7 = c25613q2.mo31795A();
                            if (z18) {
                                objMo31795A7 = new C23881C2(c24154n6, null);
                                c25613q2.mo31830t(objMo31795A7);
                            } else {
                                objMo31795A7 = new C23881C2(c24154n6, null);
                                c25613q2.mo31830t(objMo31795A7);
                            }
                            C25555V.m31754g(c24154n6, (InterfaceC21237p) objMo31795A7, c25613q2);
                            c25613q2.m31917Y(false);
                        } else {
                            c25613q2.mo31810P(748521266);
                            c25613q2.m31917Y(false);
                        }
                        c23965o3 = c23965o5;
                        j13 = j111;
                        interfaceC4280i3 = interfaceC4280i2;
                        f12 = f15;
                        z12 = z13;
                        interfaceC6991f1 = interfaceC6991f2;
                        j15 = j110;
                        f13 = f14;
                        interfaceC21237p3 = interfaceC21237p7;
                        c24224x3 = c24224x6;
                        j14 = j112;
                        c25613q = c25613q2;
                    } else {
                        interfaceC21237p5 = interfaceC21237p4;
                    }
                    i29 = i17;
                    int i44 = (zMo31797C ? 1 : 0) | i29;
                    if (i26 == 4) {
                        i30 = i17;
                    } else {
                        i30 = 0;
                    }
                    i31 = i44 | i30;
                    objMo31795A4 = c25613qMo31819i.mo31795A();
                    if (i31 == 0) {
                        objMo31795A4 = new C9730w1(interfaceC4052G, c24154n5, interfaceC21222a, i17);
                        c25613qMo31819i.mo31830t(objMo31795A4);
                    } else {
                        objMo31795A4 = new C9730w1(interfaceC4052G, c24154n5, interfaceC21222a, i17);
                        c25613qMo31819i.mo31830t(objMo31795A4);
                    }
                    InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objMo31795A4;
                    objMo31795A5 = c25613qMo31819i.mo31795A();
                    if (objMo31795A5 == obj) {
                        objMo31795A5 = C2104e.m3484a(0.0f);
                        c25613qMo31819i.mo31830t(objMo31795A5);
                    }
                    c2098c = (C2098c) objMo31795A5;
                    if (i25 > 256) {
                        i32 = i25;
                        if ((i24 & C13449BR.showDescription) != 256) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    } else {
                        i32 = i25;
                        if ((i24 & C13449BR.showDescription) != 256) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    }
                    boolean zMo31797C4 = z15 | c25613qMo31819i.mo31797C(interfaceC4052G) | c25613qMo31819i.mo31797C(c2098c);
                    if (i26 == 4) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    z17 = zMo31797C4 | z16;
                    objMo31795A6 = c25613qMo31819i.mo31795A();
                    if (z17) {
                        objMo31795A6 = new InterfaceC21222a() { // from class: w0.v2
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                C24154n4 c24154n9 = c24154n5;
                                EnumC24162o4 enumC24162o4 = (EnumC24162o4) c24154n9.f81236d.f84562g.getValue();
                                EnumC24162o4 enumC24162o5 = EnumC24162o4.Expanded;
                                InterfaceC4052G interfaceC4052G2 = interfaceC4052G;
                                if (enumC24162o4 == enumC24162o5 && c24154n9.f81236d.m30891e().mo30881f(EnumC24162o4.PartiallyExpanded)) {
                                    C4101g.m6221c(interfaceC4052G2, null, null, new C24231y2(c2098c, null), 3);
                                    C4101g.m6221c(interfaceC4052G2, null, null, new C24238z2(c24154n9, null), 3);
                                } else {
                                    C4101g.m6221c(interfaceC4052G2, null, null, new C23867A2(c24154n9, null), 3).mo6129G(new C15762a(1, interfaceC21222a));
                                }
                                return Unit.f64582a;
                            }
                        };
                        c25613qMo31819i.mo31830t(objMo31795A6);
                    } else {
                        objMo31795A6 = new InterfaceC21222a() { // from class: w0.v2
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                C24154n4 c24154n9 = c24154n5;
                                EnumC24162o4 enumC24162o4 = (EnumC24162o4) c24154n9.f81236d.f84562g.getValue();
                                EnumC24162o4 enumC24162o5 = EnumC24162o4.Expanded;
                                InterfaceC4052G interfaceC4052G2 = interfaceC4052G;
                                if (enumC24162o4 == enumC24162o5 && c24154n9.f81236d.m30891e().mo30881f(EnumC24162o4.PartiallyExpanded)) {
                                    C4101g.m6221c(interfaceC4052G2, null, null, new C24231y2(c2098c, null), 3);
                                    C4101g.m6221c(interfaceC4052G2, null, null, new C24238z2(c24154n9, null), 3);
                                } else {
                                    C4101g.m6221c(interfaceC4052G2, null, null, new C23867A2(c24154n9, null), 3).mo6129G(new C15762a(1, interfaceC21222a));
                                }
                                return Unit.f64582a;
                            }
                        };
                        c25613qMo31819i.mo31830t(objMo31795A6);
                    }
                    InterfaceC21222a interfaceC21222a5 = (InterfaceC21222a) objMo31795A6;
                    C24154n4 c24154n9 = c24154n5;
                    i33 = i24;
                    i34 = i32;
                    long j113 = jM30423b;
                    InterfaceC21237p interfaceC21237p8 = interfaceC21237p5;
                    c25613q2 = c25613qMo31819i;
                    long j114 = j16;
                    long j115 = jM30259b;
                    C23874B2 c23874b4 = new C23874B2(j115, interfaceC21222a2, c24154n9, c23965o5, c2098c, interfaceC4052G, interfaceC21233l2, interfaceC4280i2, f15, z13, interfaceC6991f2, j114, j113, f14, interfaceC21237p8, c24224x6, c1852h);
                    c24154n6 = c24154n9;
                    C23992S2.m30323a(interfaceC21222a5, j113, c23965o5, c2098c, C1853i.m3073c(1010026864, true, c23874b4, c25613q2), c25613q2, 29056);
                    if (c24154n6.f81236d.m30891e().mo30881f(EnumC24162o4.Expanded)) {
                        c25613q2.mo31810P(748459762);
                        if (i34 <= 256) {
                        }
                        objMo31795A7 = c25613q2.mo31795A();
                        if (z18) {
                            objMo31795A7 = new C23881C2(c24154n6, null);
                            c25613q2.mo31830t(objMo31795A7);
                        } else {
                            objMo31795A7 = new C23881C2(c24154n6, null);
                            c25613q2.mo31830t(objMo31795A7);
                        }
                        C25555V.m31754g(c24154n6, (InterfaceC21237p) objMo31795A7, c25613q2);
                        c25613q2.m31917Y(false);
                    } else {
                        c25613q2.mo31810P(748521266);
                        c25613q2.m31917Y(false);
                    }
                    c23965o3 = c23965o5;
                    j13 = j114;
                    interfaceC4280i3 = interfaceC4280i2;
                    f12 = f15;
                    z12 = z13;
                    interfaceC6991f1 = interfaceC6991f2;
                    j15 = j113;
                    f13 = f14;
                    interfaceC21237p3 = interfaceC21237p8;
                    c24224x3 = c24224x6;
                    j14 = j115;
                    c25613q = c25613q2;
                } else {
                    C25613q c25613q3 = c25613qMo31819i;
                    c25613q3.mo31803I();
                    f12 = f10;
                    z12 = z10;
                    c23965o3 = c23965o2;
                    interfaceC4280i3 = interfaceC4280i2;
                    interfaceC6991f1 = interfaceC6991f0M30368b;
                    j13 = jM30426e;
                    f13 = f11;
                    j14 = j12;
                    c24224x3 = c24224x2;
                    interfaceC21237p3 = interfaceC21237p2;
                    j15 = j11;
                    c25613q = c25613q3;
                }
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.w2
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            int iM16738m2 = C13017o.m16738m(i11);
                            C1852h c1852h2 = c1852h;
                            int i45 = i12;
                            C23958N2.m30303a(interfaceC21222a, interfaceC4280i3, c24154n6, f12, z12, interfaceC6991f1, j13, j15, f13, j14, interfaceC21237p3, c24224x3, c23965o3, c1852h2, (InterfaceC25604n) obj2, iM16738m, iM16738m2, i45);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i21 = 3078;
            interfaceC21237p2 = interfaceC21237p;
            i19 = i21;
            int i45 = i19 | C13449BR.sidePadding;
            if ((i15 & 306783379) == 306783378) {
                z11 = i17;
            } else {
                z11 = i17;
            }
            if (c25613qMo31819i.mo31829s(i15 & 1, z11)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    if (i37 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    float f18 = C23864A.f79702c;
                    if ((i12 & 32) != 0) {
                        C23864A c23864a4 = C23864A.f79700a;
                        i15 &= -458753;
                        interfaceC6991f0M30368b = C24074d4.m30368b(C25233L.f86154b, c25613qMo31819i);
                    }
                    if ((i12 & 64) != 0) {
                        C23864A c23864a5 = C23864A.f79700a;
                        jM30426e = C24173q0.m30426e(C25233L.f86153a, c25613qMo31819i);
                        i15 &= -3670017;
                    }
                    jM30423b = C24173q0.m30423b(jM30426e, c25613qMo31819i);
                    i22 = (-29360129) & i15;
                    float f19 = 0;
                    if ((i12 & 512) != 0) {
                        C23864A c23864a6 = C23864A.f79700a;
                        jM30259b = C23864A.m30259b(c25613qMo31819i);
                        i23 = (-1908408321) & i15;
                    } else {
                        jM30259b = j12;
                        i23 = i22;
                    }
                    if (i18 != 0) {
                        interfaceC21237p4 = C24180r0.f81480a;
                    } else {
                        interfaceC21237p4 = interfaceC21237p2;
                    }
                    C24224x2 c24224x7 = C24224x2.f81783a;
                    z13 = i17;
                    f14 = f19;
                    i24 = i23;
                    c23965o4 = new C23965O2(0);
                    InterfaceC6991f0 interfaceC6991f4 = interfaceC6991f0M30368b;
                    f15 = f18;
                    c24224x4 = c24224x7;
                    j16 = jM30426e;
                    interfaceC6991f2 = interfaceC6991f4;
                } else {
                    if (i37 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    float f110 = C23864A.f79702c;
                    if ((i12 & 32) != 0) {
                        C23864A c23864a7 = C23864A.f79700a;
                        i15 &= -458753;
                        interfaceC6991f0M30368b = C24074d4.m30368b(C25233L.f86154b, c25613qMo31819i);
                    }
                    if ((i12 & 64) != 0) {
                        C23864A c23864a8 = C23864A.f79700a;
                        jM30426e = C24173q0.m30426e(C25233L.f86153a, c25613qMo31819i);
                        i15 &= -3670017;
                    }
                    jM30423b = C24173q0.m30423b(jM30426e, c25613qMo31819i);
                    i22 = (-29360129) & i15;
                    float f111 = 0;
                    if ((i12 & 512) != 0) {
                        C23864A c23864a9 = C23864A.f79700a;
                        jM30259b = C23864A.m30259b(c25613qMo31819i);
                        i23 = (-1908408321) & i15;
                    } else {
                        jM30259b = j12;
                        i23 = i22;
                    }
                    if (i18 != 0) {
                        interfaceC21237p4 = C24180r0.f81480a;
                    } else {
                        interfaceC21237p4 = interfaceC21237p2;
                    }
                    C24224x2 c24224x8 = C24224x2.f81783a;
                    z13 = i17;
                    f14 = f111;
                    i24 = i23;
                    c23965o4 = new C23965O2(0);
                    InterfaceC6991f0 interfaceC6991f5 = interfaceC6991f0M30368b;
                    f15 = f110;
                    c24224x4 = c24224x8;
                    j16 = jM30426e;
                    interfaceC6991f2 = interfaceC6991f5;
                }
                c25613qMo31819i.m31918Z();
                EnumC25222A enumC25222A2 = EnumC25222A.DefaultSpatial;
                objM30346b = C24006U2.m30346b(enumC25222A2, c25613qMo31819i);
                objM30346b2 = C24006U2.m30346b(enumC25222A2, c25613qMo31819i);
                C24224x2 c24224x9 = c24224x4;
                objM30346b3 = C24006U2.m30346b(EnumC25222A.FastEffects, c25613qMo31819i);
                i25 = (i24 & 896) ^ C13449BR.showDescription;
                C23965O2 c23965o6 = c23965o4;
                z14 = (((((i25 > 256 || !c25613qMo31819i.mo31809O(c24154n6)) && (i24 & C13449BR.showDescription) != 256) ? 0 : i17) | (c25613qMo31819i.mo31797C(objM30346b2) ? 1 : 0)) == true ? 1 : 0) | (c25613qMo31819i.mo31797C(objM30346b3) ? 1 : 0) | (c25613qMo31819i.mo31797C(objM30346b) ? 1 : 0);
                objMo31795A = c25613qMo31819i.mo31795A();
                obj = InterfaceC25604n.a.f87992a;
                if (z14) {
                    objMo31795A = new C13360i(c24154n4, objM30346b2, objM30346b3, objM30346b, 1);
                    c24154n5 = c24154n4;
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C13360i(c24154n4, objM30346b2, objM30346b3, objM30346b, 1);
                    c24154n5 = c24154n4;
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                C25549S c25549s2 = C25555V.f87862a;
                c25613qMo31819i.mo31798D((InterfaceC21222a) objMo31795A);
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (objMo31795A2 == obj) {
                    objMo31795A2 = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
                }
                interfaceC4052G = (InterfaceC4052G) objMo31795A2;
                int i46 = (((i25 > 256 || !c25613qMo31819i.mo31809O(c24154n5)) && (i24 & C13449BR.showDescription) != 256) ? 0 : i17) | (c25613qMo31819i.mo31797C(interfaceC4052G) ? 1 : 0);
                i26 = i24 & 14;
                if (i26 == 4) {
                    i27 = i17;
                } else {
                    i27 = 0;
                }
                i28 = i46 | i27;
                objMo31795A3 = c25613qMo31819i.mo31795A();
                if (i28 == 0) {
                    objMo31795A3 = new InterfaceC21222a() { // from class: w0.u2
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            C24154n4 c24154n10 = c24154n5;
                            if (c24154n10.f81236d.f84559d.invoke(EnumC24162o4.Hidden).booleanValue()) {
                                C4101g.m6221c(interfaceC4052G, null, null, new C23888D2(c24154n10, null), 3).mo6129G(new C14978z(c24154n10, 2, interfaceC21222a));
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A3);
                } else {
                    objMo31795A3 = new InterfaceC21222a() { // from class: w0.u2
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            C24154n4 c24154n10 = c24154n5;
                            if (c24154n10.f81236d.f84559d.invoke(EnumC24162o4.Hidden).booleanValue()) {
                                C4101g.m6221c(interfaceC4052G, null, null, new C23888D2(c24154n10, null), 3).mo6129G(new C14978z(c24154n10, 2, interfaceC21222a));
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                InterfaceC21222a interfaceC21222a6 = (InterfaceC21222a) objMo31795A3;
                boolean zMo31797C5 = c25613qMo31819i.mo31797C(interfaceC4052G);
                if (i25 > 256) {
                    interfaceC21237p5 = interfaceC21237p4;
                    if ((i24 & C13449BR.showDescription) != 256) {
                        i29 = i17;
                    } else {
                        i29 = 0;
                    }
                } else {
                    interfaceC21237p5 = interfaceC21237p4;
                    if ((i24 & C13449BR.showDescription) != 256) {
                        i29 = i17;
                    } else {
                        i29 = 0;
                    }
                }
                int i47 = (zMo31797C5 ? 1 : 0) | i29;
                if (i26 == 4) {
                    i30 = i17;
                } else {
                    i30 = 0;
                }
                i31 = i47 | i30;
                objMo31795A4 = c25613qMo31819i.mo31795A();
                if (i31 == 0) {
                    objMo31795A4 = new C9730w1(interfaceC4052G, c24154n5, interfaceC21222a, i17);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                } else {
                    objMo31795A4 = new C9730w1(interfaceC4052G, c24154n5, interfaceC21222a, i17);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                InterfaceC21233l interfaceC21233l3 = (InterfaceC21233l) objMo31795A4;
                objMo31795A5 = c25613qMo31819i.mo31795A();
                if (objMo31795A5 == obj) {
                    objMo31795A5 = C2104e.m3484a(0.0f);
                    c25613qMo31819i.mo31830t(objMo31795A5);
                }
                c2098c = (C2098c) objMo31795A5;
                if (i25 > 256) {
                    i32 = i25;
                    if ((i24 & C13449BR.showDescription) != 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                } else {
                    i32 = i25;
                    if ((i24 & C13449BR.showDescription) != 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                }
                boolean zMo31797C6 = z15 | c25613qMo31819i.mo31797C(interfaceC4052G) | c25613qMo31819i.mo31797C(c2098c);
                if (i26 == 4) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                z17 = zMo31797C6 | z16;
                objMo31795A6 = c25613qMo31819i.mo31795A();
                if (z17) {
                    objMo31795A6 = new InterfaceC21222a() { // from class: w0.v2
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            C24154n4 c24154n10 = c24154n5;
                            EnumC24162o4 enumC24162o4 = (EnumC24162o4) c24154n10.f81236d.f84562g.getValue();
                            EnumC24162o4 enumC24162o5 = EnumC24162o4.Expanded;
                            InterfaceC4052G interfaceC4052G2 = interfaceC4052G;
                            if (enumC24162o4 == enumC24162o5 && c24154n10.f81236d.m30891e().mo30881f(EnumC24162o4.PartiallyExpanded)) {
                                C4101g.m6221c(interfaceC4052G2, null, null, new C24231y2(c2098c, null), 3);
                                C4101g.m6221c(interfaceC4052G2, null, null, new C24238z2(c24154n10, null), 3);
                            } else {
                                C4101g.m6221c(interfaceC4052G2, null, null, new C23867A2(c24154n10, null), 3).mo6129G(new C15762a(1, interfaceC21222a));
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A6);
                } else {
                    objMo31795A6 = new InterfaceC21222a() { // from class: w0.v2
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            C24154n4 c24154n10 = c24154n5;
                            EnumC24162o4 enumC24162o4 = (EnumC24162o4) c24154n10.f81236d.f84562g.getValue();
                            EnumC24162o4 enumC24162o5 = EnumC24162o4.Expanded;
                            InterfaceC4052G interfaceC4052G2 = interfaceC4052G;
                            if (enumC24162o4 == enumC24162o5 && c24154n10.f81236d.m30891e().mo30881f(EnumC24162o4.PartiallyExpanded)) {
                                C4101g.m6221c(interfaceC4052G2, null, null, new C24231y2(c2098c, null), 3);
                                C4101g.m6221c(interfaceC4052G2, null, null, new C24238z2(c24154n10, null), 3);
                            } else {
                                C4101g.m6221c(interfaceC4052G2, null, null, new C23867A2(c24154n10, null), 3).mo6129G(new C15762a(1, interfaceC21222a));
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A6);
                }
                InterfaceC21222a interfaceC21222a7 = (InterfaceC21222a) objMo31795A6;
                C24154n4 c24154n10 = c24154n5;
                i33 = i24;
                i34 = i32;
                long j116 = jM30423b;
                InterfaceC21237p interfaceC21237p9 = interfaceC21237p5;
                c25613q2 = c25613qMo31819i;
                long j117 = j16;
                long j118 = jM30259b;
                C23874B2 c23874b5 = new C23874B2(j118, interfaceC21222a6, c24154n10, c23965o6, c2098c, interfaceC4052G, interfaceC21233l3, interfaceC4280i2, f15, z13, interfaceC6991f2, j117, j116, f14, interfaceC21237p9, c24224x9, c1852h);
                c24154n6 = c24154n10;
                C23992S2.m30323a(interfaceC21222a7, j116, c23965o6, c2098c, C1853i.m3073c(1010026864, true, c23874b5, c25613q2), c25613q2, 29056);
                if (c24154n6.f81236d.m30891e().mo30881f(EnumC24162o4.Expanded)) {
                    c25613q2.mo31810P(748459762);
                    if (i34 <= 256) {
                    }
                    objMo31795A7 = c25613q2.mo31795A();
                    if (z18) {
                        objMo31795A7 = new C23881C2(c24154n6, null);
                        c25613q2.mo31830t(objMo31795A7);
                    } else {
                        objMo31795A7 = new C23881C2(c24154n6, null);
                        c25613q2.mo31830t(objMo31795A7);
                    }
                    C25555V.m31754g(c24154n6, (InterfaceC21237p) objMo31795A7, c25613q2);
                    c25613q2.m31917Y(false);
                } else {
                    c25613q2.mo31810P(748521266);
                    c25613q2.m31917Y(false);
                }
                c23965o3 = c23965o6;
                j13 = j117;
                interfaceC4280i3 = interfaceC4280i2;
                f12 = f15;
                z12 = z13;
                interfaceC6991f1 = interfaceC6991f2;
                j15 = j116;
                f13 = f14;
                interfaceC21237p3 = interfaceC21237p9;
                c24224x3 = c24224x9;
                j14 = j118;
                c25613q = c25613q2;
            } else {
                C25613q c25613q4 = c25613qMo31819i;
                c25613q4.mo31803I();
                f12 = f10;
                z12 = z10;
                c23965o3 = c23965o2;
                interfaceC4280i3 = interfaceC4280i2;
                interfaceC6991f1 = interfaceC6991f0M30368b;
                j13 = jM30426e;
                f13 = f11;
                j14 = j12;
                c24224x3 = c24224x2;
                interfaceC21237p3 = interfaceC21237p2;
                j15 = j11;
                c25613q = c25613q4;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.w2
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        int iM16738m2 = C13017o.m16738m(i11);
                        C1852h c1852h2 = c1852h;
                        int i48 = i12;
                        C23958N2.m30303a(interfaceC21222a, interfaceC4280i3, c24154n6, f12, z12, interfaceC6991f1, j13, j15, f13, j14, interfaceC21237p3, c24224x3, c23965o3, c1852h2, (InterfaceC25604n) obj2, iM16738m, iM16738m2, i48);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i13 |= 48;
        interfaceC4280i2 = interfaceC4280i;
        if ((i10 & C13449BR.showDescription) == 0) {
            if (c25613qMo31819i.mo31809O(c24154n6)) {
                i36 = 256;
            } else {
                i36 = 128;
            }
            i13 |= i36;
        }
        i14 = i13 | 27648;
        if ((196608 & i10) == 0) {
            if ((i12 & 32) == 0) {
                interfaceC6991f0M30368b = interfaceC6991f0;
                if (c25613qMo31819i.mo31809O(interfaceC6991f0M30368b)) {
                    i35 = 131072;
                }
                i14 |= i35;
            } else {
                interfaceC6991f0M30368b = interfaceC6991f0;
            }
            i35 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            i14 |= i35;
        } else {
            interfaceC6991f0M30368b = interfaceC6991f0;
        }
        if ((1572864 & i10) == 0) {
            if ((i12 & 64) == 0) {
                jM30426e = j10;
                if (c25613qMo31819i.mo31816f(jM30426e)) {
                }
                i14 |= i38;
            } else {
                jM30426e = j10;
            }
            i14 |= i38;
        } else {
            jM30426e = j10;
        }
        if ((i10 & 12582912) == 0) {
            i14 |= 4194304;
        }
        i15 = i14 | 100663296;
        if ((i10 & C16311C.ENCODING_PCM_32BIT) == 0) {
            if ((i12 & 512) == 0) {
                i16 = 1;
                if (c25613qMo31819i.mo31816f(j12)) {
                }
                i15 |= i39;
            } else {
                i16 = 1;
            }
            i15 |= i39;
        } else {
            i16 = 1;
        }
        i17 = i16;
        i18 = i12 & 1024;
        if (i18 != 0) {
            interfaceC21237p2 = interfaceC21237p;
            if ((i11 & 6) == 0) {
                if (c25613qMo31819i.mo31797C(interfaceC21237p2)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i21 = i11 | i20;
            } else {
                i19 = i11;
            }
            int i48 = i19 | C13449BR.sidePadding;
            if ((i15 & 306783379) == 306783378) {
                z11 = i17;
            } else {
                z11 = i17;
            }
            if (c25613qMo31819i.mo31829s(i15 & 1, z11)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    if (i37 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    float f112 = C23864A.f79702c;
                    if ((i12 & 32) != 0) {
                        C23864A c23864a10 = C23864A.f79700a;
                        i15 &= -458753;
                        interfaceC6991f0M30368b = C24074d4.m30368b(C25233L.f86154b, c25613qMo31819i);
                    }
                    if ((i12 & 64) != 0) {
                        C23864A c23864a11 = C23864A.f79700a;
                        jM30426e = C24173q0.m30426e(C25233L.f86153a, c25613qMo31819i);
                        i15 &= -3670017;
                    }
                    jM30423b = C24173q0.m30423b(jM30426e, c25613qMo31819i);
                    i22 = (-29360129) & i15;
                    float f113 = 0;
                    if ((i12 & 512) != 0) {
                        C23864A c23864a12 = C23864A.f79700a;
                        jM30259b = C23864A.m30259b(c25613qMo31819i);
                        i23 = (-1908408321) & i15;
                    } else {
                        jM30259b = j12;
                        i23 = i22;
                    }
                    if (i18 != 0) {
                        interfaceC21237p4 = C24180r0.f81480a;
                    } else {
                        interfaceC21237p4 = interfaceC21237p2;
                    }
                    C24224x2 c24224x10 = C24224x2.f81783a;
                    z13 = i17;
                    f14 = f113;
                    i24 = i23;
                    c23965o4 = new C23965O2(0);
                    InterfaceC6991f0 interfaceC6991f6 = interfaceC6991f0M30368b;
                    f15 = f112;
                    c24224x4 = c24224x10;
                    j16 = jM30426e;
                    interfaceC6991f2 = interfaceC6991f6;
                } else {
                    if (i37 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    float f114 = C23864A.f79702c;
                    if ((i12 & 32) != 0) {
                        C23864A c23864a13 = C23864A.f79700a;
                        i15 &= -458753;
                        interfaceC6991f0M30368b = C24074d4.m30368b(C25233L.f86154b, c25613qMo31819i);
                    }
                    if ((i12 & 64) != 0) {
                        C23864A c23864a14 = C23864A.f79700a;
                        jM30426e = C24173q0.m30426e(C25233L.f86153a, c25613qMo31819i);
                        i15 &= -3670017;
                    }
                    jM30423b = C24173q0.m30423b(jM30426e, c25613qMo31819i);
                    i22 = (-29360129) & i15;
                    float f115 = 0;
                    if ((i12 & 512) != 0) {
                        C23864A c23864a15 = C23864A.f79700a;
                        jM30259b = C23864A.m30259b(c25613qMo31819i);
                        i23 = (-1908408321) & i15;
                    } else {
                        jM30259b = j12;
                        i23 = i22;
                    }
                    if (i18 != 0) {
                        interfaceC21237p4 = C24180r0.f81480a;
                    } else {
                        interfaceC21237p4 = interfaceC21237p2;
                    }
                    C24224x2 c24224x11 = C24224x2.f81783a;
                    z13 = i17;
                    f14 = f115;
                    i24 = i23;
                    c23965o4 = new C23965O2(0);
                    InterfaceC6991f0 interfaceC6991f7 = interfaceC6991f0M30368b;
                    f15 = f114;
                    c24224x4 = c24224x11;
                    j16 = jM30426e;
                    interfaceC6991f2 = interfaceC6991f7;
                }
                c25613qMo31819i.m31918Z();
                EnumC25222A enumC25222A3 = EnumC25222A.DefaultSpatial;
                objM30346b = C24006U2.m30346b(enumC25222A3, c25613qMo31819i);
                objM30346b2 = C24006U2.m30346b(enumC25222A3, c25613qMo31819i);
                C24224x2 c24224x12 = c24224x4;
                objM30346b3 = C24006U2.m30346b(EnumC25222A.FastEffects, c25613qMo31819i);
                i25 = (i24 & 896) ^ C13449BR.showDescription;
                C23965O2 c23965o7 = c23965o4;
                z14 = (((((i25 > 256 || !c25613qMo31819i.mo31809O(c24154n6)) && (i24 & C13449BR.showDescription) != 256) ? 0 : i17) | (c25613qMo31819i.mo31797C(objM30346b2) ? 1 : 0)) == true ? 1 : 0) | (c25613qMo31819i.mo31797C(objM30346b3) ? 1 : 0) | (c25613qMo31819i.mo31797C(objM30346b) ? 1 : 0);
                objMo31795A = c25613qMo31819i.mo31795A();
                obj = InterfaceC25604n.a.f87992a;
                if (z14) {
                    objMo31795A = new C13360i(c24154n4, objM30346b2, objM30346b3, objM30346b, 1);
                    c24154n5 = c24154n4;
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C13360i(c24154n4, objM30346b2, objM30346b3, objM30346b, 1);
                    c24154n5 = c24154n4;
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                C25549S c25549s3 = C25555V.f87862a;
                c25613qMo31819i.mo31798D((InterfaceC21222a) objMo31795A);
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (objMo31795A2 == obj) {
                    objMo31795A2 = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
                }
                interfaceC4052G = (InterfaceC4052G) objMo31795A2;
                int i49 = (((i25 > 256 || !c25613qMo31819i.mo31809O(c24154n5)) && (i24 & C13449BR.showDescription) != 256) ? 0 : i17) | (c25613qMo31819i.mo31797C(interfaceC4052G) ? 1 : 0);
                i26 = i24 & 14;
                if (i26 == 4) {
                    i27 = i17;
                } else {
                    i27 = 0;
                }
                i28 = i49 | i27;
                objMo31795A3 = c25613qMo31819i.mo31795A();
                if (i28 == 0) {
                    objMo31795A3 = new InterfaceC21222a() { // from class: w0.u2
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            C24154n4 c24154n11 = c24154n5;
                            if (c24154n11.f81236d.f84559d.invoke(EnumC24162o4.Hidden).booleanValue()) {
                                C4101g.m6221c(interfaceC4052G, null, null, new C23888D2(c24154n11, null), 3).mo6129G(new C14978z(c24154n11, 2, interfaceC21222a));
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A3);
                } else {
                    objMo31795A3 = new InterfaceC21222a() { // from class: w0.u2
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            C24154n4 c24154n11 = c24154n5;
                            if (c24154n11.f81236d.f84559d.invoke(EnumC24162o4.Hidden).booleanValue()) {
                                C4101g.m6221c(interfaceC4052G, null, null, new C23888D2(c24154n11, null), 3).mo6129G(new C14978z(c24154n11, 2, interfaceC21222a));
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                InterfaceC21222a interfaceC21222a8 = (InterfaceC21222a) objMo31795A3;
                boolean zMo31797C7 = c25613qMo31819i.mo31797C(interfaceC4052G);
                if (i25 > 256) {
                    interfaceC21237p5 = interfaceC21237p4;
                    if ((i24 & C13449BR.showDescription) != 256) {
                        i29 = i17;
                    } else {
                        i29 = 0;
                    }
                } else {
                    interfaceC21237p5 = interfaceC21237p4;
                    if ((i24 & C13449BR.showDescription) != 256) {
                        i29 = i17;
                    } else {
                        i29 = 0;
                    }
                }
                int i410 = (zMo31797C7 ? 1 : 0) | i29;
                if (i26 == 4) {
                    i30 = i17;
                } else {
                    i30 = 0;
                }
                i31 = i410 | i30;
                objMo31795A4 = c25613qMo31819i.mo31795A();
                if (i31 == 0) {
                    objMo31795A4 = new C9730w1(interfaceC4052G, c24154n5, interfaceC21222a, i17);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                } else {
                    objMo31795A4 = new C9730w1(interfaceC4052G, c24154n5, interfaceC21222a, i17);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                InterfaceC21233l interfaceC21233l4 = (InterfaceC21233l) objMo31795A4;
                objMo31795A5 = c25613qMo31819i.mo31795A();
                if (objMo31795A5 == obj) {
                    objMo31795A5 = C2104e.m3484a(0.0f);
                    c25613qMo31819i.mo31830t(objMo31795A5);
                }
                c2098c = (C2098c) objMo31795A5;
                if (i25 > 256) {
                    i32 = i25;
                    if ((i24 & C13449BR.showDescription) != 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                } else {
                    i32 = i25;
                    if ((i24 & C13449BR.showDescription) != 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                }
                boolean zMo31797C8 = z15 | c25613qMo31819i.mo31797C(interfaceC4052G) | c25613qMo31819i.mo31797C(c2098c);
                if (i26 == 4) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                z17 = zMo31797C8 | z16;
                objMo31795A6 = c25613qMo31819i.mo31795A();
                if (z17) {
                    objMo31795A6 = new InterfaceC21222a() { // from class: w0.v2
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            C24154n4 c24154n11 = c24154n5;
                            EnumC24162o4 enumC24162o4 = (EnumC24162o4) c24154n11.f81236d.f84562g.getValue();
                            EnumC24162o4 enumC24162o5 = EnumC24162o4.Expanded;
                            InterfaceC4052G interfaceC4052G2 = interfaceC4052G;
                            if (enumC24162o4 == enumC24162o5 && c24154n11.f81236d.m30891e().mo30881f(EnumC24162o4.PartiallyExpanded)) {
                                C4101g.m6221c(interfaceC4052G2, null, null, new C24231y2(c2098c, null), 3);
                                C4101g.m6221c(interfaceC4052G2, null, null, new C24238z2(c24154n11, null), 3);
                            } else {
                                C4101g.m6221c(interfaceC4052G2, null, null, new C23867A2(c24154n11, null), 3).mo6129G(new C15762a(1, interfaceC21222a));
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A6);
                } else {
                    objMo31795A6 = new InterfaceC21222a() { // from class: w0.v2
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            C24154n4 c24154n11 = c24154n5;
                            EnumC24162o4 enumC24162o4 = (EnumC24162o4) c24154n11.f81236d.f84562g.getValue();
                            EnumC24162o4 enumC24162o5 = EnumC24162o4.Expanded;
                            InterfaceC4052G interfaceC4052G2 = interfaceC4052G;
                            if (enumC24162o4 == enumC24162o5 && c24154n11.f81236d.m30891e().mo30881f(EnumC24162o4.PartiallyExpanded)) {
                                C4101g.m6221c(interfaceC4052G2, null, null, new C24231y2(c2098c, null), 3);
                                C4101g.m6221c(interfaceC4052G2, null, null, new C24238z2(c24154n11, null), 3);
                            } else {
                                C4101g.m6221c(interfaceC4052G2, null, null, new C23867A2(c24154n11, null), 3).mo6129G(new C15762a(1, interfaceC21222a));
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A6);
                }
                InterfaceC21222a interfaceC21222a9 = (InterfaceC21222a) objMo31795A6;
                C24154n4 c24154n11 = c24154n5;
                i33 = i24;
                i34 = i32;
                long j119 = jM30423b;
                InterfaceC21237p interfaceC21237p10 = interfaceC21237p5;
                c25613q2 = c25613qMo31819i;
                long j1110 = j16;
                long j1111 = jM30259b;
                C23874B2 c23874b6 = new C23874B2(j1111, interfaceC21222a8, c24154n11, c23965o7, c2098c, interfaceC4052G, interfaceC21233l4, interfaceC4280i2, f15, z13, interfaceC6991f2, j1110, j119, f14, interfaceC21237p10, c24224x12, c1852h);
                c24154n6 = c24154n11;
                C23992S2.m30323a(interfaceC21222a9, j119, c23965o7, c2098c, C1853i.m3073c(1010026864, true, c23874b6, c25613q2), c25613q2, 29056);
                if (c24154n6.f81236d.m30891e().mo30881f(EnumC24162o4.Expanded)) {
                    c25613q2.mo31810P(748459762);
                    if (i34 <= 256) {
                    }
                    objMo31795A7 = c25613q2.mo31795A();
                    if (z18) {
                        objMo31795A7 = new C23881C2(c24154n6, null);
                        c25613q2.mo31830t(objMo31795A7);
                    } else {
                        objMo31795A7 = new C23881C2(c24154n6, null);
                        c25613q2.mo31830t(objMo31795A7);
                    }
                    C25555V.m31754g(c24154n6, (InterfaceC21237p) objMo31795A7, c25613q2);
                    c25613q2.m31917Y(false);
                } else {
                    c25613q2.mo31810P(748521266);
                    c25613q2.m31917Y(false);
                }
                c23965o3 = c23965o7;
                j13 = j1110;
                interfaceC4280i3 = interfaceC4280i2;
                f12 = f15;
                z12 = z13;
                interfaceC6991f1 = interfaceC6991f2;
                j15 = j119;
                f13 = f14;
                interfaceC21237p3 = interfaceC21237p10;
                c24224x3 = c24224x12;
                j14 = j1111;
                c25613q = c25613q2;
            } else {
                C25613q c25613q5 = c25613qMo31819i;
                c25613q5.mo31803I();
                f12 = f10;
                z12 = z10;
                c23965o3 = c23965o2;
                interfaceC4280i3 = interfaceC4280i2;
                interfaceC6991f1 = interfaceC6991f0M30368b;
                j13 = jM30426e;
                f13 = f11;
                j14 = j12;
                c24224x3 = c24224x2;
                interfaceC21237p3 = interfaceC21237p2;
                j15 = j11;
                c25613q = c25613q5;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.w2
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        int iM16738m2 = C13017o.m16738m(i11);
                        C1852h c1852h2 = c1852h;
                        int i411 = i12;
                        C23958N2.m30303a(interfaceC21222a, interfaceC4280i3, c24154n6, f12, z12, interfaceC6991f1, j13, j15, f13, j14, interfaceC21237p3, c24224x3, c23965o3, c1852h2, (InterfaceC25604n) obj2, iM16738m, iM16738m2, i411);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i21 = 3078;
        interfaceC21237p2 = interfaceC21237p;
        i19 = i21;
        int i411 = i19 | C13449BR.sidePadding;
        if ((i15 & 306783379) == 306783378) {
            z11 = i17;
        } else {
            z11 = i17;
        }
        if (c25613qMo31819i.mo31829s(i15 & 1, z11)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                if (i37 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                }
                float f116 = C23864A.f79702c;
                if ((i12 & 32) != 0) {
                    C23864A c23864a16 = C23864A.f79700a;
                    i15 &= -458753;
                    interfaceC6991f0M30368b = C24074d4.m30368b(C25233L.f86154b, c25613qMo31819i);
                }
                if ((i12 & 64) != 0) {
                    C23864A c23864a17 = C23864A.f79700a;
                    jM30426e = C24173q0.m30426e(C25233L.f86153a, c25613qMo31819i);
                    i15 &= -3670017;
                }
                jM30423b = C24173q0.m30423b(jM30426e, c25613qMo31819i);
                i22 = (-29360129) & i15;
                float f117 = 0;
                if ((i12 & 512) != 0) {
                    C23864A c23864a18 = C23864A.f79700a;
                    jM30259b = C23864A.m30259b(c25613qMo31819i);
                    i23 = (-1908408321) & i15;
                } else {
                    jM30259b = j12;
                    i23 = i22;
                }
                if (i18 != 0) {
                    interfaceC21237p4 = C24180r0.f81480a;
                } else {
                    interfaceC21237p4 = interfaceC21237p2;
                }
                C24224x2 c24224x13 = C24224x2.f81783a;
                z13 = i17;
                f14 = f117;
                i24 = i23;
                c23965o4 = new C23965O2(0);
                InterfaceC6991f0 interfaceC6991f8 = interfaceC6991f0M30368b;
                f15 = f116;
                c24224x4 = c24224x13;
                j16 = jM30426e;
                interfaceC6991f2 = interfaceC6991f8;
            } else {
                if (i37 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                }
                float f118 = C23864A.f79702c;
                if ((i12 & 32) != 0) {
                    C23864A c23864a19 = C23864A.f79700a;
                    i15 &= -458753;
                    interfaceC6991f0M30368b = C24074d4.m30368b(C25233L.f86154b, c25613qMo31819i);
                }
                if ((i12 & 64) != 0) {
                    C23864A c23864a110 = C23864A.f79700a;
                    jM30426e = C24173q0.m30426e(C25233L.f86153a, c25613qMo31819i);
                    i15 &= -3670017;
                }
                jM30423b = C24173q0.m30423b(jM30426e, c25613qMo31819i);
                i22 = (-29360129) & i15;
                float f119 = 0;
                if ((i12 & 512) != 0) {
                    C23864A c23864a111 = C23864A.f79700a;
                    jM30259b = C23864A.m30259b(c25613qMo31819i);
                    i23 = (-1908408321) & i15;
                } else {
                    jM30259b = j12;
                    i23 = i22;
                }
                if (i18 != 0) {
                    interfaceC21237p4 = C24180r0.f81480a;
                } else {
                    interfaceC21237p4 = interfaceC21237p2;
                }
                C24224x2 c24224x14 = C24224x2.f81783a;
                z13 = i17;
                f14 = f119;
                i24 = i23;
                c23965o4 = new C23965O2(0);
                InterfaceC6991f0 interfaceC6991f9 = interfaceC6991f0M30368b;
                f15 = f118;
                c24224x4 = c24224x14;
                j16 = jM30426e;
                interfaceC6991f2 = interfaceC6991f9;
            }
            c25613qMo31819i.m31918Z();
            EnumC25222A enumC25222A4 = EnumC25222A.DefaultSpatial;
            objM30346b = C24006U2.m30346b(enumC25222A4, c25613qMo31819i);
            objM30346b2 = C24006U2.m30346b(enumC25222A4, c25613qMo31819i);
            C24224x2 c24224x15 = c24224x4;
            objM30346b3 = C24006U2.m30346b(EnumC25222A.FastEffects, c25613qMo31819i);
            i25 = (i24 & 896) ^ C13449BR.showDescription;
            C23965O2 c23965o8 = c23965o4;
            z14 = (((((i25 > 256 || !c25613qMo31819i.mo31809O(c24154n6)) && (i24 & C13449BR.showDescription) != 256) ? 0 : i17) | (c25613qMo31819i.mo31797C(objM30346b2) ? 1 : 0)) == true ? 1 : 0) | (c25613qMo31819i.mo31797C(objM30346b3) ? 1 : 0) | (c25613qMo31819i.mo31797C(objM30346b) ? 1 : 0);
            objMo31795A = c25613qMo31819i.mo31795A();
            obj = InterfaceC25604n.a.f87992a;
            if (z14) {
                objMo31795A = new C13360i(c24154n4, objM30346b2, objM30346b3, objM30346b, 1);
                c24154n5 = c24154n4;
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C13360i(c24154n4, objM30346b2, objM30346b3, objM30346b, 1);
                c24154n5 = c24154n4;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C25549S c25549s4 = C25555V.f87862a;
            c25613qMo31819i.mo31798D((InterfaceC21222a) objMo31795A);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == obj) {
                objMo31795A2 = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            interfaceC4052G = (InterfaceC4052G) objMo31795A2;
            int i412 = (((i25 > 256 || !c25613qMo31819i.mo31809O(c24154n5)) && (i24 & C13449BR.showDescription) != 256) ? 0 : i17) | (c25613qMo31819i.mo31797C(interfaceC4052G) ? 1 : 0);
            i26 = i24 & 14;
            if (i26 == 4) {
                i27 = i17;
            } else {
                i27 = 0;
            }
            i28 = i412 | i27;
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (i28 == 0) {
                objMo31795A3 = new InterfaceC21222a() { // from class: w0.u2
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        C24154n4 c24154n12 = c24154n5;
                        if (c24154n12.f81236d.f84559d.invoke(EnumC24162o4.Hidden).booleanValue()) {
                            C4101g.m6221c(interfaceC4052G, null, null, new C23888D2(c24154n12, null), 3).mo6129G(new C14978z(c24154n12, 2, interfaceC21222a));
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                objMo31795A3 = new InterfaceC21222a() { // from class: w0.u2
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        C24154n4 c24154n12 = c24154n5;
                        if (c24154n12.f81236d.f84559d.invoke(EnumC24162o4.Hidden).booleanValue()) {
                            C4101g.m6221c(interfaceC4052G, null, null, new C23888D2(c24154n12, null), 3).mo6129G(new C14978z(c24154n12, 2, interfaceC21222a));
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            InterfaceC21222a interfaceC21222a10 = (InterfaceC21222a) objMo31795A3;
            boolean zMo31797C9 = c25613qMo31819i.mo31797C(interfaceC4052G);
            if (i25 > 256) {
                interfaceC21237p5 = interfaceC21237p4;
                if ((i24 & C13449BR.showDescription) != 256) {
                    i29 = i17;
                } else {
                    i29 = 0;
                }
            } else {
                interfaceC21237p5 = interfaceC21237p4;
                if ((i24 & C13449BR.showDescription) != 256) {
                    i29 = i17;
                } else {
                    i29 = 0;
                }
            }
            int i413 = (zMo31797C9 ? 1 : 0) | i29;
            if (i26 == 4) {
                i30 = i17;
            } else {
                i30 = 0;
            }
            i31 = i413 | i30;
            objMo31795A4 = c25613qMo31819i.mo31795A();
            if (i31 == 0) {
                objMo31795A4 = new C9730w1(interfaceC4052G, c24154n5, interfaceC21222a, i17);
                c25613qMo31819i.mo31830t(objMo31795A4);
            } else {
                objMo31795A4 = new C9730w1(interfaceC4052G, c24154n5, interfaceC21222a, i17);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            InterfaceC21233l interfaceC21233l5 = (InterfaceC21233l) objMo31795A4;
            objMo31795A5 = c25613qMo31819i.mo31795A();
            if (objMo31795A5 == obj) {
                objMo31795A5 = C2104e.m3484a(0.0f);
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            c2098c = (C2098c) objMo31795A5;
            if (i25 > 256) {
                i32 = i25;
                if ((i24 & C13449BR.showDescription) != 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
            } else {
                i32 = i25;
                if ((i24 & C13449BR.showDescription) != 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
            }
            boolean zMo31797C10 = z15 | c25613qMo31819i.mo31797C(interfaceC4052G) | c25613qMo31819i.mo31797C(c2098c);
            if (i26 == 4) {
                z16 = true;
            } else {
                z16 = false;
            }
            z17 = zMo31797C10 | z16;
            objMo31795A6 = c25613qMo31819i.mo31795A();
            if (z17) {
                objMo31795A6 = new InterfaceC21222a() { // from class: w0.v2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        C24154n4 c24154n12 = c24154n5;
                        EnumC24162o4 enumC24162o4 = (EnumC24162o4) c24154n12.f81236d.f84562g.getValue();
                        EnumC24162o4 enumC24162o5 = EnumC24162o4.Expanded;
                        InterfaceC4052G interfaceC4052G2 = interfaceC4052G;
                        if (enumC24162o4 == enumC24162o5 && c24154n12.f81236d.m30891e().mo30881f(EnumC24162o4.PartiallyExpanded)) {
                            C4101g.m6221c(interfaceC4052G2, null, null, new C24231y2(c2098c, null), 3);
                            C4101g.m6221c(interfaceC4052G2, null, null, new C24238z2(c24154n12, null), 3);
                        } else {
                            C4101g.m6221c(interfaceC4052G2, null, null, new C23867A2(c24154n12, null), 3).mo6129G(new C15762a(1, interfaceC21222a));
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A6);
            } else {
                objMo31795A6 = new InterfaceC21222a() { // from class: w0.v2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        C24154n4 c24154n12 = c24154n5;
                        EnumC24162o4 enumC24162o4 = (EnumC24162o4) c24154n12.f81236d.f84562g.getValue();
                        EnumC24162o4 enumC24162o5 = EnumC24162o4.Expanded;
                        InterfaceC4052G interfaceC4052G2 = interfaceC4052G;
                        if (enumC24162o4 == enumC24162o5 && c24154n12.f81236d.m30891e().mo30881f(EnumC24162o4.PartiallyExpanded)) {
                            C4101g.m6221c(interfaceC4052G2, null, null, new C24231y2(c2098c, null), 3);
                            C4101g.m6221c(interfaceC4052G2, null, null, new C24238z2(c24154n12, null), 3);
                        } else {
                            C4101g.m6221c(interfaceC4052G2, null, null, new C23867A2(c24154n12, null), 3).mo6129G(new C15762a(1, interfaceC21222a));
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A6);
            }
            InterfaceC21222a interfaceC21222a11 = (InterfaceC21222a) objMo31795A6;
            C24154n4 c24154n12 = c24154n5;
            i33 = i24;
            i34 = i32;
            long j1112 = jM30423b;
            InterfaceC21237p interfaceC21237p11 = interfaceC21237p5;
            c25613q2 = c25613qMo31819i;
            long j1113 = j16;
            long j1114 = jM30259b;
            C23874B2 c23874b7 = new C23874B2(j1114, interfaceC21222a10, c24154n12, c23965o8, c2098c, interfaceC4052G, interfaceC21233l5, interfaceC4280i2, f15, z13, interfaceC6991f2, j1113, j1112, f14, interfaceC21237p11, c24224x15, c1852h);
            c24154n6 = c24154n12;
            C23992S2.m30323a(interfaceC21222a11, j1112, c23965o8, c2098c, C1853i.m3073c(1010026864, true, c23874b7, c25613q2), c25613q2, 29056);
            if (c24154n6.f81236d.m30891e().mo30881f(EnumC24162o4.Expanded)) {
                c25613q2.mo31810P(748459762);
                if (i34 <= 256) {
                }
                objMo31795A7 = c25613q2.mo31795A();
                if (z18) {
                    objMo31795A7 = new C23881C2(c24154n6, null);
                    c25613q2.mo31830t(objMo31795A7);
                } else {
                    objMo31795A7 = new C23881C2(c24154n6, null);
                    c25613q2.mo31830t(objMo31795A7);
                }
                C25555V.m31754g(c24154n6, (InterfaceC21237p) objMo31795A7, c25613q2);
                c25613q2.m31917Y(false);
            } else {
                c25613q2.mo31810P(748521266);
                c25613q2.m31917Y(false);
            }
            c23965o3 = c23965o8;
            j13 = j1113;
            interfaceC4280i3 = interfaceC4280i2;
            f12 = f15;
            z12 = z13;
            interfaceC6991f1 = interfaceC6991f2;
            j15 = j1112;
            f13 = f14;
            interfaceC21237p3 = interfaceC21237p11;
            c24224x3 = c24224x15;
            j14 = j1114;
            c25613q = c25613q2;
        } else {
            C25613q c25613q6 = c25613qMo31819i;
            c25613q6.mo31803I();
            f12 = f10;
            z12 = z10;
            c23965o3 = c23965o2;
            interfaceC4280i3 = interfaceC4280i2;
            interfaceC6991f1 = interfaceC6991f0M30368b;
            j13 = jM30426e;
            f13 = f11;
            j14 = j12;
            c24224x3 = c24224x2;
            interfaceC21237p3 = interfaceC21237p2;
            j15 = j11;
            c25613q = c25613q6;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.w2
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    int iM16738m2 = C13017o.m16738m(i11);
                    C1852h c1852h2 = c1852h;
                    int i414 = i12;
                    C23958N2.m30303a(interfaceC21222a, interfaceC4280i3, c24154n6, f12, z12, interfaceC6991f1, j13, j15, f13, j14, interfaceC21237p3, c24224x3, c23965o3, c1852h2, (InterfaceC25604n) obj2, iM16738m, iM16738m2, i414);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30304b(final C2098c c2098c, final InterfaceC4052G interfaceC4052G, final InterfaceC21222a interfaceC21222a, final InterfaceC21233l interfaceC21233l, final InterfaceC4280i interfaceC4280i, final C24154n4 c24154n4, final float f10, final boolean z10, final InterfaceC6991f0 interfaceC6991f0, final long j10, final long j11, final float f11, final InterfaceC21237p interfaceC21237p, final InterfaceC21237p interfaceC21237p2, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        C5620q c5620q = C5620q.f19077a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-37400432);
        int i11 = i10 | (c25613qMo31819i.mo31797C(c2098c) ? 32 : 16) | (c25613qMo31819i.mo31797C(interfaceC4052G) ? 256 : 128);
        boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC21222a);
        int i12 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        int i13 = i11 | (zMo31797C ? 2048 : 1024);
        boolean zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC21233l);
        int i14 = C16311C.ROLE_FLAG_EASY_TO_READ;
        int i15 = i13 | (zMo31797C2 ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : 8192);
        boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC4280i);
        int i16 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        int i17 = i15 | (zMo31809O ? 131072 : 65536) | (c25613qMo31819i.mo31809O(c24154n4) ? 1048576 : 524288) | (c25613qMo31819i.mo31814d(f10) ? 8388608 : 4194304) | (c25613qMo31819i.mo31813c(z10) ? 67108864 : 33554432) | (c25613qMo31819i.mo31809O(interfaceC6991f0) ? 536870912 : 268435456);
        int i18 = (c25613qMo31819i.mo31816f(j10) ? 4 : 2) | (c25613qMo31819i.mo31816f(j11) ? 32 : 16) | (c25613qMo31819i.mo31814d(f11) ? 256 : 128);
        if (!c25613qMo31819i.mo31797C(interfaceC21237p)) {
            i12 = 1024;
        }
        int i19 = i18 | i12;
        if (c25613qMo31819i.mo31797C(interfaceC21237p2)) {
            i14 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        }
        int i20 = i19 | i14;
        if (c25613qMo31819i.mo31797C(c1852h)) {
            i16 = 131072;
        }
        int i21 = i20 | i16;
        if (c25613qMo31819i.mo31829s(i17 & 1, ((i17 & 306783379) == 306783378 && (i21 & 74899) == 74898) ? false : true)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            String strM491l = C0236h.m491l(c25613qMo31819i, R.string.m3c_bottom_sheet_pane_title);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C5589f1.m8209t(c5620q.mo8226a(interfaceC4280i, InterfaceC4274c.a.f14521b), 0.0f, f10, 1), 1.0f);
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            InterfaceC4280i interfaceC4280iM25102a = InterfaceC4280i.a.f14547a;
            if (z10) {
                c25613qMo31819i.mo31810P(-1582035383);
                boolean z11 = (((i17 & 3670016) ^ 1572864) > 1048576 && c25613qMo31819i.mo31809O(c24154n4)) || (i17 & 1572864) == 1048576;
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (z11 || objMo31795A == c26305a) {
                    EnumC4150D0 enumC4150D0 = EnumC4150D0.Vertical;
                    float f12 = C24130k4.f81134a;
                    objMo31795A = new C24106h4(c24154n4, interfaceC21233l, enumC4150D0);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                interfaceC4280iM25102a = C18866f.m25102a(interfaceC4280iM25102a, (InterfaceC18861a) objMo31795A, null);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-1582020872);
                c25613qMo31819i.m31917Y(false);
            }
            InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280iM8194e.mo6436d1(interfaceC4280iM25102a);
            C24841v<EnumC24162o4> c24841v = c24154n4.f81236d;
            EnumC4150D0 enumC4150D1 = EnumC4150D0.Vertical;
            int i22 = (i17 & 3670016) ^ 1572864;
            boolean z12 = (i22 > 1048576 && c25613qMo31819i.mo31809O(c24154n4)) || (i17 & 1572864) == 1048576;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z12 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C11327J(c24154n4, 1);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC4280i interfaceC4280iM30886b = C24825n.m30886b(interfaceC4280iMo6436d1, c24841v, enumC4150D1, (InterfaceC21237p) objMo31795A2);
            C24839u c24839u = c24154n4.f81236d.f84561f;
            boolean z13 = z10 && c24154n4.m30410d();
            boolean z14 = c24154n4.f81236d.f84567l.getValue() != 0;
            boolean z15 = (i17 & 57344) == 16384;
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (z15 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C23902F2(interfaceC21233l, null);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            InterfaceC4280i interfaceC4280iM6365a = C4195a0.m6365a(interfaceC4280iM30886b, c24839u, enumC4150D1, z13, null, z14, (InterfaceC21238q) objMo31795A3, false, C13449BR.hideDescription);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(strM491l);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A4 == c26305a) {
                objMo31795A4 = new C7340n(strM491l, 13);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM6365a, false, (InterfaceC21233l) objMo31795A4);
            int iMo31756a = (int) c24154n4.f81236d.f84565j.mo31756a();
            if (iMo31756a < 0) {
                iMo31756a = 0;
            }
            InterfaceC4280i interfaceC4280iM8247a = C5646y1.m8247a(interfaceC4280iM30493b, new C5543L(iMo31756a));
            boolean z16 = ((i22 > 1048576 && c25613qMo31819i.mo31809O(c24154n4)) || (i17 & 1572864) == 1048576) | ((i17 & 112) == 32 || c25613qMo31819i.mo31797C(c2098c));
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (z16 || objMo31795A5 == c26305a) {
                objMo31795A5 = new C7352t(c24154n4, 5, c2098c);
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            int i23 = i21 << 6;
            int i24 = ((i17 >> 24) & 112) | 12582912 | (i23 & 896) | (i23 & 7168) | (i23 & 57344);
            c25613q = c25613qMo31819i;
            C24147m5.m30401a(C6966L.m9336a(C6966L.m9336a(interfaceC4280iM8247a, (InterfaceC21233l) objMo31795A5), new C6121p5(c24154n4, 7)), interfaceC6991f0, j10, j11, f11, 0.0f, null, C1853i.m3073c(728743275, true, new C23951M2(interfaceC21237p2, c2098c, c24154n4, interfaceC21237p, c1852h, interfaceC21222a, interfaceC4052G, z10), c25613qMo31819i), c25613q, i24, 96);
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(interfaceC4052G, interfaceC21222a, interfaceC21233l, interfaceC4280i, c24154n4, f10, z10, interfaceC6991f0, j10, j11, f11, interfaceC21237p, interfaceC21237p2, c1852h, i10) { // from class: w0.s2

                /* JADX INFO: renamed from: H */
                public final /* synthetic */ InterfaceC21237p f81527H;

                /* JADX INFO: renamed from: L */
                public final /* synthetic */ C1852h f81528L;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC4052G f81530b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f81531c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21233l f81532d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC4280i f81533e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ C24154n4 f81534f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ float f81535g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ boolean f81536h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC6991f0 f81537j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ long f81538k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ long f81539l;

                /* JADX INFO: renamed from: x */
                public final /* synthetic */ float f81540x;

                /* JADX INFO: renamed from: y */
                public final /* synthetic */ InterfaceC21237p f81541y;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(71);
                    C1852h c1852h2 = this.f81528L;
                    C23958N2.m30304b(this.f81529a, this.f81530b, this.f81531c, this.f81532d, this.f81533e, this.f81534f, this.f81535g, this.f81536h, this.f81537j, this.f81538k, this.f81539l, this.f81540x, this.f81541y, this.f81527H, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m30305c(final long j10, final InterfaceC21222a<Unit> interfaceC21222a, final boolean z10, final boolean z11, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC4280i interfaceC4280iM30493b;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-391613911);
        int i11 = i10 | (c25613qMo31819i.mo31816f(j10) ? 4 : 2) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16) | (c25613qMo31819i.mo31813c(z10) ? 256 : 128) | (c25613qMo31819i.mo31813c(z11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if (!c25613qMo31819i.mo31829s(i11 & 1, (i11 & 1171) != 1170)) {
            c25613qMo31819i.mo31803I();
        } else if (j10 != 16) {
            c25613qMo31819i.mo31810P(-1438582326);
            final InterfaceC25516D1 interfaceC25516D1M3487b = C2110g.m3487b(z10 ? 1.0f : 0.0f, C24006U2.m30346b(EnumC25222A.DefaultEffects, c25613qMo31819i), null, c25613qMo31819i, 0, 28);
            String strM491l = C0236h.m491l(c25613qMo31819i, R.string.close_sheet);
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            if (z11) {
                c25613qMo31819i.mo31810P(-1438283579);
                int i12 = i11 & 112;
                boolean z12 = i12 == 32;
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (z12 || objMo31795A == c26305a) {
                    objMo31795A = new a(interfaceC21222a);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                InterfaceC4280i interfaceC4280iM25265b = C19051M.m25265b(aVar, interfaceC21222a, (PointerInputEventHandler) objMo31795A);
                boolean zMo31809O = c25613qMo31819i.mo31809O(strM491l) | (i12 == 32);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C16022d(strM491l, 1, interfaceC21222a);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM25265b, true, (InterfaceC21233l) objMo31795A2);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-1437857391);
                c25613qMo31819i.m31917Y(false);
                interfaceC4280iM30493b = aVar;
            }
            InterfaceC4280i interfaceC4280iMo6436d1 = C5589f1.m8193d(aVar, 1.0f).mo6436d1(interfaceC4280iM30493b);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(interfaceC25516D1M3487b) | ((i11 & 14) == 4);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A3 == c26305a) {
                objMo31795A3 = new InterfaceC21233l() { // from class: w0.q2
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC7568e.m10047u1((InterfaceC7568e) obj, j10, 0L, 0L, C23539j.m29859g(((Number) interfaceC25516D1M3487b.getValue()).floatValue(), 0.0f, 1.0f), 0, C13449BR.drawableResId);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            C1878n.m3120c(interfaceC4280iMo6436d1, (InterfaceC21233l) objMo31795A3, c25613qMo31819i, 0);
            c25613qMo31819i.m31917Y(false);
        } else {
            c25613qMo31819i.mo31810P(-1437676103);
            c25613qMo31819i.m31917Y(false);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(j10, interfaceC21222a, z10, z11, i10) { // from class: w0.r2

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ long f81485a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21222a f81486b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f81487c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ boolean f81488d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    boolean z13 = this.f81487c;
                    boolean z14 = this.f81488d;
                    C23958N2.m30305c(this.f81485a, this.f81486b, z13, z14, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final float m30306d(InterfaceC6967M interfaceC6967M, float f10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (interfaceC6967M.mo9349c() >> 32));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (C4303q.m6514m(0.0f, Math.min(interfaceC6967M.mo6312A1(f80208a), fIntBitsToFloat), f10) / fIntBitsToFloat);
    }

    /* JADX INFO: renamed from: e */
    public static final float m30307e(InterfaceC6967M interfaceC6967M, float f10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (interfaceC6967M.mo9349c() & 4294967295L));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (C4303q.m6514m(0.0f, Math.min(interfaceC6967M.mo6312A1(f80209b), fIntBitsToFloat), f10) / fIntBitsToFloat);
    }

    /* JADX INFO: renamed from: f */
    public static final C24154n4 m30308f(boolean z10, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        boolean z11 = true;
        final boolean z12 = (i11 & 1) != 0 ? false : z10;
        Object obj = InterfaceC25604n.a.f87992a;
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (objMo31795A == obj) {
            objMo31795A = new C0348a(10);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        final InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
        final EnumC24162o4 enumC24162o4 = EnumC24162o4.Hidden;
        int i12 = (i10 & 112) | (i10 & 14) | C13449BR.showDescription;
        float f10 = C24130k4.f81134a;
        final float f11 = C23864A.f79703d;
        final float f12 = C23864A.f79704e;
        final InterfaceC4289c interfaceC4289c = (InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h);
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC4289c) | interfaceC25604n.mo31814d(f11);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A2 == obj) {
            objMo31795A2 = new InterfaceC21222a() { // from class: w0.e4
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return Float.valueOf(interfaceC4289c.mo6312A1(f11));
                }
            };
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        final InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
        boolean zMo31809O2 = interfaceC25604n.mo31809O(interfaceC4289c) | interfaceC25604n.mo31814d(f12);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31809O2 || objMo31795A3 == obj) {
            objMo31795A3 = new InterfaceC21222a() { // from class: w0.f4
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return Float.valueOf(interfaceC4289c.mo6312A1(f12));
                }
            };
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        final InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A3;
        Object[] objArr = {Boolean.valueOf(z12), interfaceC21233l, Boolean.FALSE};
        C3428u c3428u = new C3428u(new C6679D(1, (byte) 0), new C3886h0(z12, interfaceC21222a, interfaceC21222a2, interfaceC21233l));
        boolean zMo31809O3 = ((((i12 & 14) ^ 6) > 4 && interfaceC25604n.mo31813c(z12)) || (i12 & 6) == 4) | interfaceC25604n.mo31809O(interfaceC21222a) | interfaceC25604n.mo31809O(interfaceC21222a2);
        if ((((i12 & 112) ^ 48) <= 32 || !interfaceC25604n.mo31809O(interfaceC21233l)) && (i12 & 48) != 32) {
            z11 = false;
        }
        boolean zMo31813c = zMo31809O3 | z11 | interfaceC25604n.mo31813c(false);
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        if (zMo31813c || objMo31795A4 == obj) {
            Object obj2 = new InterfaceC21222a() { // from class: w0.g4
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return new C24154n4(z12, interfaceC21222a, interfaceC21222a2, enumC24162o4, interfaceC21233l);
                }
            };
            interfaceC25604n.mo31830t(obj2);
            objMo31795A4 = obj2;
        }
        return (C24154n4) C3411d.m5321b(objArr, c3428u, (InterfaceC21222a) objMo31795A4, interfaceC25604n, 0);
    }
}
