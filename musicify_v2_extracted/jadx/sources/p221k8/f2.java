package p221k8;

import E1.M;
import K.E;
import O0.i;
import Rb.n;
import S.C2062f1;
import S.T0;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.collection2.fragment.e;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.jvm.internal.l;
import p036bc.f;
import p308oi.a;
import p446w0.C;
import p446w0.L;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f2 {
    public static final void a(i.a aVar, String str, a onLinkClicked, InterfaceC6988n interfaceC6988n, int i10) {
        i.a aVar2;
        l.g(onLinkClicked, "onLinkClicked");
        C6994q c6994qI = interfaceC6988n.i(926358368);
        int i11 = i10 | 6 | (c6994qI.O(str) ? 32 : 16) | (c6994qI.C(onLinkClicked) ? 256 : 128);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
        } else {
            aVar2 = i.a.f14365a;
            i iVarB = ExtensionsKt.b(C2062f1.h(C2062f1.e(aVar2, 1.0f), g2.f62365a, 0.0f, 2), "ticket_link", c6994qI);
            float f10 = M.f(c6994qI, R.dimen.widget_border_stroke_width);
            E1 e10 = n.f17009d;
            long j10 = ((p036bc.a) c6994qI.y(e10)).f35629P;
            E1 e11 = n.f17011f;
            i iVarA = E.a(f10, j10, iVarB, ((f) c6994qI.y(e11)).f35685j);
            T0 t9 = C.f78010a;
            L.a(onLinkClicked, iVarA, false, ((f) c6994qI.y(e11)).f35685j, C.a(C2558y.b(((p036bc.a) c6994qI.y(e10)).l, 0.04f), 0L, 0L, 0L, c6994qI, 14), null, null, null, null, H0.i.c(-1972972720, true, new e2(str), c6994qI), c6994qI, ((i11 >> 6) & 14) | com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 484);
            c6994qI = c6994qI;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new e(aVar2, str, onLinkClicked, i10, 2);
        }
    }
}
