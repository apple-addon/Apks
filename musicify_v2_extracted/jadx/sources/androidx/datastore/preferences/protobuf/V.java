package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V<T> implements f0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q f30640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0<?, ?> f30641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC2843p<?> f30643d;

    public V(l0<?, ?> l0Var, AbstractC2843p<?> abstractC2843p, Q q2) {
        this.f30641b = l0Var;
        this.f30642c = abstractC2843p.e(q2);
        this.f30643d = abstractC2843p;
        this.f30640a = q2;
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final void a(T t9, T t10) {
        Class<?> cls = g0.f30664a;
        l0<?, ?> l0Var = this.f30641b;
        l0Var.o(t9, l0Var.k(l0Var.g(t9), l0Var.g(t10)));
        if (this.f30642c) {
            g0.k(this.f30643d, t9, t10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final void b(T t9) {
        this.f30641b.j(t9);
        this.f30643d.f(t9);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final boolean c(T t9) {
        this.f30643d.c(t9).e();
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final T d() {
        Q q2 = this.f30640a;
        return q2 instanceof AbstractC2849w ? (T) ((AbstractC2849w) q2).l() : (T) q2.newBuilderForType().e();
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final int e(AbstractC2828a abstractC2828a) {
        l0<?, ?> l0Var = this.f30641b;
        int i10 = l0Var.i(l0Var.g(abstractC2828a));
        if (this.f30642c) {
            h0 h0Var = this.f30643d.c(abstractC2828a).f30753a;
            if (h0Var.f30692a.size() > 0) {
                C2845s.d(h0Var.c(0));
                throw null;
            }
            Iterator<T> it = h0Var.d().iterator();
            if (it.hasNext()) {
                C2845s.d((Map.Entry) it.next());
                throw null;
            }
        }
        return i10;
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final void f(Object obj, C2837j c2837j, C2842o c2842o) throws IOException {
        l0<?, ?> l0Var = this.f30641b;
        m0 m0VarF = l0Var.f(obj);
        AbstractC2843p<?> abstractC2843p = this.f30643d;
        C2845s<T> c2845sD = abstractC2843p.d(obj);
        while (c2837j.a() != Integer.MAX_VALUE) {
            try {
                V<T> v9 = this;
                C2837j c2837j2 = c2837j;
                C2842o c2842o2 = c2842o;
                if (!v9.j(c2837j2, c2842o2, abstractC2843p, c2845sD, l0Var, m0VarF)) {
                    return;
                }
                this = v9;
                c2837j = c2837j2;
                c2842o = c2842o2;
            } finally {
                l0Var.n(obj, m0VarF);
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final int g(AbstractC2849w abstractC2849w) {
        int iHashCode = this.f30641b.g(abstractC2849w).hashCode();
        if (!this.f30642c) {
            return iHashCode;
        }
        return this.f30643d.c(abstractC2849w).f30753a.hashCode() + (iHashCode * 53);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final void h(T t9, s0 s0Var) throws IOException {
        Iterator itG = this.f30643d.c(t9).g();
        if (itG.hasNext()) {
            ((C2845s.b) ((Map.Entry) itG.next()).getKey()).h();
            throw null;
        }
        l0<?, ?> l0Var = this.f30641b;
        l0Var.q(l0Var.g(t9), s0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public final boolean i(AbstractC2849w abstractC2849w, AbstractC2849w abstractC2849w2) {
        l0<?, ?> l0Var = this.f30641b;
        if (!l0Var.g(abstractC2849w).equals(l0Var.g(abstractC2849w2))) {
            return false;
        }
        if (!this.f30642c) {
            return true;
        }
        AbstractC2843p<?> abstractC2843p = this.f30643d;
        return abstractC2843p.c(abstractC2849w).equals(abstractC2843p.c(abstractC2849w2));
    }

    public final boolean j(C2837j c2837j, C2842o c2842o, AbstractC2843p abstractC2843p, C2845s c2845s, l0 l0Var, Object obj) throws IOException {
        int i10 = c2837j.f30711b;
        Q q2 = this.f30640a;
        if (i10 != 11) {
            if ((i10 & 7) != 2) {
                return c2837j.x();
            }
            AbstractC2849w.e eVarB = abstractC2843p.b(c2842o, q2, i10 >>> 3);
            if (eVarB == null) {
                return l0Var.l(0, c2837j, obj);
            }
            abstractC2843p.h(eVarB);
            throw null;
        }
        int iV = 0;
        AbstractC2849w.e eVarB2 = null;
        AbstractC2835h abstractC2835hE = null;
        while (c2837j.a() != Integer.MAX_VALUE) {
            int i11 = c2837j.f30711b;
            if (i11 == 16) {
                c2837j.w(0);
                iV = c2837j.f30710a.v();
                eVarB2 = abstractC2843p.b(c2842o, q2, iV);
            } else if (i11 == 26) {
                if (eVarB2 != null) {
                    abstractC2843p.h(eVarB2);
                    throw null;
                }
                abstractC2835hE = c2837j.e();
            } else if (!c2837j.x()) {
                break;
            }
        }
        if (c2837j.f30711b != 12) {
            throw new C2852z("Protocol message end-group tag did not match expected tag.");
        }
        if (abstractC2835hE == null) {
            return true;
        }
        if (eVarB2 == null) {
            l0Var.d(obj, iV, abstractC2835hE);
            return true;
        }
        abstractC2843p.i(eVarB2);
        throw null;
    }
}
