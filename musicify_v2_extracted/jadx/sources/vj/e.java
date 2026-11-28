package vj;

import Ei.g0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p082de.AbstractC4927f;
import p426uj.AbstractC6327t;
import p426uj.AbstractC6333z;
import p426uj.C;
import p426uj.C6332y;
import p426uj.H;
import p426uj.Y;
import p426uj.d0;
import p426uj.o0;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends AbstractC4927f {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f77904b = new a();
    }

    public e() {
        super(29);
    }

    public static H i1(H h3) {
        AbstractC6333z type;
        Y yN0 = h3.n0();
        C6332y c6332y = null;
        if (yN0 instanceof p170hj.c) {
            p170hj.c cVar = (p170hj.c) yN0;
            d0 d0Var = cVar.f59258a;
            if (d0Var.c() != p0.IN_VARIANCE) {
                d0Var = null;
            }
            o0 o0VarK0 = (d0Var == null || (type = d0Var.getType()) == null) ? null : type.K0();
            if (cVar.f59259b == null) {
                Collection<AbstractC6333z> collectionB = cVar.b();
                ArrayList arrayList = new ArrayList(p042bi.p.A(collectionB, 10));
                Iterator<T> it = collectionB.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC6333z) it.next()).K0());
                }
                d0 projection = cVar.f59258a;
                kotlin.jvm.internal.l.g(projection, "projection");
                cVar.f59259b = new m(projection, new k(arrayList, 0), (g0) null, 8);
            }
            p484xj.b bVar = p484xj.b.FOR_SUBTYPING;
            m mVar = cVar.f59259b;
            kotlin.jvm.internal.l.d(mVar);
            return new i(bVar, mVar, o0VarK0, h3.U(), h3.I0(), 32);
        }
        if (yN0 instanceof p190ij.s) {
            ((p190ij.s) yN0).getClass();
            p042bi.p.A(null, 10);
            throw null;
        }
        if (!(yN0 instanceof C6332y) || !h3.I0()) {
            return h3;
        }
        C6332y c6332y2 = (C6332y) yN0;
        LinkedHashSet<AbstractC6333z> linkedHashSet = c6332y2.f77086b;
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(linkedHashSet, 10));
        Iterator<T> it2 = linkedHashSet.iterator();
        boolean z10 = false;
        while (it2.hasNext()) {
            arrayList2.add(D1.c.t((AbstractC6333z) it2.next()));
            z10 = true;
        }
        if (z10) {
            AbstractC6333z abstractC6333z = c6332y2.f77085a;
            o0 o0VarT = abstractC6333z != null ? D1.c.t(abstractC6333z) : null;
            arrayList2.isEmpty();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList2);
            linkedHashSet2.hashCode();
            C6332y c6332y3 = new C6332y(linkedHashSet2);
            c6332y3.f77085a = o0VarT;
            c6332y = c6332y3;
        }
        if (c6332y != null) {
            c6332y2 = c6332y;
        }
        return c6332y2.f();
    }

    public final o0 h1(p484xj.f type) {
        o0 o0VarA;
        kotlin.jvm.internal.l.g(type, "type");
        if (!(type instanceof AbstractC6333z)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        o0 o0VarK0 = ((AbstractC6333z) type).K0();
        if (o0VarK0 instanceof H) {
            o0VarA = i1((H) o0VarK0);
        } else {
            if (!(o0VarK0 instanceof AbstractC6327t)) {
                throw new p020ai.n();
            }
            AbstractC6327t abstractC6327t = (AbstractC6327t) o0VarK0;
            H h3 = abstractC6327t.f77077b;
            H hI1 = i1(h3);
            H h10 = abstractC6327t.f77078c;
            H hI2 = i1(h10);
            o0VarA = (hI1 == h3 && hI2 == h10) ? o0VarK0 : C.a(hI1, hI2);
        }
        f fVar = new f(1, this, e.class, "prepareType", "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;", 0);
        AbstractC6333z abstractC6333zJ = P0.o.j(o0VarK0);
        return P0.o.p(o0VarA, abstractC6333zJ != null ? (AbstractC6333z) fVar.invoke(abstractC6333zJ) : null);
    }
}
