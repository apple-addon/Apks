package p341qc;

import C4.f;
import H0.h;
import X2.j;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p263mc.O;
import p308oi.p;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f74164a = new h(-888781099, a.f74165a, false);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f74165a = new a();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O.f65263a.getClass();
                InterfaceC7000t0 interfaceC7000t0C = f.c(O.f65273k, interfaceC6988n2);
                String str = ((O.d) interfaceC7000t0C.getValue()).f65284a;
                String str2 = str == null ? "" : str;
                String str3 = ((O.d) interfaceC7000t0C.getValue()).f65285b;
                String str4 = ((O.d) interfaceC7000t0C.getValue()).f65288e;
                String str5 = str4 == null ? "" : str4;
                boolean z10 = ((O.d) interfaceC7000t0C.getValue()).f65292i;
                O.c cVar = ((O.d) interfaceC7000t0C.getValue()).f65294k;
                boolean z11 = ((O.d) interfaceC7000t0C.getValue()).l;
                boolean z12 = ((O.d) interfaceC7000t0C.getValue()).f65295m;
                E1 e10 = j.f25516a;
                O1.f fVar = (O1.f) o.k(new O1.f(O1.h.b(((O1.h) interfaceC6988n2.y(e10)).f14399a)), new O1.f(O1.f.a(O1.h.c(((O1.h) interfaceC6988n2.y(e10)).f14399a), p302oc.b.f67340i) < 0 ? p302oc.b.f67335d : p302oc.b.f67334c));
                Qb.a.f15781a.getClass();
                r.b(fVar.f14397a, str2, str3, str5, z10, cVar, z11, z12, Qb.a.h(), interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }
}
