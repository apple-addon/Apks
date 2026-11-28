package com.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v0 f56475c = new v0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f56477b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f56476a = new U();

    public final <T> A0<T> a(Class<T> cls) {
        A0<T> a0B;
        Class<?> cls2;
        K.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f56477b;
        A0<T> a10 = (A0) concurrentHashMap.get(cls);
        if (a10 != null) {
            return a10;
        }
        U u9 = this.f56476a;
        u9.getClass();
        Class<?> cls3 = B0.f55615a;
        if (!H.class.isAssignableFrom(cls) && (cls2 = B0.f55615a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
        InterfaceC4885e0 interfaceC4885e0A = u9.f55824a.a(cls);
        if (interfaceC4885e0A.a()) {
            if (H.class.isAssignableFrom(cls)) {
                a0B = new C4901m0<>(B0.f55618d, B.f55613a, interfaceC4885e0A.b());
            } else {
                L0<?, ?> l10 = B0.f55616b;
                AbstractC4920y<?> abstractC4920y = B.f55614b;
                if (abstractC4920y == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                a0B = new C4901m0<>(l10, abstractC4920y, interfaceC4885e0A.b());
            }
        } else if (H.class.isAssignableFrom(cls)) {
            a0B = interfaceC4885e0A.c() == EnumC4916u0.PROTO2 ? C4899l0.B(interfaceC4885e0A, C4909q0.f56451b, S.f55816b, B0.f55618d, B.f55613a, C4881c0.f55847b) : C4899l0.B(interfaceC4885e0A, C4909q0.f56451b, S.f55816b, B0.f55618d, null, C4881c0.f55847b);
        } else if (interfaceC4885e0A.c() == EnumC4916u0.PROTO2) {
            InterfaceC4903n0 interfaceC4903n0 = C4909q0.f56450a;
            S.a aVar = S.f55815a;
            L0<?, ?> l11 = B0.f55616b;
            AbstractC4920y<?> abstractC4920y2 = B.f55614b;
            if (abstractC4920y2 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            a0B = C4899l0.B(interfaceC4885e0A, interfaceC4903n0, aVar, l11, abstractC4920y2, C4881c0.f55846a);
        } else {
            a0B = C4899l0.B(interfaceC4885e0A, C4909q0.f56450a, S.f55815a, B0.f55617c, null, C4881c0.f55846a);
        }
        A0<T> a11 = (A0) concurrentHashMap.putIfAbsent(cls, a0B);
        return a11 != null ? a11 : a0B;
    }
}
