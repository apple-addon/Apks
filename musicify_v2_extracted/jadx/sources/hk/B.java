package hk;

import gk.AbstractC5005c;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5036s.a<Map<String, Integer>> f59264a = new C5036s.a<>();

    public static final int a(p088dk.e eVar, AbstractC5005c json, String name) {
        kotlin.jvm.internal.l.g(eVar, "<this>");
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(name, "name");
        d(eVar, json);
        int iC = eVar.c(name);
        if (iC != -3 || !json.f58900a.f58929i) {
            return iC;
        }
        C5036s.a<Map<String, Integer>> aVar = f59264a;
        G5.k kVar = new G5.k(eVar, 5, json);
        C5036s c5036s = json.f58902c;
        c5036s.getClass();
        Object objA = c5036s.a(eVar, aVar);
        if (objA == null) {
            objA = kVar.invoke();
            ConcurrentHashMap concurrentHashMap = c5036s.f59371a;
            Object concurrentHashMap2 = concurrentHashMap.get(eVar);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                concurrentHashMap.put(eVar, concurrentHashMap2);
            }
            ((Map) concurrentHashMap2).put(aVar, objA);
        }
        Integer num = (Integer) ((Map) objA).get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final int b(p088dk.e eVar, AbstractC5005c json, String name, String suffix) {
        kotlin.jvm.internal.l.g(eVar, "<this>");
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(suffix, "suffix");
        int iA = a(eVar, json, name);
        if (iA != -3) {
            return iA;
        }
        throw new p044bk.i(eVar.h() + " does not contain element with name '" + name + '\'' + suffix);
    }

    public static final boolean c(p088dk.e eVar, AbstractC5005c json) {
        kotlin.jvm.internal.l.g(eVar, "<this>");
        kotlin.jvm.internal.l.g(json, "json");
        if (json.f58900a.f58922b) {
            return true;
        }
        List<Annotation> annotations = eVar.getAnnotations();
        if ((annotations instanceof Collection) && annotations.isEmpty()) {
            return false;
        }
        Iterator<T> it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof gk.q) {
                return true;
            }
        }
        return false;
    }

    public static final void d(p088dk.e eVar, AbstractC5005c json) {
        kotlin.jvm.internal.l.g(eVar, "<this>");
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.c(eVar.getKind(), dk.j.a.f56976a);
    }
}
