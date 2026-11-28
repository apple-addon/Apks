package p221k8;

import N.e;
import O0.i;
import Sb.B3;
import U.C2403c;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.b;
import p308oi.l;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: k8.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5231u1 {
    public static final void a(l onUpdateSelection, B3 b10, InterfaceC6988n interfaceC6988n, int i10) {
        i.a aVar = i.a.f14365a;
        kotlin.jvm.internal.l.g(onUpdateSelection, "onUpdateSelection");
        C6994q c6994qI = interfaceC6988n.i(1267763445);
        int i11 = (c6994qI.C(onUpdateSelection) ? 32 : 16) | i10 | (c6994qI.O(b10) ? 256 : 128);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i iVarB = ExtensionsKt.b(aVar, "concert_hub_location_search_results", c6994qI);
            c6994qI.P(1192692478);
            boolean z10 = ((i11 & 896) == 256) | ((i11 & 112) == 32);
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new b(b10, 1, onUpdateSelection);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C2403c.a(iVarB, null, null, null, null, null, false, null, (l) objA, c6994qI, 0, 510);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new e(i10, 2, onUpdateSelection, b10);
        }
    }
}
