package androidx.glance.appwidget.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9085d0 {

    /* JADX INFO: renamed from: c */
    public static final C9085d0 f31729c = new C9085d0();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f31731b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final C9062J f31730a = new C9062J();

    /* JADX INFO: renamed from: a */
    public final <T> InterfaceC9091g0<T> m12476a(Class<T> cls) {
        AbstractC9110q<?> abstractC9110q;
        InterfaceC9091g0<T> interfaceC9091g0M12415B;
        Class<?> cls2;
        C9123z.m12764a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f31731b;
        InterfaceC9091g0<T> interfaceC9091g0 = (InterfaceC9091g0) concurrentHashMap.get(cls);
        if (interfaceC9091g0 != null) {
            return interfaceC9091g0;
        }
        C9062J c9062j = this.f31730a;
        c9062j.getClass();
        Class<?> cls3 = C9093h0.f31749a;
        if (!AbstractC9121x.class.isAssignableFrom(cls) && (cls2 = C9093h0.f31749a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        InterfaceC9068P interfaceC9068PMo12395a = c9062j.f31695a.mo12395a(cls);
        if (interfaceC9068PMo12395a.mo12407a()) {
            if (AbstractC9121x.class.isAssignableFrom(cls)) {
                interfaceC9091g0M12415B = new C9074W<>(C9093h0.f31751c, C9114s.f31835a, interfaceC9068PMo12395a.mo12408b());
            } else {
                AbstractC9103m0<?, ?> abstractC9103m0 = C9093h0.f31750b;
                AbstractC9110q<?> abstractC9110q2 = C9114s.f31836b;
                if (abstractC9110q2 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                interfaceC9091g0M12415B = new C9074W<>(abstractC9103m0, abstractC9110q2, interfaceC9068PMo12395a.mo12408b());
            }
        } else if (AbstractC9121x.class.isAssignableFrom(cls)) {
            C9076Y c9076y = C9077Z.f31725b;
            C9059G c9059g = C9060H.f31691b;
            C9107o0 c9107o0 = C9093h0.f31751c;
            C9112r c9112r = C9062J.b.f31696a[interfaceC9068PMo12395a.mo12409c().ordinal()] != 1 ? C9114s.f31835a : null;
            C9066N c9066n = C9067O.f31701b;
            int[] iArr = C9073V.f31703p;
            if (!(interfaceC9068PMo12395a instanceof C9089f0)) {
                throw null;
            }
            interfaceC9091g0M12415B = C9073V.m12415B((C9089f0) interfaceC9068PMo12395a, c9076y, c9059g, c9107o0, c9112r, c9066n);
        } else {
            InterfaceC9075X interfaceC9075X = C9077Z.f31724a;
            InterfaceC9058F interfaceC9058F = C9060H.f31690a;
            AbstractC9103m0<?, ?> abstractC9103m1 = C9093h0.f31750b;
            if (C9062J.b.f31696a[interfaceC9068PMo12395a.mo12409c().ordinal()] != 1) {
                AbstractC9110q<?> abstractC9110q3 = C9114s.f31836b;
                if (abstractC9110q3 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                abstractC9110q = abstractC9110q3;
            } else {
                abstractC9110q = null;
            }
            InterfaceC9065M interfaceC9065M = C9067O.f31700a;
            int[] iArr2 = C9073V.f31703p;
            if (!(interfaceC9068PMo12395a instanceof C9089f0)) {
                throw null;
            }
            interfaceC9091g0M12415B = C9073V.m12415B((C9089f0) interfaceC9068PMo12395a, interfaceC9075X, interfaceC9058F, abstractC9103m1, abstractC9110q, interfaceC9065M);
        }
        InterfaceC9091g0<T> interfaceC9091g1 = (InterfaceC9091g0) concurrentHashMap.putIfAbsent(cls, interfaceC9091g0M12415B);
        return interfaceC9091g1 != null ? interfaceC9091g1 : interfaceC9091g0M12415B;
    }
}
