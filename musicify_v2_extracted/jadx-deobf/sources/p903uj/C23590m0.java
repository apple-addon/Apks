package p903uj;

import bi.C10083v;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p085Dj.C0908e;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p234L0.C3408a;
import p296O2.C4315j;
import p395Si.C6208a;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21233l;
import p918vj.AbstractC23843g;
import p918vj.InterfaceC23852p;
import p938wj.C24721i;
import p938wj.C24724l;
import p938wj.EnumC24723k;

/* JADX INFO: renamed from: uj.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23590m0 {

    /* JADX INFO: renamed from: a */
    public static final C24721i f78821a = C24724l.m30716c(EnumC24723k.DONT_CARE, new String[0]);

    /* JADX INFO: renamed from: b */
    public static final C24721i f78822b = C24724l.m30716c(EnumC24723k.UNINFERRED_LAMBDA_PARAMETER_TYPE, new String[0]);

    /* JADX INFO: renamed from: c */
    public static final a f78823c = new a("NO_EXPECTED_TYPE");

    /* JADX INFO: renamed from: d */
    public static final a f78824d = new a("UNIT_EXPECTED_TYPE");

    /* JADX INFO: renamed from: uj.m0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC23593o {

        /* JADX INFO: renamed from: b */
        public final String f78825b;

        public a(String str) {
            this.f78825b = str;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0030  */
        /* JADX INFO: renamed from: T0 */
        public static /* synthetic */ void m29956T0(int i10) {
            String str = (i10 == 1 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 4) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else if (i10 == 2) {
                objArr[0] = "delegate";
            } else if (i10 == 3) {
                objArr[0] = "kotlinTypeRefiner";
            } else if (i10 != 4) {
                objArr[0] = "newAttributes";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            }
            if (i10 == 1) {
                objArr[1] = "toString";
            } else if (i10 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else {
                objArr[1] = "refine";
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    objArr[2] = "replaceDelegate";
                } else if (i10 == 3) {
                    objArr[2] = "refine";
                } else if (i10 != 4) {
                    objArr[2] = "replaceAttributes";
                }
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // p903uj.AbstractC23593o, p903uj.AbstractC23607z
        /* JADX INFO: renamed from: J0 */
        public final AbstractC23607z mo29875R0(AbstractC23843g abstractC23843g) {
            if (abstractC23843g != null) {
                return this;
            }
            m29956T0(3);
            throw null;
        }

        @Override // p903uj.AbstractC23547H, p903uj.AbstractC23594o0
        /* JADX INFO: renamed from: L0 */
        public final /* bridge */ /* synthetic */ AbstractC23594o0 mo8493L0(boolean z10) {
            mo8493L0(z10);
            throw null;
        }

        @Override // p903uj.AbstractC23593o, p903uj.AbstractC23594o0
        /* JADX INFO: renamed from: M0 */
        public final AbstractC23594o0 mo8494M0(AbstractC23843g abstractC23843g) {
            if (abstractC23843g != null) {
                return this;
            }
            m29956T0(3);
            throw null;
        }

        @Override // p903uj.AbstractC23547H, p903uj.AbstractC23594o0
        /* JADX INFO: renamed from: N0 */
        public final /* bridge */ /* synthetic */ AbstractC23594o0 mo8495N0(C23561W c23561w) {
            mo8495N0(c23561w);
            throw null;
        }

        @Override // p903uj.AbstractC23547H
        /* JADX INFO: renamed from: O0 */
        public final AbstractC23547H mo8493L0(boolean z10) {
            throw new IllegalStateException(this.f78825b);
        }

        @Override // p903uj.AbstractC23547H
        /* JADX INFO: renamed from: P0 */
        public final AbstractC23547H mo8495N0(C23561W c23561w) {
            if (c23561w != null) {
                throw new IllegalStateException(this.f78825b);
            }
            m29956T0(0);
            throw null;
        }

        @Override // p903uj.AbstractC23593o
        /* JADX INFO: renamed from: Q0 */
        public final AbstractC23547H mo9722Q0() {
            throw new IllegalStateException(this.f78825b);
        }

        @Override // p903uj.AbstractC23593o
        /* JADX INFO: renamed from: R0 */
        public final AbstractC23547H mo8494M0(AbstractC23843g abstractC23843g) {
            if (abstractC23843g != null) {
                return this;
            }
            m29956T0(3);
            throw null;
        }

        @Override // p903uj.AbstractC23593o
        /* JADX INFO: renamed from: S0 */
        public final AbstractC23593o mo9723S0(AbstractC23547H abstractC23547H) {
            throw new IllegalStateException(this.f78825b);
        }

        @Override // p903uj.AbstractC23547H
        public final String toString() {
            String str = this.f78825b;
            if (str != null) {
                return str;
            }
            m29956T0(1);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:75:0x010b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0120  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m29943a(int i10) {
        String str;
        int i11;
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
                case 56:
                case 57:
                case 58:
                case 59:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
                case 56:
                case 57:
                case 58:
                case 59:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            case 5:
            case 8:
            case 10:
            case 18:
            case 23:
            case 25:
            case 27:
            case 28:
            case 29:
            case 30:
            case 38:
            case 40:
            default:
                objArr[0] = "type";
                break;
            case 12:
                objArr[0] = "typeConstructor";
                break;
            case 13:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 14:
                objArr[0] = "refinedTypeFactory";
                break;
            case 16:
                objArr[0] = InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TEMPLATE_PARAMETERS;
                break;
            case 20:
                objArr[0] = "subType";
                break;
            case 21:
                objArr[0] = "superType";
                break;
            case 22:
                objArr[0] = "substitutor";
                break;
            case 24:
                objArr[0] = "result";
                break;
            case 31:
            case 33:
                objArr[0] = "clazz";
                break;
            case 32:
                objArr[0] = "typeArguments";
                break;
            case 34:
                objArr[0] = "projections";
                break;
            case 36:
                objArr[0] = CarrierLinkQueryParameters.ADAM_ID;
                break;
            case 37:
                objArr[0] = "b";
                break;
            case 39:
                objArr[0] = "typeParameters";
                break;
            case 41:
                objArr[0] = "typeParameterConstructors";
                break;
            case 42:
                objArr[0] = "specialType";
                break;
            case 43:
            case 44:
                objArr[0] = "isSpecialType";
                break;
            case 45:
            case 46:
                objArr[0] = "parameterDescriptor";
                break;
            case 47:
            case 51:
                objArr[0] = "numberValueTypeConstructor";
                break;
            case 49:
            case 50:
                objArr[0] = "supertypes";
                break;
            case 52:
            case 55:
                objArr[0] = "expectedType";
                break;
            case 54:
                objArr[0] = "literalTypeConstructor";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "makeNullableAsSpecified";
        } else if (i10 == 9) {
            objArr[1] = "makeNullableIfNeeded";
        } else if (i10 == 11 || i10 == 15) {
            objArr[1] = "makeUnsubstitutedType";
        } else if (i10 == 17) {
            objArr[1] = "getDefaultTypeProjections";
        } else if (i10 == 19) {
            objArr[1] = "getImmediateSupertypes";
        } else if (i10 == 26) {
            objArr[1] = "getAllSupertypes";
        } else if (i10 == 35) {
            objArr[1] = "substituteProjectionsForParameters";
        } else if (i10 == 48) {
            objArr[1] = "getDefaultPrimitiveNumberType";
        } else if (i10 != 53) {
            if (i10 != 6 && i10 != 7) {
                switch (i10) {
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        objArr[1] = "getPrimitiveNumberType";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                        break;
                }
            } else {
                objArr[1] = "makeNullableIfNeeded";
            }
        } else {
            objArr[1] = "getPrimitiveNumberType";
        }
        switch (i10) {
            case 1:
                objArr[2] = "makeNullable";
                break;
            case 2:
                objArr[2] = "makeNotNullable";
                break;
            case 3:
                objArr[2] = "makeNullableAsSpecified";
                break;
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                break;
            case 5:
            case 8:
                objArr[2] = "makeNullableIfNeeded";
                break;
            case 10:
                objArr[2] = "canHaveSubtypes";
                break;
            case 12:
            case 13:
            case 14:
                objArr[2] = "makeUnsubstitutedType";
                break;
            case 16:
                objArr[2] = "getDefaultTypeProjections";
                break;
            case 18:
                objArr[2] = "getImmediateSupertypes";
                break;
            case 20:
            case 21:
            case 22:
                objArr[2] = "createSubstitutedSupertype";
                break;
            case 23:
            case 24:
                objArr[2] = "collectAllSupertypes";
                break;
            case 25:
                objArr[2] = "getAllSupertypes";
                break;
            case 27:
                objArr[2] = "isNullableType";
                break;
            case 28:
                objArr[2] = "acceptsNullable";
                break;
            case 29:
                objArr[2] = "hasNullableSuperType";
                break;
            case 30:
                objArr[2] = "getClassDescriptor";
                break;
            case 31:
            case 32:
                objArr[2] = "substituteParameters";
                break;
            case 33:
            case 34:
                objArr[2] = "substituteProjectionsForParameters";
                break;
            case 36:
            case 37:
                objArr[2] = "equalTypes";
                break;
            case 38:
            case 39:
                objArr[2] = "dependsOnTypeParameters";
                break;
            case 40:
            case 41:
                objArr[2] = "dependsOnTypeConstructors";
                break;
            case 42:
            case 43:
            case 44:
                objArr[2] = "contains";
                break;
            case 45:
            case 46:
                objArr[2] = "makeStarProjection";
                break;
            case 47:
            case 49:
                objArr[2] = "getDefaultPrimitiveNumberType";
                break;
            case 50:
                objArr[2] = "findByFqName";
                break;
            case 51:
            case 52:
            case 54:
            case 55:
                objArr[2] = "getPrimitiveNumberType";
                break;
            case 60:
                objArr[2] = "isTypeParameter";
                break;
            case 61:
                objArr[2] = "isReifiedTypeParameter";
                break;
            case 62:
                objArr[2] = "isNonReifiedTypeParameter";
                break;
            case 63:
                objArr[2] = "getTypeParameterDescriptorOrNull";
                break;
            default:
                objArr[2] = "noExpectedType";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
                case 56:
                case 57:
                case 58:
                case 59:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m29944b(AbstractC23607z abstractC23607z) {
        if (abstractC23607z == null) {
            m29943a(28);
            throw null;
        }
        if (abstractC23607z.mo9719I0()) {
            return true;
        }
        return C3408a.m5309n(abstractC23607z) && m29944b(((AbstractC23601t) abstractC23607z.mo29958K0()).f78834c);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m29945c(AbstractC23607z abstractC23607z, InterfaceC21233l<AbstractC23594o0, Boolean> interfaceC21233l, C0908e<AbstractC23607z> c0908e) {
        if (abstractC23607z == null) {
            return false;
        }
        AbstractC23594o0 abstractC23594o0Mo29958K0 = abstractC23607z.mo29958K0();
        if (m29955m(abstractC23607z)) {
            return interfaceC21233l.invoke(abstractC23594o0Mo29958K0).booleanValue();
        }
        if (c0908e != null && c0908e.contains(abstractC23607z)) {
            return false;
        }
        if (interfaceC21233l.invoke(abstractC23594o0Mo29958K0).booleanValue()) {
            return true;
        }
        if (c0908e == null) {
            c0908e = new C0908e<>();
        }
        c0908e.add(abstractC23607z);
        AbstractC23601t abstractC23601t = abstractC23594o0Mo29958K0 instanceof AbstractC23601t ? (AbstractC23601t) abstractC23594o0Mo29958K0 : null;
        if (abstractC23601t != null && (m29945c(abstractC23601t.f78833b, interfaceC21233l, c0908e) || m29945c(abstractC23601t.f78834c, interfaceC21233l, c0908e))) {
            return true;
        }
        if ((abstractC23594o0Mo29958K0 instanceof C23591n) && m29945c(((C23591n) abstractC23594o0Mo29958K0).f78826b, interfaceC21233l, c0908e)) {
            return true;
        }
        InterfaceC23563Y interfaceC23563YMo25157n0 = abstractC23607z.mo25157n0();
        if (interfaceC23563YMo25157n0 instanceof C23606y) {
            Iterator<AbstractC23607z> it = ((C23606y) interfaceC23563YMo25157n0).f78842b.iterator();
            while (it.hasNext()) {
                if (m29945c(it.next(), interfaceC21233l, c0908e)) {
                    return true;
                }
            }
            return false;
        }
        for (InterfaceC23572d0 interfaceC23572d0 : abstractC23607z.mo25158y()) {
            if (!interfaceC23572d0.mo29882b() && m29945c(interfaceC23572d0.getType(), interfaceC21233l, c0908e)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static List<InterfaceC23572d0> m29946d(List<InterfaceC1143g0> list) {
        if (list == null) {
            m29943a(16);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<InterfaceC1143g0> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C23576f0(it.next().mo1865m()));
        }
        return C10083v.m14426M0(arrayList);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m29947e(AbstractC23607z abstractC23607z) {
        if (abstractC23607z == null) {
            m29943a(27);
            throw null;
        }
        if (abstractC23607z.mo9719I0()) {
            return true;
        }
        if (C3408a.m5309n(abstractC23607z) && m29947e(((AbstractC23601t) abstractC23607z.mo29958K0()).f78834c)) {
            return true;
        }
        if (abstractC23607z.mo29958K0() instanceof C23591n) {
            return false;
        }
        if (!m29948f(abstractC23607z)) {
            if (abstractC23607z instanceof AbstractC23571d) {
                throw null;
            }
            InterfaceC23563Y interfaceC23563YMo25157n0 = abstractC23607z.mo25157n0();
            if (!(interfaceC23563YMo25157n0 instanceof C23606y)) {
                return false;
            }
            Iterator<AbstractC23607z> it = ((C23606y) interfaceC23563YMo25157n0).f78842b.iterator();
            while (it.hasNext()) {
                if (m29947e(it.next())) {
                    return true;
                }
            }
            return false;
        }
        if (abstractC23607z == null) {
            m29943a(29);
            throw null;
        }
        if (!(abstractC23607z.mo25157n0().mo1235d() instanceof InterfaceC1138e)) {
            C23586k0 c23586k0M29935d = C23586k0.m29935d(abstractC23607z);
            Collection<AbstractC23607z> collectionMo3337b = abstractC23607z.mo25157n0().mo3337b();
            ArrayList arrayList = new ArrayList(collectionMo3337b.size());
            for (AbstractC23607z abstractC23607z2 : collectionMo3337b) {
                if (abstractC23607z2 == null) {
                    m29943a(21);
                    throw null;
                }
                AbstractC23607z abstractC23607zM29941j = c23586k0M29935d.m29941j(abstractC23607z2, EnumC23596p0.INVARIANT);
                AbstractC23607z abstractC23607zM29950h = abstractC23607zM29941j != null ? m29950h(abstractC23607zM29941j, abstractC23607z.mo9719I0()) : null;
                if (abstractC23607zM29950h != null) {
                    arrayList.add(abstractC23607zM29950h);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (m29947e((AbstractC23607z) it2.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m29948f(AbstractC23607z abstractC23607z) {
        if (abstractC23607z != null) {
            return (abstractC23607z.mo25157n0().mo1235d() instanceof InterfaceC1143g0 ? (InterfaceC1143g0) abstractC23607z.mo25157n0().mo1235d() : null) != null || (abstractC23607z.mo25157n0() instanceof InterfaceC23852p);
        }
        m29943a(60);
        throw null;
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC23594o0 m29949g(AbstractC23607z abstractC23607z, boolean z10) {
        if (abstractC23607z == null) {
            m29943a(3);
            throw null;
        }
        AbstractC23594o0 abstractC23594o0Mo8493L0 = abstractC23607z.mo29958K0().mo8493L0(z10);
        if (abstractC23594o0Mo8493L0 != null) {
            return abstractC23594o0Mo8493L0;
        }
        m29943a(4);
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC23607z m29950h(AbstractC23607z abstractC23607z, boolean z10) {
        if (abstractC23607z != null) {
            return z10 ? m29949g(abstractC23607z, true) : abstractC23607z;
        }
        m29943a(8);
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC23547H m29951i(AbstractC23547H abstractC23547H, boolean z10) {
        if (abstractC23547H == null) {
            m29943a(5);
            throw null;
        }
        if (!z10) {
            if (abstractC23547H != null) {
                return abstractC23547H;
            }
            m29943a(7);
            throw null;
        }
        AbstractC23547H abstractC23547HMo8493L0 = abstractC23547H.mo8493L0(true);
        if (abstractC23547HMo8493L0 != null) {
            return abstractC23547HMo8493L0;
        }
        m29943a(6);
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public static C23554O m29952j(InterfaceC1143g0 interfaceC1143g0) {
        if (interfaceC1143g0 != null) {
            return new C23554O(interfaceC1143g0);
        }
        m29943a(45);
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public static AbstractC23574e0 m29953k(InterfaceC1143g0 interfaceC1143g0, C6208a c6208a) {
        if (interfaceC1143g0 != null) {
            return c6208a.f20917b == EnumC23588l0.SUPERTYPE ? new C23576f0(C4315j.m6557l(interfaceC1143g0)) : new C23554O(interfaceC1143g0);
        }
        m29943a(46);
        throw null;
    }

    /* JADX INFO: renamed from: l */
    public static AbstractC23547H m29954l(InterfaceC23563Y interfaceC23563Y, InterfaceC20897l interfaceC20897l, InterfaceC21233l<AbstractC23843g, AbstractC23547H> interfaceC21233l) {
        if (interfaceC23563Y == null) {
            m29943a(12);
            throw null;
        }
        if (interfaceC20897l == null) {
            m29943a(13);
            throw null;
        }
        List<InterfaceC23572d0> listM29946d = m29946d(interfaceC23563Y.getParameters());
        C23561W.f78775b.getClass();
        return C23542C.m29872e(C23561W.f78776c, interfaceC23563Y, listM29946d, false, interfaceC20897l, interfaceC21233l);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m29955m(AbstractC23607z abstractC23607z) {
        if (abstractC23607z != null) {
            return abstractC23607z == f78823c || abstractC23607z == f78824d;
        }
        m29943a(0);
        throw null;
    }
}
