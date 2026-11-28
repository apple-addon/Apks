package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4870v implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4870v f55532a = new C4870v();

    @Override // com.google.crypto.tink.shaded.protobuf.O
    public final N a(Class<?> cls) {
        if (!AbstractC4871w.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (N) AbstractC4871w.j(cls.asSubclass(AbstractC4871w.class)).i(AbstractC4871w.f.BUILD_MESSAGE_INFO);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.O
    public final boolean b(Class<?> cls) {
        return AbstractC4871w.class.isAssignableFrom(cls);
    }
}
