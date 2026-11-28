package Zc;

import Ic.l;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f28328a = new ArrayList();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f28329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l<T> f28330b;

        public a(Class<T> cls, l<T> lVar) {
            this.f28329a = cls;
            this.f28330b = lVar;
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final synchronized <Z> l<Z> a(Class<Z> cls) {
        int size = this.f28328a.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) this.f28328a.get(i10);
            if (aVar.f28329a.isAssignableFrom((Class<?>) cls)) {
                return aVar.f28330b;
            }
        }
        return null;
    }
}
