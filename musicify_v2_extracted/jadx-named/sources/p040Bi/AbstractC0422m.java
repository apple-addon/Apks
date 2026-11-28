package p040Bi;

import bi.C10075n;
import com.apple.android.music.playback.C13449BR;
import dj.C18163b;
import dj.C18164c;
import dj.C18165d;
import dj.C18167f;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p041Bj.C0433a;
import p062Ci.AbstractC0649f;
import p062Ci.C0644a;
import p106Ei.C1167u;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1126W;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1168v;
import p127Fi.InterfaceC1441g;
import p148Gi.InterfaceC1704a;
import p148Gi.InterfaceC1705b;
import p148Gi.InterfaceC1706c;
import p149Gj.C1725p;
import p168Hi.C1987K;
import p168Hi.C1990N;
import p168Hi.C1996U;
import p271Mi.EnumC3767c;
import p659gj.C18789h;
import p738kj.C19955d;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.C23576f0;
import p903uj.C23590m0;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23563Y;
import tj.C23360c;
import tj.InterfaceC23364g;
import tj.InterfaceC23366i;

/* JADX INFO: renamed from: Bi.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0422m {

    /* JADX INFO: renamed from: e */
    public static final C18167f f1448e = C18167f.m24184q("<built-ins module>");

    /* JADX INFO: renamed from: a */
    public C1990N f1449a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC23366i<a> f1450b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC23364g<C18167f, InterfaceC1138e> f1451c;

    /* JADX INFO: renamed from: d */
    public final C23360c f1452d;

    /* JADX INFO: renamed from: Bi.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final EnumMap f1453a;

        /* JADX INFO: renamed from: b */
        public final HashMap f1454b;

        public a() {
            throw null;
        }

        public a(EnumMap enumMap, HashMap map, HashMap map2) {
            this.f1453a = enumMap;
            this.f1454b = map2;
        }
    }

    public AbstractC0422m(C23360c c23360c) {
        this.f1452d = c23360c;
        c23360c.mo29656c(new C0419j(this, 0));
        this.f1450b = new C23360c.h(c23360c, new C0420k(this));
        this.f1451c = c23360c.m29658e(new C0421l(this, 0));
    }

    /* JADX INFO: renamed from: A */
    public static boolean m754A(InterfaceC1150k interfaceC1150k) {
        if (interfaceC1150k != null) {
            return C18789h.m24933i(interfaceC1150k, InterfaceC0412c.class, false) != null;
        }
        m765a(9);
        throw null;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m755B(AbstractC23607z abstractC23607z, C18165d c18165d) {
        if (abstractC23607z == null) {
            m765a(97);
            throw null;
        }
        if (c18165d != null) {
            return m763J(abstractC23607z.mo25157n0(), c18165d);
        }
        m765a(98);
        throw null;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m756C(AbstractC23607z abstractC23607z, C18165d c18165d) {
        if (c18165d != null) {
            return m755B(abstractC23607z, c18165d) && !abstractC23607z.mo9719I0();
        }
        m765a(135);
        throw null;
    }

    /* JADX INFO: renamed from: D */
    public static boolean m757D(InterfaceC1168v interfaceC1168v) {
        if (interfaceC1168v.mo1846a().getAnnotations().mo2478c0(C0428s.a.f1524m)) {
            return true;
        }
        if (!(interfaceC1168v instanceof InterfaceC1124U)) {
            return false;
        }
        InterfaceC1124U interfaceC1124U = (InterfaceC1124U) interfaceC1168v;
        boolean zMo1909N = interfaceC1124U.mo1909N();
        C1996U getter = interfaceC1124U.getGetter();
        InterfaceC1126W interfaceC1126WMo1848e = interfaceC1124U.mo1848e();
        if (getter == null || !m757D(getter)) {
            return false;
        }
        if (zMo1909N) {
            return interfaceC1126WMo1848e != null && m757D(interfaceC1126WMo1848e);
        }
        return true;
    }

    /* JADX INFO: renamed from: E */
    public static boolean m758E(AbstractC23607z abstractC23607z, C18165d c18165d) {
        if (c18165d != null) {
            return !abstractC23607z.mo9719I0() && m755B(abstractC23607z, c18165d);
        }
        m765a(106);
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m759F(AbstractC23607z abstractC23607z) {
        if (abstractC23607z == null) {
            m765a(C13449BR.explanation);
            throw null;
        }
        if (abstractC23607z != null) {
            return m755B(abstractC23607z, C0428s.a.f1510b) && !C23590m0.m29947e(abstractC23607z);
        }
        m765a(138);
        throw null;
    }

    /* JADX INFO: renamed from: G */
    public static boolean m760G(AbstractC23607z abstractC23607z) {
        if (abstractC23607z != null) {
            InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
            return (interfaceC1144hMo1235d == null || m767s(interfaceC1144hMo1235d) == null) ? false : true;
        }
        m765a(91);
        throw null;
    }

    /* JADX INFO: renamed from: H */
    public static boolean m761H(AbstractC23607z abstractC23607z) {
        if (abstractC23607z == null) {
            m765a(94);
            throw null;
        }
        if (abstractC23607z.mo9719I0()) {
            return false;
        }
        InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
        if (!(interfaceC1144hMo1235d instanceof InterfaceC1138e)) {
            return false;
        }
        InterfaceC1138e interfaceC1138e = (InterfaceC1138e) interfaceC1144hMo1235d;
        if (interfaceC1138e != null) {
            return m768u(interfaceC1138e) != null;
        }
        m765a(96);
        throw null;
    }

    /* JADX INFO: renamed from: I */
    public static boolean m762I(AbstractC23607z abstractC23607z) {
        return m758E(abstractC23607z, C0428s.a.f1517f);
    }

    /* JADX INFO: renamed from: J */
    public static boolean m763J(InterfaceC23563Y interfaceC23563Y, C18165d c18165d) {
        if (interfaceC23563Y == null) {
            m765a(101);
            throw null;
        }
        if (c18165d != null) {
            InterfaceC1144h interfaceC1144hMo1235d = interfaceC23563Y.mo1235d();
            return (interfaceC1144hMo1235d instanceof InterfaceC1138e) && m766b((InterfaceC1138e) interfaceC1144hMo1235d, c18165d);
        }
        m765a(102);
        throw null;
    }

    /* JADX INFO: renamed from: K */
    public static boolean m764K(InterfaceC1144h interfaceC1144h) {
        if (interfaceC1144h == null) {
            m765a(10);
            throw null;
        }
        for (InterfaceC1150k interfaceC1150kMo1223d = interfaceC1144h; interfaceC1150kMo1223d != null; interfaceC1150kMo1223d = interfaceC1150kMo1223d.mo1223d()) {
            if (interfaceC1150kMo1223d instanceof InterfaceC1113I) {
                return ((InterfaceC1113I) interfaceC1150kMo1223d).mo1823c().m24170c(C0428s.f1475k);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m765a(int i10) {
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
            case C13449BR.footnote /* 146 */:
            case C13449BR.forceLyricsButtonEnabled /* 147 */:
            case C13449BR.frequencyTxt /* 149 */:
            case C13449BR.hasOwnerRequestedToFollow /* 157 */:
            case C13449BR.hasPrevious /* 158 */:
            case C13449BR.hasProfile /* 159 */:
            case C13449BR.hasVariation /* 160 */:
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
            case C13449BR.displayTextTitle /* 116 */:
            case C13449BR.downloaded /* 117 */:
            case C13449BR.drawableResId /* 118 */:
            case C13449BR.duration /* 119 */:
            case 120:
            case 121:
            case 122:
            case C13449BR.elapsedTimeFormatted /* 123 */:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case C13449BR.errorMode /* 133 */:
            case 134:
            case C13449BR.explanation /* 136 */:
            case C13449BR.explicit /* 137 */:
            case 138:
            case C13449BR.extendGradientColor /* 139 */:
            case 140:
            case 141:
            case 142:
            case 144:
            case C13449BR.footerAction /* 145 */:
            case C13449BR.foregroundDrawable /* 148 */:
            case C13449BR.friendsSetting /* 150 */:
            case C13449BR.fullName /* 151 */:
            case C13449BR.genre /* 152 */:
            case C13449BR.gradientColorOverride /* 153 */:
            case C13449BR.hasArtistLink /* 154 */:
            case C13449BR.hasCollab /* 155 */:
            case C13449BR.hasNext /* 156 */:
            case C13449BR.heroArtwork /* 162 */:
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
            case C13449BR.height /* 161 */:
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
            case C13449BR.displayTextTitle /* 116 */:
                objArr[2] = "isInt";
                break;
            case C13449BR.downloaded /* 117 */:
                objArr[2] = "isByte";
                break;
            case C13449BR.drawableResId /* 118 */:
                objArr[2] = "isLong";
                break;
            case C13449BR.duration /* 119 */:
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
            case C13449BR.elapsedTimeFormatted /* 123 */:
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
            case C13449BR.errorMode /* 133 */:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 134:
            case 135:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case C13449BR.explanation /* 136 */:
                objArr[2] = "isNothing";
                break;
            case C13449BR.explicit /* 137 */:
                objArr[2] = "isNullableNothing";
                break;
            case 138:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case C13449BR.extendGradientColor /* 139 */:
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
            case C13449BR.footerAction /* 145 */:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case C13449BR.footnote /* 146 */:
                objArr[2] = "isMemberOfAny";
                break;
            case C13449BR.forceLyricsButtonEnabled /* 147 */:
            case C13449BR.foregroundDrawable /* 148 */:
                objArr[2] = "isEnum";
                break;
            case C13449BR.frequencyTxt /* 149 */:
            case C13449BR.friendsSetting /* 150 */:
                objArr[2] = "isComparable";
                break;
            case C13449BR.fullName /* 151 */:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case C13449BR.genre /* 152 */:
                objArr[2] = "isListOrNullableList";
                break;
            case C13449BR.gradientColorOverride /* 153 */:
                objArr[2] = "isSetOrNullableSet";
                break;
            case C13449BR.hasArtistLink /* 154 */:
                objArr[2] = "isMapOrNullableMap";
                break;
            case C13449BR.hasCollab /* 155 */:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case C13449BR.hasNext /* 156 */:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case C13449BR.hasOwnerRequestedToFollow /* 157 */:
                objArr[2] = "isThrowable";
                break;
            case C13449BR.hasPrevious /* 158 */:
                objArr[2] = "isKClass";
                break;
            case C13449BR.hasProfile /* 159 */:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case C13449BR.hasVariation /* 160 */:
                objArr[2] = "isCloneable";
                break;
            case C13449BR.height /* 161 */:
                objArr[2] = "isDeprecated";
                break;
            case C13449BR.heroArtwork /* 162 */:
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

    /* JADX INFO: renamed from: b */
    public static boolean m766b(InterfaceC1138e interfaceC1138e, C18165d c18165d) {
        if (interfaceC1138e == null) {
            m765a(103);
            throw null;
        }
        if (c18165d != null) {
            return interfaceC1138e.getName().equals(c18165d.m24177f()) && c18165d.equals(C18789h.m24931g(interfaceC1138e));
        }
        m765a(104);
        throw null;
    }

    /* JADX INFO: renamed from: s */
    public static EnumC0425p m767s(InterfaceC1144h interfaceC1144h) {
        if (interfaceC1144h == null) {
            m765a(77);
            throw null;
        }
        if (C0428s.a.f1511b0.contains(interfaceC1144h.getName())) {
            return (EnumC0425p) C0428s.a.f1515d0.get(C18789h.m24931g(interfaceC1144h));
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public static EnumC0425p m768u(InterfaceC1138e interfaceC1138e) {
        if (interfaceC1138e == null) {
            m765a(76);
            throw null;
        }
        if (C0428s.a.f1509a0.contains(interfaceC1138e.getName())) {
            return (EnumC0425p) C0428s.a.f1513c0.get(C18789h.m24931g(interfaceC1138e));
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m769y(AbstractC23607z abstractC23607z) {
        if (abstractC23607z != null) {
            return m755B(abstractC23607z, C0428s.a.f1508a);
        }
        m765a(C13449BR.extendGradientColor);
        throw null;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m770z(AbstractC23607z abstractC23607z) {
        if (abstractC23607z != null) {
            return m755B(abstractC23607z, C0428s.a.f1518g);
        }
        m765a(88);
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [ai.k, java.lang.Object] */
    /* JADX INFO: renamed from: c */
    public final void m771c(boolean z10) {
        C18167f moduleName = f1448e;
        C19981l.m26525g(moduleName, "moduleName");
        C23360c c23360c = this.f1452d;
        C1990N c1990n = new C1990N(moduleName, c23360c, this, 48);
        this.f1449a = c1990n;
        InterfaceC0411b.f1436a.getClass();
        c1990n.f6466h = ((InterfaceC0411b) InterfaceC0411b.a.f1438b.getValue()).mo732a(c23360c, this.f1449a, mo781m(), mo785q(), mo772d(), z10);
        C1990N c1990n2 = this.f1449a;
        c1990n2.getClass();
        c1990n2.f6465g = new C1987K(C10075n.m14379m0(new C1990N[]{c1990n2}), 0);
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC1704a mo772d() {
        return InterfaceC1704a.a.f5553a;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC23547H m773e() {
        AbstractC23547H abstractC23547HMo1865m = m779k("Any").mo1865m();
        if (abstractC23547HMo1865m != null) {
            return abstractC23547HMo1865m;
        }
        m765a(51);
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC23607z m774f(AbstractC23607z abstractC23607z) {
        if (abstractC23607z == null) {
            m765a(68);
            throw null;
        }
        AbstractC23607z abstractC23607zM775g = m775g(abstractC23607z);
        if (abstractC23607zM775g != null) {
            return abstractC23607zM775g;
        }
        throw new IllegalStateException("not array: " + abstractC23607z);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    /* JADX INFO: renamed from: g */
    public final AbstractC23607z m775g(AbstractC23607z abstractC23607z) {
        C18163b c18163bM26452f;
        C18163b c18163b;
        InterfaceC1138e interfaceC1138eM1964a;
        AbstractC23547H abstractC23547HMo1865m;
        if (abstractC23607z == null) {
            m765a(70);
            throw null;
        }
        if (!m770z(abstractC23607z)) {
            AbstractC23594o0 abstractC23594o0M29949g = C23590m0.m29949g(abstractC23607z, false);
            AbstractC23607z abstractC23607z2 = (AbstractC23607z) this.f1450b.invoke().f1454b.get(abstractC23594o0M29949g);
            if (abstractC23607z2 != null) {
                return abstractC23607z2;
            }
            int i10 = C18789h.f60434a;
            InterfaceC1144h interfaceC1144hMo1235d = abstractC23594o0M29949g.mo25157n0().mo1235d();
            InterfaceC1108D interfaceC1108DM24929e = interfaceC1144hMo1235d == null ? null : C18789h.m24929e(interfaceC1144hMo1235d);
            if (interfaceC1108DM24929e != null) {
                InterfaceC1144h interfaceC1144hMo1235d2 = abstractC23594o0M29949g.mo25157n0().mo1235d();
                if (interfaceC1144hMo1235d2 == null) {
                    abstractC23547HMo1865m = null;
                } else {
                    Set<C18167f> set = C0432w.f1539a;
                    C18167f name = interfaceC1144hMo1235d2.getName();
                    C19981l.m26525g(name, "name");
                    if (!C0432w.f1543e.contains(name) || (c18163bM26452f = C19955d.m26452f(interfaceC1144hMo1235d2)) == null || (c18163b = C0432w.f1541c.get(c18163bM26452f)) == null || (interfaceC1138eM1964a = C1167u.m1964a(interfaceC1108DM24929e, c18163b)) == null) {
                        abstractC23547HMo1865m = null;
                    } else {
                        abstractC23547HMo1865m = interfaceC1138eM1964a.mo1865m();
                    }
                }
                if (abstractC23547HMo1865m != null) {
                    return abstractC23547HMo1865m;
                }
            }
        } else if (abstractC23607z.mo25158y().size() == 1) {
            return abstractC23607z.mo25158y().get(0).getType();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC23547H m776h(EnumC23596p0 enumC23596p0, AbstractC23607z abstractC23607z, InterfaceC1441g interfaceC1441g) {
        if (enumC23596p0 == null) {
            m765a(78);
            throw null;
        }
        if (abstractC23607z != null) {
            return C23542C.m29869b(C1725p.m2949i(interfaceC1441g), m779k("Array"), Collections.singletonList(new C23576f0(abstractC23607z, enumC23596p0)));
        }
        m765a(79);
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC23547H m777i(EnumC23596p0 enumC23596p0, AbstractC23594o0 abstractC23594o0) {
        if (enumC23596p0 == null) {
            m765a(82);
            throw null;
        }
        if (abstractC23594o0 != null) {
            return m776h(enumC23596p0, abstractC23594o0, InterfaceC1441g.a.f4468a);
        }
        m765a(83);
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC1138e m778j(C18164c c18164c) {
        if (c18164c == null) {
            m765a(12);
            throw null;
        }
        InterfaceC1138e interfaceC1138eM818n = C0433a.m818n(m780l(), c18164c, EnumC3767c.FROM_BUILTINS);
        if (interfaceC1138eM818n != null) {
            return interfaceC1138eM818n;
        }
        m765a(13);
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceC1138e m779k(String str) {
        if (str != null) {
            return (InterfaceC1138e) ((C23360c.k) this.f1451c).invoke(C18167f.m24182o(str));
        }
        m765a(14);
        throw null;
    }

    /* JADX INFO: renamed from: l */
    public final C1990N m780l() {
        this.f1449a.getClass();
        C1990N c1990n = this.f1449a;
        if (c1990n != null) {
            return c1990n;
        }
        m765a(7);
        throw null;
    }

    /* JADX INFO: renamed from: m */
    public Iterable<InterfaceC1705b> mo781m() {
        List listSingletonList = Collections.singletonList(new C0644a(this.f1452d, m780l()));
        if (listSingletonList != null) {
            return listSingletonList;
        }
        m765a(5);
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC23547H m782n() {
        AbstractC23547H abstractC23547HM784p = m784p();
        if (abstractC23547HM784p != null) {
            return abstractC23547HM784p;
        }
        m765a(53);
        throw null;
    }

    /* JADX INFO: renamed from: o */
    public final AbstractC23547H m783o() {
        AbstractC23547H abstractC23547HMo1865m = m779k("Nothing").mo1865m();
        if (abstractC23547HMo1865m != null) {
            return abstractC23547HMo1865m;
        }
        m765a(49);
        throw null;
    }

    /* JADX INFO: renamed from: p */
    public final AbstractC23547H m784p() {
        AbstractC23547H abstractC23547HMo8493L0 = m773e().mo8493L0(true);
        if (abstractC23547HMo8493L0 != null) {
            return abstractC23547HMo8493L0;
        }
        m765a(52);
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public InterfaceC1706c mo785q() {
        return InterfaceC1706c.b.f5555a;
    }

    /* JADX INFO: renamed from: r */
    public final AbstractC23547H m786r(EnumC0425p enumC0425p) {
        if (enumC0425p == null) {
            m765a(73);
            throw null;
        }
        AbstractC23547H abstractC23547H = (AbstractC23547H) this.f1450b.invoke().f1453a.get(enumC0425p);
        if (abstractC23547H != null) {
            return abstractC23547H;
        }
        m765a(74);
        throw null;
    }

    /* JADX INFO: renamed from: t */
    public final AbstractC23547H m787t(EnumC0425p enumC0425p) {
        if (enumC0425p == null) {
            m765a(54);
            throw null;
        }
        AbstractC23547H abstractC23547HMo1865m = m779k(enumC0425p.m796p().m24185e()).mo1865m();
        if (abstractC23547HMo1865m != null) {
            return abstractC23547HMo1865m;
        }
        m765a(55);
        throw null;
    }

    /* JADX INFO: renamed from: v */
    public final AbstractC23547H m788v() {
        AbstractC23547H abstractC23547HMo1865m = m779k("String").mo1865m();
        if (abstractC23547HMo1865m != null) {
            return abstractC23547HMo1865m;
        }
        m765a(66);
        throw null;
    }

    /* JADX INFO: renamed from: w */
    public final InterfaceC1138e m789w(int i10) {
        return m778j(C0428s.f1470f.m24168a(C18167f.m24182o(AbstractC0649f.d.f2187c.f2183b + i10)));
    }

    /* JADX INFO: renamed from: x */
    public final AbstractC23547H m790x() {
        AbstractC23547H abstractC23547HMo1865m = m779k("Unit").mo1865m();
        if (abstractC23547HMo1865m != null) {
            return abstractC23547HMo1865m;
        }
        m765a(65);
        throw null;
    }
}
