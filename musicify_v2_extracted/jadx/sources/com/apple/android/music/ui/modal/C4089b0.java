package com.apple.android.music.ui.modal;

import V0.C2558y;
import com.apple.android.music.player.C3957o;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4089b0 {
    public static final void a(C4091c0 contextMenuTextState, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        kotlin.jvm.internal.l.g(contextMenuTextState, "contextMenuTextState");
        C6994q c6994qI = interfaceC6988n.i(1221032910);
        if ((((c6994qI.O(contextMenuTextState) ? 4 : 2) | i10) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            String str = contextMenuTextState.f50868b;
            if (str == null) {
                str = "";
            }
            c6994qI.P(-121834879);
            p507z1.X xD = contextMenuTextState.f50870d;
            if (xD == null) {
                xD = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35710n.d(c6994qI);
            }
            p507z1.X x10 = xD;
            c6994qI.Y(false);
            c6994qI.P(-121831409);
            long j10 = C2558y.f23311i;
            long j11 = contextMenuTextState.f50869c;
            if (C2558y.c(j11, j10)) {
                j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z;
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            S5.b(str, contextMenuTextState.f50867a, j11, 0L, null, null, null, 0L, null, null, 0L, contextMenuTextState.f50872f, false, contextMenuTextState.f50871e, 0, null, x10, c6994q, 0, 0, 109560);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C3957o(contextMenuTextState, i10);
        }
    }

    public static final void b(C4091c0 contextMenuTextState, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        kotlin.jvm.internal.l.g(contextMenuTextState, "contextMenuTextState");
        C6994q c6994qI = interfaceC6988n.i(1314501645);
        if ((((c6994qI.O(contextMenuTextState) ? 4 : 2) | i10) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            String str = contextMenuTextState.f50868b;
            if (str == null) {
                str = "";
            }
            c6994qI.P(428706793);
            p507z1.X xD = contextMenuTextState.f50870d;
            if (xD == null) {
                xD = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35716t.d(c6994qI);
            }
            p507z1.X x10 = xD;
            c6994qI.Y(false);
            c6994qI.P(428710232);
            long j10 = C2558y.f23311i;
            long j11 = contextMenuTextState.f50869c;
            if (C2558y.c(j11, j10)) {
                j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z;
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            S5.b(str, contextMenuTextState.f50867a, j11, 0L, null, null, null, 0L, null, null, 0L, contextMenuTextState.f50872f, false, contextMenuTextState.f50871e, 0, null, x10, c6994q, 0, 0, 109560);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C4087a0(contextMenuTextState, i10);
        }
    }
}
