package p659gj;

import dj.C18164c;
import dj.C18165d;
import dj.C18169h;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p106Ei.C1162q;
import p106Ei.EnumC1106B;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1120P;
import p106Ei.InterfaceC1126W;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1135c0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1156n;
import p106Ei.InterfaceC1158o;
import p903uj.AbstractC23607z;
import p903uj.InterfaceC23563Y;
import p938wj.C24724l;

/* JADX INFO: renamed from: gj.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18789h {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f60434a = 0;

    static {
        new C18164c("kotlin.jvm.JvmName");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m24925a(int i10) {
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

    /* JADX INFO: renamed from: b */
    public static void m24926b(InterfaceC1130a interfaceC1130a, LinkedHashSet linkedHashSet) {
        if (interfaceC1130a == null) {
            m24925a(73);
            throw null;
        }
        if (linkedHashSet.contains(interfaceC1130a)) {
            return;
        }
        Iterator<? extends InterfaceC1130a> it = interfaceC1130a.mo1846a().mo1857k().iterator();
        while (it.hasNext()) {
            InterfaceC1130a interfaceC1130aMo1846a = it.next().mo1846a();
            m24926b(interfaceC1130aMo1846a, linkedHashSet);
            linkedHashSet.add(interfaceC1130aMo1846a);
        }
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC1138e m24927c(AbstractC23607z abstractC23607z) {
        if (abstractC23607z == null) {
            m24925a(45);
            throw null;
        }
        InterfaceC23563Y interfaceC23563YMo25157n0 = abstractC23607z.mo25157n0();
        if (interfaceC23563YMo25157n0 == null) {
            m24925a(46);
            throw null;
        }
        InterfaceC1138e interfaceC1138e = (InterfaceC1138e) interfaceC23563YMo25157n0.mo1235d();
        if (interfaceC1138e != null) {
            return interfaceC1138e;
        }
        m24925a(47);
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC1108D m24928d(InterfaceC1150k interfaceC1150k) {
        if (interfaceC1150k == null) {
            m24925a(21);
            throw null;
        }
        InterfaceC1108D interfaceC1108DM24929e = m24929e(interfaceC1150k);
        if (interfaceC1108DM24929e != null) {
            return interfaceC1108DM24929e;
        }
        m24925a(22);
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC1108D m24929e(InterfaceC1150k interfaceC1150k) {
        if (interfaceC1150k == null) {
            m24925a(23);
            throw null;
        }
        while (interfaceC1150k != null) {
            if (interfaceC1150k instanceof InterfaceC1108D) {
                return (InterfaceC1108D) interfaceC1150k;
            }
            if (interfaceC1150k instanceof InterfaceC1120P) {
                return ((InterfaceC1120P) interfaceC1150k).mo1837A0();
            }
            interfaceC1150k = interfaceC1150k.mo1223d();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC1135c0 m24930f(InterfaceC1150k interfaceC1150k) {
        if (interfaceC1150k == null) {
            m24925a(82);
            throw null;
        }
        if (interfaceC1150k instanceof InterfaceC1126W) {
            interfaceC1150k = ((InterfaceC1126W) interfaceC1150k).mo1843V();
        }
        boolean z10 = interfaceC1150k instanceof InterfaceC1156n;
        InterfaceC1135c0.a aVar = InterfaceC1135c0.f3443a;
        if (z10) {
            ((InterfaceC1156n) interfaceC1150k).mo1225h().getClass();
        }
        return aVar;
    }

    /* JADX INFO: renamed from: g */
    public static C18165d m24931g(InterfaceC1150k interfaceC1150k) {
        if (interfaceC1150k != null) {
            C18164c c18164cM24932h = m24932h(interfaceC1150k);
            return c18164cM24932h != null ? c18164cM24932h.f58406a : m24931g(interfaceC1150k.mo1223d()).m24173a(interfaceC1150k.getName());
        }
        m24925a(2);
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public static C18164c m24932h(InterfaceC1150k interfaceC1150k) {
        if (interfaceC1150k == null) {
            m24925a(5);
            throw null;
        }
        if ((interfaceC1150k instanceof InterfaceC1108D) || C24724l.m30719f(interfaceC1150k)) {
            return C18164c.f58405c;
        }
        if (interfaceC1150k instanceof InterfaceC1120P) {
            return ((InterfaceC1120P) interfaceC1150k).mo1838c();
        }
        if (interfaceC1150k instanceof InterfaceC1113I) {
            return ((InterfaceC1113I) interfaceC1150k).mo1823c();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static <D extends InterfaceC1150k> D m24933i(InterfaceC1150k interfaceC1150k, Class<D> cls, boolean z10) {
        if (interfaceC1150k == null) {
            return null;
        }
        if (z10) {
            interfaceC1150k = (D) interfaceC1150k.mo1223d();
        }
        while (interfaceC1150k != null) {
            if (cls.isInstance(interfaceC1150k)) {
                return (D) interfaceC1150k;
            }
            interfaceC1150k = (D) interfaceC1150k.mo1223d();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceC1138e m24934j(InterfaceC1138e interfaceC1138e) {
        if (interfaceC1138e == null) {
            m24925a(44);
            throw null;
        }
        Iterator<AbstractC23607z> it = interfaceC1138e.mo1227i().mo3337b().iterator();
        while (it.hasNext()) {
            InterfaceC1138e interfaceC1138eM24927c = m24927c(it.next());
            if (interfaceC1138eM24927c.getKind() != EnumC1140f.INTERFACE) {
                return interfaceC1138eM24927c;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m24935k(InterfaceC1150k interfaceC1150k) {
        if (interfaceC1150k != null) {
            return m24938n(interfaceC1150k, EnumC1140f.CLASS) && interfaceC1150k.getName().equals(C18169h.f58418a);
        }
        m24925a(34);
        throw null;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m24936l(InterfaceC1150k interfaceC1150k) {
        return m24938n(interfaceC1150k, EnumC1140f.OBJECT) && ((InterfaceC1138e) interfaceC1150k).mo1221Z();
    }

    /* JADX INFO: renamed from: m */
    public static boolean m24937m(InterfaceC1150k interfaceC1150k) {
        if (interfaceC1150k != null) {
            return m24938n(interfaceC1150k, EnumC1140f.ENUM_ENTRY);
        }
        m24925a(36);
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m24938n(InterfaceC1150k interfaceC1150k, EnumC1140f enumC1140f) {
        if (enumC1140f != null) {
            return (interfaceC1150k instanceof InterfaceC1138e) && ((InterfaceC1138e) interfaceC1150k).getKind() == enumC1140f;
        }
        m24925a(37);
        throw null;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m24939o(InterfaceC1150k interfaceC1150k) {
        if (interfaceC1150k == null) {
            m24925a(1);
            throw null;
        }
        while (interfaceC1150k != null) {
            if (m24935k(interfaceC1150k) || ((interfaceC1150k instanceof InterfaceC1158o) && ((InterfaceC1158o) interfaceC1150k).getVisibility() == C1162q.f3465f)) {
                return true;
            }
            interfaceC1150k = interfaceC1150k.mo1223d();
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m24940p(AbstractC23607z abstractC23607z, InterfaceC1138e interfaceC1138e) {
        if (abstractC23607z == null) {
            m24925a(30);
            throw null;
        }
        if (interfaceC1138e == null) {
            m24925a(31);
            throw null;
        }
        InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
        if (interfaceC1144hMo1235d == null) {
            return false;
        }
        InterfaceC1150k interfaceC1150kMo1846a = interfaceC1144hMo1235d.mo1846a();
        return (interfaceC1150kMo1846a instanceof InterfaceC1144h) && interfaceC1138e.mo1227i().equals(((InterfaceC1144h) interfaceC1150kMo1846a).mo1227i());
    }

    /* JADX INFO: renamed from: q */
    public static boolean m24941q(InterfaceC1150k interfaceC1150k) {
        return (m24938n(interfaceC1150k, EnumC1140f.CLASS) || m24938n(interfaceC1150k, EnumC1140f.INTERFACE)) && ((InterfaceC1138e) interfaceC1150k).mo1231p() == EnumC1106B.SEALED;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m24942r(AbstractC23607z abstractC23607z, InterfaceC1138e interfaceC1138e) {
        if (abstractC23607z == null) {
            m24925a(32);
            throw null;
        }
        if (interfaceC1138e == null) {
            m24925a(33);
            throw null;
        }
        if (m24940p(abstractC23607z, interfaceC1138e)) {
            return true;
        }
        Iterator<AbstractC23607z> it = abstractC23607z.mo25157n0().mo3337b().iterator();
        while (it.hasNext()) {
            if (m24942r(it.next(), interfaceC1138e)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public static boolean m24943s(InterfaceC1150k interfaceC1150k) {
        return interfaceC1150k != null && (interfaceC1150k.mo1223d() instanceof InterfaceC1113I);
    }

    /* JADX INFO: renamed from: t */
    public static <D extends InterfaceC1132b> D m24944t(D d10) {
        if (d10 == null) {
            m24925a(59);
            throw null;
        }
        while (d10.getKind() == InterfaceC1132b.a.FAKE_OVERRIDE) {
            Collection<? extends InterfaceC1132b> collectionMo1857k = d10.mo1857k();
            if (collectionMo1857k.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + d10);
            }
            d10 = (D) collectionMo1857k.iterator().next();
        }
        return d10;
    }
}
