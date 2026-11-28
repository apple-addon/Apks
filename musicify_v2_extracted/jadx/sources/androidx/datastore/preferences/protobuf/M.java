package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M implements L {
    @Override // androidx.datastore.preferences.protobuf.L
    public final K a(Object obj, Object obj2) {
        K kC = (K) obj;
        K k10 = (K) obj2;
        if (!k10.isEmpty()) {
            if (!kC.f30620a) {
                kC = kC.c();
            }
            kC.b();
            if (!k10.isEmpty()) {
                kC.putAll(k10);
            }
        }
        return kC;
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final J.a<?, ?> b(Object obj) {
        return ((J) obj).f30615a;
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final K c(Object obj) {
        return (K) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final K d(Object obj) {
        return (K) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final Object e(Object obj) {
        ((K) obj).f30620a = false;
        return obj;
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final int f(Object obj, int i10, Object obj2) {
        K k10 = (K) obj;
        J j10 = (J) obj2;
        int i11 = 0;
        if (k10.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : k10.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            j10.getClass();
            int iH = AbstractC2838k.h(i10);
            int iA = J.a(j10.f30615a, key, value);
            i11 += AbstractC2838k.i(iA) + iA + iH;
        }
        return i11;
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final boolean g(Object obj) {
        return !((K) obj).f30620a;
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final K h() {
        return K.f30619b.c();
    }
}
