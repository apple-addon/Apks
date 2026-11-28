package p291Ni;

import bi.C10055G;
import bi.C10056H;
import bi.C10060L;
import bi.C10075n;
import bi.C10077p;
import bi.C10083v;
import com.google.android.gms.internal.measurement.C17167h0;
import dj.C18167f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p195J3.C2448C;
import p679hi.InterfaceC18961a;
import p754lj.EnumC20409c;

/* JADX INFO: renamed from: Ni.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4012K {

    /* JADX INFO: renamed from: a */
    public static final ArrayList f13665a;

    /* JADX INFO: renamed from: b */
    public static final ArrayList f13666b;

    /* JADX INFO: renamed from: c */
    public static final Object f13667c;

    /* JADX INFO: renamed from: d */
    public static final LinkedHashMap f13668d;

    /* JADX INFO: renamed from: e */
    public static final Set<C18167f> f13669e;

    /* JADX INFO: renamed from: f */
    public static final Set<String> f13670f;

    /* JADX INFO: renamed from: g */
    public static final a.C25990a f13671g;

    /* JADX INFO: renamed from: h */
    public static final Object f13672h;

    /* JADX INFO: renamed from: i */
    public static final LinkedHashMap f13673i;

    /* JADX INFO: renamed from: j */
    public static final HashSet f13674j;

    /* JADX INFO: renamed from: k */
    public static final LinkedHashMap f13675k;

    /* JADX INFO: renamed from: Ni.K$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: Ni.K$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C25990a {

            /* JADX INFO: renamed from: a */
            public final String f13676a;

            /* JADX INFO: renamed from: b */
            public final C18167f f13677b;

            /* JADX INFO: renamed from: c */
            public final String f13678c;

            /* JADX INFO: renamed from: d */
            public final String f13679d;

            /* JADX INFO: renamed from: e */
            public final String f13680e;

            public C25990a(String classInternalName, C18167f c18167f, String str, String str2) {
                C19981l.m26525g(classInternalName, "classInternalName");
                this.f13676a = classInternalName;
                this.f13677b = c18167f;
                this.f13678c = str;
                this.f13679d = str2;
                String jvmDescriptor = c18167f + '(' + str + ')' + str2;
                C19981l.m26525g(jvmDescriptor, "jvmDescriptor");
                this.f13680e = classInternalName + '.' + jvmDescriptor;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C25990a)) {
                    return false;
                }
                C25990a c25990a = (C25990a) obj;
                return C19981l.m26521c(this.f13676a, c25990a.f13676a) && C19981l.m26521c(this.f13677b, c25990a.f13677b) && C19981l.m26521c(this.f13678c, c25990a.f13678c) && C19981l.m26521c(this.f13679d, c25990a.f13679d);
            }

            public final int hashCode() {
                return this.f13679d.hashCode() + C2448C.m3853a((this.f13677b.hashCode() + (this.f13676a.hashCode() * 31)) * 31, 31, this.f13678c);
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("NameAndSignature(classInternalName=");
                sb2.append(this.f13676a);
                sb2.append(", name=");
                sb2.append(this.f13677b);
                sb2.append(", parameters=");
                sb2.append(this.f13678c);
                sb2.append(", returnType=");
                return C1787a.m3020f(sb2, this.f13679d, ')');
            }
        }

        /* JADX INFO: renamed from: a */
        public static final C25990a m6091a(String str, String str2, String str3, String str4) {
            ArrayList arrayList = C4012K.f13665a;
            return new C25990a(str, C18167f.m24182o(str2), str3, str4);
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Ni.K$b[], still in use, count: 1, list:
      (r0v1 Ni.K$b[]) from 0x0029: INVOKE (r0v1 Ni.K$b[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:42)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: Ni.K$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        ONE_COLLECTION_PARAMETER(0, false),
        OBJECT_PARAMETER_NON_GENERIC(1, true),
        OBJECT_PARAMETER_GENERIC(2, true);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private final boolean isObjectReplacedWithTypeParameter;
        private final String valueParametersSignature;

        static {
            $ENTRIES = C17167h0.m21477e(bVarArr);
        }

        public b(int i10, boolean z10) {
            super(str, i10);
            this.valueParametersSignature = str;
            this.isObjectReplacedWithTypeParameter = z10;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Ni.K$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c FALSE;
        public static final c INDEX;
        public static final c MAP_GET_OR_DEFAULT;
        public static final c NULL;
        private final Object defaultValue;

        /* JADX INFO: renamed from: Ni.K$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends c {
        }

        static {
            c cVar = new c("NULL", 0, null);
            NULL = cVar;
            c cVar2 = new c("INDEX", 1, -1);
            INDEX = cVar2;
            c cVar3 = new c("FALSE", 2, Boolean.FALSE);
            FALSE = cVar3;
            a aVar = new a("MAP_GET_OR_DEFAULT", 3, null);
            MAP_GET_OR_DEFAULT = aVar;
            c[] cVarArr = {cVar, cVar2, cVar3, aVar};
            $VALUES = cVarArr;
            $ENTRIES = C17167h0.m21477e(cVarArr);
        }

        public c(String str, int i10, Object obj) {
            super(str, i10);
            this.defaultValue = obj;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v36, types: [java.lang.Object, java.util.Map] */
    static {
        Set<String> setM14383q0 = C10075n.m14383q0(new String[]{"containsAll", "removeAll", "retainAll"});
        ArrayList arrayList = new ArrayList(C10077p.m14397A(setM14383q0, 10));
        for (String str : setM14383q0) {
            String strM26904n = EnumC20409c.BOOLEAN.m26904n();
            C19981l.m26524f(strM26904n, "getDesc(...)");
            arrayList.add(a.m6091a("java/util/Collection", str, "Ljava/util/Collection;", strM26904n));
        }
        f13665a = arrayList;
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((a.C25990a) it.next()).f13680e);
        }
        f13666b = arrayList2;
        ArrayList arrayList3 = f13665a;
        ArrayList arrayList4 = new ArrayList(C10077p.m14397A(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((a.C25990a) it2.next()).f13677b.m24185e());
        }
        String strConcat = "java/util/".concat("Collection");
        EnumC20409c enumC20409c = EnumC20409c.BOOLEAN;
        String strM26904n2 = enumC20409c.m26904n();
        C19981l.m26524f(strM26904n2, "getDesc(...)");
        a.C25990a c25990aM6091a = a.m6091a(strConcat, "contains", "Ljava/lang/Object;", strM26904n2);
        c cVar = c.FALSE;
        Pair pair = new Pair(c25990aM6091a, cVar);
        String strConcat2 = "java/util/".concat("Collection");
        String strM26904n3 = enumC20409c.m26904n();
        C19981l.m26524f(strM26904n3, "getDesc(...)");
        Pair pair2 = new Pair(a.m6091a(strConcat2, "remove", "Ljava/lang/Object;", strM26904n3), cVar);
        String strConcat3 = "java/util/".concat("Map");
        String strM26904n4 = enumC20409c.m26904n();
        C19981l.m26524f(strM26904n4, "getDesc(...)");
        Pair pair3 = new Pair(a.m6091a(strConcat3, "containsKey", "Ljava/lang/Object;", strM26904n4), cVar);
        String strConcat4 = "java/util/".concat("Map");
        String strM26904n5 = enumC20409c.m26904n();
        C19981l.m26524f(strM26904n5, "getDesc(...)");
        Pair pair4 = new Pair(a.m6091a(strConcat4, "containsValue", "Ljava/lang/Object;", strM26904n5), cVar);
        String strConcat5 = "java/util/".concat("Map");
        String strM26904n6 = enumC20409c.m26904n();
        C19981l.m26524f(strM26904n6, "getDesc(...)");
        Pair pair5 = new Pair(a.m6091a(strConcat5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", strM26904n6), cVar);
        Pair pair6 = new Pair(a.m6091a("java/util/".concat("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), c.MAP_GET_OR_DEFAULT);
        a.C25990a c25990aM6091a2 = a.m6091a("java/util/".concat("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        c cVar2 = c.NULL;
        Pair pair7 = new Pair(c25990aM6091a2, cVar2);
        Pair pair8 = new Pair(a.m6091a("java/util/".concat("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), cVar2);
        String strConcat6 = "java/util/".concat("List");
        EnumC20409c enumC20409c2 = EnumC20409c.INT;
        String strM26904n7 = enumC20409c2.m26904n();
        C19981l.m26524f(strM26904n7, "getDesc(...)");
        a.C25990a c25990aM6091a3 = a.m6091a(strConcat6, "indexOf", "Ljava/lang/Object;", strM26904n7);
        c cVar3 = c.INDEX;
        Pair pair9 = new Pair(c25990aM6091a3, cVar3);
        String strConcat7 = "java/util/".concat("List");
        String strM26904n8 = enumC20409c2.m26904n();
        C19981l.m26524f(strM26904n8, "getDesc(...)");
        Map mapM14324s = C10056H.m14324s(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair(a.m6091a(strConcat7, "lastIndexOf", "Ljava/lang/Object;", strM26904n8), cVar3));
        f13667c = mapM14324s;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C10055G.m14317n(mapM14324s.size()));
        for (Map.Entry entry : mapM14324s.entrySet()) {
            linkedHashMap.put(((a.C25990a) entry.getKey()).f13680e, entry.getValue());
        }
        f13668d = linkedHashMap;
        LinkedHashSet linkedHashSetM14338u = C10060L.m14338u(f13667c.keySet(), f13665a);
        ArrayList arrayList5 = new ArrayList(C10077p.m14397A(linkedHashSetM14338u, 10));
        Iterator it3 = linkedHashSetM14338u.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((a.C25990a) it3.next()).f13677b);
        }
        f13669e = C10083v.m14433R0(arrayList5);
        ArrayList arrayList6 = new ArrayList(C10077p.m14397A(linkedHashSetM14338u, 10));
        Iterator it4 = linkedHashSetM14338u.iterator();
        while (it4.hasNext()) {
            arrayList6.add(((a.C25990a) it4.next()).f13680e);
        }
        f13670f = C10083v.m14433R0(arrayList6);
        EnumC20409c enumC20409c3 = EnumC20409c.INT;
        String strM26904n9 = enumC20409c3.m26904n();
        C19981l.m26524f(strM26904n9, "getDesc(...)");
        a.C25990a c25990aM6091a4 = a.m6091a("java/util/List", "removeAt", strM26904n9, "Ljava/lang/Object;");
        f13671g = c25990aM6091a4;
        String strConcat8 = "java/lang/".concat("Number");
        String strM26904n10 = EnumC20409c.BYTE.m26904n();
        C19981l.m26524f(strM26904n10, "getDesc(...)");
        Pair pair10 = new Pair(a.m6091a(strConcat8, "toByte", "", strM26904n10), C18167f.m24182o("byteValue"));
        String strConcat9 = "java/lang/".concat("Number");
        String strM26904n11 = EnumC20409c.SHORT.m26904n();
        C19981l.m26524f(strM26904n11, "getDesc(...)");
        Pair pair11 = new Pair(a.m6091a(strConcat9, "toShort", "", strM26904n11), C18167f.m24182o("shortValue"));
        String strConcat10 = "java/lang/".concat("Number");
        String strM26904n12 = enumC20409c3.m26904n();
        C19981l.m26524f(strM26904n12, "getDesc(...)");
        Pair pair12 = new Pair(a.m6091a(strConcat10, "toInt", "", strM26904n12), C18167f.m24182o("intValue"));
        String strConcat11 = "java/lang/".concat("Number");
        String strM26904n13 = EnumC20409c.LONG.m26904n();
        C19981l.m26524f(strM26904n13, "getDesc(...)");
        Pair pair13 = new Pair(a.m6091a(strConcat11, "toLong", "", strM26904n13), C18167f.m24182o("longValue"));
        String strConcat12 = "java/lang/".concat("Number");
        String strM26904n14 = EnumC20409c.FLOAT.m26904n();
        C19981l.m26524f(strM26904n14, "getDesc(...)");
        Pair pair14 = new Pair(a.m6091a(strConcat12, "toFloat", "", strM26904n14), C18167f.m24182o("floatValue"));
        String strConcat13 = "java/lang/".concat("Number");
        String strM26904n15 = EnumC20409c.DOUBLE.m26904n();
        C19981l.m26524f(strM26904n15, "getDesc(...)");
        Pair pair15 = new Pair(a.m6091a(strConcat13, "toDouble", "", strM26904n15), C18167f.m24182o("doubleValue"));
        Pair pair16 = new Pair(c25990aM6091a4, C18167f.m24182o("remove"));
        String strConcat14 = "java/lang/".concat("CharSequence");
        String strM26904n16 = enumC20409c3.m26904n();
        C19981l.m26524f(strM26904n16, "getDesc(...)");
        String strM26904n17 = EnumC20409c.CHAR.m26904n();
        C19981l.m26524f(strM26904n17, "getDesc(...)");
        Map mapM14324s2 = C10056H.m14324s(pair10, pair11, pair12, pair13, pair14, pair15, pair16, new Pair(a.m6091a(strConcat14, "get", strM26904n16, strM26904n17), C18167f.m24182o("charAt")));
        f13672h = mapM14324s2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C10055G.m14317n(mapM14324s2.size()));
        for (Map.Entry entry2 : mapM14324s2.entrySet()) {
            linkedHashMap2.put(((a.C25990a) entry2.getKey()).f13680e, entry2.getValue());
        }
        f13673i = linkedHashMap2;
        ?? r10 = f13672h;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : r10.entrySet()) {
            a.C25990a c25990a = (a.C25990a) entry3.getKey();
            C18167f name = (C18167f) entry3.getValue();
            String classInternalName = c25990a.f13676a;
            String str2 = c25990a.f13678c;
            String str3 = c25990a.f13679d;
            C19981l.m26525g(classInternalName, "classInternalName");
            C19981l.m26525g(name, "name");
            String jvmDescriptor = name + '(' + str2 + ')' + str3;
            C19981l.m26525g(jvmDescriptor, "jvmDescriptor");
            linkedHashSet.add(classInternalName + '.' + jvmDescriptor);
        }
        Set setKeySet = f13672h.keySet();
        HashSet hashSet = new HashSet();
        Iterator it5 = setKeySet.iterator();
        while (it5.hasNext()) {
            hashSet.add(((a.C25990a) it5.next()).f13677b);
        }
        f13674j = hashSet;
        Set<Map.Entry> setEntrySet = f13672h.entrySet();
        ArrayList<Pair> arrayList7 = new ArrayList(C10077p.m14397A(setEntrySet, 10));
        for (Map.Entry entry4 : setEntrySet) {
            arrayList7.add(new Pair(((a.C25990a) entry4.getKey()).f13677b, entry4.getValue()));
        }
        int iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList7, 10));
        if (iM14317n < 16) {
            iM14317n = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iM14317n);
        for (Pair pair17 : arrayList7) {
            linkedHashMap3.put((C18167f) pair17.getSecond(), (C18167f) pair17.getFirst());
        }
        f13675k = linkedHashMap3;
    }
}
