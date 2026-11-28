package S;

import com.apple.android.music.playback.BR;
import p252m1.InterfaceC5434a0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: S.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2093u {
    public static final void a(O0.i iVar, O0.e eVar, H0.h hVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(380139498);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(eVar) ? 32 : 16;
        }
        int i15 = i12 | BR.showDescription;
        if ((i10 & 3072) == 0) {
            i15 |= c6994qI.C(hVar) ? 2048 : 1024;
        }
        if (c6994qI.s(i15 & 1, (i15 & 1171) != 1170)) {
            if (i13 != 0) {
                iVar = O0.i.a.f14365a;
            }
            if (i14 != 0) {
                eVar = O0.c.a.f14339a;
            }
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            boolean zO = c6994qI.O(interfaceC5434a0D) | ((i15 & 7168) == 2048);
            Object objA = c6994qI.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new r(interfaceC5434a0D, hVar);
                c6994qI.t(objA);
            }
            p252m1.K0.a(iVar, (p308oi.p) objA, c6994qI, i15 & 14, 0);
        } else {
            c6994qI.I();
        }
        O0.i iVar2 = iVar;
        O0.e eVar2 = eVar;
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2089s(iVar2, eVar2, hVar, i10, i11);
        }
    }
}
