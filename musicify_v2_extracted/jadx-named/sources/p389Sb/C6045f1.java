package p389Sb;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10083v;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.Unit;
import p118F9.C1365k;
import p170I.C2084W;
import p195J3.C2444A;
import p195J3.C2533x;
import p214K1.C3076h;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5647z;
import p539a0.C8364g;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p658gc.C18715d;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p888u1.C23396a;
import p920w0.C23878C;
import p920w0.C23941L;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.f1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6045f1 {

    /* JADX INFO: renamed from: Sb.f1$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20411a;

        static {
            int[] iArr = new int[EnumC6061h1.values().length];
            try {
                iArr[EnumC6061h1.FAIL_RETRY_SUGGESTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6061h1.NETWORK_FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f20411a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m8395a(InterfaceC4280i interfaceC4280i, String str, String str2, InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        InterfaceC4280i.a aVar;
        int i12;
        boolean z10;
        InterfaceC4280i.a aVar2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1097148585);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(interfaceC4280i, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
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
            C4276e.a aVar4 = InterfaceC4274c.a.f14533n;
            int i13 = i11;
            InterfaceC4280i.a aVar5 = InterfaceC4280i.a.f14547a;
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar4, c25613qMo31819i, 48);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(aVar5, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(581938935);
            if (str != null) {
                float f10 = C6053g1.f20428a;
                i12 = i13;
                aVar = aVar5;
                z10 = false;
                C23995S5.m30325b(str, C5550O0.m8152j(C5589f1.m8194e(aVar5, 0.7f), 0.0f, 0.0f, 0.0f, C6053g1.f20428a, 7), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36252f.m24823d(c25613qMo31819i), c25613qMo31819i, ((i13 >> 3) & 14) | 48, 0, 130040);
                c25613qMo31819i = c25613qMo31819i;
            } else {
                aVar = aVar5;
                i12 = i13;
                z10 = false;
            }
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.mo31810P(581955106);
            if (str2 != null) {
                float f11 = C6053g1.f20428a;
                InterfaceC4280i.a aVar6 = aVar;
                C25613q c25613q = c25613qMo31819i;
                aVar2 = aVar6;
                C23995S5.m30325b(str2, C5589f1.m8194e(aVar6, 0.7f), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i), c25613q, ((i12 >> 6) & 14) | 48, 0, 130040);
                c25613qMo31819i = c25613q;
            } else {
                aVar2 = aVar;
            }
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.mo31810P(581969984);
            if (interfaceC21222a != null) {
                InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar2, 0.0f, C6053g1.f20429b, 0.0f, 0.0f, 13);
                C8364g c8364g = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36232h;
                C5559T0 c5559t0 = C23878C.f79777a;
                C25613q c25613q2 = c25613qMo31819i;
                c25613qMo31819i = c25613q2;
                C23941L.m30292a(interfaceC21222a, interfaceC4280iM8152j, false, c8364g, C23878C.m30270a(C23396a.m29690a(c25613qMo31819i, R.color.tertiary_fill_color), 0L, 0L, 0L, c25613q2, 14), null, null, null, null, C6044f0.f20409a, c25613qMo31819i, ((i12 >> 9) & 14) | 805306416, 484);
            }
            C1365k.m2303g(c25613qMo31819i, z10, true, true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6029d1(interfaceC4280i, str, str2, interfaceC21222a, i10, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x0104  */
    /* JADX WARN: Code duplicated, block: B:88:0x0177  */
    /* JADX INFO: renamed from: b */
    public static final void m8396b(InterfaceC4280i interfaceC4280i, final List list, final InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        EnumC6061h1 enumC6061h1;
        String strM3471c;
        String strM3471c2;
        final InterfaceC4280i interfaceC4280i2;
        boolean z10;
        int i12;
        int i13;
        boolean z11;
        int i14;
        int i15;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2064695471);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(list) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
        } else {
            Error error = list != null ? (Error) C10083v.m14448d0(list) : null;
            Integer status = error != null ? error.getStatus() : null;
            if ((status != null && status.intValue() == 500) || ((status != null && status.intValue() == 408) || (status != null && status.intValue() == 504))) {
                enumC6061h1 = EnumC6061h1.FAIL_RETRY_SUGGESTED;
            } else {
                C18715d c18715dM24829d = C18715d.m24829d();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                c18715dM24829d.getClass();
                boolean zM24831f = C18715d.m24831f(contextM15193a);
                boolean useCellularData = MediaPlaybackPreferences.getInstance().getUseCellularData(AppleMusicApplication.C10541a.m15193a());
                if (zM24831f) {
                    if (!useCellularData) {
                        C18715d.m24829d().getClass();
                        if (!C18715d.m24832g()) {
                            enumC6061h1 = EnumC6061h1.NETWORK_FAIL;
                        }
                    }
                    enumC6061h1 = EnumC6061h1.FAIL_RETRY_SUGGESTED;
                } else {
                    enumC6061h1 = EnumC6061h1.NETWORK_FAIL;
                }
            }
            boolean z12 = enumC6061h1 == EnumC6061h1.FAIL_RETRY_SUGGESTED;
            c25613qMo31819i.mo31810P(-2001705800);
            int[] iArr = a.f20411a;
            int i16 = iArr[enumC6061h1.ordinal()];
            if (i16 == 1) {
                strM3471c = C2084W.m3471c(c25613qMo31819i, -200299961, R.string.network_error_title, c25613qMo31819i, false);
            } else {
                if (i16 != 2) {
                    throw C2444A.m3845a(-200301836, c25613qMo31819i, false);
                }
                c25613qMo31819i.mo31810P(-1914242771);
                c25613qMo31819i.mo31810P(-200296733);
                MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
                C25519E1 c25519e1 = AndroidCompositionLocals_androidKt.f30409b;
                if (mediaPlaybackPreferences.getUseCellularData((Context) c25613qMo31819i.mo31835y(c25519e1))) {
                    z11 = false;
                } else {
                    C18715d c18715dM24829d2 = C18715d.m24829d();
                    Context context = (Context) c25613qMo31819i.mo31835y(c25519e1);
                    c18715dM24829d2.getClass();
                    if (C18715d.m24830e(context)) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                }
                c25613qMo31819i.m31917Y(false);
                if (z11) {
                    i14 = -1914065048;
                    i15 = R.string.celullar_data_turned_off_warning_title;
                } else {
                    i14 = -1913965383;
                    i15 = R.string.connection_loss_title;
                }
                strM3471c = C2084W.m3471c(c25613qMo31819i, i14, i15, c25613qMo31819i, false);
                c25613qMo31819i.m31917Y(false);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(675742358);
            int i17 = iArr[enumC6061h1.ordinal()];
            if (i17 == 1) {
                strM3471c2 = C2084W.m3471c(c25613qMo31819i, 1658312007, R.string.network_error_description, c25613qMo31819i, false);
            } else {
                if (i17 != 2) {
                    throw C2444A.m3845a(1658310139, c25613qMo31819i, false);
                }
                c25613qMo31819i.mo31810P(-131840628);
                c25613qMo31819i.mo31810P(1658315421);
                MediaPlaybackPreferences mediaPlaybackPreferences2 = MediaPlaybackPreferences.getInstance();
                C25519E1 c25519e2 = AndroidCompositionLocals_androidKt.f30409b;
                if (!mediaPlaybackPreferences2.getUseCellularData((Context) c25613qMo31819i.mo31835y(c25519e2))) {
                    C18715d c18715dM24829d3 = C18715d.m24829d();
                    Context context2 = (Context) c25613qMo31819i.mo31835y(c25519e2);
                    c18715dM24829d3.getClass();
                    z10 = C18715d.m24830e(context2);
                }
                c25613qMo31819i.m31917Y(false);
                if (z10) {
                    i12 = -131663060;
                    i13 = R.string.celullar_data_turned_off_warning_message;
                } else {
                    i12 = -131561287;
                    i13 = R.string.connection_loss_description;
                }
                strM3471c2 = C2084W.m3471c(c25613qMo31819i, i12, i13, c25613qMo31819i, false);
                c25613qMo31819i.m31917Y(false);
            }
            c25613qMo31819i.m31917Y(false);
            interfaceC4280i2 = interfaceC4280i;
            m8395a(interfaceC4280i2, strM3471c, strM3471c2, z12 ? interfaceC21222a : null, c25613qMo31819i, i11 & 14);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.e1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    List list2 = list;
                    InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
                    C6045f1.m8396b(interfaceC4280i2, list2, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m8397c(String str, String str2, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        int i13;
        int i14;
        final String str3;
        final String str4;
        final InterfaceC21222a<Unit> interfaceC21222a2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-802999557);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
        } else {
            i12 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10;
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i13 = i12 | 48;
        } else {
            i13 = i12 | (c25613qMo31819i.mo31809O(str2) ? 32 : 16);
        }
        int i17 = i11 & 4;
        if (i17 != 0) {
            i14 = i13 | C13449BR.showDescription;
        } else {
            i14 = i13 | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 256 : 128);
        }
        if ((i14 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a2 = interfaceC21222a;
            str4 = str2;
            str3 = str;
        } else {
            if (i15 != 0) {
                str = null;
            }
            if (i16 != 0) {
                str2 = null;
            }
            InterfaceC21222a<Unit> interfaceC21222a3 = i17 != 0 ? null : interfaceC21222a;
            int i18 = i14 << 3;
            String str5 = str;
            String str6 = str2;
            m8395a(C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f), str5, str6, interfaceC21222a3, c25613qMo31819i, (i18 & 112) | 6 | (i18 & 896) | (i18 & 7168));
            str3 = str5;
            str4 = str6;
            interfaceC21222a2 = interfaceC21222a3;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str3, str4, interfaceC21222a2, i10, i11) { // from class: Sb.c1

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f20329a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f20330b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f20331c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ int f20332d;

                {
                    this.f20332d = i11;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a4 = this.f20331c;
                    int i19 = this.f20332d;
                    C6045f1.m8397c(this.f20329a, this.f20330b, interfaceC21222a4, (InterfaceC25604n) obj, iM16738m, i19);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m8398d(final List<Error> list, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(519598621);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(list) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (i13 != 0) {
                interfaceC21222a = null;
            }
            int i14 = i12 << 3;
            m8396b(C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f), list, interfaceC21222a, c25613qMo31819i, (i14 & 896) | (i14 & 112) | 6);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.b1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
                    int i15 = i11;
                    C6045f1.m8398d(list, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m, i15);
                    return Unit.f64582a;
                }
            };
        }
    }
}
