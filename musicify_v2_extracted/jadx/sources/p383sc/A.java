package p383sc;

import H0.h;
import Q7.f;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.P0;
import p506z0.S0;
import p506z0.T;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T f75595a = new T(new f(6));

    public static final void a(final q colors, final h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        l.g(colors, "colors");
        C6994q c6994qI = interfaceC6988n.i(2075500264);
        if ((((c6994qI.O(colors) ? 4 : 2) | i10) & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            F.b(new P0[]{f75595a.b(colors), S5.f78580a.b(X.f86330d)}, hVar, c6994qI, 56);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(hVar, i10) { // from class: sc.z

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ h f75674b;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(49);
                    h hVar2 = this.f75674b;
                    A.a(this.f75673a, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
