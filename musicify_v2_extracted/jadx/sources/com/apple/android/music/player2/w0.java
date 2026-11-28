package com.apple.android.music.player2;

import H.C1155c;
import J3.C1344j;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p446w0.C3;
import p446w0.D3;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class w0 {
    public static final void a(final int i10, final long j10, final O0.i iVar, final p308oi.a onClick, InterfaceC6988n interfaceC6988n) {
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(-2062202098);
        if ((((c6994qI.O(iVar) ? 4 : 2) | i10 | (c6994qI.f(j10) ? 32 : 16) | (c6994qI.C(onClick) ? 256 : 128)) & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            androidx.lifecycle.g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            FullScreenVideoViewModel fullScreenVideoViewModel = (FullScreenVideoViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(FullScreenVideoViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            D3 d3A = C3.a(0.0f, 2, j10, false);
            c6994qI.P(450753709);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = C1344j.c(c6994qI);
            }
            c6994qI.Y(false);
            C1155c.b(Boolean.valueOf(fullScreenVideoViewModel.isMuteDisplayed()), K.U.b(iVar, (Q.k) objA, d3A, false, null, onClick, 28), null, O0.c.a.f14343e, "volume_mute_switcher", null, H0.i.c(-303937839, true, new v0(j10, fullScreenVideoViewModel), c6994qI), c6994qI, 1600512, 36);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(i10, j10, iVar, onClick) { // from class: com.apple.android.music.player2.u0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ O0.i f47471a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f47472b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f47473c;

                {
                    this.f47471a = iVar;
                    this.f47472b = j10;
                    this.f47473c = onClick;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    long j11 = this.f47472b;
                    p308oi.a aVar = this.f47473c;
                    w0.a(iM, j11, this.f47471a, aVar, (InterfaceC6988n) obj);
                    return Unit.f62964a;
                }
            };
        }
    }
}
