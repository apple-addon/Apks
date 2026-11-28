package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8921c0 {

    /* JADX INFO: renamed from: c */
    public static final C8921c0 f31102c = new C8921c0();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f31104b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final C8899I f31103a = new C8899I();

    /* JADX INFO: renamed from: a */
    public final <T> InterfaceC8927f0<T> m11808a(Class<T> cls) {
        AbstractC8946p<?> abstractC8946p;
        InterfaceC8927f0<T> interfaceC8927f0M11763y;
        Class<?> cls2;
        C8959y.m12082a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f31104b;
        InterfaceC8927f0<T> interfaceC8927f0 = (InterfaceC8927f0) concurrentHashMap.get(cls);
        if (interfaceC8927f0 != null) {
            return interfaceC8927f0;
        }
        C8899I c8899i = this.f31103a;
        c8899i.getClass();
        Class<?> cls3 = C8929g0.f31119a;
        if (!AbstractC8957w.class.isAssignableFrom(cls) && (cls2 = C8929g0.f31119a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        InterfaceC8905O interfaceC8905OMo11734a = c8899i.f31066a.mo11734a(cls);
        if (interfaceC8905OMo11734a.mo11749a()) {
            if (AbstractC8957w.class.isAssignableFrom(cls)) {
                interfaceC8927f0M11763y = new C8911V<>(C8929g0.f31121c, C8950r.f31206a, interfaceC8905OMo11734a.mo11750b());
            } else {
                AbstractC8939l0<?, ?> abstractC8939l0 = C8929g0.f31120b;
                AbstractC8946p<?> abstractC8946p2 = C8950r.f31207b;
                if (abstractC8946p2 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                interfaceC8927f0M11763y = new C8911V<>(abstractC8939l0, abstractC8946p2, interfaceC8905OMo11734a.mo11750b());
            }
        } else if (AbstractC8957w.class.isAssignableFrom(cls)) {
            C8913X c8913x = C8914Y.f31100b;
            C8896F c8896f = C8897G.f31062b;
            C8943n0 c8943n0 = C8929g0.f31121c;
            C8948q c8948q = C8899I.b.f31067a[interfaceC8905OMo11734a.mo11751c().ordinal()] != 1 ? C8950r.f31206a : null;
            C8903M c8903m = C8904N.f31076b;
            int[] iArr = C8910U.f31078p;
            if (!(interfaceC8905OMo11734a instanceof C8925e0)) {
                throw null;
            }
            interfaceC8927f0M11763y = C8910U.m11763y((C8925e0) interfaceC8905OMo11734a, c8913x, c8896f, c8943n0, c8948q, c8903m);
        } else {
            InterfaceC8912W interfaceC8912W = C8914Y.f31099a;
            InterfaceC8895E interfaceC8895E = C8897G.f31061a;
            AbstractC8939l0<?, ?> abstractC8939l1 = C8929g0.f31120b;
            if (C8899I.b.f31067a[interfaceC8905OMo11734a.mo11751c().ordinal()] != 1) {
                AbstractC8946p<?> abstractC8946p3 = C8950r.f31207b;
                if (abstractC8946p3 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                abstractC8946p = abstractC8946p3;
            } else {
                abstractC8946p = null;
            }
            InterfaceC8902L interfaceC8902L = C8904N.f31075a;
            int[] iArr2 = C8910U.f31078p;
            if (!(interfaceC8905OMo11734a instanceof C8925e0)) {
                throw null;
            }
            interfaceC8927f0M11763y = C8910U.m11763y((C8925e0) interfaceC8905OMo11734a, interfaceC8912W, interfaceC8895E, abstractC8939l1, abstractC8946p, interfaceC8902L);
        }
        InterfaceC8927f0<T> interfaceC8927f1 = (InterfaceC8927f0) concurrentHashMap.putIfAbsent(cls, interfaceC8927f0M11763y);
        return interfaceC8927f1 != null ? interfaceC8927f1 : interfaceC8927f0M11763y;
    }
}
