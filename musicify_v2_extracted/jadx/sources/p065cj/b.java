package p065cj;

import F9.c;
import Gj.w;
import I3.C1283d;
import J3.B;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.o;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f37346a = v.j0(o.t('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f37347b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listT = o.t("Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D");
        int iK = P0.o.k(0, listT.size() - 1, 2);
        if (iK >= 0) {
            int i10 = 0;
            while (true) {
                StringBuilder sb2 = new StringBuilder();
                String str = f37346a;
                sb2.append(str);
                sb2.append('/');
                sb2.append((String) listT.get(i10));
                int i11 = i10 + 1;
                linkedHashMap.put(sb2.toString(), listT.get(i11));
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append('/');
                linkedHashMap.put(B.a(sb3, (String) listT.get(i10), "Array"), "[" + ((String) listT.get(i11)));
                if (i10 == iK) {
                    break;
                } else {
                    i10 += 2;
                }
            }
        }
        linkedHashMap.put(f37346a + "/Unit", "V");
        a(linkedHashMap, "Any", "java/lang/Object");
        a(linkedHashMap, "Nothing", "java/lang/Void");
        a(linkedHashMap, "Annotation", "java/lang/annotation/Annotation");
        for (String str2 : o.t("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            a(linkedHashMap, str2, "java/lang/" + str2);
        }
        for (String str3 : o.t("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            a(linkedHashMap, A.b.e("collections/", str3), "java/util/" + str3);
            a(linkedHashMap, "collections/Mutable" + str3, "java/util/" + str3);
        }
        a(linkedHashMap, "collections/Iterable", "java/lang/Iterable");
        a(linkedHashMap, "collections/MutableIterable", "java/lang/Iterable");
        a(linkedHashMap, "collections/Map.Entry", "java/util/Map$Entry");
        a(linkedHashMap, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i12 = 0; i12 < 23; i12++) {
            String strA = c.a(i12, "Function");
            StringBuilder sb4 = new StringBuilder();
            String str4 = f37346a;
            sb4.append(str4);
            sb4.append("/jvm/functions/Function");
            sb4.append(i12);
            a(linkedHashMap, strA, sb4.toString());
            a(linkedHashMap, "reflect/KFunction" + i12, str4 + "/reflect/KFunction");
        }
        for (String str5 : o.t("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            a(linkedHashMap, A.c.d(str5, ".Companion"), C1283d.e(new StringBuilder(), f37346a, "/jvm/internal/", str5, "CompanionObject"));
        }
        f37347b = linkedHashMap;
    }

    public static final void a(LinkedHashMap linkedHashMap, String str, String str2) {
        linkedHashMap.put(f37346a + '/' + str, "L" + str2 + ';');
    }

    public static final String b(String classId) {
        l.g(classId, "classId");
        String str = (String) f37347b.get(classId);
        if (str != null) {
            return str;
        }
        return "L" + w.C(classId, '.', '$') + ';';
    }
}
