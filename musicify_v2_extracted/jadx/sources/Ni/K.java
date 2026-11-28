package Ni;

import H.C1151a;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f13493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f13494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f13495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f13496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set<p087dj.f> f13497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Set<String> f13498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a.C0134a f13499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f13500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final LinkedHashMap f13501i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final HashSet f13502j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final LinkedHashMap f13503k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: Ni.K$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0134a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f13504a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final p087dj.f f13505b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f13506c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final String f13507d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final String f13508e;

            public C0134a(String classInternalName, p087dj.f fVar, String str, String str2) {
                kotlin.jvm.internal.l.g(classInternalName, "classInternalName");
                this.f13504a = classInternalName;
                this.f13505b = fVar;
                this.f13506c = str;
                this.f13507d = str2;
                String jvmDescriptor = fVar + '(' + str + ')' + str2;
                kotlin.jvm.internal.l.g(jvmDescriptor, "jvmDescriptor");
                this.f13508e = classInternalName + '.' + jvmDescriptor;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0134a)) {
                    return false;
                }
                C0134a c0134a = (C0134a) obj;
                return kotlin.jvm.internal.l.c(this.f13504a, c0134a.f13504a) && kotlin.jvm.internal.l.c(this.f13505b, c0134a.f13505b) && kotlin.jvm.internal.l.c(this.f13506c, c0134a.f13506c) && kotlin.jvm.internal.l.c(this.f13507d, c0134a.f13507d);
            }

            public final int hashCode() {
                return this.f13507d.hashCode() + J3.C.a((this.f13505b.hashCode() + (this.f13504a.hashCode() * 31)) * 31, 31, this.f13506c);
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("NameAndSignature(classInternalName=");
                sb2.append(this.f13504a);
                sb2.append(", name=");
                sb2.append(this.f13505b);
                sb2.append(", parameters=");
                sb2.append(this.f13506c);
                sb2.append(", returnType=");
                return C1151a.f(sb2, this.f13507d, ')');
            }
        }

        public static final C0134a a(String str, String str2, String str3, String str4) {
            ArrayList arrayList = K.f13493a;
            return new C0134a(str, p087dj.f.o(str2), str3, str4);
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
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        ONE_COLLECTION_PARAMETER(0, false),
        OBJECT_PARAMETER_NON_GENERIC(1, true),
        OBJECT_PARAMETER_GENERIC(2, true);

        private static final /* synthetic */ p169hi.a $ENTRIES;
        private final boolean isObjectReplacedWithTypeParameter;
        private final String valueParametersSignature;

        static {
            $ENTRIES = C4609h0.e(bVarArr);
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
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c FALSE;
        public static final c INDEX;
        public static final c MAP_GET_OR_DEFAULT;
        public static final c NULL;
        private final Object defaultValue;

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
            $ENTRIES = C4609h0.e(cVarArr);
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
        Set<String> setQ0 = p042bi.n.q0(new String[]{"containsAll", "removeAll", "retainAll"});
        ArrayList arrayList = new ArrayList(p042bi.p.A(setQ0, 10));
        for (String str : setQ0) {
            String strN = p249lj.c.BOOLEAN.n();
            kotlin.jvm.internal.l.f(strN, "getDesc(...)");
            arrayList.add(a.a("java/util/Collection", str, "Ljava/util/Collection;", strN));
        }
        f13493a = arrayList;
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((a.C0134a) it.next()).f13508e);
        }
        f13494b = arrayList2;
        ArrayList arrayList3 = f13493a;
        ArrayList arrayList4 = new ArrayList(p042bi.p.A(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((a.C0134a) it2.next()).f13505b.e());
        }
        String strConcat = "java/util/".concat("Collection");
        p249lj.c cVar = p249lj.c.BOOLEAN;
        String strN2 = cVar.n();
        kotlin.jvm.internal.l.f(strN2, "getDesc(...)");
        a.C0134a c0134aA = a.a(strConcat, "contains", "Ljava/lang/Object;", strN2);
        c cVar2 = c.FALSE;
        Pair pair = new Pair(c0134aA, cVar2);
        String strConcat2 = "java/util/".concat("Collection");
        String strN3 = cVar.n();
        kotlin.jvm.internal.l.f(strN3, "getDesc(...)");
        Pair pair2 = new Pair(a.a(strConcat2, "remove", "Ljava/lang/Object;", strN3), cVar2);
        String strConcat3 = "java/util/".concat("Map");
        String strN4 = cVar.n();
        kotlin.jvm.internal.l.f(strN4, "getDesc(...)");
        Pair pair3 = new Pair(a.a(strConcat3, "containsKey", "Ljava/lang/Object;", strN4), cVar2);
        String strConcat4 = "java/util/".concat("Map");
        String strN5 = cVar.n();
        kotlin.jvm.internal.l.f(strN5, "getDesc(...)");
        Pair pair4 = new Pair(a.a(strConcat4, "containsValue", "Ljava/lang/Object;", strN5), cVar2);
        String strConcat5 = "java/util/".concat("Map");
        String strN6 = cVar.n();
        kotlin.jvm.internal.l.f(strN6, "getDesc(...)");
        Pair pair5 = new Pair(a.a(strConcat5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", strN6), cVar2);
        Pair pair6 = new Pair(a.a("java/util/".concat("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), c.MAP_GET_OR_DEFAULT);
        a.C0134a c0134aA2 = a.a("java/util/".concat("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        c cVar3 = c.NULL;
        Pair pair7 = new Pair(c0134aA2, cVar3);
        Pair pair8 = new Pair(a.a("java/util/".concat("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), cVar3);
        String strConcat6 = "java/util/".concat("List");
        p249lj.c cVar4 = p249lj.c.INT;
        String strN7 = cVar4.n();
        kotlin.jvm.internal.l.f(strN7, "getDesc(...)");
        a.C0134a c0134aA3 = a.a(strConcat6, "indexOf", "Ljava/lang/Object;", strN7);
        c cVar5 = c.INDEX;
        Pair pair9 = new Pair(c0134aA3, cVar5);
        String strConcat7 = "java/util/".concat("List");
        String strN8 = cVar4.n();
        kotlin.jvm.internal.l.f(strN8, "getDesc(...)");
        Map mapS = p042bi.H.s(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair(a.a(strConcat7, "lastIndexOf", "Ljava/lang/Object;", strN8), cVar5));
        f13495c = mapS;
        LinkedHashMap linkedHashMap = new LinkedHashMap(p042bi.G.n(mapS.size()));
        for (Map.Entry entry : mapS.entrySet()) {
            linkedHashMap.put(((a.C0134a) entry.getKey()).f13508e, entry.getValue());
        }
        f13496d = linkedHashMap;
        LinkedHashSet linkedHashSetU = p042bi.L.u(f13495c.keySet(), f13493a);
        ArrayList arrayList5 = new ArrayList(p042bi.p.A(linkedHashSetU, 10));
        Iterator it3 = linkedHashSetU.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((a.C0134a) it3.next()).f13505b);
        }
        f13497e = p042bi.v.R0(arrayList5);
        ArrayList arrayList6 = new ArrayList(p042bi.p.A(linkedHashSetU, 10));
        Iterator it4 = linkedHashSetU.iterator();
        while (it4.hasNext()) {
            arrayList6.add(((a.C0134a) it4.next()).f13508e);
        }
        f13498f = p042bi.v.R0(arrayList6);
        p249lj.c cVar6 = p249lj.c.INT;
        String strN9 = cVar6.n();
        kotlin.jvm.internal.l.f(strN9, "getDesc(...)");
        a.C0134a c0134aA4 = a.a("java/util/List", "removeAt", strN9, "Ljava/lang/Object;");
        f13499g = c0134aA4;
        String strConcat8 = "java/lang/".concat("Number");
        String strN10 = p249lj.c.BYTE.n();
        kotlin.jvm.internal.l.f(strN10, "getDesc(...)");
        Pair pair10 = new Pair(a.a(strConcat8, "toByte", "", strN10), p087dj.f.o("byteValue"));
        String strConcat9 = "java/lang/".concat("Number");
        String strN11 = p249lj.c.SHORT.n();
        kotlin.jvm.internal.l.f(strN11, "getDesc(...)");
        Pair pair11 = new Pair(a.a(strConcat9, "toShort", "", strN11), p087dj.f.o("shortValue"));
        String strConcat10 = "java/lang/".concat("Number");
        String strN12 = cVar6.n();
        kotlin.jvm.internal.l.f(strN12, "getDesc(...)");
        Pair pair12 = new Pair(a.a(strConcat10, "toInt", "", strN12), p087dj.f.o("intValue"));
        String strConcat11 = "java/lang/".concat("Number");
        String strN13 = p249lj.c.LONG.n();
        kotlin.jvm.internal.l.f(strN13, "getDesc(...)");
        Pair pair13 = new Pair(a.a(strConcat11, "toLong", "", strN13), p087dj.f.o("longValue"));
        String strConcat12 = "java/lang/".concat("Number");
        String strN14 = p249lj.c.FLOAT.n();
        kotlin.jvm.internal.l.f(strN14, "getDesc(...)");
        Pair pair14 = new Pair(a.a(strConcat12, "toFloat", "", strN14), p087dj.f.o("floatValue"));
        String strConcat13 = "java/lang/".concat("Number");
        String strN15 = p249lj.c.DOUBLE.n();
        kotlin.jvm.internal.l.f(strN15, "getDesc(...)");
        Pair pair15 = new Pair(a.a(strConcat13, "toDouble", "", strN15), p087dj.f.o("doubleValue"));
        Pair pair16 = new Pair(c0134aA4, p087dj.f.o("remove"));
        String strConcat14 = "java/lang/".concat("CharSequence");
        String strN16 = cVar6.n();
        kotlin.jvm.internal.l.f(strN16, "getDesc(...)");
        String strN17 = p249lj.c.CHAR.n();
        kotlin.jvm.internal.l.f(strN17, "getDesc(...)");
        Map mapS2 = p042bi.H.s(pair10, pair11, pair12, pair13, pair14, pair15, pair16, new Pair(a.a(strConcat14, "get", strN16, strN17), p087dj.f.o("charAt")));
        f13500h = mapS2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(p042bi.G.n(mapS2.size()));
        for (Map.Entry entry2 : mapS2.entrySet()) {
            linkedHashMap2.put(((a.C0134a) entry2.getKey()).f13508e, entry2.getValue());
        }
        f13501i = linkedHashMap2;
        ?? r10 = f13500h;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : r10.entrySet()) {
            a.C0134a c0134a = (a.C0134a) entry3.getKey();
            p087dj.f name = (p087dj.f) entry3.getValue();
            String classInternalName = c0134a.f13504a;
            String str2 = c0134a.f13506c;
            String str3 = c0134a.f13507d;
            kotlin.jvm.internal.l.g(classInternalName, "classInternalName");
            kotlin.jvm.internal.l.g(name, "name");
            String jvmDescriptor = name + '(' + str2 + ')' + str3;
            kotlin.jvm.internal.l.g(jvmDescriptor, "jvmDescriptor");
            linkedHashSet.add(classInternalName + '.' + jvmDescriptor);
        }
        Set setKeySet = f13500h.keySet();
        HashSet hashSet = new HashSet();
        Iterator it5 = setKeySet.iterator();
        while (it5.hasNext()) {
            hashSet.add(((a.C0134a) it5.next()).f13505b);
        }
        f13502j = hashSet;
        Set<Map.Entry> setEntrySet = f13500h.entrySet();
        ArrayList<Pair> arrayList7 = new ArrayList(p042bi.p.A(setEntrySet, 10));
        for (Map.Entry entry4 : setEntrySet) {
            arrayList7.add(new Pair(((a.C0134a) entry4.getKey()).f13505b, entry4.getValue()));
        }
        int iN = p042bi.G.n(p042bi.p.A(arrayList7, 10));
        if (iN < 16) {
            iN = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iN);
        for (Pair pair17 : arrayList7) {
            linkedHashMap3.put((p087dj.f) pair17.getSecond(), (p087dj.f) pair17.getFirst());
        }
        f13503k = linkedHashMap3;
    }
}
