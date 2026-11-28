package p903uj;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p040Bi.C0428s;
import p067D1.C0748c;
import p1002zj.C25945b;
import p1002zj.C25946c;
import p1002zj.C25947d;
import p106Ei.InterfaceC1143g0;
import p127Fi.C1448n;
import p127Fi.C1449o;
import p127Fi.InterfaceC1441g;
import p234L0.C3408a;
import p279N5.C3874b0;
import p315P0.C4569o;
import p395Si.C6216i;
import p649g1.C18623c;
import p680hj.InterfaceC18965b;
import p918vj.C23849m;
import p938wj.C24724l;
import p938wj.EnumC24723k;
import p960xj.InterfaceC25195f;

/* JADX INFO: renamed from: uj.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23586k0 {

    /* JADX INFO: renamed from: b */
    public static final C23586k0 f78817b = m29936e(AbstractC23578g0.f78808a);

    /* JADX INFO: renamed from: a */
    public final AbstractC23578g0 f78818a;

    /* JADX INFO: renamed from: uj.k0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f78819a;

        static {
            int[] iArr = new int[c.values().length];
            f78819a = iArr;
            try {
                iArr[c.OUT_IN_IN_POSITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f78819a[c.IN_IN_OUT_POSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f78819a[c.NO_CONFLICT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: uj.k0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Exception {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: uj.k0$c */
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

    public C23586k0(AbstractC23578g0 abstractC23578g0) {
        if (abstractC23578g0 != null) {
            this.f78818a = abstractC23578g0;
        } else {
            m29932a(7);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m29932a(int i10) {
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

    /* JADX INFO: renamed from: b */
    public static EnumC23596p0 m29933b(EnumC23596p0 enumC23596p0, EnumC23596p0 enumC23596p1) {
        if (enumC23596p0 == null) {
            m29932a(38);
            throw null;
        }
        if (enumC23596p1 == null) {
            m29932a(39);
            throw null;
        }
        EnumC23596p0 enumC23596p2 = EnumC23596p0.INVARIANT;
        if (enumC23596p0 == enumC23596p2) {
            if (enumC23596p1 != null) {
                return enumC23596p1;
            }
            m29932a(40);
            throw null;
        }
        if (enumC23596p1 == enumC23596p2) {
            if (enumC23596p0 != null) {
                return enumC23596p0;
            }
            m29932a(41);
            throw null;
        }
        if (enumC23596p0 == enumC23596p1) {
            if (enumC23596p1 != null) {
                return enumC23596p1;
            }
            m29932a(42);
            throw null;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + enumC23596p0 + "' and projection kind '" + enumC23596p1 + "' cannot be combined");
    }

    /* JADX INFO: renamed from: c */
    public static c m29934c(EnumC23596p0 enumC23596p0, EnumC23596p0 enumC23596p1) {
        EnumC23596p0 enumC23596p2 = EnumC23596p0.IN_VARIANCE;
        if (enumC23596p0 == enumC23596p2 && enumC23596p1 == EnumC23596p0.OUT_VARIANCE) {
            return c.OUT_IN_IN_POSITION;
        }
        return (enumC23596p0 == EnumC23596p0.OUT_VARIANCE && enumC23596p1 == enumC23596p2) ? c.IN_IN_OUT_POSITION : c.NO_CONFLICT;
    }

    /* JADX INFO: renamed from: d */
    public static C23586k0 m29935d(AbstractC23607z abstractC23607z) {
        if (abstractC23607z == null) {
            m29932a(6);
            throw null;
        }
        return m29936e(AbstractC23566a0.f78791b.m29905a(abstractC23607z.mo25157n0(), abstractC23607z.mo25158y()));
    }

    /* JADX INFO: renamed from: e */
    public static C23586k0 m29936e(AbstractC23578g0 abstractC23578g0) {
        if (abstractC23578g0 != null) {
            return new C23586k0(abstractC23578g0);
        }
        m29932a(0);
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public static C23586k0 m29937f(AbstractC23578g0 abstractC23578g0, AbstractC23578g0 abstractC23578g1) {
        if (abstractC23578g0 == null) {
            m29932a(3);
            throw null;
        }
        if (abstractC23578g1 == null) {
            m29932a(4);
            throw null;
        }
        int i10 = C23597q.f78829d;
        if (abstractC23578g0.mo25163e()) {
            abstractC23578g0 = abstractC23578g1;
        } else if (!abstractC23578g1.mo25163e()) {
            abstractC23578g0 = new C23597q(abstractC23578g0, abstractC23578g1);
        }
        return m29936e(abstractC23578g0);
    }

    /* JADX INFO: renamed from: i */
    public static String m29938i(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th2) {
            if (C3874b0.m5963h(th2)) {
                throw th2;
            }
            return "[Exception while computing toString(): " + th2 + "]";
        }
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC23578g0 m29939g() {
        AbstractC23578g0 abstractC23578g0 = this.f78818a;
        if (abstractC23578g0 != null) {
            return abstractC23578g0;
        }
        m29932a(8);
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC23607z m29940h(AbstractC23607z abstractC23607z, EnumC23596p0 enumC23596p0) {
        if (abstractC23607z == null) {
            m29932a(9);
            throw null;
        }
        if (enumC23596p0 == null) {
            m29932a(10);
            throw null;
        }
        if (this.f78818a.mo25163e()) {
            return abstractC23607z;
        }
        try {
            AbstractC23607z type = m29942k(new C23576f0(abstractC23607z, enumC23596p0), null, 0).getType();
            if (type != null) {
                return type;
            }
            m29932a(12);
            throw null;
        } catch (b e10) {
            return C24724l.m30716c(EnumC24723k.UNABLE_TO_SUBSTITUTE_TYPE, e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: j */
    public final AbstractC23607z m29941j(AbstractC23607z abstractC23607z, EnumC23596p0 enumC23596p0) {
        if (abstractC23607z == null) {
            m29932a(14);
            throw null;
        }
        if (enumC23596p0 == null) {
            m29932a(15);
            throw null;
        }
        InterfaceC23572d0 c23576f0 = new C23576f0(m29939g().mo25164f(abstractC23607z, enumC23596p0), enumC23596p0);
        AbstractC23578g0 abstractC23578g0 = this.f78818a;
        if (!abstractC23578g0.mo25163e()) {
            try {
                c23576f0 = m29942k(c23576f0, null, 0);
            } catch (b unused) {
                c23576f0 = null;
            }
        }
        if (abstractC23578g0.mo25160a() || abstractC23578g0.mo25161b()) {
            boolean zMo25161b = abstractC23578g0.mo25161b();
            if (c23576f0 == null) {
                c23576f0 = null;
            } else if (!c23576f0.mo29882b()) {
                AbstractC23607z type = c23576f0.getType();
                C19981l.m26524f(type, "getType(...)");
                if (C23590m0.m29945c(type, C25945b.f89534a, null)) {
                    EnumC23596p0 enumC23596p0Mo29883c = c23576f0.mo29883c();
                    C19981l.m26524f(enumC23596p0Mo29883c, "getProjectionKind(...)");
                    if (enumC23596p0Mo29883c == EnumC23596p0.OUT_VARIANCE) {
                        c23576f0 = new C23576f0(C25946c.m32306a(type).f89533b, enumC23596p0Mo29883c);
                    } else if (zMo25161b) {
                        c23576f0 = new C23576f0(C25946c.m32306a(type).f89532a, enumC23596p0Mo29883c);
                    } else {
                        C23586k0 c23586k0M29936e = m29936e(new C25947d());
                        if (!c23586k0M29936e.f78818a.mo25163e()) {
                            try {
                                c23576f0 = c23586k0M29936e.m29942k(c23576f0, null, 0);
                            } catch (b unused2) {
                                c23576f0 = null;
                            }
                        }
                    }
                }
            }
        }
        if (c23576f0 == null) {
            return null;
        }
        return c23576f0.getType();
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
    /* JADX INFO: renamed from: k */
    public final InterfaceC23572d0 m29942k(InterfaceC23572d0 interfaceC23572d0, InterfaceC1143g0 interfaceC1143g0, int i10) throws b {
        AbstractC23607z type;
        EnumC23596p0 enumC23596p0Mo29883c;
        AbstractC23594o0 abstractC23594o0Mo29958K0;
        C23565a c23565a;
        AbstractC23547H abstractC23547H;
        List<InterfaceC1143g0> parameters;
        List<InterfaceC23572d0> newArguments;
        ArrayList arrayList;
        boolean z10;
        AbstractC23607z abstractC23607zM29929c;
        InterfaceC1143g0 interfaceC1143g1;
        InterfaceC23572d0 interfaceC23572d1;
        InterfaceC23572d0 interfaceC23572d0M29942k;
        int i11;
        C23586k0 c23586k0;
        c cVarM29934c;
        InterfaceC25195f interfaceC25195fMo29958K0;
        InterfaceC23587l interfaceC23587l;
        AbstractC23607z abstractC23607zM29950h;
        InterfaceC1441g interfaceC1441gMo25162c;
        int i12;
        AbstractC23607z abstractC23607zM29941j = null;
        if (interfaceC23572d0 == null) {
            m29932a(18);
            throw null;
        }
        AbstractC23578g0 abstractC23578g0 = this.f78818a;
        if (i10 > 100) {
            throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + m29938i(interfaceC23572d0) + "; substitution: " + m29938i(abstractC23578g0));
        }
        if (!interfaceC23572d0.mo29882b()) {
            AbstractC23607z type2 = interfaceC23572d0.getType();
            if (type2 instanceof InterfaceC23592n0) {
                InterfaceC23592n0 interfaceC23592n0 = (InterfaceC23592n0) type2;
                AbstractC23594o0 origin = interfaceC23592n0.getOrigin();
                AbstractC23607z abstractC23607zMo29877t = interfaceC23592n0.mo29877t();
                InterfaceC23572d0 interfaceC23572d0M29942k2 = m29942k(new C23576f0(origin, interfaceC23572d0.mo29883c()), interfaceC1143g0, i10 + 1);
                return interfaceC23572d0M29942k2.mo29882b() ? interfaceC23572d0M29942k2 : new C23576f0(C4569o.m6875p(interfaceC23572d0M29942k2.getType().mo29958K0(), m29941j(abstractC23607zMo29877t, interfaceC23572d0.mo29883c())), interfaceC23572d0M29942k2.mo29883c());
            }
            if (!C23600s.m29960a(type2) && !(type2.mo29958K0() instanceof C6216i)) {
                InterfaceC23572d0 interfaceC23572d0Mo8487d = abstractC23578g0.mo8487d(type2);
                if (interfaceC23572d0Mo8487d == null) {
                    interfaceC23572d0Mo8487d = null;
                } else if (type2.getAnnotations().mo2478c0(C0428s.a.f1536y)) {
                    InterfaceC23563Y interfaceC23563YMo25157n0 = interfaceC23572d0Mo8487d.getType().mo25157n0();
                    if (interfaceC23563YMo25157n0 instanceof C23849m) {
                        InterfaceC23572d0 interfaceC23572d2 = ((C23849m) interfaceC23563YMo25157n0).f79682a;
                        EnumC23596p0 enumC23596p0Mo29883c2 = interfaceC23572d2.mo29883c();
                        c cVarM29934c2 = m29934c(interfaceC23572d0.mo29883c(), enumC23596p0Mo29883c2);
                        c cVar = c.OUT_IN_IN_POSITION;
                        if (cVarM29934c2 == cVar) {
                            interfaceC23572d0Mo8487d = new C23576f0(interfaceC23572d2.getType());
                        } else if (interfaceC1143g0 != null && m29934c(interfaceC1143g0.mo1861B(), enumC23596p0Mo29883c2) == cVar) {
                            interfaceC23572d0Mo8487d = new C23576f0(interfaceC23572d2.getType());
                        }
                    }
                }
                EnumC23596p0 enumC23596p0Mo29883c3 = interfaceC23572d0.mo29883c();
                if (interfaceC23572d0Mo8487d == null && C3408a.m5309n(type2)) {
                    InterfaceC25195f interfaceC25195fMo29958K1 = type2.mo29958K0();
                    InterfaceC23587l interfaceC23587l2 = interfaceC25195fMo29958K1 instanceof InterfaceC23587l ? (InterfaceC23587l) interfaceC25195fMo29958K1 : null;
                    if (!(interfaceC23587l2 != null ? interfaceC23587l2.mo9725u() : false)) {
                        AbstractC23601t abstractC23601t = (AbstractC23601t) type2.mo29958K0();
                        AbstractC23547H abstractC23547H2 = abstractC23601t.f78833b;
                        int i13 = i10 + 1;
                        InterfaceC23572d0 interfaceC23572d0M29942k3 = m29942k(new C23576f0(abstractC23547H2, enumC23596p0Mo29883c3), interfaceC1143g0, i13);
                        AbstractC23547H abstractC23547H3 = abstractC23601t.f78834c;
                        InterfaceC23572d0 interfaceC23572d0M29942k4 = m29942k(new C23576f0(abstractC23547H3, enumC23596p0Mo29883c3), interfaceC1143g0, i13);
                        EnumC23596p0 enumC23596p0Mo29883c4 = interfaceC23572d0M29942k3.mo29883c();
                        if (interfaceC23572d0M29942k3.getType() != abstractC23547H2 || interfaceC23572d0M29942k4.getType() != abstractC23547H3) {
                            return new C23576f0(C23542C.m29868a(C23582i0.m29927a(interfaceC23572d0M29942k3.getType()), C23582i0.m29927a(interfaceC23572d0M29942k4.getType())), enumC23596p0Mo29883c4);
                        }
                    } else if (!AbstractC0422m.m759F(type2)) {
                        if (interfaceC23572d0Mo8487d != null) {
                            cVarM29934c = m29934c(enumC23596p0Mo29883c3, interfaceC23572d0Mo8487d.mo29883c());
                            if (!(type2.mo25157n0() instanceof InterfaceC18965b)) {
                                i12 = a.f78819a[cVarM29934c.ordinal()];
                                if (i12 != 1) {
                                    throw new b("Out-projection in in-position");
                                }
                                if (i12 == 2) {
                                    return new C23576f0(type2.mo25157n0().mo3338j().m784p(), EnumC23596p0.OUT_VARIANCE);
                                }
                            }
                            interfaceC25195fMo29958K0 = type2.mo29958K0();
                            if (interfaceC25195fMo29958K0 instanceof InterfaceC23587l) {
                                interfaceC23587l = (InterfaceC23587l) interfaceC25195fMo29958K0;
                            } else {
                                interfaceC23587l = null;
                            }
                            if (interfaceC23587l != null) {
                                interfaceC23587l = null;
                            } else {
                                interfaceC23587l = null;
                            }
                            if (interfaceC23572d0Mo8487d.mo29882b()) {
                                return interfaceC23572d0Mo8487d;
                            }
                            if (interfaceC23587l != null) {
                                abstractC23607zM29950h = interfaceC23587l.mo9724o(interfaceC23572d0Mo8487d.getType());
                            } else {
                                abstractC23607zM29950h = C23590m0.m29950h(interfaceC23572d0Mo8487d.getType(), type2.mo9719I0());
                            }
                            if (!type2.getAnnotations().isEmpty()) {
                                interfaceC1441gMo25162c = abstractC23578g0.mo25162c(type2.getAnnotations());
                                if (interfaceC1441gMo25162c != null) {
                                    m29932a(33);
                                    throw null;
                                }
                                if (interfaceC1441gMo25162c.mo2478c0(C0428s.a.f1536y)) {
                                    interfaceC1441gMo25162c = new C1449o(interfaceC1441gMo25162c, new C23584j0());
                                }
                                abstractC23607zM29950h = C0748c.m1380u(abstractC23607zM29950h, new C1448n(abstractC23607zM29950h.getAnnotations(), interfaceC1441gMo25162c));
                            }
                            if (cVarM29934c == c.NO_CONFLICT) {
                                enumC23596p0Mo29883c3 = m29933b(enumC23596p0Mo29883c3, interfaceC23572d0Mo8487d.mo29883c());
                            }
                            return new C23576f0(abstractC23607zM29950h, enumC23596p0Mo29883c3);
                        }
                        type = interfaceC23572d0.getType();
                        enumC23596p0Mo29883c = interfaceC23572d0.mo29883c();
                        if (!(type.mo25157n0().mo1235d() instanceof InterfaceC1143g0)) {
                            abstractC23594o0Mo29958K0 = type.mo29958K0();
                            if (abstractC23594o0Mo29958K0 instanceof C23565a) {
                                c23565a = (C23565a) abstractC23594o0Mo29958K0;
                            } else {
                                c23565a = null;
                            }
                            if (c23565a != null) {
                                abstractC23547H = c23565a.f78790c;
                            } else {
                                abstractC23547H = null;
                            }
                            if (abstractC23547H != null) {
                                if (abstractC23578g0 instanceof C23604w) {
                                    c23586k0 = this;
                                } else {
                                    c23586k0 = this;
                                }
                                abstractC23607zM29941j = c23586k0.m29941j(abstractC23547H, EnumC23596p0.INVARIANT);
                            }
                            parameters = type.mo25157n0().getParameters();
                            newArguments = type.mo25158y();
                            arrayList = new ArrayList(parameters.size());
                            z10 = false;
                            for (int i14 = 0; i14 < parameters.size(); i14++) {
                                interfaceC1143g1 = parameters.get(i14);
                                interfaceC23572d1 = newArguments.get(i14);
                                interfaceC23572d0M29942k = m29942k(interfaceC23572d1, interfaceC1143g1, i10 + 1);
                                i11 = a.f78819a[m29934c(interfaceC1143g1.mo1861B(), interfaceC23572d0M29942k.mo29883c()).ordinal()];
                                if (i11 != 1) {
                                    interfaceC23572d0M29942k = C23590m0.m29952j(interfaceC1143g1);
                                } else {
                                    interfaceC23572d0M29942k = C23590m0.m29952j(interfaceC1143g1);
                                }
                                if (interfaceC23572d0M29942k != interfaceC23572d1) {
                                    z10 = true;
                                }
                                arrayList.add(interfaceC23572d0M29942k);
                            }
                            if (z10) {
                                newArguments = arrayList;
                            }
                            InterfaceC1441g newAnnotations = abstractC23578g0.mo25162c(type.getAnnotations());
                            C19981l.m26525g(newArguments, "newArguments");
                            C19981l.m26525g(newAnnotations, "newAnnotations");
                            abstractC23607zM29929c = C23582i0.m29929c(type, newArguments, newAnnotations, 4);
                            if (abstractC23607zM29929c instanceof AbstractC23547H) {
                                abstractC23607zM29929c = C23551L.m29880c((AbstractC23547H) abstractC23607zM29929c, (AbstractC23547H) abstractC23607zM29941j);
                            }
                            return new C23576f0(abstractC23607zM29929c, enumC23596p0Mo29883c);
                        }
                    }
                } else if (!AbstractC0422m.m759F(type2) && !C18623c.m24757l(type2)) {
                    if (interfaceC23572d0Mo8487d != null) {
                        cVarM29934c = m29934c(enumC23596p0Mo29883c3, interfaceC23572d0Mo8487d.mo29883c());
                        if (!(type2.mo25157n0() instanceof InterfaceC18965b)) {
                            i12 = a.f78819a[cVarM29934c.ordinal()];
                            if (i12 != 1) {
                                throw new b("Out-projection in in-position");
                            }
                            if (i12 == 2) {
                                return new C23576f0(type2.mo25157n0().mo3338j().m784p(), EnumC23596p0.OUT_VARIANCE);
                            }
                        }
                        interfaceC25195fMo29958K0 = type2.mo29958K0();
                        if (interfaceC25195fMo29958K0 instanceof InterfaceC23587l) {
                            interfaceC23587l = (InterfaceC23587l) interfaceC25195fMo29958K0;
                        } else {
                            interfaceC23587l = null;
                        }
                        if (interfaceC23587l != null || !interfaceC23587l.mo9725u()) {
                            interfaceC23587l = null;
                        }
                        if (interfaceC23572d0Mo8487d.mo29882b()) {
                            return interfaceC23572d0Mo8487d;
                        }
                        if (interfaceC23587l != null) {
                            abstractC23607zM29950h = interfaceC23587l.mo9724o(interfaceC23572d0Mo8487d.getType());
                        } else {
                            abstractC23607zM29950h = C23590m0.m29950h(interfaceC23572d0Mo8487d.getType(), type2.mo9719I0());
                        }
                        if (!type2.getAnnotations().isEmpty()) {
                            interfaceC1441gMo25162c = abstractC23578g0.mo25162c(type2.getAnnotations());
                            if (interfaceC1441gMo25162c != null) {
                                m29932a(33);
                                throw null;
                            }
                            if (interfaceC1441gMo25162c.mo2478c0(C0428s.a.f1536y)) {
                                interfaceC1441gMo25162c = new C1449o(interfaceC1441gMo25162c, new C23584j0());
                            }
                            abstractC23607zM29950h = C0748c.m1380u(abstractC23607zM29950h, new C1448n(abstractC23607zM29950h.getAnnotations(), interfaceC1441gMo25162c));
                        }
                        if (cVarM29934c == c.NO_CONFLICT) {
                            enumC23596p0Mo29883c3 = m29933b(enumC23596p0Mo29883c3, interfaceC23572d0Mo8487d.mo29883c());
                        }
                        return new C23576f0(abstractC23607zM29950h, enumC23596p0Mo29883c3);
                    }
                    type = interfaceC23572d0.getType();
                    enumC23596p0Mo29883c = interfaceC23572d0.mo29883c();
                    if (!(type.mo25157n0().mo1235d() instanceof InterfaceC1143g0)) {
                        abstractC23594o0Mo29958K0 = type.mo29958K0();
                        if (abstractC23594o0Mo29958K0 instanceof C23565a) {
                            c23565a = (C23565a) abstractC23594o0Mo29958K0;
                        } else {
                            c23565a = null;
                        }
                        if (c23565a != null) {
                            abstractC23547H = c23565a.f78790c;
                        } else {
                            abstractC23547H = null;
                        }
                        if (abstractC23547H != null) {
                            if ((abstractC23578g0 instanceof C23604w) || !abstractC23578g0.mo25161b()) {
                                c23586k0 = this;
                            } else {
                                C23604w c23604w = (C23604w) abstractC23578g0;
                                c23586k0 = new C23586k0(new C23604w(c23604w.f78837b, c23604w.f78838c, false));
                            }
                            abstractC23607zM29941j = c23586k0.m29941j(abstractC23547H, EnumC23596p0.INVARIANT);
                        }
                        parameters = type.mo25157n0().getParameters();
                        newArguments = type.mo25158y();
                        arrayList = new ArrayList(parameters.size());
                        z10 = false;
                        while (i14 < parameters.size()) {
                            interfaceC1143g1 = parameters.get(i14);
                            interfaceC23572d1 = newArguments.get(i14);
                            interfaceC23572d0M29942k = m29942k(interfaceC23572d1, interfaceC1143g1, i10 + 1);
                            i11 = a.f78819a[m29934c(interfaceC1143g1.mo1861B(), interfaceC23572d0M29942k.mo29883c()).ordinal()];
                            if (i11 != 1 || i11 == 2) {
                                interfaceC23572d0M29942k = C23590m0.m29952j(interfaceC1143g1);
                            } else if (i11 == 3) {
                                EnumC23596p0 enumC23596p0Mo1861B = interfaceC1143g1.mo1861B();
                                EnumC23596p0 enumC23596p0 = EnumC23596p0.INVARIANT;
                                if (enumC23596p0Mo1861B != enumC23596p0 && !interfaceC23572d0M29942k.mo29882b()) {
                                    interfaceC23572d0M29942k = new C23576f0(interfaceC23572d0M29942k.getType(), enumC23596p0);
                                }
                            }
                            if (interfaceC23572d0M29942k != interfaceC23572d1) {
                                z10 = true;
                            }
                            arrayList.add(interfaceC23572d0M29942k);
                        }
                        if (z10) {
                            newArguments = arrayList;
                        }
                        InterfaceC1441g newAnnotations2 = abstractC23578g0.mo25162c(type.getAnnotations());
                        C19981l.m26525g(newArguments, "newArguments");
                        C19981l.m26525g(newAnnotations2, "newAnnotations");
                        abstractC23607zM29929c = C23582i0.m29929c(type, newArguments, newAnnotations2, 4);
                        if ((abstractC23607zM29929c instanceof AbstractC23547H) && (abstractC23607zM29941j instanceof AbstractC23547H)) {
                            abstractC23607zM29929c = C23551L.m29880c((AbstractC23547H) abstractC23607zM29929c, (AbstractC23547H) abstractC23607zM29941j);
                        }
                        return new C23576f0(abstractC23607zM29929c, enumC23596p0Mo29883c);
                    }
                }
            }
        }
        return interfaceC23572d0;
    }
}
