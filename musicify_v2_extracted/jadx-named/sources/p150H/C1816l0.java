package p150H;

import bi.C10080s;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.ListIterator;
import kotlin.jvm.internal.C19981l;
import p108F.C1184K;
import p108F.C1195W;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2046C0;
import p170I.C2072P0;
import p170I.C2096b0;
import p170I.InterfaceC2049E;
import p253M0.C3584q;
import p253M0.C3588u;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5605l;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25512C0;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: H.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1816l0 {
    /* JADX INFO: renamed from: a */
    public static final void m3036a(C2046C0 c2046c0, InterfaceC4280i interfaceC4280i, InterfaceC2049E interfaceC2049E, InterfaceC21233l interfaceC21233l, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        InterfaceC21233l interfaceC21233l2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1877370462);
        int i11 = (i10 & 6) == 0 ? (c25613qMo31819i.mo31809O(c2046c0) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC2049E) ? 256 : 128;
        }
        int i12 = i11 | 3072;
        if ((i10 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, (i12 & 9363) != 9362)) {
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == c26305a) {
                objMo31795A = C1797d0.f5829a;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21233l interfaceC21233l3 = (InterfaceC21233l) objMo31795A;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            C2096b0 c2096b0 = c2046c0.f6622a;
            Object obj = objMo31795A2;
            if (objMo31795A2 == c26305a) {
                C3584q c3584q = new C3584q();
                c3584q.add(c2096b0.f6777b.getValue());
                c25613qMo31819i.mo31830t(c3584q);
                obj = c3584q;
            }
            C3584q c3584q2 = (C3584q) obj;
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = C1195W.m2076b();
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            C1184K c1184k = (C1184K) objMo31795A3;
            T value = c2096b0.f6777b.getValue();
            C25512C0 c25512c0 = c2046c0.f6625d;
            if (C19981l.m26521c(value, c25512c0.getValue())) {
                c25613qMo31819i.mo31810P(321145192);
                if (c3584q2.size() == 1 && C19981l.m26521c(c3584q2.get(0), c25512c0.getValue())) {
                    c25613qMo31819i.mo31810P(316295552);
                } else {
                    c25613qMo31819i.mo31810P(321279546);
                    boolean z10 = (i12 & 14) == 4;
                    Object objMo31795A4 = c25613qMo31819i.mo31795A();
                    if (z10 || objMo31795A4 == c26305a) {
                        objMo31795A4 = new C1800e0(c2046c0, 0);
                        c25613qMo31819i.mo31830t(objMo31795A4);
                    }
                    C10080s.m14407K(c3584q2, (InterfaceC21233l) objMo31795A4);
                    c1184k.m2040g();
                }
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(316295552);
            }
            c25613qMo31819i.m31917Y(false);
            if (c1184k.m2069a(c25512c0.getValue())) {
                c25613qMo31819i.mo31810P(316295552);
            } else {
                c25613qMo31819i.mo31810P(321536443);
                ListIterator listIterator = c3584q2.listIterator();
                int i13 = 0;
                while (true) {
                    C3588u c3588u = (C3588u) listIterator;
                    if (!c3588u.hasNext()) {
                        i13 = -1;
                        break;
                    } else if (C19981l.m26521c(interfaceC21233l3.invoke(c3588u.next()), interfaceC21233l3.invoke(c25512c0.getValue()))) {
                        break;
                    } else {
                        i13++;
                    }
                }
                if (i13 == -1) {
                    c3584q2.add(c25512c0.getValue());
                } else {
                    c3584q2.set(i13, c25512c0.getValue());
                }
                c1184k.m2040g();
                int size = c3584q2.size();
                for (int i14 = 0; i14 < size; i14++) {
                    Object obj2 = c3584q2.get(i14);
                    c1184k.m2046m(obj2, C1853i.m3073c(-934471669, true, new C1812j0(c2046c0, interfaceC2049E, obj2, c1852h), c25613qMo31819i));
                }
            }
            c25613qMo31819i.m31917Y(false);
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
            c25613qMo31819i.mo31810P(-1312707512);
            int size2 = c3584q2.size();
            for (int i15 = 0; i15 < size2; i15++) {
                Object obj3 = c3584q2.get(i15);
                c25613qMo31819i.mo31800F(1171574969, interfaceC21233l3.invoke(obj3));
                InterfaceC21237p interfaceC21237p = (InterfaceC21237p) c1184k.m2072d(obj3);
                if (interfaceC21237p == null) {
                    c25613qMo31819i.mo31810P(1959122128);
                } else {
                    c25613qMo31819i.mo31810P(1171576145);
                    interfaceC21237p.invoke(c25613qMo31819i, 0);
                }
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(false);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            interfaceC21233l2 = interfaceC21233l3;
        } else {
            c25613qMo31819i.mo31803I();
            interfaceC21233l2 = interfaceC21233l;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C1814k0(c2046c0, interfaceC4280i, interfaceC2049E, interfaceC21233l2, c1852h, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x006e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x0077  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0083  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x008e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x0096  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m3037b(Object obj, InterfaceC4280i interfaceC4280i, InterfaceC2049E interfaceC2049E, String str, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        int i12;
        String str2;
        boolean z10;
        InterfaceC4280i interfaceC4280i2;
        String str3;
        C25550S0 c25550s0M31919a0;
        String str4;
        int i13;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-513216493);
        if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(obj) : c25613qMo31819i.mo31797C(obj) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC2049E) ? 256 : 128;
        }
        int i15 = i11 & 8;
        if (i15 == 0) {
            if ((i10 & 3072) == 0) {
                str2 = str;
                i12 |= c25613qMo31819i.mo31809O(str2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i10 & 24576) == 0) {
                if (c25613qMo31819i.mo31797C(c1852h)) {
                    i13 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i13 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i13;
            }
            if ((i12 & 9363) != 9362) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c25613qMo31819i.mo31829s(i12 & 1, z10)) {
                if (i14 != 0) {
                    interfaceC4280i = InterfaceC4280i.a.f14547a;
                }
                InterfaceC4280i interfaceC4280i3 = interfaceC4280i;
                if (i15 != 0) {
                    str4 = "Crossfade";
                } else {
                    str4 = str2;
                }
                m3036a(C2072P0.m3422e(obj, str4, c25613qMo31819i, (i12 & 14) | ((i12 >> 6) & 112), 0), interfaceC4280i3, interfaceC2049E, null, c1852h, c25613qMo31819i, i12 & 58352);
                str3 = str4;
                interfaceC4280i2 = interfaceC4280i3;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC4280i2 = interfaceC4280i;
                str3 = str2;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new C1794c0(obj, interfaceC4280i2, interfaceC2049E, str3, c1852h, i10, i11);
            }
        }
        i12 |= 3072;
        str2 = str;
        if ((i10 & 24576) == 0) {
            if (c25613qMo31819i.mo31797C(c1852h)) {
                i13 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i13 = C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 |= i13;
        }
        if ((i12 & 9363) != 9362) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, z10)) {
            if (i14 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            InterfaceC4280i interfaceC4280i4 = interfaceC4280i;
            if (i15 != 0) {
                str4 = "Crossfade";
            } else {
                str4 = str2;
            }
            m3036a(C2072P0.m3422e(obj, str4, c25613qMo31819i, (i12 & 14) | ((i12 >> 6) & 112), 0), interfaceC4280i4, interfaceC2049E, null, c1852h, c25613qMo31819i, i12 & 58352);
            str3 = str4;
            interfaceC4280i2 = interfaceC4280i4;
        } else {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
            str3 = str2;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C1794c0(obj, interfaceC4280i2, interfaceC2049E, str3, c1852h, i10, i11);
        }
    }
}
