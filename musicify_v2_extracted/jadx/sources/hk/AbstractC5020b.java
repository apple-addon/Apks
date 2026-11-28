package hk;

import Ei.q0;
import H.C1151a;
import fk.AbstractC4957b;
import gk.AbstractC5005c;
import gk.C5006d;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import p082de.AbstractC4927f;

/* JADX INFO: renamed from: hk.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5020b extends q0 implements gk.k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC5005c f59334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f59335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final gk.i f59336f;

    public AbstractC5020b(AbstractC5005c abstractC5005c, gk.l lVar, String str) {
        this.f59334d = abstractC5005c;
        this.f59335e = str;
        this.f59336f = abstractC5005c.f58900a;
    }

    @Override // gk.k
    public final gk.l A() {
        return y();
    }

    public final String D(String currentTag) {
        kotlin.jvm.internal.l.g(currentTag, "currentTag");
        return w() + '.' + currentTag;
    }

    public final void E(gk.B b10, String str, String str2) {
        throw O1.q.e("Failed to parse literal '" + b10 + "' as " + (Gj.w.E(str, "i", false) ? "an " : "a ").concat(str) + " value at element: " + D(str2), y().toString(), -1);
    }

    @Override // ek.c, ek.a, ek.d
    public final AbstractC4927f a() {
        return this.f59334d.f58901b;
    }

    @Override // ek.c
    public final <T> T a0(p044bk.b<? extends T> deserializer) {
        kotlin.jvm.internal.l.g(deserializer, "deserializer");
        if (!(deserializer instanceof AbstractC4957b)) {
            return deserializer.deserialize(this);
        }
        AbstractC5005c abstractC5005c = this.f59334d;
        gk.i iVar = abstractC5005c.f58900a;
        AbstractC4957b abstractC4957b = (AbstractC4957b) deserializer;
        String strC = S.c(abstractC4957b.getDescriptor(), abstractC5005c);
        gk.l lVarY = y();
        String strH = abstractC4957b.getDescriptor().h();
        if (!(lVarY instanceof gk.y)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
            sb2.append(h3.b(gk.y.class).i());
            sb2.append(", but had ");
            sb2.append(h3.b(lVarY.getClass()).i());
            sb2.append(" as the serialized body of ");
            sb2.append(strH);
            sb2.append(" at element: ");
            sb2.append(w());
            throw O1.q.e(sb2.toString(), lVarY.toString(), -1);
        }
        gk.y yVar = (gk.y) lVarY;
        gk.l lVar = (gk.l) yVar.get(strC);
        String strD = null;
        if (lVar != null) {
            gk.B bL = gk.m.l(lVar);
            if (!(bL instanceof gk.w)) {
                strD = bL.d();
            }
        }
        try {
            return (T) F2.a.m(abstractC5005c, strC, yVar, D0.n.d((AbstractC4957b) deserializer, this, strD));
        } catch (p044bk.i e10) {
            String message = e10.getMessage();
            kotlin.jvm.internal.l.d(message);
            throw O1.q.e(message, yVar.toString(), -1);
        }
    }

    public void c(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
    }

    @Override // Ei.q0
    public final boolean d(Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        gk.l lVarX = x(tag);
        if (lVarX instanceof gk.B) {
            gk.B b10 = (gk.B) lVarX;
            try {
                Boolean boolF = gk.m.f(b10);
                if (boolF != null) {
                    return boolF.booleanValue();
                }
                E(b10, "boolean", tag);
                throw null;
            } catch (IllegalArgumentException unused) {
                E(b10, "boolean", tag);
                throw null;
            }
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        sb2.append(h3.b(gk.B.class).i());
        sb2.append(", but had ");
        sb2.append(h3.b(lVarX.getClass()).i());
        sb2.append(" as the serialized body of boolean at element: ");
        sb2.append(D(tag));
        throw O1.q.e(sb2.toString(), lVarX.toString(), -1);
    }

    @Override // ek.c
    public ek.a e(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        gk.l lVarY = y();
        p088dk.i kind = descriptor.getKind();
        boolean zC = kotlin.jvm.internal.l.c(kind, dk.j.b.f56977a);
        AbstractC5005c abstractC5005c = this.f59334d;
        if (zC || (kind instanceof p088dk.c)) {
            String strH = descriptor.h();
            if (lVarY instanceof C5006d) {
                return new K(abstractC5005c, (C5006d) lVarY);
            }
            StringBuilder sb2 = new StringBuilder("Expected ");
            kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
            sb2.append(h3.b(C5006d.class).i());
            sb2.append(", but had ");
            sb2.append(h3.b(lVarY.getClass()).i());
            sb2.append(" as the serialized body of ");
            sb2.append(strH);
            sb2.append(" at element: ");
            sb2.append(w());
            throw O1.q.e(sb2.toString(), lVarY.toString(), -1);
        }
        if (!kotlin.jvm.internal.l.c(kind, dk.j.c.f56978a)) {
            String strH2 = descriptor.h();
            if (lVarY instanceof gk.y) {
                return new I(abstractC5005c, (gk.y) lVarY, this.f59335e, 8);
            }
            StringBuilder sb3 = new StringBuilder("Expected ");
            kotlin.jvm.internal.H h10 = kotlin.jvm.internal.G.f62970a;
            sb3.append(h10.b(gk.y.class).i());
            sb3.append(", but had ");
            sb3.append(h10.b(lVarY.getClass()).i());
            sb3.append(" as the serialized body of ");
            sb3.append(strH2);
            sb3.append(" at element: ");
            sb3.append(w());
            throw O1.q.e(sb3.toString(), lVarY.toString(), -1);
        }
        p088dk.e eVarA = b0.a(descriptor.g(0), abstractC5005c.f58901b);
        p088dk.i kind2 = eVarA.getKind();
        if (!(kind2 instanceof p088dk.d) && !kotlin.jvm.internal.l.c(kind2, dk.i.b.f56975a)) {
            throw O1.q.c(eVarA);
        }
        String strH3 = descriptor.h();
        if (lVarY instanceof gk.y) {
            return new M(abstractC5005c, (gk.y) lVarY);
        }
        StringBuilder sb4 = new StringBuilder("Expected ");
        kotlin.jvm.internal.H h11 = kotlin.jvm.internal.G.f62970a;
        sb4.append(h11.b(gk.y.class).i());
        sb4.append(", but had ");
        sb4.append(h11.b(lVarY.getClass()).i());
        sb4.append(" as the serialized body of ");
        sb4.append(strH3);
        sb4.append(" at element: ");
        sb4.append(w());
        throw O1.q.e(sb4.toString(), lVarY.toString(), -1);
    }

    @Override // Ei.q0
    public final byte f(Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        gk.l lVarX = x(tag);
        if (!(lVarX instanceof gk.B)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
            sb2.append(h3.b(gk.B.class).i());
            sb2.append(", but had ");
            sb2.append(h3.b(lVarX.getClass()).i());
            sb2.append(" as the serialized body of byte at element: ");
            sb2.append(D(tag));
            throw O1.q.e(sb2.toString(), lVarX.toString(), -1);
        }
        gk.B b10 = (gk.B) lVarX;
        try {
            long jO = gk.m.o(b10);
            Byte bValueOf = (-128 > jO || jO > 127) ? null : Byte.valueOf((byte) jO);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            E(b10, "byte", tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            E(b10, "byte", tag);
            throw null;
        }
    }

    @Override // gk.k
    public final AbstractC5005c g() {
        return this.f59334d;
    }

    @Override // Ei.q0
    public final char h(Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        gk.l lVarX = x(tag);
        if (!(lVarX instanceof gk.B)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
            sb2.append(h3.b(gk.B.class).i());
            sb2.append(", but had ");
            sb2.append(h3.b(lVarX.getClass()).i());
            sb2.append(" as the serialized body of char at element: ");
            sb2.append(D(tag));
            throw O1.q.e(sb2.toString(), lVarX.toString(), -1);
        }
        gk.B b10 = (gk.B) lVarX;
        try {
            String strD = b10.d();
            kotlin.jvm.internal.l.g(strD, "<this>");
            int length = strD.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return strD.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            E(b10, "char", tag);
            throw null;
        }
    }

    @Override // Ei.q0
    public final double i(Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        gk.l lVarX = x(tag);
        if (!(lVarX instanceof gk.B)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
            sb2.append(h3.b(gk.B.class).i());
            sb2.append(", but had ");
            sb2.append(h3.b(lVarX.getClass()).i());
            sb2.append(" as the serialized body of double at element: ");
            sb2.append(D(tag));
            throw O1.q.e(sb2.toString(), lVarX.toString(), -1);
        }
        gk.B b10 = (gk.B) lVarX;
        try {
            fk.F f10 = gk.m.f58931a;
            kotlin.jvm.internal.l.g(b10, "<this>");
            double d10 = Double.parseDouble(b10.d());
            gk.i iVar = this.f59334d.f58900a;
            if (!Double.isInfinite(d10) && !Double.isNaN(d10)) {
                return d10;
            }
            Double dValueOf = Double.valueOf(d10);
            String output = y().toString();
            kotlin.jvm.internal.l.g(output, "output");
            throw O1.q.d(-1, O1.q.u(dValueOf, tag, output));
        } catch (IllegalArgumentException unused) {
            E(b10, "double", tag);
            throw null;
        }
    }

    @Override // Ei.q0
    public final int j(Object obj, p088dk.e enumDescriptor) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        kotlin.jvm.internal.l.g(enumDescriptor, "enumDescriptor");
        gk.l lVarX = x(tag);
        String strH = enumDescriptor.h();
        if (lVarX instanceof gk.B) {
            return B.b(enumDescriptor, this.f59334d, ((gk.B) lVarX).d(), "");
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        sb2.append(h3.b(gk.B.class).i());
        sb2.append(", but had ");
        sb2.append(h3.b(lVarX.getClass()).i());
        T1.a.a(sb2, " as the serialized body of ", strH, " at element: ");
        sb2.append(D(tag));
        throw O1.q.e(sb2.toString(), lVarX.toString(), -1);
    }

    @Override // Ei.q0
    public final float k(Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        gk.l lVarX = x(tag);
        if (!(lVarX instanceof gk.B)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
            sb2.append(h3.b(gk.B.class).i());
            sb2.append(", but had ");
            sb2.append(h3.b(lVarX.getClass()).i());
            sb2.append(" as the serialized body of float at element: ");
            sb2.append(D(tag));
            throw O1.q.e(sb2.toString(), lVarX.toString(), -1);
        }
        gk.B b10 = (gk.B) lVarX;
        try {
            fk.F f10 = gk.m.f58931a;
            kotlin.jvm.internal.l.g(b10, "<this>");
            float f11 = Float.parseFloat(b10.d());
            gk.i iVar = this.f59334d.f58900a;
            if (!Float.isInfinite(f11) && !Float.isNaN(f11)) {
                return f11;
            }
            Float fValueOf = Float.valueOf(f11);
            String output = y().toString();
            kotlin.jvm.internal.l.g(output, "output");
            throw O1.q.d(-1, O1.q.u(fValueOf, tag, output));
        } catch (IllegalArgumentException unused) {
            E(b10, "float", tag);
            throw null;
        }
    }

    @Override // Ei.q0
    public final ek.c l(Object obj, p088dk.e inlineDescriptor) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        kotlin.jvm.internal.l.g(inlineDescriptor, "inlineDescriptor");
        if (!W.a(inlineDescriptor)) {
            ((ArrayList) this.f3470c).add(tag);
            return this;
        }
        gk.l lVarX = x(tag);
        String strH = inlineDescriptor.h();
        if (lVarX instanceof gk.B) {
            String source = ((gk.B) lVarX).d();
            AbstractC5005c json = this.f59334d;
            kotlin.jvm.internal.l.g(json, "json");
            kotlin.jvm.internal.l.g(source, "source");
            return new C5037t(new X(source), json);
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        sb2.append(h3.b(gk.B.class).i());
        sb2.append(", but had ");
        sb2.append(h3.b(lVarX.getClass()).i());
        T1.a.a(sb2, " as the serialized body of ", strH, " at element: ");
        sb2.append(D(tag));
        throw O1.q.e(sb2.toString(), lVarX.toString(), -1);
    }

    @Override // Ei.q0
    public final int m(Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        gk.l lVarX = x(tag);
        if (!(lVarX instanceof gk.B)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
            sb2.append(h3.b(gk.B.class).i());
            sb2.append(", but had ");
            sb2.append(h3.b(lVarX.getClass()).i());
            sb2.append(" as the serialized body of int at element: ");
            sb2.append(D(tag));
            throw O1.q.e(sb2.toString(), lVarX.toString(), -1);
        }
        gk.B b10 = (gk.B) lVarX;
        try {
            long jO = gk.m.o(b10);
            Integer numValueOf = (-2147483648L > jO || jO > 2147483647L) ? null : Integer.valueOf((int) jO);
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            E(b10, "int", tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            E(b10, "int", tag);
            throw null;
        }
    }

    @Override // Ei.q0
    public final long n(Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        gk.l lVarX = x(tag);
        if (lVarX instanceof gk.B) {
            gk.B b10 = (gk.B) lVarX;
            try {
                return gk.m.o(b10);
            } catch (IllegalArgumentException unused) {
                E(b10, "long", tag);
                throw null;
            }
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        sb2.append(h3.b(gk.B.class).i());
        sb2.append(", but had ");
        sb2.append(h3.b(lVarX.getClass()).i());
        sb2.append(" as the serialized body of long at element: ");
        sb2.append(D(tag));
        throw O1.q.e(sb2.toString(), lVarX.toString(), -1);
    }

    @Override // Ei.q0
    public final short o(Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        gk.l lVarX = x(tag);
        if (!(lVarX instanceof gk.B)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
            sb2.append(h3.b(gk.B.class).i());
            sb2.append(", but had ");
            sb2.append(h3.b(lVarX.getClass()).i());
            sb2.append(" as the serialized body of short at element: ");
            sb2.append(D(tag));
            throw O1.q.e(sb2.toString(), lVarX.toString(), -1);
        }
        gk.B b10 = (gk.B) lVarX;
        try {
            long jO = gk.m.o(b10);
            Short shValueOf = (-32768 > jO || jO > 32767) ? null : Short.valueOf((short) jO);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            E(b10, "short", tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            E(b10, "short", tag);
            throw null;
        }
    }

    @Override // Ei.q0
    public final String q(Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.l.g(tag, "tag");
        gk.l lVarX = x(tag);
        if (!(lVarX instanceof gk.B)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
            sb2.append(h3.b(gk.B.class).i());
            sb2.append(", but had ");
            sb2.append(h3.b(lVarX.getClass()).i());
            sb2.append(" as the serialized body of string at element: ");
            sb2.append(D(tag));
            throw O1.q.e(sb2.toString(), lVarX.toString(), -1);
        }
        gk.B b10 = (gk.B) lVarX;
        if (!(b10 instanceof gk.t)) {
            StringBuilder sbH = C1151a.h("Expected string value for a non-null key '", tag, "', got null literal instead at element: ");
            sbH.append(D(tag));
            throw O1.q.e(sbH.toString(), y().toString(), -1);
        }
        gk.t tVar = (gk.t) b10;
        if (tVar.f58935a || this.f59334d.f58900a.f58923c) {
            return tVar.f58937c;
        }
        StringBuilder sbH2 = C1151a.h("String literal for key '", tag, "' should be quoted at element: ");
        sbH2.append(D(tag));
        sbH2.append(".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.");
        throw O1.q.e(sbH2.toString(), y().toString(), -1);
    }

    @Override // Ei.q0, ek.c
    public final ek.c s0(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        if (p042bi.v.m0((ArrayList) this.f3470c) != null) {
            return super.s0(descriptor);
        }
        return new D(this.f59334d, z(), this.f59335e).s0(descriptor);
    }

    @Override // ek.c
    public boolean t0() {
        return !(y() instanceof gk.w);
    }

    public abstract gk.l x(String str);

    public final gk.l y() {
        gk.l lVarX;
        String str = (String) p042bi.v.m0((ArrayList) this.f3470c);
        return (str == null || (lVarX = x(str)) == null) ? z() : lVarX;
    }

    public abstract gk.l z();
}
