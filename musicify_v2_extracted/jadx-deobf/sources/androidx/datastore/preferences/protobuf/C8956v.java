package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8956v implements InterfaceC8906P {

    /* JADX INFO: renamed from: a */
    public static final C8956v f31219a = new C8956v();

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8906P
    /* JADX INFO: renamed from: a */
    public final InterfaceC8905O mo11734a(Class<?> cls) {
        if (!AbstractC8957w.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC8905O) AbstractC8957w.m12069g(cls.asSubclass(AbstractC8957w.class)).mo5782f(AbstractC8957w.f.BUILD_MESSAGE_INFO);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8906P
    /* JADX INFO: renamed from: b */
    public final boolean mo11735b(Class<?> cls) {
        return AbstractC8957w.class.isAssignableFrom(cls);
    }
}
