package androidx.glance.appwidget.protobuf;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kg.C19941b;
import p195J3.C2454F;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9072U {

    /* JADX INFO: renamed from: a */
    public static final char[] f31702a;

    static {
        char[] cArr = new char[80];
        f31702a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    public static void m12412a(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(f31702a, 0, i11);
            i10 -= i11;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m12413b(int i10, Object obj, String str, StringBuilder sb2) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m12413b(i10, it.next(), str, sb2);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m12413b(i10, (Map.Entry) it2.next(), str, sb2);
            }
            return;
        }
        sb2.append('\n');
        m12412a(i10, sb2);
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
            AbstractC9094i.f fVar = AbstractC9094i.f31752b;
            sb2.append(C19941b.m26409b(new AbstractC9094i.f(((String) obj).getBytes(C9123z.f31854a))));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC9094i) {
            sb2.append(": \"");
            sb2.append(C19941b.m26409b((AbstractC9094i) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC9121x) {
            sb2.append(" {");
            m12414c((AbstractC9121x) obj, sb2, i10 + 2);
            sb2.append("\n");
            m12412a(i10, sb2);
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
        m12413b(i12, entry.getKey(), "key", sb2);
        m12413b(i12, entry.getValue(), "value", sb2);
        sb2.append("\n");
        m12412a(i10, sb2);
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
    /* JADX INFO: renamed from: c */
    public static void m12414c(AbstractC9121x abstractC9121x, StringBuilder sb2, int i10) {
        int i11;
        Method method;
        Method method2;
        Object objM12749k;
        boolean zBooleanValue;
        boolean zEquals;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = abstractC9121x.getClass().getDeclaredMethods();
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
                m12413b(i10, AbstractC9121x.m12749k(method4, abstractC9121x, new Object[0]), C2454F.m3865c(4, 0, strSubstring), sb2);
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method3 = (Method) entry.getValue()) != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                m12413b(i10, AbstractC9121x.m12749k(method3, abstractC9121x, new Object[0]), C2454F.m3865c(3, 0, strSubstring), sb2);
            } else if (hashSet.contains("set".concat(strSubstring))) {
                if (strSubstring.endsWith("Bytes")) {
                    if (!treeMap.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has".concat(strSubstring));
                        if (method != null) {
                            objM12749k = AbstractC9121x.m12749k(method, abstractC9121x, new Object[0]);
                            if (method2 == null) {
                                zBooleanValue = true;
                                if (objM12749k instanceof Boolean) {
                                    zEquals = !((Boolean) objM12749k).booleanValue();
                                } else if (objM12749k instanceof Integer) {
                                    if (((Integer) objM12749k).intValue() == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objM12749k instanceof Float) {
                                    if (Float.floatToRawIntBits(((Float) objM12749k).floatValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objM12749k instanceof Double) {
                                    if (Double.doubleToRawLongBits(((Double) objM12749k).doubleValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objM12749k instanceof String) {
                                    zEquals = objM12749k.equals("");
                                } else if (objM12749k instanceof AbstractC9094i) {
                                    zEquals = objM12749k.equals(AbstractC9094i.f31752b);
                                } else if ((objM12749k instanceof InterfaceC9070S) ? !((objM12749k instanceof Enum) && ((Enum) objM12749k).ordinal() == 0) : objM12749k != ((InterfaceC9070S) objM12749k).mo12411a()) {
                                    zEquals = false;
                                } else {
                                    zEquals = true;
                                }
                                if (zEquals) {
                                    zBooleanValue = false;
                                }
                            } else {
                                zBooleanValue = ((Boolean) AbstractC9121x.m12749k(method2, abstractC9121x, new Object[0])).booleanValue();
                            }
                            if (zBooleanValue) {
                                m12413b(i10, objM12749k, strSubstring, sb2);
                            }
                        }
                    }
                } else {
                    method = (Method) entry.getValue();
                    method2 = (Method) map.get("has".concat(strSubstring));
                    if (method != null) {
                        objM12749k = AbstractC9121x.m12749k(method, abstractC9121x, new Object[0]);
                        if (method2 == null) {
                            zBooleanValue = true;
                            if (objM12749k instanceof Boolean) {
                                zEquals = !((Boolean) objM12749k).booleanValue();
                            } else if (objM12749k instanceof Integer) {
                                if (((Integer) objM12749k).intValue() == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objM12749k instanceof Float) {
                                if (Float.floatToRawIntBits(((Float) objM12749k).floatValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objM12749k instanceof Double) {
                                if (Double.doubleToRawLongBits(((Double) objM12749k).doubleValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objM12749k instanceof String) {
                                zEquals = objM12749k.equals("");
                            } else if (objM12749k instanceof AbstractC9094i) {
                                zEquals = objM12749k.equals(AbstractC9094i.f31752b);
                            } else if (objM12749k instanceof InterfaceC9070S) {
                                zEquals = false;
                            } else {
                                zEquals = false;
                            }
                            if (zEquals) {
                                zBooleanValue = false;
                            }
                        } else {
                            zBooleanValue = ((Boolean) AbstractC9121x.m12749k(method2, abstractC9121x, new Object[0])).booleanValue();
                        }
                        if (zBooleanValue) {
                            m12413b(i10, objM12749k, strSubstring, sb2);
                        }
                    }
                }
            }
            i11 = 3;
        }
        if (abstractC9121x instanceof AbstractC9121x.c) {
            Iterator<Map.Entry<T, Object>> itM12740f = ((AbstractC9121x.c) abstractC9121x).extensions.m12740f();
            while (itM12740f.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itM12740f.next();
                ((AbstractC9121x.d) entry2.getKey()).getClass();
                m12413b(i10, entry2.getValue(), "[0]", sb2);
            }
        }
        C9105n0 c9105n0 = abstractC9121x.unknownFields;
        if (c9105n0 != null) {
            for (int i13 = 0; i13 < c9105n0.f31814a; i13++) {
                m12413b(i10, c9105n0.f31816c[i13], String.valueOf(c9105n0.f31815b[i13] >>> 3), sb2);
            }
        }
    }
}
