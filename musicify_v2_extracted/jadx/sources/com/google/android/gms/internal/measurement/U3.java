package com.google.android.gms.internal.measurement;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f53615a;

    static {
        char[] cArr = new char[80];
        f53615a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(int i10, Object obj, String str, StringBuilder sb2) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a(i10, it.next(), str, sb2);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a(i10, (Map.Entry) it2.next(), str, sb2);
            }
            return;
        }
        sb2.append('\n');
        b(i10, sb2);
        if (!str.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Character.toLowerCase(str.charAt(0)));
            for (int i11 = 1; i11 < str.length(); i11++) {
                char cCharAt = str.charAt(i11);
                if (Character.isUpperCase(cCharAt)) {
                    sb3.append("_");
                }
                sb3.append(Character.toLowerCase(cCharAt));
            }
            str = sb3.toString();
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            C4577c3 c4577c3 = X2.f53652b;
            sb2.append(C5335f0.J(new C4577c3(((String) obj).getBytes(C4709v3.f53901a))));
            sb2.append('\"');
            return;
        }
        if (obj instanceof X2) {
            sb2.append(": \"");
            sb2.append(C5335f0.J((X2) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC4695t3) {
            sb2.append(" {");
            c((AbstractC4695t3) obj, sb2, i10 + 2);
            sb2.append("\n");
            b(i10, sb2);
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj);
            return;
        }
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i12 = i10 + 2;
        a(i12, entry.getKey(), "key", sb2);
        a(i12, entry.getValue(), "value", sb2);
        sb2.append("\n");
        b(i10, sb2);
        sb2.append("}");
    }

    public static void b(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(f53615a, 0, i11);
            i10 -= i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:101:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:103:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:131:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x014c  */
    /* JADX WARN: Code duplicated, block: B:59:0x015e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0166  */
    /* JADX WARN: Code duplicated, block: B:63:0x016b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0174  */
    /* JADX WARN: Code duplicated, block: B:66:0x0177  */
    /* JADX WARN: Code duplicated, block: B:67:0x017a  */
    /* JADX WARN: Code duplicated, block: B:69:0x017e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0188  */
    /* JADX WARN: Code duplicated, block: B:74:0x018c  */
    /* JADX WARN: Code duplicated, block: B:77:0x019a  */
    /* JADX WARN: Code duplicated, block: B:79:0x019e  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:85:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:87:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c6  */
    public static void c(AbstractC4695t3 abstractC4695t3, StringBuilder sb2, int i10) {
        int i11;
        Method method;
        Method method2;
        Object objM;
        boolean zBooleanValue;
        boolean zEquals;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = abstractC4695t3.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i12 = 0;
        while (true) {
            i11 = 3;
            if (i12 >= length) {
                break;
            }
            Method method5 = declaredMethods[i12];
            if (!Modifier.isStatic(method5.getModifiers()) && method5.getName().length() >= 3) {
                if (method5.getName().startsWith("set")) {
                    hashSet.add(method5.getName());
                } else if (Modifier.isPublic(method5.getModifiers()) && method5.getParameterTypes().length == 0) {
                    if (method5.getName().startsWith("has")) {
                        map.put(method5.getName(), method5);
                    } else if (method5.getName().startsWith("get")) {
                        treeMap.put(method5.getName(), method5);
                    }
                }
            }
            i12++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i11);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method4 = (Method) entry.getValue()) != null && method4.getReturnType().equals(List.class)) {
                a(i10, AbstractC4695t3.m(method4, abstractC4695t3, new Object[0]), J3.F.c(4, 0, strSubstring), sb2);
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method3 = (Method) entry.getValue()) != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                a(i10, AbstractC4695t3.m(method3, abstractC4695t3, new Object[0]), J3.F.c(3, 0, strSubstring), sb2);
            } else if (hashSet.contains("set".concat(strSubstring))) {
                if (strSubstring.endsWith("Bytes")) {
                    if (!treeMap.containsKey("get" + J3.F.c(5, 0, strSubstring))) {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has".concat(strSubstring));
                        if (method != null) {
                            objM = AbstractC4695t3.m(method, abstractC4695t3, new Object[0]);
                            if (method2 == null) {
                                zBooleanValue = true;
                                if (objM instanceof Boolean) {
                                    if (((Boolean) objM).booleanValue()) {
                                        zEquals = false;
                                    } else {
                                        zEquals = true;
                                    }
                                } else if (objM instanceof Integer) {
                                    if (((Integer) objM).intValue() == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objM instanceof Float) {
                                    if (Float.floatToRawIntBits(((Float) objM).floatValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objM instanceof Double) {
                                    if (Double.doubleToRawLongBits(((Double) objM).doubleValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objM instanceof String) {
                                    zEquals = objM.equals("");
                                } else if (objM instanceof X2) {
                                    zEquals = objM.equals(X2.f53652b);
                                } else if ((objM instanceof T3) ? !((objM instanceof Enum) && ((Enum) objM).ordinal() == 0) : objM != ((T3) objM).a()) {
                                    zEquals = false;
                                } else {
                                    zEquals = true;
                                }
                                if (zEquals) {
                                    zBooleanValue = false;
                                }
                            } else {
                                zBooleanValue = ((Boolean) AbstractC4695t3.m(method2, abstractC4695t3, new Object[0])).booleanValue();
                            }
                            if (zBooleanValue) {
                                a(i10, objM, strSubstring, sb2);
                            }
                        }
                    }
                } else {
                    method = (Method) entry.getValue();
                    method2 = (Method) map.get("has".concat(strSubstring));
                    if (method != null) {
                        objM = AbstractC4695t3.m(method, abstractC4695t3, new Object[0]);
                        if (method2 == null) {
                            zBooleanValue = true;
                            if (objM instanceof Boolean) {
                                if (((Boolean) objM).booleanValue()) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objM instanceof Integer) {
                                if (((Integer) objM).intValue() == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objM instanceof Float) {
                                if (Float.floatToRawIntBits(((Float) objM).floatValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objM instanceof Double) {
                                if (Double.doubleToRawLongBits(((Double) objM).doubleValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objM instanceof String) {
                                zEquals = objM.equals("");
                            } else if (objM instanceof X2) {
                                zEquals = objM.equals(X2.f53652b);
                            } else if (objM instanceof T3) {
                                zEquals = false;
                            } else {
                                zEquals = false;
                            }
                            if (zEquals) {
                                zBooleanValue = false;
                            }
                        } else {
                            zBooleanValue = ((Boolean) AbstractC4695t3.m(method2, abstractC4695t3, new Object[0])).booleanValue();
                        }
                        if (zBooleanValue) {
                            a(i10, objM, strSubstring, sb2);
                        }
                    }
                }
            }
            i11 = 3;
        }
        if (abstractC4695t3 instanceof AbstractC4695t3.d) {
            Iterator<Map.Entry<T, Object>> itD = ((AbstractC4695t3.d) abstractC4695t3).zzc.d();
            if (itD.hasNext()) {
                throw new NoSuchMethodError();
            }
        }
        C4662o4 c4662o4 = abstractC4695t3.zzb;
        if (c4662o4 != null) {
            for (int i13 = 0; i13 < c4662o4.f53833a; i13++) {
                a(i10, c4662o4.f53835c[i13], String.valueOf(c4662o4.f53834b[i13] >>> 3), sb2);
            }
        }
    }
}
