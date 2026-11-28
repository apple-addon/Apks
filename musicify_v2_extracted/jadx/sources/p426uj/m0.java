package p426uj;

import Dj.e;
import Ei.InterfaceC1072e;
import Ei.g0;
import O2.j;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p042bi.v;
import vj.g;
import vj.p;
import wj.i;
import wj.k;
import wj.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f77065a = l.c(k.DONT_CARE, new String[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f77066b = l.c(k.UNINFERRED_LAMBDA_PARAMETER_TYPE, new String[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f77067c = new a("NO_EXPECTED_TYPE");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f77068d = new a("UNIT_EXPECTED_TYPE");

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC6323o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f77069b;

        public a(String str) {
            this.f77069b = str;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0030  */
        public static /* synthetic */ void T0(int i10) {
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

        @Override // p426uj.AbstractC6323o, p426uj.AbstractC6333z
        /* JADX INFO: renamed from: J0 */
        public final AbstractC6333z R0(g gVar) {
            if (gVar != null) {
                return this;
            }
            T0(3);
            throw null;
        }

        @Override // p426uj.H, p426uj.o0
        public final /* bridge */ /* synthetic */ o0 L0(boolean z10) {
            L0(z10);
            throw null;
        }

        @Override // p426uj.AbstractC6323o, p426uj.o0
        public final o0 M0(g gVar) {
            if (gVar != null) {
                return this;
            }
            T0(3);
            throw null;
        }

        @Override // p426uj.H, p426uj.o0
        public final /* bridge */ /* synthetic */ o0 N0(W w) {
            N0(w);
            throw null;
        }

        @Override // p426uj.H
        /* JADX INFO: renamed from: O0 */
        public final H L0(boolean z10) {
            throw new IllegalStateException(this.f77069b);
        }

        @Override // p426uj.H
        /* JADX INFO: renamed from: P0 */
        public final H N0(W w) {
            if (w != null) {
                throw new IllegalStateException(this.f77069b);
            }
            T0(0);
            throw null;
        }

        @Override // p426uj.AbstractC6323o
        public final H Q0() {
            throw new IllegalStateException(this.f77069b);
        }

        @Override // p426uj.AbstractC6323o
        /* JADX INFO: renamed from: R0 */
        public final H M0(g gVar) {
            if (gVar != null) {
                return this;
            }
            T0(3);
            throw null;
        }

        @Override // p426uj.AbstractC6323o
        public final AbstractC6323o S0(H h3) {
            throw new IllegalStateException(this.f77069b);
        }

        @Override // p426uj.H
        public final String toString() {
            String str = this.f77069b;
            if (str != null) {
                return str;
            }
            T0(1);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:75:0x010b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0120  */
    public static /* synthetic */ void a(int i10) {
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

    public static boolean b(AbstractC6333z abstractC6333z) {
        if (abstractC6333z == null) {
            a(28);
            throw null;
        }
        if (abstractC6333z.I0()) {
            return true;
        }
        return L0.a.n(abstractC6333z) && b(((AbstractC6327t) abstractC6333z.K0()).f77078c);
    }

    public static boolean c(AbstractC6333z abstractC6333z, p308oi.l<o0, Boolean> lVar, e<AbstractC6333z> eVar) {
        if (abstractC6333z == null) {
            return false;
        }
        o0 o0VarK0 = abstractC6333z.K0();
        if (m(abstractC6333z)) {
            return lVar.invoke(o0VarK0).booleanValue();
        }
        if (eVar != null && eVar.contains(abstractC6333z)) {
            return false;
        }
        if (lVar.invoke(o0VarK0).booleanValue()) {
            return true;
        }
        if (eVar == null) {
            eVar = new e<>();
        }
        eVar.add(abstractC6333z);
        AbstractC6327t abstractC6327t = o0VarK0 instanceof AbstractC6327t ? (AbstractC6327t) o0VarK0 : null;
        if (abstractC6327t != null && (c(abstractC6327t.f77077b, lVar, eVar) || c(abstractC6327t.f77078c, lVar, eVar))) {
            return true;
        }
        if ((o0VarK0 instanceof C6322n) && c(((C6322n) o0VarK0).f77070b, lVar, eVar)) {
            return true;
        }
        Y yN0 = abstractC6333z.n0();
        if (yN0 instanceof C6332y) {
            Iterator<AbstractC6333z> it = ((C6332y) yN0).f77086b.iterator();
            while (it.hasNext()) {
                if (c(it.next(), lVar, eVar)) {
                    return true;
                }
            }
            return false;
        }
        for (d0 d0Var : abstractC6333z.y()) {
            if (!d0Var.b() && c(d0Var.getType(), lVar, eVar)) {
                return true;
            }
        }
        return false;
    }

    public static List<d0> d(List<g0> list) {
        if (list == null) {
            a(16);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<g0> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new f0(it.next().m()));
        }
        return v.M0(arrayList);
    }

    public static boolean e(AbstractC6333z abstractC6333z) {
        if (abstractC6333z == null) {
            a(27);
            throw null;
        }
        if (abstractC6333z.I0()) {
            return true;
        }
        if (L0.a.n(abstractC6333z) && e(((AbstractC6327t) abstractC6333z.K0()).f77078c)) {
            return true;
        }
        if (abstractC6333z.K0() instanceof C6322n) {
            return false;
        }
        if (!f(abstractC6333z)) {
            if (abstractC6333z instanceof AbstractC6312d) {
                throw null;
            }
            Y yN0 = abstractC6333z.n0();
            if (!(yN0 instanceof C6332y)) {
                return false;
            }
            Iterator<AbstractC6333z> it = ((C6332y) yN0).f77086b.iterator();
            while (it.hasNext()) {
                if (e(it.next())) {
                    return true;
                }
            }
            return false;
        }
        if (abstractC6333z == null) {
            a(29);
            throw null;
        }
        if (!(abstractC6333z.n0().d() instanceof InterfaceC1072e)) {
            k0 k0VarD = k0.d(abstractC6333z);
            Collection<AbstractC6333z> collectionB = abstractC6333z.n0().b();
            ArrayList arrayList = new ArrayList(collectionB.size());
            for (AbstractC6333z abstractC6333z2 : collectionB) {
                if (abstractC6333z2 == null) {
                    a(21);
                    throw null;
                }
                AbstractC6333z abstractC6333zJ = k0VarD.j(abstractC6333z2, p0.INVARIANT);
                AbstractC6333z abstractC6333zH = abstractC6333zJ != null ? h(abstractC6333zJ, abstractC6333z.I0()) : null;
                if (abstractC6333zH != null) {
                    arrayList.add(abstractC6333zH);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (e((AbstractC6333z) it2.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean f(AbstractC6333z abstractC6333z) {
        if (abstractC6333z != null) {
            return (abstractC6333z.n0().d() instanceof g0 ? (g0) abstractC6333z.n0().d() : null) != null || (abstractC6333z.n0() instanceof p);
        }
        a(60);
        throw null;
    }

    public static o0 g(AbstractC6333z abstractC6333z, boolean z10) {
        if (abstractC6333z == null) {
            a(3);
            throw null;
        }
        o0 o0VarL0 = abstractC6333z.K0().L0(z10);
        if (o0VarL0 != null) {
            return o0VarL0;
        }
        a(4);
        throw null;
    }

    public static AbstractC6333z h(AbstractC6333z abstractC6333z, boolean z10) {
        if (abstractC6333z != null) {
            return z10 ? g(abstractC6333z, true) : abstractC6333z;
        }
        a(8);
        throw null;
    }

    public static H i(H h3, boolean z10) {
        if (h3 == null) {
            a(5);
            throw null;
        }
        if (!z10) {
            if (h3 != null) {
                return h3;
            }
            a(7);
            throw null;
        }
        H hL0 = h3.L0(true);
        if (hL0 != null) {
            return hL0;
        }
        a(6);
        throw null;
    }

    public static O j(g0 g0Var) {
        if (g0Var != null) {
            return new O(g0Var);
        }
        a(45);
        throw null;
    }

    public static e0 k(g0 g0Var, Si.a aVar) {
        if (g0Var != null) {
            return aVar.f20655b == l0.SUPERTYPE ? new f0(j.l(g0Var)) : new O(g0Var);
        }
        a(46);
        throw null;
    }

    public static H l(Y y10, p288nj.l lVar, p308oi.l<g, H> lVar2) {
        if (y10 == null) {
            a(12);
            throw null;
        }
        if (lVar == null) {
            a(13);
            throw null;
        }
        List<d0> listD = d(y10.getParameters());
        W.f77019b.getClass();
        return C.e(W.f77020c, y10, listD, false, lVar, lVar2);
    }

    public static boolean m(AbstractC6333z abstractC6333z) {
        if (abstractC6333z != null) {
            return abstractC6333z == f77067c || abstractC6333z == f77068d;
        }
        a(0);
        throw null;
    }
}
