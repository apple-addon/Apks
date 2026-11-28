package Z2;

import G4.C1135c;
import Nj.C1732x;
import Nj.C1735z;
import X2.C2700b;
import android.widget.RemoteViews;
import com.apple.android.music.playback.BR;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Z2.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2752f {
    public static final void a(RemoteViews remoteViews, X2.s sVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-647353345);
        int i11 = (c6994qI.C(remoteViews) ? 4 : 2) | i10 | (c6994qI.O(sVar) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            b(remoteViews, sVar, c6994qI, ((i11 << 3) & 896) | (i11 & 14) | 3120);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2748d(i10, 0, remoteViews, sVar);
        }
    }

    public static final void b(RemoteViews remoteViews, X2.s sVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        H0.h hVar = C.f27625a;
        C6994q c6994qI = interfaceC6988n.i(785555579);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(remoteViews) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.e(-1) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(sVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(hVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = C2750e.f27746a;
                c6994qI.t(objA);
            }
            p308oi.a aVar = (p308oi.a) ((p445vi.g) objA);
            c6994qI.z(-683746039);
            int i12 = ((((i11 >> 3) & 896) | 6) & 896) | 6;
            c6994qI.z(-548224868);
            if (!(c6994qI.f86142a instanceof C2700b)) {
                Nj.K.g();
                throw null;
            }
            c6994qI.l();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(remoteViews, new C1732x(1), c6994qI);
            C2744b c2744b = new C2744b();
            if (c6994qI.f86139S || !kotlin.jvm.internal.l.c(c6994qI.A(), -1)) {
                c6994qI.t(-1);
                c6994qI.a(-1, c2744b);
            }
            H1.c(sVar, new C1735z(2, (byte) 0), c6994qI);
            C1135c.e((i12 >> 6) & 14, hVar, c6994qI, true, false);
            c6994qI.Y(false);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2746c(i10, 0, remoteViews, sVar);
        }
    }
}
