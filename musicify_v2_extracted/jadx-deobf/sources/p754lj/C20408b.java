package p754lj;

import dj.C18163b;
import dj.C18164c;

/* JADX INFO: renamed from: lj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20408b {

    /* JADX INFO: renamed from: a */
    public final String f66193a;

    public C20408b(String str) {
        if (str != null) {
            this.f66193a = str;
        } else {
            m26896a(7);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m26896a(int i10) {
        String str;
        int i11;
        if (i10 != 3 && i10 != 5) {
            switch (i10) {
                case 8:
                case 9:
                case 10:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 3 && i10 != 5) {
            switch (i10) {
                case 8:
                case 9:
                case 10:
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
            case 2:
                objArr[0] = "classId";
                break;
            case 3:
            case 5:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                break;
            case 4:
            case 6:
                objArr[0] = "fqName";
                break;
            case 7:
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i10 == 3) {
            objArr[1] = "internalNameByClassId";
        } else if (i10 != 5) {
            switch (i10) {
                case 8:
                    objArr[1] = "getFqNameForClassNameWithoutDollars";
                    break;
                case 9:
                    objArr[1] = "getPackageFqName";
                    break;
                case 10:
                    objArr[1] = "getInternalName";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                    break;
            }
        } else {
            objArr[1] = "byFqNameWithoutInnerClasses";
        }
        switch (i10) {
            case 1:
                objArr[2] = "byClassId";
                break;
            case 2:
                objArr[2] = "internalNameByClassId";
                break;
            case 3:
            case 5:
            case 8:
            case 9:
            case 10:
                break;
            case 4:
            case 6:
                objArr[2] = "byFqNameWithoutInnerClasses";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "byInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 3 && i10 != 5) {
            switch (i10) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static C20408b m26897b(C18164c c18164c) {
        if (c18164c != null) {
            return new C20408b(c18164c.f58406a.f58409a.replace('.', '/'));
        }
        m26896a(4);
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public static C20408b m26898c(String str) {
        if (str != null) {
            return new C20408b(str);
        }
        m26896a(0);
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public static String m26899e(C18163b c18163b) {
        String strReplace = c18163b.f58403b.f58406a.f58409a.replace('.', '$');
        C18164c c18164c = c18163b.f58402a;
        if (!c18164c.f58406a.m24175c()) {
            strReplace = c18164c.f58406a.f58409a.replace('.', '/') + "/" + strReplace;
        }
        if (strReplace != null) {
            return strReplace;
        }
        m26896a(3);
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public final String m26900d() {
        String str = this.f66193a;
        if (str != null) {
            return str;
        }
        m26896a(10);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20408b.class != obj.getClass()) {
            return false;
        }
        return this.f66193a.equals(((C20408b) obj).f66193a);
    }

    public final int hashCode() {
        return this.f66193a.hashCode();
    }

    public final String toString() {
        return this.f66193a;
    }
}
