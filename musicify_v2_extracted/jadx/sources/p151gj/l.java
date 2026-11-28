package p151gj;

import Ei.B;
import Ei.C1084q;
import Ei.InterfaceC1068a;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.U;
import Ei.W;
import Ei.g0;
import Ei.n0;
import Ei.r;
import Hi.D;
import Hi.S;
import Hi.T;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.navigation.deeplink.F;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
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
import p042bi.p;
import p042bi.v;
import p082de.AbstractC4927f;
import p087dj.f;
import p426uj.AbstractC6333z;
import p426uj.C6313e;
import p426uj.X;
import p426uj.Y;
import vj.d;
import vj.e;
import vj.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List<i> f58876d = v.M0(ServiceLoader.load(i.class, i.class.getClassLoader()));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f58877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f58878f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g.a f58879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e.a f58880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d.a f58881c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements d.a {
        public static /* synthetic */ void b(int i10) {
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

        @Override // vj.d.a
        public final boolean a(Y y10, Y y11) {
            if (y10 == null) {
                b(0);
                throw null;
            }
            if (y11 != null) {
                return y10.equals(y11);
            }
            b(1);
            throw null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f58882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f58883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f58884c;

        static {
            int[] iArr = new int[B.values().length];
            f58884c = iArr;
            try {
                iArr[B.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58884c[B.SEALED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58884c[B.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f58884c[B.ABSTRACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[c.a.values().length];
            f58883b = iArr2;
            try {
                iArr2[c.a.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f58883b[c.a.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f58883b[c.a.INCOMPATIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[i.b.values().length];
            f58882a = iArr3;
            try {
                iArr3[i.b.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f58882a[i.b.INCOMPATIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f58882a[i.b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f58885c = new c(a.OVERRIDABLE, "SUCCESS");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f58886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f58887b;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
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
                a(3);
                throw null;
            }
            this.f58886a = aVar;
            this.f58887b = str;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0031  */
        public static /* synthetic */ void a(int i10) {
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

        public static c c(String str) {
            return new c(a.INCOMPATIBLE, str);
        }

        public final a b() {
            a aVar = this.f58886a;
            if (aVar != null) {
                return aVar;
            }
            a(5);
            throw null;
        }

        public final String toString() {
            return this.f58886a + ": " + this.f58887b;
        }
    }

    static {
        a aVar = new a();
        f58878f = aVar;
        f58877e = new l(aVar, g.a.f77905a, e.a.f77904b);
    }

    public l(d.a aVar, g.a aVar2, e.a aVar3) {
        if (aVar == null) {
            a(5);
            throw null;
        }
        if (aVar2 == null) {
            a(6);
            throw null;
        }
        if (aVar3 == null) {
            a(7);
            throw null;
        }
        this.f58881c = aVar;
        this.f58879a = aVar2;
        this.f58880b = aVar3;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    public static /* synthetic */ void a(int i10) {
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

    public static boolean b(AbstractC6333z abstractC6333z, AbstractC6333z abstractC6333z2, X x10) {
        if (abstractC6333z == null) {
            a(44);
            throw null;
        }
        if (abstractC6333z2 == null) {
            a(45);
            throw null;
        }
        if (p133g1.c.l(abstractC6333z) && p133g1.c.l(abstractC6333z2)) {
            return true;
        }
        return C6313e.e(x10, abstractC6333z.K0(), abstractC6333z2.K0());
    }

    public static void c(InterfaceC1069b interfaceC1069b, LinkedHashSet linkedHashSet) {
        if (interfaceC1069b == null) {
            a(17);
            throw null;
        }
        InterfaceC1069b.a kind = interfaceC1069b.getKind();
        kind.getClass();
        if (kind != InterfaceC1069b.a.FAKE_OVERRIDE) {
            linkedHashSet.add(interfaceC1069b);
            return;
        }
        if (interfaceC1069b.k().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + interfaceC1069b);
        }
        Iterator<? extends InterfaceC1069b> it = interfaceC1069b.k().iterator();
        while (it.hasNext()) {
            c(it.next(), linkedHashSet);
        }
    }

    public static ArrayList d(InterfaceC1068a interfaceC1068a) {
        Ei.X xO = interfaceC1068a.O();
        ArrayList arrayList = new ArrayList();
        if (xO != null) {
            arrayList.add(xO.getType());
        }
        Iterator<n0> it = interfaceC1068a.g().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getType());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    public static void e(Collection collection, InterfaceC1072e interfaceC1072e, AbstractC4927f abstractC4927f) {
        B bP;
        boolean z10;
        if (collection == null) {
            a(83);
            throw null;
        }
        if (interfaceC1072e == null) {
            a(84);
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
                        if (interfaceC1072e.h0() && interfaceC1072e.p() != B.ABSTRACT && interfaceC1072e.p() != B.SEALED) {
                            z11 = true;
                        }
                        if (z12 && !z13) {
                            bP = B.OPEN;
                            if (bP != null) {
                                break;
                            }
                            a(89);
                            throw null;
                        }
                        if (!z12 && z13) {
                            bP = z11 ? interfaceC1072e.p() : B.ABSTRACT;
                            if (bP != null) {
                                break;
                            }
                            a(90);
                            throw null;
                        }
                        HashSet<InterfaceC1069b> hashSet = new HashSet();
                        for (InterfaceC1069b interfaceC1069b : collection) {
                            if (interfaceC1069b == null) {
                                a(15);
                                throw null;
                            }
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            c(interfaceC1069b, linkedHashSet);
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
                                    Pair pair = new Pair((InterfaceC1068a) obj, (InterfaceC1068a) it3.next());
                                    InterfaceC1068a interfaceC1068a = (InterfaceC1068a) pair.component1();
                                    InterfaceC1068a interfaceC1068a2 = (InterfaceC1068a) pair.component2();
                                    if (!q(interfaceC1068a, interfaceC1068a2)) {
                                        if (q(interfaceC1068a2, interfaceC1068a)) {
                                            break;
                                        }
                                    } else {
                                        it3.remove();
                                    }
                                }
                            }
                            hashSet = linkedHashSet2;
                        }
                        B bP2 = interfaceC1072e.p();
                        if (bP2 == null) {
                            a(92);
                            throw null;
                        }
                        B b10 = B.ABSTRACT;
                        for (InterfaceC1069b interfaceC1069b2 : hashSet) {
                            B bP3 = (z11 && interfaceC1069b2.p() == B.ABSTRACT) ? bP2 : interfaceC1069b2.p();
                            if (bP3.compareTo(b10) < 0) {
                                b10 = bP3;
                            }
                        }
                        if (b10 != null) {
                            bP = b10;
                            break;
                        } else {
                            a(93);
                            throw null;
                        }
                    }
                    InterfaceC1069b interfaceC1069b3 = (InterfaceC1069b) it2.next();
                    int i10 = b.f58884c[interfaceC1069b3.p().ordinal()];
                    if (i10 == 1) {
                        bP = B.FINAL;
                        if (bP != null) {
                            break;
                        }
                        a(88);
                        throw null;
                    }
                    if (i10 == 2) {
                        throw new IllegalStateException("Member cannot have SEALED modality: " + interfaceC1069b3);
                    }
                    if (i10 == 3) {
                        z12 = true;
                    } else if (i10 == 4) {
                        z13 = true;
                    }
                }
                InterfaceC1069b interfaceC1069bE = ((InterfaceC1069b) s(collection, new m())).E(interfaceC1072e, bP, zIsEmpty ? C1084q.f3459h : C1084q.f3458g, InterfaceC1069b.a.FAKE_OVERRIDE);
                abstractC4927f.c1(interfaceC1069bE, collection);
                abstractC4927f.E0(interfaceC1069bE);
                return;
            }
            Object next = it.next();
            InterfaceC1069b interfaceC1069b4 = (InterfaceC1069b) next;
            if (!C1084q.e(interfaceC1069b4.getVisibility())) {
                if (interfaceC1069b4 == null) {
                    C1084q.a(2);
                    throw null;
                }
                if (interfaceC1072e == null) {
                    C1084q.a(3);
                    throw null;
                }
                z10 = C1084q.c(C1084q.f3464n, interfaceC1069b4, interfaceC1072e) == null;
            }
            if (z10) {
                arrayList.add(next);
            }
        }
    }

    public static ArrayList g(Object obj, LinkedList linkedList, p308oi.l lVar, p308oi.l lVar2) {
        if (obj == null) {
            a(97);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        InterfaceC1068a interfaceC1068a = (InterfaceC1068a) lVar.invoke(obj);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            InterfaceC1068a interfaceC1068a2 = (InterfaceC1068a) lVar.invoke(next);
            if (obj == next) {
                it.remove();
            } else {
                c.a aVarJ = j(interfaceC1068a, interfaceC1068a2);
                if (aVarJ == c.a.OVERRIDABLE) {
                    arrayList.add(next);
                    it.remove();
                } else if (aVarJ == c.a.CONFLICT) {
                    lVar2.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    public static c i(InterfaceC1068a interfaceC1068a, InterfaceC1068a interfaceC1068a2) {
        boolean z10;
        c cVarC;
        if (interfaceC1068a == null) {
            a(38);
            throw null;
        }
        if (interfaceC1068a2 == null) {
            a(39);
            throw null;
        }
        boolean z11 = interfaceC1068a instanceof InterfaceC1088v;
        if ((z11 && !(interfaceC1068a2 instanceof InterfaceC1088v)) || (((z10 = interfaceC1068a instanceof U)) && !(interfaceC1068a2 instanceof U))) {
            return c.c("Member kind mismatch");
        }
        if (!z11 && !z10) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + interfaceC1068a);
        }
        if (!interfaceC1068a.getName().equals(interfaceC1068a2.getName())) {
            return c.c("Name mismatch");
        }
        if ((interfaceC1068a.O() == null) != (interfaceC1068a2.O() == null)) {
            cVarC = c.c("Receiver presence mismatch");
        } else {
            cVarC = interfaceC1068a.g().size() != interfaceC1068a2.g().size() ? c.c("Value parameter number mismatch") : null;
        }
        if (cVarC != null) {
            return cVarC;
        }
        return null;
    }

    public static c.a j(InterfaceC1068a interfaceC1068a, InterfaceC1068a interfaceC1068a2) {
        l lVar = f58877e;
        c.a aVarB = lVar.l(interfaceC1068a2, interfaceC1068a, null).b();
        c.a aVarB2 = lVar.m(interfaceC1068a, interfaceC1068a2, null, false).b();
        c.a aVar = c.a.OVERRIDABLE;
        if (aVarB == aVar && aVarB2 == aVar) {
            return aVar;
        }
        c.a aVar2 = c.a.CONFLICT;
        return (aVarB == aVar2 || aVarB2 == aVar2) ? aVar2 : c.a.INCOMPATIBLE;
    }

    public static boolean k(InterfaceC1068a interfaceC1068a, InterfaceC1068a interfaceC1068a2) {
        if (interfaceC1068a == null) {
            a(65);
            throw null;
        }
        if (interfaceC1068a2 == null) {
            a(66);
            throw null;
        }
        AbstractC6333z returnType = interfaceC1068a.getReturnType();
        AbstractC6333z returnType2 = interfaceC1068a2.getReturnType();
        if (!p(interfaceC1068a, interfaceC1068a2)) {
            return false;
        }
        X xF = f58877e.f(interfaceC1068a.getTypeParameters(), interfaceC1068a2.getTypeParameters());
        if (interfaceC1068a instanceof InterfaceC1088v) {
            return o(interfaceC1068a, returnType, interfaceC1068a2, returnType2, xF);
        }
        if (!(interfaceC1068a instanceof U)) {
            throw new IllegalArgumentException("Unexpected callable: " + interfaceC1068a.getClass());
        }
        U u9 = (U) interfaceC1068a;
        U u10 = (U) interfaceC1068a2;
        W wE = u9.e();
        W wE2 = u10.e();
        if (!((wE == null || wE2 == null) ? true : p(wE, wE2))) {
            return false;
        }
        if (u9.N() && u10.N()) {
            return C6313e.e(xF, returnType.K0(), returnType2.K0());
        }
        return (u9.N() || !u10.N()) && o(interfaceC1068a, returnType, interfaceC1068a2, returnType2, xF);
    }

    public static boolean o(InterfaceC1068a interfaceC1068a, AbstractC6333z abstractC6333z, InterfaceC1068a interfaceC1068a2, AbstractC6333z abstractC6333z2, X x10) {
        if (interfaceC1068a == null) {
            a(71);
            throw null;
        }
        if (abstractC6333z == null) {
            a(72);
            throw null;
        }
        if (interfaceC1068a2 == null) {
            a(73);
            throw null;
        }
        if (abstractC6333z2 != null) {
            return C6313e.i(C6313e.f77044a, x10, abstractC6333z.K0(), abstractC6333z2.K0());
        }
        a(74);
        throw null;
    }

    public static boolean p(InterfaceC1068a interfaceC1068a, InterfaceC1068a interfaceC1068a2) {
        if (interfaceC1068a == null) {
            a(67);
            throw null;
        }
        if (interfaceC1068a2 != null) {
            Integer numB = C1084q.b(interfaceC1068a.getVisibility(), interfaceC1068a2.getVisibility());
            return numB == null || numB.intValue() >= 0;
        }
        a(68);
        throw null;
    }

    public static boolean q(InterfaceC1068a interfaceC1068a, InterfaceC1068a interfaceC1068a2) {
        if (interfaceC1068a == null) {
            a(13);
            throw null;
        }
        if (interfaceC1068a2 == null) {
            a(14);
            throw null;
        }
        boolean zEquals = interfaceC1068a.equals(interfaceC1068a2);
        f fVar = f.f58873a;
        if (!zEquals && fVar.a(interfaceC1068a.a(), interfaceC1068a2.a(), false)) {
            return true;
        }
        InterfaceC1068a interfaceC1068aA = interfaceC1068a2.a();
        int i10 = h.f58874a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        h.b(interfaceC1068a.a(), linkedHashSet);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (fVar.a(interfaceC1068aA, (InterfaceC1068a) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static void r(InterfaceC1069b interfaceC1069b, Oi.a.C0159a c0159a) {
        r rVar;
        r rVarD;
        r rVar2;
        if (interfaceC1069b == null) {
            a(105);
            throw null;
        }
        for (InterfaceC1069b interfaceC1069b2 : interfaceC1069b.k()) {
            if (interfaceC1069b2.getVisibility() == C1084q.f3458g) {
                r(interfaceC1069b2, c0159a);
            }
        }
        if (interfaceC1069b.getVisibility() != C1084q.f3458g) {
            return;
        }
        Collection<? extends InterfaceC1069b> collectionK = interfaceC1069b.k();
        if (collectionK == null) {
            a(107);
            throw null;
        }
        if (!collectionK.isEmpty()) {
            Iterator<? extends InterfaceC1069b> it = collectionK.iterator();
            loop3: while (true) {
                rVar = null;
                while (true) {
                    if (!it.hasNext()) {
                        break loop3;
                    }
                    r visibility = it.next().getVisibility();
                    if (rVar != null) {
                        Integer numB = C1084q.b(visibility, rVar);
                        if (numB != null) {
                            if (numB.intValue() > 0) {
                            }
                        }
                    }
                    rVar = visibility;
                }
            }
            if (rVar == null) {
                rVarD = null;
                break;
            }
            Iterator<? extends InterfaceC1069b> it2 = collectionK.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    rVarD = rVar;
                    break;
                }
                Integer numB2 = C1084q.b(rVar, it2.next().getVisibility());
                if (numB2 == null || numB2.intValue() < 0) {
                    rVarD = null;
                    break;
                }
            }
        } else {
            rVarD = C1084q.l;
        }
        if (rVarD == null) {
            rVarD = null;
            break;
        }
        if (interfaceC1069b.getKind() == InterfaceC1069b.a.FAKE_OVERRIDE) {
            for (InterfaceC1069b interfaceC1069b3 : collectionK) {
                if (interfaceC1069b3.p() != B.ABSTRACT && !interfaceC1069b3.getVisibility().equals(rVarD)) {
                    rVarD = null;
                    break;
                }
            }
        } else {
            rVarD = rVarD.d();
        }
        if (rVarD == null) {
            if (c0159a != null) {
                c0159a.invoke(interfaceC1069b);
            }
            rVar2 = C1084q.f3456e;
        } else {
            rVar2 = rVarD;
        }
        if (interfaceC1069b instanceof T) {
            T t9 = (T) interfaceC1069b;
            if (rVar2 == null) {
                T.I0(20);
                throw null;
            }
            t9.f6445k = rVar2;
            Iterator it3 = ((U) interfaceC1069b).v().iterator();
            while (it3.hasNext()) {
                r((Ei.T) it3.next(), rVarD == null ? null : c0159a);
            }
            return;
        }
        if (interfaceC1069b instanceof D) {
            D d10 = (D) interfaceC1069b;
            if (rVar2 != null) {
                d10.f6358x = rVar2;
                return;
            } else {
                D.I0(10);
                throw null;
            }
        }
        S s10 = (S) interfaceC1069b;
        s10.l = rVar2;
        if (rVar2 != s10.V().getVisibility()) {
            s10.f6424e = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <H> H s(Collection<H> collection, p308oi.l<H, InterfaceC1068a> lVar) {
        H h3;
        if (collection.size() == 1) {
            H h10 = (H) v.a0(collection);
            if (h10 != null) {
                return h10;
            }
            a(78);
            throw null;
        }
        ArrayList arrayList = new ArrayList(2);
        ArrayList arrayList2 = new ArrayList(p.A(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(lVar.invoke(it.next()));
        }
        H h11 = (H) v.a0(collection);
        InterfaceC1068a interfaceC1068a = (InterfaceC1068a) lVar.invoke(h11);
        for (H h12 : collection) {
            InterfaceC1068a interfaceC1068a2 = (InterfaceC1068a) lVar.invoke(h12);
            if (interfaceC1068a2 == null) {
                a(69);
                throw null;
            }
            Iterator it2 = arrayList2.iterator();
            do {
                if (!it2.hasNext()) {
                    arrayList.add(h12);
                    break;
                }
            } while (k(interfaceC1068a2, (InterfaceC1068a) it2.next()));
            if (k(interfaceC1068a2, interfaceC1068a) && !k(interfaceC1068a, interfaceC1068a2)) {
                h11 = h12;
            }
        }
        if (arrayList.isEmpty()) {
            if (h11 != null) {
                return h11;
            }
            a(79);
            throw null;
        }
        if (arrayList.size() == 1) {
            H h13 = (H) v.a0(arrayList);
            if (h13 != null) {
                return h13;
            }
            a(80);
            throw null;
        }
        Iterator it3 = arrayList.iterator();
        do {
            if (!it3.hasNext()) {
                h3 = null;
                break;
            }
            h3 = (H) it3.next();
        } while (L0.a.n(((InterfaceC1068a) lVar.invoke(h3)).getReturnType()));
        if (h3 != null) {
            return h3;
        }
        H h14 = (H) v.a0(arrayList);
        if (h14 != null) {
            return h14;
        }
        a(82);
        throw null;
    }

    public final X f(List<g0> list, List<g0> list2) {
        if (list == null) {
            a(40);
            throw null;
        }
        if (list2 == null) {
            a(41);
            throw null;
        }
        boolean zIsEmpty = list.isEmpty();
        g.a kotlinTypeRefiner = this.f58879a;
        d.a aVar = this.f58881c;
        e.a kotlinTypePreparator = this.f58880b;
        if (zIsEmpty) {
            o oVar = new o(null, aVar, kotlinTypeRefiner, kotlinTypePreparator);
            kotlin.jvm.internal.l.g(kotlinTypePreparator, "kotlinTypePreparator");
            kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
            return new X(true, true, oVar, kotlinTypePreparator, kotlinTypeRefiner);
        }
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            map.put(list.get(i10).i(), list2.get(i10).i());
        }
        o oVar2 = new o(map, aVar, kotlinTypeRefiner, kotlinTypePreparator);
        kotlin.jvm.internal.l.g(kotlinTypePreparator, "kotlinTypePreparator");
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new X(true, true, oVar2, kotlinTypePreparator, kotlinTypeRefiner);
    }

    public final void h(f fVar, Collection collection, Collection collection2, InterfaceC1072e interfaceC1072e, AbstractC4927f abstractC4927f) {
        Integer numB;
        if (fVar == null) {
            a(50);
            throw null;
        }
        if (collection == null) {
            a(51);
            throw null;
        }
        if (collection2 == null) {
            a(52);
            throw null;
        }
        if (interfaceC1072e == null) {
            a(53);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            InterfaceC1069b interfaceC1069b = (InterfaceC1069b) it.next();
            if (interfaceC1069b == null) {
                a(57);
                throw null;
            }
            ArrayList arrayList = new ArrayList(collection.size());
            Dj.e eVar = new Dj.e();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                InterfaceC1069b interfaceC1069b2 = (InterfaceC1069b) it2.next();
                c.a aVarB = l(interfaceC1069b2, interfaceC1069b, interfaceC1072e).b();
                boolean z10 = !C1084q.e(interfaceC1069b2.getVisibility()) && C1084q.c(C1084q.f3464n, interfaceC1069b2, interfaceC1069b) == null;
                int i10 = b.f58883b[aVarB.ordinal()];
                if (i10 == 1) {
                    if (z10) {
                        eVar.add(interfaceC1069b2);
                    }
                    arrayList.add(interfaceC1069b2);
                } else if (i10 == 2) {
                    if (z10) {
                        abstractC4927f.G0(interfaceC1069b2, interfaceC1069b);
                    }
                    arrayList.add(interfaceC1069b2);
                }
            }
            abstractC4927f.c1(interfaceC1069b, eVar);
            linkedHashSet.removeAll(arrayList);
        }
        if (linkedHashSet.size() >= 2) {
            InterfaceC1078k interfaceC1078kD = ((InterfaceC1069b) linkedHashSet.iterator().next()).d();
            if (!linkedHashSet.isEmpty()) {
                Iterator it3 = linkedHashSet.iterator();
                while (it3.hasNext()) {
                    if (((InterfaceC1069b) it3.next()).d() != interfaceC1078kD) {
                        LinkedList<InterfaceC1069b> linkedList = new LinkedList(linkedHashSet);
                        while (!linkedList.isEmpty()) {
                            linkedList.isEmpty();
                            InterfaceC1069b interfaceC1069b3 = null;
                            for (InterfaceC1069b interfaceC1069b4 : linkedList) {
                                if (interfaceC1069b3 == null || ((numB = C1084q.b(interfaceC1069b3.getVisibility(), interfaceC1069b4.getVisibility())) != null && numB.intValue() < 0)) {
                                    interfaceC1069b3 = interfaceC1069b4;
                                }
                            }
                            kotlin.jvm.internal.l.d(interfaceC1069b3);
                            e(g(interfaceC1069b3, linkedList, new n(), new F(abstractC4927f, 2, interfaceC1069b3)), interfaceC1072e, abstractC4927f);
                        }
                        return;
                    }
                }
            }
        }
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            e(Collections.singleton((InterfaceC1069b) it4.next()), interfaceC1072e, abstractC4927f);
        }
    }

    public final c l(InterfaceC1068a interfaceC1068a, InterfaceC1068a interfaceC1068a2, InterfaceC1072e interfaceC1072e) {
        if (interfaceC1068a == null) {
            a(19);
            throw null;
        }
        if (interfaceC1068a2 != null) {
            return m(interfaceC1068a, interfaceC1068a2, interfaceC1072e, false);
        }
        a(20);
        throw null;
    }

    public final c m(InterfaceC1068a interfaceC1068a, InterfaceC1068a interfaceC1068a2, InterfaceC1072e interfaceC1072e, boolean z10) {
        if (interfaceC1068a == null) {
            a(22);
            throw null;
        }
        if (interfaceC1068a2 == null) {
            a(23);
            throw null;
        }
        c cVarN = n(interfaceC1068a, interfaceC1068a2, z10);
        boolean z11 = cVarN.b() == c.a.OVERRIDABLE;
        List<i> list = f58876d;
        for (i iVar : list) {
            if (iVar.a() != i.a.CONFLICTS_ONLY && (!z11 || iVar.a() != i.a.SUCCESS_ONLY)) {
                int i10 = b.f58882a[iVar.b(interfaceC1068a, interfaceC1068a2, interfaceC1072e).ordinal()];
                if (i10 == 1) {
                    z11 = true;
                } else if (i10 == 2) {
                    return c.c("External condition");
                }
            }
        }
        if (!z11) {
            return cVarN;
        }
        for (i iVar2 : list) {
            if (iVar2.a() == i.a.CONFLICTS_ONLY) {
                int i11 = b.f58882a[iVar2.b(interfaceC1068a, interfaceC1068a2, interfaceC1072e).ordinal()];
                if (i11 == 1) {
                    throw new IllegalStateException("Contract violation in " + iVar2.getClass().getName() + " condition. It's not supposed to end with success");
                }
                if (i11 == 2) {
                    return c.c("External condition");
                }
            }
        }
        c cVar = c.f58885c;
        if (cVar != null) {
            return cVar;
        }
        c.a(0);
        throw null;
    }

    public final c n(InterfaceC1068a interfaceC1068a, InterfaceC1068a interfaceC1068a2, boolean z10) {
        if (interfaceC1068a == null) {
            a(28);
            throw null;
        }
        if (interfaceC1068a2 == null) {
            a(29);
            throw null;
        }
        c cVarI = i(interfaceC1068a, interfaceC1068a2);
        if (cVarI != null) {
            return cVarI;
        }
        ArrayList arrayListD = d(interfaceC1068a);
        ArrayList arrayListD2 = d(interfaceC1068a2);
        List<g0> typeParameters = interfaceC1068a.getTypeParameters();
        List<g0> typeParameters2 = interfaceC1068a2.getTypeParameters();
        if (typeParameters.size() != typeParameters2.size()) {
            for (int i10 = 0; i10 < arrayListD.size(); i10++) {
                if (!d.f77903a.c((AbstractC6333z) arrayListD.get(i10), (AbstractC6333z) arrayListD2.get(i10))) {
                    return c.c("Type parameter number mismatch");
                }
            }
            return new c(c.a.CONFLICT, "Type parameter number mismatch");
        }
        X xF = f(typeParameters, typeParameters2);
        for (int i11 = 0; i11 < typeParameters.size(); i11++) {
            g0 g0Var = typeParameters.get(i11);
            g0 g0Var2 = typeParameters2.get(i11);
            if (g0Var == null) {
                a(47);
                throw null;
            }
            if (g0Var2 == null) {
                a(48);
                throw null;
            }
            List<AbstractC6333z> upperBounds = g0Var.getUpperBounds();
            ArrayList arrayList = new ArrayList(g0Var2.getUpperBounds());
            if (upperBounds.size() == arrayList.size()) {
                for (AbstractC6333z abstractC6333z : upperBounds) {
                    ListIterator listIterator = arrayList.listIterator();
                    do {
                        if (listIterator.hasNext()) {
                        }
                    } while (!b(abstractC6333z, (AbstractC6333z) listIterator.next(), xF));
                    listIterator.remove();
                }
            }
            return c.c("Type parameter bounds mismatch");
        }
        for (int i12 = 0; i12 < arrayListD.size(); i12++) {
            if (!b((AbstractC6333z) arrayListD.get(i12), (AbstractC6333z) arrayListD2.get(i12), xF)) {
                return c.c("Value parameter type mismatch");
            }
        }
        if ((interfaceC1068a instanceof InterfaceC1088v) && (interfaceC1068a2 instanceof InterfaceC1088v) && ((InterfaceC1088v) interfaceC1068a).isSuspend() != ((InterfaceC1088v) interfaceC1068a2).isSuspend()) {
            return new c(c.a.CONFLICT, "Incompatible suspendability");
        }
        if (z10) {
            AbstractC6333z returnType = interfaceC1068a.getReturnType();
            AbstractC6333z returnType2 = interfaceC1068a2.getReturnType();
            if (returnType != null && returnType2 != null && ((!p133g1.c.l(returnType2) || !p133g1.c.l(returnType)) && !C6313e.i(C6313e.f77044a, xF, returnType2.K0(), returnType.K0()))) {
                return new c(c.a.CONFLICT, "Return type mismatch");
            }
        }
        c cVar = c.f58885c;
        if (cVar != null) {
            return cVar;
        }
        c.a(0);
        throw null;
    }
}
