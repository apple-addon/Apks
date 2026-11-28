package Bd;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static Object a(p303od.g gVar) {
        Class<?> cls = gVar.f67370b;
        Class<?> clsP = g.p(cls);
        if (clsP == null) {
            if (gVar.x1() || gVar.Y0()) {
                return hd.p.a.NON_EMPTY;
            }
            if (cls == String.class) {
                return "";
            }
            Class<?> cls2 = gVar.f67370b;
            if (cls2 == Date.class || Date.class.isAssignableFrom(cls2)) {
                return new Date(0L);
            }
            if (cls2 != Calendar.class && !Calendar.class.isAssignableFrom(cls2)) {
                return null;
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTimeInMillis(0L);
            return gregorianCalendar;
        }
        if (clsP == Integer.TYPE) {
            return 0;
        }
        if (clsP == Long.TYPE) {
            return 0L;
        }
        if (clsP == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (clsP == Double.TYPE) {
            return Double.valueOf(0.0d);
        }
        if (clsP == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (clsP == Byte.TYPE) {
            return (byte) 0;
        }
        if (clsP == Short.TYPE) {
            return (short) 0;
        }
        if (clsP == Character.TYPE) {
            return (char) 0;
        }
        throw new IllegalArgumentException("Class " + clsP.getName() + " is not a primitive type");
    }

    public static String b(int i10, String str) {
        int length = str.length();
        if (length == i10) {
            return null;
        }
        char cCharAt = str.charAt(i10);
        char lowerCase = Character.toLowerCase(cCharAt);
        if (cCharAt == lowerCase) {
            return str.substring(i10);
        }
        StringBuilder sb2 = new StringBuilder(length - i10);
        sb2.append(lowerCase);
        while (true) {
            i10++;
            if (i10 >= length) {
                break;
            }
            char cCharAt2 = str.charAt(i10);
            char lowerCase2 = Character.toLowerCase(cCharAt2);
            if (cCharAt2 == lowerCase2) {
                sb2.append((CharSequence) str, i10, length);
                break;
            }
            sb2.append(lowerCase2);
        }
        return sb2.toString();
    }

    public static String c(p422ud.h hVar, String str, boolean z10) {
        if (!str.startsWith("is")) {
            return null;
        }
        Class<?> returnType = hVar.f76772e.getReturnType();
        if (returnType == Boolean.class || returnType == Boolean.TYPE) {
            return z10 ? e(2, str) : b(2, str);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007a  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        if (r2.startsWith("org.springframework.cglib") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
    
        if (r2.startsWith("groovy.lang") != false) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String d(p422ud.h r2, java.lang.String r3, boolean r4) {
        /*
            java.lang.String r0 = "get"
            boolean r0 = r3.startsWith(r0)
            r1 = 0
            if (r0 == 0) goto L84
            java.lang.String r0 = "getCallbacks"
            boolean r0 = r0.equals(r3)
            java.lang.reflect.Method r2 = r2.f76772e
            if (r0 == 0) goto L52
            java.lang.Class r2 = r2.getReturnType()
            boolean r0 = r2.isArray()
            if (r0 == 0) goto L77
            java.lang.Class r2 = r2.getComponentType()
            java.lang.annotation.Annotation[] r0 = Bd.g.f1245a
            java.lang.Package r2 = r2.getPackage()
            if (r2 != 0) goto L2b
            r2 = r1
            goto L2f
        L2b:
            java.lang.String r2 = r2.getName()
        L2f:
            if (r2 == 0) goto L77
            java.lang.String r0 = ".cglib"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L77
            java.lang.String r0 = "net.sf.cglib"
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L84
            java.lang.String r0 = "org.hibernate.repackage.cglib"
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L84
            java.lang.String r0 = "org.springframework.cglib"
            boolean r2 = r2.startsWith(r0)
            if (r2 == 0) goto L77
            goto L84
        L52:
            java.lang.String r0 = "getMetaClass"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L77
            java.lang.Class r2 = r2.getReturnType()
            java.lang.annotation.Annotation[] r0 = Bd.g.f1245a
            java.lang.Package r2 = r2.getPackage()
            if (r2 != 0) goto L68
            r2 = r1
            goto L6c
        L68:
            java.lang.String r2 = r2.getName()
        L6c:
            if (r2 == 0) goto L77
            java.lang.String r0 = "groovy.lang"
            boolean r2 = r2.startsWith(r0)
            if (r2 == 0) goto L77
            goto L84
        L77:
            r2 = 3
            if (r4 == 0) goto L7f
            java.lang.String r2 = e(r2, r3)
            return r2
        L7f:
            java.lang.String r2 = b(r2, r3)
            return r2
        L84:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Bd.e.d(ud.h, java.lang.String, boolean):java.lang.String");
    }

    public static String e(int i10, String str) {
        int length = str.length();
        if (length == i10) {
            return null;
        }
        char cCharAt = str.charAt(i10);
        char lowerCase = Character.toLowerCase(cCharAt);
        if (cCharAt == lowerCase) {
            return str.substring(i10);
        }
        int i11 = i10 + 1;
        if (i11 < length && Character.isUpperCase(str.charAt(i11))) {
            return str.substring(i10);
        }
        StringBuilder sb2 = new StringBuilder(length - i10);
        sb2.append(lowerCase);
        sb2.append((CharSequence) str, i11, length);
        return sb2.toString();
    }
}
