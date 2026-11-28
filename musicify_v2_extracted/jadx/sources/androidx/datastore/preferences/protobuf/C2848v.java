package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2848v implements P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2848v f30763a = new C2848v();

    @Override // androidx.datastore.preferences.protobuf.P
    public final O a(Class<?> cls) {
        if (!AbstractC2849w.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (O) AbstractC2849w.g(cls.asSubclass(AbstractC2849w.class)).f(AbstractC2849w.f.BUILD_MESSAGE_INFO);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.P
    public final boolean b(Class<?> cls) {
        return AbstractC2849w.class.isAssignableFrom(cls);
    }
}
