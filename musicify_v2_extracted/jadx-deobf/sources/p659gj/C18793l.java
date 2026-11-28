package p659gj;

import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.navigation.deeplink.C13388F;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import de.AbstractC18125f;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.ServiceLoader;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p085Dj.C0908e;
import p106Ei.AbstractC1164r;
import p106Ei.C1162q;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1123T;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1126W;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1168v;
import p168Hi.AbstractC1980D;
import p168Hi.AbstractC1994S;
import p168Hi.C1995T;
import p234L0.C3408a;
import p312Oi.C4520a;
import p649g1.C18623c;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23607z;
import p903uj.C23562X;
import p903uj.C23573e;
import p903uj.InterfaceC23563Y;
import p918vj.AbstractC23841e;
import p918vj.AbstractC23843g;
import p918vj.InterfaceC23840d;

/* JADX INFO: renamed from: gj.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18793l {

    /* JADX INFO: renamed from: d */
    public static final List<InterfaceC18790i> f60436d = C10083v.m14426M0(ServiceLoader.load(InterfaceC18790i.class, InterfaceC18790i.class.getClassLoader()));

    /* JADX INFO: renamed from: e */
    public static final C18793l f60437e;

    /* JADX INFO: renamed from: f */
    public static final a f60438f;

    /* JADX INFO: renamed from: a */
    public final AbstractC23843g.a f60439a;

    /* JADX INFO: renamed from: b */
    public final AbstractC23841e.a f60440b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC23840d.a f60441c;

    /* JADX INFO: renamed from: gj.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC23840d.a {
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m24974b(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = CarrierLinkQueryParameters.ADAM_ID;
            } else {
                objArr[0] = "b";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
            objArr[2] = "equals";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p918vj.InterfaceC23840d.a
        /* JADX INFO: renamed from: a */
        public final boolean mo24910a(InterfaceC23563Y interfaceC23563Y, InterfaceC23563Y interfaceC23563Y2) {
            if (interfaceC23563Y == null) {
                m24974b(0);
                throw null;
            }
            if (interfaceC23563Y2 != null) {
                return interfaceC23563Y.equals(interfaceC23563Y2);
            }
            m24974b(1);
            throw null;
        }
    }

    /* JADX INFO: renamed from: gj.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f60442a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f60443b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f60444c;

        static {
            int[] iArr = new int[EnumC1106B.values().length];
            f60444c = iArr;
            try {
                iArr[EnumC1106B.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f60444c[EnumC1106B.SEALED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f60444c[EnumC1106B.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f60444c[EnumC1106B.ABSTRACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[c.a.values().length];
            f60443b = iArr2;
            try {
                iArr2[c.a.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f60443b[c.a.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f60443b[c.a.INCOMPATIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[InterfaceC18790i.b.values().length];
            f60442a = iArr3;
            try {
                iArr3[InterfaceC18790i.b.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f60442a[InterfaceC18790i.b.INCOMPATIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f60442a[InterfaceC18790i.b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: renamed from: gj.l$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: c */
        public static final c f60445c = new c(a.OVERRIDABLE, "SUCCESS");

        /* JADX INFO: renamed from: a */
        public final a f60446a;

        /* JADX INFO: renamed from: b */
        public final String f60447b;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: gj.l$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
            private static final /* synthetic */ a[] $VALUES;
            public static final a CONFLICT;
            public static final a INCOMPATIBLE;
            public static final a OVERRIDABLE;

            static {
                a aVar = new a("OVERRIDABLE", 0);
                OVERRIDABLE = aVar;
                a aVar2 = new a("INCOMPATIBLE", 1);
                INCOMPATIBLE = aVar2;
                a aVar3 = new a("CONFLICT", 2);
                CONFLICT = aVar3;
                $VALUES = new a[]{aVar, aVar2, aVar3};
            }

            public a() {
                throw null;
            }

            public static a valueOf(String str) {
                return (a) Enum.valueOf(a.class, str);
            }

            public static a[] values() {
                return (a[]) $VALUES.clone();
            }
        }

        public c(a aVar, String str) {
            if (aVar == null) {
                m24975a(3);
                throw null;
            }
            this.f60446a = aVar;
            this.f60447b = str;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0031  */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m24975a(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? 3 : 2];
            if (i10 == 1 || i10 == 2) {
                objArr[0] = "debugMessage";
            } else if (i10 == 3) {
                objArr[0] = BaseResponse.SUCCESS;
            } else if (i10 != 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
            } else {
                objArr[0] = "debugMessage";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                    break;
                case 5:
                    objArr[1] = "getResult";
                    break;
                case 6:
                    objArr[1] = "getDebugMessage";
                    break;
                default:
                    objArr[1] = BaseResponse.SUCCESS;
                    break;
            }
            if (i10 == 1) {
                objArr[2] = "incompatible";
            } else if (i10 == 2) {
                objArr[2] = "conflict";
            } else if (i10 == 3 || i10 == 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
                throw new IllegalStateException(str2);
            }
            throw new IllegalArgumentException(str2);
        }

        /* JADX INFO: renamed from: c */
        public static c m24976c(String str) {
            return new c(a.INCOMPATIBLE, str);
        }

        /* JADX INFO: renamed from: b */
        public final a m24977b() {
            a aVar = this.f60446a;
            if (aVar != null) {
                return aVar;
            }
            m24975a(5);
            throw null;
        }

        public final String toString() {
            return this.f60446a + ": " + this.f60447b;
        }
    }

    static {
        a aVar = new a();
        f60438f = aVar;
        f60437e = new C18793l(aVar, AbstractC23843g.a.f79670a, AbstractC23841e.a.f79669b);
    }

    public C18793l(InterfaceC23840d.a aVar, AbstractC23843g.a aVar2, AbstractC23841e.a aVar3) {
        if (aVar == null) {
            m24955a(5);
            throw null;
        }
        if (aVar2 == null) {
            m24955a(6);
            throw null;
        }
        if (aVar3 == null) {
            m24955a(7);
            throw null;
        }
        this.f60441c = aVar;
        this.f60439a = aVar2;
        this.f60440b = aVar3;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m24955a(int i10) {
        String str;
        int i11;
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 93 && i10 != 96 && i10 != 101 && i10 != 42 && i10 != 43) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 24:
                case 25:
                case 26:
                case 27:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 93 && i10 != 96 && i10 != 101 && i10 != 42 && i10 != 43) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                    i11 = 2;
                    break;
                default:
                    switch (i10) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            i11 = 2;
                            break;
                        default:
                            switch (i10) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    i11 = 2;
                                    break;
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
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
            case 7:
                objArr[0] = "kotlinTypePreparator";
                break;
            case 2:
                objArr[0] = "customSubtype";
                break;
            case 3:
            case 6:
            default:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 4:
                objArr[0] = "equalityAxioms";
                break;
            case 5:
                objArr[0] = "axioms";
                break;
            case 8:
            case 9:
                objArr[0] = "candidateSet";
                break;
            case 10:
                objArr[0] = "transformFirst";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 42:
            case 43:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 88:
            case 89:
            case 90:
            case 93:
            case 96:
            case 101:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            case 13:
                objArr[0] = "f";
                break;
            case 14:
                objArr[0] = "g";
                break;
            case 15:
            case 17:
                objArr[0] = "descriptor";
                break;
            case 18:
                objArr[0] = "result";
                break;
            case 19:
            case 22:
            case 28:
            case 38:
                objArr[0] = "superDescriptor";
                break;
            case 20:
            case 23:
            case 29:
            case 39:
                objArr[0] = "subDescriptor";
                break;
            case 40:
                objArr[0] = "firstParameters";
                break;
            case 41:
                objArr[0] = "secondParameters";
                break;
            case 44:
                objArr[0] = "typeInSuper";
                break;
            case 45:
                objArr[0] = "typeInSub";
                break;
            case 46:
            case 49:
            case 75:
                objArr[0] = "typeCheckerState";
                break;
            case 47:
                objArr[0] = "superTypeParameter";
                break;
            case 48:
                objArr[0] = "subTypeParameter";
                break;
            case 50:
                objArr[0] = "name";
                break;
            case 51:
                objArr[0] = "membersFromSupertypes";
                break;
            case 52:
                objArr[0] = "membersFromCurrent";
                break;
            case 53:
            case 59:
            case 62:
            case 84:
            case 87:
            case 94:
                objArr[0] = "current";
                break;
            case 54:
            case 60:
            case 64:
            case 85:
            case 104:
                objArr[0] = "strategy";
                break;
            case 55:
                objArr[0] = "overriding";
                break;
            case 56:
                objArr[0] = "fromSuper";
                break;
            case 57:
                objArr[0] = "fromCurrent";
                break;
            case 58:
                objArr[0] = "descriptorsFromSuper";
                break;
            case 61:
            case 63:
                objArr[0] = "notOverridden";
                break;
            case 65:
            case 67:
            case 71:
                objArr[0] = CarrierLinkQueryParameters.ADAM_ID;
                break;
            case 66:
            case 68:
            case 73:
                objArr[0] = "b";
                break;
            case 69:
                objArr[0] = "candidate";
                break;
            case 70:
            case 86:
            case 91:
            case 107:
                objArr[0] = "descriptors";
                break;
            case 72:
                objArr[0] = "aReturnType";
                break;
            case 74:
                objArr[0] = "bReturnType";
                break;
            case 76:
            case 83:
                objArr[0] = "overridables";
                break;
            case 77:
            case 99:
                objArr[0] = "descriptorByHandle";
                break;
            case 92:
                objArr[0] = "classModality";
                break;
            case 95:
                objArr[0] = "toFilter";
                break;
            case 97:
            case 102:
                objArr[0] = "overrider";
                break;
            case 98:
            case 103:
                objArr[0] = "extractFrom";
                break;
            case 100:
                objArr[0] = "onConflict";
                break;
            case 105:
            case 106:
                objArr[0] = "memberDescriptor";
                break;
        }
        if (i10 == 11 || i10 == 12) {
            objArr[1] = "filterOverrides";
        } else if (i10 == 16) {
            objArr[1] = "getOverriddenDeclarations";
        } else if (i10 == 21) {
            objArr[1] = "isOverridableBy";
        } else if (i10 == 93) {
            objArr[1] = "getMinimalModality";
        } else if (i10 == 96) {
            objArr[1] = "filterVisibleFakeOverrides";
        } else if (i10 == 101) {
            objArr[1] = "extractMembersOverridableInBothWays";
        } else if (i10 != 42 && i10 != 43) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                    objArr[1] = "isOverridableBy";
                    break;
                default:
                    switch (i10) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            objArr[1] = "isOverridableByWithoutExternalConditions";
                            break;
                        default:
                            switch (i10) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    objArr[1] = "selectMostSpecificMember";
                                    break;
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            objArr[1] = "determineModalityForFakeOverride";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "createTypeCheckerState";
        }
        switch (i10) {
            case 1:
            case 2:
                objArr[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            case 3:
            case 4:
                objArr[2] = "create";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "<init>";
                break;
            case 8:
                objArr[2] = "filterOutOverridden";
                break;
            case 9:
            case 10:
                objArr[2] = "filterOverrides";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 42:
            case 43:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 88:
            case 89:
            case 90:
            case 93:
            case 96:
            case 101:
                break;
            case 13:
            case 14:
                objArr[2] = "overrides";
                break;
            case 15:
                objArr[2] = "getOverriddenDeclarations";
                break;
            case 17:
            case 18:
                objArr[2] = "collectOverriddenDeclarations";
                break;
            case 19:
            case 20:
            case 22:
            case 23:
                objArr[2] = "isOverridableBy";
                break;
            case 28:
            case 29:
                objArr[2] = "isOverridableByWithoutExternalConditions";
                break;
            case 38:
            case 39:
                objArr[2] = "getBasicOverridabilityProblem";
                break;
            case 40:
            case 41:
                objArr[2] = "createTypeCheckerState";
                break;
            case 44:
            case 45:
            case 46:
                objArr[2] = "areTypesEquivalent";
                break;
            case 47:
            case 48:
            case 49:
                objArr[2] = "areTypeParametersEquivalent";
                break;
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
                objArr[2] = "generateOverridesInFunctionGroup";
                break;
            case 55:
            case 56:
                objArr[2] = "isVisibleForOverride";
                break;
            case 57:
            case 58:
            case 59:
            case 60:
                objArr[2] = "extractAndBindOverridesForMember";
                break;
            case 61:
                objArr[2] = "allHasSameContainingDeclaration";
                break;
            case 62:
            case 63:
            case 64:
                objArr[2] = "createAndBindFakeOverrides";
                break;
            case 65:
            case 66:
                objArr[2] = "isMoreSpecific";
                break;
            case 67:
            case 68:
                objArr[2] = "isVisibilityMoreSpecific";
                break;
            case 69:
            case 70:
                objArr[2] = "isMoreSpecificThenAllOf";
                break;
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
                objArr[2] = "isReturnTypeMoreSpecific";
                break;
            case 76:
            case 77:
                objArr[2] = "selectMostSpecificMember";
                break;
            case 83:
            case 84:
            case 85:
                objArr[2] = "createAndBindFakeOverride";
                break;
            case 86:
            case 87:
                objArr[2] = "determineModalityForFakeOverride";
                break;
            case 91:
            case 92:
                objArr[2] = "getMinimalModality";
                break;
            case 94:
            case 95:
                objArr[2] = "filterVisibleFakeOverrides";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
            case 102:
            case 103:
            case 104:
                objArr[2] = "extractMembersOverridableInBothWays";
                break;
            case 105:
                objArr[2] = "resolveUnknownVisibilityForMember";
                break;
            case 106:
                objArr[2] = "computeVisibilityToInherit";
                break;
            case 107:
                objArr[2] = "findMaxVisibility";
                break;
            default:
                objArr[2] = "createWithTypeRefiner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 93 && i10 != 96 && i10 != 101 && i10 != 42 && i10 != 43) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                    break;
                default:
                    switch (i10) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            break;
                        default:
                            switch (i10) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    break;
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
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
    public static boolean m24956b(AbstractC23607z abstractC23607z, AbstractC23607z abstractC23607z2, C23562X c23562x) {
        if (abstractC23607z == null) {
            m24955a(44);
            throw null;
        }
        if (abstractC23607z2 == null) {
            m24955a(45);
            throw null;
        }
        if (C18623c.m24757l(abstractC23607z) && C18623c.m24757l(abstractC23607z2)) {
            return true;
        }
        return C23573e.m29917e(c23562x, abstractC23607z.mo29958K0(), abstractC23607z2.mo29958K0());
    }

    /* JADX INFO: renamed from: c */
    public static void m24957c(InterfaceC1132b interfaceC1132b, LinkedHashSet linkedHashSet) {
        if (interfaceC1132b == null) {
            m24955a(17);
            throw null;
        }
        InterfaceC1132b.a kind = interfaceC1132b.getKind();
        kind.getClass();
        if (kind != InterfaceC1132b.a.FAKE_OVERRIDE) {
            linkedHashSet.add(interfaceC1132b);
            return;
        }
        if (interfaceC1132b.mo1857k().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + interfaceC1132b);
        }
        Iterator<? extends InterfaceC1132b> it = interfaceC1132b.mo1857k().iterator();
        while (it.hasNext()) {
            m24957c(it.next(), linkedHashSet);
        }
    }

    /* JADX INFO: renamed from: d */
    public static ArrayList m24958d(InterfaceC1130a interfaceC1130a) {
        InterfaceC1127X interfaceC1127XMo1853O = interfaceC1130a.mo1853O();
        ArrayList arrayList = new ArrayList();
        if (interfaceC1127XMo1853O != null) {
            arrayList.add(interfaceC1127XMo1853O.getType());
        }
        Iterator<InterfaceC1157n0> it = interfaceC1130a.mo1855g().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getType());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX INFO: renamed from: e */
    public static void m24959e(Collection collection, InterfaceC1138e interfaceC1138e, AbstractC18125f abstractC18125f) {
        EnumC1106B enumC1106BMo1231p;
        boolean z10;
        if (collection == null) {
            m24955a(83);
            throw null;
        }
        if (interfaceC1138e == null) {
            m24955a(84);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (true) {
            boolean z11 = false;
            if (!it.hasNext()) {
                boolean zIsEmpty = arrayList.isEmpty();
                if (!zIsEmpty) {
                    collection = arrayList;
                }
                Iterator it2 = collection.iterator();
                boolean z12 = false;
                boolean z13 = false;
                while (true) {
                    if (!it2.hasNext()) {
                        if (interfaceC1138e.mo1226h0() && interfaceC1138e.mo1231p() != EnumC1106B.ABSTRACT && interfaceC1138e.mo1231p() != EnumC1106B.SEALED) {
                            z11 = true;
                        }
                        if (z12 && !z13) {
                            enumC1106BMo1231p = EnumC1106B.OPEN;
                            if (enumC1106BMo1231p != null) {
                                break;
                            }
                            m24955a(89);
                            throw null;
                        }
                        if (!z12 && z13) {
                            enumC1106BMo1231p = z11 ? interfaceC1138e.mo1231p() : EnumC1106B.ABSTRACT;
                            if (enumC1106BMo1231p != null) {
                                break;
                            }
                            m24955a(90);
                            throw null;
                        }
                        HashSet<InterfaceC1132b> hashSet = new HashSet();
                        for (InterfaceC1132b interfaceC1132b : collection) {
                            if (interfaceC1132b == null) {
                                m24955a(15);
                                throw null;
                            }
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            m24957c(interfaceC1132b, linkedHashSet);
                            hashSet.addAll(linkedHashSet);
                        }
                        if (!hashSet.isEmpty()) {
                        }
                        if (hashSet.size() > 1) {
                            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                            for (Object obj : hashSet) {
                                Iterator it3 = linkedHashSet2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        linkedHashSet2.add(obj);
                                        break;
                                    }
                                    Pair pair = new Pair((InterfaceC1130a) obj, (InterfaceC1130a) it3.next());
                                    InterfaceC1130a interfaceC1130a = (InterfaceC1130a) pair.component1();
                                    InterfaceC1130a interfaceC1130a2 = (InterfaceC1130a) pair.component2();
                                    if (!m24966q(interfaceC1130a, interfaceC1130a2)) {
                                        if (m24966q(interfaceC1130a2, interfaceC1130a)) {
                                            break;
                                        }
                                    } else {
                                        it3.remove();
                                    }
                                }
                            }
                            hashSet = linkedHashSet2;
                        }
                        EnumC1106B enumC1106BMo1231p2 = interfaceC1138e.mo1231p();
                        if (enumC1106BMo1231p2 == null) {
                            m24955a(92);
                            throw null;
                        }
                        EnumC1106B enumC1106B = EnumC1106B.ABSTRACT;
                        for (InterfaceC1132b interfaceC1132b2 : hashSet) {
                            EnumC1106B enumC1106BMo1231p3 = (z11 && interfaceC1132b2.mo1231p() == EnumC1106B.ABSTRACT) ? enumC1106BMo1231p2 : interfaceC1132b2.mo1231p();
                            if (enumC1106BMo1231p3.compareTo(enumC1106B) < 0) {
                                enumC1106B = enumC1106BMo1231p3;
                            }
                        }
                        if (enumC1106B != null) {
                            enumC1106BMo1231p = enumC1106B;
                            break;
                        } else {
                            m24955a(93);
                            throw null;
                        }
                    }
                    InterfaceC1132b interfaceC1132b3 = (InterfaceC1132b) it2.next();
                    int i10 = b.f60444c[interfaceC1132b3.mo1231p().ordinal()];
                    if (i10 == 1) {
                        enumC1106BMo1231p = EnumC1106B.FINAL;
                        if (enumC1106BMo1231p != null) {
                            break;
                        }
                        m24955a(88);
                        throw null;
                    }
                    if (i10 == 2) {
                        throw new IllegalStateException("Member cannot have SEALED modality: " + interfaceC1132b3);
                    }
                    if (i10 == 3) {
                        z12 = true;
                    } else if (i10 == 4) {
                        z13 = true;
                    }
                }
                InterfaceC1132b interfaceC1132bMo1860E = ((InterfaceC1132b) m24968s(collection, new C18794m())).mo1860E(interfaceC1138e, enumC1106BMo1231p, zIsEmpty ? C1162q.f3467h : C1162q.f3466g, InterfaceC1132b.a.FAKE_OVERRIDE);
                abstractC18125f.mo6845c1(interfaceC1132bMo1860E, collection);
                abstractC18125f.mo3359E0(interfaceC1132bMo1860E);
                return;
            }
            Object next = it.next();
            InterfaceC1132b interfaceC1132b4 = (InterfaceC1132b) next;
            if (!C1162q.m1920e(interfaceC1132b4.getVisibility())) {
                if (interfaceC1132b4 == null) {
                    C1162q.m1916a(2);
                    throw null;
                }
                if (interfaceC1138e == null) {
                    C1162q.m1916a(3);
                    throw null;
                }
                z10 = C1162q.m1918c(C1162q.f3473n, interfaceC1132b4, interfaceC1138e) == null;
            }
            if (z10) {
                arrayList.add(next);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static ArrayList m24960g(Object obj, LinkedList linkedList, InterfaceC21233l interfaceC21233l, InterfaceC21233l interfaceC21233l2) {
        if (obj == null) {
            m24955a(97);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        InterfaceC1130a interfaceC1130a = (InterfaceC1130a) interfaceC21233l.invoke(obj);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            InterfaceC1130a interfaceC1130a2 = (InterfaceC1130a) interfaceC21233l.invoke(next);
            if (obj == next) {
                it.remove();
            } else {
                c.a aVarM24962j = m24962j(interfaceC1130a, interfaceC1130a2);
                if (aVarM24962j == c.a.OVERRIDABLE) {
                    arrayList.add(next);
                    it.remove();
                } else if (aVarM24962j == c.a.CONFLICT) {
                    interfaceC21233l2.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static c m24961i(InterfaceC1130a interfaceC1130a, InterfaceC1130a interfaceC1130a2) {
        boolean z10;
        c cVarM24976c;
        if (interfaceC1130a == null) {
            m24955a(38);
            throw null;
        }
        if (interfaceC1130a2 == null) {
            m24955a(39);
            throw null;
        }
        boolean z11 = interfaceC1130a instanceof InterfaceC1168v;
        if ((z11 && !(interfaceC1130a2 instanceof InterfaceC1168v)) || (((z10 = interfaceC1130a instanceof InterfaceC1124U)) && !(interfaceC1130a2 instanceof InterfaceC1124U))) {
            return c.m24976c("Member kind mismatch");
        }
        if (!z11 && !z10) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + interfaceC1130a);
        }
        if (!interfaceC1130a.getName().equals(interfaceC1130a2.getName())) {
            return c.m24976c("Name mismatch");
        }
        if ((interfaceC1130a.mo1853O() == null) != (interfaceC1130a2.mo1853O() == null)) {
            cVarM24976c = c.m24976c("Receiver presence mismatch");
        } else {
            cVarM24976c = interfaceC1130a.mo1855g().size() != interfaceC1130a2.mo1855g().size() ? c.m24976c("Value parameter number mismatch") : null;
        }
        if (cVarM24976c != null) {
            return cVarM24976c;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static c.a m24962j(InterfaceC1130a interfaceC1130a, InterfaceC1130a interfaceC1130a2) {
        C18793l c18793l = f60437e;
        c.a aVarM24977b = c18793l.m24971l(interfaceC1130a2, interfaceC1130a, null).m24977b();
        c.a aVarM24977b2 = c18793l.m24972m(interfaceC1130a, interfaceC1130a2, null, false).m24977b();
        c.a aVar = c.a.OVERRIDABLE;
        if (aVarM24977b == aVar && aVarM24977b2 == aVar) {
            return aVar;
        }
        c.a aVar2 = c.a.CONFLICT;
        return (aVarM24977b == aVar2 || aVarM24977b2 == aVar2) ? aVar2 : c.a.INCOMPATIBLE;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m24963k(InterfaceC1130a interfaceC1130a, InterfaceC1130a interfaceC1130a2) {
        if (interfaceC1130a == null) {
            m24955a(65);
            throw null;
        }
        if (interfaceC1130a2 == null) {
            m24955a(66);
            throw null;
        }
        AbstractC23607z returnType = interfaceC1130a.getReturnType();
        AbstractC23607z returnType2 = interfaceC1130a2.getReturnType();
        if (!m24965p(interfaceC1130a, interfaceC1130a2)) {
            return false;
        }
        C23562X c23562xM24969f = f60437e.m24969f(interfaceC1130a.getTypeParameters(), interfaceC1130a2.getTypeParameters());
        if (interfaceC1130a instanceof InterfaceC1168v) {
            return m24964o(interfaceC1130a, returnType, interfaceC1130a2, returnType2, c23562xM24969f);
        }
        if (!(interfaceC1130a instanceof InterfaceC1124U)) {
            throw new IllegalArgumentException("Unexpected callable: " + interfaceC1130a.getClass());
        }
        InterfaceC1124U interfaceC1124U = (InterfaceC1124U) interfaceC1130a;
        InterfaceC1124U interfaceC1124U2 = (InterfaceC1124U) interfaceC1130a2;
        InterfaceC1126W interfaceC1126WMo1848e = interfaceC1124U.mo1848e();
        InterfaceC1126W interfaceC1126WMo1848e2 = interfaceC1124U2.mo1848e();
        if (!((interfaceC1126WMo1848e == null || interfaceC1126WMo1848e2 == null) ? true : m24965p(interfaceC1126WMo1848e, interfaceC1126WMo1848e2))) {
            return false;
        }
        if (interfaceC1124U.mo1909N() && interfaceC1124U2.mo1909N()) {
            return C23573e.m29917e(c23562xM24969f, returnType.mo29958K0(), returnType2.mo29958K0());
        }
        return (interfaceC1124U.mo1909N() || !interfaceC1124U2.mo1909N()) && m24964o(interfaceC1130a, returnType, interfaceC1130a2, returnType2, c23562xM24969f);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m24964o(InterfaceC1130a interfaceC1130a, AbstractC23607z abstractC23607z, InterfaceC1130a interfaceC1130a2, AbstractC23607z abstractC23607z2, C23562X c23562x) {
        if (interfaceC1130a == null) {
            m24955a(71);
            throw null;
        }
        if (abstractC23607z == null) {
            m24955a(72);
            throw null;
        }
        if (interfaceC1130a2 == null) {
            m24955a(73);
            throw null;
        }
        if (abstractC23607z2 != null) {
            return C23573e.m29921i(C23573e.f78800a, c23562x, abstractC23607z.mo29958K0(), abstractC23607z2.mo29958K0());
        }
        m24955a(74);
        throw null;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m24965p(InterfaceC1130a interfaceC1130a, InterfaceC1130a interfaceC1130a2) {
        if (interfaceC1130a == null) {
            m24955a(67);
            throw null;
        }
        if (interfaceC1130a2 != null) {
            Integer numM1917b = C1162q.m1917b(interfaceC1130a.getVisibility(), interfaceC1130a2.getVisibility());
            return numM1917b == null || numM1917b.intValue() >= 0;
        }
        m24955a(68);
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m24966q(InterfaceC1130a interfaceC1130a, InterfaceC1130a interfaceC1130a2) {
        if (interfaceC1130a == null) {
            m24955a(13);
            throw null;
        }
        if (interfaceC1130a2 == null) {
            m24955a(14);
            throw null;
        }
        boolean zEquals = interfaceC1130a.equals(interfaceC1130a2);
        C18787f c18787f = C18787f.f60433a;
        if (!zEquals && c18787f.m24912a(interfaceC1130a.mo1846a(), interfaceC1130a2.mo1846a(), false)) {
            return true;
        }
        InterfaceC1130a interfaceC1130aMo1846a = interfaceC1130a2.mo1846a();
        int i10 = C18789h.f60434a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C18789h.m24926b(interfaceC1130a.mo1846a(), linkedHashSet);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (c18787f.m24912a(interfaceC1130aMo1846a, (InterfaceC1130a) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public static void m24967r(InterfaceC1132b interfaceC1132b, C4520a.a aVar) {
        AbstractC1164r abstractC1164r;
        AbstractC1164r abstractC1164rMo1914d;
        AbstractC1164r abstractC1164r2;
        if (interfaceC1132b == null) {
            m24955a(105);
            throw null;
        }
        for (InterfaceC1132b interfaceC1132b2 : interfaceC1132b.mo1857k()) {
            if (interfaceC1132b2.getVisibility() == C1162q.f3466g) {
                m24967r(interfaceC1132b2, aVar);
            }
        }
        if (interfaceC1132b.getVisibility() != C1162q.f3466g) {
            return;
        }
        Collection<? extends InterfaceC1132b> collectionMo1857k = interfaceC1132b.mo1857k();
        if (collectionMo1857k == null) {
            m24955a(107);
            throw null;
        }
        if (!collectionMo1857k.isEmpty()) {
            Iterator<? extends InterfaceC1132b> it = collectionMo1857k.iterator();
            loop3: while (true) {
                abstractC1164r = null;
                while (true) {
                    if (!it.hasNext()) {
                        break loop3;
                    }
                    AbstractC1164r visibility = it.next().getVisibility();
                    if (abstractC1164r != null) {
                        Integer numM1917b = C1162q.m1917b(visibility, abstractC1164r);
                        if (numM1917b != null) {
                            if (numM1917b.intValue() > 0) {
                            }
                        }
                    }
                    abstractC1164r = visibility;
                }
            }
            if (abstractC1164r == null) {
                abstractC1164rMo1914d = null;
                break;
            }
            Iterator<? extends InterfaceC1132b> it2 = collectionMo1857k.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    abstractC1164rMo1914d = abstractC1164r;
                    break;
                }
                Integer numM1917b2 = C1162q.m1917b(abstractC1164r, it2.next().getVisibility());
                if (numM1917b2 == null || numM1917b2.intValue() < 0) {
                    abstractC1164rMo1914d = null;
                    break;
                }
            }
        } else {
            abstractC1164rMo1914d = C1162q.f3471l;
        }
        if (abstractC1164rMo1914d == null) {
            abstractC1164rMo1914d = null;
            break;
        }
        if (interfaceC1132b.getKind() == InterfaceC1132b.a.FAKE_OVERRIDE) {
            for (InterfaceC1132b interfaceC1132b3 : collectionMo1857k) {
                if (interfaceC1132b3.mo1231p() != EnumC1106B.ABSTRACT && !interfaceC1132b3.getVisibility().equals(abstractC1164rMo1914d)) {
                    abstractC1164rMo1914d = null;
                    break;
                }
            }
        } else {
            abstractC1164rMo1914d = abstractC1164rMo1914d.mo1914d();
        }
        if (abstractC1164rMo1914d == null) {
            if (aVar != null) {
                aVar.invoke(interfaceC1132b);
            }
            abstractC1164r2 = C1162q.f3464e;
        } else {
            abstractC1164r2 = abstractC1164rMo1914d;
        }
        if (interfaceC1132b instanceof C1995T) {
            C1995T c1995t = (C1995T) interfaceC1132b;
            if (abstractC1164r2 == null) {
                C1995T.m3296I0(20);
                throw null;
            }
            c1995t.f6505k = abstractC1164r2;
            Iterator it3 = ((InterfaceC1124U) interfaceC1132b).mo1849v().iterator();
            while (it3.hasNext()) {
                m24967r((InterfaceC1123T) it3.next(), abstractC1164rMo1914d == null ? null : aVar);
            }
            return;
        }
        if (interfaceC1132b instanceof AbstractC1980D) {
            AbstractC1980D abstractC1980D = (AbstractC1980D) interfaceC1132b;
            if (abstractC1164r2 != null) {
                abstractC1980D.f6413x = abstractC1164r2;
                return;
            } else {
                AbstractC1980D.m3274I0(10);
                throw null;
            }
        }
        AbstractC1994S abstractC1994S = (AbstractC1994S) interfaceC1132b;
        abstractC1994S.f6489l = abstractC1164r2;
        if (abstractC1164r2 != abstractC1994S.mo1843V().getVisibility()) {
            abstractC1994S.f6483e = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    public static <H> H m24968s(Collection<H> collection, InterfaceC21233l<H, InterfaceC1130a> interfaceC21233l) {
        H h3;
        if (collection.size() == 1) {
            H h10 = (H) C10083v.m14445a0(collection);
            if (h10 != null) {
                return h10;
            }
            m24955a(78);
            throw null;
        }
        ArrayList arrayList = new ArrayList(2);
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(interfaceC21233l.invoke(it.next()));
        }
        H h11 = (H) C10083v.m14445a0(collection);
        InterfaceC1130a interfaceC1130a = (InterfaceC1130a) interfaceC21233l.invoke(h11);
        for (H h12 : collection) {
            InterfaceC1130a interfaceC1130a2 = (InterfaceC1130a) interfaceC21233l.invoke(h12);
            if (interfaceC1130a2 == null) {
                m24955a(69);
                throw null;
            }
            Iterator it2 = arrayList2.iterator();
            do {
                if (!it2.hasNext()) {
                    arrayList.add(h12);
                    break;
                }
            } while (m24963k(interfaceC1130a2, (InterfaceC1130a) it2.next()));
            if (m24963k(interfaceC1130a2, interfaceC1130a) && !m24963k(interfaceC1130a, interfaceC1130a2)) {
                h11 = h12;
            }
        }
        if (arrayList.isEmpty()) {
            if (h11 != null) {
                return h11;
            }
            m24955a(79);
            throw null;
        }
        if (arrayList.size() == 1) {
            H h13 = (H) C10083v.m14445a0(arrayList);
            if (h13 != null) {
                return h13;
            }
            m24955a(80);
            throw null;
        }
        Iterator it3 = arrayList.iterator();
        do {
            if (!it3.hasNext()) {
                h3 = null;
                break;
            }
            h3 = (H) it3.next();
        } while (C3408a.m5309n(((InterfaceC1130a) interfaceC21233l.invoke(h3)).getReturnType()));
        if (h3 != null) {
            return h3;
        }
        H h14 = (H) C10083v.m14445a0(arrayList);
        if (h14 != null) {
            return h14;
        }
        m24955a(82);
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public final C23562X m24969f(List<InterfaceC1143g0> list, List<InterfaceC1143g0> list2) {
        if (list == null) {
            m24955a(40);
            throw null;
        }
        if (list2 == null) {
            m24955a(41);
            throw null;
        }
        boolean zIsEmpty = list.isEmpty();
        AbstractC23843g.a kotlinTypeRefiner = this.f60439a;
        InterfaceC23840d.a aVar = this.f60441c;
        AbstractC23841e.a kotlinTypePreparator = this.f60440b;
        if (zIsEmpty) {
            C18796o c18796o = new C18796o(null, aVar, kotlinTypeRefiner, kotlinTypePreparator);
            C19981l.m26525g(kotlinTypePreparator, "kotlinTypePreparator");
            C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
            return new C23562X(true, true, c18796o, kotlinTypePreparator, kotlinTypeRefiner);
        }
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            map.put(list.get(i10).mo1227i(), list2.get(i10).mo1227i());
        }
        C18796o c18796o2 = new C18796o(map, aVar, kotlinTypeRefiner, kotlinTypePreparator);
        C19981l.m26525g(kotlinTypePreparator, "kotlinTypePreparator");
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C23562X(true, true, c18796o2, kotlinTypePreparator, kotlinTypeRefiner);
    }

    /* JADX INFO: renamed from: h */
    public final void m24970h(C18167f c18167f, Collection collection, Collection collection2, InterfaceC1138e interfaceC1138e, AbstractC18125f abstractC18125f) {
        Integer numM1917b;
        if (c18167f == null) {
            m24955a(50);
            throw null;
        }
        if (collection == null) {
            m24955a(51);
            throw null;
        }
        if (collection2 == null) {
            m24955a(52);
            throw null;
        }
        if (interfaceC1138e == null) {
            m24955a(53);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            InterfaceC1132b interfaceC1132b = (InterfaceC1132b) it.next();
            if (interfaceC1132b == null) {
                m24955a(57);
                throw null;
            }
            ArrayList arrayList = new ArrayList(collection.size());
            C0908e c0908e = new C0908e();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                InterfaceC1132b interfaceC1132b2 = (InterfaceC1132b) it2.next();
                c.a aVarM24977b = m24971l(interfaceC1132b2, interfaceC1132b, interfaceC1138e).m24977b();
                boolean z10 = !C1162q.m1920e(interfaceC1132b2.getVisibility()) && C1162q.m1918c(C1162q.f3473n, interfaceC1132b2, interfaceC1132b) == null;
                int i10 = b.f60443b[aVarM24977b.ordinal()];
                if (i10 == 1) {
                    if (z10) {
                        c0908e.add(interfaceC1132b2);
                    }
                    arrayList.add(interfaceC1132b2);
                } else if (i10 == 2) {
                    if (z10) {
                        abstractC18125f.mo3360G0(interfaceC1132b2, interfaceC1132b);
                    }
                    arrayList.add(interfaceC1132b2);
                }
            }
            abstractC18125f.mo6845c1(interfaceC1132b, c0908e);
            linkedHashSet.removeAll(arrayList);
        }
        if (linkedHashSet.size() >= 2) {
            InterfaceC1150k interfaceC1150kMo1223d = ((InterfaceC1132b) linkedHashSet.iterator().next()).mo1223d();
            if (!linkedHashSet.isEmpty()) {
                Iterator it3 = linkedHashSet.iterator();
                while (it3.hasNext()) {
                    if (((InterfaceC1132b) it3.next()).mo1223d() != interfaceC1150kMo1223d) {
                        LinkedList<InterfaceC1132b> linkedList = new LinkedList(linkedHashSet);
                        while (!linkedList.isEmpty()) {
                            linkedList.isEmpty();
                            InterfaceC1132b interfaceC1132b3 = null;
                            for (InterfaceC1132b interfaceC1132b4 : linkedList) {
                                if (interfaceC1132b3 == null || ((numM1917b = C1162q.m1917b(interfaceC1132b3.getVisibility(), interfaceC1132b4.getVisibility())) != null && numM1917b.intValue() < 0)) {
                                    interfaceC1132b3 = interfaceC1132b4;
                                }
                            }
                            C19981l.m26522d(interfaceC1132b3);
                            m24959e(m24960g(interfaceC1132b3, linkedList, new C18795n(), new C13388F(abstractC18125f, 2, interfaceC1132b3)), interfaceC1138e, abstractC18125f);
                        }
                        return;
                    }
                }
            }
        }
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            m24959e(Collections.singleton((InterfaceC1132b) it4.next()), interfaceC1138e, abstractC18125f);
        }
    }

    /* JADX INFO: renamed from: l */
    public final c m24971l(InterfaceC1130a interfaceC1130a, InterfaceC1130a interfaceC1130a2, InterfaceC1138e interfaceC1138e) {
        if (interfaceC1130a == null) {
            m24955a(19);
            throw null;
        }
        if (interfaceC1130a2 != null) {
            return m24972m(interfaceC1130a, interfaceC1130a2, interfaceC1138e, false);
        }
        m24955a(20);
        throw null;
    }

    /* JADX INFO: renamed from: m */
    public final c m24972m(InterfaceC1130a interfaceC1130a, InterfaceC1130a interfaceC1130a2, InterfaceC1138e interfaceC1138e, boolean z10) {
        if (interfaceC1130a == null) {
            m24955a(22);
            throw null;
        }
        if (interfaceC1130a2 == null) {
            m24955a(23);
            throw null;
        }
        c cVarM24973n = m24973n(interfaceC1130a, interfaceC1130a2, z10);
        boolean z11 = cVarM24973n.m24977b() == c.a.OVERRIDABLE;
        List<InterfaceC18790i> list = f60436d;
        for (InterfaceC18790i interfaceC18790i : list) {
            if (interfaceC18790i.mo6109a() != InterfaceC18790i.a.CONFLICTS_ONLY && (!z11 || interfaceC18790i.mo6109a() != InterfaceC18790i.a.SUCCESS_ONLY)) {
                int i10 = b.f60442a[interfaceC18790i.mo6110b(interfaceC1130a, interfaceC1130a2, interfaceC1138e).ordinal()];
                if (i10 == 1) {
                    z11 = true;
                } else if (i10 == 2) {
                    return c.m24976c("External condition");
                }
            }
        }
        if (!z11) {
            return cVarM24973n;
        }
        for (InterfaceC18790i interfaceC18790i2 : list) {
            if (interfaceC18790i2.mo6109a() == InterfaceC18790i.a.CONFLICTS_ONLY) {
                int i11 = b.f60442a[interfaceC18790i2.mo6110b(interfaceC1130a, interfaceC1130a2, interfaceC1138e).ordinal()];
                if (i11 == 1) {
                    throw new IllegalStateException("Contract violation in " + interfaceC18790i2.getClass().getName() + " condition. It's not supposed to end with success");
                }
                if (i11 == 2) {
                    return c.m24976c("External condition");
                }
            }
        }
        c cVar = c.f60445c;
        if (cVar != null) {
            return cVar;
        }
        c.m24975a(0);
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public final c m24973n(InterfaceC1130a interfaceC1130a, InterfaceC1130a interfaceC1130a2, boolean z10) {
        if (interfaceC1130a == null) {
            m24955a(28);
            throw null;
        }
        if (interfaceC1130a2 == null) {
            m24955a(29);
            throw null;
        }
        c cVarM24961i = m24961i(interfaceC1130a, interfaceC1130a2);
        if (cVarM24961i != null) {
            return cVarM24961i;
        }
        ArrayList arrayListM24958d = m24958d(interfaceC1130a);
        ArrayList arrayListM24958d2 = m24958d(interfaceC1130a2);
        List<InterfaceC1143g0> typeParameters = interfaceC1130a.getTypeParameters();
        List<InterfaceC1143g0> typeParameters2 = interfaceC1130a2.getTypeParameters();
        if (typeParameters.size() != typeParameters2.size()) {
            for (int i10 = 0; i10 < arrayListM24958d.size(); i10++) {
                if (!InterfaceC23840d.f79668a.m30246c((AbstractC23607z) arrayListM24958d.get(i10), (AbstractC23607z) arrayListM24958d2.get(i10))) {
                    return c.m24976c("Type parameter number mismatch");
                }
            }
            return new c(c.a.CONFLICT, "Type parameter number mismatch");
        }
        C23562X c23562xM24969f = m24969f(typeParameters, typeParameters2);
        for (int i11 = 0; i11 < typeParameters.size(); i11++) {
            InterfaceC1143g0 interfaceC1143g0 = typeParameters.get(i11);
            InterfaceC1143g0 interfaceC1143g1 = typeParameters2.get(i11);
            if (interfaceC1143g0 == null) {
                m24955a(47);
                throw null;
            }
            if (interfaceC1143g1 == null) {
                m24955a(48);
                throw null;
            }
            List<AbstractC23607z> upperBounds = interfaceC1143g0.getUpperBounds();
            ArrayList arrayList = new ArrayList(interfaceC1143g1.getUpperBounds());
            if (upperBounds.size() == arrayList.size()) {
                for (AbstractC23607z abstractC23607z : upperBounds) {
                    ListIterator listIterator = arrayList.listIterator();
                    do {
                        if (listIterator.hasNext()) {
                        }
                    } while (!m24956b(abstractC23607z, (AbstractC23607z) listIterator.next(), c23562xM24969f));
                    listIterator.remove();
                }
            }
            return c.m24976c("Type parameter bounds mismatch");
        }
        for (int i12 = 0; i12 < arrayListM24958d.size(); i12++) {
            if (!m24956b((AbstractC23607z) arrayListM24958d.get(i12), (AbstractC23607z) arrayListM24958d2.get(i12), c23562xM24969f)) {
                return c.m24976c("Value parameter type mismatch");
            }
        }
        if ((interfaceC1130a instanceof InterfaceC1168v) && (interfaceC1130a2 instanceof InterfaceC1168v) && ((InterfaceC1168v) interfaceC1130a).isSuspend() != ((InterfaceC1168v) interfaceC1130a2).isSuspend()) {
            return new c(c.a.CONFLICT, "Incompatible suspendability");
        }
        if (z10) {
            AbstractC23607z returnType = interfaceC1130a.getReturnType();
            AbstractC23607z returnType2 = interfaceC1130a2.getReturnType();
            if (returnType != null && returnType2 != null && ((!C18623c.m24757l(returnType2) || !C18623c.m24757l(returnType)) && !C23573e.m29921i(C23573e.f78800a, c23562xM24969f, returnType2.mo29958K0(), returnType.mo29958K0()))) {
                return new c(c.a.CONFLICT, "Return type mismatch");
            }
        }
        c cVar = c.f60445c;
        if (cVar != null) {
            return cVar;
        }
        c.m24975a(0);
        throw null;
    }
}
