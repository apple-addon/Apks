package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8911V<T> implements InterfaceC8927f0<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8907Q f31095a;

    /* JADX INFO: renamed from: b */
    public final AbstractC8939l0<?, ?> f31096b;

    /* JADX INFO: renamed from: c */
    public final boolean f31097c;

    /* JADX INFO: renamed from: d */
    public final AbstractC8946p<?> f31098d;

    public C8911V(AbstractC8939l0<?, ?> abstractC8939l0, AbstractC8946p<?> abstractC8946p, InterfaceC8907Q interfaceC8907Q) {
        this.f31096b = abstractC8939l0;
        this.f31097c = abstractC8946p.mo12042e(interfaceC8907Q);
        this.f31098d = abstractC8946p;
        this.f31095a = interfaceC8907Q;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8927f0
    /* JADX INFO: renamed from: a */
    public final void mo11777a(T t9, T t10) {
        Class<?> cls = C8929g0.f31119a;
        AbstractC8939l0<?, ?> abstractC8939l0 = this.f31096b;
        abstractC8939l0.mo11993o(t9, abstractC8939l0.mo11989k(abstractC8939l0.mo11985g(t9), abstractC8939l0.mo11985g(t10)));
        if (this.f31097c) {
            C8929g0.m11829k(this.f31098d, t9, t10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8927f0
    /* JADX INFO: renamed from: b */
    public final void mo11778b(T t9) {
        this.f31096b.mo11988j(t9);
        this.f31098d.mo12043f(t9);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8927f0
    /* JADX INFO: renamed from: c */
    public final boolean mo11779c(T t9) {
        this.f31098d.mo12040c(t9).m12060e();
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8927f0
    /* JADX INFO: renamed from: d */
    public final T mo11780d() {
        InterfaceC8907Q interfaceC8907Q = this.f31095a;
        return interfaceC8907Q instanceof AbstractC8957w ? (T) ((AbstractC8957w) interfaceC8907Q).m12075l() : (T) interfaceC8907Q.newBuilderForType().m12077e();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8927f0
    /* JADX INFO: renamed from: e */
    public final int mo11781e(AbstractC8916a abstractC8916a) {
        AbstractC8939l0<?, ?> abstractC8939l0 = this.f31096b;
        int iMo11987i = abstractC8939l0.mo11987i(abstractC8939l0.mo11985g(abstractC8916a));
        if (this.f31097c) {
            C8931h0 c8931h0 = this.f31098d.mo12040c(abstractC8916a).f31209a;
            if (c8931h0.f31148a.size() > 0) {
                C8952s.m12056d(c8931h0.m11902c(0));
                throw null;
            }
            Iterator<T> it = c8931h0.m11903d().iterator();
            if (it.hasNext()) {
                C8952s.m12056d((Map.Entry) it.next());
                throw null;
            }
        }
        return iMo11987i;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8927f0
    /* JADX INFO: renamed from: f */
    public final void mo11782f(Object obj, C8934j c8934j, C8944o c8944o) throws IOException {
        AbstractC8939l0<?, ?> abstractC8939l0 = this.f31096b;
        C8941m0 c8941m0Mo11984f = abstractC8939l0.mo11984f(obj);
        AbstractC8946p<?> abstractC8946p = this.f31098d;
        C8952s<T> c8952sMo12041d = abstractC8946p.mo12041d(obj);
        while (c8934j.m11911a() != Integer.MAX_VALUE) {
            try {
                C8911V<T> c8911v = this;
                C8934j c8934j2 = c8934j;
                C8944o c8944o2 = c8944o;
                if (!c8911v.m11800j(c8934j2, c8944o2, abstractC8946p, c8952sMo12041d, abstractC8939l0, c8941m0Mo11984f)) {
                    return;
                }
                this = c8911v;
                c8934j = c8934j2;
                c8944o = c8944o2;
            } finally {
                abstractC8939l0.mo11992n(obj, c8941m0Mo11984f);
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8927f0
    /* JADX INFO: renamed from: g */
    public final int mo11783g(AbstractC8957w abstractC8957w) {
        int iHashCode = this.f31096b.mo11985g(abstractC8957w).hashCode();
        if (!this.f31097c) {
            return iHashCode;
        }
        return this.f31098d.mo12040c(abstractC8957w).f31209a.hashCode() + (iHashCode * 53);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8927f0
    /* JADX INFO: renamed from: h */
    public final void mo11784h(T t9, InterfaceC8953s0 interfaceC8953s0) throws IOException {
        Iterator itM12061g = this.f31098d.mo12040c(t9).m12061g();
        if (itM12061g.hasNext()) {
            ((C8952s.b) ((Map.Entry) itM12061g.next()).getKey()).mo12065h();
            throw null;
        }
        AbstractC8939l0<?, ?> abstractC8939l0 = this.f31096b;
        abstractC8939l0.mo11995q(abstractC8939l0.mo11985g(t9), interfaceC8953s0);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8927f0
    /* JADX INFO: renamed from: i */
    public final boolean mo11785i(AbstractC8957w abstractC8957w, AbstractC8957w abstractC8957w2) {
        AbstractC8939l0<?, ?> abstractC8939l0 = this.f31096b;
        if (!abstractC8939l0.mo11985g(abstractC8957w).equals(abstractC8939l0.mo11985g(abstractC8957w2))) {
            return false;
        }
        if (!this.f31097c) {
            return true;
        }
        AbstractC8946p<?> abstractC8946p = this.f31098d;
        return abstractC8946p.mo12040c(abstractC8957w).equals(abstractC8946p.mo12040c(abstractC8957w2));
    }

    /* JADX INFO: renamed from: j */
    public final boolean m11800j(C8934j c8934j, C8944o c8944o, AbstractC8946p abstractC8946p, C8952s c8952s, AbstractC8939l0 abstractC8939l0, Object obj) throws IOException {
        int i10 = c8934j.f31167b;
        InterfaceC8907Q interfaceC8907Q = this.f31095a;
        if (i10 != 11) {
            if ((i10 & 7) != 2) {
                return c8934j.m11934x();
            }
            AbstractC8957w.e eVarMo12039b = abstractC8946p.mo12039b(c8944o, interfaceC8907Q, i10 >>> 3);
            if (eVarMo12039b == null) {
                return abstractC8939l0.m11990l(0, c8934j, obj);
            }
            abstractC8946p.mo12045h(eVarMo12039b);
            throw null;
        }
        int iMo11877v = 0;
        AbstractC8957w.e eVarMo12039b2 = null;
        AbstractC8930h abstractC8930hM11915e = null;
        while (c8934j.m11911a() != Integer.MAX_VALUE) {
            int i11 = c8934j.f31167b;
            if (i11 == 16) {
                c8934j.m11933w(0);
                iMo11877v = c8934j.f31166a.mo11877v();
                eVarMo12039b2 = abstractC8946p.mo12039b(c8944o, interfaceC8907Q, iMo11877v);
            } else if (i11 == 26) {
                if (eVarMo12039b2 != null) {
                    abstractC8946p.mo12045h(eVarMo12039b2);
                    throw null;
                }
                abstractC8930hM11915e = c8934j.m11915e();
            } else if (!c8934j.m11934x()) {
                break;
            }
        }
        if (c8934j.f31167b != 12) {
            throw new C8960z("Protocol message end-group tag did not match expected tag.");
        }
        if (abstractC8930hM11915e == null) {
            return true;
        }
        if (eVarMo12039b2 == null) {
            abstractC8939l0.mo11982d(obj, iMo11877v, abstractC8930hM11915e);
            return true;
        }
        abstractC8946p.mo12046i(eVarMo12039b2);
        throw null;
    }
}
