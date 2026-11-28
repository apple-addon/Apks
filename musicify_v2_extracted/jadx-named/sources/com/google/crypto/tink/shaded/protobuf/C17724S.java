package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import p066D0.C0744n;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17724S {
    /* JADX INFO: renamed from: a */
    public static final String m22631a(String str) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (Character.isUpperCase(cCharAt)) {
                sb2.append("_");
            }
            sb2.append(Character.toLowerCase(cCharAt));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static final void m22632b(int i10, Object obj, String str, StringBuilder sb2) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m22632b(i10, it.next(), str, sb2);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m22632b(i10, (Map.Entry) it2.next(), str, sb2);
            }
            return;
        }
        sb2.append('\n');
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            sb2.append(' ');
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            AbstractC17746h.f fVar = AbstractC17746h.f56916b;
            sb2.append(C0744n.m1352c(new AbstractC17746h.f(((String) obj).getBytes(C17776y.f57012a))));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC17746h) {
            sb2.append(": \"");
            sb2.append(C0744n.m1352c((AbstractC17746h) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC17774w) {
            sb2.append(" {");
            m22633c((AbstractC17774w) obj, sb2, i10 + 2);
            sb2.append("\n");
            while (i11 < i10) {
                sb2.append(' ');
                i11++;
            }
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj.toString());
            return;
        }
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i13 = i10 + 2;
        m22632b(i13, entry.getKey(), "key", sb2);
        m22632b(i13, entry.getValue(), "value", sb2);
        sb2.append("\n");
        while (i11 < i10) {
            sb2.append(' ');
            i11++;
        }
        sb2.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:61:0x01af  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b1  */
    /* JADX INFO: renamed from: c */
    public static void m22633c(AbstractC17774w abstractC17774w, StringBuilder sb2, int i10) {
        boolean zEquals;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : abstractC17774w.getClass().getDeclaredMethods()) {
            map2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                map.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String strSubstring = str.startsWith("get") ? str.substring(3) : str;
            boolean zBooleanValue = true;
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List")) {
                String str2 = strSubstring.substring(0, 1).toLowerCase() + strSubstring.substring(1, strSubstring.length() - 4);
                Method method2 = (Method) map.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    m22632b(i10, AbstractC17774w.m22998k(method2, abstractC17774w, new Object[0]), m22631a(str2), sb2);
                }
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map")) {
                String str3 = strSubstring.substring(0, 1).toLowerCase() + strSubstring.substring(1, strSubstring.length() - 3);
                Method method3 = (Method) map.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    m22632b(i10, AbstractC17774w.m22998k(method3, abstractC17774w, new Object[0]), m22631a(str3), sb2);
                }
            }
            if (((Method) map2.get("set".concat(strSubstring))) != null) {
                if (strSubstring.endsWith("Bytes")) {
                    if (map.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                    }
                }
                String str4 = strSubstring.substring(0, 1).toLowerCase() + strSubstring.substring(1);
                Method method4 = (Method) map.get("get".concat(strSubstring));
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objM22998k = AbstractC17774w.m22998k(method4, abstractC17774w, new Object[0]);
                    if (method5 == null) {
                        if (objM22998k instanceof Boolean) {
                            zEquals = !((Boolean) objM22998k).booleanValue();
                        } else if (objM22998k instanceof Integer) {
                            if (((Integer) objM22998k).intValue() == 0) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (objM22998k instanceof Float) {
                            if (((Float) objM22998k).floatValue() == 0.0f) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (objM22998k instanceof Double) {
                            if (((Double) objM22998k).doubleValue() == 0.0d) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (objM22998k instanceof String) {
                            zEquals = objM22998k.equals("");
                        } else if (objM22998k instanceof AbstractC17746h) {
                            zEquals = objM22998k.equals(AbstractC17746h.f56916b);
                        } else if (!(objM22998k instanceof InterfaceC17722P) ? !((objM22998k instanceof Enum) && ((Enum) objM22998k).ordinal() == 0) : objM22998k != ((InterfaceC17722P) objM22998k).mo22630a()) {
                            zEquals = false;
                        } else {
                            zEquals = true;
                        }
                        if (zEquals) {
                            zBooleanValue = false;
                        }
                    } else {
                        zBooleanValue = ((Boolean) AbstractC17774w.m22998k(method5, abstractC17774w, new Object[0])).booleanValue();
                    }
                    if (zBooleanValue) {
                        m22632b(i10, objM22998k, m22631a(str4), sb2);
                    }
                }
            }
        }
        if (abstractC17774w instanceof AbstractC17774w.c) {
            Iterator<Map.Entry<T, Object>> itM22990f = ((AbstractC17774w.c) abstractC17774w).extensions.m22990f();
            while (itM22990f.hasNext()) {
                Map.Entry entry = (Map.Entry) itM22990f.next();
                ((AbstractC17774w.d) entry.getKey()).getClass();
                m22632b(i10, entry.getValue(), "[0]", sb2);
            }
        }
        C17757m0 c17757m0 = abstractC17774w.unknownFields;
        if (c17757m0 != null) {
            for (int i11 = 0; i11 < c17757m0.f56968a; i11++) {
                m22632b(i10, c17757m0.f56970c[i11], String.valueOf(c17757m0.f56969b[i11] >>> 3), sb2);
            }
        }
    }
}
