package androidx.glance.appwidget.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W<T> implements g0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S f31256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m0<?, ?> f31257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC2894q<?> f31259d;

    public W(m0<?, ?> m0Var, AbstractC2894q<?> abstractC2894q, S s10) {
        this.f31257b = m0Var;
        this.f31258c = abstractC2894q.e(s10);
        this.f31259d = abstractC2894q;
        this.f31256a = s10;
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final void a(T t9, T t10) {
        Class<?> cls = h0.f31285a;
        m0<?, ?> m0Var = this.f31257b;
        m0Var.o(t9, m0Var.k(m0Var.g(t9), m0Var.g(t10)));
        if (this.f31258c) {
            h0.k(this.f31259d, t9, t10);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final void b(T t9) {
        this.f31257b.j(t9);
        this.f31259d.f(t9);
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final boolean c(T t9) {
        this.f31259d.c(t9).d();
        return true;
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final T d() {
        S s10 = this.f31256a;
        return s10 instanceof AbstractC2900x ? (T) ((AbstractC2900x) s10).o() : (T) s10.newBuilderForType().e();
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final void e(Object obj, C2888k c2888k, C2893p c2893p) throws IOException {
        m0<?, ?> m0Var = this.f31257b;
        n0 n0VarF = m0Var.f(obj);
        AbstractC2894q<?> abstractC2894q = this.f31259d;
        C2896t<T> c2896tD = abstractC2894q.d(obj);
        while (c2888k.a() != Integer.MAX_VALUE) {
            try {
                W<T> w = this;
                C2888k c2888k2 = c2888k;
                C2893p c2893p2 = c2893p;
                if (!w.k(c2888k2, c2893p2, abstractC2894q, c2896tD, m0Var, n0VarF)) {
                    return;
                }
                this = w;
                c2888k = c2888k2;
                c2893p = c2893p2;
            } finally {
                m0Var.n(obj, n0VarF);
            }
        }
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final void f(T t9, t0 t0Var) throws IOException {
        Iterator itF = this.f31259d.c(t9).f();
        if (itF.hasNext()) {
            ((C2896t.b) ((Map.Entry) itF.next()).getKey()).h();
            throw null;
        }
        m0<?, ?> m0Var = this.f31257b;
        m0Var.q(m0Var.g(t9), t0Var);
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final int g(AbstractC2900x abstractC2900x) {
        int iHashCode = this.f31257b.g(abstractC2900x).hashCode();
        if (!this.f31258c) {
            return iHashCode;
        }
        return this.f31259d.c(abstractC2900x).f31373a.hashCode() + (iHashCode * 53);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    /* JADX WARN: Code duplicated, block: B:40:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2 A[EDGE_INSN: B:58:0x00a2->B:42:0x00a2 BREAK  A[LOOP:1: B:22:0x005f->B:32:0x0081], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.glance.appwidget.protobuf.g0
    public final void h(T t9, byte[] bArr, int i10, int i11, C2882e.a aVar) throws Throwable {
        Throwable th2;
        AbstractC2900x abstractC2900x = (AbstractC2900x) t9;
        n0 n0Var = abstractC2900x.unknownFields;
        if (n0Var == n0.f31348f) {
            n0Var = new n0();
            abstractC2900x.unknownFields = n0Var;
        }
        n0 n0Var2 = n0Var;
        AbstractC2900x.c cVar = (AbstractC2900x.c) t9;
        C2896t<AbstractC2900x.d> c2896t = cVar.extensions;
        if (c2896t.f31374b) {
            cVar.extensions = c2896t.clone();
        }
        Throwable th3 = null;
        int iL = i10;
        AbstractC2900x.e eVar = null;
        while (iL < i11) {
            AbstractC2900x.e eVarB = eVar;
            int iG = C2882e.g(bArr, iL, aVar);
            int i12 = aVar.f31268a;
            S s10 = this.f31256a;
            AbstractC2894q<?> abstractC2894q = this.f31259d;
            int i13 = 2;
            C2893p c2893p = aVar.f31271d;
            if (i12 != 11) {
                if ((i12 & 7) == 2) {
                    eVarB = abstractC2894q.b(c2893p, s10, i12 >>> 3);
                    if (eVarB != null) {
                        d0 d0Var = d0.f31265c;
                        throw th3;
                    }
                    iL = C2882e.e(i12, bArr, iG, i11, n0Var2, aVar);
                } else {
                    iL = C2882e.l(i12, bArr, iG, i11, aVar);
                }
                eVar = eVarB;
            } else {
                int i14 = 0;
                Object obj = th3;
                while (true) {
                    if (iG >= i11) {
                        th2 = th3;
                        break;
                    }
                    iG = C2882e.g(bArr, iG, aVar);
                    int i15 = aVar.f31268a;
                    th2 = th3;
                    int i16 = i15 >>> 3;
                    int i17 = i15 & 7;
                    if (i16 != i13) {
                        if (i16 == 3) {
                            if (eVarB != null) {
                                d0 d0Var2 = d0.f31265c;
                                throw th2;
                            }
                            if (i17 == 2) {
                                iG = C2882e.a(bArr, iG, aVar);
                                obj = (AbstractC2886i) aVar.f31270c;
                            } else if (i15 == 12) {
                                break;
                            } else {
                                iG = C2882e.l(i15, bArr, iG, i11, aVar);
                            }
                        } else {
                            if (i15 == 12) {
                                break;
                                break;
                            }
                            iG = C2882e.l(i15, bArr, iG, i11, aVar);
                        }
                    } else if (i17 == 0) {
                        iG = C2882e.g(bArr, iG, aVar);
                        i14 = aVar.f31268a;
                        eVarB = abstractC2894q.b(c2893p, s10, i14);
                    } else {
                        if (i15 == 12) {
                            break;
                            break;
                        }
                        iG = C2882e.l(i15, bArr, iG, i11, aVar);
                    }
                    th3 = th2;
                    i13 = 2;
                }
                if (obj != null) {
                    n0Var2.c((i14 << 3) | 2, obj);
                }
                th3 = th2;
                iL = iG;
                eVar = eVarB;
            }
        }
        if (iL != i11) {
            throw A.f();
        }
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final int i(AbstractC2878a abstractC2878a) {
        m0<?, ?> m0Var = this.f31257b;
        int i10 = m0Var.i(m0Var.g(abstractC2878a));
        if (this.f31258c) {
            i0 i0Var = this.f31259d.c(abstractC2878a).f31373a;
            if (i0Var.f31313a.size() > 0) {
                C2896t.c(i0Var.c(0));
                throw null;
            }
            Iterator<T> it = i0Var.d().iterator();
            if (it.hasNext()) {
                C2896t.c((Map.Entry) it.next());
                throw null;
            }
        }
        return i10;
    }

    @Override // androidx.glance.appwidget.protobuf.g0
    public final boolean j(AbstractC2900x abstractC2900x, AbstractC2900x abstractC2900x2) {
        m0<?, ?> m0Var = this.f31257b;
        if (!m0Var.g(abstractC2900x).equals(m0Var.g(abstractC2900x2))) {
            return false;
        }
        if (!this.f31258c) {
            return true;
        }
        AbstractC2894q<?> abstractC2894q = this.f31259d;
        return abstractC2894q.c(abstractC2900x).equals(abstractC2894q.c(abstractC2900x2));
    }

    public final boolean k(C2888k c2888k, C2893p c2893p, AbstractC2894q abstractC2894q, C2896t c2896t, m0 m0Var, Object obj) throws IOException {
        int i10 = c2888k.f31332b;
        S s10 = this.f31256a;
        if (i10 != 11) {
            if ((i10 & 7) != 2) {
                return c2888k.w();
            }
            AbstractC2900x.e eVarB = abstractC2894q.b(c2893p, s10, i10 >>> 3);
            if (eVarB == null) {
                return m0Var.l(0, c2888k, obj);
            }
            abstractC2894q.h(eVarB);
            throw null;
        }
        int iX = 0;
        AbstractC2900x.e eVarB2 = null;
        AbstractC2886i abstractC2886iE = null;
        while (c2888k.a() != Integer.MAX_VALUE) {
            int i11 = c2888k.f31332b;
            if (i11 == 16) {
                c2888k.v(0);
                iX = c2888k.f31331a.x();
                eVarB2 = abstractC2894q.b(c2893p, s10, iX);
            } else if (i11 == 26) {
                if (eVarB2 != null) {
                    abstractC2894q.h(eVarB2);
                    throw null;
                }
                abstractC2886iE = c2888k.e();
            } else if (!c2888k.w()) {
                break;
            }
        }
        if (c2888k.f31332b != 12) {
            throw new A("Protocol message end-group tag did not match expected tag.");
        }
        if (abstractC2886iE == null) {
            return true;
        }
        if (eVarB2 == null) {
            m0Var.d(obj, iX, abstractC2886iE);
            return true;
        }
        abstractC2894q.i(eVarB2);
        throw null;
    }
}
