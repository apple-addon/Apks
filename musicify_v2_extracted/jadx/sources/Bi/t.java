package Bi;

import Ei.B;
import Ei.C1084q;
import Ei.EnumC1073f;
import Ei.InterfaceC1088v;
import Hi.C1216o;
import Hi.C1221u;
import Hi.O;
import Hi.c0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p426uj.C6318j;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O f1547a;

    static {
        wj.l lVar = wj.l.f82361a;
        C1221u c1221u = new C1221u(wj.l.f82362b, s.f1482f);
        EnumC1073f enumC1073f = EnumC1073f.INTERFACE;
        p087dj.f fVarF = s.f1483g.f56897a.f();
        tj.c.a aVar = p408tj.c.f76299e;
        O o10 = new O(c1221u, enumC1073f, fVarF, aVar);
        B b10 = B.ABSTRACT;
        if (b10 == null) {
            O.u(6);
            throw null;
        }
        o10.f6413h = b10;
        C1084q.h hVar = C1084q.f3456e;
        if (hVar == null) {
            O.u(9);
            throw null;
        }
        o10.f6414j = hVar;
        List listL = Bd.c.l(c0.Q0(o10, p0.IN_VARIANCE, p087dj.f.o("T"), 0, aVar));
        if (o10.l != null) {
            throw new IllegalStateException("Type parameters are already set for " + o10.getName());
        }
        ArrayList arrayList = new ArrayList(listL);
        o10.l = arrayList;
        o10.f6415k = new C6318j(o10, arrayList, o10.f6416x, o10.f6417y);
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            O.u(13);
            throw null;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((C1216o) ((InterfaceC1088v) it.next())).V0(o10.m());
        }
        f1547a = o10;
    }
}
