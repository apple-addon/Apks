package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S {
    public static final String a(String str) {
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

    public static final void b(int i10, Object obj, String str, StringBuilder sb2) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                b(i10, it.next(), str, sb2);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                b(i10, (Map.Entry) it2.next(), str, sb2);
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
            AbstractC4857h.f fVar = AbstractC4857h.f55442b;
            sb2.append(D0.n.c(new AbstractC4857h.f(((String) obj).getBytes(C4873y.f55538a))));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC4857h) {
            sb2.append(": \"");
            sb2.append(D0.n.c((AbstractC4857h) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC4871w) {
            sb2.append(" {");
            c((AbstractC4871w) obj, sb2, i10 + 2);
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
        b(i13, entry.getKey(), "key", sb2);
        b(i13, entry.getValue(), "value", sb2);
        sb2.append("\n");
        while (i11 < i10) {
            sb2.append(' ');
            i11++;
        }
        sb2.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:61:0x01af  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b1  */
    public static void c(AbstractC4871w abstractC4871w, StringBuilder sb2, int i10) {
        boolean zEquals;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : abstractC4871w.getClass().getDeclaredMethods()) {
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
                    b(i10, AbstractC4871w.k(method2, abstractC4871w, new Object[0]), a(str2), sb2);
                }
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map")) {
                String str3 = strSubstring.substring(0, 1).toLowerCase() + strSubstring.substring(1, strSubstring.length() - 3);
                Method method3 = (Method) map.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    b(i10, AbstractC4871w.k(method3, abstractC4871w, new Object[0]), a(str3), sb2);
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
                    Object objK = AbstractC4871w.k(method4, abstractC4871w, new Object[0]);
                    if (method5 == null) {
                        if (objK instanceof Boolean) {
                            zEquals = !((Boolean) objK).booleanValue();
                        } else if (objK instanceof Integer) {
                            if (((Integer) objK).intValue() == 0) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (objK instanceof Float) {
                            if (((Float) objK).floatValue() == 0.0f) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (objK instanceof Double) {
                            if (((Double) objK).doubleValue() == 0.0d) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (objK instanceof String) {
                            zEquals = objK.equals("");
                        } else if (objK instanceof AbstractC4857h) {
                            zEquals = objK.equals(AbstractC4857h.f55442b);
                        } else if (!(objK instanceof P) ? !((objK instanceof Enum) && ((Enum) objK).ordinal() == 0) : objK != ((P) objK).a()) {
                            zEquals = false;
                        } else {
                            zEquals = true;
                        }
                        if (zEquals) {
                            zBooleanValue = false;
                        }
                    } else {
                        zBooleanValue = ((Boolean) AbstractC4871w.k(method5, abstractC4871w, new Object[0])).booleanValue();
                    }
                    if (zBooleanValue) {
                        b(i10, objK, a(str4), sb2);
                    }
                }
            }
        }
        if (abstractC4871w instanceof AbstractC4871w.c) {
            Iterator<Map.Entry<T, Object>> itF = ((AbstractC4871w.c) abstractC4871w).extensions.f();
            while (itF.hasNext()) {
                Map.Entry entry = (Map.Entry) itF.next();
                ((AbstractC4871w.d) entry.getKey()).getClass();
                b(i10, entry.getValue(), "[0]", sb2);
            }
        }
        m0 m0Var = abstractC4871w.unknownFields;
        if (m0Var != null) {
            for (int i11 = 0; i11 < m0Var.f55494a; i11++) {
                b(i10, m0Var.f55496c[i11], String.valueOf(m0Var.f55495b[i11] >>> 3), sb2);
            }
        }
    }
}
