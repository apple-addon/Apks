package N2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.G;
import p042bi.p;
import p042bi.v;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getMigrationFunction$1", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
public final class h extends p150gi.i implements q<M2.d, O2.e, Continuation<? super O2.e>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ M2.d f12673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ O2.e f12674b;

    @Override // p308oi.q
    public final Object invoke(M2.d dVar, O2.e eVar, Continuation<? super O2.e> continuation) {
        h hVar = new h(3, continuation);
        hVar.f12673a = dVar;
        hVar.f12674b = eVar;
        return hVar.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        M2.d dVar = this.f12673a;
        O2.e eVar = this.f12674b;
        Set<O2.e.a<?>> setKeySet = eVar.a().keySet();
        ArrayList arrayList = new ArrayList(p.A(setKeySet, 10));
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((O2.e.a) it.next()).f14422a);
        }
        Map<String, ?> all = dVar.f11976a.getAll();
        l.f(all, "prefs.all");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Set<String> set = dVar.f11977b;
            if (set != null ? set.contains(key) : true) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(G.n(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key2 = entry2.getKey();
            Object value = entry2.getValue();
            if (value instanceof Set) {
                value = v.R0((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry3.getKey())) {
                linkedHashMap3.put(entry3.getKey(), entry3.getValue());
            }
        }
        O2.a aVarD = eVar.d();
        for (Map.Entry entry4 : linkedHashMap3.entrySet()) {
            String name = (String) entry4.getKey();
            Object value2 = entry4.getValue();
            if (value2 instanceof Boolean) {
                aVarD.i(O2.h.a(name), value2);
            } else if (value2 instanceof Float) {
                l.g(name, "name");
                aVarD.i(new O2.e.a<>(name), value2);
            } else if (value2 instanceof Integer) {
                aVarD.i(O2.h.b(name), value2);
            } else if (value2 instanceof Long) {
                aVarD.i(O2.h.c(name), value2);
            } else if (value2 instanceof String) {
                aVarD.i(O2.h.d(name), value2);
            } else if (value2 instanceof Set) {
                O2.e.a<Set<String>> aVarE = O2.h.e(name);
                l.e(value2, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                aVarD.i(aVarE, (Set) value2);
            }
        }
        return aVarD.e();
    }
}
