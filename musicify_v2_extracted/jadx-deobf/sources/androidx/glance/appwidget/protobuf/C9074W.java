package androidx.glance.appwidget.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9074W<T> implements InterfaceC9091g0<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9070S f31720a;

    /* JADX INFO: renamed from: b */
    public final AbstractC9103m0<?, ?> f31721b;

    /* JADX INFO: renamed from: c */
    public final boolean f31722c;

    /* JADX INFO: renamed from: d */
    public final AbstractC9110q<?> f31723d;

    public C9074W(AbstractC9103m0<?, ?> abstractC9103m0, AbstractC9110q<?> abstractC9110q, InterfaceC9070S interfaceC9070S) {
        this.f31721b = abstractC9103m0;
        this.f31722c = abstractC9110q.mo12720e(interfaceC9070S);
        this.f31723d = abstractC9110q;
        this.f31720a = interfaceC9070S;
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: a */
    public final void mo12442a(T t9, T t10) {
        Class<?> cls = C9093h0.f31749a;
        AbstractC9103m0<?, ?> abstractC9103m0 = this.f31721b;
        abstractC9103m0.mo12669o(t9, abstractC9103m0.mo12665k(abstractC9103m0.mo12661g(t9), abstractC9103m0.mo12661g(t10)));
        if (this.f31722c) {
            C9093h0.m12508k(this.f31723d, t9, t10);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: b */
    public final void mo12443b(T t9) {
        this.f31721b.mo12664j(t9);
        this.f31723d.mo12721f(t9);
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: c */
    public final boolean mo12444c(T t9) {
        this.f31723d.mo12718c(t9).m12739d();
        return true;
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: d */
    public final T mo12445d() {
        InterfaceC9070S interfaceC9070S = this.f31720a;
        return interfaceC9070S instanceof AbstractC9121x ? (T) ((AbstractC9121x) interfaceC9070S).m12756o() : (T) interfaceC9070S.newBuilderForType().m12759e();
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: e */
    public final void mo12446e(Object obj, C9098k c9098k, C9108p c9108p) throws IOException {
        AbstractC9103m0<?, ?> abstractC9103m0 = this.f31721b;
        C9105n0 c9105n0Mo12660f = abstractC9103m0.mo12660f(obj);
        AbstractC9110q<?> abstractC9110q = this.f31723d;
        C9116t<T> c9116tMo12719d = abstractC9110q.mo12719d(obj);
        while (c9098k.m12592a() != Integer.MAX_VALUE) {
            try {
                C9074W<T> c9074w = this;
                C9098k c9098k2 = c9098k;
                C9108p c9108p2 = c9108p;
                if (!c9074w.m12465k(c9098k2, c9108p2, abstractC9110q, c9116tMo12719d, abstractC9103m0, c9105n0Mo12660f)) {
                    return;
                }
                this = c9074w;
                c9098k = c9098k2;
                c9108p = c9108p2;
            } finally {
                abstractC9103m0.mo12668n(obj, c9105n0Mo12660f);
            }
        }
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: f */
    public final void mo12447f(T t9, InterfaceC9117t0 interfaceC9117t0) throws IOException {
        Iterator itM12740f = this.f31723d.mo12718c(t9).m12740f();
        if (itM12740f.hasNext()) {
            ((C9116t.b) ((Map.Entry) itM12740f.next()).getKey()).mo12744h();
            throw null;
        }
        AbstractC9103m0<?, ?> abstractC9103m0 = this.f31721b;
        abstractC9103m0.mo12671q(abstractC9103m0.mo12661g(t9), interfaceC9117t0);
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: g */
    public final int mo12448g(AbstractC9121x abstractC9121x) {
        int iHashCode = this.f31721b.mo12661g(abstractC9121x).hashCode();
        if (!this.f31722c) {
            return iHashCode;
        }
        return this.f31723d.mo12718c(abstractC9121x).f31838a.hashCode() + (iHashCode * 53);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    /* JADX WARN: Code duplicated, block: B:40:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2 A[EDGE_INSN: B:58:0x00a2->B:42:0x00a2 BREAK  A[LOOP:1: B:22:0x005f->B:32:0x0081], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: h */
    public final void mo12449h(T t9, byte[] bArr, int i10, int i11, C9086e.a aVar) throws Throwable {
        Throwable th2;
        AbstractC9121x abstractC9121x = (AbstractC9121x) t9;
        C9105n0 c9105n0 = abstractC9121x.unknownFields;
        if (c9105n0 == C9105n0.f31813f) {
            c9105n0 = new C9105n0();
            abstractC9121x.unknownFields = c9105n0;
        }
        C9105n0 c9105n1 = c9105n0;
        AbstractC9121x.c cVar = (AbstractC9121x.c) t9;
        C9116t<AbstractC9121x.d> c9116t = cVar.extensions;
        if (c9116t.f31839b) {
            cVar.extensions = c9116t.clone();
        }
        Throwable th3 = null;
        int iM12488l = i10;
        AbstractC9121x.e eVar = null;
        while (iM12488l < i11) {
            AbstractC9121x.e eVarMo12717b = eVar;
            int iM12483g = C9086e.m12483g(bArr, iM12488l, aVar);
            int i12 = aVar.f31732a;
            InterfaceC9070S interfaceC9070S = this.f31720a;
            AbstractC9110q<?> abstractC9110q = this.f31723d;
            int i13 = 2;
            C9108p c9108p = aVar.f31735d;
            if (i12 != 11) {
                if ((i12 & 7) == 2) {
                    eVarMo12717b = abstractC9110q.mo12717b(c9108p, interfaceC9070S, i12 >>> 3);
                    if (eVarMo12717b != null) {
                        C9085d0 c9085d0 = C9085d0.f31729c;
                        throw th3;
                    }
                    iM12488l = C9086e.m12481e(i12, bArr, iM12483g, i11, c9105n1, aVar);
                } else {
                    iM12488l = C9086e.m12488l(i12, bArr, iM12483g, i11, aVar);
                }
                eVar = eVarMo12717b;
            } else {
                int i14 = 0;
                Object obj = th3;
                while (true) {
                    if (iM12483g >= i11) {
                        th2 = th3;
                        break;
                    }
                    iM12483g = C9086e.m12483g(bArr, iM12483g, aVar);
                    int i15 = aVar.f31732a;
                    th2 = th3;
                    int i16 = i15 >>> 3;
                    int i17 = i15 & 7;
                    if (i16 != i13) {
                        if (i16 == 3) {
                            if (eVarMo12717b != null) {
                                C9085d0 c9085d1 = C9085d0.f31729c;
                                throw th2;
                            }
                            if (i17 == 2) {
                                iM12483g = C9086e.m12477a(bArr, iM12483g, aVar);
                                obj = (AbstractC9094i) aVar.f31734c;
                            } else if (i15 == 12) {
                                break;
                            } else {
                                iM12483g = C9086e.m12488l(i15, bArr, iM12483g, i11, aVar);
                            }
                        } else {
                            if (i15 == 12) {
                                break;
                                break;
                            }
                            iM12483g = C9086e.m12488l(i15, bArr, iM12483g, i11, aVar);
                        }
                    } else if (i17 == 0) {
                        iM12483g = C9086e.m12483g(bArr, iM12483g, aVar);
                        i14 = aVar.f31732a;
                        eVarMo12717b = abstractC9110q.mo12717b(c9108p, interfaceC9070S, i14);
                    } else {
                        if (i15 == 12) {
                            break;
                            break;
                        }
                        iM12483g = C9086e.m12488l(i15, bArr, iM12483g, i11, aVar);
                    }
                    th3 = th2;
                    i13 = 2;
                }
                if (obj != null) {
                    c9105n1.m12677c((i14 << 3) | 2, obj);
                }
                th3 = th2;
                iM12488l = iM12483g;
                eVar = eVarMo12717b;
            }
        }
        if (iM12488l != i11) {
            throw C9053A.m12380f();
        }
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: i */
    public final int mo12450i(AbstractC9078a abstractC9078a) {
        AbstractC9103m0<?, ?> abstractC9103m0 = this.f31721b;
        int iMo12663i = abstractC9103m0.mo12663i(abstractC9103m0.mo12661g(abstractC9078a));
        if (this.f31722c) {
            C9095i0 c9095i0 = this.f31723d.mo12718c(abstractC9078a).f31838a;
            if (c9095i0.f31778a.size() > 0) {
                C9116t.m12736c(c9095i0.m12583c(0));
                throw null;
            }
            Iterator<T> it = c9095i0.m12584d().iterator();
            if (it.hasNext()) {
                C9116t.m12736c((Map.Entry) it.next());
                throw null;
            }
        }
        return iMo12663i;
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9091g0
    /* JADX INFO: renamed from: j */
    public final boolean mo12451j(AbstractC9121x abstractC9121x, AbstractC9121x abstractC9121x2) {
        AbstractC9103m0<?, ?> abstractC9103m0 = this.f31721b;
        if (!abstractC9103m0.mo12661g(abstractC9121x).equals(abstractC9103m0.mo12661g(abstractC9121x2))) {
            return false;
        }
        if (!this.f31722c) {
            return true;
        }
        AbstractC9110q<?> abstractC9110q = this.f31723d;
        return abstractC9110q.mo12718c(abstractC9121x).equals(abstractC9110q.mo12718c(abstractC9121x2));
    }

    /* JADX INFO: renamed from: k */
    public final boolean m12465k(C9098k c9098k, C9108p c9108p, AbstractC9110q abstractC9110q, C9116t c9116t, AbstractC9103m0 abstractC9103m0, Object obj) throws IOException {
        int i10 = c9098k.f31797b;
        InterfaceC9070S interfaceC9070S = this.f31720a;
        if (i10 != 11) {
            if ((i10 & 7) != 2) {
                return c9098k.m12614w();
            }
            AbstractC9121x.e eVarMo12717b = abstractC9110q.mo12717b(c9108p, interfaceC9070S, i10 >>> 3);
            if (eVarMo12717b == null) {
                return abstractC9103m0.m12666l(0, c9098k, obj);
            }
            abstractC9110q.mo12723h(eVarMo12717b);
            throw null;
        }
        int iMo12559x = 0;
        AbstractC9121x.e eVarMo12717b2 = null;
        AbstractC9094i abstractC9094iM12596e = null;
        while (c9098k.m12592a() != Integer.MAX_VALUE) {
            int i11 = c9098k.f31797b;
            if (i11 == 16) {
                c9098k.m12613v(0);
                iMo12559x = c9098k.f31796a.mo12559x();
                eVarMo12717b2 = abstractC9110q.mo12717b(c9108p, interfaceC9070S, iMo12559x);
            } else if (i11 == 26) {
                if (eVarMo12717b2 != null) {
                    abstractC9110q.mo12723h(eVarMo12717b2);
                    throw null;
                }
                abstractC9094iM12596e = c9098k.m12596e();
            } else if (!c9098k.m12614w()) {
                break;
            }
        }
        if (c9098k.f31797b != 12) {
            throw new C9053A("Protocol message end-group tag did not match expected tag.");
        }
        if (abstractC9094iM12596e == null) {
            return true;
        }
        if (eVarMo12717b2 == null) {
            abstractC9103m0.mo12658d(obj, iMo12559x, abstractC9094iM12596e);
            return true;
        }
        abstractC9110q.mo12724i(eVarMo12717b2);
        throw null;
    }
}
