package dj;

import bi.C10055G;
import bi.C10077p;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: renamed from: dj.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18171j {
    /* JADX INFO: renamed from: a */
    public static final C18163b m24187a(String str) {
        C18164c c18164c = C18170i.f58425a;
        return new C18163b(C18170i.f58425a, C18167f.m24182o(str));
    }

    /* JADX INFO: renamed from: b */
    public static final C18163b m24188b(String str) {
        C18164c c18164c = C18170i.f58425a;
        return new C18163b(C18170i.f58427c, C18167f.m24182o(str));
    }

    /* JADX INFO: renamed from: c */
    public static final LinkedHashMap m24189c(LinkedHashMap linkedHashMap) {
        Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
        int iM14317n = C10055G.m14317n(C10077p.m14397A(setEntrySet, 10));
        if (iM14317n < 16) {
            iM14317n = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iM14317n);
        for (Map.Entry entry : setEntrySet) {
            Pair pair = new Pair(entry.getValue(), entry.getKey());
            linkedHashMap2.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap2;
    }

    /* JADX INFO: renamed from: d */
    public static final C18163b m24190d(C18167f c18167f) {
        C18164c c18164c = C18170i.f58425a;
        C18163b c18163b = C18170i.f58437m;
        return new C18163b(c18163b.f58402a, C18167f.m24182o(c18167f.m24186g().concat(c18163b.m24164f().m24186g())));
    }

    /* JADX INFO: renamed from: e */
    public static final C18163b m24191e(String str) {
        C18164c c18164c = C18170i.f58425a;
        return new C18163b(C18170i.f58426b, C18167f.m24182o(str));
    }

    /* JADX INFO: renamed from: f */
    public static final C18163b m24192f(C18163b c18163b) {
        C18164c c18164c = C18170i.f58425a;
        return new C18163b(C18170i.f58425a, C18167f.m24182o("U".concat(c18163b.m24164f().m24186g())));
    }
}
