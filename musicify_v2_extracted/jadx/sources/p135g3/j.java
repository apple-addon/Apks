package p135g3;

import Ck.B;
import H0.h;
import Nj.K;
import X2.C2700b;
import X2.s;
import Z2.C2784v0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p308oi.a;
import p308oi.p;
import p445vi.g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final void a(s sVar, int i10, int i11, final h hVar, InterfaceC6988n interfaceC6988n, final int i12, final int i13) {
        int i14;
        int i15;
        int i16;
        C6994q c6994qI = interfaceC6988n.i(-474572032);
        int i17 = i13 & 1;
        if (i17 != 0) {
            i14 = i12 | 6;
        } else {
            i14 = (c6994qI.O(sVar) ? 4 : 2) | i12;
        }
        int i18 = i13 & 2;
        if (i18 != 0) {
            i15 = i14 | 48;
        } else {
            i15 = i14 | (c6994qI.e(i10) ? 32 : 16);
        }
        int i19 = i13 & 4;
        if (i19 != 0) {
            i16 = i15 | BR.showDescription;
        } else {
            i16 = i15 | (c6994qI.e(i11) ? 256 : 128);
        }
        if ((i16 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (i17 != 0) {
                sVar = s.a.f25535a;
            }
            if (i18 != 0) {
                i10 = 0;
            }
            if (i19 != 0) {
                i11 = 0;
            }
            c6994qI.z(1849434622);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = i.f58569a;
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            a aVar = (a) ((g) objA);
            c6994qI.z(-683746039);
            c6994qI.z(-548224868);
            if (!(c6994qI.f86142a instanceof C2700b)) {
                K.g();
                throw null;
            }
            c6994qI.l();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(sVar, new B(1), c6994qI);
            H1.c(new C4987a.C0691a(i11), new C2784v0(1, (byte) 0), c6994qI);
            H1.c(new C4987a.b(i10), new g(0), c6994qI);
            hVar.invoke(l.f58570a, c6994qI, 54);
            c6994qI.Y(true);
            c6994qI.Y(false);
            c6994qI.Y(false);
        }
        final s sVar2 = sVar;
        final int i20 = i10;
        final int i21 = i11;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(i20, i21, hVar, i12, i13) { // from class: g3.h

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ int f58565b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f58566c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ H0.h f58567d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f58568e;

                {
                    this.f58568e = i13;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(3073);
                    H0.h hVar2 = this.f58567d;
                    int i22 = this.f58568e;
                    j.a(this.f58564a, this.f58565b, this.f58566c, hVar2, (InterfaceC6988n) obj, iM, i22);
                    return Unit.f62964a;
                }
            };
        }
    }
}
