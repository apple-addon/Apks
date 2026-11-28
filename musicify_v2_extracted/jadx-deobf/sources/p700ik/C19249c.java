package p700ik;

import de.AbstractC18125f;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10090b;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10098j;
import p803oi.InterfaceC21233l;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: ik.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19249c extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public final Object f61490b;

    /* JADX INFO: renamed from: c */
    public final Object f61491c;

    /* JADX INFO: renamed from: d */
    public final Object f61492d;

    /* JADX INFO: renamed from: e */
    public final Object f61493e;

    /* JADX INFO: renamed from: f */
    public final Object f61494f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19249c(Map<InterfaceC23815d<?>, ? extends AbstractC19247a> class2ContextualFactory, Map<InterfaceC23815d<?>, ? extends Map<InterfaceC23815d<?>, ? extends InterfaceC10091c<?>>> polyBase2Serializers, Map<InterfaceC23815d<?>, ? extends InterfaceC21233l<?, ? extends InterfaceC10098j<?>>> polyBase2DefaultSerializerProvider, Map<InterfaceC23815d<?>, ? extends Map<String, ? extends InterfaceC10091c<?>>> polyBase2NamedSerializers, Map<InterfaceC23815d<?>, ? extends InterfaceC21233l<? super String, ? extends InterfaceC10090b<?>>> polyBase2DefaultDeserializerProvider, boolean z10) {
        super(20);
        C19981l.m26525g(class2ContextualFactory, "class2ContextualFactory");
        C19981l.m26525g(polyBase2Serializers, "polyBase2Serializers");
        C19981l.m26525g(polyBase2DefaultSerializerProvider, "polyBase2DefaultSerializerProvider");
        C19981l.m26525g(polyBase2NamedSerializers, "polyBase2NamedSerializers");
        C19981l.m26525g(polyBase2DefaultDeserializerProvider, "polyBase2DefaultDeserializerProvider");
        this.f61490b = class2ContextualFactory;
        this.f61491c = polyBase2Serializers;
        this.f61492d = polyBase2DefaultSerializerProvider;
        this.f61493e = polyBase2NamedSerializers;
        this.f61494f = polyBase2DefaultDeserializerProvider;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: Q0 */
    public final <T> InterfaceC10091c<T> mo24111Q0(InterfaceC23815d<T> kClass, List<? extends InterfaceC10091c<?>> typeArgumentsSerializers) {
        C19981l.m26525g(kClass, "kClass");
        C19981l.m26525g(typeArgumentsSerializers, "typeArgumentsSerializers");
        AbstractC19247a abstractC19247a = (AbstractC19247a) this.f61490b.get(kClass);
        InterfaceC10091c<T> interfaceC10091c = abstractC19247a != null ? (InterfaceC10091c<T>) abstractC19247a.mo25603a(typeArgumentsSerializers) : null;
        if (interfaceC10091c != null) {
            return interfaceC10091c;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: R0 */
    public final InterfaceC10090b mo24112R0(String str, InterfaceC23815d baseClass) {
        C19981l.m26525g(baseClass, "baseClass");
        Map map = (Map) this.f61493e.get(baseClass);
        InterfaceC10091c interfaceC10091c = map != null ? (InterfaceC10091c) map.get(str) : null;
        if (interfaceC10091c == null) {
            interfaceC10091c = null;
        }
        if (interfaceC10091c != null) {
            return interfaceC10091c;
        }
        Object obj = this.f61494f.get(baseClass);
        InterfaceC21233l interfaceC21233l = C19968J.m26507e(1, obj) ? (InterfaceC21233l) obj : null;
        if (interfaceC21233l != null) {
            return (InterfaceC10090b) interfaceC21233l.invoke(str);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.Map] */
    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: S0 */
    public final <T> InterfaceC10098j<T> mo24113S0(InterfaceC23815d<? super T> baseClass, T value) {
        InterfaceC10091c interfaceC10091c;
        C19981l.m26525g(baseClass, "baseClass");
        C19981l.m26525g(value, "value");
        if (baseClass.mo26512c(value)) {
            Map map = (Map) this.f61491c.get(baseClass);
            if (map != null) {
                interfaceC10091c = (InterfaceC10091c) map.get(C19965G.f64588a.mo26494b(value.getClass()));
            } else {
                interfaceC10091c = null;
            }
            if (interfaceC10091c == null) {
                interfaceC10091c = null;
            }
            if (interfaceC10091c != null) {
                return interfaceC10091c;
            }
            Object obj = this.f61492d.get(baseClass);
            InterfaceC21233l interfaceC21233l = C19968J.m26507e(1, obj) ? (InterfaceC21233l) obj : null;
            if (interfaceC21233l != null) {
                return (InterfaceC10098j) interfaceC21233l.invoke(value);
            }
        }
        return null;
    }
}
