package p151gj;

import Ei.B;
import Ei.C1084q;
import Ei.D;
import Ei.EnumC1073f;
import Ei.I;
import Ei.InterfaceC1068a;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1081n;
import Ei.InterfaceC1082o;
import Ei.P;
import Ei.W;
import Ei.c0;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p087dj.c;
import p087dj.d;
import p426uj.AbstractC6333z;
import p426uj.Y;
import wj.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f58874a = 0;

    static {
        new c("kotlin.jvm.JvmName");
    }

    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 21:
            case 23:
            case 24:
            case 34:
            case 35:
            case 36:
            case 57:
            case 58:
            case 59:
            case 61:
            case 64:
            case 82:
            case 95:
            case 97:
                objArr[0] = "descriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case 28:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case 33:
                objArr[0] = "superClass";
                break;
            case 30:
            case 32:
            case 45:
            case 67:
                objArr[0] = "type";
                break;
            case 31:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case 41:
            case 44:
            case 48:
            case 54:
            case 68:
            case 69:
            case 70:
            case 77:
            case 78:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case 55:
                objArr[0] = "innerClassName";
                break;
            case 56:
                objArr[0] = "location";
                break;
            case 66:
                objArr[0] = "variable";
                break;
            case 71:
                objArr[0] = "f";
                break;
            case 73:
                objArr[0] = "current";
                break;
            case 74:
                objArr[0] = "result";
                break;
            case 75:
                objArr[0] = "memberDescriptor";
                break;
            case 79:
            case 80:
            case 81:
                objArr[0] = "annotated";
                break;
            case 85:
            case 87:
            case 90:
            case 92:
                objArr[0] = "scope";
                break;
            case 88:
            case 91:
            case 93:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case 43:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case 60:
                objArr[1] = "unwrapFakeOverride";
                break;
            case 62:
            case 63:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case 65:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 72:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 76:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 83:
            case 84:
                objArr[1] = "getContainingSourceFile";
                break;
            case 86:
                objArr[1] = "getAllDescriptors";
                break;
            case 89:
                objArr[1] = "getFunctionByName";
                break;
            case 94:
                objArr[1] = "getPropertyByName";
                break;
            case 96:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i10) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case 28:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case 31:
                objArr[2] = "isSameClass";
                break;
            case 32:
            case 33:
                objArr[2] = "isSubtypeOfClass";
                break;
            case 34:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case 36:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case 41:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case 54:
            case 55:
            case 56:
                objArr[2] = "getInnerClassByName";
                break;
            case 57:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "isTopLevelOrInnerClass";
                break;
            case 59:
                objArr[2] = "unwrapFakeOverride";
                break;
            case 61:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 66:
            case 67:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 69:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case 70:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 71:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case 73:
            case 74:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 75:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 77:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 78:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 79:
                objArr[2] = "getJvmName";
                break;
            case 80:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case 81:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case 82:
                objArr[2] = "getContainingSourceFile";
                break;
            case 85:
                objArr[2] = "getAllDescriptors";
                break;
            case 87:
            case 88:
                objArr[2] = "getFunctionByName";
                break;
            case 90:
            case 91:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 92:
            case 93:
                objArr[2] = "getPropertyByName";
                break;
            case 95:
                objArr[2] = "getDirectMember";
                break;
            case 97:
                objArr[2] = "isMethodOfAny";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static void b(InterfaceC1068a interfaceC1068a, LinkedHashSet linkedHashSet) {
        if (interfaceC1068a == null) {
            a(73);
            throw null;
        }
        if (linkedHashSet.contains(interfaceC1068a)) {
            return;
        }
        Iterator<? extends InterfaceC1068a> it = interfaceC1068a.a().k().iterator();
        while (it.hasNext()) {
            InterfaceC1068a interfaceC1068aA = it.next().a();
            b(interfaceC1068aA, linkedHashSet);
            linkedHashSet.add(interfaceC1068aA);
        }
    }

    public static InterfaceC1072e c(AbstractC6333z abstractC6333z) {
        if (abstractC6333z == null) {
            a(45);
            throw null;
        }
        Y yN0 = abstractC6333z.n0();
        if (yN0 == null) {
            a(46);
            throw null;
        }
        InterfaceC1072e interfaceC1072e = (InterfaceC1072e) yN0.d();
        if (interfaceC1072e != null) {
            return interfaceC1072e;
        }
        a(47);
        throw null;
    }

    public static D d(InterfaceC1078k interfaceC1078k) {
        if (interfaceC1078k == null) {
            a(21);
            throw null;
        }
        D dE = e(interfaceC1078k);
        if (dE != null) {
            return dE;
        }
        a(22);
        throw null;
    }

    public static D e(InterfaceC1078k interfaceC1078k) {
        if (interfaceC1078k == null) {
            a(23);
            throw null;
        }
        while (interfaceC1078k != null) {
            if (interfaceC1078k instanceof D) {
                return (D) interfaceC1078k;
            }
            if (interfaceC1078k instanceof P) {
                return ((P) interfaceC1078k).A0();
            }
            interfaceC1078k = interfaceC1078k.d();
        }
        return null;
    }

    public static c0 f(InterfaceC1078k interfaceC1078k) {
        if (interfaceC1078k == null) {
            a(82);
            throw null;
        }
        if (interfaceC1078k instanceof W) {
            interfaceC1078k = ((W) interfaceC1078k).V();
        }
        boolean z10 = interfaceC1078k instanceof InterfaceC1081n;
        c0.a aVar = c0.f3435a;
        if (z10) {
            ((InterfaceC1081n) interfaceC1078k).h().getClass();
        }
        return aVar;
    }

    public static d g(InterfaceC1078k interfaceC1078k) {
        if (interfaceC1078k != null) {
            c cVarH = h(interfaceC1078k);
            return cVarH != null ? cVarH.f56897a : g(interfaceC1078k.d()).a(interfaceC1078k.getName());
        }
        a(2);
        throw null;
    }

    public static c h(InterfaceC1078k interfaceC1078k) {
        if (interfaceC1078k == null) {
            a(5);
            throw null;
        }
        if ((interfaceC1078k instanceof D) || l.f(interfaceC1078k)) {
            return c.f56896c;
        }
        if (interfaceC1078k instanceof P) {
            return ((P) interfaceC1078k).c();
        }
        if (interfaceC1078k instanceof I) {
            return ((I) interfaceC1078k).c();
        }
        return null;
    }

    public static <D extends InterfaceC1078k> D i(InterfaceC1078k interfaceC1078k, Class<D> cls, boolean z10) {
        if (interfaceC1078k == null) {
            return null;
        }
        if (z10) {
            interfaceC1078k = (D) interfaceC1078k.d();
        }
        while (interfaceC1078k != null) {
            if (cls.isInstance(interfaceC1078k)) {
                return (D) interfaceC1078k;
            }
            interfaceC1078k = (D) interfaceC1078k.d();
        }
        return null;
    }

    public static InterfaceC1072e j(InterfaceC1072e interfaceC1072e) {
        if (interfaceC1072e == null) {
            a(44);
            throw null;
        }
        Iterator<AbstractC6333z> it = interfaceC1072e.i().b().iterator();
        while (it.hasNext()) {
            InterfaceC1072e interfaceC1072eC = c(it.next());
            if (interfaceC1072eC.getKind() != EnumC1073f.INTERFACE) {
                return interfaceC1072eC;
            }
        }
        return null;
    }

    public static boolean k(InterfaceC1078k interfaceC1078k) {
        if (interfaceC1078k != null) {
            return n(interfaceC1078k, EnumC1073f.CLASS) && interfaceC1078k.getName().equals(p087dj.h.f56909a);
        }
        a(34);
        throw null;
    }

    public static boolean l(InterfaceC1078k interfaceC1078k) {
        return n(interfaceC1078k, EnumC1073f.OBJECT) && ((InterfaceC1072e) interfaceC1078k).Z();
    }

    public static boolean m(InterfaceC1078k interfaceC1078k) {
        if (interfaceC1078k != null) {
            return n(interfaceC1078k, EnumC1073f.ENUM_ENTRY);
        }
        a(36);
        throw null;
    }

    public static boolean n(InterfaceC1078k interfaceC1078k, EnumC1073f enumC1073f) {
        if (enumC1073f != null) {
            return (interfaceC1078k instanceof InterfaceC1072e) && ((InterfaceC1072e) interfaceC1078k).getKind() == enumC1073f;
        }
        a(37);
        throw null;
    }

    public static boolean o(InterfaceC1078k interfaceC1078k) {
        if (interfaceC1078k == null) {
            a(1);
            throw null;
        }
        while (interfaceC1078k != null) {
            if (k(interfaceC1078k) || ((interfaceC1078k instanceof InterfaceC1082o) && ((InterfaceC1082o) interfaceC1078k).getVisibility() == C1084q.f3457f)) {
                return true;
            }
            interfaceC1078k = interfaceC1078k.d();
        }
        return false;
    }

    public static boolean p(AbstractC6333z abstractC6333z, InterfaceC1072e interfaceC1072e) {
        if (abstractC6333z == null) {
            a(30);
            throw null;
        }
        if (interfaceC1072e == null) {
            a(31);
            throw null;
        }
        InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
        if (interfaceC1075hD == null) {
            return false;
        }
        InterfaceC1078k interfaceC1078kA = interfaceC1075hD.a();
        return (interfaceC1078kA instanceof InterfaceC1075h) && interfaceC1072e.i().equals(((InterfaceC1075h) interfaceC1078kA).i());
    }

    public static boolean q(InterfaceC1078k interfaceC1078k) {
        return (n(interfaceC1078k, EnumC1073f.CLASS) || n(interfaceC1078k, EnumC1073f.INTERFACE)) && ((InterfaceC1072e) interfaceC1078k).p() == B.SEALED;
    }

    public static boolean r(AbstractC6333z abstractC6333z, InterfaceC1072e interfaceC1072e) {
        if (abstractC6333z == null) {
            a(32);
            throw null;
        }
        if (interfaceC1072e == null) {
            a(33);
            throw null;
        }
        if (p(abstractC6333z, interfaceC1072e)) {
            return true;
        }
        Iterator<AbstractC6333z> it = abstractC6333z.n0().b().iterator();
        while (it.hasNext()) {
            if (r(it.next(), interfaceC1072e)) {
                return true;
            }
        }
        return false;
    }

    public static boolean s(InterfaceC1078k interfaceC1078k) {
        return interfaceC1078k != null && (interfaceC1078k.d() instanceof I);
    }

    public static <D extends InterfaceC1069b> D t(D d10) {
        if (d10 == null) {
            a(59);
            throw null;
        }
        while (d10.getKind() == InterfaceC1069b.a.FAKE_OVERRIDE) {
            Collection<? extends InterfaceC1069b> collectionK = d10.k();
            if (collectionK.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + d10);
            }
            d10 = (D) collectionK.iterator().next();
        }
        return d10;
    }
}
