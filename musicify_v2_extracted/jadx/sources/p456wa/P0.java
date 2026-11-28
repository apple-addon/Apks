package p456wa;

import B3.h;
import F3.m;
import V0.C2558y;
import java.util.List;
import kotlin.Pair;
import p042bi.H;
import p042bi.o;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f81970a = H.s(new Pair(0, o.t(new C2558y(m.e(4278249643L)), new C2558y(m.e(4294947840L)), new C2558y(m.e(4294935808L)))), new Pair(1, o.t(new C2558y(m.e(4294946816L)), new C2558y(m.e(4294935808L)), new C2558y(m.e(4294901803L)))), new Pair(2, o.t(new C2558y(m.e(4294935808L)), new C2558y(m.e(4294901803L)), new C2558y(m.e(4294901845L)))), new Pair(3, o.t(new C2558y(m.e(4294901803L)), new C2558y(m.e(4294901845L)), new C2558y(m.e(4294915729L)))), new Pair(4, o.t(new C2558y(m.e(4294901845L)), new C2558y(m.e(4294915729L)), new C2558y(m.e(4287580415L)))), new Pair(5, o.t(new C2558y(m.e(4294915729L)), new C2558y(m.e(4287580415L)), new C2558y(m.e(4284954367L)))), new Pair(6, o.t(new C2558y(m.e(4287580415L)), new C2558y(m.e(4284954367L)), new C2558y(m.e(4280566780L)))), new Pair(7, o.t(new C2558y(m.e(4284954367L)), new C2558y(m.e(4280566780L)), new C2558y(m.e(4278240255L)))), new Pair(8, o.t(new C2558y(m.e(4280566780L)), new C2558y(m.e(4278240255L)), new C2558y(m.e(4278249643L)))), new Pair(9, o.t(new C2558y(m.e(4278240255L)), new C2558y(m.e(4278249643L)), new C2558y(m.e(4294947840L)))), new Pair(-1, o.t(new C2558y(m.e(4294901845L)), new C2558y(m.e(4284954367L)), new C2558y(m.e(4278249643L)))));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f81971b = H.s(new Pair(0, o.t(new C2558y(m.e(4280737202L)), new C2558y(m.e(4294883587L)), new C2558y(m.e(4294941476L)))), new Pair(1, o.t(new C2558y(m.e(4294883587L)), new C2558y(m.e(4294941476L)), new C2558y(m.e(4294916923L)))), new Pair(2, o.t(new C2558y(m.e(4294941476L)), new C2558y(m.e(4294916923L)), new C2558y(m.e(4294920300L)))), new Pair(3, o.t(new C2558y(m.e(4294916923L)), new C2558y(m.e(4294920300L)), new C2558y(m.e(4294936497L)))), new Pair(4, o.t(new C2558y(m.e(4294920300L)), new C2558y(m.e(4294936497L)), new C2558y(m.e(4290745593L)))), new Pair(5, o.t(new C2558y(m.e(4294936497L)), new C2558y(m.e(4290745593L)), new C2558y(m.e(4287587577L)))), new Pair(6, o.t(new C2558y(m.e(4290745593L)), new C2558y(m.e(4287587577L)), new C2558y(m.e(4283654378L)))), new Pair(7, o.t(new C2558y(m.e(4287587577L)), new C2558y(m.e(4283654378L)), new C2558y(m.e(4281380847L)))), new Pair(8, o.t(new C2558y(m.e(4283654378L)), new C2558y(m.e(4281380847L)), new C2558y(m.e(4280737202L)))), new Pair(9, o.t(new C2558y(m.e(4281380847L)), new C2558y(m.e(4280737202L)), new C2558y(m.e(4294883587L)))), new Pair(-1, o.t(new C2558y(m.e(4294920300L)), new C2558y(m.e(4287587577L)), new C2558y(m.e(4280737202L)))));

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.Map] */
    public static List a(InterfaceC6988n interfaceC6988n, int i10) {
        List list;
        interfaceC6988n.P(367140276);
        if (h.m(interfaceC6988n)) {
            list = (List) f81971b.get(Integer.valueOf(i10 != -1 ? (i10 - 2015) % 10 : -1));
        } else {
            list = (List) f81970a.get(Integer.valueOf(i10 != -1 ? (i10 - 2015) % 10 : -1));
        }
        interfaceC6988n.J();
        return list;
    }
}
