package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p104Eg.C1097b;
import p151H0.C1853i;
import p293O.InterfaceC4259v1;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p356R.C4907d;
import p368Rb.C5046A;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5641x;
import p377S.C5647z;
import p466W8.C7428e;
import p466W8.EnumC7426c;
import p466W8.EnumC7427d;
import p477X.C7527O;
import p477X.C7535X;
import p477X.C7541d;
import p568bc.C9927l;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.I4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5883I4 {

    /* JADX INFO: renamed from: Sb.I4$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19831a;

        static {
            int[] iArr = new int[EnumC7426c.values().length];
            try {
                iArr[EnumC7426c.f25134a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7426c.f25140d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f19831a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m8336a(InterfaceC4280i interfaceC4280i, final String str, C5965U3 c5965u3, final List entities, final EnumC7426c gridStyle, int i10, boolean z10, boolean z11, boolean z12, String str2, C5046A c5046a, InterfaceC21222a interfaceC21222a, final InterfaceC21238q onLockupClicked, final InterfaceC21237p onLockupLongClicked, boolean z13, InterfaceC25604n interfaceC25604n, final int i11, final int i12, final int i13) {
        InterfaceC4280i interfaceC4280i2;
        int i14;
        int i15;
        int i16;
        boolean z14;
        int i17;
        boolean z15;
        boolean z16;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        InterfaceC21222a interfaceC21222a2;
        C5046A c5046a2;
        InterfaceC21222a interfaceC21222a3;
        boolean z17;
        String str3;
        C5046A c5046a3;
        int i24;
        InterfaceC4280i interfaceC4280i3;
        C5965U3 c5965u4;
        C5965U3 c5965u5;
        boolean z18;
        C25613q c25613q;
        final int i25;
        final String str4;
        final boolean z19;
        final boolean z20;
        final boolean z21;
        final InterfaceC21222a interfaceC21222a4;
        final InterfaceC4280i interfaceC4280i4;
        final C5046A c5046a4;
        final boolean z22;
        final C5965U3 c5965u6;
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(gridStyle, "gridStyle");
        C19981l.m26525g(onLockupClicked, "onLockupClicked");
        C19981l.m26525g(onLockupLongClicked, "onLockupLongClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-763184458);
        int i26 = i13 & 1;
        if (i26 != 0) {
            i14 = i11 | 6;
            interfaceC4280i2 = interfaceC4280i;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i14 = i11 | (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 4 : 2);
        }
        int i27 = i14 | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | 1408;
        boolean zMo31797C = c25613qMo31819i.mo31797C(entities);
        int i28 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        int i29 = i27 | (zMo31797C ? 16384 : C16311C.ROLE_FLAG_EASY_TO_READ);
        int i30 = i11 & 196608;
        int i31 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        if (i30 == 0) {
            i29 |= c25613qMo31819i.mo31809O(gridStyle) ? 131072 : 65536;
        }
        int i32 = i13 & 64;
        if (i32 != 0) {
            i16 = i29 | 1572864;
            i15 = i10;
        } else {
            i15 = i10;
            i16 = i29 | (c25613qMo31819i.mo31815e(i15) ? 1048576 : 524288);
        }
        int i33 = i13 & 128;
        if (i33 != 0) {
            i17 = i16 | 12582912;
            z14 = z10;
        } else {
            z14 = z10;
            i17 = i16 | (c25613qMo31819i.mo31813c(z14) ? 8388608 : 4194304);
        }
        if ((i11 & 100663296) == 0) {
            if ((i13 & 256) == 0) {
                z15 = z11;
                int i34 = c25613qMo31819i.mo31813c(z15) ? 67108864 : 33554432;
                i17 |= i34;
            } else {
                z15 = z11;
            }
            i17 |= i34;
        } else {
            z15 = z11;
        }
        int i35 = i13 & 512;
        if (i35 != 0) {
            i18 = i17 | C16311C.ENCODING_PCM_32BIT;
            z16 = z12;
        } else {
            z16 = z12;
            i18 = i17 | (c25613qMo31819i.mo31813c(z16) ? 536870912 : 268435456);
        }
        int i36 = i13 & 1024;
        if (i36 != 0) {
            i19 = 6;
        } else if ((i12 & 6) == 0) {
            i19 = i12 | (c25613qMo31819i.mo31809O(str2) ? 4 : 2);
        } else {
            i19 = i12;
        }
        int i37 = i13 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        if (i37 != 0) {
            i20 = i19 | 48;
        } else {
            i20 = i19 | (c25613qMo31819i.mo31809O(c5046a) ? 32 : 16);
        }
        int i38 = i20;
        int i39 = i13 & 4096;
        if (i39 != 0) {
            i21 = i38 | C13449BR.showDescription;
        } else {
            i21 = i38 | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 256 : 128);
        }
        int i40 = i21 | (c25613qMo31819i.mo31797C(onLockupClicked) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if (!c25613qMo31819i.mo31797C(onLockupLongClicked)) {
            i28 = C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i41 = i40 | i28;
        int i42 = i13 & 32768;
        if (i42 != 0) {
            i22 = i41 | 196608;
        } else {
            if (c25613qMo31819i.mo31813c(z13)) {
                i31 = 131072;
            }
            i22 = i41 | i31;
        }
        if ((i18 & 306783379) == 306783378 && (i22 & 74899) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a4 = interfaceC21222a;
            z19 = z13;
            c25613q = c25613qMo31819i;
            z21 = z16;
            interfaceC4280i4 = interfaceC4280i2;
            z20 = z14;
            z22 = z15;
            str4 = str2;
            c5046a4 = c5046a;
            i25 = i15;
            c5965u6 = c5965u3;
        } else {
            c25613qMo31819i.m31941z0();
            int i43 = i11 & 1;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            if (i43 == 0 || c25613qMo31819i.m31925g0()) {
                if (i26 != 0) {
                    interfaceC4280i2 = aVar;
                }
                C5965U3 c5965u3M8374a = C5972V3.m8374a(c25613qMo31819i);
                int i44 = i18 & (-7169);
                if (i32 != 0) {
                    i15 = 1;
                }
                if (i33 != 0) {
                    z14 = false;
                }
                if ((i13 & 256) != 0) {
                    i23 = i18 & (-234888193);
                    z15 = z14;
                } else {
                    i23 = i44;
                }
                if (i35 != 0) {
                    z16 = false;
                }
                String str5 = i36 != 0 ? null : str2;
                if (i37 != 0) {
                    interfaceC21222a2 = null;
                    c5046a2 = new C5046A((String) null, 3);
                } else {
                    interfaceC21222a2 = null;
                    c5046a2 = c5046a;
                }
                interfaceC21222a3 = i39 != 0 ? interfaceC21222a2 : interfaceC21222a;
                z17 = i42 != 0 ? false : z13;
                str3 = str5;
                c5046a3 = c5046a2;
                i24 = i15;
                interfaceC4280i3 = interfaceC4280i2;
                c5965u4 = c5965u3M8374a;
            } else {
                c25613qMo31819i.mo31803I();
                int i45 = i18 & (-7169);
                if ((i13 & 256) != 0) {
                    i45 = i18 & (-234888193);
                }
                c5046a3 = c5046a;
                interfaceC21222a3 = interfaceC21222a;
                z17 = z13;
                i23 = i45;
                i24 = i15;
                z16 = z16;
                interfaceC4280i3 = interfaceC4280i2;
                z14 = z14;
                c5965u4 = c5965u3;
                str3 = str2;
            }
            c25613qMo31819i.m31918Z();
            final int iCeil = (int) Math.ceil(entities.size() / i24);
            c25613qMo31819i.mo31810P(-1969982910);
            boolean zMo31815e = c25613qMo31819i.mo31815e(iCeil);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31815e || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21222a() { // from class: Sb.D4
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return Integer.valueOf(iCeil);
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C7541d c7541dM9994b = C7535X.m9994b((InterfaceC21222a) objMo31795A, 0, c25613qMo31819i, 6);
            int i46 = (i23 >> 15) & 14;
            C7428e.f25154a.getClass();
            boolean z23 = z15;
            C5876H4 c5876h4 = new C5876H4(C7428e.m9874b(gridStyle, EnumC7427d.Swiping, z23, c25613qMo31819i, i46 | 3120 | ((i23 >> 18) & 896), 0));
            c25613qMo31819i.mo31810P(-1969964351);
            int i47 = a.f19831a[gridStyle.ordinal()];
            int iM9875c = (i47 == 1 || i47 == 2) ? C7428e.m9875c(gridStyle, c25613qMo31819i, i46 | 48) : entities.size();
            c25613qMo31819i.m31917Y(false);
            if (iM9875c < 0) {
                C4907d.m7139a("pages should be greater than or equal to 0. You have used " + iM9875c + '.');
            }
            InterfaceC4259v1 interfaceC4259v1M1803c = C1097b.m1803c(c7541dM9994b, new C7527O(iM9875c), c25613qMo31819i, 0, 28);
            boolean z24 = entities.size() >= 6;
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i3, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            C5965U3 c5965u7 = c5965u4;
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1818976110);
            if (str != null) {
                z18 = true;
                C6000Z3.m8386a(C5550O0.m8150h(aVar, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2), str, c5965u7, interfaceC21222a3 != null && z24, z24 ? interfaceC21222a3 : null, c25613qMo31819i, i23 & 8176, 0);
                c5965u5 = c5965u7;
            } else {
                c5965u5 = c5965u7;
                z18 = true;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1818958712);
            float f10 = z14 ? 0 : ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36373e;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1818952541);
            float f11 = z23 ? 0 : ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36373e;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1818946657);
            float f12 = z16 ? 0 : ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280i5 = interfaceC4280i3;
            int i48 = i24;
            String str6 = str3;
            boolean z25 = z18;
            boolean z26 = z17;
            c25613q = c25613qMo31819i;
            C5046A c5046a5 = c5046a3;
            C25520F.m31681a(C5068n.f17236o.mo31680b(c5046a3), C1853i.m3073c(-611963540, z25, new C5869G4(f12, c7541dM9994b, c5876h4, f11, interfaceC4259v1M1803c, entities, i48, str6, onLockupClicked, onLockupLongClicked, z26, f10), c25613q), c25613q, 56);
            c25613q.m31917Y(z25);
            i25 = i48;
            str4 = str6;
            z19 = z26;
            z20 = z14;
            z21 = z16;
            interfaceC21222a4 = interfaceC21222a3;
            interfaceC4280i4 = interfaceC4280i5;
            c5046a4 = c5046a5;
            z22 = z23;
            c5965u6 = c5965u5;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.E4
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    int iM16738m2 = C13017o.m16738m(i12);
                    boolean z27 = z19;
                    int i49 = i13;
                    C5883I4.m8336a(interfaceC4280i4, str, c5965u6, entities, gridStyle, i25, z20, z22, z21, str4, c5046a4, interfaceC21222a4, onLockupClicked, onLockupLongClicked, z27, (InterfaceC25604n) obj, iM16738m, iM16738m2, i49);
                    return Unit.f64582a;
                }
            };
        }
    }
}
