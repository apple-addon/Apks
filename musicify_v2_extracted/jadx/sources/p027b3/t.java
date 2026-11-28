package p027b3;

import F9.k;
import H0.h;
import L1.b;
import Nj.K;
import X2.C2700b;
import X2.s;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import kotlin.Unit;
import p135g3.C4987a;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p445vi.g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t {
    public static final void a(final s sVar, final int i10, final l lVar, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(1060451148);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.O(sVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.e(i10) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(lVar) ? 256 : 128;
        }
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.z0();
            if ((i11 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = o.f35023a;
                c6994qI.t(objA);
            }
            a aVar = (a) ((g) objA);
            C4987a c4987a = new C4987a(i10, 1);
            ArrayList arrayList = new ArrayList();
            lVar.invoke(new s(arrayList));
            h hVar = new h(-1119459778, new i(arrayList, 0, c4987a), true);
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
            H1.c(sVar, new m(0), c6994qI);
            H1.c(new C4987a.C0691a(i10), new b(2), c6994qI);
            hVar.invoke(c6994qI, 0);
            k.g(c6994qI, true, false, false);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: b3.n
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    int i13 = i10;
                    l lVar2 = lVar;
                    t.a(sVar, i13, lVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final long j10, final C4987a c4987a, final h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(1266032519);
        if ((((c6994qI.f(j10) ? 4 : 2) | i10 | (c6994qI.O(c4987a) ? 32 : 16)) & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.F(1181514974, Long.valueOf(j10));
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = p.f35024a;
                c6994qI.t(objA);
            }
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
            H1.c(Long.valueOf(j10), new L0.t(2), c6994qI);
            H1.c(c4987a, new k(0), c6994qI);
            hVar.invoke(c6994qI, 6);
            c6994qI.Y(true);
            c6994qI.Y(false);
            c6994qI.Y(false);
            c6994qI.Y(false);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(j10, c4987a, hVar, i10) { // from class: b3.l

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ long f35015a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C4987a f35016b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ h f35017c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(385);
                    C4987a c4987a2 = this.f35016b;
                    h hVar2 = this.f35017c;
                    t.b(this.f35015a, c4987a2, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
