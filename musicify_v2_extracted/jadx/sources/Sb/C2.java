package Sb;

import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2 {
    public static final void a(final O0.i iVar, final String title, final String str, final boolean z10, final boolean z11, final p308oi.a onSelected, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        int i12;
        int i13;
        kotlin.jvm.internal.l.g(title, "title");
        kotlin.jvm.internal.l.g(onSelected, "onSelected");
        C6994q c6994qI = interfaceC6988n.i(-1591866621);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(title) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(str) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.c(z10) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.c(z11) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(onSelected) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i11) == 74898 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (z10) {
                i12 = 1866815947;
                i13 = R.string.selected;
            } else {
                i12 = 1866883465;
                i13 = R.string.unselected;
            }
            String strC = I.W.c(c6994qI, i12, i13, c6994qI, false);
            c6994qI.P(1999897341);
            boolean zO = c6994qI.O(strC);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new Ba.a0(strC, 1);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarB = p447w1.v.b(iVar, false, (p308oi.l) objA);
            c6994qI.P(1999901114);
            boolean z12 = ((i11 & 7168) == 2048) | ((458752 & i11) == 131072);
            Object objA2 = c6994qI.A();
            if (z12 || objA2 == c0912a) {
                objA2 = new p308oi.a() { // from class: Sb.y2
                    @Override // p308oi.a
                    public final Object invoke() {
                        if (!z10) {
                            onSelected.invoke();
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            S4.a(iVarB, title, str, z11, false, false, false, (p308oi.a) objA2, null, H0.i.c(587084768, true, new B2(z10, z11), c6994qI), c6994qI, (i11 & 112) | com.google.android.exoplayer2.C.ENCODING_PCM_32BIT | (i11 & 896) | ((i11 >> 3) & 7168), 368);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.z2
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    boolean z13 = z11;
                    p308oi.a aVar = onSelected;
                    C2.a(iVar, title, str, z10, z13, aVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
