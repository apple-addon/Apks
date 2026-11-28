package p236l3;

import F9.k;
import K.o1;
import L0.c;
import Nj.K;
import Qj.C1843s;
import W.t0;
import X2.C2700b;
import X2.s;
import X2.t;
import com.apple.android.music.library3.librarypin.o;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.l;
import p308oi.p;
import p445vi.g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a extends C5267k implements p308oi.a<p236l3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f63416a = new a(0, p236l3.a.class, "<init>", "<init>()V", 0);

        @Override // p308oi.a
        public final p236l3.a invoke() {
            return new p236l3.a();
        }
    }

    public static final void a(final String str, s sVar, final f fVar, int i10, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        C6994q c6994qI = interfaceC6988n.i(-192911377);
        int i13 = (c6994qI.O(str) ? 4 : 2) | i11;
        int i14 = i12 & 2;
        if (i14 != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= c6994qI.O(sVar) ? 32 : 16;
        }
        int i15 = i13 | (c6994qI.O(fVar) ? 256 : 128);
        int i16 = i12 & 8;
        if (i16 != 0) {
            i15 |= 3072;
        } else if ((i11 & 3072) == 0) {
            i15 |= c6994qI.e(i10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i15 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.z0();
            if ((i11 & 1) == 0 || c6994qI.g0()) {
                if (i14 != 0) {
                    sVar = s.a.f25535a;
                }
                if (i16 != 0) {
                    i10 = Log.LOG_LEVEL_OFF;
                }
            } else {
                c6994qI.I();
            }
            c6994qI.Z();
            c6994qI.z(1849434622);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = a.f63416a;
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            p308oi.a aVar = (p308oi.a) ((g) objA);
            c6994qI.z(-1115894518);
            c6994qI.z(1886828752);
            if (!(c6994qI.f86142a instanceof C2700b)) {
                K.g();
                throw null;
            }
            c6994qI.l();
            if (c6994qI.f86139S) {
                c6994qI.H(new t(aVar));
            } else {
                c6994qI.r();
            }
            H1.c(str, new C1843s(2), c6994qI);
            H1.c(sVar, new c(1), c6994qI);
            H1.c(fVar, new t0(1), c6994qI);
            o1 o1Var = new o1(1);
            if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(i10))) {
                c6994qI.t(Integer.valueOf(i10));
                c6994qI.a(Integer.valueOf(i10), o1Var);
            }
            k.g(c6994qI, true, false, false);
        }
        final s sVar2 = sVar;
        final int i17 = i10;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: l3.d
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    int i18 = i17;
                    e.a(str, sVar2, fVar, i18, (InterfaceC6988n) obj, iM, i12);
                    return Unit.f62964a;
                }
            };
        }
    }
}
