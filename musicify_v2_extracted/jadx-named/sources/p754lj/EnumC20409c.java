package p754lj;

import dj.C18164c;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p040Bi.EnumC0425p;
import p174I3.C2212d;

/* JADX INFO: renamed from: lj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC20409c {
    BOOLEAN(EnumC0425p.BOOLEAN, "boolean", "Z", "java.lang.Boolean"),
    CHAR(EnumC0425p.CHAR, "char", "C", "java.lang.Character"),
    BYTE(EnumC0425p.BYTE, "byte", "B", "java.lang.Byte"),
    SHORT(EnumC0425p.SHORT, "short", "S", "java.lang.Short"),
    INT(EnumC0425p.INT, "int", "I", "java.lang.Integer"),
    FLOAT(EnumC0425p.FLOAT, "float", "F", "java.lang.Float"),
    LONG(EnumC0425p.LONG, "long", "J", "java.lang.Long"),
    DOUBLE(EnumC0425p.DOUBLE, "double", "D", "java.lang.Double");

    private final String desc;
    private final String name;
    private final EnumC0425p primitiveType;
    private final C18164c wrapperFqName;
    private static final Map<String, EnumC20409c> TYPE_BY_NAME = new HashMap();
    private static final Map<EnumC0425p, EnumC20409c> TYPE_BY_PRIMITIVE_TYPE = new EnumMap(EnumC0425p.class);
    private static final Map<String, EnumC20409c> TYPE_BY_DESC = new HashMap();
    private static final Set<String> WRAPPER_CLASS_INTERNAL_NAMES = new HashSet();
    private static final Map<String, String> OWNER_TO_BOXING_METHOD_DESCRIPTOR = new HashMap();

    static {
        for (EnumC20409c enumC20409c : values()) {
            TYPE_BY_NAME.put(enumC20409c.m26905o(), enumC20409c);
            TYPE_BY_PRIMITIVE_TYPE.put(enumC20409c.m26906p(), enumC20409c);
            TYPE_BY_DESC.put(enumC20409c.m26904n(), enumC20409c);
            String strReplace = enumC20409c.wrapperFqName.f58406a.f58409a.replace('.', '/');
            WRAPPER_CLASS_INTERNAL_NAMES.add(strReplace);
            OWNER_TO_BOXING_METHOD_DESCRIPTOR.put(strReplace, C2212d.m3578e(new StringBuilder("("), enumC20409c.desc, ")L", strReplace, ";"));
        }
    }

    EnumC20409c(EnumC0425p enumC0425p, String str, String str2, String str3) {
        if (enumC0425p == null) {
            m26901a(8);
            throw null;
        }
        this.primitiveType = enumC0425p;
        this.name = str;
        this.desc = str2;
        this.wrapperFqName = new C18164c(str3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m26901a(int i10) {
        String str;
        int i11;
        if (i10 != 4 && i10 != 6) {
            switch (i10) {
                case 12:
                case 13:
                case 14:
                case 15:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 4 && i10 != 6) {
            switch (i10) {
                case 12:
                case 13:
                case 14:
                case 15:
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
            case 1:
                objArr[0] = "owner";
                break;
            case 2:
                objArr[0] = "methodDescriptor";
                break;
            case 3:
            case 9:
                objArr[0] = "name";
                break;
            case 4:
            case 6:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                break;
            case 5:
                objArr[0] = "type";
                break;
            case 7:
            case 10:
                objArr[0] = "desc";
                break;
            case 8:
                objArr[0] = "primitiveType";
                break;
            case 11:
                objArr[0] = "wrapperClassName";
                break;
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i10 != 4 && i10 != 6) {
            switch (i10) {
                case 12:
                    objArr[1] = "getPrimitiveType";
                    break;
                case 13:
                    objArr[1] = "getJavaKeywordName";
                    break;
                case 14:
                    objArr[1] = "getDesc";
                    break;
                case 15:
                    objArr[1] = "getWrapperFqName";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                    break;
            }
        } else {
            objArr[1] = "get";
        }
        switch (i10) {
            case 1:
            case 2:
                objArr[2] = "isBoxingMethodDescriptor";
                break;
            case 3:
            case 5:
                objArr[2] = "get";
                break;
            case 4:
            case 6:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "getByDesc";
                break;
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "isWrapperClassInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 6) {
            switch (i10) {
                case 12:
                case 13:
                case 14:
                case 15:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: e */
    public static EnumC20409c m26902e(EnumC0425p enumC0425p) {
        EnumC20409c enumC20409c = TYPE_BY_PRIMITIVE_TYPE.get(enumC0425p);
        if (enumC20409c != null) {
            return enumC20409c;
        }
        m26901a(6);
        throw null;
    }

    /* JADX INFO: renamed from: g */
    public static EnumC20409c m26903g(String str) {
        EnumC20409c enumC20409c = TYPE_BY_NAME.get(str);
        if (enumC20409c != null) {
            return enumC20409c;
        }
        throw new AssertionError("Non-primitive type name passed: ".concat(str));
    }

    /* JADX INFO: renamed from: n */
    public final String m26904n() {
        String str = this.desc;
        if (str != null) {
            return str;
        }
        m26901a(14);
        throw null;
    }

    /* JADX INFO: renamed from: o */
    public final String m26905o() {
        String str = this.name;
        if (str != null) {
            return str;
        }
        m26901a(13);
        throw null;
    }

    /* JADX INFO: renamed from: p */
    public final EnumC0425p m26906p() {
        EnumC0425p enumC0425p = this.primitiveType;
        if (enumC0425p != null) {
            return enumC0425p;
        }
        m26901a(12);
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public final C18164c m26907q() {
        C18164c c18164c = this.wrapperFqName;
        if (c18164c != null) {
            return c18164c;
        }
        m26901a(15);
        throw null;
    }
}
