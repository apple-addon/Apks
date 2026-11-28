package p480X2;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.Unit;
import p292Nj.C4060K;
import p389Sb.C6031d3;
import p424U5.C6642c;
import p651g3.C18653m;
import p685i3.C19086a;
import p685i3.C19087b;
import p685i3.C19088c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import vi.InterfaceC23818g;

/* JADX INFO: renamed from: X2.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7593D {

    /* JADX INFO: renamed from: X2.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<C19087b, InterfaceC7616s.b, C19087b> {

        /* JADX INFO: renamed from: a */
        public static final a f25848a = new a();

        /* JADX WARN: Type inference failed for: r2v1, types: [X2.s$b, i3.b] */
        @Override // p803oi.InterfaceC21237p
        public final C19087b invoke(C19087b c19087b, InterfaceC7616s.b bVar) {
            InterfaceC7616s.b bVar2 = bVar;
            return bVar2 instanceof C19087b ? bVar2 : c19087b;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m10093a(InterfaceC7594E interfaceC7594E, String str, InterfaceC7616s interfaceC7616s, int i10, C7603f c7603f, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        int i13;
        int i14;
        final InterfaceC7594E interfaceC7594E2;
        final String str2;
        final InterfaceC7616s interfaceC7616s2;
        final int i15;
        final C7603f c7603f2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(491792371);
        int i16 = (c25613qMo31819i.mo31809O(interfaceC7594E) ? 4 : 2) | i11 | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31809O(interfaceC7616s) ? 256 : 128);
        int i17 = i12 & 8;
        if (i17 != 0) {
            i13 = i16 | 3072;
        } else {
            i13 = i16 | (c25613qMo31819i.mo31815e(i10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        int i18 = i12 & 16;
        if (i18 != 0) {
            i14 = i13 | 24576;
        } else {
            i14 = i13 | ((32768 & i11) == 0 ? c25613qMo31819i.mo31809O(c7603f) : c25613qMo31819i.mo31797C(c7603f) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        }
        if ((i14 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c7603f2 = c7603f;
            i15 = i10;
            interfaceC7616s2 = interfaceC7616s;
            str2 = str;
            interfaceC7594E2 = interfaceC7594E;
        } else {
            if (i17 != 0) {
                i10 = 1;
            }
            int i19 = i10;
            if (i18 != 0) {
                c7603f = null;
            }
            C7603f c7603f3 = c7603f;
            m10094b(interfaceC7594E, str, interfaceC7616s, i19, c7603f3, c25613qMo31819i, (i14 & 14) | 196608 | (i14 & 112) | (i14 & 896) | (i14 & 7168) | (57344 & i14));
            interfaceC7594E2 = interfaceC7594E;
            str2 = str;
            interfaceC7616s2 = interfaceC7616s;
            i15 = i19;
            c7603f2 = c7603f3;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: X2.w
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    InterfaceC7594E interfaceC7594E3 = interfaceC7594E2;
                    C7603f c7603f4 = c7603f2;
                    C7593D.m10093a(interfaceC7594E3, str2, interfaceC7616s2, i15, c7603f4, (InterfaceC25604n) obj, iM16738m, i12);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m10094b(InterfaceC7594E interfaceC7594E, String str, InterfaceC7616s interfaceC7616s, int i10, C7603f c7603f, InterfaceC25604n interfaceC25604n, int i11) {
        int i12;
        InterfaceC7616s interfaceC7616sMo10110d;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2075067909);
        if ((i11 & 6) == 0) {
            i12 = ((i11 & 8) == 0 ? c25613qMo31819i.mo31809O(interfaceC7594E) : c25613qMo31819i.mo31797C(interfaceC7594E) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC7616s) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31815e(i10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= (32768 & i11) == 0 ? c25613qMo31819i.mo31809O(c7603f) : c25613qMo31819i.mo31797C(c7603f) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            i12 |= c25613qMo31819i.mo31809O(null) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i12) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (str != null) {
                c25613qMo31819i.mo31836z(884096034);
                c25613qMo31819i.mo31836z(5004770);
                boolean z10 = (i12 & 112) == 32;
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (z10 || objMo31795A == c26305a) {
                    objMo31795A = new C6642c(str, 1);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                C19086a c19086a = new C19086a();
                ((InterfaceC21233l) objMo31795A).invoke(c19086a);
                interfaceC7616sMo10110d = interfaceC7616s.mo10110d(new C19087b(c19086a));
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31836z(884190429);
                c25613qMo31819i.m31917Y(false);
                interfaceC7616sMo10110d = interfaceC7616s;
            }
            c25613qMo31819i.mo31836z(1849434622);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = C7592C.f25847a;
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) ((InterfaceC23818g) objMo31795A2);
            c25613qMo31819i.mo31836z(-1115894518);
            c25613qMo31819i.mo31836z(1886828752);
            if (!(c25613qMo31819i.f88055a instanceof C7599b)) {
                C4060K.m6155g();
                throw null;
            }
            c25613qMo31819i.mo31822l();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(new C7617t(interfaceC21222a));
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC7594E, new C7621x(0, (byte) 0), c25613qMo31819i);
            C25528H1.m31692c(interfaceC7616sMo10110d, new C7622y(0), c25613qMo31819i);
            C25528H1.m31692c(new C18653m(i10), new C6031d3(1), c25613qMo31819i);
            C25528H1.m31692c(c7603f, new C7623z(), c25613qMo31819i);
            C25528H1.m31692c(null, new C7590A(0), c25613qMo31819i);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(false);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C7591B(interfaceC7594E, str, interfaceC7616s, i10, c7603f, i11);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m10095c(C7611n c7611n) {
        String str = null;
        C19087b c19087b = (C19087b) c7611n.f25868a.mo10104b(null, a.f25848a);
        C19086a c19086a = c19087b != null ? c19087b.f61121a : null;
        if (c19086a != null) {
            Object obj = c19086a.f61120a.get(C19088c.f61122a);
            if (obj == null) {
                obj = null;
            }
            List list = (List) obj;
            if (list != null) {
                str = (String) list.get(0);
            }
        }
        return str == null || str.length() == 0;
    }
}
