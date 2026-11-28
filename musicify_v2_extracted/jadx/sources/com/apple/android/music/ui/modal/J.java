package com.apple.android.music.ui.modal;

import S.C2062f1;
import kotlin.Unit;
import p446w0.C1;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class J {
    public static final void a(final O0.i.a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(215493861);
        if (((i10 | 6) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            aVar = O0.i.a.f14365a;
            C1.a(S.O0.h(C2062f1.e(aVar, 1.0f), 0.0f, H.f50687h, 1), H.f50689j, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35649f, c6994qI, 48, 0);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(i10) { // from class: com.apple.android.music.ui.modal.I
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    J.a(this.f50700a, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
