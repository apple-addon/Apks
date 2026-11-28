package com.google.android.gms.internal.cast;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f53184a;

    static {
        char[] cArr = new char[80];
        f53184a = cArr;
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
        c(i10, sb2);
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
            C4494r6 c4494r6 = AbstractC4502s6.f53286b;
            sb2.append(C4553z1.a(new C4494r6(((String) obj).getBytes(Q6.f52973a))));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC4502s6) {
            sb2.append(": \"");
            sb2.append(C4553z1.a((AbstractC4502s6) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof K6) {
            sb2.append(" {");
            b((K6) obj, sb2, i10 + 2);
            sb2.append("\n");
            c(i10, sb2);
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj);
            return;
        }
        int i12 = i10 + 2;
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        a(i12, entry.getKey(), "key", sb2);
        a(i12, entry.getValue(), "value", sb2);
        sb2.append("\n");
        c(i10, sb2);
        sb2.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
    public static void b(K6 k10, StringBuilder sb2, int i10) {
        int i11;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = k10.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i12 = 0;
        while (true) {
            i11 = 3;
            if (i12 >= length) {
                break;
            }
            Method method3 = declaredMethods[i12];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i12++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i11);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                a(i10, K6.k(method2, k10, new Object[0]), strSubstring.substring(0, strSubstring.length() - 4), sb2);
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                a(i10, K6.k(method, k10, new Object[0]), strSubstring.substring(0, strSubstring.length() - 3), sb2);
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objK = K6.k(method4, k10, new Object[0]);
                    if (method5 == null) {
                        if (objK instanceof Boolean) {
                            if (((Boolean) objK).booleanValue()) {
                                a(i10, objK, strSubstring, sb2);
                            }
                        } else if (objK instanceof Integer) {
                            if (((Integer) objK).intValue() != 0) {
                                a(i10, objK, strSubstring, sb2);
                            }
                        } else if (objK instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objK).floatValue()) != 0) {
                                a(i10, objK, strSubstring, sb2);
                            }
                        } else if (!(objK instanceof Double)) {
                            if (objK instanceof String) {
                                zEquals = objK.equals("");
                            } else if (objK instanceof AbstractC4502s6) {
                                zEquals = objK.equals(AbstractC4502s6.f53286b);
                            } else if (objK instanceof i7) {
                                if (objK != ((i7) objK).o()) {
                                    a(i10, objK, strSubstring, sb2);
                                }
                            } else if (!(objK instanceof Enum) || ((Enum) objK).ordinal() != 0) {
                                a(i10, objK, strSubstring, sb2);
                            }
                            if (!zEquals) {
                                a(i10, objK, strSubstring, sb2);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objK).doubleValue()) != 0) {
                            a(i10, objK, strSubstring, sb2);
                        }
                    } else if (((Boolean) K6.k(method5, k10, new Object[0])).booleanValue()) {
                        a(i10, objK, strSubstring, sb2);
                    }
                }
            }
            i11 = 3;
        }
        if (k10 instanceof I6) {
            Iterator itB = ((I6) k10).zzb.b();
            if (itB.hasNext()) {
                throw null;
            }
        }
    }

    public static void c(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(f53184a, 0, i11);
            i10 -= i11;
        }
    }
}
