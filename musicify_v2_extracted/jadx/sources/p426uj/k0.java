package p426uj;

import Bi.s;
import Ei.g0;
import Fi.g;
import Fi.n;
import N5.b0;
import P0.o;
import Si.i;
import java.util.ArrayList;
import java.util.List;
import p484xj.f;
import p524zj.d;
import vj.m;
import wj.k;
import wj.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k0 f77061b = e(g0.f77052a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f77062a;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77063a;

        static {
            int[] iArr = new int[c.values().length];
            f77063a = iArr;
            try {
                iArr[c.OUT_IN_IN_POSITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f77063a[c.IN_IN_OUT_POSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f77063a[c.NO_CONFLICT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Exception {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ c[] $VALUES;
        public static final c IN_IN_OUT_POSITION;
        public static final c NO_CONFLICT;
        public static final c OUT_IN_IN_POSITION;

        static {
            c cVar = new c("NO_CONFLICT", 0);
            NO_CONFLICT = cVar;
            c cVar2 = new c("IN_IN_OUT_POSITION", 1);
            IN_IN_OUT_POSITION = cVar2;
            c cVar3 = new c("OUT_IN_IN_POSITION", 2);
            OUT_IN_IN_POSITION = cVar3;
            $VALUES = new c[]{cVar, cVar2, cVar3};
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    public k0(g0 g0Var) {
        if (g0Var != null) {
            this.f77062a = g0Var;
        } else {
            a(7);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 11:
                case 12:
                case 13:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                case 11:
                case 12:
                case 13:
                    i11 = 2;
                    break;
                default:
                    switch (i10) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            i11 = 2;
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    i11 = 2;
                                    break;
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            i11 = 2;
                                            break;
                                        default:
                                            i11 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            case 3:
                objArr[0] = "first";
                break;
            case 4:
                objArr[0] = "second";
                break;
            case 5:
                objArr[0] = "substitutionContext";
                break;
            case 6:
                objArr[0] = "context";
                break;
            case 7:
            default:
                objArr[0] = "substitution";
                break;
            case 9:
            case 14:
                objArr[0] = "type";
                break;
            case 10:
            case 15:
                objArr[0] = "howThisTypeIsUsed";
                break;
            case 16:
            case 17:
            case 36:
                objArr[0] = "typeProjection";
                break;
            case 18:
            case 28:
                objArr[0] = "originalProjection";
                break;
            case 26:
                objArr[0] = "originalType";
                break;
            case 27:
                objArr[0] = "substituted";
                break;
            case 33:
                objArr[0] = "annotations";
                break;
            case 35:
            case 38:
                objArr[0] = "typeParameterVariance";
                break;
            case 39:
                objArr[0] = "projectionKind";
                break;
        }
        if (i10 == 1) {
            objArr[1] = "replaceWithNonApproximatingSubstitution";
        } else if (i10 == 2) {
            objArr[1] = "replaceWithContravariantApproximatingSubstitution";
        } else if (i10 == 8) {
            objArr[1] = "getSubstitution";
        } else if (i10 == 34) {
            objArr[1] = "filterOutUnsafeVariance";
        } else if (i10 != 37) {
            switch (i10) {
                case 11:
                case 12:
                case 13:
                    objArr[1] = "safeSubstitute";
                    break;
                default:
                    switch (i10) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            objArr[1] = "unsafeSubstitute";
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    objArr[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                                    break;
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            objArr[1] = "combine";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "combine";
        }
        switch (i10) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                break;
            case 3:
            case 4:
                objArr[2] = "createChainedSubstitutor";
                break;
            case 5:
            case 6:
            default:
                objArr[2] = "create";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            case 9:
            case 10:
                objArr[2] = "safeSubstitute";
                break;
            case 14:
            case 15:
            case 16:
                objArr[2] = "substitute";
                break;
            case 17:
                objArr[2] = "substituteWithoutApproximation";
                break;
            case 18:
                objArr[2] = "unsafeSubstitute";
                break;
            case 26:
            case 27:
            case 28:
                objArr[2] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                break;
            case 33:
                objArr[2] = "filterOutUnsafeVariance";
                break;
            case 35:
            case 36:
            case 38:
            case 39:
                objArr[2] = "combine";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    switch (i10) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    break;
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    public static p0 b(p0 p0Var, p0 p0Var2) {
        if (p0Var == null) {
            a(38);
            throw null;
        }
        if (p0Var2 == null) {
            a(39);
            throw null;
        }
        p0 p0Var3 = p0.INVARIANT;
        if (p0Var == p0Var3) {
            if (p0Var2 != null) {
                return p0Var2;
            }
            a(40);
            throw null;
        }
        if (p0Var2 == p0Var3) {
            if (p0Var != null) {
                return p0Var;
            }
            a(41);
            throw null;
        }
        if (p0Var == p0Var2) {
            if (p0Var2 != null) {
                return p0Var2;
            }
            a(42);
            throw null;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + p0Var + "' and projection kind '" + p0Var2 + "' cannot be combined");
    }

    public static c c(p0 p0Var, p0 p0Var2) {
        p0 p0Var3 = p0.IN_VARIANCE;
        if (p0Var == p0Var3 && p0Var2 == p0.OUT_VARIANCE) {
            return c.OUT_IN_IN_POSITION;
        }
        return (p0Var == p0.OUT_VARIANCE && p0Var2 == p0Var3) ? c.IN_IN_OUT_POSITION : c.NO_CONFLICT;
    }

    public static k0 d(AbstractC6333z abstractC6333z) {
        if (abstractC6333z == null) {
            a(6);
            throw null;
        }
        return e(a0.f77035b.a(abstractC6333z.n0(), abstractC6333z.y()));
    }

    public static k0 e(g0 g0Var) {
        if (g0Var != null) {
            return new k0(g0Var);
        }
        a(0);
        throw null;
    }

    public static k0 f(g0 g0Var, g0 g0Var2) {
        if (g0Var == null) {
            a(3);
            throw null;
        }
        if (g0Var2 == null) {
            a(4);
            throw null;
        }
        int i10 = C6325q.f77073d;
        if (g0Var.e()) {
            g0Var = g0Var2;
        } else if (!g0Var2.e()) {
            g0Var = new C6325q(g0Var, g0Var2);
        }
        return e(g0Var);
    }

    public static String i(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th2) {
            if (b0.h(th2)) {
                throw th2;
            }
            return "[Exception while computing toString(): " + th2 + "]";
        }
    }

    public final g0 g() {
        g0 g0Var = this.f77062a;
        if (g0Var != null) {
            return g0Var;
        }
        a(8);
        throw null;
    }

    public final AbstractC6333z h(AbstractC6333z abstractC6333z, p0 p0Var) {
        if (abstractC6333z == null) {
            a(9);
            throw null;
        }
        if (p0Var == null) {
            a(10);
            throw null;
        }
        if (this.f77062a.e()) {
            return abstractC6333z;
        }
        try {
            AbstractC6333z type = k(new f0(abstractC6333z, p0Var), null, 0).getType();
            if (type != null) {
                return type;
            }
            a(12);
            throw null;
        } catch (b e10) {
            return l.c(k.UNABLE_TO_SUBSTITUTE_TYPE, e10.getMessage());
        }
    }

    public final AbstractC6333z j(AbstractC6333z abstractC6333z, p0 p0Var) {
        if (abstractC6333z == null) {
            a(14);
            throw null;
        }
        if (p0Var == null) {
            a(15);
            throw null;
        }
        d0 f0Var = new f0(g().f(abstractC6333z, p0Var), p0Var);
        g0 g0Var = this.f77062a;
        if (!g0Var.e()) {
            try {
                f0Var = k(f0Var, null, 0);
            } catch (b unused) {
                f0Var = null;
            }
        }
        if (g0Var.a() || g0Var.b()) {
            boolean zB = g0Var.b();
            if (f0Var == null) {
                f0Var = null;
            } else if (!f0Var.b()) {
                AbstractC6333z type = f0Var.getType();
                kotlin.jvm.internal.l.f(type, "getType(...)");
                if (m0.c(type, p524zj.b.f87583a, null)) {
                    p0 p0VarC = f0Var.c();
                    kotlin.jvm.internal.l.f(p0VarC, "getProjectionKind(...)");
                    if (p0VarC == p0.OUT_VARIANCE) {
                        f0Var = new f0(p524zj.c.a(type).f87582b, p0VarC);
                    } else if (zB) {
                        f0Var = new f0(p524zj.c.a(type).f87581a, p0VarC);
                    } else {
                        k0 k0VarE = e(new d());
                        if (!k0VarE.f77062a.e()) {
                            try {
                                f0Var = k0VarE.k(f0Var, null, 0);
                            } catch (b unused2) {
                                f0Var = null;
                            }
                        }
                    }
                }
            }
        }
        if (f0Var == null) {
            return null;
        }
        return f0Var.getType();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:104:0x0201  */
    /* JADX WARN: Code duplicated, block: B:107:0x0217  */
    /* JADX WARN: Code duplicated, block: B:109:0x021f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0222  */
    /* JADX WARN: Code duplicated, block: B:112:0x0225  */
    /* JADX WARN: Code duplicated, block: B:113:0x0228  */
    /* JADX WARN: Code duplicated, block: B:115:0x022b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0248  */
    /* JADX WARN: Code duplicated, block: B:126:0x026b  */
    /* JADX WARN: Code duplicated, block: B:138:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:140:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:144:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:159:0x02bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0130  */
    /* JADX WARN: Code duplicated, block: B:63:0x0140  */
    /* JADX WARN: Code duplicated, block: B:65:0x0150  */
    /* JADX WARN: Code duplicated, block: B:67:0x015a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x015d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0171  */
    /* JADX WARN: Code duplicated, block: B:75:0x0181  */
    /* JADX WARN: Code duplicated, block: B:76:0x0184  */
    /* JADX WARN: Code duplicated, block: B:81:0x018e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0195 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0198  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final d0 k(d0 d0Var, g0 g0Var, int i10) throws b {
        AbstractC6333z type;
        p0 p0VarC;
        o0 o0VarK0;
        C6309a c6309a;
        H h3;
        List<g0> parameters;
        List<d0> newArguments;
        ArrayList arrayList;
        boolean z10;
        AbstractC6333z abstractC6333zC;
        g0 g0Var2;
        d0 d0Var2;
        d0 d0VarK;
        int i11;
        k0 k0Var;
        c cVarC;
        f fVarK0;
        InterfaceC6320l interfaceC6320l;
        AbstractC6333z abstractC6333zH;
        g gVarC;
        int i12;
        AbstractC6333z abstractC6333zJ = null;
        if (d0Var == null) {
            a(18);
            throw null;
        }
        g0 g0Var3 = this.f77062a;
        if (i10 > 100) {
            throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + i(d0Var) + "; substitution: " + i(g0Var3));
        }
        if (!d0Var.b()) {
            AbstractC6333z type2 = d0Var.getType();
            if (type2 instanceof n0) {
                n0 n0Var = (n0) type2;
                o0 origin = n0Var.getOrigin();
                AbstractC6333z abstractC6333zT = n0Var.t();
                d0 d0VarK2 = k(new f0(origin, d0Var.c()), g0Var, i10 + 1);
                return d0VarK2.b() ? d0VarK2 : new f0(o.p(d0VarK2.getType().K0(), j(abstractC6333zT, d0Var.c())), d0VarK2.c());
            }
            if (!C6326s.a(type2) && !(type2.K0() instanceof i)) {
                d0 d0VarD = g0Var3.d(type2);
                if (d0VarD == null) {
                    d0VarD = null;
                } else if (type2.getAnnotations().c0(s.a.f1545y)) {
                    Y yN0 = d0VarD.getType().n0();
                    if (yN0 instanceof m) {
                        d0 d0Var3 = ((m) yN0).f77917a;
                        p0 p0VarC2 = d0Var3.c();
                        c cVarC2 = c(d0Var.c(), p0VarC2);
                        c cVar = c.OUT_IN_IN_POSITION;
                        if (cVarC2 == cVar) {
                            d0VarD = new f0(d0Var3.getType());
                        } else if (g0Var != null && c(g0Var.B(), p0VarC2) == cVar) {
                            d0VarD = new f0(d0Var3.getType());
                        }
                    }
                }
                p0 p0VarC3 = d0Var.c();
                if (d0VarD == null && L0.a.n(type2)) {
                    f fVarK1 = type2.K0();
                    InterfaceC6320l interfaceC6320l2 = fVarK1 instanceof InterfaceC6320l ? (InterfaceC6320l) fVarK1 : null;
                    if (!(interfaceC6320l2 != null ? interfaceC6320l2.u() : false)) {
                        AbstractC6327t abstractC6327t = (AbstractC6327t) type2.K0();
                        H h10 = abstractC6327t.f77077b;
                        int i13 = i10 + 1;
                        d0 d0VarK3 = k(new f0(h10, p0VarC3), g0Var, i13);
                        H h11 = abstractC6327t.f77078c;
                        d0 d0VarK4 = k(new f0(h11, p0VarC3), g0Var, i13);
                        p0 p0VarC4 = d0VarK3.c();
                        if (d0VarK3.getType() != h10 || d0VarK4.getType() != h11) {
                            return new f0(C.a(i0.a(d0VarK3.getType()), i0.a(d0VarK4.getType())), p0VarC4);
                        }
                    } else if (!Bi.m.F(type2)) {
                        if (d0VarD != null) {
                            cVarC = c(p0VarC3, d0VarD.c());
                            if (!(type2.n0() instanceof p170hj.b)) {
                                i12 = a.f77063a[cVarC.ordinal()];
                                if (i12 != 1) {
                                    throw new b("Out-projection in in-position");
                                }
                                if (i12 == 2) {
                                    return new f0(type2.n0().j().p(), p0.OUT_VARIANCE);
                                }
                            }
                            fVarK0 = type2.K0();
                            if (fVarK0 instanceof InterfaceC6320l) {
                                interfaceC6320l = (InterfaceC6320l) fVarK0;
                            } else {
                                interfaceC6320l = null;
                            }
                            if (interfaceC6320l != null) {
                                interfaceC6320l = null;
                            } else {
                                interfaceC6320l = null;
                            }
                            if (d0VarD.b()) {
                                return d0VarD;
                            }
                            if (interfaceC6320l != null) {
                                abstractC6333zH = interfaceC6320l.o(d0VarD.getType());
                            } else {
                                abstractC6333zH = m0.h(d0VarD.getType(), type2.I0());
                            }
                            if (!type2.getAnnotations().isEmpty()) {
                                gVarC = g0Var3.c(type2.getAnnotations());
                                if (gVarC != null) {
                                    a(33);
                                    throw null;
                                }
                                if (gVarC.c0(s.a.f1545y)) {
                                    gVarC = new Fi.o(gVarC, new j0());
                                }
                                abstractC6333zH = D1.c.u(abstractC6333zH, new n(abstractC6333zH.getAnnotations(), gVarC));
                            }
                            if (cVarC == c.NO_CONFLICT) {
                                p0VarC3 = b(p0VarC3, d0VarD.c());
                            }
                            return new f0(abstractC6333zH, p0VarC3);
                        }
                        type = d0Var.getType();
                        p0VarC = d0Var.c();
                        if (!(type.n0().d() instanceof g0)) {
                            o0VarK0 = type.K0();
                            if (o0VarK0 instanceof C6309a) {
                                c6309a = (C6309a) o0VarK0;
                            } else {
                                c6309a = null;
                            }
                            if (c6309a != null) {
                                h3 = c6309a.f77034c;
                            } else {
                                h3 = null;
                            }
                            if (h3 != null) {
                                if (g0Var3 instanceof C6330w) {
                                    k0Var = this;
                                } else {
                                    k0Var = this;
                                }
                                abstractC6333zJ = k0Var.j(h3, p0.INVARIANT);
                            }
                            parameters = type.n0().getParameters();
                            newArguments = type.y();
                            arrayList = new ArrayList(parameters.size());
                            z10 = false;
                            for (int i14 = 0; i14 < parameters.size(); i14++) {
                                g0Var2 = parameters.get(i14);
                                d0Var2 = newArguments.get(i14);
                                d0VarK = k(d0Var2, g0Var2, i10 + 1);
                                i11 = a.f77063a[c(g0Var2.B(), d0VarK.c()).ordinal()];
                                if (i11 != 1) {
                                    d0VarK = m0.j(g0Var2);
                                } else {
                                    d0VarK = m0.j(g0Var2);
                                }
                                if (d0VarK != d0Var2) {
                                    z10 = true;
                                }
                                arrayList.add(d0VarK);
                            }
                            if (z10) {
                                newArguments = arrayList;
                            }
                            g newAnnotations = g0Var3.c(type.getAnnotations());
                            kotlin.jvm.internal.l.g(newArguments, "newArguments");
                            kotlin.jvm.internal.l.g(newAnnotations, "newAnnotations");
                            abstractC6333zC = i0.c(type, newArguments, newAnnotations, 4);
                            if (abstractC6333zC instanceof H) {
                                abstractC6333zC = L.c((H) abstractC6333zC, (H) abstractC6333zJ);
                            }
                            return new f0(abstractC6333zC, p0VarC);
                        }
                    }
                } else if (!Bi.m.F(type2) && !p133g1.c.l(type2)) {
                    if (d0VarD != null) {
                        cVarC = c(p0VarC3, d0VarD.c());
                        if (!(type2.n0() instanceof p170hj.b)) {
                            i12 = a.f77063a[cVarC.ordinal()];
                            if (i12 != 1) {
                                throw new b("Out-projection in in-position");
                            }
                            if (i12 == 2) {
                                return new f0(type2.n0().j().p(), p0.OUT_VARIANCE);
                            }
                        }
                        fVarK0 = type2.K0();
                        if (fVarK0 instanceof InterfaceC6320l) {
                            interfaceC6320l = (InterfaceC6320l) fVarK0;
                        } else {
                            interfaceC6320l = null;
                        }
                        if (interfaceC6320l != null || !interfaceC6320l.u()) {
                            interfaceC6320l = null;
                        }
                        if (d0VarD.b()) {
                            return d0VarD;
                        }
                        if (interfaceC6320l != null) {
                            abstractC6333zH = interfaceC6320l.o(d0VarD.getType());
                        } else {
                            abstractC6333zH = m0.h(d0VarD.getType(), type2.I0());
                        }
                        if (!type2.getAnnotations().isEmpty()) {
                            gVarC = g0Var3.c(type2.getAnnotations());
                            if (gVarC != null) {
                                a(33);
                                throw null;
                            }
                            if (gVarC.c0(s.a.f1545y)) {
                                gVarC = new Fi.o(gVarC, new j0());
                            }
                            abstractC6333zH = D1.c.u(abstractC6333zH, new n(abstractC6333zH.getAnnotations(), gVarC));
                        }
                        if (cVarC == c.NO_CONFLICT) {
                            p0VarC3 = b(p0VarC3, d0VarD.c());
                        }
                        return new f0(abstractC6333zH, p0VarC3);
                    }
                    type = d0Var.getType();
                    p0VarC = d0Var.c();
                    if (!(type.n0().d() instanceof g0)) {
                        o0VarK0 = type.K0();
                        if (o0VarK0 instanceof C6309a) {
                            c6309a = (C6309a) o0VarK0;
                        } else {
                            c6309a = null;
                        }
                        if (c6309a != null) {
                            h3 = c6309a.f77034c;
                        } else {
                            h3 = null;
                        }
                        if (h3 != null) {
                            if ((g0Var3 instanceof C6330w) || !g0Var3.b()) {
                                k0Var = this;
                            } else {
                                C6330w c6330w = (C6330w) g0Var3;
                                k0Var = new k0(new C6330w(c6330w.f77081b, c6330w.f77082c, false));
                            }
                            abstractC6333zJ = k0Var.j(h3, p0.INVARIANT);
                        }
                        parameters = type.n0().getParameters();
                        newArguments = type.y();
                        arrayList = new ArrayList(parameters.size());
                        z10 = false;
                        while (i14 < parameters.size()) {
                            g0Var2 = parameters.get(i14);
                            d0Var2 = newArguments.get(i14);
                            d0VarK = k(d0Var2, g0Var2, i10 + 1);
                            i11 = a.f77063a[c(g0Var2.B(), d0VarK.c()).ordinal()];
                            if (i11 != 1 || i11 == 2) {
                                d0VarK = m0.j(g0Var2);
                            } else if (i11 == 3) {
                                p0 p0VarB = g0Var2.B();
                                p0 p0Var = p0.INVARIANT;
                                if (p0VarB != p0Var && !d0VarK.b()) {
                                    d0VarK = new f0(d0VarK.getType(), p0Var);
                                }
                            }
                            if (d0VarK != d0Var2) {
                                z10 = true;
                            }
                            arrayList.add(d0VarK);
                        }
                        if (z10) {
                            newArguments = arrayList;
                        }
                        g newAnnotations2 = g0Var3.c(type.getAnnotations());
                        kotlin.jvm.internal.l.g(newArguments, "newArguments");
                        kotlin.jvm.internal.l.g(newAnnotations2, "newAnnotations");
                        abstractC6333zC = i0.c(type, newArguments, newAnnotations2, 4);
                        if ((abstractC6333zC instanceof H) && (abstractC6333zJ instanceof H)) {
                            abstractC6333zC = L.c((H) abstractC6333zC, (H) abstractC6333zJ);
                        }
                        return new f0(abstractC6333zC, p0VarC);
                    }
                }
            }
        }
        return d0Var;
    }
}
