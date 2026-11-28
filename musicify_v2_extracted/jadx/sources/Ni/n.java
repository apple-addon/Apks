package Ni;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f13522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<p087dj.c, p087dj.c> f13523b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f13522a = linkedHashMap;
        b(p087dj.i.w, a("java.util.ArrayList", "java.util.LinkedList"));
        b(p087dj.i.f56937x, a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        b(p087dj.i.f56938y, a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        p087dj.c cVar = new p087dj.c("java.util.function.Function");
        b(new p087dj.b(cVar.b(), cVar.f56897a.f()), a("java.util.function.UnaryOperator"));
        p087dj.c cVar2 = new p087dj.c("java.util.function.BiFunction");
        b(new p087dj.b(cVar2.b(), cVar2.f56897a.f()), a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new Pair(((p087dj.b) entry.getKey()).a(), ((p087dj.b) entry.getValue()).a()));
        }
        f13523b = p042bi.H.y(arrayList);
    }

    public static ArrayList a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            p087dj.c cVar = new p087dj.c(str);
            arrayList.add(new p087dj.b(cVar.b(), cVar.f56897a.f()));
        }
        return arrayList;
    }

    public static void b(p087dj.b bVar, ArrayList arrayList) {
        for (Object obj : arrayList) {
            f13522a.put(obj, bVar);
        }
    }
}
