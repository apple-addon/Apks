package Sb;

import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class N4 {
    public static final void a(final O0.i iVar, final boolean z10, final String title, final String str, final boolean z11, final p308oi.l onValueChange, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        int i12;
        int i13;
        kotlin.jvm.internal.l.g(title, "title");
        kotlin.jvm.internal.l.g(onValueChange, "onValueChange");
        C6994q c6994qI = interfaceC6988n.i(628410288);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.c(z10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(title) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(str) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.c(z11) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(onValueChange) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i11) == 74898 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (z10) {
                i12 = 585131510;
                i13 = R.string.content_description_switch_is_on;
            } else {
                i12 = 585222805;
                i13 = R.string.content_description_switch_is_off;
            }
            String strC = I.W.c(c6994qI, i12, i13, c6994qI, false);
            c6994qI.P(-2059316203);
            boolean zO = c6994qI.O(strC);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new J4(strC, 0);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarB = p447w1.v.b(iVar, false, (p308oi.l) objA);
            c6994qI.P(-2059312593);
            boolean z12 = ((i11 & 112) == 32) | ((458752 & i11) == 131072);
            Object objA2 = c6994qI.A();
            if (z12 || objA2 == c0912a) {
                objA2 = new K4(onValueChange, z10);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            int i14 = i11 >> 3;
            S4.a(iVarB, title, str, z11, false, false, false, (p308oi.a) objA2, null, H0.i.c(-1343345331, true, new M4(onValueChange, z10, z11), c6994qI), c6994qI, (i14 & 112) | com.google.android.exoplayer2.C.ENCODING_PCM_32BIT | (i14 & 896) | (i14 & 7168), 368);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.L4
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    boolean z13 = z11;
                    p308oi.l lVar = onValueChange;
                    N4.a(iVar, z10, title, str, z13, lVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
