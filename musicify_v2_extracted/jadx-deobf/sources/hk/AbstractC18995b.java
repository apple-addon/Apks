package hk;

import bi.C10083v;
import de.AbstractC18125f;
import dk.AbstractC18175c;
import dk.AbstractC18176d;
import dk.AbstractC18181i;
import dk.AbstractC18182j;
import dk.InterfaceC18177e;
import fk.AbstractC18539b;
import fk.C18517F;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p066D0.C0744n;
import p106Ei.AbstractC1163q0;
import p111F2.C1236a;
import p149Gj.C1732w;
import p150H.C1787a;
import p295O1.C4303q;
import p399T1.C6263a;
import p569bk.C10097i;
import p569bk.InterfaceC10090b;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18340c;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18809d;
import p660gk.C18814i;
import p660gk.C18818m;
import p660gk.C18825t;
import p660gk.C18828w;
import p660gk.C18830y;
import p660gk.InterfaceC18816k;

/* JADX INFO: renamed from: hk.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18995b extends AbstractC1163q0 implements InterfaceC18816k {

    /* JADX INFO: renamed from: d */
    public final AbstractC18808c f60896d;

    /* JADX INFO: renamed from: e */
    public final String f60897e;

    /* JADX INFO: renamed from: f */
    public final C18814i f60898f;

    public AbstractC18995b(AbstractC18808c abstractC18808c, AbstractC18817l abstractC18817l, String str) {
        this.f60896d = abstractC18808c;
        this.f60897e = str;
        this.f60898f = abstractC18808c.f60460a;
    }

    @Override // p660gk.InterfaceC18816k
    /* JADX INFO: renamed from: A */
    public final AbstractC18817l mo25057A() {
        return m25227y();
    }

    /* JADX INFO: renamed from: D */
    public final String m25225D(String currentTag) {
        C19981l.m26525g(currentTag, "currentTag");
        return m1962w() + '.' + currentTag;
    }

    /* JADX INFO: renamed from: E */
    public final void m25226E(AbstractC18803B abstractC18803B, String str, String str2) {
        throw C4303q.m6506e("Failed to parse literal '" + abstractC18803B + "' as " + (C1732w.m2973E(str, "i", false) ? "an " : "a ").concat(str) + " value at element: " + m25225D(str2), m25227y().toString(), -1);
    }

    @Override // p627ek.InterfaceC18340c, p627ek.InterfaceC18338a, p627ek.InterfaceC18341d
    /* JADX INFO: renamed from: a */
    public final AbstractC18125f mo24450a() {
        return this.f60896d.f60461b;
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: a0 */
    public final <T> T mo24453a0(InterfaceC10090b<? extends T> deserializer) {
        C19981l.m26525g(deserializer, "deserializer");
        if (!(deserializer instanceof AbstractC18539b)) {
            return deserializer.deserialize(this);
        }
        AbstractC18808c abstractC18808c = this.f60896d;
        C18814i c18814i = abstractC18808c.f60460a;
        AbstractC18539b abstractC18539b = (AbstractC18539b) deserializer;
        String strM25186c = C18985S.m25186c(abstractC18539b.getDescriptor(), abstractC18808c);
        AbstractC18817l abstractC18817lM25227y = m25227y();
        String strMo24201h = abstractC18539b.getDescriptor().mo24201h();
        if (!(abstractC18817lM25227y instanceof C18830y)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            C19966H c19966h = C19965G.f64588a;
            sb2.append(c19966h.mo26494b(C18830y.class).mo26515i());
            sb2.append(", but had ");
            sb2.append(c19966h.mo26494b(abstractC18817lM25227y.getClass()).mo26515i());
            sb2.append(" as the serialized body of ");
            sb2.append(strMo24201h);
            sb2.append(" at element: ");
            sb2.append(m1962w());
            throw C4303q.m6506e(sb2.toString(), abstractC18817lM25227y.toString(), -1);
        }
        C18830y c18830y = (C18830y) abstractC18817lM25227y;
        AbstractC18817l abstractC18817l = (AbstractC18817l) c18830y.get(strM25186c);
        String strMo25048d = null;
        if (abstractC18817l != null) {
            AbstractC18803B abstractC18803BM25070l = C18818m.m25070l(abstractC18817l);
            if (!(abstractC18803BM25070l instanceof C18828w)) {
                strMo25048d = abstractC18803BM25070l.mo25048d();
            }
        }
        try {
            return (T) C1236a.m2161m(abstractC18808c, strM25186c, c18830y, C0744n.m1353d((AbstractC18539b) deserializer, this, strMo25048d));
        } catch (C10097i e10) {
            String message = e10.getMessage();
            C19981l.m26522d(message);
            throw C4303q.m6506e(message, c18830y.toString(), -1);
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo3436c(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
    }

    @Override // p106Ei.AbstractC1163q0
    /* JADX INFO: renamed from: d */
    public final boolean mo1939d(Object obj) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        AbstractC18817l abstractC18817lMo25170x = mo25170x(tag);
        if (abstractC18817lMo25170x instanceof AbstractC18803B) {
            AbstractC18803B abstractC18803B = (AbstractC18803B) abstractC18817lMo25170x;
            try {
                Boolean boolM25064f = C18818m.m25064f(abstractC18803B);
                if (boolM25064f != null) {
                    return boolM25064f.booleanValue();
                }
                m25226E(abstractC18803B, "boolean", tag);
                throw null;
            } catch (IllegalArgumentException unused) {
                m25226E(abstractC18803B, "boolean", tag);
                throw null;
            }
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        C19966H c19966h = C19965G.f64588a;
        sb2.append(c19966h.mo26494b(AbstractC18803B.class).mo26515i());
        sb2.append(", but had ");
        sb2.append(c19966h.mo26494b(abstractC18817lMo25170x.getClass()).mo26515i());
        sb2.append(" as the serialized body of boolean at element: ");
        sb2.append(m25225D(tag));
        throw C4303q.m6506e(sb2.toString(), abstractC18817lMo25170x.toString(), -1);
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: e */
    public InterfaceC18338a mo24117e(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        AbstractC18817l abstractC18817lM25227y = m25227y();
        AbstractC18181i kind = descriptor.getKind();
        boolean zM26521c = C19981l.m26521c(kind, AbstractC18182j.b.f58489a);
        AbstractC18808c abstractC18808c = this.f60896d;
        if (zM26521c || (kind instanceof AbstractC18175c)) {
            String strMo24201h = descriptor.mo24201h();
            if (abstractC18817lM25227y instanceof C18809d) {
                return new C18978K(abstractC18808c, (C18809d) abstractC18817lM25227y);
            }
            StringBuilder sb2 = new StringBuilder("Expected ");
            C19966H c19966h = C19965G.f64588a;
            sb2.append(c19966h.mo26494b(C18809d.class).mo26515i());
            sb2.append(", but had ");
            sb2.append(c19966h.mo26494b(abstractC18817lM25227y.getClass()).mo26515i());
            sb2.append(" as the serialized body of ");
            sb2.append(strMo24201h);
            sb2.append(" at element: ");
            sb2.append(m1962w());
            throw C4303q.m6506e(sb2.toString(), abstractC18817lM25227y.toString(), -1);
        }
        if (!C19981l.m26521c(kind, AbstractC18182j.c.f58490a)) {
            String strMo24201h2 = descriptor.mo24201h();
            if (abstractC18817lM25227y instanceof C18830y) {
                return new C18976I(abstractC18808c, (C18830y) abstractC18817lM25227y, this.f60897e, 8);
            }
            StringBuilder sb3 = new StringBuilder("Expected ");
            C19966H c19966h2 = C19965G.f64588a;
            sb3.append(c19966h2.mo26494b(C18830y.class).mo26515i());
            sb3.append(", but had ");
            sb3.append(c19966h2.mo26494b(abstractC18817lM25227y.getClass()).mo26515i());
            sb3.append(" as the serialized body of ");
            sb3.append(strMo24201h2);
            sb3.append(" at element: ");
            sb3.append(m1962w());
            throw C4303q.m6506e(sb3.toString(), abstractC18817lM25227y.toString(), -1);
        }
        InterfaceC18177e interfaceC18177eM25228a = C18996b0.m25228a(descriptor.mo24200g(0), abstractC18808c.f60461b);
        AbstractC18181i kind2 = interfaceC18177eM25228a.getKind();
        if (!(kind2 instanceof AbstractC18176d) && !C19981l.m26521c(kind2, AbstractC18181i.b.f58487a)) {
            throw C4303q.m6504c(interfaceC18177eM25228a);
        }
        String strMo24201h3 = descriptor.mo24201h();
        if (abstractC18817lM25227y instanceof C18830y) {
            return new C18980M(abstractC18808c, (C18830y) abstractC18817lM25227y);
        }
        StringBuilder sb4 = new StringBuilder("Expected ");
        C19966H c19966h3 = C19965G.f64588a;
        sb4.append(c19966h3.mo26494b(C18830y.class).mo26515i());
        sb4.append(", but had ");
        sb4.append(c19966h3.mo26494b(abstractC18817lM25227y.getClass()).mo26515i());
        sb4.append(" as the serialized body of ");
        sb4.append(strMo24201h3);
        sb4.append(" at element: ");
        sb4.append(m1962w());
        throw C4303q.m6506e(sb4.toString(), abstractC18817lM25227y.toString(), -1);
    }

    @Override // p106Ei.AbstractC1163q0
    /* JADX INFO: renamed from: f */
    public final byte mo1942f(Object obj) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        AbstractC18817l abstractC18817lMo25170x = mo25170x(tag);
        if (!(abstractC18817lMo25170x instanceof AbstractC18803B)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            C19966H c19966h = C19965G.f64588a;
            sb2.append(c19966h.mo26494b(AbstractC18803B.class).mo26515i());
            sb2.append(", but had ");
            sb2.append(c19966h.mo26494b(abstractC18817lMo25170x.getClass()).mo26515i());
            sb2.append(" as the serialized body of byte at element: ");
            sb2.append(m25225D(tag));
            throw C4303q.m6506e(sb2.toString(), abstractC18817lMo25170x.toString(), -1);
        }
        AbstractC18803B abstractC18803B = (AbstractC18803B) abstractC18817lMo25170x;
        try {
            long jM25073o = C18818m.m25073o(abstractC18803B);
            Byte bValueOf = (-128 > jM25073o || jM25073o > 127) ? null : Byte.valueOf((byte) jM25073o);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            m25226E(abstractC18803B, "byte", tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            m25226E(abstractC18803B, "byte", tag);
            throw null;
        }
    }

    @Override // p660gk.InterfaceC18816k
    /* JADX INFO: renamed from: g */
    public final AbstractC18808c mo25058g() {
        return this.f60896d;
    }

    @Override // p106Ei.AbstractC1163q0
    /* JADX INFO: renamed from: h */
    public final char mo1944h(Object obj) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        AbstractC18817l abstractC18817lMo25170x = mo25170x(tag);
        if (!(abstractC18817lMo25170x instanceof AbstractC18803B)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            C19966H c19966h = C19965G.f64588a;
            sb2.append(c19966h.mo26494b(AbstractC18803B.class).mo26515i());
            sb2.append(", but had ");
            sb2.append(c19966h.mo26494b(abstractC18817lMo25170x.getClass()).mo26515i());
            sb2.append(" as the serialized body of char at element: ");
            sb2.append(m25225D(tag));
            throw C4303q.m6506e(sb2.toString(), abstractC18817lMo25170x.toString(), -1);
        }
        AbstractC18803B abstractC18803B = (AbstractC18803B) abstractC18817lMo25170x;
        try {
            String strMo25048d = abstractC18803B.mo25048d();
            C19981l.m26525g(strMo25048d, "<this>");
            int length = strMo25048d.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return strMo25048d.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            m25226E(abstractC18803B, "char", tag);
            throw null;
        }
    }

    @Override // p106Ei.AbstractC1163q0
    /* JADX INFO: renamed from: i */
    public final double mo1945i(Object obj) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        AbstractC18817l abstractC18817lMo25170x = mo25170x(tag);
        if (!(abstractC18817lMo25170x instanceof AbstractC18803B)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            C19966H c19966h = C19965G.f64588a;
            sb2.append(c19966h.mo26494b(AbstractC18803B.class).mo26515i());
            sb2.append(", but had ");
            sb2.append(c19966h.mo26494b(abstractC18817lMo25170x.getClass()).mo26515i());
            sb2.append(" as the serialized body of double at element: ");
            sb2.append(m25225D(tag));
            throw C4303q.m6506e(sb2.toString(), abstractC18817lMo25170x.toString(), -1);
        }
        AbstractC18803B abstractC18803B = (AbstractC18803B) abstractC18817lMo25170x;
        try {
            C18517F c18517f = C18818m.f60491a;
            C19981l.m26525g(abstractC18803B, "<this>");
            double d10 = Double.parseDouble(abstractC18803B.mo25048d());
            C18814i c18814i = this.f60896d.f60460a;
            if (!Double.isInfinite(d10) && !Double.isNaN(d10)) {
                return d10;
            }
            Double dValueOf = Double.valueOf(d10);
            String output = m25227y().toString();
            C19981l.m26525g(output, "output");
            throw C4303q.m6505d(-1, C4303q.m6522u(dValueOf, tag, output));
        } catch (IllegalArgumentException unused) {
            m25226E(abstractC18803B, "double", tag);
            throw null;
        }
    }

    @Override // p106Ei.AbstractC1163q0
    /* JADX INFO: renamed from: j */
    public final int mo1947j(Object obj, InterfaceC18177e enumDescriptor) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        C19981l.m26525g(enumDescriptor, "enumDescriptor");
        AbstractC18817l abstractC18817lMo25170x = mo25170x(tag);
        String strMo24201h = enumDescriptor.mo24201h();
        if (abstractC18817lMo25170x instanceof AbstractC18803B) {
            return C18969B.m25166b(enumDescriptor, this.f60896d, ((AbstractC18803B) abstractC18817lMo25170x).mo25048d(), "");
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        C19966H c19966h = C19965G.f64588a;
        sb2.append(c19966h.mo26494b(AbstractC18803B.class).mo26515i());
        sb2.append(", but had ");
        sb2.append(c19966h.mo26494b(abstractC18817lMo25170x.getClass()).mo26515i());
        C6263a.m8587a(sb2, " as the serialized body of ", strMo24201h, " at element: ");
        sb2.append(m25225D(tag));
        throw C4303q.m6506e(sb2.toString(), abstractC18817lMo25170x.toString(), -1);
    }

    @Override // p106Ei.AbstractC1163q0
    /* JADX INFO: renamed from: k */
    public final float mo1948k(Object obj) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        AbstractC18817l abstractC18817lMo25170x = mo25170x(tag);
        if (!(abstractC18817lMo25170x instanceof AbstractC18803B)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            C19966H c19966h = C19965G.f64588a;
            sb2.append(c19966h.mo26494b(AbstractC18803B.class).mo26515i());
            sb2.append(", but had ");
            sb2.append(c19966h.mo26494b(abstractC18817lMo25170x.getClass()).mo26515i());
            sb2.append(" as the serialized body of float at element: ");
            sb2.append(m25225D(tag));
            throw C4303q.m6506e(sb2.toString(), abstractC18817lMo25170x.toString(), -1);
        }
        AbstractC18803B abstractC18803B = (AbstractC18803B) abstractC18817lMo25170x;
        try {
            C18517F c18517f = C18818m.f60491a;
            C19981l.m26525g(abstractC18803B, "<this>");
            float f10 = Float.parseFloat(abstractC18803B.mo25048d());
            C18814i c18814i = this.f60896d.f60460a;
            if (!Float.isInfinite(f10) && !Float.isNaN(f10)) {
                return f10;
            }
            Float fValueOf = Float.valueOf(f10);
            String output = m25227y().toString();
            C19981l.m26525g(output, "output");
            throw C4303q.m6505d(-1, C4303q.m6522u(fValueOf, tag, output));
        } catch (IllegalArgumentException unused) {
            m25226E(abstractC18803B, "float", tag);
            throw null;
        }
    }

    @Override // p106Ei.AbstractC1163q0
    /* JADX INFO: renamed from: l */
    public final InterfaceC18340c mo1949l(Object obj, InterfaceC18177e inlineDescriptor) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        C19981l.m26525g(inlineDescriptor, "inlineDescriptor");
        if (!C18989W.m25201a(inlineDescriptor)) {
            ((ArrayList) this.f3479c).add(tag);
            return this;
        }
        AbstractC18817l abstractC18817lMo25170x = mo25170x(tag);
        String strMo24201h = inlineDescriptor.mo24201h();
        if (abstractC18817lMo25170x instanceof AbstractC18803B) {
            String source = ((AbstractC18803B) abstractC18817lMo25170x).mo25048d();
            AbstractC18808c json = this.f60896d;
            C19981l.m26525g(json, "json");
            C19981l.m26525g(source, "source");
            return new C19014t(new C18990X(source), json);
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        C19966H c19966h = C19965G.f64588a;
        sb2.append(c19966h.mo26494b(AbstractC18803B.class).mo26515i());
        sb2.append(", but had ");
        sb2.append(c19966h.mo26494b(abstractC18817lMo25170x.getClass()).mo26515i());
        C6263a.m8587a(sb2, " as the serialized body of ", strMo24201h, " at element: ");
        sb2.append(m25225D(tag));
        throw C4303q.m6506e(sb2.toString(), abstractC18817lMo25170x.toString(), -1);
    }

    @Override // p106Ei.AbstractC1163q0
    /* JADX INFO: renamed from: m */
    public final int mo1950m(Object obj) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        AbstractC18817l abstractC18817lMo25170x = mo25170x(tag);
        if (!(abstractC18817lMo25170x instanceof AbstractC18803B)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            C19966H c19966h = C19965G.f64588a;
            sb2.append(c19966h.mo26494b(AbstractC18803B.class).mo26515i());
            sb2.append(", but had ");
            sb2.append(c19966h.mo26494b(abstractC18817lMo25170x.getClass()).mo26515i());
            sb2.append(" as the serialized body of int at element: ");
            sb2.append(m25225D(tag));
            throw C4303q.m6506e(sb2.toString(), abstractC18817lMo25170x.toString(), -1);
        }
        AbstractC18803B abstractC18803B = (AbstractC18803B) abstractC18817lMo25170x;
        try {
            long jM25073o = C18818m.m25073o(abstractC18803B);
            Integer numValueOf = (-2147483648L > jM25073o || jM25073o > 2147483647L) ? null : Integer.valueOf((int) jM25073o);
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            m25226E(abstractC18803B, "int", tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            m25226E(abstractC18803B, "int", tag);
            throw null;
        }
    }

    @Override // p106Ei.AbstractC1163q0
    /* JADX INFO: renamed from: n */
    public final long mo1951n(Object obj) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        AbstractC18817l abstractC18817lMo25170x = mo25170x(tag);
        if (abstractC18817lMo25170x instanceof AbstractC18803B) {
            AbstractC18803B abstractC18803B = (AbstractC18803B) abstractC18817lMo25170x;
            try {
                return C18818m.m25073o(abstractC18803B);
            } catch (IllegalArgumentException unused) {
                m25226E(abstractC18803B, "long", tag);
                throw null;
            }
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        C19966H c19966h = C19965G.f64588a;
        sb2.append(c19966h.mo26494b(AbstractC18803B.class).mo26515i());
        sb2.append(", but had ");
        sb2.append(c19966h.mo26494b(abstractC18817lMo25170x.getClass()).mo26515i());
        sb2.append(" as the serialized body of long at element: ");
        sb2.append(m25225D(tag));
        throw C4303q.m6506e(sb2.toString(), abstractC18817lMo25170x.toString(), -1);
    }

    @Override // p106Ei.AbstractC1163q0
    /* JADX INFO: renamed from: o */
    public final short mo1952o(Object obj) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        AbstractC18817l abstractC18817lMo25170x = mo25170x(tag);
        if (!(abstractC18817lMo25170x instanceof AbstractC18803B)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            C19966H c19966h = C19965G.f64588a;
            sb2.append(c19966h.mo26494b(AbstractC18803B.class).mo26515i());
            sb2.append(", but had ");
            sb2.append(c19966h.mo26494b(abstractC18817lMo25170x.getClass()).mo26515i());
            sb2.append(" as the serialized body of short at element: ");
            sb2.append(m25225D(tag));
            throw C4303q.m6506e(sb2.toString(), abstractC18817lMo25170x.toString(), -1);
        }
        AbstractC18803B abstractC18803B = (AbstractC18803B) abstractC18817lMo25170x;
        try {
            long jM25073o = C18818m.m25073o(abstractC18803B);
            Short shValueOf = (-32768 > jM25073o || jM25073o > 32767) ? null : Short.valueOf((short) jM25073o);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            m25226E(abstractC18803B, "short", tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            m25226E(abstractC18803B, "short", tag);
            throw null;
        }
    }

    @Override // p106Ei.AbstractC1163q0
    /* JADX INFO: renamed from: q */
    public final String mo1955q(Object obj) {
        String tag = (String) obj;
        C19981l.m26525g(tag, "tag");
        AbstractC18817l abstractC18817lMo25170x = mo25170x(tag);
        if (!(abstractC18817lMo25170x instanceof AbstractC18803B)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            C19966H c19966h = C19965G.f64588a;
            sb2.append(c19966h.mo26494b(AbstractC18803B.class).mo26515i());
            sb2.append(", but had ");
            sb2.append(c19966h.mo26494b(abstractC18817lMo25170x.getClass()).mo26515i());
            sb2.append(" as the serialized body of string at element: ");
            sb2.append(m25225D(tag));
            throw C4303q.m6506e(sb2.toString(), abstractC18817lMo25170x.toString(), -1);
        }
        AbstractC18803B abstractC18803B = (AbstractC18803B) abstractC18817lMo25170x;
        if (!(abstractC18803B instanceof C18825t)) {
            StringBuilder sbM3022h = C1787a.m3022h("Expected string value for a non-null key '", tag, "', got null literal instead at element: ");
            sbM3022h.append(m25225D(tag));
            throw C4303q.m6506e(sbM3022h.toString(), m25227y().toString(), -1);
        }
        C18825t c18825t = (C18825t) abstractC18803B;
        if (c18825t.f60495a || this.f60896d.f60460a.f60483c) {
            return c18825t.f60497c;
        }
        StringBuilder sbM3022h2 = C1787a.m3022h("String literal for key '", tag, "' should be quoted at element: ");
        sbM3022h2.append(m25225D(tag));
        sbM3022h2.append(".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.");
        throw C4303q.m6506e(sbM3022h2.toString(), m25227y().toString(), -1);
    }

    @Override // p106Ei.AbstractC1163q0, p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: s0 */
    public final InterfaceC18340c mo1958s0(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        if (C10083v.m14457m0((ArrayList) this.f3479c) != null) {
            return super.mo1958s0(descriptor);
        }
        return new C18971D(this.f60896d, mo25171z(), this.f60897e).mo1958s0(descriptor);
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: t0 */
    public boolean mo24120t0() {
        return !(m25227y() instanceof C18828w);
    }

    /* JADX INFO: renamed from: x */
    public abstract AbstractC18817l mo25170x(String str);

    /* JADX INFO: renamed from: y */
    public final AbstractC18817l m25227y() {
        AbstractC18817l abstractC18817lMo25170x;
        String str = (String) C10083v.m14457m0((ArrayList) this.f3479c);
        return (str == null || (abstractC18817lMo25170x = mo25170x(str)) == null) ? mo25171z() : abstractC18817lMo25170x;
    }

    /* JADX INFO: renamed from: z */
    public abstract AbstractC18817l mo25171z();
}
