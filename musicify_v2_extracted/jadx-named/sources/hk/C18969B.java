package hk;

import dk.AbstractC18182j;
import dk.InterfaceC18177e;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.C19981l;
import p135G5.C1555k;
import p569bk.C10097i;
import p660gk.AbstractC18808c;
import p660gk.InterfaceC18822q;

/* JADX INFO: renamed from: hk.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18969B {

    /* JADX INFO: renamed from: a */
    public static final C19013s.a<Map<String, Integer>> f60825a = new C19013s.a<>();

    /* JADX INFO: renamed from: a */
    public static final int m25165a(InterfaceC18177e interfaceC18177e, AbstractC18808c json, String name) {
        C19981l.m26525g(interfaceC18177e, "<this>");
        C19981l.m26525g(json, "json");
        C19981l.m26525g(name, "name");
        m25168d(interfaceC18177e, json);
        int iMo24196c = interfaceC18177e.mo24196c(name);
        if (iMo24196c != -3 || !json.f60460a.f60489i) {
            return iMo24196c;
        }
        C19013s.a<Map<String, Integer>> aVar = f60825a;
        C1555k c1555k = new C1555k(interfaceC18177e, 5, json);
        C19013s c19013s = json.f60462c;
        c19013s.getClass();
        Object objM25247a = c19013s.m25247a(interfaceC18177e, aVar);
        if (objM25247a == null) {
            objM25247a = c1555k.invoke();
            ConcurrentHashMap concurrentHashMap = c19013s.f60933a;
            Object concurrentHashMap2 = concurrentHashMap.get(interfaceC18177e);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                concurrentHashMap.put(interfaceC18177e, concurrentHashMap2);
            }
            ((Map) concurrentHashMap2).put(aVar, objM25247a);
        }
        Integer num = (Integer) ((Map) objM25247a).get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    /* JADX INFO: renamed from: b */
    public static final int m25166b(InterfaceC18177e interfaceC18177e, AbstractC18808c json, String name, String suffix) {
        C19981l.m26525g(interfaceC18177e, "<this>");
        C19981l.m26525g(json, "json");
        C19981l.m26525g(name, "name");
        C19981l.m26525g(suffix, "suffix");
        int iM25165a = m25165a(interfaceC18177e, json, name);
        if (iM25165a != -3) {
            return iM25165a;
        }
        throw new C10097i(interfaceC18177e.mo24201h() + " does not contain element with name '" + name + '\'' + suffix);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m25167c(InterfaceC18177e interfaceC18177e, AbstractC18808c json) {
        C19981l.m26525g(interfaceC18177e, "<this>");
        C19981l.m26525g(json, "json");
        if (json.f60460a.f60482b) {
            return true;
        }
        List<Annotation> annotations = interfaceC18177e.getAnnotations();
        if ((annotations instanceof Collection) && annotations.isEmpty()) {
            return false;
        }
        Iterator<T> it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof InterfaceC18822q) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final void m25168d(InterfaceC18177e interfaceC18177e, AbstractC18808c json) {
        C19981l.m26525g(interfaceC18177e, "<this>");
        C19981l.m26525g(json, "json");
        C19981l.m26521c(interfaceC18177e.getKind(), AbstractC18182j.a.f58488a);
    }
}
