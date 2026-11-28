package Sb;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class N1 {
    public static final void a(final float f10, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        O0.i.a aVar = O0.i.a.f14365a;
        C6994q c6994qI = interfaceC6988n.i(1120059151);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.d(f10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(aVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(hVar) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            p506z0.E1 e10 = C5675o0.f67966h;
            p506z0.F.a(e10.b(new O1.d(((O1.c) c6994qI.y(e10)).getDensity(), 1.0f)), H0.i.c(1576707023, true, new L1(f10, hVar), c6994qI), c6994qI, 56);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.I1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H0.h hVar2 = hVar;
                    N1.a(f10, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final String initials, final float f10, final O0.i.a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        kotlin.jvm.internal.l.g(initials, "initials");
        C6994q c6994qI = interfaceC6988n.i(1677824784);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(initials) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.d(f10) ? 32 : 16;
        }
        int i12 = i11 | BR.showDescription;
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            aVar = O0.i.a.f14365a;
            int i13 = i12 >> 3;
            a(f10, H0.i.c(-513853169, true, new M1(initials), c6994qI), c6994qI, (i13 & 112) | (i13 & 14) | BR.showDescription);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.H1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    float f11 = f10;
                    O0.i.a aVar2 = aVar;
                    N1.b(initials, f11, aVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
