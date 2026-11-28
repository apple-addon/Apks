package com.google.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18000m0<T> implements InterfaceC17930A0<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17988g0 f57409a;

    /* JADX INFO: renamed from: b */
    public final AbstractC17952L0<?, ?> f57410b;

    /* JADX INFO: renamed from: c */
    public final boolean f57411c;

    /* JADX INFO: renamed from: d */
    public final AbstractC18023y<?> f57412d;

    public C18000m0(AbstractC17952L0<?, ?> abstractC17952L0, AbstractC18023y<?> abstractC18023y, InterfaceC17988g0 interfaceC17988g0) {
        this.f57410b = abstractC17952L0;
        this.f57411c = abstractC18023y.mo23079e(interfaceC17988g0);
        this.f57412d = abstractC18023y;
        this.f57409a = interfaceC17988g0;
    }

    @Override // com.google.protobuf.InterfaceC17930A0
    /* JADX INFO: renamed from: a */
    public final void mo23085a(T t9, T t10) {
        Class<?> cls = C17932B0.f57091a;
        AbstractC17952L0<?, ?> abstractC17952L0 = this.f57410b;
        abstractC17952L0.mo23306o(t9, abstractC17952L0.mo23302k(abstractC17952L0.mo23298g(t9), abstractC17952L0.mo23298g(t10)));
        if (this.f57411c) {
            C17932B0.m23139z(this.f57412d, t9, t10);
        }
    }

    @Override // com.google.protobuf.InterfaceC17930A0
    /* JADX INFO: renamed from: b */
    public final void mo23086b(T t9) {
        this.f57410b.mo23301j(t9);
        this.f57412d.mo23080f(t9);
    }

    @Override // com.google.protobuf.InterfaceC17930A0
    /* JADX INFO: renamed from: c */
    public final boolean mo23087c(T t9) {
        return this.f57412d.mo23077c(t9).m23173m();
    }

    @Override // com.google.protobuf.InterfaceC17930A0
    /* JADX INFO: renamed from: d */
    public final T mo23088d() {
        InterfaceC17988g0 interfaceC17988g0 = this.f57409a;
        return interfaceC17988g0 instanceof AbstractC17943H ? (T) ((AbstractC17943H) ((AbstractC17943H) interfaceC17988g0).m23240a()) : (T) interfaceC17988g0.newBuilderForType().buildPartial();
    }

    @Override // com.google.protobuf.InterfaceC17930A0
    /* JADX INFO: renamed from: e */
    public final void mo23089e(T t9, InterfaceC17969U0 interfaceC17969U0) throws IOException {
        Iterator itM23174p = this.f57412d.mo23077c(t9).m23174p();
        while (itM23174p.hasNext()) {
            Map.Entry entry = (Map.Entry) itM23174p.next();
            C17935D.c cVar = (C17935D.c) entry.getKey();
            if (cVar.mo23195h() != C17967T0.c.MESSAGE || cVar.mo23196i() || cVar.mo23198k()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof C17955N.a) {
                ((C17997l) interfaceC17969U0).m23642o(cVar.getNumber(), ((C17955N.a) entry).f57267a.getValue().m23334b());
            } else {
                ((C17997l) interfaceC17969U0).m23642o(cVar.getNumber(), entry.getValue());
            }
        }
        AbstractC17952L0<?, ?> abstractC17952L0 = this.f57410b;
        abstractC17952L0.mo23309r(abstractC17952L0.mo23298g(t9), interfaceC17969U0);
    }

    @Override // com.google.protobuf.InterfaceC17930A0
    /* JADX INFO: renamed from: f */
    public final int mo23090f(AbstractC17977b abstractC17977b) {
        AbstractC17952L0<?, ?> abstractC17952L0 = this.f57410b;
        int iMo23300i = abstractC17952L0.mo23300i(abstractC17952L0.mo23298g(abstractC17977b));
        return this.f57411c ? this.f57412d.mo23077c(abstractC17977b).m23170i() + iMo23300i : iMo23300i;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.protobuf.InterfaceC17930A0
    /* JADX INFO: renamed from: g */
    public final void mo23091g(T t9, InterfaceC18024y0 interfaceC18024y0, C18021x c18021x) throws IOException {
        AbstractC17952L0<?, ?> abstractC17952L0 = this.f57410b;
        Object objMo23297f = abstractC17952L0.mo23297f(t9);
        AbstractC18023y<?> abstractC18023y = this.f57412d;
        C17935D c17935dMo23078d = abstractC18023y.mo23078d(t9);
        while (interfaceC18024y0.mo23514A() != Integer.MAX_VALUE) {
            try {
                C18000m0<T> c18000m0 = this;
                InterfaceC18024y0 interfaceC18024y1 = interfaceC18024y0;
                C18021x c18021x2 = c18021x;
                if (!c18000m0.m23685j(interfaceC18024y1, c18021x2, abstractC18023y, c17935dMo23078d, abstractC17952L0, objMo23297f)) {
                    return;
                }
                this = c18000m0;
                interfaceC18024y0 = interfaceC18024y1;
                c18021x = c18021x2;
            } finally {
                abstractC17952L0.mo23305n(t9, (Object) objMo23297f);
            }
        }
    }

    @Override // com.google.protobuf.InterfaceC17930A0
    /* JADX INFO: renamed from: h */
    public final int mo23092h(AbstractC17943H abstractC17943H) {
        int iHashCode = this.f57410b.mo23298g(abstractC17943H).hashCode();
        if (!this.f57411c) {
            return iHashCode;
        }
        return this.f57412d.mo23077c(abstractC17943H).f57114a.hashCode() + (iHashCode * 53);
    }

    @Override // com.google.protobuf.InterfaceC17930A0
    /* JADX INFO: renamed from: i */
    public final boolean mo23093i(AbstractC17943H abstractC17943H, AbstractC17943H abstractC17943H2) {
        AbstractC17952L0<?, ?> abstractC17952L0 = this.f57410b;
        if (!abstractC17952L0.mo23298g(abstractC17943H).equals(abstractC17952L0.mo23298g(abstractC17943H2))) {
            return false;
        }
        if (!this.f57411c) {
            return true;
        }
        AbstractC18023y<?> abstractC18023y = this.f57412d;
        return abstractC18023y.mo23077c(abstractC17943H).equals(abstractC18023y.mo23077c(abstractC17943H2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final <UT, UB, ET extends C17935D.c<ET>> boolean m23685j(InterfaceC18024y0 interfaceC18024y0, C18021x c18021x, AbstractC18023y<ET> abstractC18023y, C17935D<ET> c17935d, AbstractC17952L0<UT, UB> abstractC17952L0, UB ub2) throws IOException {
        int tag = interfaceC18024y0.getTag();
        InterfaceC17988g0 interfaceC17988g0 = this.f57409a;
        if (tag != 11) {
            if ((tag & 7) != 2) {
                return interfaceC18024y0.mo23517D();
            }
            Object objMo23076b = abstractC18023y.mo23076b(c18021x, interfaceC17988g0, tag >>> 3);
            if (objMo23076b == null) {
                return abstractC17952L0.m23303l(ub2, interfaceC18024y0);
            }
            abstractC18023y.mo23082h(interfaceC18024y0, objMo23076b, c18021x, c17935d);
            throw null;
        }
        int iMo23539g = 0;
        Object objMo23076b2 = null;
        AbstractC17989h abstractC17989hMo23547o = null;
        while (interfaceC18024y0.mo23514A() != Integer.MAX_VALUE) {
            int tag2 = interfaceC18024y0.getTag();
            if (tag2 == 16) {
                iMo23539g = interfaceC18024y0.mo23539g();
                objMo23076b2 = abstractC18023y.mo23076b(c18021x, interfaceC17988g0, iMo23539g);
            } else if (tag2 == 26) {
                if (objMo23076b2 != null) {
                    abstractC18023y.mo23082h(interfaceC18024y0, objMo23076b2, c18021x, c17935d);
                    throw null;
                }
                abstractC17989hMo23547o = interfaceC18024y0.mo23547o();
            } else if (!interfaceC18024y0.mo23517D()) {
                break;
            }
        }
        if (interfaceC18024y0.getTag() != 12) {
            throw C17951L.m23283a();
        }
        if (abstractC17989hMo23547o == null) {
            return true;
        }
        if (objMo23076b2 == null) {
            abstractC17952L0.mo23295d(ub2, iMo23539g, abstractC17989hMo23547o);
            return true;
        }
        abstractC18023y.mo23083i(objMo23076b2);
        throw null;
    }
}
