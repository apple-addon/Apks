package p291Ni;

import bi.C10056H;
import dj.C18163b;
import dj.C18164c;
import dj.C18170i;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: renamed from: Ni.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4027n {

    /* JADX INFO: renamed from: a */
    public static final LinkedHashMap f13696a;

    /* JADX INFO: renamed from: b */
    public static final Map<C18164c, C18164c> f13697b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f13696a = linkedHashMap;
        m6112b(C18170i.f58447w, m6111a("java.util.ArrayList", "java.util.LinkedList"));
        m6112b(C18170i.f58448x, m6111a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        m6112b(C18170i.f58449y, m6111a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        C18164c c18164c = new C18164c("java.util.function.Function");
        m6112b(new C18163b(c18164c.m24169b(), c18164c.f58406a.m24177f()), m6111a("java.util.function.UnaryOperator"));
        C18164c c18164c2 = new C18164c("java.util.function.BiFunction");
        m6112b(new C18163b(c18164c2.m24169b(), c18164c2.f58406a.m24177f()), m6111a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new Pair(((C18163b) entry.getKey()).m24160a(), ((C18163b) entry.getValue()).m24160a()));
        }
        f13697b = C10056H.m14330y(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m6111a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            C18164c c18164c = new C18164c(str);
            arrayList.add(new C18163b(c18164c.m24169b(), c18164c.f58406a.m24177f()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static void m6112b(C18163b c18163b, ArrayList arrayList) {
        for (Object obj : arrayList) {
            f13696a.put(obj, c18163b);
        }
    }
}
