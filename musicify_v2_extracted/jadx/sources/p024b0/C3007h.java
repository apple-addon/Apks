package p024b0;

import O0.h;
import O0.i;
import S.B0;
import Z2.C2746c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p042bi.x;
import p042bi.y;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.q;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.A;
import p507z1.C7015c;

/* JADX INFO: renamed from: b0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3007h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pair<List<C7015c.d<A>>, List<C7015c.d<q<String, InterfaceC6988n, Integer, Unit>>>> f34519a;

    /* JADX INFO: renamed from: b0.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC5434a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f34520a = new a();

        @Override // p252m1.InterfaceC5434a0
        public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(list.get(i10).z(j10));
            }
            return interfaceC5440d0.G0(O1.a.h(j10), O1.a.g(j10), y.f36259a, new B0(arrayList, 2));
        }
    }

    static {
        x xVar = x.f36258a;
        f34519a = new Pair<>(xVar, xVar);
    }

    public static final void a(C7015c c7015c, List<C7015c.d<q<String, InterfaceC6988n, Integer, Unit>>> list, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1794596951);
        int i11 = (i10 & 6) == 0 ? (c6994qI.O(c7015c) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(list) ? 32 : 16;
        }
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                C7015c.d<q<String, InterfaceC6988n, Integer, Unit>> dVar = list.get(i12);
                q<String, InterfaceC6988n, Integer, Unit> qVar = dVar.f86357a;
                Object objA = c6994qI.A();
                if (objA == InterfaceC6988n.a.f86081a) {
                    objA = a.f34520a;
                    c6994qI.t(objA);
                }
                InterfaceC5434a0 interfaceC5434a0 = (InterfaceC5434a0) objA;
                i.a aVar = i.a.f14365a;
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                J0 j0T = c6994qI.T();
                i iVarC = h.c(aVar, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                qVar.invoke(c7015c.subSequence(dVar.f86358b, dVar.f86359c).f86347b, c6994qI, 0);
                c6994qI.Y(true);
            }
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2746c(i10, 1, c7015c, list);
        }
    }
}
