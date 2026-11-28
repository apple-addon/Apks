package la;

import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.commerce.activities.C11270h;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20689h;
import mh.C20704w;
import mh.C20705x;
import p032Ba.C0307c;
import p089E1.C0953M;
import p116F7.C1322e;
import p151H0.C1853i;
import p212K.C2942A0;
import p212K.C2980U;
import p214K1.C3076h;
import p228Kf.C3300f;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p363R6.C5033b;
import p368Rb.C5054I;
import p368Rb.C5055a;
import p368Rb.C5068n;
import p377S.C5559T0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.InterfaceC5577b1;
import p424U5.C6618B;
import p430Ub.C6747r;
import p438V0.C7010r;
import p438V0.C7017y;
import p539a0.C8364g;
import p539a0.C8365h;
import p568bc.C9922g;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p888u1.C23398c;
import p920w0.C23878C;
import p920w0.C23941L;
import p920w0.C23995S5;
import p921w1.C24271l;
import p921w1.C24281v;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: la.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20286t0 {

    /* JADX INFO: renamed from: la.t0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f65816a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f65817b;

        public a(int i10, long j10) {
            this.f65816a = i10;
            this.f65817b = j10;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5577b1 Button = interfaceC5577b1;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(Button, "$this$Button");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C2942A0.m4779a(C23398c.m29691a(this.f65816a, interfaceC25604n2, 0), null, null, null, InterfaceC20527k.a.f66631b, 0.0f, new C7010r(this.f65817b, 5), interfaceC25604n2, 24632, 44);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x0157  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m26770a(final InterfaceC21222a<Unit> onClick, final int i10, final String label, final long j10, final long j11, final float f10, InterfaceC4280i interfaceC4280i, boolean z10, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        int i13;
        boolean z11;
        boolean z12;
        float f11;
        boolean z13;
        Object objMo31795A;
        InterfaceC4280i interfaceC4280i2;
        final boolean z14;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(onClick, "onClick");
        C19981l.m26525g(label, "label");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-463224102);
        if ((i11 & 6) == 0) {
            i13 = (c25613qMo31819i.mo31797C(onClick) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31815e(i10) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31809O(label) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c25613qMo31819i.mo31816f(j10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= c25613qMo31819i.mo31816f(j11) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            i13 |= c25613qMo31819i.mo31814d(f10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i14 = 1572864 | i13;
        int i15 = i12 & 128;
        if (i15 == 0) {
            if ((12582912 & i11) == 0) {
                z11 = z10;
                i14 |= c25613qMo31819i.mo31813c(z11) ? 8388608 : 4194304;
            }
            if ((4793491 & i14) == 4793490 || !c25613qMo31819i.mo31820j()) {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(aVar, f10);
                if (z12) {
                    f11 = 1.0f;
                } else {
                    f11 = 0.35f;
                }
                InterfaceC4280i interfaceC4280iM7328d = C5033b.m7328d(interfaceC4280iM8203n, f11);
                c25613qMo31819i.mo31810P(89586067);
                if ((i14 & 896) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z13 || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C6618B(label, 2);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                interfaceC4280i2 = aVar;
                int i16 = i14;
                float f12 = 0;
                boolean z15 = z12;
                C23941L.m30292a(onClick, C24281v.m30493b(interfaceC4280iM7328d, false, (InterfaceC21233l) objMo31795A), z15, C8365h.f29043a, C23878C.m30270a(j11, j10, j11, j10, c25613qMo31819i, 0), C23878C.m30271b(f12, 30), null, new C5559T0(f12, f12, f12, f12), null, C1853i.m3073c(-241548598, true, new a(i10, j10), c25613qMo31819i), c25613qMo31819i, (i16 & 14) | 817889280 | ((i16 >> 15) & 896), 320);
                c25613qMo31819i = c25613qMo31819i;
                z14 = z15;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC4280i2 = interfaceC4280i;
                z14 = z11;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                final InterfaceC4280i interfaceC4280i3 = interfaceC4280i2;
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.s0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i11 | 1);
                        boolean z16 = z14;
                        C20286t0.m26770a(onClick, i10, label, j10, j11, f10, interfaceC4280i3, z16, (InterfaceC25604n) obj, iM16738m, i12);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i14 = 14155776 | i13;
        z11 = z10;
        if ((4793491 & i14) == 4793490) {
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            if (i15 != 0) {
                z12 = true;
            } else {
                z12 = z11;
            }
            InterfaceC4280i interfaceC4280iM8203n2 = C5589f1.m8203n(aVar2, f10);
            if (z12) {
                f11 = 1.0f;
            } else {
                f11 = 0.35f;
            }
            InterfaceC4280i interfaceC4280iM7328d2 = C5033b.m7328d(interfaceC4280iM8203n2, f11);
            c25613qMo31819i.mo31810P(89586067);
            if ((i14 & 896) == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z13) {
                objMo31795A = new C6618B(label, 2);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C6618B(label, 2);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            interfaceC4280i2 = aVar2;
            int i17 = i14;
            float f13 = 0;
            boolean z16 = z12;
            C23941L.m30292a(onClick, C24281v.m30493b(interfaceC4280iM7328d2, false, (InterfaceC21233l) objMo31795A), z16, C8365h.f29043a, C23878C.m30270a(j11, j10, j11, j10, c25613qMo31819i, 0), C23878C.m30271b(f13, 30), null, new C5559T0(f13, f13, f13, f13), null, C1853i.m3073c(-241548598, true, new a(i10, j10), c25613qMo31819i), c25613qMo31819i, (i17 & 14) | 817889280 | ((i17 >> 15) & 896), 320);
            c25613qMo31819i = c25613qMo31819i;
            z14 = z16;
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            if (i15 != 0) {
                z12 = true;
            } else {
                z12 = z11;
            }
            InterfaceC4280i interfaceC4280iM8203n3 = C5589f1.m8203n(aVar3, f10);
            if (z12) {
                f11 = 1.0f;
            } else {
                f11 = 0.35f;
            }
            InterfaceC4280i interfaceC4280iM7328d3 = C5033b.m7328d(interfaceC4280iM8203n3, f11);
            c25613qMo31819i.mo31810P(89586067);
            if ((i14 & 896) == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z13) {
                objMo31795A = new C6618B(label, 2);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C6618B(label, 2);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            interfaceC4280i2 = aVar3;
            int i18 = i14;
            float f14 = 0;
            boolean z17 = z12;
            C23941L.m30292a(onClick, C24281v.m30493b(interfaceC4280iM7328d3, false, (InterfaceC21233l) objMo31795A), z17, C8365h.f29043a, C23878C.m30270a(j11, j10, j11, j10, c25613qMo31819i, 0), C23878C.m30271b(f14, 30), null, new C5559T0(f14, f14, f14, f14), null, C1853i.m3073c(-241548598, true, new a(i10, j10), c25613qMo31819i), c25613qMo31819i, (i18 & 14) | 817889280 | ((i18 >> 15) & 896), 320);
            c25613qMo31819i = c25613qMo31819i;
            z14 = z17;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC4280i interfaceC4280i4 = interfaceC4280i2;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.s0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    boolean z18 = z14;
                    C20286t0.m26770a(onClick, i10, label, j10, j11, f10, interfaceC4280i4, z18, (InterfaceC25604n) obj, iM16738m, i12);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m26771b(int i10, InterfaceC4280i.a aVar, String title, InterfaceC25604n interfaceC25604n) {
        C25613q c25613q;
        InterfaceC4280i.a aVar2;
        C19981l.m26525g(title, "title");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1124777993);
        int i11 = (c25613qMo31819i.mo31809O(title) ? 4 : 2) | i10 | 48;
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
            aVar2 = aVar;
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i);
            c25613q = c25613qMo31819i;
            aVar2 = aVar3;
            C23995S5.m30325b(title, aVar2, C5055a.m7355f(c25613q), 0L, null, null, null, 0L, null, new C3076h(3), 0L, 2, false, 2, 1, null, c25665xM24823d, c25613q, i11 & 126, 221568, 76792);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C11270h(title, aVar2, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m26772c(InterfaceC4280i.a aVar, String text, C20704w c20704w, InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        InterfaceC4280i.a aVar2;
        C19981l.m26525g(text, "text");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1858623110);
        int i11 = i10 | 6;
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(text) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c20704w) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
            aVar2 = aVar;
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            long jM7355f = C5055a.m7355f(c25613qMo31819i);
            C20280r0 c20280r0 = new C20280r0(C7017y.f23608e);
            C8364g c8364gM10884a = C8365h.m10884a(C20155F1.f65172c);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.show_concerts);
            InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(aVar3, c8364gM10884a);
            c25613qMo31819i.mo31810P(2145161160);
            boolean z10 = (i11 & 112) == 32;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C1322e(text, 6);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iMo6436d1 = C24281v.m30493b(interfaceC4280iM5179f, true, (InterfaceC21233l) objMo31795A).mo6436d1(interfaceC21222a != null ? C2980U.m4801c(aVar3, false, strM6520s, new C24271l(0), interfaceC21222a, 9) : aVar3);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iMo6436d1, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar4);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C5620q c5620q = C5620q.f19077a;
            c25613qMo31819i.mo31810P(-373234573);
            if (C5054I.m7349e(c25613qMo31819i)) {
                C0953M.m1662c(C20689h.m27240b(c5620q.m8229b(), c20704w, new C20705x(20, 24, C7017y.f23611h, C10085x.f36819a), null, 4), c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C6747r.m9056a(null, c20280r0, null, C1853i.m3073c(-41464357, true, new C20289u0(jM7355f, text), c25613qMo31819i), c25613q, 1600896, 33);
            c25613q.m31917Y(true);
            aVar2 = aVar3;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C0307c(aVar2, text, c20704w, interfaceC21222a, i10, 1);
        }
    }
}
