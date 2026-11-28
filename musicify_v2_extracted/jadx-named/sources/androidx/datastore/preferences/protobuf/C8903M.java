package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8903M implements InterfaceC8902L {
    @Override // androidx.datastore.preferences.protobuf.InterfaceC8902L
    /* JADX INFO: renamed from: a */
    public final C8901K mo11741a(Object obj, Object obj2) {
        C8901K c8901kM11740c = (C8901K) obj;
        C8901K c8901k = (C8901K) obj2;
        if (!c8901k.isEmpty()) {
            if (!c8901kM11740c.f31074a) {
                c8901kM11740c = c8901kM11740c.m11740c();
            }
            c8901kM11740c.m11739b();
            if (!c8901k.isEmpty()) {
                c8901kM11740c.putAll(c8901k);
            }
        }
        return c8901kM11740c;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8902L
    /* JADX INFO: renamed from: b */
    public final C8900J.a<?, ?> mo11742b(Object obj) {
        return ((C8900J) obj).f31069a;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8902L
    /* JADX INFO: renamed from: c */
    public final C8901K mo11743c(Object obj) {
        return (C8901K) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8902L
    /* JADX INFO: renamed from: d */
    public final C8901K mo11744d(Object obj) {
        return (C8901K) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8902L
    /* JADX INFO: renamed from: e */
    public final Object mo11745e(Object obj) {
        ((C8901K) obj).f31074a = false;
        return obj;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8902L
    /* JADX INFO: renamed from: f */
    public final int mo11746f(Object obj, int i10, Object obj2) {
        C8901K c8901k = (C8901K) obj;
        C8900J c8900j = (C8900J) obj2;
        int iM11942i = 0;
        if (c8901k.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : c8901k.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            c8900j.getClass();
            int iM11941h = AbstractC8936k.m11941h(i10);
            int iM11736a = C8900J.m11736a(c8900j.f31069a, key, value);
            iM11942i += AbstractC8936k.m11942i(iM11736a) + iM11736a + iM11941h;
        }
        return iM11942i;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8902L
    /* JADX INFO: renamed from: g */
    public final boolean mo11747g(Object obj) {
        return !((C8901K) obj).f31074a;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8902L
    /* JADX INFO: renamed from: h */
    public final C8901K mo11748h() {
        return C8901K.f31073b.m11740c();
    }
}
