package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U<T> implements f0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f55410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0<?, ?> f55411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f55412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC4865p<?> f55413d;

    public U(l0<?, ?> l0Var, AbstractC4865p<?> abstractC4865p, P p8) {
        this.f55411b = l0Var;
        this.f55412c = abstractC4865p.e(p8);
        this.f55413d = abstractC4865p;
        this.f55410a = p8;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    /* JADX WARN: Code duplicated, block: B:40:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2 A[EDGE_INSN: B:58:0x00a2->B:42:0x00a2 BREAK  A[LOOP:1: B:22:0x005f->B:32:0x0081], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void a(T t9, byte[] bArr, int i10, int i11, C4854e.a aVar) throws Throwable {
        Throwable th2;
        AbstractC4871w abstractC4871w = (AbstractC4871w) t9;
        m0 m0Var = abstractC4871w.unknownFields;
        if (m0Var == m0.f55493f) {
            m0Var = new m0();
            abstractC4871w.unknownFields = m0Var;
        }
        m0 m0Var2 = m0Var;
        AbstractC4871w.c cVar = (AbstractC4871w.c) t9;
        C4867s<AbstractC4871w.d> c4867s = cVar.extensions;
        if (c4867s.f55523b) {
            cVar.extensions = c4867s.clone();
        }
        Throwable th3 = null;
        int iN = i10;
        AbstractC4871w.e eVar = null;
        while (iN < i11) {
            AbstractC4871w.e eVarB = eVar;
            int iK = C4854e.k(bArr, iN, aVar);
            int i12 = aVar.f55429a;
            P p8 = this.f55410a;
            AbstractC4865p<?> abstractC4865p = this.f55413d;
            int i13 = 2;
            C4864o c4864o = aVar.f55432d;
            if (i12 != 11) {
                if ((i12 & 7) == 2) {
                    eVarB = abstractC4865p.b(c4864o, p8, i12 >>> 3);
                    if (eVarB != null) {
                        b0 b0Var = b0.f55416c;
                        throw th3;
                    }
                    iN = C4854e.i(i12, bArr, iK, i11, m0Var2, aVar);
                } else {
                    iN = C4854e.n(i12, bArr, iK, i11, aVar);
                }
                eVar = eVarB;
            } else {
                int i14 = 0;
                Object obj = th3;
                while (true) {
                    if (iK >= i11) {
                        th2 = th3;
                        break;
                    }
                    iK = C4854e.k(bArr, iK, aVar);
                    int i15 = aVar.f55429a;
                    th2 = th3;
                    int i16 = i15 >>> 3;
                    int i17 = i15 & 7;
                    if (i16 != i13) {
                        if (i16 == 3) {
                            if (eVarB != null) {
                                b0 b0Var2 = b0.f55416c;
                                throw th2;
                            }
                            if (i17 == 2) {
                                iK = C4854e.a(bArr, iK, aVar);
                                obj = (AbstractC4857h) aVar.f55431c;
                            } else if (i15 == 12) {
                                break;
                            } else {
                                iK = C4854e.n(i15, bArr, iK, i11, aVar);
                            }
                        } else {
                            if (i15 == 12) {
                                break;
                                break;
                            }
                            iK = C4854e.n(i15, bArr, iK, i11, aVar);
                        }
                    } else if (i17 == 0) {
                        iK = C4854e.k(bArr, iK, aVar);
                        i14 = aVar.f55429a;
                        eVarB = abstractC4865p.b(c4864o, p8, i14);
                    } else {
                        if (i15 == 12) {
                            break;
                            break;
                        }
                        iK = C4854e.n(i15, bArr, iK, i11, aVar);
                    }
                    th3 = th2;
                    i13 = 2;
                }
                if (obj != null) {
                    m0Var2.b((i14 << 3) | 2, obj);
                }
                th3 = th2;
                iN = iK;
                eVar = eVarB;
            }
        }
        if (iN != i11) {
            throw C4874z.e();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void b(T t9) {
        this.f55411b.j(t9);
        this.f55413d.f(t9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final boolean c(T t9) {
        this.f55413d.c(t9).d();
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final T d() {
        return (T) this.f55410a.e().g();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void e(T t9, e0 e0Var, C4864o c4864o) throws IOException {
        l0<?, ?> l0Var = this.f55411b;
        m0 m0VarF = l0Var.f(t9);
        AbstractC4865p<?> abstractC4865p = this.f55413d;
        C4867s c4867sD = abstractC4865p.d(t9);
        while (e0Var.A() != Integer.MAX_VALUE) {
            try {
                U<T> u9 = this;
                e0 e0Var2 = e0Var;
                C4864o c4864o2 = c4864o;
                if (!u9.k(e0Var2, c4864o2, abstractC4865p, c4867sD, l0Var, m0VarF)) {
                    return;
                }
                this = u9;
                e0Var = e0Var2;
                c4864o = c4864o2;
            } finally {
                l0Var.n(t9, m0VarF);
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final boolean f(AbstractC4871w abstractC4871w, AbstractC4871w abstractC4871w2) {
        l0<?, ?> l0Var = this.f55411b;
        if (!l0Var.g(abstractC4871w).equals(l0Var.g(abstractC4871w2))) {
            return false;
        }
        if (!this.f55412c) {
            return true;
        }
        AbstractC4865p<?> abstractC4865p = this.f55413d;
        return abstractC4865p.c(abstractC4871w).equals(abstractC4865p.c(abstractC4871w2));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final int g(AbstractC4871w abstractC4871w) {
        int iHashCode = this.f55411b.g(abstractC4871w).hashCode();
        if (!this.f55412c) {
            return iHashCode;
        }
        return this.f55413d.c(abstractC4871w).f55522a.hashCode() + (iHashCode * 53);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void h(T t9, t0 t0Var) throws IOException {
        Iterator itF = this.f55413d.c(t9).f();
        if (itF.hasNext()) {
            ((C4867s.b) ((Map.Entry) itF.next()).getKey()).h();
            throw null;
        }
        l0<?, ?> l0Var = this.f55411b;
        l0Var.q(l0Var.g(t9), t0Var);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final int i(AbstractC4850a abstractC4850a) {
        l0<?, ?> l0Var = this.f55411b;
        int i10 = l0Var.i(l0Var.g(abstractC4850a));
        if (this.f55412c) {
            h0 h0Var = this.f55413d.c(abstractC4850a).f55522a;
            if (h0Var.f55460b.size() > 0) {
                C4867s.c(h0Var.c(0));
                throw null;
            }
            Iterator<Map.Entry<Object, Object>> it = h0Var.d().iterator();
            if (it.hasNext()) {
                C4867s.c(it.next());
                throw null;
            }
        }
        return i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public final void j(AbstractC4871w abstractC4871w, AbstractC4871w abstractC4871w2) {
        Class<?> cls = g0.f55438a;
        l0<?, ?> l0Var = this.f55411b;
        l0Var.o(abstractC4871w, l0Var.k(l0Var.g(abstractC4871w), l0Var.g(abstractC4871w2)));
        if (this.f55412c) {
            g0.y(this.f55413d, abstractC4871w, abstractC4871w2);
        }
    }

    public final <UT, UB, ET extends C4867s.b<ET>> boolean k(e0 e0Var, C4864o c4864o, AbstractC4865p<ET> abstractC4865p, C4867s<ET> c4867s, l0<UT, UB> l0Var, UB ub2) throws IOException {
        int tag = e0Var.getTag();
        P p8 = this.f55410a;
        if (tag != 11) {
            if ((tag & 7) != 2) {
                return e0Var.D();
            }
            AbstractC4871w.e eVarB = abstractC4865p.b(c4864o, p8, tag >>> 3);
            if (eVarB == null) {
                return l0Var.l(ub2, e0Var);
            }
            abstractC4865p.h(eVarB);
            throw null;
        }
        int iG = 0;
        AbstractC4871w.e eVarB2 = null;
        AbstractC4857h abstractC4857hO = null;
        while (e0Var.A() != Integer.MAX_VALUE) {
            int tag2 = e0Var.getTag();
            if (tag2 == 16) {
                iG = e0Var.g();
                eVarB2 = abstractC4865p.b(c4864o, p8, iG);
            } else if (tag2 == 26) {
                if (eVarB2 != null) {
                    abstractC4865p.h(eVarB2);
                    throw null;
                }
                abstractC4857hO = e0Var.o();
            } else if (!e0Var.D()) {
                break;
            }
        }
        if (e0Var.getTag() != 12) {
            throw new C4874z("Protocol message end-group tag did not match expected tag.");
        }
        if (abstractC4857hO == null) {
            return true;
        }
        if (eVarB2 == null) {
            l0Var.d(ub2, iG, abstractC4857hO);
            return true;
        }
        abstractC4865p.i(eVarB2);
        throw null;
    }
}
