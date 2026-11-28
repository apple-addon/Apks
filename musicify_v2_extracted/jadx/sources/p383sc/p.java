package p383sc;

import O0.i;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.List;
import kotlin.jvm.internal.l;
import p057cb.C3179o0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p {
    public static final void a(int i10, i.a aVar, String str, String str2, List items, InterfaceC6988n interfaceC6988n) {
        l.g(items, "items");
        C6994q c6994qI = interfaceC6988n.i(1864063294);
        int i11 = (c6994qI.O(str) ? 4 : 2) | i10 | (c6994qI.C(items) ? 32 : 16) | BR.showDescription | (c6994qI.O(str2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            aVar = i.a.f14365a;
            int i12 = i11 << 3;
            y.b(str, false, false, str2, H0.i.c(767137822, true, new o(items), c6994qI), c6994qI, (i12 & 112) | 196614 | (i12 & 57344), 12);
        }
        i.a aVar2 = aVar;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C3179o0(i10, aVar2, str, str2, items);
        }
    }
}
