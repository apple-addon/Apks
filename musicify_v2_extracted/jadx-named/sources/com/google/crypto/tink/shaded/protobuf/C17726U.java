package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17726U<T> implements InterfaceC17743f0<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17722P f56884a;

    /* JADX INFO: renamed from: b */
    public final AbstractC17755l0<?, ?> f56885b;

    /* JADX INFO: renamed from: c */
    public final boolean f56886c;

    /* JADX INFO: renamed from: d */
    public final AbstractC17762p<?> f56887d;

    public C17726U(AbstractC17755l0<?, ?> abstractC17755l0, AbstractC17762p<?> abstractC17762p, InterfaceC17722P interfaceC17722P) {
        this.f56885b = abstractC17755l0;
        this.f56886c = abstractC17762p.mo22932e(interfaceC17722P);
        this.f56887d = abstractC17762p;
        this.f56884a = interfaceC17722P;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    /* JADX WARN: Code duplicated, block: B:40:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2 A[EDGE_INSN: B:58:0x00a2->B:42:0x00a2 BREAK  A[LOOP:1: B:22:0x005f->B:32:0x0081], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: a */
    public final void mo22659a(T t9, byte[] bArr, int i10, int i11, C17740e.a aVar) throws Throwable {
        Throwable th2;
        AbstractC17774w abstractC17774w = (AbstractC17774w) t9;
        C17757m0 c17757m0 = abstractC17774w.unknownFields;
        if (c17757m0 == C17757m0.f56967f) {
            c17757m0 = new C17757m0();
            abstractC17774w.unknownFields = c17757m0;
        }
        C17757m0 c17757m1 = c17757m0;
        AbstractC17774w.c cVar = (AbstractC17774w.c) t9;
        C17768s<AbstractC17774w.d> c17768s = cVar.extensions;
        if (c17768s.f56997b) {
            cVar.extensions = c17768s.clone();
        }
        Throwable th3 = null;
        int iM22706n = i10;
        AbstractC17774w.e eVar = null;
        while (iM22706n < i11) {
            AbstractC17774w.e eVarMo22929b = eVar;
            int iM22703k = C17740e.m22703k(bArr, iM22706n, aVar);
            int i12 = aVar.f56903a;
            InterfaceC17722P interfaceC17722P = this.f56884a;
            AbstractC17762p<?> abstractC17762p = this.f56887d;
            int i13 = 2;
            C17760o c17760o = aVar.f56906d;
            if (i12 != 11) {
                if ((i12 & 7) == 2) {
                    eVarMo22929b = abstractC17762p.mo22929b(c17760o, interfaceC17722P, i12 >>> 3);
                    if (eVarMo22929b != null) {
                        C17735b0 c17735b0 = C17735b0.f56890c;
                        throw th3;
                    }
                    iM22706n = C17740e.m22701i(i12, bArr, iM22703k, i11, c17757m1, aVar);
                } else {
                    iM22706n = C17740e.m22706n(i12, bArr, iM22703k, i11, aVar);
                }
                eVar = eVarMo22929b;
            } else {
                int i14 = 0;
                Object obj = th3;
                while (true) {
                    if (iM22703k >= i11) {
                        th2 = th3;
                        break;
                    }
                    iM22703k = C17740e.m22703k(bArr, iM22703k, aVar);
                    int i15 = aVar.f56903a;
                    th2 = th3;
                    int i16 = i15 >>> 3;
                    int i17 = i15 & 7;
                    if (i16 != i13) {
                        if (i16 == 3) {
                            if (eVarMo22929b != null) {
                                C17735b0 c17735b1 = C17735b0.f56890c;
                                throw th2;
                            }
                            if (i17 == 2) {
                                iM22703k = C17740e.m22693a(bArr, iM22703k, aVar);
                                obj = (AbstractC17746h) aVar.f56905c;
                            } else if (i15 == 12) {
                                break;
                            } else {
                                iM22703k = C17740e.m22706n(i15, bArr, iM22703k, i11, aVar);
                            }
                        } else {
                            if (i15 == 12) {
                                break;
                                break;
                            }
                            iM22703k = C17740e.m22706n(i15, bArr, iM22703k, i11, aVar);
                        }
                    } else if (i17 == 0) {
                        iM22703k = C17740e.m22703k(bArr, iM22703k, aVar);
                        i14 = aVar.f56903a;
                        eVarMo22929b = abstractC17762p.mo22929b(c17760o, interfaceC17722P, i14);
                    } else {
                        if (i15 == 12) {
                            break;
                            break;
                        }
                        iM22703k = C17740e.m22706n(i15, bArr, iM22703k, i11, aVar);
                    }
                    th3 = th2;
                    i13 = 2;
                }
                if (obj != null) {
                    c17757m1.m22925b((i14 << 3) | 2, obj);
                }
                th3 = th2;
                iM22706n = iM22703k;
                eVar = eVarMo22929b;
            }
        }
        if (iM22706n != i11) {
            throw C17777z.m23020e();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: b */
    public final void mo22660b(T t9) {
        this.f56885b.mo22913j(t9);
        this.f56887d.mo22933f(t9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: c */
    public final boolean mo22661c(T t9) {
        this.f56887d.mo22930c(t9).m22989d();
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: d */
    public final T mo22662d() {
        return (T) this.f56884a.mo22629e().m23007g();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: e */
    public final void mo22663e(T t9, InterfaceC17741e0 interfaceC17741e0, C17760o c17760o) throws IOException {
        AbstractC17755l0<?, ?> abstractC17755l0 = this.f56885b;
        C17757m0 c17757m0Mo22909f = abstractC17755l0.mo22909f(t9);
        AbstractC17762p<?> abstractC17762p = this.f56887d;
        C17768s c17768sMo22931d = abstractC17762p.mo22931d(t9);
        while (interfaceC17741e0.mo22707A() != Integer.MAX_VALUE) {
            try {
                C17726U<T> c17726u = this;
                InterfaceC17741e0 interfaceC17741e1 = interfaceC17741e0;
                C17760o c17760o2 = c17760o;
                if (!c17726u.m22682k(interfaceC17741e1, c17760o2, abstractC17762p, c17768sMo22931d, abstractC17755l0, c17757m0Mo22909f)) {
                    return;
                }
                this = c17726u;
                interfaceC17741e0 = interfaceC17741e1;
                c17760o = c17760o2;
            } finally {
                abstractC17755l0.mo22917n(t9, c17757m0Mo22909f);
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: f */
    public final boolean mo22664f(AbstractC17774w abstractC17774w, AbstractC17774w abstractC17774w2) {
        AbstractC17755l0<?, ?> abstractC17755l0 = this.f56885b;
        if (!abstractC17755l0.mo22910g(abstractC17774w).equals(abstractC17755l0.mo22910g(abstractC17774w2))) {
            return false;
        }
        if (!this.f56886c) {
            return true;
        }
        AbstractC17762p<?> abstractC17762p = this.f56887d;
        return abstractC17762p.mo22930c(abstractC17774w).equals(abstractC17762p.mo22930c(abstractC17774w2));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: g */
    public final int mo22665g(AbstractC17774w abstractC17774w) {
        int iHashCode = this.f56885b.mo22910g(abstractC17774w).hashCode();
        if (!this.f56886c) {
            return iHashCode;
        }
        return this.f56887d.mo22930c(abstractC17774w).f56996a.hashCode() + (iHashCode * 53);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: h */
    public final void mo22666h(T t9, InterfaceC17771t0 interfaceC17771t0) throws IOException {
        Iterator itM22990f = this.f56887d.mo22930c(t9).m22990f();
        if (itM22990f.hasNext()) {
            ((C17768s.b) ((Map.Entry) itM22990f.next()).getKey()).mo22993h();
            throw null;
        }
        AbstractC17755l0<?, ?> abstractC17755l0 = this.f56885b;
        abstractC17755l0.mo22920q(abstractC17755l0.mo22910g(t9), interfaceC17771t0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: i */
    public final int mo22667i(AbstractC17732a abstractC17732a) {
        AbstractC17755l0<?, ?> abstractC17755l0 = this.f56885b;
        int iMo22912i = abstractC17755l0.mo22912i(abstractC17755l0.mo22910g(abstractC17732a));
        if (this.f56886c) {
            C17747h0 c17747h0 = this.f56887d.mo22930c(abstractC17732a).f56996a;
            if (c17747h0.f56934b.size() > 0) {
                C17768s.m22986c(c17747h0.m22843c(0));
                throw null;
            }
            Iterator<Map.Entry<Object, Object>> it = c17747h0.m22844d().iterator();
            if (it.hasNext()) {
                C17768s.m22986c(it.next());
                throw null;
            }
        }
        return iMo22912i;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17743f0
    /* JADX INFO: renamed from: j */
    public final void mo22668j(AbstractC17774w abstractC17774w, AbstractC17774w abstractC17774w2) {
        Class<?> cls = C17745g0.f56912a;
        AbstractC17755l0<?, ?> abstractC17755l0 = this.f56885b;
        abstractC17755l0.mo22918o(abstractC17774w, abstractC17755l0.mo22914k(abstractC17755l0.mo22910g(abstractC17774w), abstractC17755l0.mo22910g(abstractC17774w2)));
        if (this.f56886c) {
            C17745g0.m22791y(this.f56887d, abstractC17774w, abstractC17774w2);
        }
    }

    /* JADX INFO: renamed from: k */
    public final <UT, UB, ET extends C17768s.b<ET>> boolean m22682k(InterfaceC17741e0 interfaceC17741e0, C17760o c17760o, AbstractC17762p<ET> abstractC17762p, C17768s<ET> c17768s, AbstractC17755l0<UT, UB> abstractC17755l0, UB ub2) throws IOException {
        int tag = interfaceC17741e0.getTag();
        InterfaceC17722P interfaceC17722P = this.f56884a;
        if (tag != 11) {
            if ((tag & 7) != 2) {
                return interfaceC17741e0.mo22710D();
            }
            AbstractC17774w.e eVarMo22929b = abstractC17762p.mo22929b(c17760o, interfaceC17722P, tag >>> 3);
            if (eVarMo22929b == null) {
                return abstractC17755l0.m22915l(ub2, interfaceC17741e0);
            }
            abstractC17762p.mo22935h(eVarMo22929b);
            throw null;
        }
        int iMo22726g = 0;
        AbstractC17774w.e eVarMo22929b2 = null;
        AbstractC17746h abstractC17746hMo22734o = null;
        while (interfaceC17741e0.mo22707A() != Integer.MAX_VALUE) {
            int tag2 = interfaceC17741e0.getTag();
            if (tag2 == 16) {
                iMo22726g = interfaceC17741e0.mo22726g();
                eVarMo22929b2 = abstractC17762p.mo22929b(c17760o, interfaceC17722P, iMo22726g);
            } else if (tag2 == 26) {
                if (eVarMo22929b2 != null) {
                    abstractC17762p.mo22935h(eVarMo22929b2);
                    throw null;
                }
                abstractC17746hMo22734o = interfaceC17741e0.mo22734o();
            } else if (!interfaceC17741e0.mo22710D()) {
                break;
            }
        }
        if (interfaceC17741e0.getTag() != 12) {
            throw new C17777z("Protocol message end-group tag did not match expected tag.");
        }
        if (abstractC17746hMo22734o == null) {
            return true;
        }
        if (eVarMo22929b2 == null) {
            abstractC17755l0.mo22907d(ub2, iMo22726g, abstractC17746hMo22734o);
            return true;
        }
        abstractC17762p.mo22936i(eVarMo22929b2);
        throw null;
    }
}
