package com.google.protobuf;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.protobuf.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4893i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f55888a;

    static {
        char[] cArr = new char[80];
        f55888a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(f55888a, 0, i11);
            i10 -= i11;
        }
    }

    public static void b(int i10, Object obj, String str, StringBuilder sb2) {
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
        a(i10, sb2);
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
            sb2.append(H0.a(AbstractC4890h.g((String) obj)));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC4890h) {
            sb2.append(": \"");
            sb2.append(H0.a((AbstractC4890h) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof H) {
            sb2.append(" {");
            c((H) obj, sb2, i10 + 2);
            sb2.append("\n");
            a(i10, sb2);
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
        b(i12, entry.getKey(), "key", sb2);
        b(i12, entry.getValue(), "value", sb2);
        sb2.append("\n");
        a(i10, sb2);
        sb2.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:107:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:132:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0157  */
    /* JADX WARN: Code duplicated, block: B:65:0x0169  */
    /* JADX WARN: Code duplicated, block: B:67:0x0171  */
    /* JADX WARN: Code duplicated, block: B:69:0x0176  */
    /* JADX WARN: Code duplicated, block: B:70:0x0180  */
    /* JADX WARN: Code duplicated, block: B:72:0x0184  */
    /* JADX WARN: Code duplicated, block: B:74:0x018d  */
    /* JADX WARN: Code duplicated, block: B:75:0x018f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0191  */
    /* JADX WARN: Code duplicated, block: B:78:0x0195  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:88:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:92:0x01cf  */
    public static void c(H h3, StringBuilder sb2, int i10) {
        int i11;
        Method method;
        Method method2;
        Object objC;
        boolean zBooleanValue;
        boolean zEquals;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = h3.getClass().getDeclaredMethods();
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
                b(i10, H.c(method4, h3, new Object[0]), J3.F.c(4, 0, strSubstring), sb2);
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method3 = (Method) entry.getValue()) != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                b(i10, H.c(method3, h3, new Object[0]), J3.F.c(3, 0, strSubstring), sb2);
            } else if (hashSet.contains("set".concat(strSubstring))) {
                if (strSubstring.endsWith("Bytes")) {
                    if (!treeMap.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has".concat(strSubstring));
                        if (method != null) {
                            objC = H.c(method, h3, new Object[0]);
                            if (method2 == null) {
                                zBooleanValue = true;
                                if (objC instanceof Boolean) {
                                    zEquals = !((Boolean) objC).booleanValue();
                                } else if (objC instanceof Integer) {
                                    if (((Integer) objC).intValue() == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objC instanceof Float) {
                                    if (Float.floatToRawIntBits(((Float) objC).floatValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objC instanceof Double) {
                                    if (Double.doubleToRawLongBits(((Double) objC).doubleValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objC instanceof String) {
                                    zEquals = objC.equals("");
                                } else if (objC instanceof AbstractC4890h) {
                                    zEquals = objC.equals(AbstractC4890h.f55854b);
                                } else if ((objC instanceof InterfaceC4889g0) ? !((objC instanceof Enum) && ((Enum) objC).ordinal() == 0) : objC != ((InterfaceC4889g0) objC).getDefaultInstanceForType()) {
                                    zEquals = false;
                                } else {
                                    zEquals = true;
                                }
                                if (zEquals) {
                                    zBooleanValue = false;
                                }
                            } else {
                                zBooleanValue = ((Boolean) H.c(method2, h3, new Object[0])).booleanValue();
                            }
                            if (zBooleanValue) {
                                b(i10, objC, strSubstring, sb2);
                            }
                        }
                    }
                } else {
                    method = (Method) entry.getValue();
                    method2 = (Method) map.get("has".concat(strSubstring));
                    if (method != null) {
                        objC = H.c(method, h3, new Object[0]);
                        if (method2 == null) {
                            zBooleanValue = true;
                            if (objC instanceof Boolean) {
                                zEquals = !((Boolean) objC).booleanValue();
                            } else if (objC instanceof Integer) {
                                if (((Integer) objC).intValue() == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objC instanceof Float) {
                                if (Float.floatToRawIntBits(((Float) objC).floatValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objC instanceof Double) {
                                if (Double.doubleToRawLongBits(((Double) objC).doubleValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objC instanceof String) {
                                zEquals = objC.equals("");
                            } else if (objC instanceof AbstractC4890h) {
                                zEquals = objC.equals(AbstractC4890h.f55854b);
                            } else if (objC instanceof InterfaceC4889g0) {
                                zEquals = false;
                            } else {
                                zEquals = false;
                            }
                            if (zEquals) {
                                zBooleanValue = false;
                            }
                        } else {
                            zBooleanValue = ((Boolean) H.c(method2, h3, new Object[0])).booleanValue();
                        }
                        if (zBooleanValue) {
                            b(i10, objC, strSubstring, sb2);
                        }
                    }
                }
            }
            i11 = 3;
        }
        if (h3 instanceof H.b) {
            Iterator<Map.Entry<T, Object>> itP = ((H.b) h3).f55699d.p();
            while (itP.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itP.next();
                ((H.c) entry2.getKey()).getClass();
                b(i10, entry2.getValue(), "[0]", sb2);
            }
        }
        N0 n10 = h3.f55698b;
        if (n10 != null) {
            for (int i13 = 0; i13 < n10.f55792a; i13++) {
                b(i10, n10.f55794c[i13], String.valueOf(n10.f55793b[i13] >>> 3), sb2);
            }
        }
    }
}
