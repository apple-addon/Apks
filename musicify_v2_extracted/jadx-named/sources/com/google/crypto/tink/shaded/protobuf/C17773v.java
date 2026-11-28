package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17773v implements InterfaceC17721O {

    /* JADX INFO: renamed from: a */
    public static final C17773v f57006a = new C17773v();

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17721O
    /* JADX INFO: renamed from: a */
    public final InterfaceC17720N mo22612a(Class<?> cls) {
        if (!AbstractC17774w.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC17720N) AbstractC17774w.m22997j(cls.asSubclass(AbstractC17774w.class)).mo23003i(AbstractC17774w.f.BUILD_MESSAGE_INFO);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17721O
    /* JADX INFO: renamed from: b */
    public final boolean mo22613b(Class<?> cls) {
        return AbstractC17774w.class.isAssignableFrom(cls);
    }
}
