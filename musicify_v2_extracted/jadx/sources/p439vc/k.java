package p439vc;

import H0.i;
import X2.s;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import kotlin.Unit;
import p020ai.InterfaceC2824d;
import p024b0.P;
import p135g3.B;
import p135g3.y;
import p233l0.W0;
import p308oi.p;
import p322pc.C5708l;
import p322pc.c0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k {
    @InterfaceC2824d
    public static final void a(ArrayList arrayList, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-23940818);
        if ((i10 & 1) == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            y.a(B.c(B.g(s.a.f25535a)), 0, 0, c.f77603a, c6994qI, 3072, 6);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new W0(i10, arrayList);
        }
    }

    public static final void b(final boolean z10, final String str, final ArrayList arrayList, String str2, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        String str3;
        int i12;
        final String str4;
        C6994q c6994qI = interfaceC6988n.i(1031744611);
        int i13 = (c6994qI.c(z10) ? 4 : 2) | i10 | (c6994qI.O(str) ? 32 : 16);
        if ((i10 & BR.showDescription) == 0) {
            i13 |= c6994qI.C(arrayList) ? 256 : 128;
        }
        int i14 = i11 & 8;
        if (i14 != 0) {
            i12 = i13 | 3072;
            str3 = str2;
        } else {
            str3 = str2;
            i12 = i13 | (c6994qI.O(str3) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            str4 = str3;
        } else {
            String str5 = i14 != 0 ? null : str3;
            C5708l.a(z10, str, false, false, 0.0f, str5, i.c(1937286888, true, new j(str5, arrayList), c6994qI), c6994qI, (i12 & 14) | 1572864 | (i12 & 112) | ((i12 << 6) & 458752), 28);
            str4 = str5;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: vc.i
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    String str6 = str;
                    ArrayList arrayList2 = arrayList;
                    String str7 = str4;
                    k.b(z10, str6, arrayList2, str7, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(ArrayList arrayList, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1050836609);
        int i11 = (c6994qI.C(arrayList) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else if (arrayList == null || arrayList.isEmpty()) {
            c6994qI.P(1095971101);
            ArrayList arrayList2 = new ArrayList(8);
            for (int i12 = 0; i12 < 8; i12++) {
                arrayList2.add(Integer.valueOf(i12));
            }
            c0.a(arrayList2, null, null, c.f77604b, c6994qI, 24576);
            c6994qI.Y(false);
        } else {
            c6994qI.P(1096159488);
            c0.a(arrayList, null, null, c.f77605c, c6994qI, (i11 & 14) | 24576);
            c6994qI.Y(false);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new P(i10, arrayList);
        }
    }
}
