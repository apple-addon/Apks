package Ci;

import Bi.s;
import Ei.B;
import Ei.C1084q;
import Ei.C1087u;
import Ei.D;
import Ei.EnumC1073f;
import Ei.InterfaceC1071d;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.b0;
import Ei.e0;
import Ei.g0;
import Ei.l0;
import Ei.r;
import Hi.AbstractC1205d;
import Hi.c0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.o;
import p042bi.p;
import p042bi.v;
import p042bi.x;
import p426uj.AbstractC6310b;
import p426uj.AbstractC6333z;
import p426uj.C;
import p426uj.H;
import p426uj.W;
import p426uj.Y;
import p426uj.f0;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends AbstractC1205d {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final p087dj.b f2175x = new p087dj.b(s.l, p087dj.f.o("Function"));

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final p087dj.b f2176y = new p087dj.b(s.f1485i, p087dj.f.o("KFunction"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p408tj.c f2177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bi.c f2178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f2179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2180h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f2181j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f2182k;
    public final List<g0> l;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC6310b {
        public a() {
            super(b.this.f2177e);
        }

        @Override // p426uj.AbstractC6310b, p426uj.Y
        public final InterfaceC1075h d() {
            return b.this;
        }

        @Override // p426uj.Y
        public final boolean e() {
            return true;
        }

        @Override // p426uj.AbstractC6314f
        public final Collection<AbstractC6333z> g() {
            List listT;
            b bVar = b.this;
            f fVar = bVar.f2179g;
            f.a aVar = f.a.f2186c;
            if (l.c(fVar, aVar)) {
                listT = Bd.c.l(b.f2175x);
            } else {
                boolean zC = l.c(fVar, f.b.f2187c);
                int i10 = bVar.f2180h;
                if (zC) {
                    listT = o.t(b.f2176y, new p087dj.b(s.l, aVar.a(i10)));
                } else {
                    f.d dVar = f.d.f2189c;
                    if (l.c(fVar, dVar)) {
                        listT = Bd.c.l(b.f2175x);
                    } else {
                        if (!l.c(fVar, f.c.f2188c)) {
                            int i11 = Ej.a.f3477a;
                            throw new IllegalStateException("should not be called");
                        }
                        listT = o.t(b.f2176y, new p087dj.b(s.f1482f, dVar.a(i10)));
                    }
                }
            }
            D d10 = bVar.f2178f.d();
            List<p087dj.b> list = listT;
            ArrayList arrayList = new ArrayList(p.A(list, 10));
            for (p087dj.b bVar2 : list) {
                InterfaceC1072e interfaceC1072eA = C1087u.a(d10, bVar2);
                if (interfaceC1072eA == null) {
                    throw new IllegalStateException(("Built-in class " + bVar2 + " not found").toString());
                }
                List listH0 = v.H0(interfaceC1072eA.i().getParameters().size(), bVar.l);
                ArrayList arrayList2 = new ArrayList(p.A(listH0, 10));
                Iterator it = listH0.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new f0(((g0) it.next()).m()));
                }
                W.f77019b.getClass();
                arrayList.add(C.b(W.f77020c, interfaceC1072eA, arrayList2));
            }
            return v.M0(arrayList);
        }

        @Override // p426uj.Y
        public final List<g0> getParameters() {
            return b.this.l;
        }

        @Override // p426uj.AbstractC6314f
        public final e0 k() {
            return e0.a.f3436a;
        }

        @Override // p426uj.AbstractC6310b
        /* JADX INFO: renamed from: p */
        public final InterfaceC1072e d() {
            return b.this;
        }

        public final String toString() {
            return b.this.toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(p408tj.c cVar, Bi.c containingDeclaration, f fVar, int i10) {
        super(cVar, fVar.a(i10));
        l.g(containingDeclaration, "containingDeclaration");
        this.f2177e = cVar;
        this.f2178f = containingDeclaration;
        this.f2179g = fVar;
        this.f2180h = i10;
        this.f2181j = new a();
        this.f2182k = new d(cVar, this);
        ArrayList arrayList = new ArrayList();
        p425ui.f fVar2 = new p425ui.f(1, i10, 1);
        ArrayList arrayList2 = new ArrayList(p.A(fVar2, 10));
        Iterator<Integer> it = fVar2.iterator();
        while (((p425ui.e) it).f76981c) {
            int iA = ((p042bi.D) it).a();
            arrayList.add(c0.Q0(this, p0.IN_VARIANCE, p087dj.f.o("P" + iA), arrayList.size(), this.f2177e));
            arrayList2.add(Unit.f62964a);
        }
        arrayList.add(c0.Q0(this, p0.OUT_VARIANCE, p087dj.f.o("R"), arrayList.size(), this.f2177e));
        this.l = v.M0(arrayList);
        c.a aVar = c.Companion;
        f functionTypeKind = this.f2179g;
        aVar.getClass();
        l.g(functionTypeKind, "functionTypeKind");
        if (functionTypeKind.equals(f.a.f2186c) || functionTypeKind.equals(f.d.f2189c) || functionTypeKind.equals(f.b.f2187c)) {
            return;
        }
        functionTypeKind.equals(f.c.f2188c);
    }

    @Override // Ei.InterfaceC1076i
    public final boolean A() {
        return false;
    }

    @Override // Ei.InterfaceC1072e
    public final /* bridge */ /* synthetic */ InterfaceC1071d F() {
        return null;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean G0() {
        return false;
    }

    @Override // Ei.InterfaceC1072e
    public final l0<H> T() {
        return null;
    }

    @Override // Ei.A
    public final boolean X() {
        return false;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean Z() {
        return false;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean c0() {
        return false;
    }

    @Override // Ei.InterfaceC1078k
    public final InterfaceC1078k d() {
        return this.f2178f;
    }

    @Override // Ei.InterfaceC1072e
    public final /* bridge */ /* synthetic */ Collection f() {
        return x.f36258a;
    }

    @Override // Fi.a
    public final Fi.g getAnnotations() {
        return Fi.g.a.f4448a;
    }

    @Override // Ei.InterfaceC1072e
    public final EnumC1073f getKind() {
        return EnumC1073f.INTERFACE;
    }

    @Override // Ei.InterfaceC1072e, Ei.A, Ei.InterfaceC1082o
    public final r getVisibility() {
        C1084q.h PUBLIC = C1084q.f3456e;
        l.f(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // Ei.InterfaceC1081n
    public final b0 h() {
        return b0.f3431a;
    }

    @Override // Ei.A
    public final boolean h0() {
        return false;
    }

    @Override // Ei.InterfaceC1075h
    public final Y i() {
        return this.f2181j;
    }

    @Override // Ei.A
    public final boolean isExternal() {
        return false;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean isInline() {
        return false;
    }

    @Override // Ei.InterfaceC1072e
    public final p288nj.l j0() {
        return nj.l.b.f66134b;
    }

    @Override // Ei.InterfaceC1072e
    public final /* bridge */ /* synthetic */ InterfaceC1072e k0() {
        return null;
    }

    @Override // Ei.InterfaceC1072e, Ei.InterfaceC1076i
    public final List<g0> n() {
        return this.l;
    }

    @Override // Ei.InterfaceC1072e, Ei.A
    public final B p() {
        return B.ABSTRACT;
    }

    @Override // Ei.InterfaceC1072e
    public final boolean q() {
        return false;
    }

    @Override // Hi.J
    public final p288nj.l t(vj.g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f2182k;
    }

    public final String toString() {
        String strE = getName().e();
        l.f(strE, "asString(...)");
        return strE;
    }

    @Override // Ei.InterfaceC1072e
    public final /* bridge */ /* synthetic */ Collection z() {
        return x.f36258a;
    }
}
