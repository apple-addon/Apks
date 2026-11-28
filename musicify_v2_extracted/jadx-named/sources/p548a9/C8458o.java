package p548a9;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p212K.C2980U;
import p214K1.C3076h;
import p228Kf.C3300f;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: a9.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C8458o {
    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d A[PHI: r1 r3
      0x009d: PHI (r1v16 int) = (r1v9 int), (r1v9 int), (r1v17 int) binds: [B:57:0x00a7, B:51:0x0099, B:52:0x009b] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r3v23 boolean) = (r3v3 boolean), (r3v2 boolean), (r3v2 boolean) binds: [B:57:0x00a7, B:51:0x0099, B:52:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:64:0x0108  */
    /* JADX WARN: Code duplicated, block: B:66:0x011d  */
    /* JADX WARN: Code duplicated, block: B:70:0x016c  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m10968a(final String title, boolean z10, int i10, final InterfaceC21222a<Unit> onClick, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        int i13;
        boolean z11;
        int i14;
        int i15;
        int i16;
        boolean z12;
        InterfaceC4280i interfaceC4280iM4801c;
        long j10;
        C25613q c25613q;
        final boolean z13;
        final int i17;
        C25550S0 c25550s0M31919a0;
        int i18;
        C19981l.m26525g(title, "title");
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(396618921);
        if ((i11 & 6) == 0) {
            i13 = (c25613qMo31819i.mo31809O(title) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i19 = i12 & 2;
        if (i19 == 0) {
            if ((i11 & 48) == 0) {
                z11 = z10;
                i13 |= c25613qMo31819i.mo31813c(z11) ? 32 : 16;
            }
            if ((i11 & C13449BR.showDescription) == 0) {
                if ((i12 & 4) == 0) {
                    i14 = i10;
                    int i20 = c25613qMo31819i.mo31815e(i14) ? 256 : 128;
                    i13 |= i20;
                } else {
                    i14 = i10;
                }
                i13 |= i20;
            } else {
                i14 = i10;
            }
            if ((i11 & 3072) == 0) {
                if (c25613qMo31819i.mo31797C(onClick)) {
                    i18 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i18 = 1024;
                }
                i13 |= i18;
            }
            if ((i13 & 1171) == 1170 || !c25613qMo31819i.mo31820j()) {
                c25613qMo31819i.m31941z0();
                if ((i11 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                    if (i19 != 0) {
                        z11 = true;
                    }
                    if ((i12 & 4) != 0) {
                        i15 = i13 & (-897);
                        i16 = 3;
                        z12 = z11;
                    }
                    c25613qMo31819i.m31918Z();
                    interfaceC4280iM4801c = InterfaceC4280i.a.f14547a;
                    InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(C5550O0.m8152j(C5589f1.m8194e(interfaceC4280iM4801c, 1.0f), 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 0.0f, 0.0f, 13), ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36233i);
                    if (z12) {
                        interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM4801c, false, null, null, onClick, 15);
                    }
                    InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(interfaceC4280iM5179f.mo6436d1(interfaceC4280iM4801c), 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_vertical_padding), 1);
                    C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36260n.m24823d(c25613qMo31819i);
                    if (z12) {
                        c25613qMo31819i.mo31810P(911787123);
                        j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                        c25613qMo31819i.m31917Y(false);
                    } else {
                        c25613qMo31819i.mo31810P(911852750);
                        j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36163C;
                        c25613qMo31819i.m31917Y(false);
                    }
                    c25613q = c25613qMo31819i;
                    C23995S5.m30325b(title, interfaceC4280iM8150h, j10, 0L, null, null, null, 0L, null, new C3076h(i16), 0L, 0, false, 0, 0, null, c25665xM24823d, c25613q, i15 & 14, (i15 >> 6) & 14, 130040);
                    z13 = z12;
                    i17 = i16;
                } else {
                    c25613qMo31819i.mo31803I();
                    if ((i12 & 4) != 0) {
                        i13 &= -897;
                    }
                }
                i15 = i13;
                z12 = z11;
                i16 = i14;
                c25613qMo31819i.m31918Z();
                interfaceC4280iM4801c = InterfaceC4280i.a.f14547a;
                InterfaceC4280i interfaceC4280iM5179f2 = C3300f.m5179f(C5550O0.m8152j(C5589f1.m8194e(interfaceC4280iM4801c, 1.0f), 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 0.0f, 0.0f, 13), ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36233i);
                if (z12) {
                    interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM4801c, false, null, null, onClick, 15);
                }
                InterfaceC4280i interfaceC4280iM8150h2 = C5550O0.m8150h(interfaceC4280iM5179f2.mo6436d1(interfaceC4280iM4801c), 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_vertical_padding), 1);
                C25665X c25665xM24823d2 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36260n.m24823d(c25613qMo31819i);
                if (z12) {
                    c25613qMo31819i.mo31810P(911787123);
                    j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(911852750);
                    j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36163C;
                    c25613qMo31819i.m31917Y(false);
                }
                c25613q = c25613qMo31819i;
                C23995S5.m30325b(title, interfaceC4280iM8150h2, j10, 0L, null, null, null, 0L, null, new C3076h(i16), 0L, 0, false, 0, 0, null, c25665xM24823d2, c25613q, i15 & 14, (i15 >> 6) & 14, 130040);
                z13 = z12;
                i17 = i16;
            } else {
                c25613qMo31819i.mo31803I();
                z13 = z11;
                i17 = i14;
                c25613q = c25613qMo31819i;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: a9.n
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i11 | 1);
                        InterfaceC21222a interfaceC21222a = onClick;
                        C8458o.m10968a(title, z13, i17, interfaceC21222a, (InterfaceC25604n) obj, iM16738m, i12);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i13 |= 48;
        z11 = z10;
        if ((i11 & C13449BR.showDescription) == 0) {
            if ((i12 & 4) == 0) {
                i14 = i10;
                if (c25613qMo31819i.mo31815e(i14)) {
                }
                i13 |= i20;
            } else {
                i14 = i10;
            }
            i13 |= i20;
        } else {
            i14 = i10;
        }
        if ((i11 & 3072) == 0) {
            if (c25613qMo31819i.mo31797C(onClick)) {
                i18 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i18 = 1024;
            }
            i13 |= i18;
        }
        if ((i13 & 1171) == 1170) {
            c25613qMo31819i.m31941z0();
            if ((i11 & 1) != 0) {
                if (i19 != 0) {
                    z11 = true;
                }
                if ((i12 & 4) != 0) {
                    i15 = i13 & (-897);
                    i16 = 3;
                    z12 = z11;
                } else {
                    i15 = i13;
                    z12 = z11;
                    i16 = i14;
                }
            } else {
                if (i19 != 0) {
                    z11 = true;
                }
                if ((i12 & 4) != 0) {
                    i15 = i13 & (-897);
                    i16 = 3;
                    z12 = z11;
                } else {
                    i15 = i13;
                    z12 = z11;
                    i16 = i14;
                }
            }
            c25613qMo31819i.m31918Z();
            interfaceC4280iM4801c = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM5179f3 = C3300f.m5179f(C5550O0.m8152j(C5589f1.m8194e(interfaceC4280iM4801c, 1.0f), 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 0.0f, 0.0f, 13), ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36233i);
            if (z12) {
                interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM4801c, false, null, null, onClick, 15);
            }
            InterfaceC4280i interfaceC4280iM8150h3 = C5550O0.m8150h(interfaceC4280iM5179f3.mo6436d1(interfaceC4280iM4801c), 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_vertical_padding), 1);
            C25665X c25665xM24823d3 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36260n.m24823d(c25613qMo31819i);
            if (z12) {
                c25613qMo31819i.mo31810P(911787123);
                j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(911852750);
                j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36163C;
                c25613qMo31819i.m31917Y(false);
            }
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(title, interfaceC4280iM8150h3, j10, 0L, null, null, null, 0L, null, new C3076h(i16), 0L, 0, false, 0, 0, null, c25665xM24823d3, c25613q, i15 & 14, (i15 >> 6) & 14, 130040);
            z13 = z12;
            i17 = i16;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i11 & 1) != 0) {
                if (i19 != 0) {
                    z11 = true;
                }
                if ((i12 & 4) != 0) {
                    i15 = i13 & (-897);
                    i16 = 3;
                    z12 = z11;
                } else {
                    i15 = i13;
                    z12 = z11;
                    i16 = i14;
                }
            } else {
                if (i19 != 0) {
                    z11 = true;
                }
                if ((i12 & 4) != 0) {
                    i15 = i13 & (-897);
                    i16 = 3;
                    z12 = z11;
                } else {
                    i15 = i13;
                    z12 = z11;
                    i16 = i14;
                }
            }
            c25613qMo31819i.m31918Z();
            interfaceC4280iM4801c = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM5179f4 = C3300f.m5179f(C5550O0.m8152j(C5589f1.m8194e(interfaceC4280iM4801c, 1.0f), 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 0.0f, 0.0f, 13), ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36233i);
            if (z12) {
                interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM4801c, false, null, null, onClick, 15);
            }
            InterfaceC4280i interfaceC4280iM8150h4 = C5550O0.m8150h(interfaceC4280iM5179f4.mo6436d1(interfaceC4280iM4801c), 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_vertical_padding), 1);
            C25665X c25665xM24823d4 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36260n.m24823d(c25613qMo31819i);
            if (z12) {
                c25613qMo31819i.mo31810P(911787123);
                j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(911852750);
                j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36163C;
                c25613qMo31819i.m31917Y(false);
            }
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(title, interfaceC4280iM8150h4, j10, 0L, null, null, null, 0L, null, new C3076h(i16), 0L, 0, false, 0, 0, null, c25665xM24823d4, c25613q, i15 & 14, (i15 >> 6) & 14, 130040);
            z13 = z12;
            i17 = i16;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: a9.n
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    InterfaceC21222a interfaceC21222a = onClick;
                    C8458o.m10968a(title, z13, i17, interfaceC21222a, (InterfaceC25604n) obj, iM16738m, i12);
                    return Unit.f64582a;
                }
            };
        }
    }
}
