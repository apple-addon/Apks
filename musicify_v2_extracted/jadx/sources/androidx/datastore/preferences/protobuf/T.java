package androidx.datastore.preferences.protobuf;

import com.apple.android.music.library3.X0;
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
/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f30623a;

    static {
        char[] cArr = new char[80];
        f30623a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(f30623a, 0, i11);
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
            AbstractC2835h.f fVar = AbstractC2835h.f30667b;
            sb2.append(X0.c(new AbstractC2835h.f(((String) obj).getBytes(C2851y.f30768a))));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC2835h) {
            sb2.append(": \"");
            sb2.append(X0.c((AbstractC2835h) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC2849w) {
            sb2.append(" {");
            c((AbstractC2849w) obj, sb2, i10 + 2);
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
    public static void c(AbstractC2849w abstractC2849w, StringBuilder sb2, int i10) {
        int i11;
        Method method;
        Method method2;
        Object objH;
        boolean zBooleanValue;
        boolean zEquals;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = abstractC2849w.getClass().getDeclaredMethods();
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
                b(i10, AbstractC2849w.h(method4, abstractC2849w, new Object[0]), J3.F.c(4, 0, strSubstring), sb2);
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method3 = (Method) entry.getValue()) != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                b(i10, AbstractC2849w.h(method3, abstractC2849w, new Object[0]), J3.F.c(3, 0, strSubstring), sb2);
            } else if (hashSet.contains("set".concat(strSubstring))) {
                if (strSubstring.endsWith("Bytes")) {
                    if (!treeMap.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has".concat(strSubstring));
                        if (method != null) {
                            objH = AbstractC2849w.h(method, abstractC2849w, new Object[0]);
                            if (method2 == null) {
                                zBooleanValue = true;
                                if (objH instanceof Boolean) {
                                    zEquals = !((Boolean) objH).booleanValue();
                                } else if (objH instanceof Integer) {
                                    if (((Integer) objH).intValue() == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objH instanceof Float) {
                                    if (Float.floatToRawIntBits(((Float) objH).floatValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objH instanceof Double) {
                                    if (Double.doubleToRawLongBits(((Double) objH).doubleValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objH instanceof String) {
                                    zEquals = objH.equals("");
                                } else if (objH instanceof AbstractC2835h) {
                                    zEquals = objH.equals(AbstractC2835h.f30667b);
                                } else if ((objH instanceof Q) ? !((objH instanceof Enum) && ((Enum) objH).ordinal() == 0) : objH != ((Q) objH).a()) {
                                    zEquals = false;
                                } else {
                                    zEquals = true;
                                }
                                if (zEquals) {
                                    zBooleanValue = false;
                                }
                            } else {
                                zBooleanValue = ((Boolean) AbstractC2849w.h(method2, abstractC2849w, new Object[0])).booleanValue();
                            }
                            if (zBooleanValue) {
                                b(i10, objH, strSubstring, sb2);
                            }
                        }
                    }
                } else {
                    method = (Method) entry.getValue();
                    method2 = (Method) map.get("has".concat(strSubstring));
                    if (method != null) {
                        objH = AbstractC2849w.h(method, abstractC2849w, new Object[0]);
                        if (method2 == null) {
                            zBooleanValue = true;
                            if (objH instanceof Boolean) {
                                zEquals = !((Boolean) objH).booleanValue();
                            } else if (objH instanceof Integer) {
                                if (((Integer) objH).intValue() == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objH instanceof Float) {
                                if (Float.floatToRawIntBits(((Float) objH).floatValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objH instanceof Double) {
                                if (Double.doubleToRawLongBits(((Double) objH).doubleValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objH instanceof String) {
                                zEquals = objH.equals("");
                            } else if (objH instanceof AbstractC2835h) {
                                zEquals = objH.equals(AbstractC2835h.f30667b);
                            } else if (objH instanceof Q) {
                                zEquals = false;
                            } else {
                                zEquals = false;
                            }
                            if (zEquals) {
                                zBooleanValue = false;
                            }
                        } else {
                            zBooleanValue = ((Boolean) AbstractC2849w.h(method2, abstractC2849w, new Object[0])).booleanValue();
                        }
                        if (zBooleanValue) {
                            b(i10, objH, strSubstring, sb2);
                        }
                    }
                }
            }
            i11 = 3;
        }
        if (abstractC2849w instanceof AbstractC2849w.c) {
            Iterator<Map.Entry<T, Object>> itG = ((AbstractC2849w.c) abstractC2849w).extensions.g();
            while (itG.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itG.next();
                ((AbstractC2849w.d) entry2.getKey()).getClass();
                b(i10, entry2.getValue(), "[0]", sb2);
            }
        }
        m0 m0Var = abstractC2849w.unknownFields;
        if (m0Var != null) {
            for (int i13 = 0; i13 < m0Var.f30729a; i13++) {
                b(i10, m0Var.f30731c[i13], String.valueOf(m0Var.f30730b[i13] >>> 3), sb2);
            }
        }
    }
}
