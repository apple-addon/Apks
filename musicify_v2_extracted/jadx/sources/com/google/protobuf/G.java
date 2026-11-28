package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements InterfaceC4887f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G f55685a = new G();

    @Override // com.google.protobuf.InterfaceC4887f0
    public final InterfaceC4885e0 a(Class<?> cls) {
        if (!H.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC4885e0) H.b(cls.asSubclass(H.class)).a();
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }

    @Override // com.google.protobuf.InterfaceC4887f0
    public final boolean b(Class<?> cls) {
        return H.class.isAssignableFrom(cls);
    }
}
