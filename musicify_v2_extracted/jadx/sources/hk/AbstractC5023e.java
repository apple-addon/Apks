package hk;

import I.Q0;
import fk.AbstractC4957b;
import gk.AbstractC5005c;
import gk.EnumC5003a;
import java.util.ArrayList;
import kotlin.Unit;
import p082de.AbstractC4927f;

/* JADX INFO: renamed from: hk.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5023e extends Q0 implements gk.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC5005c f59343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.l<gk.l, Unit> f59344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final gk.i f59345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f59346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f59347f;

    public AbstractC5023e(AbstractC5005c abstractC5005c, p308oi.l lVar) {
        super(3);
        this.f59343b = abstractC5005c;
        this.f59344c = lVar;
        this.f59345d = abstractC5005c.f58900a;
    }

    public abstract gk.l C();

    @Override // gk.p
    public final void E(gk.l element) {
        kotlin.jvm.internal.l.g(element, "element");
        if (this.f59346e == null || (element instanceof gk.y)) {
            P(gk.n.f58932a, element);
        } else {
            S.d(element, this.f59347f);
            throw null;
        }
    }

    public abstract void F(gk.l lVar, String str);

    @Override // I.Q0, ek.d
    public final ek.d H(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        if (p042bi.v.m0((ArrayList) this.f6668a) == null) {
            return new E(this.f59343b, this.f59344c).H(descriptor);
        }
        if (this.f59346e != null) {
            this.f59347f = descriptor.h();
        }
        return super.H(descriptor);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // ek.d
    public final <T> void P(p044bk.j<? super T> serializer, T t9) {
        String strC;
        kotlin.jvm.internal.l.g(serializer, "serializer");
        Object objM0 = p042bi.v.m0((ArrayList) this.f6668a);
        AbstractC5005c abstractC5005c = this.f59343b;
        if (objM0 == null) {
            p088dk.e eVarA = b0.a(serializer.getDescriptor(), abstractC5005c.f58901b);
            if ((eVarA.getKind() instanceof p088dk.d) || eVarA.getKind() == dk.i.b.f56975a) {
                new E(abstractC5005c, this.f59344c).P(serializer, t9);
                return;
            }
        }
        gk.i iVar = abstractC5005c.f58900a;
        boolean z10 = serializer instanceof AbstractC4957b;
        if (!z10) {
            int i10 = S.a.f59301a[iVar.f58930j.ordinal()];
            if (i10 != 1 && i10 != 2) {
                if (i10 != 3) {
                    throw new p020ai.n();
                }
                p088dk.i kind = serializer.getDescriptor().getKind();
                strC = (kotlin.jvm.internal.l.c(kind, dk.j.a.f56976a) || kotlin.jvm.internal.l.c(kind, dk.j.d.f56979a)) ? S.c(serializer.getDescriptor(), abstractC5005c) : null;
            }
        } else if (iVar.f58930j != EnumC5003a.NONE) {
        }
        if (z10) {
            AbstractC4957b abstractC4957b = (AbstractC4957b) serializer;
            if (t9 == 0) {
                throw new IllegalArgumentException(("Value for serializer " + abstractC4957b.getDescriptor() + " should always be non-null. Please report issue to the kotlinx.serialization tracker.").toString());
            }
            p044bk.j<? super T> jVarE = D0.n.e(abstractC4957b, this, t9);
            if (strC != null) {
                S.a(serializer, jVarE, strC);
                S.b(jVarE.getDescriptor().getKind());
            }
            serializer = jVarE;
        }
        if (strC != null) {
            String strH = serializer.getDescriptor().h();
            this.f59346e = strC;
            this.f59347f = strH;
        }
        serializer.serialize(this, t9);
    }

    @Override // ek.d
    public final AbstractC4927f a() {
        return this.f59343b.f58901b;
    }

    @Override // I.Q0
    public String b(p088dk.e descriptor, int i10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        AbstractC5005c json = this.f59343b;
        kotlin.jvm.internal.l.g(json, "json");
        B.d(descriptor, json);
        return descriptor.e(i10);
    }

    @Override // ek.d
    public final void b0() {
        String str = (String) p042bi.v.m0((ArrayList) this.f6668a);
        if (str == null) {
            this.f59344c.invoke(gk.w.INSTANCE);
        } else {
            F(gk.w.INSTANCE, str);
        }
    }

    @Override // I.Q0
    public final void d(Object obj, boolean z10) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        F(gk.m.a(Boolean.valueOf(z10)), tag);
    }

    @Override // ek.d
    /* JADX INFO: renamed from: e */
    public final ek.b mo562e(p088dk.e descriptor) {
        AbstractC5023e l;
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        p308oi.l nodeConsumer = p042bi.v.m0((ArrayList) this.f6668a) == null ? this.f59344c : new Aa.a(this, 13);
        p088dk.i kind = descriptor.getKind();
        boolean zC = kotlin.jvm.internal.l.c(kind, dk.j.b.f56977a);
        AbstractC5005c abstractC5005c = this.f59343b;
        if (zC || (kind instanceof p088dk.c)) {
            l = new L(abstractC5005c, nodeConsumer);
        } else if (kotlin.jvm.internal.l.c(kind, dk.j.c.f56978a)) {
            p088dk.e eVarA = b0.a(descriptor.g(0), abstractC5005c.f58901b);
            p088dk.i kind2 = eVarA.getKind();
            if (!(kind2 instanceof p088dk.d) && !kotlin.jvm.internal.l.c(kind2, dk.i.b.f56975a)) {
                throw O1.q.c(eVarA);
            }
            kotlin.jvm.internal.l.g(nodeConsumer, "nodeConsumer");
            N n10 = new N(abstractC5005c, nodeConsumer);
            n10.f59287j = true;
            l = n10;
        } else {
            l = new J(abstractC5005c, nodeConsumer);
        }
        String str = this.f59346e;
        if (str != null) {
            if (l instanceof N) {
                N n11 = (N) l;
                n11.F(gk.m.c(str), "key");
                String strH = this.f59347f;
                if (strH == null) {
                    strH = descriptor.h();
                }
                n11.F(gk.m.c(strH), "value");
            } else {
                String strH2 = this.f59347f;
                if (strH2 == null) {
                    strH2 = descriptor.h();
                }
                l.F(gk.m.c(strH2), str);
            }
            this.f59346e = null;
            this.f59347f = null;
        }
        return l;
    }

    @Override // I.Q0
    public final void f(byte b10, Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        F(gk.m.b(Byte.valueOf(b10)), tag);
    }

    @Override // gk.p
    public final AbstractC5005c g() {
        return this.f59343b;
    }

    @Override // I.Q0
    public final void h(Object obj, char c10) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        F(gk.m.c(String.valueOf(c10)), tag);
    }

    @Override // I.Q0
    public final void i(Object obj, double d10) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        F(gk.m.b(Double.valueOf(d10)), tag);
        this.f59345d.getClass();
        if (Double.isInfinite(d10) || Double.isNaN(d10)) {
            Double dValueOf = Double.valueOf(d10);
            String output = C().toString();
            kotlin.jvm.internal.l.g(output, "output");
            throw new C5040w(O1.q.u(dValueOf, tag, output));
        }
    }

    @Override // I.Q0
    public final void j(Object obj, p088dk.e enumDescriptor, int i10) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        kotlin.jvm.internal.l.g(enumDescriptor, "enumDescriptor");
        F(gk.m.c(enumDescriptor.e(i10)), tag);
    }

    @Override // I.Q0
    public final void k(Object obj, float f10) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        F(gk.m.b(Float.valueOf(f10)), tag);
        this.f59345d.getClass();
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            Float fValueOf = Float.valueOf(f10);
            String output = C().toString();
            kotlin.jvm.internal.l.g(output, "output");
            throw new C5040w(O1.q.u(fValueOf, tag, output));
        }
    }

    @Override // I.Q0
    public final ek.d l(Object obj, p088dk.e inlineDescriptor) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        kotlin.jvm.internal.l.g(inlineDescriptor, "inlineDescriptor");
        if (W.a(inlineDescriptor)) {
            return new C5022d(this, tag);
        }
        if (inlineDescriptor.isInline() && inlineDescriptor.equals(gk.m.f58931a)) {
            return new C5021c(this, tag, inlineDescriptor);
        }
        ((ArrayList) this.f6668a).add(tag);
        return this;
    }

    @Override // I.Q0
    public final void m(int i10, Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        F(gk.m.b(Integer.valueOf(i10)), tag);
    }

    @Override // I.Q0
    public final void n(long j10, Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        F(gk.m.b(Long.valueOf(j10)), tag);
    }

    @Override // I.Q0
    public final void o(Object obj, short s10) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        F(gk.m.b(Short.valueOf(s10)), tag);
    }

    @Override // I.Q0
    public final void p(Object obj, String value) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        kotlin.jvm.internal.l.g(value, "value");
        F(gk.m.c(value), tag);
    }

    @Override // I.Q0
    public final void q(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        this.f59344c.invoke(C());
    }

    @Override // ek.b
    public final boolean u0(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return this.f59345d.f58921a;
    }

    @Override // ek.d
    public final void m0() {
    }
}
