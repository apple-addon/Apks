package com.apple.android.music.player2;

import Gj.C1149a;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r0 {
    public static final void a(final O0.i iVar, final long j10, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-710382361);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.f(j10) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            androidx.lifecycle.g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            FullScreenVideoViewModel fullScreenVideoViewModel = (FullScreenVideoViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(FullScreenVideoViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            int i12 = Hj.a.f6551d;
            long totalDurationMillis = fullScreenVideoViewModel.getTotalDurationMillis() - j10;
            if (totalDurationMillis < 0) {
                totalDurationMillis = 0;
            }
            String strConcat = "-".concat(ExtensionsKt.z(C1149a.v(totalDurationMillis, Hj.c.MILLISECONDS), fullScreenVideoViewModel.getFormattedTimePattern(), c6994qI));
            p140g8.a aVarA = p140g8.a.a(((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35721z, 0L, 0L, 31);
            aVarA.f58667e = "tnum";
            c6994q = c6994qI;
            S5.b(strConcat, iVar, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aVarA.d(c6994qI), c6994q, (i11 << 3) & 112, 0, 131064);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(j10, i10) { // from class: com.apple.android.music.player2.q0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f47456b;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    r0.a(this.f47455a, this.f47456b, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
