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

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.k7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16796k7 {

    /* JADX INFO: renamed from: a */
    public static final char[] f54623a;

    static {
        char[] cArr = new char[80];
        f54623a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    public static void m20592a(int i10, Object obj, String str, StringBuilder sb2) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m20592a(i10, it.next(), str, sb2);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m20592a(i10, (Map.Entry) it2.next(), str, sb2);
            }
            return;
        }
        sb2.append('\n');
        m20594c(i10, sb2);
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
            C16858r6 c16858r6 = AbstractC16867s6.f54726b;
            sb2.append(C16924z1.m20728a(new C16858r6(((String) obj).getBytes(C16626Q6.f54409a))));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC16867s6) {
            sb2.append(": \"");
            sb2.append(C16924z1.m20728a((AbstractC16867s6) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC16578K6) {
            sb2.append(" {");
            m20593b((AbstractC16578K6) obj, sb2, i10 + 2);
            sb2.append("\n");
            m20594c(i10, sb2);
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
        m20592a(i12, entry.getKey(), "key", sb2);
        m20592a(i12, entry.getValue(), "value", sb2);
        sb2.append("\n");
        m20594c(i10, sb2);
        sb2.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
    /* JADX INFO: renamed from: b */
    public static void m20593b(AbstractC16578K6 abstractC16578K6, StringBuilder sb2, int i10) {
        int i11;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = abstractC16578K6.getClass().getDeclaredMethods();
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
                m20592a(i10, AbstractC16578K6.m20416k(method2, abstractC16578K6, new Object[0]), strSubstring.substring(0, strSubstring.length() - 4), sb2);
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                m20592a(i10, AbstractC16578K6.m20416k(method, abstractC16578K6, new Object[0]), strSubstring.substring(0, strSubstring.length() - 3), sb2);
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objM20416k = AbstractC16578K6.m20416k(method4, abstractC16578K6, new Object[0]);
                    if (method5 == null) {
                        if (objM20416k instanceof Boolean) {
                            if (((Boolean) objM20416k).booleanValue()) {
                                m20592a(i10, objM20416k, strSubstring, sb2);
                            }
                        } else if (objM20416k instanceof Integer) {
                            if (((Integer) objM20416k).intValue() != 0) {
                                m20592a(i10, objM20416k, strSubstring, sb2);
                            }
                        } else if (objM20416k instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objM20416k).floatValue()) != 0) {
                                m20592a(i10, objM20416k, strSubstring, sb2);
                            }
                        } else if (!(objM20416k instanceof Double)) {
                            if (objM20416k instanceof String) {
                                zEquals = objM20416k.equals("");
                            } else if (objM20416k instanceof AbstractC16867s6) {
                                zEquals = objM20416k.equals(AbstractC16867s6.f54726b);
                            } else if (objM20416k instanceof InterfaceC16778i7) {
                                if (objM20416k != ((InterfaceC16778i7) objM20416k).mo20425o()) {
                                    m20592a(i10, objM20416k, strSubstring, sb2);
                                }
                            } else if (!(objM20416k instanceof Enum) || ((Enum) objM20416k).ordinal() != 0) {
                                m20592a(i10, objM20416k, strSubstring, sb2);
                            }
                            if (!zEquals) {
                                m20592a(i10, objM20416k, strSubstring, sb2);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objM20416k).doubleValue()) != 0) {
                            m20592a(i10, objM20416k, strSubstring, sb2);
                        }
                    } else if (((Boolean) AbstractC16578K6.m20416k(method5, abstractC16578K6, new Object[0])).booleanValue()) {
                        m20592a(i10, objM20416k, strSubstring, sb2);
                    }
                }
            }
            i11 = 3;
        }
        if (abstractC16578K6 instanceof AbstractC16562I6) {
            Iterator itM20376b = ((AbstractC16562I6) abstractC16578K6).zzb.m20376b();
            if (itM20376b.hasNext()) {
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m20594c(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(f54623a, 0, i11);
            i10 -= i11;
        }
    }
}
