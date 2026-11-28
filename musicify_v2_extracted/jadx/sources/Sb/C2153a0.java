package Sb;

import V0.C2558y;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p331q0.C5775o;
import p331q0.C5777p;
import p331q0.C5790w;
import p331q0.C5792x;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2153a0 {
    public static final void a(final O0.i iVar, final String title, final boolean z10, final boolean z11, final boolean z12, final String str, final H0.h hVar, final H0.h hVar2, final p308oi.l lVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        boolean z13;
        H0.h hVar3;
        p308oi.l lVar2;
        float f10;
        kotlin.jvm.internal.l.g(title, "title");
        C6994q c6994qI = interfaceC6988n.i(546391400);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(title) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.c(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            z13 = z11;
            i11 |= c6994qI.c(z13) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            z13 = z11;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.c(z12) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.O(str) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.C(hVar) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            hVar3 = hVar2;
            i11 |= c6994qI.C(hVar3) ? 8388608 : 4194304;
        } else {
            hVar3 = hVar2;
        }
        if ((100663296 & i10) == 0) {
            lVar2 = lVar;
            i11 |= c6994qI.C(lVar2) ? 67108864 : 33554432;
        } else {
            lVar2 = lVar;
        }
        if ((i11 & 38347923) == 38347922 && c6994qI.j()) {
            c6994qI.I();
        } else {
            p506z0.T t9 = C5790w.f69320a;
            if (z12) {
                c6994qI.P(-1434630012);
                long j10 = ((C2558y) c6994qI.y(C5792x.f69329a)).f23313a;
                f10 = (!((C5775o) c6994qI.y(C5777p.f69253a)).d() ? ((double) F3.m.D(j10)) < 0.5d : ((double) F3.m.D(j10)) > 0.5d) ? 0.87f : 1.0f;
                c6994qI.Y(false);
            } else {
                c6994qI.P(-1434629272);
                long j11 = ((C2558y) c6994qI.y(C5792x.f69329a)).f23313a;
                if (((C5775o) c6994qI.y(C5777p.f69253a)).d()) {
                    F3.m.D(j11);
                } else {
                    F3.m.D(j11);
                }
                c6994qI.Y(false);
                f10 = 0.38f;
            }
            p506z0.F.a(t9.b(Float.valueOf(f10)), H0.i.c(-1483315032, true, new Z(z10, z13, z12, iVar, lVar2, hVar, hVar3, title, str), c6994qI), c6994qI, 56);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.W
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H0.h hVar4 = hVar2;
                    p308oi.l lVar3 = lVar;
                    C2153a0.a(iVar, title, z10, z11, z12, str, hVar, hVar4, lVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
