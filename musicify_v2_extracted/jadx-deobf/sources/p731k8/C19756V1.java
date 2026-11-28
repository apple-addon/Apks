package p731k8;

import bi.C10075n;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import java.time.LocalDateTime;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p212K.C2949E;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5055a;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p389Sb.C5968V;
import p424U5.C6629M;
import p438V0.C7017y;
import p539a0.C8364g;
import p568bc.C9921f;
import p568bc.C9922g;
import p568bc.C9927l;
import p656g8.C18688a;
import p709j7.EnumC19326a;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23955N;
import p920w0.C23996T;
import p921w1.C24281v;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: k8.V1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19756V1 {
    /* JADX INFO: renamed from: a */
    public static final void m26294a(final InterfaceC4280i interfaceC4280i, final String str, final String str2, final String str3, final String str4, final LocalDateTime localDateTime, final String str5, final C7017y c7017y, final float f10, final C8364g artworkShape, EnumC19326a enumC19326a, final int i10, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        String str6;
        LocalDateTime localDateTime2;
        String str7;
        C7017y c7017y2;
        float f11;
        C25613q c25613q;
        final EnumC19326a enumC19326a2;
        C19981l.m26525g(artworkShape, "artworkShape");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1843617781);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str3) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            str6 = str4;
            i12 |= c25613qMo31819i.mo31809O(str6) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        } else {
            str6 = str4;
        }
        if ((196608 & i11) == 0) {
            localDateTime2 = localDateTime;
            i12 |= c25613qMo31819i.mo31797C(localDateTime2) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            localDateTime2 = localDateTime;
        }
        if ((1572864 & i11) == 0) {
            str7 = str5;
            i12 |= c25613qMo31819i.mo31809O(str7) ? 1048576 : 524288;
        } else {
            str7 = str5;
        }
        if ((12582912 & i11) == 0) {
            c7017y2 = c7017y;
            i12 |= c25613qMo31819i.mo31809O(c7017y2) ? 8388608 : 4194304;
        } else {
            c7017y2 = c7017y;
        }
        if ((100663296 & i11) == 0) {
            f11 = f10;
            i12 |= c25613qMo31819i.mo31814d(f11) ? 67108864 : 33554432;
        } else {
            f11 = f10;
        }
        if ((i11 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i12 |= c25613qMo31819i.mo31809O(artworkShape) ? 536870912 : 268435456;
        }
        int i13 = (c25613qMo31819i.mo31815e(i10) ? ' ' : (char) 16) | 6;
        if ((i12 & 306783379) == 306783378 && (i13 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            enumC19326a2 = enumC19326a;
            c25613q = c25613qMo31819i;
        } else {
            EnumC19326a enumC19326a3 = EnumC19326a.SPECIFIC_RECTANGLE;
            C8364g c8364g = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36234j;
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36267u.m24823d(c25613qMo31819i);
            C25665X c25665xM24823d2 = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36269w.m24823d(c25613qMo31819i);
            C25665X c25665xM24823d3 = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36245I.m24823d(c25613qMo31819i);
            long jM7355f = C5055a.m7355f(c25613qMo31819i);
            long jM7356g = C5055a.m7356g(0L, c25613qMo31819i, 1);
            c25613qMo31819i.mo31810P(-2005299658);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C5968V.a(40, new C18688a(C4303q.m6512k(9), R.font.semibold, 20, C4303q.m6512k(10)), new C18688a(C4303q.m6512k(25), R.font.medium, 20, C4303q.m6512k(25)), 6, 3, 2);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C5968V.a aVar = (C5968V.a) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            String strM14454j0 = C10083v.m14454j0(C10075n.m14356P(new String[]{str, str2, str3, str4}), ", ", null, null, null, 62);
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(C5589f1.m8194e(interfaceC4280i, 1.0f), ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b, C19759W1.f63874e);
            c25613qMo31819i.mo31810P(-2005286314);
            boolean zMo31809O = c25613qMo31819i.mo31809O(strM14454j0);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                objMo31795A2 = new C6629M(strM14454j0, 1);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(C24281v.m30493b(interfaceC4280iM8149g, false, (InterfaceC21233l) objMo31795A2), "concert_hub_spotlight_lockup", c25613qMo31819i);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM19296b, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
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
            c25613qMo31819i.mo31810P(-19234752);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                long j10 = C19759W1.f63873d;
                long j11 = C7017y.f23612i;
                objMo31795A3 = new C23955N(j10, j11, j10, j11);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C23996T.m30327a(C2949E.m4782a(C19759W1.f63871b, C19759W1.f63872c, C5589f1.m8197h(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), C19759W1.f63870a, 0.0f, 2), c8364g), c8364g, (C23955N) objMo31795A3, null, null, C1853i.m3073c(1900177099, true, new C19753U1(enumC19326a3, str7, f11, artworkShape, c7017y2, i10, localDateTime2, aVar, str, jM7356g, c25665xM24823d3, str2, jM7355f, c25665xM24823d, str3, c25665xM24823d2, str6), c25613qMo31819i), c25613qMo31819i, 196992, 24);
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(true);
            enumC19326a2 = enumC19326a3;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.T1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    LocalDateTime localDateTime3 = localDateTime;
                    EnumC19326a enumC19326a4 = enumC19326a2;
                    int i14 = i10;
                    C19756V1.m26294a(interfaceC4280i, str, str2, str3, str4, localDateTime3, str5, c7017y, f10, artworkShape, enumC19326a4, i14, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
