package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f53985a;

    static {
        char[] cArr = new char[80];
        f53985a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(int i10, Object obj, String str, StringBuilder sb2) {
        byte[] bArr;
        String strReplace;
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
            String strReplace2 = (String) obj;
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            for (int i12 = 0; i12 < strReplace2.length(); i12++) {
                char cCharAt2 = strReplace2.charAt(i12);
                if (cCharAt2 < ' ' || cCharAt2 > '~') {
                    strReplace = Gj.p.j(strReplace2.getBytes(StandardCharsets.UTF_8));
                    sb2.append(strReplace);
                    sb2.append('\"');
                    return;
                } else {
                    if (cCharAt2 == '\"') {
                        z12 = true;
                    } else if (cCharAt2 == '\'') {
                        z11 = true;
                    } else if (cCharAt2 == '\\') {
                        z10 = true;
                    }
                }
            }
            if (z10) {
                strReplace2 = strReplace2.replace("\\", "\\\\");
            }
            strReplace = z11 ? strReplace2.replace("'", "\\'") : strReplace2;
            if (z12) {
                strReplace = strReplace.replace("\"", "\\\"");
            }
            sb2.append(strReplace);
            sb2.append('\"');
            return;
        }
        if (obj instanceof U0) {
            sb2.append(": \"");
            U0 u9 = (U0) obj;
            int iF = u9.f();
            if (iF == 0) {
                bArr = C4825v1.f54174a;
            } else {
                byte[] bArr2 = new byte[iF];
                u9.n(iF, bArr2);
                bArr = bArr2;
            }
            sb2.append(Gj.p.j(bArr));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC4802p1) {
            sb2.append(" {");
            c((AbstractC4802p1) obj, sb2, i10 + 2);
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
        int i13 = i10 + 2;
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        a(i13, entry.getKey(), "key", sb2);
        a(i13, entry.getValue(), "value", sb2);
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
            sb2.append(f53985a, 0, i11);
            i10 -= i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:67:0x0184  */
    public static void c(AbstractC4802p1 abstractC4802p1, StringBuilder sb2, int i10) {
        int i11;
        int i12;
        boolean zBooleanValue;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = abstractC4802p1.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i13 = 0;
        while (true) {
            i11 = 3;
            if (i13 >= length) {
                break;
            }
            Method method3 = declaredMethods[i13];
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
            i13++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i11);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method2 = (Method) entry.getValue()) == null) {
                i12 = i11;
            } else {
                i12 = i11;
                if (method2.getReturnType().equals(List.class)) {
                    a(i10, AbstractC4802p1.r(method2, abstractC4802p1, new Object[0]), strSubstring.substring(0, strSubstring.length() - 4), sb2);
                }
                i11 = i12;
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                a(i10, AbstractC4802p1.r(method, abstractC4802p1, new Object[0]), strSubstring.substring(0, strSubstring.length() - 3), sb2);
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objR = AbstractC4802p1.r(method4, abstractC4802p1, new Object[0]);
                    if (method5 != null) {
                        zBooleanValue = ((Boolean) AbstractC4802p1.r(method5, abstractC4802p1, new Object[0])).booleanValue();
                    } else if (objR instanceof Boolean) {
                        if (((Boolean) objR).booleanValue()) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                    } else if (objR instanceof Integer) {
                        if (((Integer) objR).intValue() == 0) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (objR instanceof Float) {
                        if (Float.floatToRawIntBits(((Float) objR).floatValue()) == 0) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (!(objR instanceof Double)) {
                        if (objR instanceof String) {
                            zEquals = objR.equals("");
                        } else if (objR instanceof U0) {
                            zEquals = objR.equals(U0.f54039b);
                        } else if (!(objR instanceof L1) ? !((objR instanceof Enum) && ((Enum) objR).ordinal() == 0) : objR != ((L1) objR).k()) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                        if (zEquals) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (Double.doubleToRawLongBits(((Double) objR).doubleValue()) == 0) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = true;
                    }
                    if (zBooleanValue) {
                        a(i10, objR, strSubstring, sb2);
                    }
                }
            }
            i11 = i12;
        }
        if (abstractC4802p1 instanceof AbstractC4790m1) {
            Iterator itB = ((AbstractC4790m1) abstractC4802p1).zzb.b();
            if (itB.hasNext()) {
                throw null;
            }
        }
        C4763f2 c4763f2 = abstractC4802p1.zzc;
        if (c4763f2 != null) {
            for (int i14 = 0; i14 < c4763f2.f54102a; i14++) {
                a(i10, c4763f2.f54104c[i14], String.valueOf(c4763f2.f54103b[i14] >>> 3), sb2);
            }
        }
    }
}
