package com.google.crypto.tink.shaded.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17735b0 {

    /* JADX INFO: renamed from: c */
    public static final C17735b0 f56890c = new C17735b0();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f56892b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final C17714H f56891a = new C17714H();

    /* JADX INFO: renamed from: a */
    public final <T> InterfaceC17743f0<T> m22687a(Class<T> cls) {
        InterfaceC17743f0<T> interfaceC17743f0M22643z;
        Class<?> cls2;
        C17776y.m23012a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f56892b;
        InterfaceC17743f0<T> interfaceC17743f0 = (InterfaceC17743f0) concurrentHashMap.get(cls);
        if (interfaceC17743f0 != null) {
            return interfaceC17743f0;
        }
        C17714H c17714h = this.f56891a;
        c17714h.getClass();
        Class<?> cls3 = C17745g0.f56912a;
        if (!AbstractC17774w.class.isAssignableFrom(cls) && (cls2 = C17745g0.f56912a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        InterfaceC17720N interfaceC17720NMo22612a = c17714h.f56860a.mo22612a(cls);
        if (interfaceC17720NMo22612a.mo22624a()) {
            if (AbstractC17774w.class.isAssignableFrom(cls)) {
                interfaceC17743f0M22643z = new C17726U<>(C17745g0.f56915d, C17766r.f56993a, interfaceC17720NMo22612a.mo22625b());
            } else {
                AbstractC17755l0<?, ?> abstractC17755l0 = C17745g0.f56913b;
                AbstractC17762p<?> abstractC17762p = C17766r.f56994b;
                if (abstractC17762p == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                interfaceC17743f0M22643z = new C17726U<>(abstractC17755l0, abstractC17762p, interfaceC17720NMo22612a.mo22625b());
            }
        } else if (AbstractC17774w.class.isAssignableFrom(cls)) {
            interfaceC17743f0M22643z = interfaceC17720NMo22612a.mo22626c() == EnumC17733a0.PROTO2 ? C17725T.m22643z(interfaceC17720NMo22612a, C17729X.f56889b, AbstractC17712F.f56855b, C17745g0.f56915d, C17766r.f56993a, C17719M.f56865b) : C17725T.m22643z(interfaceC17720NMo22612a, C17729X.f56889b, AbstractC17712F.f56855b, C17745g0.f56915d, null, C17719M.f56865b);
        } else if (interfaceC17720NMo22612a.mo22626c() == EnumC17733a0.PROTO2) {
            InterfaceC17727V interfaceC17727V = C17729X.f56888a;
            AbstractC17712F.a aVar = AbstractC17712F.f56854a;
            AbstractC17755l0<?, ?> abstractC17755l1 = C17745g0.f56913b;
            AbstractC17762p<?> abstractC17762p2 = C17766r.f56994b;
            if (abstractC17762p2 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            interfaceC17743f0M22643z = C17725T.m22643z(interfaceC17720NMo22612a, interfaceC17727V, aVar, abstractC17755l1, abstractC17762p2, C17719M.f56864a);
        } else {
            interfaceC17743f0M22643z = C17725T.m22643z(interfaceC17720NMo22612a, C17729X.f56888a, AbstractC17712F.f56854a, C17745g0.f56914c, null, C17719M.f56864a);
        }
        InterfaceC17743f0<T> interfaceC17743f1 = (InterfaceC17743f0) concurrentHashMap.putIfAbsent(cls, interfaceC17743f0M22643z);
        return interfaceC17743f1 != null ? interfaceC17743f1 : interfaceC17743f0M22643z;
    }
}
