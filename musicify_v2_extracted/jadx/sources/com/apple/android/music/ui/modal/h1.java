package com.apple.android.music.ui.modal;

import kotlin.Unit;
import p446w0.N2;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h1 {
    public static final void a(final int i10, final O0.i iVar, final String text, final p308oi.a onDismiss, InterfaceC6988n interfaceC6988n, final boolean z10) {
        C6994q c6994q;
        kotlin.jvm.internal.l.g(text, "text");
        kotlin.jvm.internal.l.g(onDismiss, "onDismiss");
        C6994q c6994qI = interfaceC6988n.i(1632277183);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(null) ? 32 : 16) | (c6994qI.O(text) ? 256 : 128) | (c6994qI.c(z10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(onDismiss) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c6994q = c6994qI;
            N2.a(onDismiss, iVar, N2.f(z10, c6994qI, (i11 >> 9) & 14, 2), 0.0f, false, null, 0L, 0L, 0.0f, 0L, null, null, null, H0.i.c(-133088479, true, new g1(text), c6994qI), c6994q, ((i11 >> 12) & 14) | ((i11 << 3) & 112), 3072, 8184);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(i10, iVar, text, onDismiss, z10) { // from class: com.apple.android.music.ui.modal.f1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ O0.i f50899a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f50900b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f50901c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f50902d;

                {
                    this.f50899a = iVar;
                    this.f50900b = text;
                    this.f50901c = z10;
                    this.f50902d = onDismiss;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    boolean z11 = this.f50901c;
                    p308oi.a aVar = this.f50902d;
                    h1.a(iM, this.f50899a, this.f50900b, aVar, (InterfaceC6988n) obj, z11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
