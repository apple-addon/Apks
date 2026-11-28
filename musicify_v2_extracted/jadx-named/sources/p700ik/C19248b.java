package p700ik;

import bi.C10083v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10090b;
import p569bk.InterfaceC10091c;
import p803oi.InterfaceC21233l;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: ik.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19248b<Base> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23815d<Base> f61487a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f61488b;

    /* JADX INFO: renamed from: c */
    public InterfaceC21233l<? super String, ? extends InterfaceC10090b<? extends Base>> f61489c;

    public C19248b(InterfaceC23815d baseClass) {
        C19981l.m26525g(baseClass, "baseClass");
        this.f61487a = baseClass;
        this.f61488b = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m25604a(C19251e c19251e) {
        Object next;
        InterfaceC23815d interfaceC23815d;
        Iterator it = this.f61488b.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            InterfaceC23815d<Base> baseClass = this.f61487a;
            if (!zHasNext) {
                InterfaceC21233l<? super String, ? extends InterfaceC10090b<? extends Base>> defaultDeserializerProvider = this.f61489c;
                if (defaultDeserializerProvider != null) {
                    c19251e.getClass();
                    C19981l.m26525g(baseClass, "baseClass");
                    C19981l.m26525g(defaultDeserializerProvider, "defaultDeserializerProvider");
                    HashMap map = c19251e.f61499e;
                    InterfaceC21233l interfaceC21233l = (InterfaceC21233l) map.get(baseClass);
                    if (interfaceC21233l == null || interfaceC21233l.equals(defaultDeserializerProvider)) {
                        map.put(baseClass, defaultDeserializerProvider);
                        return;
                    }
                    throw new IllegalArgumentException("Default deserializers provider for " + baseClass + " is already registered: " + interfaceC21233l);
                }
                return;
            }
            Pair pair = (Pair) it.next();
            InterfaceC23815d concreteClass = (InterfaceC23815d) pair.component1();
            InterfaceC10091c concreteSerializer = (InterfaceC10091c) pair.component2();
            C19981l.m26523e(concreteClass, "null cannot be cast to non-null type kotlin.reflect.KClass<Base of kotlinx.serialization.modules.PolymorphicModuleBuilder>");
            C19981l.m26523e(concreteSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            c19251e.getClass();
            C19981l.m26525g(baseClass, "baseClass");
            C19981l.m26525g(concreteClass, "concreteClass");
            C19981l.m26525g(concreteSerializer, "concreteSerializer");
            String strMo24201h = concreteSerializer.getDescriptor().mo24201h();
            HashMap map2 = c19251e.f61496b;
            Object map3 = map2.get(baseClass);
            if (map3 == null) {
                map3 = new HashMap();
                map2.put(baseClass, map3);
            }
            Map map4 = (Map) map3;
            HashMap map5 = c19251e.f61498d;
            Object map6 = map5.get(baseClass);
            if (map6 == null) {
                map6 = new HashMap();
                map5.put(baseClass, map6);
            }
            Map map7 = (Map) map6;
            InterfaceC10091c interfaceC10091c = (InterfaceC10091c) map4.get(concreteClass);
            if (interfaceC10091c != null && !interfaceC10091c.equals(concreteSerializer)) {
                throw new C19250d("Serializer for " + concreteClass + " already registered in the scope of " + baseClass);
            }
            InterfaceC10091c interfaceC10091c2 = (InterfaceC10091c) map7.get(strMo24201h);
            if (interfaceC10091c2 != null && !interfaceC10091c2.equals(concreteSerializer)) {
                Iterator it2 = C10083v.m14430Q(map4.entrySet()).f36817b.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (((Map.Entry) next).getValue() != interfaceC10091c2);
                Map.Entry entry = (Map.Entry) next;
                if (entry == null || (interfaceC23815d = (InterfaceC23815d) entry.getKey()) == null) {
                    throw new IllegalStateException(("Name " + strMo24201h + " is registered in the module but no Kotlin class is associated with it.").toString());
                }
                throw new IllegalArgumentException("Multiple polymorphic serializers in a scope of '" + baseClass + "' have the same serial name '" + strMo24201h + "': " + concreteSerializer + " for '" + concreteClass + "' and " + interfaceC10091c2 + " for '" + interfaceC23815d + '\'');
            }
            map4.put(concreteClass, concreteSerializer);
            map7.put(strMo24201h, concreteSerializer);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m25605b(InterfaceC21233l<? super String, ? extends InterfaceC10090b<? extends Base>> interfaceC21233l) {
        if (this.f61489c == null) {
            this.f61489c = interfaceC21233l;
            return;
        }
        throw new IllegalArgumentException(("Default deserializer provider is already registered for class " + this.f61487a + ": " + this.f61489c).toString());
    }

    /* JADX INFO: renamed from: c */
    public final <T extends Base> void m25606c(InterfaceC23815d<T> subclass, InterfaceC10091c<T> serializer) {
        C19981l.m26525g(subclass, "subclass");
        C19981l.m26525g(serializer, "serializer");
        this.f61488b.add(new Pair(subclass, serializer));
    }
}
