package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9120w implements InterfaceC9069Q {

    /* JADX INFO: renamed from: a */
    public static final C9120w f31848a = new C9120w();

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9069Q
    /* JADX INFO: renamed from: a */
    public final InterfaceC9068P mo12395a(Class<?> cls) {
        if (!AbstractC9121x.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC9068P) AbstractC9121x.m12748j(cls.asSubclass(AbstractC9121x.class)).mo12753i(AbstractC9121x.f.BUILD_MESSAGE_INFO);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9069Q
    /* JADX INFO: renamed from: b */
    public final boolean mo12396b(Class<?> cls) {
        return AbstractC9121x.class.isAssignableFrom(cls);
    }
}
