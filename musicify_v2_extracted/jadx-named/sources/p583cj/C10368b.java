package p583cj;

import bi.C10076o;
import bi.C10083v;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p000A.C0002c;
import p118F9.C1357c;
import p149Gj.C1732w;
import p174I3.C2212d;
import p195J3.C2446B;
import p315P0.C4569o;

/* JADX INFO: renamed from: cj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10368b {

    /* JADX INFO: renamed from: a */
    public static final String f37929a = C10083v.m14454j0(C10076o.m14390t('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);

    /* JADX INFO: renamed from: b */
    public static final LinkedHashMap f37930b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listM14390t = C10076o.m14390t("Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D");
        int iM6870k = C4569o.m6870k(0, listM14390t.size() - 1, 2);
        if (iM6870k >= 0) {
            int i10 = 0;
            while (true) {
                StringBuilder sb2 = new StringBuilder();
                String str = f37929a;
                sb2.append(str);
                sb2.append('/');
                sb2.append((String) listM14390t.get(i10));
                int i11 = i10 + 1;
                linkedHashMap.put(sb2.toString(), listM14390t.get(i11));
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append('/');
                linkedHashMap.put(C2446B.m3847a(sb3, (String) listM14390t.get(i10), "Array"), "[" + ((String) listM14390t.get(i11)));
                if (i10 == iM6870k) {
                    break;
                } else {
                    i10 += 2;
                }
            }
        }
        linkedHashMap.put(f37929a + "/Unit", "V");
        m14857a(linkedHashMap, "Any", "java/lang/Object");
        m14857a(linkedHashMap, "Nothing", "java/lang/Void");
        m14857a(linkedHashMap, "Annotation", "java/lang/annotation/Annotation");
        for (String str2 : C10076o.m14390t("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            m14857a(linkedHashMap, str2, "java/lang/" + str2);
        }
        for (String str3 : C10076o.m14390t("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            m14857a(linkedHashMap, C0001b.m5e("collections/", str3), "java/util/" + str3);
            m14857a(linkedHashMap, "collections/Mutable" + str3, "java/util/" + str3);
        }
        m14857a(linkedHashMap, "collections/Iterable", "java/lang/Iterable");
        m14857a(linkedHashMap, "collections/MutableIterable", "java/lang/Iterable");
        m14857a(linkedHashMap, "collections/Map.Entry", "java/util/Map$Entry");
        m14857a(linkedHashMap, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i12 = 0; i12 < 23; i12++) {
            String strM2282a = C1357c.m2282a(i12, "Function");
            StringBuilder sb4 = new StringBuilder();
            String str4 = f37929a;
            sb4.append(str4);
            sb4.append("/jvm/functions/Function");
            sb4.append(i12);
            m14857a(linkedHashMap, strM2282a, sb4.toString());
            m14857a(linkedHashMap, "reflect/KFunction" + i12, str4 + "/reflect/KFunction");
        }
        for (String str5 : C10076o.m14390t("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            m14857a(linkedHashMap, C0002c.m10d(str5, ".Companion"), C2212d.m3578e(new StringBuilder(), f37929a, "/jvm/internal/", str5, "CompanionObject"));
        }
        f37930b = linkedHashMap;
    }

    /* JADX INFO: renamed from: a */
    public static final void m14857a(LinkedHashMap linkedHashMap, String str, String str2) {
        linkedHashMap.put(f37929a + '/' + str, "L" + str2 + ';');
    }

    /* JADX INFO: renamed from: b */
    public static final String m14858b(String classId) {
        C19981l.m26525g(classId, "classId");
        String str = (String) f37930b.get(classId);
        if (str != null) {
            return str;
        }
        return "L" + C1732w.m2971C(classId, '.', '$') + ';';
    }
}
