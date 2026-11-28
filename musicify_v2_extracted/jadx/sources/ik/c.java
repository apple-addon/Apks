package ik;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.J;
import p044bk.j;
import p082de.AbstractC4927f;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f59922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f59923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f59924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f59925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f59926f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Map<p445vi.d<?>, ? extends a> class2ContextualFactory, Map<p445vi.d<?>, ? extends Map<p445vi.d<?>, ? extends p044bk.c<?>>> polyBase2Serializers, Map<p445vi.d<?>, ? extends l<?, ? extends j<?>>> polyBase2DefaultSerializerProvider, Map<p445vi.d<?>, ? extends Map<String, ? extends p044bk.c<?>>> polyBase2NamedSerializers, Map<p445vi.d<?>, ? extends l<? super String, ? extends p044bk.b<?>>> polyBase2DefaultDeserializerProvider, boolean z10) {
        super(20);
        kotlin.jvm.internal.l.g(class2ContextualFactory, "class2ContextualFactory");
        kotlin.jvm.internal.l.g(polyBase2Serializers, "polyBase2Serializers");
        kotlin.jvm.internal.l.g(polyBase2DefaultSerializerProvider, "polyBase2DefaultSerializerProvider");
        kotlin.jvm.internal.l.g(polyBase2NamedSerializers, "polyBase2NamedSerializers");
        kotlin.jvm.internal.l.g(polyBase2DefaultDeserializerProvider, "polyBase2DefaultDeserializerProvider");
        this.f59922b = class2ContextualFactory;
        this.f59923c = polyBase2Serializers;
        this.f59924d = polyBase2DefaultSerializerProvider;
        this.f59925e = polyBase2NamedSerializers;
        this.f59926f = polyBase2DefaultDeserializerProvider;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
    @Override // p082de.AbstractC4927f
    public final <T> p044bk.c<T> Q0(p445vi.d<T> kClass, List<? extends p044bk.c<?>> typeArgumentsSerializers) {
        kotlin.jvm.internal.l.g(kClass, "kClass");
        kotlin.jvm.internal.l.g(typeArgumentsSerializers, "typeArgumentsSerializers");
        a aVar = (a) this.f59922b.get(kClass);
        p044bk.c<T> cVar = aVar != null ? (p044bk.c<T>) aVar.a(typeArgumentsSerializers) : null;
        if (cVar != null) {
            return cVar;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    @Override // p082de.AbstractC4927f
    public final p044bk.b R0(String str, p445vi.d baseClass) {
        kotlin.jvm.internal.l.g(baseClass, "baseClass");
        Map map = (Map) this.f59925e.get(baseClass);
        p044bk.c cVar = map != null ? (p044bk.c) map.get(str) : null;
        if (cVar == null) {
            cVar = null;
        }
        if (cVar != null) {
            return cVar;
        }
        Object obj = this.f59926f.get(baseClass);
        l lVar = J.e(1, obj) ? (l) obj : null;
        if (lVar != null) {
            return (p044bk.b) lVar.invoke(str);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.Map] */
    @Override // p082de.AbstractC4927f
    public final <T> j<T> S0(p445vi.d<? super T> baseClass, T value) {
        p044bk.c cVar;
        kotlin.jvm.internal.l.g(baseClass, "baseClass");
        kotlin.jvm.internal.l.g(value, "value");
        if (baseClass.c(value)) {
            Map map = (Map) this.f59923c.get(baseClass);
            if (map != null) {
                cVar = (p044bk.c) map.get(G.f62970a.b(value.getClass()));
            } else {
                cVar = null;
            }
            if (cVar == null) {
                cVar = null;
            }
            if (cVar != null) {
                return cVar;
            }
            Object obj = this.f59924d.get(baseClass);
            l lVar = J.e(1, obj) ? (l) obj : null;
            if (lVar != null) {
                return (j) lVar.invoke(value);
            }
        }
        return null;
    }
}
