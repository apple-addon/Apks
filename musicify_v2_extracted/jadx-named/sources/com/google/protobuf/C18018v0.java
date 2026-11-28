package com.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.protobuf.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18018v0 {

    /* JADX INFO: renamed from: c */
    public static final C18018v0 f57972c = new C18018v0();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f57974b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final C17968U f57973a = new C17968U();

    /* JADX INFO: renamed from: a */
    public final <T> InterfaceC17930A0<T> m23991a(Class<T> cls) {
        InterfaceC17930A0<T> interfaceC17930A0M23649B;
        Class<?> cls2;
        C17949K.m23276a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f57974b;
        InterfaceC17930A0<T> interfaceC17930A0 = (InterfaceC17930A0) concurrentHashMap.get(cls);
        if (interfaceC17930A0 != null) {
            return interfaceC17930A0;
        }
        C17968U c17968u = this.f57973a;
        c17968u.getClass();
        Class<?> cls3 = C17932B0.f57091a;
        if (!AbstractC17943H.class.isAssignableFrom(cls) && (cls2 = C17932B0.f57091a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
        InterfaceC17984e0 interfaceC17984e0Mo23224a = c17968u.f57302a.mo23224a(cls);
        if (interfaceC17984e0Mo23224a.mo23219a()) {
            if (AbstractC17943H.class.isAssignableFrom(cls)) {
                interfaceC17930A0M23649B = new C18000m0<>(C17932B0.f57094d, C17931B.f57089a, interfaceC17984e0Mo23224a.mo23220b());
            } else {
                AbstractC17952L0<?, ?> abstractC17952L0 = C17932B0.f57092b;
                AbstractC18023y<?> abstractC18023y = C17931B.f57090b;
                if (abstractC18023y == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                interfaceC17930A0M23649B = new C18000m0<>(abstractC17952L0, abstractC18023y, interfaceC17984e0Mo23224a.mo23220b());
            }
        } else if (AbstractC17943H.class.isAssignableFrom(cls)) {
            interfaceC17930A0M23649B = interfaceC17984e0Mo23224a.mo23221c() == EnumC18016u0.PROTO2 ? C17998l0.m23649B(interfaceC17984e0Mo23224a, C18008q0.f57948b, AbstractC17964S.f57294b, C17932B0.f57094d, C17931B.f57089a, C17980c0.f57325b) : C17998l0.m23649B(interfaceC17984e0Mo23224a, C18008q0.f57948b, AbstractC17964S.f57294b, C17932B0.f57094d, null, C17980c0.f57325b);
        } else if (interfaceC17984e0Mo23224a.mo23221c() == EnumC18016u0.PROTO2) {
            InterfaceC18002n0 interfaceC18002n0 = C18008q0.f57947a;
            AbstractC17964S.a aVar = AbstractC17964S.f57293a;
            AbstractC17952L0<?, ?> abstractC17952L1 = C17932B0.f57092b;
            AbstractC18023y<?> abstractC18023y2 = C17931B.f57090b;
            if (abstractC18023y2 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            interfaceC17930A0M23649B = C17998l0.m23649B(interfaceC17984e0Mo23224a, interfaceC18002n0, aVar, abstractC17952L1, abstractC18023y2, C17980c0.f57324a);
        } else {
            interfaceC17930A0M23649B = C17998l0.m23649B(interfaceC17984e0Mo23224a, C18008q0.f57947a, AbstractC17964S.f57293a, C17932B0.f57093c, null, C17980c0.f57324a);
        }
        InterfaceC17930A0<T> interfaceC17930A1 = (InterfaceC17930A0) concurrentHashMap.putIfAbsent(cls, interfaceC17930A0M23649B);
        return interfaceC17930A1 != null ? interfaceC17930A1 : interfaceC17930A0M23649B;
    }
}
