package com.google.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4901m0<T> implements A0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC4889g0 f55928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L0<?, ?> f55929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f55930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC4920y<?> f55931d;

    public C4901m0(L0<?, ?> l10, AbstractC4920y<?> abstractC4920y, InterfaceC4889g0 interfaceC4889g0) {
        this.f55929b = l10;
        this.f55930c = abstractC4920y.e(interfaceC4889g0);
        this.f55931d = abstractC4920y;
        this.f55928a = interfaceC4889g0;
    }

    @Override // com.google.protobuf.A0
    public final void a(T t9, T t10) {
        Class<?> cls = B0.f55615a;
        L0<?, ?> l10 = this.f55929b;
        l10.o(t9, l10.k(l10.g(t9), l10.g(t10)));
        if (this.f55930c) {
            B0.z(this.f55931d, t9, t10);
        }
    }

    @Override // com.google.protobuf.A0
    public final void b(T t9) {
        this.f55929b.j(t9);
        this.f55931d.f(t9);
    }

    @Override // com.google.protobuf.A0
    public final boolean c(T t9) {
        return this.f55931d.c(t9).m();
    }

    @Override // com.google.protobuf.A0
    public final T d() {
        InterfaceC4889g0 interfaceC4889g0 = this.f55928a;
        return interfaceC4889g0 instanceof H ? (T) ((H) ((H) interfaceC4889g0).a()) : (T) interfaceC4889g0.newBuilderForType().buildPartial();
    }

    @Override // com.google.protobuf.A0
    public final void e(T t9, U0 u9) throws IOException {
        Iterator itP = this.f55931d.c(t9).p();
        while (itP.hasNext()) {
            Map.Entry entry = (Map.Entry) itP.next();
            D.c cVar = (D.c) entry.getKey();
            if (cVar.h() != T0.c.MESSAGE || cVar.i() || cVar.k()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof N.a) {
                ((C4898l) u9).o(cVar.getNumber(), ((N.a) entry).f55789a.getValue().b());
            } else {
                ((C4898l) u9).o(cVar.getNumber(), entry.getValue());
            }
        }
        L0<?, ?> l10 = this.f55929b;
        l10.r(l10.g(t9), u9);
    }

    @Override // com.google.protobuf.A0
    public final int f(AbstractC4878b abstractC4878b) {
        L0<?, ?> l10 = this.f55929b;
        int i10 = l10.i(l10.g(abstractC4878b));
        return this.f55930c ? this.f55931d.c(abstractC4878b).i() + i10 : i10;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.protobuf.A0
    public final void g(T t9, y0 y0Var, C4919x c4919x) throws IOException {
        L0<?, ?> l10 = this.f55929b;
        Object objF = l10.f(t9);
        AbstractC4920y<?> abstractC4920y = this.f55931d;
        D d10 = abstractC4920y.d(t9);
        while (y0Var.A() != Integer.MAX_VALUE) {
            try {
                C4901m0<T> c4901m0 = this;
                y0 y0Var2 = y0Var;
                C4919x c4919x2 = c4919x;
                if (!c4901m0.j(y0Var2, c4919x2, abstractC4920y, d10, l10, objF)) {
                    return;
                }
                this = c4901m0;
                y0Var = y0Var2;
                c4919x = c4919x2;
            } finally {
                l10.n(t9, (Object) objF);
            }
        }
    }

    @Override // com.google.protobuf.A0
    public final int h(H h3) {
        int iHashCode = this.f55929b.g(h3).hashCode();
        if (!this.f55930c) {
            return iHashCode;
        }
        return this.f55931d.c(h3).f55637a.hashCode() + (iHashCode * 53);
    }

    @Override // com.google.protobuf.A0
    public final boolean i(H h3, H h10) {
        L0<?, ?> l10 = this.f55929b;
        if (!l10.g(h3).equals(l10.g(h10))) {
            return false;
        }
        if (!this.f55930c) {
            return true;
        }
        AbstractC4920y<?> abstractC4920y = this.f55931d;
        return abstractC4920y.c(h3).equals(abstractC4920y.c(h10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <UT, UB, ET extends D.c<ET>> boolean j(y0 y0Var, C4919x c4919x, AbstractC4920y<ET> abstractC4920y, D<ET> d10, L0<UT, UB> l10, UB ub2) throws IOException {
        int tag = y0Var.getTag();
        InterfaceC4889g0 interfaceC4889g0 = this.f55928a;
        if (tag != 11) {
            if ((tag & 7) != 2) {
                return y0Var.D();
            }
            Object objB = abstractC4920y.b(c4919x, interfaceC4889g0, tag >>> 3);
            if (objB == null) {
                return l10.l(ub2, y0Var);
            }
            abstractC4920y.h(y0Var, objB, c4919x, d10);
            throw null;
        }
        int iG = 0;
        Object objB2 = null;
        AbstractC4890h abstractC4890hO = null;
        while (y0Var.A() != Integer.MAX_VALUE) {
            int tag2 = y0Var.getTag();
            if (tag2 == 16) {
                iG = y0Var.g();
                objB2 = abstractC4920y.b(c4919x, interfaceC4889g0, iG);
            } else if (tag2 == 26) {
                if (objB2 != null) {
                    abstractC4920y.h(y0Var, objB2, c4919x, d10);
                    throw null;
                }
                abstractC4890hO = y0Var.o();
            } else if (!y0Var.D()) {
                break;
            }
        }
        if (y0Var.getTag() != 12) {
            throw L.a();
        }
        if (abstractC4890hO == null) {
            return true;
        }
        if (objB2 == null) {
            l10.d(ub2, iG, abstractC4890hO);
            return true;
        }
        abstractC4920y.i(objB2);
        throw null;
    }
}
