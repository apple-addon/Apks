package vc;

import ai.InterfaceC8527d;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import kotlin.Unit;
import p151H0.C1853i;
import p480X2.InterfaceC7616s;
import p558b0.C9626P;
import p651g3.C18637B;
import p651g3.C18665y;
import p740l0.C20040W0;
import p803oi.InterfaceC21237p;
import p817pc.C21600c0;
import p817pc.C21610l;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: vc.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23732k {
    @InterfaceC8527d
    /* JADX INFO: renamed from: a */
    public static final void m30079a(ArrayList arrayList, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-23940818);
        if ((i10 & 1) == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C18665y.m24791a(C18637B.m24770c(C18637B.m24774g(InterfaceC7616s.a.f25880a)), 0, 0, C23724c.f79362a, c25613qMo31819i, 3072, 6);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C20040W0(i10, arrayList);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30080b(final boolean z10, final String str, final ArrayList arrayList, String str2, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        String str3;
        int i12;
        final String str4;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1031744611);
        int i13 = (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(str) ? 32 : 16);
        if ((i10 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31797C(arrayList) ? 256 : 128;
        }
        int i14 = i11 & 8;
        if (i14 != 0) {
            i12 = i13 | 3072;
            str3 = str2;
        } else {
            str3 = str2;
            i12 = i13 | (c25613qMo31819i.mo31809O(str3) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            str4 = str3;
        } else {
            String str5 = i14 != 0 ? null : str3;
            C21610l.m28289a(z10, str, false, false, 0.0f, str5, C1853i.m3073c(1937286888, true, new C23731j(str5, arrayList), c25613qMo31819i), c25613qMo31819i, (i12 & 14) | 1572864 | (i12 & 112) | ((i12 << 6) & 458752), 28);
            str4 = str5;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: vc.i
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    String str6 = str;
                    ArrayList arrayList2 = arrayList;
                    String str7 = str4;
                    C23732k.m30080b(z10, str6, arrayList2, str7, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m30081c(ArrayList arrayList, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1050836609);
        int i11 = (c25613qMo31819i.mo31797C(arrayList) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else if (arrayList == null || arrayList.isEmpty()) {
            c25613qMo31819i.mo31810P(1095971101);
            ArrayList arrayList2 = new ArrayList(8);
            for (int i12 = 0; i12 < 8; i12++) {
                arrayList2.add(Integer.valueOf(i12));
            }
            C21600c0.m28287a(arrayList2, null, null, C23724c.f79363b, c25613qMo31819i, 24576);
            c25613qMo31819i.m31917Y(false);
        } else {
            c25613qMo31819i.mo31810P(1096159488);
            C21600c0.m28287a(arrayList, null, null, C23724c.f79364c, c25613qMo31819i, (i11 & 14) | 24576);
            c25613qMo31819i.m31917Y(false);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C9626P(i10, arrayList);
        }
    }
}
