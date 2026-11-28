package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2899w implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2899w f31383a = new C2899w();

    @Override // androidx.glance.appwidget.protobuf.Q
    public final P a(Class<?> cls) {
        if (!AbstractC2900x.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (P) AbstractC2900x.j(cls.asSubclass(AbstractC2900x.class)).i(AbstractC2900x.f.BUILD_MESSAGE_INFO);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.Q
    public final boolean b(Class<?> cls) {
        return AbstractC2900x.class.isAssignableFrom(cls);
    }
}
