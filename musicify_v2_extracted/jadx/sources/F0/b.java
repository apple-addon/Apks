package F0;

import E0.d;
import E0.t;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import p042bi.AbstractC3146j;
import p506z0.U0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b<E> extends AbstractC3146j<E> implements C0.b<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f3694d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d<E, a> f3697c;

    static {
        G0.b bVar = G0.b.f4531a;
        f3694d = new b(bVar, bVar, d.f3012c);
    }

    public b(Object obj, Object obj2, d<E, a> dVar) {
        this.f3695a = obj;
        this.f3696b = obj2;
        this.f3697c = dVar;
    }

    @Override // java.util.Collection, java.util.Set, C0.b
    public final b add(Object obj) {
        d<E, a> dVar = this.f3697c;
        if (dVar.containsKey(obj)) {
            return this;
        }
        if (isEmpty()) {
            return new b(obj, obj, dVar.h(obj, new a()));
        }
        Object obj2 = this.f3696b;
        a aVar = dVar.get(obj2);
        l.d(aVar);
        return new b(this.f3695a, obj, dVar.h(obj2, new a(aVar.f3692a, obj)).h(obj, new a(obj2, G0.b.f4531a)));
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f3697c.containsKey(obj);
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
        return this.f3697c.d();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        return new c(this.f3695a, this.f3697c);
    }

    @Override // C0.b
    public final b o0(U0.c cVar) {
        d<E, a> dVarH = this.f3697c;
        a aVar = dVarH.get(cVar);
        if (aVar == null) {
            return this;
        }
        int iHashCode = cVar != null ? cVar.hashCode() : 0;
        t<E, a> tVar = dVarH.f3013a;
        t<E, a> tVarV = tVar.v(iHashCode, cVar, 0);
        if (tVar != tVarV) {
            dVarH = tVarV == null ? d.f3012c : new d<>(tVarV, dVarH.f3014b - 1);
        }
        G0.b bVar = G0.b.f4531a;
        Object obj = aVar.f3692a;
        boolean z10 = obj != bVar;
        Object obj2 = aVar.f3693b;
        if (z10) {
            a aVar2 = dVarH.get(obj);
            l.d(aVar2);
            dVarH = dVarH.h(obj, new a(aVar2.f3692a, obj2));
        }
        if (obj2 != bVar) {
            a aVar3 = dVarH.get(obj2);
            l.d(aVar3);
            dVarH = dVarH.h(obj2, new a(obj, aVar3.f3693b));
        }
        Object obj3 = obj != bVar ? this.f3695a : obj2;
        if (obj2 != bVar) {
            obj = this.f3696b;
        }
        return new b(obj3, obj, dVarH);
    }
}
