package ik;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import p042bi.v;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<Base> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p445vi.d<Base> f59919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f59920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l<? super String, ? extends p044bk.b<? extends Base>> f59921c;

    public b(p445vi.d baseClass) {
        kotlin.jvm.internal.l.g(baseClass, "baseClass");
        this.f59919a = baseClass;
        this.f59920b = new ArrayList();
    }

    public final void a(e eVar) {
        Object next;
        p445vi.d dVar;
        Iterator it = this.f59920b.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            p445vi.d<Base> baseClass = this.f59919a;
            if (!zHasNext) {
                l<? super String, ? extends p044bk.b<? extends Base>> defaultDeserializerProvider = this.f59921c;
                if (defaultDeserializerProvider != null) {
                    eVar.getClass();
                    kotlin.jvm.internal.l.g(baseClass, "baseClass");
                    kotlin.jvm.internal.l.g(defaultDeserializerProvider, "defaultDeserializerProvider");
                    HashMap map = eVar.f59931e;
                    l lVar = (l) map.get(baseClass);
                    if (lVar == null || lVar.equals(defaultDeserializerProvider)) {
                        map.put(baseClass, defaultDeserializerProvider);
                        return;
                    }
                    throw new IllegalArgumentException("Default deserializers provider for " + baseClass + " is already registered: " + lVar);
                }
                return;
            }
            Pair pair = (Pair) it.next();
            p445vi.d concreteClass = (p445vi.d) pair.component1();
            p044bk.c concreteSerializer = (p044bk.c) pair.component2();
            kotlin.jvm.internal.l.e(concreteClass, "null cannot be cast to non-null type kotlin.reflect.KClass<Base of kotlinx.serialization.modules.PolymorphicModuleBuilder>");
            kotlin.jvm.internal.l.e(concreteSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            eVar.getClass();
            kotlin.jvm.internal.l.g(baseClass, "baseClass");
            kotlin.jvm.internal.l.g(concreteClass, "concreteClass");
            kotlin.jvm.internal.l.g(concreteSerializer, "concreteSerializer");
            String strH = concreteSerializer.getDescriptor().h();
            HashMap map2 = eVar.f59928b;
            Object map3 = map2.get(baseClass);
            if (map3 == null) {
                map3 = new HashMap();
                map2.put(baseClass, map3);
            }
            Map map4 = (Map) map3;
            HashMap map5 = eVar.f59930d;
            Object map6 = map5.get(baseClass);
            if (map6 == null) {
                map6 = new HashMap();
                map5.put(baseClass, map6);
            }
            Map map7 = (Map) map6;
            p044bk.c cVar = (p044bk.c) map4.get(concreteClass);
            if (cVar != null && !cVar.equals(concreteSerializer)) {
                throw new d("Serializer for " + concreteClass + " already registered in the scope of " + baseClass);
            }
            p044bk.c cVar2 = (p044bk.c) map7.get(strH);
            if (cVar2 != null && !cVar2.equals(concreteSerializer)) {
                Iterator it2 = v.Q(map4.entrySet()).f36256b.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (((Map.Entry) next).getValue() != cVar2);
                Map.Entry entry = (Map.Entry) next;
                if (entry == null || (dVar = (p445vi.d) entry.getKey()) == null) {
                    throw new IllegalStateException(("Name " + strH + " is registered in the module but no Kotlin class is associated with it.").toString());
                }
                throw new IllegalArgumentException("Multiple polymorphic serializers in a scope of '" + baseClass + "' have the same serial name '" + strH + "': " + concreteSerializer + " for '" + concreteClass + "' and " + cVar2 + " for '" + dVar + '\'');
            }
            map4.put(concreteClass, concreteSerializer);
            map7.put(strH, concreteSerializer);
        }
    }

    public final void b(l<? super String, ? extends p044bk.b<? extends Base>> lVar) {
        if (this.f59921c == null) {
            this.f59921c = lVar;
            return;
        }
        throw new IllegalArgumentException(("Default deserializer provider is already registered for class " + this.f59919a + ": " + this.f59921c).toString());
    }

    public final <T extends Base> void c(p445vi.d<T> subclass, p044bk.c<T> serializer) {
        kotlin.jvm.internal.l.g(subclass, "subclass");
        kotlin.jvm.internal.l.g(serializer, "serializer");
        this.f59920b.add(new Pair(subclass, serializer));
    }
}
