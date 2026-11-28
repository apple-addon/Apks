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
import p149Gj.C1725p;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.N1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17353N1 {

    /* JADX INFO: renamed from: a */
    public static final char[] f55430a;

    static {
        char[] cArr = new char[80];
        f55430a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    public static void m21867a(int i10, Object obj, String str, StringBuilder sb2) {
        byte[] bArr;
        String strReplace;
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m21867a(i10, it.next(), str, sb2);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m21867a(i10, (Map.Entry) it2.next(), str, sb2);
            }
            return;
        }
        sb2.append('\n');
        m21868b(i10, sb2);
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
                    strReplace = C1725p.m2950j(strReplace2.getBytes(StandardCharsets.UTF_8));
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
        if (obj instanceof AbstractC17379U0) {
            sb2.append(": \"");
            AbstractC17379U0 abstractC17379U0 = (AbstractC17379U0) obj;
            int iMo21926f = abstractC17379U0.mo21926f();
            if (iMo21926f == 0) {
                bArr = C17506v1.f55619a;
            } else {
                byte[] bArr2 = new byte[iMo21926f];
                abstractC17379U0.mo21928n(iMo21926f, bArr2);
                bArr = bArr2;
            }
            sb2.append(C1725p.m2950j(bArr));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC17479p1) {
            sb2.append(" {");
            m21869c((AbstractC17479p1) obj, sb2, i10 + 2);
            sb2.append("\n");
            m21868b(i10, sb2);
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
        m21867a(i13, entry.getKey(), "key", sb2);
        m21867a(i13, entry.getValue(), "value", sb2);
        sb2.append("\n");
        m21868b(i10, sb2);
        sb2.append("}");
    }

    /* JADX INFO: renamed from: b */
    public static void m21868b(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(f55430a, 0, i11);
            i10 -= i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:67:0x0184  */
    /* JADX INFO: renamed from: c */
    public static void m21869c(AbstractC17479p1 abstractC17479p1, StringBuilder sb2, int i10) {
        int i11;
        int i12;
        boolean zBooleanValue;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = abstractC17479p1.getClass().getDeclaredMethods();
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
                    m21867a(i10, AbstractC17479p1.m22131r(method2, abstractC17479p1, new Object[0]), strSubstring.substring(0, strSubstring.length() - 4), sb2);
                }
                i11 = i12;
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                m21867a(i10, AbstractC17479p1.m22131r(method, abstractC17479p1, new Object[0]), strSubstring.substring(0, strSubstring.length() - 3), sb2);
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objM22131r = AbstractC17479p1.m22131r(method4, abstractC17479p1, new Object[0]);
                    if (method5 != null) {
                        zBooleanValue = ((Boolean) AbstractC17479p1.m22131r(method5, abstractC17479p1, new Object[0])).booleanValue();
                    } else if (objM22131r instanceof Boolean) {
                        if (((Boolean) objM22131r).booleanValue()) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                    } else if (objM22131r instanceof Integer) {
                        if (((Integer) objM22131r).intValue() == 0) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (objM22131r instanceof Float) {
                        if (Float.floatToRawIntBits(((Float) objM22131r).floatValue()) == 0) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (!(objM22131r instanceof Double)) {
                        if (objM22131r instanceof String) {
                            zEquals = objM22131r.equals("");
                        } else if (objM22131r instanceof AbstractC17379U0) {
                            zEquals = objM22131r.equals(AbstractC17379U0.f55484b);
                        } else if (!(objM22131r instanceof InterfaceC17345L1) ? !((objM22131r instanceof Enum) && ((Enum) objM22131r).ordinal() == 0) : objM22131r != ((InterfaceC17345L1) objM22131r).mo21866k()) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                        if (zEquals) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (Double.doubleToRawLongBits(((Double) objM22131r).doubleValue()) == 0) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = true;
                    }
                    if (zBooleanValue) {
                        m21867a(i10, objM22131r, strSubstring, sb2);
                    }
                }
            }
            i11 = i12;
        }
        if (abstractC17479p1 instanceof AbstractC17464m1) {
            Iterator itM22071b = ((AbstractC17464m1) abstractC17479p1).zzb.m22071b();
            if (itM22071b.hasNext()) {
                throw null;
            }
        }
        C17430f2 c17430f2 = abstractC17479p1.zzc;
        if (c17430f2 != null) {
            for (int i14 = 0; i14 < c17430f2.f55547a; i14++) {
                m21867a(i10, c17430f2.f55549c[i14], String.valueOf(c17430f2.f55548b[i14] >>> 3), sb2);
            }
        }
    }
}
