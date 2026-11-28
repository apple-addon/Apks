package Xb;

import S.O0;
import Sb.C2163b3;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q {
    public static final void a(String text, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        kotlin.jvm.internal.l.g(text, "text");
        C6994q c6994qI = interfaceC6988n.i(766863300);
        int i11 = i10 | (c6994qI.O(text) ? 4 : 2);
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c6994q = c6994qI;
            S5.b(text, O0.g(O0.i.a.f14365a, p.f26287a, p.f26288b), ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).w.d(c6994qI), c6994q, i11 & 14, 0, 131064);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2163b3(text, i10, 1);
        }
    }
}
