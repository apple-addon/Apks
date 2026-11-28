package p389Sb;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p195J3.C2533x;
import p214K1.C3076h;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5647z;
import p568bc.C9916a;
import p568bc.C9922g;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: Sb.Z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5997Z0 {
    /* JADX INFO: renamed from: a */
    public static final void m8383a(InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(542588216);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(null) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5990Y0(interfaceC4280i, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x0068  */
    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0093  */
    /* JADX WARN: Code duplicated, block: B:41:0x0097  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:48:0x0103  */
    /* JADX WARN: Code duplicated, block: B:49:0x017a  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m8384b(final int i10, final int i11, InterfaceC4280i interfaceC4280i, final String message, String str, InterfaceC25604n interfaceC25604n) {
        InterfaceC4280i interfaceC4280i2;
        int i12;
        String str2;
        int i13;
        int i14;
        int i15;
        InterfaceC4280i.a aVar;
        InterfaceC4280i interfaceC4280i3;
        String str3;
        C20956E.a aVar2;
        InterfaceC4280i interfaceC4280i4;
        C25613q c25613q;
        String str4;
        int i16;
        InterfaceC4280i interfaceC4280i5;
        boolean z10;
        C25613q c25613q2;
        final String str5;
        final InterfaceC4280i interfaceC4280i6;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(message, "message");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1589194373);
        int i17 = i10 | (c25613qMo31819i.mo31809O(message) ? 4 : 2);
        int i18 = i11 & 2;
        if (i18 == 0) {
            if ((i10 & 48) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i17 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 32 : 16;
            }
            i12 = i11 & 4;
            if (i12 != 0) {
                i14 = i17 | C13449BR.showDescription;
                str2 = str;
            } else {
                str2 = str;
                if (c25613qMo31819i.mo31809O(str2)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i14 = i17 | i13;
            }
            i15 = i14 | 3072;
            if ((i15 & 1171) == 1170 || !c25613qMo31819i.mo31820j()) {
                aVar = InterfaceC4280i.a.f14547a;
                if (i18 != 0) {
                    interfaceC4280i3 = aVar;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i12 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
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
                InterfaceC4280i interfaceC4280iM8148f = C5550O0.m8148f(C5589f1.m8209t(interfaceC4280i3, 0.0f, C6005a1.f20278b, 1), C6005a1.f20279c);
                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14533n, c25613qMo31819i, 54);
                interfaceC4280i4 = interfaceC4280i3;
                int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8148f, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
                c25613qMo31819i.mo31810P(-725829861);
                if (str3 != null) {
                    InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar, 0.0f, 0.0f, 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.smaller_margin_3), 7);
                    C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36252f.m24823d(c25613qMo31819i);
                    int i19 = (i15 >> 6) & 14;
                    String str6 = str3;
                    interfaceC4280i5 = interfaceC4280i4;
                    i16 = i15;
                    z10 = false;
                    C23995S5.m30325b(str6, interfaceC4280iM8152j, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, i19, 0, 130040);
                    str4 = str6;
                    c25613q = c25613qMo31819i;
                } else {
                    c25613q = c25613qMo31819i;
                    str4 = str3;
                    i16 = i15;
                    interfaceC4280i5 = interfaceC4280i4;
                    z10 = false;
                }
                c25613q.m31917Y(z10);
                C25613q c25613q3 = c25613q;
                C23995S5.m30325b(message, null, ((C9916a) c25613q.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) c25613q.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613q), c25613q3, i16 & 14, 0, 130042);
                c25613q2 = c25613q3;
                m8383a(C5550O0.m8152j(aVar, 0.0f, C6005a1.f20277a, 0.0f, 0.0f, 13), c25613q2, 54);
                c25613q2.m31917Y(true);
                c25613q2.m31917Y(true);
                str5 = str4;
                interfaceC4280i6 = interfaceC4280i5;
            } else {
                c25613qMo31819i.mo31803I();
                c25613q2 = c25613qMo31819i;
                interfaceC4280i6 = interfaceC4280i2;
                str5 = str2;
            }
            c25550s0M31919a0 = c25613q2.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.X0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        String str7 = str5;
                        int i20 = i11;
                        String str8 = message;
                        C5997Z0.m8384b(iM16738m, i20, interfaceC4280i6, str8, str7, (InterfaceC25604n) obj);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i17 |= 48;
        interfaceC4280i2 = interfaceC4280i;
        i12 = i11 & 4;
        if (i12 != 0) {
            i14 = i17 | C13449BR.showDescription;
            str2 = str;
        } else {
            str2 = str;
            if (c25613qMo31819i.mo31809O(str2)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i14 = i17 | i13;
        }
        i15 = i14 | 3072;
        if ((i15 & 1171) == 1170) {
            aVar = InterfaceC4280i.a.f14547a;
            if (i18 != 0) {
                interfaceC4280i3 = aVar;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
            }
            if (i12 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(aVar, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar2 = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar2, c25613qMo31819i);
            InterfaceC21000g.a.e eVar2 = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar2, c25613qMo31819i);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            InterfaceC21000g.a.b bVar2 = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf2, bVar2);
            InterfaceC21000g.a.C26255a c26255a2 = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a2);
            InterfaceC21000g.a.d dVar2 = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar2, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8148f2 = C5550O0.m8148f(C5589f1.m8209t(interfaceC4280i3, 0.0f, C6005a1.f20278b, 1), C6005a1.f20279c);
            C5647z c5647zM8244a2 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14533n, c25613qMo31819i, 54);
            interfaceC4280i4 = interfaceC4280i3;
            int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM8148f2, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar2, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T4, eVar2, c25613qMo31819i);
            C2533x.m4044f(iHashCode4, c25613qMo31819i, bVar2, c25613qMo31819i, c26255a2);
            C25528H1.m31692c(interfaceC4280iM6435c4, dVar2, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-725829861);
            if (str3 != null) {
                InterfaceC4280i interfaceC4280iM8152j2 = C5550O0.m8152j(aVar, 0.0f, 0.0f, 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.smaller_margin_3), 7);
                C25665X c25665xM24823d2 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36252f.m24823d(c25613qMo31819i);
                int i110 = (i15 >> 6) & 14;
                String str7 = str3;
                interfaceC4280i5 = interfaceC4280i4;
                i16 = i15;
                z10 = false;
                C23995S5.m30325b(str7, interfaceC4280iM8152j2, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d2, c25613qMo31819i, i110, 0, 130040);
                str4 = str7;
                c25613q = c25613qMo31819i;
            } else {
                c25613q = c25613qMo31819i;
                str4 = str3;
                i16 = i15;
                interfaceC4280i5 = interfaceC4280i4;
                z10 = false;
            }
            c25613q.m31917Y(z10);
            C25613q c25613q4 = c25613q;
            C23995S5.m30325b(message, null, ((C9916a) c25613q.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) c25613q.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613q), c25613q4, i16 & 14, 0, 130042);
            c25613q2 = c25613q4;
            m8383a(C5550O0.m8152j(aVar, 0.0f, C6005a1.f20277a, 0.0f, 0.0f, 13), c25613q2, 54);
            c25613q2.m31917Y(true);
            c25613q2.m31917Y(true);
            str5 = str4;
            interfaceC4280i6 = interfaceC4280i5;
        } else {
            aVar = InterfaceC4280i.a.f14547a;
            if (i18 != 0) {
                interfaceC4280i3 = aVar;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
            }
            if (i12 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode5 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T5 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c5 = C4279h.m6435c(aVar, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar3 = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d3, cVar3, c25613qMo31819i);
            InterfaceC21000g.a.e eVar3 = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T5, eVar3, c25613qMo31819i);
            Integer numValueOf3 = Integer.valueOf(iHashCode5);
            InterfaceC21000g.a.b bVar3 = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf3, bVar3);
            InterfaceC21000g.a.C26255a c26255a3 = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a3);
            InterfaceC21000g.a.d dVar3 = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c5, dVar3, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8148f3 = C5550O0.m8148f(C5589f1.m8209t(interfaceC4280i3, 0.0f, C6005a1.f20278b, 1), C6005a1.f20279c);
            C5647z c5647zM8244a3 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14533n, c25613qMo31819i, 54);
            interfaceC4280i4 = interfaceC4280i3;
            int iHashCode6 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T6 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c6 = C4279h.m6435c(interfaceC4280iM8148f3, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a3, cVar3, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T6, eVar3, c25613qMo31819i);
            C2533x.m4044f(iHashCode6, c25613qMo31819i, bVar3, c25613qMo31819i, c26255a3);
            C25528H1.m31692c(interfaceC4280iM6435c6, dVar3, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-725829861);
            if (str3 != null) {
                InterfaceC4280i interfaceC4280iM8152j3 = C5550O0.m8152j(aVar, 0.0f, 0.0f, 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.smaller_margin_3), 7);
                C25665X c25665xM24823d3 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36252f.m24823d(c25613qMo31819i);
                int i111 = (i15 >> 6) & 14;
                String str8 = str3;
                interfaceC4280i5 = interfaceC4280i4;
                i16 = i15;
                z10 = false;
                C23995S5.m30325b(str8, interfaceC4280iM8152j3, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d3, c25613qMo31819i, i111, 0, 130040);
                str4 = str8;
                c25613q = c25613qMo31819i;
            } else {
                c25613q = c25613qMo31819i;
                str4 = str3;
                i16 = i15;
                interfaceC4280i5 = interfaceC4280i4;
                z10 = false;
            }
            c25613q.m31917Y(z10);
            C25613q c25613q5 = c25613q;
            C23995S5.m30325b(message, null, ((C9916a) c25613q.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) c25613q.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613q), c25613q5, i16 & 14, 0, 130042);
            c25613q2 = c25613q5;
            m8383a(C5550O0.m8152j(aVar, 0.0f, C6005a1.f20277a, 0.0f, 0.0f, 13), c25613q2, 54);
            c25613q2.m31917Y(true);
            c25613q2.m31917Y(true);
            str5 = str4;
            interfaceC4280i6 = interfaceC4280i5;
        }
        c25550s0M31919a0 = c25613q2.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.X0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    String str9 = str5;
                    int i20 = i11;
                    String str10 = message;
                    C5997Z0.m8384b(iM16738m, i20, interfaceC4280i6, str10, str9, (InterfaceC25604n) obj);
                    return Unit.f64582a;
                }
            };
        }
    }
}
