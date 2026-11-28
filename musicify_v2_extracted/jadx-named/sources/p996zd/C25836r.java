package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import java.util.Iterator;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.EnumC21204v;
import p798od.InterfaceC21185c;
import p818pd.InterfaceC21625a;
import p915vd.AbstractC23742d;
import p954xd.AbstractC25104g;

/* JADX INFO: renamed from: zd.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC21625a
public final class C25836r extends AbstractC25820b<Iterable<?>> {
    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: d */
    public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
        return !((Iterable) obj).iterator().hasNext();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        Iterator<?> it;
        Iterable<?> iterable = (Iterable) obj;
        Boolean bool = this.f89343f;
        if (bool == null) {
            if (abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) {
                if (iterable != null) {
                    it = iterable.iterator();
                    if (it.hasNext()) {
                        it.next();
                        if (!it.hasNext()) {
                            mo31393q(iterable, abstractC16302f, abstractC21205w);
                            return;
                        }
                    }
                }
            } else if (bool == Boolean.TRUE) {
                if (iterable != null) {
                    it = iterable.iterator();
                    if (it.hasNext()) {
                        it.next();
                        if (!it.hasNext()) {
                            mo31393q(iterable, abstractC16302f, abstractC21205w);
                            return;
                        }
                    }
                }
            }
        } else if (bool == Boolean.TRUE) {
            if (iterable != null) {
                it = iterable.iterator();
                if (it.hasNext()) {
                    it.next();
                    if (!it.hasNext()) {
                        mo31393q(iterable, abstractC16302f, abstractC21205w);
                        return;
                    }
                }
            }
        }
        abstractC16302f.mo627e0();
        mo31393q(iterable, abstractC16302f, abstractC21205w);
        abstractC16302f.mo632l();
    }

    @Override // p954xd.AbstractC25104g
    /* JADX INFO: renamed from: o */
    public final AbstractC25104g<?> mo31214o(AbstractC23742d abstractC23742d) {
        return new C25836r(this, this.f89341d, abstractC23742d, this.f89345h, this.f89343f);
    }

    @Override // p996zd.AbstractC25820b
    /* JADX INFO: renamed from: r */
    public final AbstractC25820b<Iterable<?>> mo31394r(InterfaceC21185c interfaceC21185c, AbstractC23742d abstractC23742d, AbstractC21194l abstractC21194l, Boolean bool) {
        return new C25836r(this, interfaceC21185c, abstractC23742d, abstractC21194l, bool);
    }

    @Override // p996zd.AbstractC25820b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void mo31393q(Iterable<?> iterable, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        AbstractC21194l<Object> abstractC21194l;
        Iterator<?> it = iterable.iterator();
        if (it.hasNext()) {
            Class<?> cls = null;
            AbstractC21194l<Object> abstractC21194lM27973m = null;
            do {
                Object next = it.next();
                if (next == null) {
                    abstractC21205w.m27968h(abstractC16302f);
                } else {
                    AbstractC21194l<Object> abstractC21194l2 = this.f89345h;
                    if (abstractC21194l2 == null) {
                        Class<?> cls2 = next.getClass();
                        if (cls2 != cls) {
                            abstractC21194lM27973m = abstractC21205w.m27973m(cls2, this.f89341d);
                            cls = cls2;
                        }
                        abstractC21194l = abstractC21194lM27973m;
                    } else {
                        abstractC21194l = abstractC21194lM27973m;
                        abstractC21194lM27973m = abstractC21194l2;
                    }
                    AbstractC23742d abstractC23742d = this.f89344g;
                    if (abstractC23742d == null) {
                        abstractC21194lM27973m.mo27947f(next, abstractC16302f, abstractC21205w);
                    } else {
                        abstractC21194lM27973m.mo27948g(next, abstractC16302f, abstractC21205w, abstractC23742d);
                    }
                    abstractC21194lM27973m = abstractC21194l;
                }
            } while (it.hasNext());
        }
    }
}
