package p035Bd;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import p674hd.InterfaceC18946p;
import p798od.AbstractC21189g;
import p898ud.C23493h;

/* JADX INFO: renamed from: Bd.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0356e {
    /* JADX INFO: renamed from: a */
    public static Object m572a(AbstractC21189g abstractC21189g) {
        Class<?> cls = abstractC21189g.f69047b;
        Class<?> clsM592p = C0358g.m592p(cls);
        if (clsM592p == null) {
            if (abstractC21189g.mo255x1() || abstractC21189g.mo279Y0()) {
                return InterfaceC18946p.a.NON_EMPTY;
            }
            if (cls == String.class) {
                return "";
            }
            Class<?> cls2 = abstractC21189g.f69047b;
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
        if (clsM592p == Integer.TYPE) {
            return 0;
        }
        if (clsM592p == Long.TYPE) {
            return 0L;
        }
        if (clsM592p == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (clsM592p == Double.TYPE) {
            return Double.valueOf(0.0d);
        }
        if (clsM592p == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (clsM592p == Byte.TYPE) {
            return (byte) 0;
        }
        if (clsM592p == Short.TYPE) {
            return (short) 0;
        }
        if (clsM592p == Character.TYPE) {
            return (char) 0;
        }
        throw new IllegalArgumentException("Class " + clsM592p.getName() + " is not a primitive type");
    }

    /* JADX INFO: renamed from: b */
    public static String m573b(int i10, String str) {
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

    /* JADX INFO: renamed from: c */
    public static String m574c(C23493h c23493h, String str, boolean z10) {
        if (!str.startsWith("is")) {
            return null;
        }
        Class<?> returnType = c23493h.f78524e.getReturnType();
        if (returnType == Boolean.class || returnType == Boolean.TYPE) {
            return z10 ? m576e(2, str) : m573b(2, str);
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
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m575d(C23493h c23493h, String str, boolean z10) {
        if (str.startsWith("get")) {
            boolean zEquals = "getCallbacks".equals(str);
            Method method = c23493h.f78524e;
            if (!zEquals) {
                if ("getMetaClass".equals(str)) {
                    Class<?> returnType = method.getReturnType();
                    Annotation[] annotationArr = C0358g.f1227a;
                    Package r10 = returnType.getPackage();
                    String name = r10 == null ? null : r10.getName();
                    if (name != null) {
                    }
                }
                if (z10) {
                }
            }
            Class<?> returnType2 = method.getReturnType();
            if (returnType2.isArray()) {
                Class<?> componentType = returnType2.getComponentType();
                Annotation[] annotationArr2 = C0358g.f1227a;
                Package r11 = componentType.getPackage();
                String name2 = r11 == null ? null : r11.getName();
                if (name2 != null) {
                    if (name2.contains(".cglib")) {
                        if (!name2.startsWith("net.sf.cglib")) {
                            if (!name2.startsWith("org.hibernate.repackage.cglib")) {
                            }
                        }
                    }
                }
            }
            return z10 ? m576e(3, str) : m573b(3, str);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static String m576e(int i10, String str) {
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
