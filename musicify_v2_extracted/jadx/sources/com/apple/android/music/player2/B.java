package com.apple.android.music.player2;

import H.C1155c;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B {
    public static final void a(final O0.i iVar, final boolean z10, final H.a aVar, final p308oi.a onClick, final boolean z11, InterfaceC6988n interfaceC6988n, final int i10) {
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(841271352);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.c(z10) ? 32 : 16) | (c6994qI.O(aVar) ? 256 : 128) | (c6994qI.C(onClick) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.c(z11) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            C1155c.b(Boolean.valueOf(z10), K.U.b(iVar, null, null, z11, null, onClick, 24), null, O0.c.a.f14343e, "play_pause_switcher", null, H0.i.c(-1318572997, true, new A(aVar), c6994qI), c6994qI, ((i11 >> 3) & 14) | 1600512, 36);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(z10, aVar, onClick, z11, i10) { // from class: com.apple.android.music.player2.z

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f47499b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ H.a f47500c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f47501d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f47502e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    H.a aVar2 = this.f47500c;
                    p308oi.a aVar3 = this.f47501d;
                    boolean z12 = this.f47502e;
                    B.a(this.f47498a, this.f47499b, aVar2, aVar3, z12, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
