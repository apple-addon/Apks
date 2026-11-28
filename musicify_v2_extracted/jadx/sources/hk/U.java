package hk;

import fk.AbstractC4957b;
import fk.C4978v;
import gk.AbstractC5005c;
import java.util.ArrayList;
import java.util.Arrays;
import p082de.AbstractC4927f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends AbstractC4927f implements gk.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC5005c f59306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0 f59307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC5019a f59308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ik.c f59309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f59310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f59311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final gk.i f59312h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C5039v f59313j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f59314a;
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59315a;

        static {
            int[] iArr = new int[a0.values().length];
            try {
                iArr[a0.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a0.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a0.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a0.OBJ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f59315a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(AbstractC5005c json, a0 mode, AbstractC5019a abstractC5019a, p088dk.e descriptor, a aVar) {
        super(15);
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(mode, "mode");
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        this.f59306b = json;
        this.f59307c = mode;
        this.f59308d = abstractC5019a;
        this.f59309e = json.f58901b;
        this.f59310f = -1;
        this.f59311g = aVar;
        gk.i iVar = json.f58900a;
        this.f59312h = iVar;
        this.f59313j = iVar.f58925e ? null : new C5039v(descriptor);
    }

    @Override // gk.k
    public final gk.l A() {
        return new Q(this.f59306b.f58900a, this.f59308d).b();
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final byte A0() {
        AbstractC5019a abstractC5019a = this.f59308d;
        long jI = abstractC5019a.i();
        byte b10 = (byte) jI;
        if (jI == b10) {
            return b10;
        }
        AbstractC5019a.r(abstractC5019a, "Failed to parse byte for input '" + jI + '\'', 0, null, 6);
        throw null;
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final int B() {
        AbstractC5019a abstractC5019a = this.f59308d;
        long jI = abstractC5019a.i();
        int i10 = (int) jI;
        if (jI == i10) {
            return i10;
        }
        AbstractC5019a.r(abstractC5019a, "Failed to parse int for input '" + jI + '\'', 0, null, 6);
        throw null;
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final long I() {
        return this.f59308d.i();
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final int O(p088dk.e enumDescriptor) {
        kotlin.jvm.internal.l.g(enumDescriptor, "enumDescriptor");
        return B.b(enumDescriptor, this.f59306b, p0(), " at path " + this.f59308d.f59331b.a());
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final short U() {
        AbstractC5019a abstractC5019a = this.f59308d;
        long jI = abstractC5019a.i();
        short s10 = (short) jI;
        if (jI == s10) {
            return s10;
        }
        AbstractC5019a.r(abstractC5019a, "Failed to parse short for input '" + jI + '\'', 0, null, 6);
        throw null;
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final float V() {
        AbstractC5019a abstractC5019a = this.f59308d;
        String strL = abstractC5019a.l();
        try {
            float f10 = Float.parseFloat(strL);
            gk.i iVar = this.f59306b.f58900a;
            if (!Float.isInfinite(f10) && !Float.isNaN(f10)) {
                return f10;
            }
            O1.q.t(abstractC5019a, Float.valueOf(f10));
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC5019a.r(abstractC5019a, J3.J.c('\'', "Failed to parse type 'float' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final double X() {
        AbstractC5019a abstractC5019a = this.f59308d;
        String strL = abstractC5019a.l();
        try {
            double d10 = Double.parseDouble(strL);
            gk.i iVar = this.f59306b.f58900a;
            if (!Double.isInfinite(d10) && !Double.isNaN(d10)) {
                return d10;
            }
            O1.q.t(abstractC5019a, Double.valueOf(d10));
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC5019a.r(abstractC5019a, J3.J.c('\'', "Failed to parse type 'double' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // ek.c, ek.a, ek.d
    public final AbstractC4927f a() {
        return this.f59309e;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0122  */
    /* JADX WARN: Code duplicated, block: B:41:0x0123  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x0123, please report this as an issue */
    @Override // ek.c
    public final <T> T a0(p044bk.b<? extends T> deserializer) {
        String message;
        AbstractC5005c abstractC5005c = this.f59306b;
        AbstractC5019a abstractC5019a = this.f59308d;
        C c10 = abstractC5019a.f59331b;
        kotlin.jvm.internal.l.g(deserializer, "deserializer");
        try {
            if (!(deserializer instanceof AbstractC4957b)) {
                return deserializer.deserialize(this);
            }
            gk.i iVar = abstractC5005c.f58900a;
            String strC = S.c(((AbstractC4957b) deserializer).getDescriptor(), abstractC5005c);
            String strV = abstractC5019a.v(strC, this.f59312h.f58923c);
            String strD = null;
            if (strV != null) {
                try {
                    p044bk.b bVarD = D0.n.d((AbstractC4957b) deserializer, this, strV);
                    a aVar = new a();
                    aVar.f59314a = strC;
                    this.f59311g = aVar;
                    return (T) bVarD.deserialize(this);
                } catch (p044bk.i e10) {
                    String message2 = e10.getMessage();
                    kotlin.jvm.internal.l.d(message2);
                    String strW = Gj.A.W(Gj.A.h0(message2, '\n'), ".");
                    String message3 = e10.getMessage();
                    kotlin.jvm.internal.l.d(message3);
                    AbstractC5019a.r(abstractC5019a, strW, 0, Gj.A.d0('\n', message3, ""), 2);
                    throw null;
                }
            }
            if (!(deserializer instanceof AbstractC4957b)) {
                return deserializer.deserialize(this);
            }
            gk.i iVar2 = abstractC5005c.f58900a;
            String strC2 = S.c(((AbstractC4957b) deserializer).getDescriptor(), abstractC5005c);
            gk.l lVarA = A();
            String strH = ((AbstractC4957b) deserializer).getDescriptor().h();
            if (!(lVarA instanceof gk.y)) {
                StringBuilder sb2 = new StringBuilder("Expected ");
                kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
                sb2.append(h3.b(gk.y.class).i());
                sb2.append(", but had ");
                sb2.append(h3.b(lVarA.getClass()).i());
                sb2.append(" as the serialized body of ");
                sb2.append(strH);
                sb2.append(" at element: ");
                sb2.append(c10.a());
                throw O1.q.e(sb2.toString(), lVarA.toString(), -1);
            }
            gk.y yVar = (gk.y) lVarA;
            gk.l lVar = (gk.l) yVar.get(strC2);
            if (lVar != null) {
                gk.B bL = gk.m.l(lVar);
                if (!(bL instanceof gk.w)) {
                    strD = bL.d();
                }
            }
            try {
                return (T) F2.a.m(abstractC5005c, strC2, yVar, D0.n.d((AbstractC4957b) deserializer, this, strD));
            } catch (p044bk.i e11) {
                String message4 = e11.getMessage();
                kotlin.jvm.internal.l.d(message4);
                throw O1.q.e(message4, yVar.toString(), -1);
            }
            message = e.getMessage();
            kotlin.jvm.internal.l.d(message);
            if (Gj.A.F(message, "at path", false)) {
                throw e;
            }
            throw new p044bk.d(e.f36346a, e.getMessage() + " at path: " + c10.a(), e);
        } catch (p044bk.d e12) {
            message = e12.getMessage();
            kotlin.jvm.internal.l.d(message);
            if (Gj.A.F(message, "at path", false)) {
                throw e12;
            }
            throw new p044bk.d(e12.f36346a, e12.getMessage() + " at path: " + c10.a(), e12);
        }
    }

    @Override // p082de.AbstractC4927f, ek.a, ek.b
    public final void c(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        int iD = descriptor.d();
        AbstractC5005c abstractC5005c = this.f59306b;
        if (iD == 0 && B.c(descriptor, abstractC5005c)) {
            while (v0(descriptor) != -1) {
            }
        }
        AbstractC5019a abstractC5019a = this.f59308d;
        if (abstractC5019a.B()) {
            gk.i iVar = abstractC5005c.f58900a;
            O1.q.l(abstractC5019a, "");
            throw null;
        }
        abstractC5019a.h(this.f59307c.end);
        C c10 = abstractC5019a.f59331b;
        int i10 = c10.f59267c;
        int[] iArr = c10.f59266b;
        if (iArr[i10] == -2) {
            iArr[i10] = -1;
            c10.f59267c = i10 - 1;
        }
        int i11 = c10.f59267c;
        if (i11 != -1) {
            c10.f59267c = i11 - 1;
        }
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final boolean d0() {
        boolean z10;
        boolean z11;
        AbstractC5019a abstractC5019a = this.f59308d;
        int iZ = abstractC5019a.z();
        if (iZ == abstractC5019a.t().length()) {
            AbstractC5019a.r(abstractC5019a, "EOF", 0, null, 6);
            throw null;
        }
        if (abstractC5019a.t().charAt(iZ) == '\"') {
            iZ++;
            z10 = true;
        } else {
            z10 = false;
        }
        int iY = abstractC5019a.y(iZ);
        if (iY >= abstractC5019a.t().length() || iY == -1) {
            AbstractC5019a.r(abstractC5019a, "EOF", 0, null, 6);
            throw null;
        }
        int i10 = iY + 1;
        int iCharAt = abstractC5019a.t().charAt(iY) | ' ';
        if (iCharAt == 102) {
            abstractC5019a.d(i10, "alse");
            z11 = false;
        } else {
            if (iCharAt != 116) {
                AbstractC5019a.r(abstractC5019a, "Expected valid boolean literal prefix, but had '" + abstractC5019a.l() + '\'', 0, null, 6);
                throw null;
            }
            abstractC5019a.d(i10, "rue");
            z11 = true;
        }
        if (!z10) {
            return z11;
        }
        if (abstractC5019a.f59330a == abstractC5019a.t().length()) {
            AbstractC5019a.r(abstractC5019a, "EOF", 0, null, 6);
            throw null;
        }
        if (abstractC5019a.t().charAt(abstractC5019a.f59330a) == '\"') {
            abstractC5019a.f59330a++;
            return z11;
        }
        AbstractC5019a.r(abstractC5019a, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final ek.a e(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        AbstractC5005c abstractC5005c = this.f59306b;
        a0 a0VarB = b0.b(descriptor, abstractC5005c);
        AbstractC5019a abstractC5019a = this.f59308d;
        C c10 = abstractC5019a.f59331b;
        int i10 = c10.f59267c + 1;
        c10.f59267c = i10;
        Object[] objArr = c10.f59265a;
        if (i10 == objArr.length) {
            int i11 = i10 * 2;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i11);
            kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
            c10.f59265a = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(c10.f59266b, i11);
            kotlin.jvm.internal.l.f(iArrCopyOf, "copyOf(...)");
            c10.f59266b = iArrCopyOf;
        }
        c10.f59265a[i10] = descriptor;
        abstractC5019a.h(a0VarB.begin);
        if (abstractC5019a.w() == 4) {
            AbstractC5019a.r(abstractC5019a, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int i12 = b.f59315a[a0VarB.ordinal()];
        if (i12 == 1 || i12 == 2 || i12 == 3) {
            return new U(this.f59306b, a0VarB, abstractC5019a, descriptor, this.f59311g);
        }
        if (this.f59307c == a0VarB && abstractC5005c.f58900a.f58925e) {
            return this;
        }
        return new U(this.f59306b, a0VarB, abstractC5019a, descriptor, this.f59311g);
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final char e0() {
        AbstractC5019a abstractC5019a = this.f59308d;
        String strL = abstractC5019a.l();
        if (strL.length() == 1) {
            return strL.charAt(0);
        }
        AbstractC5019a.r(abstractC5019a, J3.J.c('\'', "Expected single char, but got '", strL), 0, null, 6);
        throw null;
    }

    @Override // gk.k
    public final AbstractC5005c g() {
        return this.f59306b;
    }

    @Override // p082de.AbstractC4927f, ek.a
    public final <T> T i0(p088dk.e descriptor, int i10, p044bk.b<? extends T> deserializer, T t9) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        kotlin.jvm.internal.l.g(deserializer, "deserializer");
        boolean z10 = this.f59307c == a0.MAP && (i10 & 1) == 0;
        C c10 = this.f59308d.f59331b;
        if (z10) {
            int[] iArr = c10.f59266b;
            int i11 = c10.f59267c;
            if (iArr[i11] == -2) {
                c10.f59265a[i11] = C.a.f59268a;
            }
        }
        T t10 = (T) super.i0(descriptor, i10, deserializer, t9);
        if (z10) {
            int[] iArr2 = c10.f59266b;
            int i12 = c10.f59267c;
            if (iArr2[i12] != -2) {
                int i13 = i12 + 1;
                c10.f59267c = i13;
                Object[] objArr = c10.f59265a;
                if (i13 == objArr.length) {
                    int i14 = i13 * 2;
                    Object[] objArrCopyOf = Arrays.copyOf(objArr, i14);
                    kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
                    c10.f59265a = objArrCopyOf;
                    int[] iArrCopyOf = Arrays.copyOf(c10.f59266b, i14);
                    kotlin.jvm.internal.l.f(iArrCopyOf, "copyOf(...)");
                    c10.f59266b = iArrCopyOf;
                }
            }
            Object[] objArr2 = c10.f59265a;
            int i15 = c10.f59267c;
            objArr2[i15] = t10;
            c10.f59266b[i15] = -2;
        }
        return t10;
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final String p0() {
        gk.i iVar = this.f59312h;
        AbstractC5019a abstractC5019a = this.f59308d;
        return iVar.f58923c ? abstractC5019a.m() : abstractC5019a.j();
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final ek.c s0(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return W.a(descriptor) ? new C5037t(this.f59308d, this.f59306b) : this;
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final boolean t0() {
        C5039v c5039v = this.f59313j;
        return ((c5039v != null ? c5039v.f59375b : false) || this.f59308d.C(true)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0296 A[EDGE_INSN: B:146:0x0296->B:176:0x02e9 BREAK  A[LOOP:2: B:129:0x0234->B:203:?]] */
    /* JADX WARN: Code duplicated, block: B:196:0x0218 A[EDGE_INSN: B:196:0x0218->B:123:0x0218 BREAK  A[LOOP:1: B:89:0x0184->B:94:0x0195], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x0195 A[SYNTHETIC] */
    @Override // ek.a
    public final int v0(p088dk.e descriptor) {
        int i10;
        boolean z10;
        char c10;
        String strX;
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        int[] iArr = b.f59315a;
        a0 a0Var = this.f59307c;
        int i11 = iArr[a0Var.ordinal()];
        AbstractC5019a abstractC5019a = this.f59308d;
        boolean z11 = true;
        int i12 = -1;
        boolean zB = false;
        int i13 = 0;
        zB = false;
        char c11 = ':';
        AbstractC5005c abstractC5005c = this.f59306b;
        C c12 = abstractC5019a.f59331b;
        if (i11 == 2) {
            int i14 = this.f59310f;
            boolean z12 = i14 % 2 != 0;
            if (z12) {
                i10 = -1;
                if (i14 != -1) {
                    zB = abstractC5019a.B();
                }
            } else {
                i10 = -1;
                abstractC5019a.h(':');
            }
            if (abstractC5019a.c()) {
                if (z12) {
                    if (this.f59310f == i10) {
                        int i15 = abstractC5019a.f59330a;
                        if (zB) {
                            AbstractC5019a.r(abstractC5019a, "Unexpected leading comma", i15, null, 4);
                            throw null;
                        }
                    } else {
                        int i16 = abstractC5019a.f59330a;
                        if (!zB) {
                            AbstractC5019a.r(abstractC5019a, "Expected comma after the key-value pair", i16, null, 4);
                            throw null;
                        }
                    }
                }
                i12 = this.f59310f + 1;
                this.f59310f = i12;
            } else {
                if (zB) {
                    gk.i iVar = abstractC5005c.f58900a;
                    O1.q.l(abstractC5019a, "object");
                    throw null;
                }
                i12 = i10;
            }
        } else if (i11 != 4) {
            boolean zB2 = abstractC5019a.B();
            if (abstractC5019a.c()) {
                int i17 = this.f59310f;
                if (i17 != -1 && !zB2) {
                    AbstractC5019a.r(abstractC5019a, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                i12 = i17 + 1;
                this.f59310f = i12;
            } else if (zB2) {
                gk.i iVar2 = abstractC5005c.f58900a;
                O1.q.l(abstractC5019a, "array");
                throw null;
            }
        } else {
            boolean zB3 = abstractC5019a.B();
            while (true) {
                boolean zC = abstractC5019a.c();
                C5039v c5039v = this.f59313j;
                if (zC) {
                    gk.i iVar3 = this.f59312h;
                    boolean z13 = iVar3.f58923c;
                    int i18 = i12;
                    String strM = z13 ? abstractC5019a.m() : abstractC5019a.e();
                    abstractC5019a.h(c11);
                    int iA = B.a(descriptor, abstractC5005c, strM);
                    if (iA != -3) {
                        if (iVar3.f58927g) {
                            boolean zI = descriptor.i(iA);
                            p088dk.e eVarG = descriptor.g(iA);
                            if (zI && !eVarG.b() && abstractC5019a.C(z11)) {
                                z10 = z11;
                            } else {
                                z10 = z11;
                                if (kotlin.jvm.internal.l.c(eVarG.getKind(), dk.i.b.f56975a) && ((!eVarG.b() || !abstractC5019a.C(false)) && (strX = abstractC5019a.x(z13)) != null)) {
                                    int iA2 = B.a(eVarG, abstractC5005c, strX);
                                    boolean z14 = (abstractC5005c.f58900a.f58925e || !eVarG.b()) ? false : z10;
                                    if (iA2 == -3 && (zI || z14)) {
                                        abstractC5019a.j();
                                    }
                                }
                            }
                            zB3 = abstractC5019a.B();
                            z11 = false;
                        }
                        if (c5039v != null) {
                            C4978v c4978v = c5039v.f59374a;
                            if (iA < 64) {
                                c4978v.f58363c |= 1 << iA;
                            } else {
                                int i19 = (iA >>> 6) - 1;
                                long[] jArr = c4978v.f58364d;
                                jArr[i19] = jArr[i19] | (1 << (iA & 63));
                            }
                        }
                        i12 = iA;
                    } else {
                        z10 = z11;
                        zB3 = false;
                    }
                    if (z11) {
                        if (!B.c(descriptor, abstractC5005c)) {
                            a aVar = this.f59311g;
                            if (aVar == null || !kotlin.jvm.internal.l.c(aVar.f59314a, strM)) {
                                int i20 = c12.f59267c;
                                int[] iArr2 = c12.f59266b;
                                if (iArr2[i20] == -2) {
                                    iArr2[i20] = i18;
                                    c12.f59267c = i20 - 1;
                                }
                                int i21 = c12.f59267c;
                                if (i21 != i18) {
                                    c12.f59267c = i21 + i18;
                                }
                                int iS = Gj.A.S(abstractC5019a.A(0, abstractC5019a.f59330a), strM, 0, 6);
                                StringBuilder sbC = J3.G.c("Encountered an unknown key '", iS, strM, "' at offset ", " at path: ");
                                sbC.append(c12.a());
                                sbC.append("\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: ");
                                sbC.append((Object) O1.q.o(iS, abstractC5019a.t()));
                                throw new C5038u(sbC.toString());
                            }
                            aVar.f59314a = null;
                        }
                        ArrayList arrayList = new ArrayList();
                        byte bW = abstractC5019a.w();
                        if (bW == 8 || bW == 6) {
                            while (true) {
                                byte bW2 = abstractC5019a.w();
                                if (bW2 != z10) {
                                    if (bW2 != 8) {
                                        if (bW2 == 6) {
                                            c10 = 6;
                                        } else {
                                            if (bW2 == 9) {
                                                if (((Number) p042bi.v.l0(arrayList)).byteValue() != 8) {
                                                    throw O1.q.e("found ] instead of } at path: " + c12, abstractC5019a.t(), abstractC5019a.f59330a);
                                                }
                                                p042bi.s.M(arrayList);
                                            } else if (bW2 == 7) {
                                                if (((Number) p042bi.v.l0(arrayList)).byteValue() != 6) {
                                                    throw O1.q.e("found } instead of ] at path: " + c12, abstractC5019a.t(), abstractC5019a.f59330a);
                                                }
                                                p042bi.s.M(arrayList);
                                            } else if (bW2 == 10) {
                                                AbstractC5019a.r(abstractC5019a, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                                throw null;
                                            }
                                            c10 = 6;
                                        }
                                        abstractC5019a.f();
                                        if (arrayList.size() == 0) {
                                            break;
                                        }
                                    } else {
                                        c10 = 6;
                                    }
                                    arrayList.add(Byte.valueOf(bW2));
                                    abstractC5019a.f();
                                    if (arrayList.size() == 0) {
                                        break;
                                        break;
                                    }
                                } else if (z13) {
                                    abstractC5019a.l();
                                } else {
                                    abstractC5019a.e();
                                }
                                z10 = true;
                            }
                        } else {
                            abstractC5019a.l();
                            c10 = 6;
                        }
                        zB3 = abstractC5019a.B();
                        z11 = true;
                        i12 = -1;
                    } else {
                        z11 = true;
                        i12 = -1;
                    }
                    c11 = ':';
                } else if (!zB3) {
                    if (c5039v == null) {
                        i12 = -1;
                        break;
                    }
                    C4978v c4978v2 = c5039v.f59374a;
                    p088dk.e eVar = c4978v2.f58361a;
                    int iD = eVar.d();
                    while (true) {
                        long j10 = c4978v2.f58363c;
                        long j11 = -1;
                        C5039v.a aVar2 = c4978v2.f58362b;
                        if (j10 == -1) {
                            if (iD <= 64) {
                                i12 = -1;
                                break;
                            }
                            long[] jArr2 = c4978v2.f58364d;
                            int length = jArr2.length;
                            loop3: while (true) {
                                if (i13 >= length) {
                                    i12 = -1;
                                    break;
                                }
                                int i22 = i13 + 1;
                                int i23 = i22 * 64;
                                long j12 = jArr2[i13];
                                while (true) {
                                    if (j12 != j11) {
                                        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j12);
                                        j12 |= 1 << iNumberOfTrailingZeros;
                                        int i24 = iNumberOfTrailingZeros + i23;
                                        if (((Boolean) aVar2.invoke(eVar, Integer.valueOf(i24))).booleanValue()) {
                                            jArr2[i13] = j12;
                                            i12 = i24;
                                            break;
                                        }
                                        j11 = -1;
                                    } else {
                                        jArr2[i13] = j12;
                                        i13 = i22;
                                        j11 = -1;
                                    }
                                }
                            }
                        } else {
                            int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j10);
                            c4978v2.f58363c |= 1 << iNumberOfTrailingZeros2;
                            if (((Boolean) aVar2.invoke(eVar, Integer.valueOf(iNumberOfTrailingZeros2))).booleanValue()) {
                                i12 = iNumberOfTrailingZeros2;
                                break;
                            }
                        }
                    }
                } else {
                    gk.i iVar4 = abstractC5005c.f58900a;
                    O1.q.l(abstractC5019a, "object");
                    throw null;
                }
            }
        }
        if (a0Var != a0.MAP) {
            c12.f59266b[c12.f59267c] = i12;
        }
        return i12;
    }
}
