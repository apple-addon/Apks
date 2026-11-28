package com.apple.android.music.ui.modal;

import S.C2062f1;
import S.C2076l;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p446w0.C6455m5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4117p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f50993a = 340;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f50994b = 78;

    public static final void a(final O0.i modifier, final p482xh.Q sheetState, final long j10, final H0.h hVar, final long j11, final H0.h hVar2, final H0.h hVar3, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        kotlin.jvm.internal.l.g(modifier, "modifier");
        kotlin.jvm.internal.l.g(sheetState, "sheetState");
        C6994q c6994qI = interfaceC6988n.i(-683982239);
        int i11 = i10 | (c6994qI.O(modifier) ? 4 : 2) | (c6994qI.O(sheetState) ? 32 : 16) | (c6994qI.f(j10) ? 256 : 128);
        if ((599187 & i11) == 599186 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            c6994q = c6994qI;
            p482xh.N.a(p482xh.N.d(sheetState, c6994qI), H0.i.c(-1493873713, true, new C4105j0(0, hVar), c6994qI), modifier, 0.0f, null, j10, 0L, 0.0f, 0.0f, O.f50743a, false, hVar2, null, j11, 0L, hVar3, c6994q, ((i11 << 6) & 896) | 805306416 | ((i11 << 9) & 458752), 199728, 21976);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(sheetState, j10, hVar, j11, hVar2, hVar3, i10) { // from class: com.apple.android.music.ui.modal.f0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ p482xh.Q f50893b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f50894c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ H0.h f50895d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f50896e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ H0.h f50897f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ H0.h f50898g;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1797121);
                    H0.h hVar4 = this.f50895d;
                    H0.h hVar5 = this.f50897f;
                    H0.h hVar6 = this.f50898g;
                    C4117p0.a(this.f50892a, this.f50893b, this.f50894c, hVar4, this.f50896e, hVar5, hVar6, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final int i10, final int i11, long j10, O0.i iVar, InterfaceC6988n interfaceC6988n) {
        long j11;
        int i12;
        O0.i iVar2;
        final long j12;
        C6994q c6994qI = interfaceC6988n.i(-747717841);
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                j11 = j10;
                int i13 = c6994qI.f(j11) ? 32 : 16;
                i12 = i13 | i10;
            } else {
                j11 = j10;
            }
            i12 = i13 | i10;
        } else {
            j11 = j10;
            i12 = i10;
        }
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
            j12 = j11;
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
            } else if ((i11 & 2) != 0) {
                j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35617D;
                i12 &= -113;
            }
            long j13 = j11;
            c6994qI.Z();
            iVar2 = iVar;
            O0.i iVarE = C2062f1.e(C2062f1.v(iVar2, null, 3), 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            C6455m5.a(C2062f1.c(C2062f1.e(O0.i.a.f14365a, 0.1f), 0.2f), p003a0.h.a(12), j13, 0L, 0.0f, 0.0f, null, O.f50744b, c6994qI, ((i12 << 3) & 896) | 12582918, 120);
            c6994qI.Y(true);
            j12 = j13;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final O0.i iVar3 = iVar2;
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.ui.modal.i0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    long j14 = j12;
                    C4117p0.b(iM, i11, j14, iVar3, (InterfaceC6988n) obj);
                    return Unit.f62964a;
                }
            };
        }
    }
}
