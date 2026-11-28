package hk;

import ai.C8537n;
import bi.C10083v;
import de.AbstractC18125f;
import dk.AbstractC18175c;
import dk.AbstractC18176d;
import dk.AbstractC18181i;
import dk.AbstractC18182j;
import dk.InterfaceC18177e;
import fk.AbstractC18539b;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0095a;
import p066D0.C0744n;
import p170I.AbstractC2074Q0;
import p295O1.C4303q;
import p569bk.InterfaceC10098j;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18814i;
import p660gk.C18818m;
import p660gk.C18819n;
import p660gk.C18828w;
import p660gk.C18830y;
import p660gk.EnumC18806a;
import p660gk.InterfaceC18821p;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: hk.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18999e extends AbstractC2074Q0 implements InterfaceC18821p {

    /* JADX INFO: renamed from: b */
    public final AbstractC18808c f60905b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21233l<AbstractC18817l, Unit> f60906c;

    /* JADX INFO: renamed from: d */
    public final C18814i f60907d;

    /* JADX INFO: renamed from: e */
    public String f60908e;

    /* JADX INFO: renamed from: f */
    public String f60909f;

    public AbstractC18999e(AbstractC18808c abstractC18808c, InterfaceC21233l interfaceC21233l) {
        super(3);
        this.f60905b = abstractC18808c;
        this.f60906c = interfaceC21233l;
        this.f60907d = abstractC18808c.f60460a;
    }

    /* JADX INFO: renamed from: C */
    public abstract AbstractC18817l mo25172C();

    @Override // p660gk.InterfaceC18821p
    /* JADX INFO: renamed from: E */
    public final void mo25075E(AbstractC18817l element) {
        C19981l.m26525g(element, "element");
        if (this.f60908e == null || (element instanceof C18830y)) {
            mo24454P(C18819n.f60492a, element);
        } else {
            C18985S.m25187d(element, this.f60909f);
            throw null;
        }
    }

    /* JADX INFO: renamed from: F */
    public abstract void mo25173F(AbstractC18817l abstractC18817l, String str);

    @Override // p170I.AbstractC2074Q0, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: H */
    public final InterfaceC18341d mo3428H(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        if (C10083v.m14457m0((ArrayList) this.f6733a) == null) {
            return new C18972E(this.f60905b, this.f60906c).mo3428H(descriptor);
        }
        if (this.f60908e != null) {
            this.f60909f = descriptor.mo24201h();
        }
        return super.mo3428H(descriptor);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: P */
    public final <T> void mo24454P(InterfaceC10098j<? super T> serializer, T t9) {
        String strM25186c;
        C19981l.m26525g(serializer, "serializer");
        Object objM14457m0 = C10083v.m14457m0((ArrayList) this.f6733a);
        AbstractC18808c abstractC18808c = this.f60905b;
        if (objM14457m0 == null) {
            InterfaceC18177e interfaceC18177eM25228a = C18996b0.m25228a(serializer.getDescriptor(), abstractC18808c.f60461b);
            if ((interfaceC18177eM25228a.getKind() instanceof AbstractC18176d) || interfaceC18177eM25228a.getKind() == AbstractC18181i.b.f58487a) {
                new C18972E(abstractC18808c, this.f60906c).mo24454P(serializer, t9);
                return;
            }
        }
        C18814i c18814i = abstractC18808c.f60460a;
        boolean z10 = serializer instanceof AbstractC18539b;
        if (!z10) {
            int i10 = C18985S.a.f60863a[c18814i.f60490j.ordinal()];
            if (i10 != 1 && i10 != 2) {
                if (i10 != 3) {
                    throw new C8537n();
                }
                AbstractC18181i kind = serializer.getDescriptor().getKind();
                strM25186c = (C19981l.m26521c(kind, AbstractC18182j.a.f58488a) || C19981l.m26521c(kind, AbstractC18182j.d.f58491a)) ? C18985S.m25186c(serializer.getDescriptor(), abstractC18808c) : null;
            }
        } else if (c18814i.f60490j != EnumC18806a.NONE) {
        }
        if (z10) {
            AbstractC18539b abstractC18539b = (AbstractC18539b) serializer;
            if (t9 == 0) {
                throw new IllegalArgumentException(("Value for serializer " + abstractC18539b.getDescriptor() + " should always be non-null. Please report issue to the kotlinx.serialization tracker.").toString());
            }
            InterfaceC10098j<? super T> interfaceC10098jM1354e = C0744n.m1354e(abstractC18539b, this, t9);
            if (strM25186c != null) {
                C18985S.m25184a(serializer, interfaceC10098jM1354e, strM25186c);
                C18985S.m25185b(interfaceC10098jM1354e.getDescriptor().getKind());
            }
            serializer = interfaceC10098jM1354e;
        }
        if (strM25186c != null) {
            String strMo24201h = serializer.getDescriptor().mo24201h();
            this.f60908e = strM25186c;
            this.f60909f = strMo24201h;
        }
        serializer.serialize(this, t9);
    }

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: a */
    public final AbstractC18125f mo24450a() {
        return this.f60905b.f60461b;
    }

    @Override // p170I.AbstractC2074Q0
    /* JADX INFO: renamed from: b */
    public String mo3435b(InterfaceC18177e descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        AbstractC18808c json = this.f60905b;
        C19981l.m26525g(json, "json");
        C18969B.m25168d(descriptor, json);
        return descriptor.mo24198e(i10);
    }

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: b0 */
    public final void mo24116b0() {
        String str = (String) C10083v.m14457m0((ArrayList) this.f6733a);
        if (str == null) {
            this.f60906c.invoke(C18828w.INSTANCE);
        } else {
            mo25173F(C18828w.INSTANCE, str);
        }
    }

    @Override // p170I.AbstractC2074Q0
    /* JADX INFO: renamed from: d */
    public final void mo3437d(Object obj, boolean z10) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        mo25173F(C18818m.m25059a(Boolean.valueOf(z10)), tag);
    }

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: e */
    public final InterfaceC18339b mo24118e(InterfaceC18177e descriptor) {
        AbstractC18999e c18979l;
        C19981l.m26525g(descriptor, "descriptor");
        InterfaceC21233l nodeConsumer = C10083v.m14457m0((ArrayList) this.f6733a) == null ? this.f60906c : new C0095a(this, 13);
        AbstractC18181i kind = descriptor.getKind();
        boolean zM26521c = C19981l.m26521c(kind, AbstractC18182j.b.f58489a);
        AbstractC18808c abstractC18808c = this.f60905b;
        if (zM26521c || (kind instanceof AbstractC18175c)) {
            c18979l = new C18979L(abstractC18808c, nodeConsumer);
        } else if (C19981l.m26521c(kind, AbstractC18182j.c.f58490a)) {
            InterfaceC18177e interfaceC18177eM25228a = C18996b0.m25228a(descriptor.mo24200g(0), abstractC18808c.f60461b);
            AbstractC18181i kind2 = interfaceC18177eM25228a.getKind();
            if (!(kind2 instanceof AbstractC18176d) && !C19981l.m26521c(kind2, AbstractC18181i.b.f58487a)) {
                throw C4303q.m6504c(interfaceC18177eM25228a);
            }
            C19981l.m26525g(nodeConsumer, "nodeConsumer");
            C18981N c18981n = new C18981N(abstractC18808c, nodeConsumer);
            c18981n.f60849j = true;
            c18979l = c18981n;
        } else {
            c18979l = new C18977J(abstractC18808c, nodeConsumer);
        }
        String str = this.f60908e;
        if (str != null) {
            if (c18979l instanceof C18981N) {
                C18981N c18981n2 = (C18981N) c18979l;
                c18981n2.mo25173F(C18818m.m25061c(str), "key");
                String strMo24201h = this.f60909f;
                if (strMo24201h == null) {
                    strMo24201h = descriptor.mo24201h();
                }
                c18981n2.mo25173F(C18818m.m25061c(strMo24201h), "value");
            } else {
                String strMo24201h2 = this.f60909f;
                if (strMo24201h2 == null) {
                    strMo24201h2 = descriptor.mo24201h();
                }
                c18979l.mo25173F(C18818m.m25061c(strMo24201h2), str);
            }
            this.f60908e = null;
            this.f60909f = null;
        }
        return c18979l;
    }

    @Override // p170I.AbstractC2074Q0
    /* JADX INFO: renamed from: f */
    public final void mo3438f(byte b10, Object obj) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        mo25173F(C18818m.m25060b(Byte.valueOf(b10)), tag);
    }

    @Override // p660gk.InterfaceC18821p
    /* JADX INFO: renamed from: g */
    public final AbstractC18808c mo25076g() {
        return this.f60905b;
    }

    @Override // p170I.AbstractC2074Q0
    /* JADX INFO: renamed from: h */
    public final void mo3440h(Object obj, char c10) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        mo25173F(C18818m.m25061c(String.valueOf(c10)), tag);
    }

    @Override // p170I.AbstractC2074Q0
    /* JADX INFO: renamed from: i */
    public final void mo3442i(Object obj, double d10) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        mo25173F(C18818m.m25060b(Double.valueOf(d10)), tag);
        this.f60907d.getClass();
        if (Double.isInfinite(d10) || Double.isNaN(d10)) {
            Double dValueOf = Double.valueOf(d10);
            String output = mo25172C().toString();
            C19981l.m26525g(output, "output");
            throw new C19017w(C4303q.m6522u(dValueOf, tag, output));
        }
    }

    @Override // p170I.AbstractC2074Q0
    /* JADX INFO: renamed from: j */
    public final void mo3443j(Object obj, InterfaceC18177e enumDescriptor, int i10) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        C19981l.m26525g(enumDescriptor, "enumDescriptor");
        mo25173F(C18818m.m25061c(enumDescriptor.mo24198e(i10)), tag);
    }

    @Override // p170I.AbstractC2074Q0
    /* JADX INFO: renamed from: k */
    public final void mo3445k(Object obj, float f10) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        mo25173F(C18818m.m25060b(Float.valueOf(f10)), tag);
        this.f60907d.getClass();
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            Float fValueOf = Float.valueOf(f10);
            String output = mo25172C().toString();
            C19981l.m26525g(output, "output");
            throw new C19017w(C4303q.m6522u(fValueOf, tag, output));
        }
    }

    @Override // p170I.AbstractC2074Q0
    /* JADX INFO: renamed from: l */
    public final InterfaceC18341d mo3447l(Object obj, InterfaceC18177e inlineDescriptor) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        C19981l.m26525g(inlineDescriptor, "inlineDescriptor");
        if (C18989W.m25201a(inlineDescriptor)) {
            return new C18998d(this, tag);
        }
        if (inlineDescriptor.isInline() && inlineDescriptor.equals(C18818m.f60491a)) {
            return new C18997c(this, tag, inlineDescriptor);
        }
        ((ArrayList) this.f6733a).add(tag);
        return this;
    }

    @Override // p170I.AbstractC2074Q0
    /* JADX INFO: renamed from: m */
    public final void mo3449m(int i10, Object obj) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        mo25173F(C18818m.m25060b(Integer.valueOf(i10)), tag);
    }

    @Override // p170I.AbstractC2074Q0
    /* JADX INFO: renamed from: n */
    public final void mo3450n(long j10, Object obj) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        mo25173F(C18818m.m25060b(Long.valueOf(j10)), tag);
    }

    @Override // p170I.AbstractC2074Q0
    /* JADX INFO: renamed from: o */
    public final void mo3451o(Object obj, short s10) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        mo25173F(C18818m.m25060b(Short.valueOf(s10)), tag);
    }

    @Override // p170I.AbstractC2074Q0
    /* JADX INFO: renamed from: p */
    public final void mo3453p(Object obj, String value) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        C19981l.m26525g(value, "value");
        mo25173F(C18818m.m25061c(value), tag);
    }

    @Override // p170I.AbstractC2074Q0
    /* JADX INFO: renamed from: q */
    public final void mo3454q(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        this.f60906c.invoke(mo25172C());
    }

    @Override // p627ek.InterfaceC18339b
    /* JADX INFO: renamed from: u0 */
    public final boolean mo24452u0(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        return this.f60907d.f60481a;
    }

    @Override // p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: m0 */
    public final void mo24455m0() {
    }
}
