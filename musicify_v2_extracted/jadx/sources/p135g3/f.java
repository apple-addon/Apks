package p135g3;

import H0.h;
import Nj.K;
import X2.C2700b;
import X2.s;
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
public final class f {
    public static final void a(s sVar, C4987a c4987a, final h hVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        int i13;
        C6994q c6994qI = interfaceC6988n.i(227045628);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
        } else {
            i12 = (c6994qI.O(sVar) ? 4 : 2) | i10;
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
            i13 = i12 | 48;
        } else {
            i13 = i12 | (c6994qI.O(c4987a) ? 32 : 16);
        }
        if ((i13 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (i14 != 0) {
                sVar = s.a.f25535a;
            }
            if (i15 != 0) {
                c4987a = C4987a.f58546c;
            }
            c6994qI.z(1849434622);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = C4991e.f58562a;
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
            H1.c(sVar, new C4988b(0), c6994qI);
            H1.c(c4987a, new C4989c(0), c6994qI);
            hVar.invoke(c6994qI, 6);
            c6994qI.Y(true);
            c6994qI.Y(false);
            c6994qI.Y(false);
        }
        final s sVar2 = sVar;
        final C4987a c4987a2 = c4987a;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(c4987a2, hVar, i10, i11) { // from class: g3.d

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C4987a f58559b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ h f58560c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f58561d;

                {
                    this.f58561d = i11;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(385);
                    h hVar2 = this.f58560c;
                    int i16 = this.f58561d;
                    f.a(this.f58558a, this.f58559b, hVar2, (InterfaceC6988n) obj, iM, i16);
                    return Unit.f62964a;
                }
            };
        }
    }
}
