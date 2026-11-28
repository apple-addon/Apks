package com.apple.android.music.player2;

import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J {
    public static final void a(final int i10, final long j10, final O0.i iVar, final p308oi.a onClick, InterfaceC6988n interfaceC6988n) {
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(-1899958046);
        int i11 = (c6994qI.f(j10) ? 4 : 2) | i10 | (c6994qI.C(onClick) ? 32 : 16) | (c6994qI.O(iVar) ? 256 : 128);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            float f10 = H.f47262a;
            G.a(iVar, R.drawable.ic_video_player_exit, H.a(C3997n.f47442a, 0.0f, j10, 0L, c6994qI, 58), onClick, false, O1.q.s(c6994qI, R.string.ax_video_player_exit), c6994qI, ((i11 >> 6) & 14) | 48 | ((i11 << 6) & 7168), 16);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(i10, j10, iVar, onClick) { // from class: com.apple.android.music.player2.I

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ long f47269a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f47270b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ O0.i f47271c;

                {
                    this.f47269a = j10;
                    this.f47270b = onClick;
                    this.f47271c = iVar;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    p308oi.a aVar = this.f47270b;
                    O0.i iVar2 = this.f47271c;
                    J.a(iM, this.f47269a, iVar2, aVar, (InterfaceC6988n) obj);
                    return Unit.f62964a;
                }
            };
        }
    }
}
