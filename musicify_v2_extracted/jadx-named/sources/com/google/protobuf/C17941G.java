package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17941G implements InterfaceC17986f0 {

    /* JADX INFO: renamed from: a */
    public static final C17941G f57162a = new C17941G();

    @Override // com.google.protobuf.InterfaceC17986f0
    /* JADX INFO: renamed from: a */
    public final InterfaceC17984e0 mo23224a(Class<?> cls) {
        if (!AbstractC17943H.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC17984e0) AbstractC17943H.m23238b(cls.asSubclass(AbstractC17943H.class)).m23240a();
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }

    @Override // com.google.protobuf.InterfaceC17986f0
    /* JADX INFO: renamed from: b */
    public final boolean mo23225b(Class<?> cls) {
        return AbstractC17943H.class.isAssignableFrom(cls);
    }
}
