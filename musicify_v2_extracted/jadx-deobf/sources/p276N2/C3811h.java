package p276N2;

import ai.C8541r;
import bi.C10055G;
import bi.C10077p;
import bi.C10083v;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p255M2.C3598d;
import p296O2.AbstractC4310e;
import p296O2.C4306a;
import p296O2.C4313h;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: N2.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getMigrationFunction$1", m24904f = "SharedPreferencesMigration.android.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C3811h extends AbstractC18781i implements InterfaceC21238q<C3598d, AbstractC4310e, Continuation<? super AbstractC4310e>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C3598d f12827a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ AbstractC4310e f12828b;

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(C3598d c3598d, AbstractC4310e abstractC4310e, Continuation<? super AbstractC4310e> continuation) {
        C3811h c3811h = new C3811h(3, continuation);
        c3811h.f12827a = c3598d;
        c3811h.f12828b = abstractC4310e;
        return c3811h.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C3598d c3598d = this.f12827a;
        AbstractC4310e abstractC4310e = this.f12828b;
        Set<AbstractC4310e.a<?>> setKeySet = abstractC4310e.mo6532a().keySet();
        ArrayList arrayList = new ArrayList(C10077p.m14397A(setKeySet, 10));
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC4310e.a) it.next()).f14605a);
        }
        Map<String, ?> all = c3598d.f12117a.getAll();
        C19981l.m26524f(all, "prefs.all");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Set<String> set = c3598d.f12118b;
            if (set != null ? set.contains(key) : true) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C10055G.m14317n(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key2 = entry2.getKey();
            Object value = entry2.getValue();
            if (value instanceof Set) {
                value = C10083v.m14433R0((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry3.getKey())) {
                linkedHashMap3.put(entry3.getKey(), entry3.getValue());
            }
        }
        C4306a c4306aM6539d = abstractC4310e.m6539d();
        for (Map.Entry entry4 : linkedHashMap3.entrySet()) {
            String name = (String) entry4.getKey();
            Object value2 = entry4.getValue();
            if (value2 instanceof Boolean) {
                c4306aM6539d.m6538i(C4313h.m6542a(name), value2);
            } else if (value2 instanceof Float) {
                C19981l.m26525g(name, "name");
                c4306aM6539d.m6538i(new AbstractC4310e.a<>(name), value2);
            } else if (value2 instanceof Integer) {
                c4306aM6539d.m6538i(C4313h.m6543b(name), value2);
            } else if (value2 instanceof Long) {
                c4306aM6539d.m6538i(C4313h.m6544c(name), value2);
            } else if (value2 instanceof String) {
                c4306aM6539d.m6538i(C4313h.m6545d(name), value2);
            } else if (value2 instanceof Set) {
                AbstractC4310e.a<Set<String>> aVarM6546e = C4313h.m6546e(name);
                C19981l.m26523e(value2, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                c4306aM6539d.m6538i(aVarM6546e, (Set) value2);
            }
        }
        return c4306aM6539d.m6540e();
    }
}
