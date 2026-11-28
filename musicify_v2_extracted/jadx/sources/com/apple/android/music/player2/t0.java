package com.apple.android.music.player2;

import S.C2047a1;
import S.C2057e;
import S.C2100x0;
import S.Y0;
import com.apple.android.music.R;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class t0 {
    public static final void a(final O0.i iVar, final String title, final long j10, final long j11, InterfaceC6988n interfaceC6988n, final int i10) {
        p507z1.X xD;
        kotlin.jvm.internal.l.g(title, "title");
        C6994q c6994qI = interfaceC6988n.i(-1248588822);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(title) ? 32 : 16) | (c6994qI.f(j10) ? 256 : 128) | (c6994qI.f(j11) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            boolean zE = E1.M.e(c6994qI, R.bool.isWideViewportVideoPlayer);
            if (zE) {
                c6994qI.P(1667962388);
                xD = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35701d.d(c6994qI);
                c6994qI.Y(false);
            } else {
                c6994qI.P(1668055636);
                xD = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35703f.d(c6994qI);
                c6994qI.Y(false);
            }
            p507z1.X x10 = xD;
            long j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z;
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            int i12 = i11 >> 3;
            S5.b(title, new C2100x0(1.0f, true), j12, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x10, c6994qI, i12 & 14, 0, 131064);
            c6994qI = c6994qI;
            n0.a(zE, j10, j11, c6994qI, i12 & 1008);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(title, j10, j11, i10) { // from class: com.apple.android.music.player2.s0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f47463b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f47464c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f47465d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    long j13 = this.f47464c;
                    long j14 = this.f47465d;
                    t0.a(this.f47462a, this.f47463b, j13, j14, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
