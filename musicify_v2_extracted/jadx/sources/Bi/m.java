package Bi;

import Ei.C1087u;
import Ei.D;
import Ei.I;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.U;
import Ei.W;
import Hi.K;
import Hi.N;
import com.apple.android.music.playback.BR;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import p426uj.AbstractC6333z;
import p426uj.C;
import p426uj.H;
import p426uj.Y;
import p426uj.f0;
import p426uj.m0;
import p426uj.o0;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p087dj.f f1460e = p087dj.f.q("<built-ins module>");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public N f1461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p408tj.i<a> f1462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p408tj.g<p087dj.f, InterfaceC1072e> f1463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p408tj.c f1464d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final EnumMap f1465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashMap f1466b;

        public a() {
            throw null;
        }

        public a(EnumMap enumMap, HashMap map, HashMap map2) {
            this.f1465a = enumMap;
            this.f1466b = map2;
        }
    }

    public m(p408tj.c cVar) {
        this.f1464d = cVar;
        cVar.c(new j(this, 0));
        this.f1462b = new tj.c.h(cVar, new k(this));
        this.f1463c = cVar.e(new l(this, 0));
    }

    public static boolean A(InterfaceC1078k interfaceC1078k) {
        if (interfaceC1078k != null) {
            return p151gj.h.i(interfaceC1078k, c.class, false) != null;
        }
        a(9);
        throw null;
    }

    public static boolean B(AbstractC6333z abstractC6333z, p087dj.d dVar) {
        if (abstractC6333z == null) {
            a(97);
            throw null;
        }
        if (dVar != null) {
            return J(abstractC6333z.n0(), dVar);
        }
        a(98);
        throw null;
    }

    public static boolean C(AbstractC6333z abstractC6333z, p087dj.d dVar) {
        if (dVar != null) {
            return B(abstractC6333z, dVar) && !abstractC6333z.I0();
        }
        a(135);
        throw null;
    }

    public static boolean D(InterfaceC1088v interfaceC1088v) {
        if (interfaceC1088v.a().getAnnotations().c0(s.a.f1534m)) {
            return true;
        }
        if (!(interfaceC1088v instanceof U)) {
            return false;
        }
        U u9 = (U) interfaceC1088v;
        boolean zN = u9.N();
        Hi.U getter = u9.getGetter();
        W wE = u9.e();
        if (getter == null || !D(getter)) {
            return false;
        }
        if (zN) {
            return wE != null && D(wE);
        }
        return true;
    }

    public static boolean E(AbstractC6333z abstractC6333z, p087dj.d dVar) {
        if (dVar != null) {
            return !abstractC6333z.I0() && B(abstractC6333z, dVar);
        }
        a(106);
        throw null;
    }

    public static boolean F(AbstractC6333z abstractC6333z) {
        if (abstractC6333z == null) {
            a(BR.explanation);
            throw null;
        }
        if (abstractC6333z != null) {
            return B(abstractC6333z, s.a.f1521b) && !m0.e(abstractC6333z);
        }
        a(138);
        throw null;
    }

    public static boolean G(AbstractC6333z abstractC6333z) {
        if (abstractC6333z != null) {
            InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
            return (interfaceC1075hD == null || s(interfaceC1075hD) == null) ? false : true;
        }
        a(91);
        throw null;
    }

    public static boolean H(AbstractC6333z abstractC6333z) {
        if (abstractC6333z == null) {
            a(94);
            throw null;
        }
        if (abstractC6333z.I0()) {
            return false;
        }
        InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
        if (!(interfaceC1075hD instanceof InterfaceC1072e)) {
            return false;
        }
        InterfaceC1072e interfaceC1072e = (InterfaceC1072e) interfaceC1075hD;
        if (interfaceC1072e != null) {
            return u(interfaceC1072e) != null;
        }
        a(96);
        throw null;
    }

    public static boolean I(AbstractC6333z abstractC6333z) {
        return E(abstractC6333z, s.a.f1528f);
    }

    public static boolean J(Y y10, p087dj.d dVar) {
        if (y10 == null) {
            a(101);
            throw null;
        }
        if (dVar != null) {
            InterfaceC1075h interfaceC1075hD = y10.d();
            return (interfaceC1075hD instanceof InterfaceC1072e) && b((InterfaceC1072e) interfaceC1075hD, dVar);
        }
        a(102);
        throw null;
    }

    public static boolean K(InterfaceC1075h interfaceC1075h) {
        if (interfaceC1075h == null) {
            a(10);
            throw null;
        }
        for (InterfaceC1078k interfaceC1078kD = interfaceC1075h; interfaceC1078kD != null; interfaceC1078kD = interfaceC1078kD.d()) {
            if (interfaceC1078kD instanceof I) {
                return ((I) interfaceC1078kD).c().c(s.f1487k);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 11 && i10 != 13 && i10 != 15 && i10 != 69 && i10 != 74 && i10 != 81 && i10 != 84 && i10 != 86 && i10 != 87) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 11 && i10 != 13 && i10 != 15 && i10 != 69 && i10 != 74 && i10 != 81 && i10 != 84 && i10 != 86 && i10 != 87) {
            switch (i10) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    i11 = 2;
                    break;
                default:
                    switch (i10) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            i11 = 2;
                            break;
                        default:
                            switch (i10) {
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    i11 = 2;
                                    break;
                                default:
                                    switch (i10) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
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
            case 72:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 9:
            case 10:
            case 76:
            case 77:
            case 89:
            case 96:
            case 103:
            case 107:
            case 108:
            case 143:
            case BR.footnote /* 146 */:
            case BR.forceLyricsButtonEnabled /* 147 */:
            case BR.frequencyTxt /* 149 */:
            case BR.hasOwnerRequestedToFollow /* 157 */:
            case BR.hasPrevious /* 158 */:
            case BR.hasProfile /* 159 */:
            case BR.hasVariation /* 160 */:
                objArr[0] = "descriptor";
                break;
            case 12:
            case 98:
            case 100:
            case 102:
            case 104:
            case 106:
            case 135:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case 54:
            case 88:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 97:
            case 99:
            case 105:
            case 109:
            case 110:
            case 111:
            case 113:
            case 114:
            case 115:
            case BR.displayTextTitle /* 116 */:
            case BR.downloaded /* 117 */:
            case BR.drawableResId /* 118 */:
            case BR.duration /* 119 */:
            case 120:
            case 121:
            case 122:
            case BR.elapsedTimeFormatted /* 123 */:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case BR.errorMode /* 133 */:
            case 134:
            case BR.explanation /* 136 */:
            case BR.explicit /* 137 */:
            case 138:
            case BR.extendGradientColor /* 139 */:
            case 140:
            case 141:
            case 142:
            case 144:
            case BR.footerAction /* 145 */:
            case BR.foregroundDrawable /* 148 */:
            case BR.friendsSetting /* 150 */:
            case BR.fullName /* 151 */:
            case BR.genre /* 152 */:
            case BR.gradientColorOverride /* 153 */:
            case BR.hasArtistLink /* 154 */:
            case BR.hasCollab /* 155 */:
            case BR.hasNext /* 156 */:
            case BR.heroArtwork /* 162 */:
                objArr[0] = "type";
                break;
            case 47:
                objArr[0] = "classSimpleName";
                break;
            case 68:
            case 70:
                objArr[0] = "arrayType";
                break;
            case 71:
                objArr[0] = "notNullArrayType";
                break;
            case 73:
                objArr[0] = "primitiveType";
                break;
            case 75:
                objArr[0] = "kotlinType";
                break;
            case 78:
            case 82:
                objArr[0] = "projectionType";
                break;
            case 79:
            case 83:
            case 85:
                objArr[0] = "argument";
                break;
            case 80:
                objArr[0] = "annotations";
                break;
            case 101:
                objArr[0] = "typeConstructor";
                break;
            case 112:
                objArr[0] = "classDescriptor";
                break;
            case BR.height /* 161 */:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i10 == 11) {
            objArr[1] = "getBuiltInsPackageScope";
        } else if (i10 == 13) {
            objArr[1] = "getBuiltInClassByFqName";
        } else if (i10 == 15) {
            objArr[1] = "getBuiltInClassByName";
        } else if (i10 == 69) {
            objArr[1] = "getArrayElementType";
        } else if (i10 == 74) {
            objArr[1] = "getPrimitiveArrayKotlinType";
        } else if (i10 == 81 || i10 == 84) {
            objArr[1] = "getArrayType";
        } else if (i10 == 86) {
            objArr[1] = "getEnumType";
        } else if (i10 != 87) {
            switch (i10) {
                case 3:
                    objArr[1] = "getAdditionalClassPartsProvider";
                    break;
                case 4:
                    objArr[1] = "getPlatformDependentDeclarationFilter";
                    break;
                case 5:
                    objArr[1] = "getClassDescriptorFactories";
                    break;
                case 6:
                    objArr[1] = "getStorageManager";
                    break;
                case 7:
                    objArr[1] = "getBuiltInsModule";
                    break;
                case 8:
                    objArr[1] = "getBuiltInPackagesImportedByDefault";
                    break;
                default:
                    switch (i10) {
                        case 18:
                            objArr[1] = "getSuspendFunction";
                            break;
                        case 19:
                            objArr[1] = "getKFunction";
                            break;
                        case 20:
                            objArr[1] = "getKSuspendFunction";
                            break;
                        case 21:
                            objArr[1] = "getKClass";
                            break;
                        case 22:
                            objArr[1] = "getKType";
                            break;
                        case 23:
                            objArr[1] = "getKCallable";
                            break;
                        case 24:
                            objArr[1] = "getKProperty";
                            break;
                        case 25:
                            objArr[1] = "getKProperty0";
                            break;
                        case 26:
                            objArr[1] = "getKProperty1";
                            break;
                        case 27:
                            objArr[1] = "getKProperty2";
                            break;
                        case 28:
                            objArr[1] = "getKMutableProperty0";
                            break;
                        case 29:
                            objArr[1] = "getKMutableProperty1";
                            break;
                        case 30:
                            objArr[1] = "getKMutableProperty2";
                            break;
                        case 31:
                            objArr[1] = "getIterator";
                            break;
                        case 32:
                            objArr[1] = "getIterable";
                            break;
                        case 33:
                            objArr[1] = "getMutableIterable";
                            break;
                        case 34:
                            objArr[1] = "getMutableIterator";
                            break;
                        case 35:
                            objArr[1] = "getCollection";
                            break;
                        case 36:
                            objArr[1] = "getMutableCollection";
                            break;
                        case 37:
                            objArr[1] = "getList";
                            break;
                        case 38:
                            objArr[1] = "getMutableList";
                            break;
                        case 39:
                            objArr[1] = "getSet";
                            break;
                        case 40:
                            objArr[1] = "getMutableSet";
                            break;
                        case 41:
                            objArr[1] = "getMap";
                            break;
                        case 42:
                            objArr[1] = "getMutableMap";
                            break;
                        case 43:
                            objArr[1] = "getMapEntry";
                            break;
                        case 44:
                            objArr[1] = "getMutableMapEntry";
                            break;
                        case 45:
                            objArr[1] = "getListIterator";
                            break;
                        case 46:
                            objArr[1] = "getMutableListIterator";
                            break;
                        default:
                            switch (i10) {
                                case 48:
                                    objArr[1] = "getBuiltInTypeByClassName";
                                    break;
                                case 49:
                                    objArr[1] = "getNothingType";
                                    break;
                                case 50:
                                    objArr[1] = "getNullableNothingType";
                                    break;
                                case 51:
                                    objArr[1] = "getAnyType";
                                    break;
                                case 52:
                                    objArr[1] = "getNullableAnyType";
                                    break;
                                case 53:
                                    objArr[1] = "getDefaultBound";
                                    break;
                                default:
                                    switch (i10) {
                                        case 55:
                                            objArr[1] = "getPrimitiveKotlinType";
                                            break;
                                        case 56:
                                            objArr[1] = "getNumberType";
                                            break;
                                        case 57:
                                            objArr[1] = "getByteType";
                                            break;
                                        case 58:
                                            objArr[1] = "getShortType";
                                            break;
                                        case 59:
                                            objArr[1] = "getIntType";
                                            break;
                                        case 60:
                                            objArr[1] = "getLongType";
                                            break;
                                        case 61:
                                            objArr[1] = "getFloatType";
                                            break;
                                        case 62:
                                            objArr[1] = "getDoubleType";
                                            break;
                                        case 63:
                                            objArr[1] = "getCharType";
                                            break;
                                        case 64:
                                            objArr[1] = "getBooleanType";
                                            break;
                                        case 65:
                                            objArr[1] = "getUnitType";
                                            break;
                                        case 66:
                                            objArr[1] = "getStringType";
                                            break;
                                        case 67:
                                            objArr[1] = "getIterableType";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "getAnnotationType";
        }
        switch (i10) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                break;
            case 9:
                objArr[2] = "isBuiltIn";
                break;
            case 10:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 47:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 54:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 68:
                objArr[2] = "getArrayElementType";
                break;
            case 70:
                objArr[2] = "getArrayElementTypeOrNull";
                break;
            case 71:
            case 72:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 73:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 75:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 76:
            case 93:
                objArr[2] = "getPrimitiveType";
                break;
            case 77:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 78:
            case 79:
            case 80:
            case 82:
            case 83:
                objArr[2] = "getArrayType";
                break;
            case 85:
                objArr[2] = "getEnumType";
                break;
            case 88:
                objArr[2] = "isArray";
                break;
            case 89:
            case 90:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 91:
                objArr[2] = "isPrimitiveArray";
                break;
            case 92:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 94:
                objArr[2] = "isPrimitiveType";
                break;
            case 95:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 96:
                objArr[2] = "isPrimitiveClass";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 101:
            case 102:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 103:
            case 104:
                objArr[2] = "classFqNameEquals";
                break;
            case 105:
            case 106:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 107:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case 108:
            case 109:
                objArr[2] = "isAny";
                break;
            case 110:
            case 112:
                objArr[2] = "isBoolean";
                break;
            case 111:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 113:
                objArr[2] = "isNumber";
                break;
            case 114:
                objArr[2] = "isChar";
                break;
            case 115:
                objArr[2] = "isCharOrNullableChar";
                break;
            case BR.displayTextTitle /* 116 */:
                objArr[2] = "isInt";
                break;
            case BR.downloaded /* 117 */:
                objArr[2] = "isByte";
                break;
            case BR.drawableResId /* 118 */:
                objArr[2] = "isLong";
                break;
            case BR.duration /* 119 */:
                objArr[2] = "isLongOrNullableLong";
                break;
            case 120:
                objArr[2] = "isShort";
                break;
            case 121:
                objArr[2] = "isFloat";
                break;
            case 122:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case BR.elapsedTimeFormatted /* 123 */:
                objArr[2] = "isDouble";
                break;
            case 124:
                objArr[2] = "isUByte";
                break;
            case 125:
                objArr[2] = "isUShort";
                break;
            case 126:
                objArr[2] = "isUInt";
                break;
            case 127:
                objArr[2] = "isULong";
                break;
            case 128:
                objArr[2] = "isUByteArray";
                break;
            case 129:
                objArr[2] = "isUShortArray";
                break;
            case 130:
                objArr[2] = "isUIntArray";
                break;
            case 131:
                objArr[2] = "isULongArray";
                break;
            case 132:
                objArr[2] = "isUnsignedArrayType";
                break;
            case BR.errorMode /* 133 */:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 134:
            case 135:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case BR.explanation /* 136 */:
                objArr[2] = "isNothing";
                break;
            case BR.explicit /* 137 */:
                objArr[2] = "isNullableNothing";
                break;
            case 138:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case BR.extendGradientColor /* 139 */:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case 140:
                objArr[2] = "isNullableAny";
                break;
            case 141:
                objArr[2] = "isDefaultBound";
                break;
            case 142:
                objArr[2] = "isUnit";
                break;
            case 143:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 144:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case BR.footerAction /* 145 */:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case BR.footnote /* 146 */:
                objArr[2] = "isMemberOfAny";
                break;
            case BR.forceLyricsButtonEnabled /* 147 */:
            case BR.foregroundDrawable /* 148 */:
                objArr[2] = "isEnum";
                break;
            case BR.frequencyTxt /* 149 */:
            case BR.friendsSetting /* 150 */:
                objArr[2] = "isComparable";
                break;
            case BR.fullName /* 151 */:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case BR.genre /* 152 */:
                objArr[2] = "isListOrNullableList";
                break;
            case BR.gradientColorOverride /* 153 */:
                objArr[2] = "isSetOrNullableSet";
                break;
            case BR.hasArtistLink /* 154 */:
                objArr[2] = "isMapOrNullableMap";
                break;
            case BR.hasCollab /* 155 */:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case BR.hasNext /* 156 */:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case BR.hasOwnerRequestedToFollow /* 157 */:
                objArr[2] = "isThrowable";
                break;
            case BR.hasPrevious /* 158 */:
                objArr[2] = "isKClass";
                break;
            case BR.hasProfile /* 159 */:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case BR.hasVariation /* 160 */:
                objArr[2] = "isCloneable";
                break;
            case BR.height /* 161 */:
                objArr[2] = "isDeprecated";
                break;
            case BR.heroArtwork /* 162 */:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 13 && i10 != 15 && i10 != 69 && i10 != 74 && i10 != 81 && i10 != 84 && i10 != 86 && i10 != 87) {
            switch (i10) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    switch (i10) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            break;
                        default:
                            switch (i10) {
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    break;
                                default:
                                    switch (i10) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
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

    public static boolean b(InterfaceC1072e interfaceC1072e, p087dj.d dVar) {
        if (interfaceC1072e == null) {
            a(103);
            throw null;
        }
        if (dVar != null) {
            return interfaceC1072e.getName().equals(dVar.f()) && dVar.equals(p151gj.h.g(interfaceC1072e));
        }
        a(104);
        throw null;
    }

    public static p s(InterfaceC1075h interfaceC1075h) {
        if (interfaceC1075h == null) {
            a(77);
            throw null;
        }
        if (s.a.f1522b0.contains(interfaceC1075h.getName())) {
            return (p) s.a.f1526d0.get(p151gj.h.g(interfaceC1075h));
        }
        return null;
    }

    public static p u(InterfaceC1072e interfaceC1072e) {
        if (interfaceC1072e == null) {
            a(76);
            throw null;
        }
        if (s.a.f1520a0.contains(interfaceC1072e.getName())) {
            return (p) s.a.f1524c0.get(p151gj.h.g(interfaceC1072e));
        }
        return null;
    }

    public static boolean y(AbstractC6333z abstractC6333z) {
        if (abstractC6333z != null) {
            return B(abstractC6333z, s.a.f1519a);
        }
        a(BR.extendGradientColor);
        throw null;
    }

    public static boolean z(AbstractC6333z abstractC6333z) {
        if (abstractC6333z != null) {
            return B(abstractC6333z, s.a.f1529g);
        }
        a(88);
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [ai.k, java.lang.Object] */
    public final void c(boolean z10) {
        p087dj.f moduleName = f1460e;
        kotlin.jvm.internal.l.g(moduleName, "moduleName");
        p408tj.c cVar = this.f1464d;
        N n10 = new N(moduleName, cVar, this, 48);
        this.f1461a = n10;
        b.f1448a.getClass();
        n10.f6409h = ((b) b.a.f1450b.getValue()).a(cVar, this.f1461a, m(), q(), d(), z10);
        N n11 = this.f1461a;
        n11.getClass();
        n11.f6408g = new K(p042bi.n.m0(new N[]{n11}), 0);
    }

    public Gi.a d() {
        return Gi.a.C0059a.f5507a;
    }

    public final H e() {
        H hM = k("Any").m();
        if (hM != null) {
            return hM;
        }
        a(51);
        throw null;
    }

    public final AbstractC6333z f(AbstractC6333z abstractC6333z) {
        if (abstractC6333z == null) {
            a(68);
            throw null;
        }
        AbstractC6333z abstractC6333zG = g(abstractC6333z);
        if (abstractC6333zG != null) {
            return abstractC6333zG;
        }
        throw new IllegalStateException("not array: " + abstractC6333z);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    public final AbstractC6333z g(AbstractC6333z abstractC6333z) {
        p087dj.b bVarF;
        p087dj.b bVar;
        InterfaceC1072e interfaceC1072eA;
        H hM;
        if (abstractC6333z == null) {
            a(70);
            throw null;
        }
        if (!z(abstractC6333z)) {
            o0 o0VarG = m0.g(abstractC6333z, false);
            AbstractC6333z abstractC6333z2 = (AbstractC6333z) this.f1462b.invoke().f1466b.get(o0VarG);
            if (abstractC6333z2 != null) {
                return abstractC6333z2;
            }
            int i10 = p151gj.h.f58874a;
            InterfaceC1075h interfaceC1075hD = o0VarG.n0().d();
            D dE = interfaceC1075hD == null ? null : p151gj.h.e(interfaceC1075hD);
            if (dE != null) {
                InterfaceC1075h interfaceC1075hD2 = o0VarG.n0().d();
                if (interfaceC1075hD2 == null) {
                    hM = null;
                } else {
                    Set<p087dj.f> set = w.f1548a;
                    p087dj.f name = interfaceC1075hD2.getName();
                    kotlin.jvm.internal.l.g(name, "name");
                    if (!w.f1552e.contains(name) || (bVarF = p232kj.d.f(interfaceC1075hD2)) == null || (bVar = w.f1550c.get(bVarF)) == null || (interfaceC1072eA = C1087u.a(dE, bVar)) == null) {
                        hM = null;
                    } else {
                        hM = interfaceC1072eA.m();
                    }
                }
                if (hM != null) {
                    return hM;
                }
            }
        } else if (abstractC6333z.y().size() == 1) {
            return abstractC6333z.y().get(0).getType();
        }
        return null;
    }

    public final H h(p0 p0Var, AbstractC6333z abstractC6333z, Fi.g gVar) {
        if (p0Var == null) {
            a(78);
            throw null;
        }
        if (abstractC6333z != null) {
            return C.b(Gj.p.i(gVar), k("Array"), Collections.singletonList(new f0(abstractC6333z, p0Var)));
        }
        a(79);
        throw null;
    }

    public final H i(p0 p0Var, o0 o0Var) {
        if (p0Var == null) {
            a(82);
            throw null;
        }
        if (o0Var != null) {
            return h(p0Var, o0Var, Fi.g.a.f4448a);
        }
        a(83);
        throw null;
    }

    public final InterfaceC1072e j(p087dj.c cVar) {
        if (cVar == null) {
            a(12);
            throw null;
        }
        InterfaceC1072e interfaceC1072eN = Bj.a.n(l(), cVar, Mi.c.FROM_BUILTINS);
        if (interfaceC1072eN != null) {
            return interfaceC1072eN;
        }
        a(13);
        throw null;
    }

    public final InterfaceC1072e k(String str) {
        if (str != null) {
            return (InterfaceC1072e) ((tj.c.k) this.f1463c).invoke(p087dj.f.o(str));
        }
        a(14);
        throw null;
    }

    public final N l() {
        this.f1461a.getClass();
        N n10 = this.f1461a;
        if (n10 != null) {
            return n10;
        }
        a(7);
        throw null;
    }

    public Iterable<Gi.b> m() {
        List listSingletonList = Collections.singletonList(new Ci.a(this.f1464d, l()));
        if (listSingletonList != null) {
            return listSingletonList;
        }
        a(5);
        throw null;
    }

    public final H n() {
        H hP = p();
        if (hP != null) {
            return hP;
        }
        a(53);
        throw null;
    }

    public final H o() {
        H hM = k("Nothing").m();
        if (hM != null) {
            return hM;
        }
        a(49);
        throw null;
    }

    public final H p() {
        H hL0 = e().L0(true);
        if (hL0 != null) {
            return hL0;
        }
        a(52);
        throw null;
    }

    public Gi.c q() {
        return Gi.c.b.f5509a;
    }

    public final H r(p pVar) {
        if (pVar == null) {
            a(73);
            throw null;
        }
        H h3 = (H) this.f1462b.invoke().f1465a.get(pVar);
        if (h3 != null) {
            return h3;
        }
        a(74);
        throw null;
    }

    public final H t(p pVar) {
        if (pVar == null) {
            a(54);
            throw null;
        }
        H hM = k(pVar.p().e()).m();
        if (hM != null) {
            return hM;
        }
        a(55);
        throw null;
    }

    public final H v() {
        H hM = k("String").m();
        if (hM != null) {
            return hM;
        }
        a(66);
        throw null;
    }

    public final InterfaceC1072e w(int i10) {
        return j(s.f1482f.a(p087dj.f.o(Ci.f.d.f2189c.f2185b + i10)));
    }

    public final H x() {
        H hM = k("Unit").m();
        if (hM != null) {
            return hM;
        }
        a(65);
        throw null;
    }
}
