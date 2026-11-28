package p326pg;

import Pg.a;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface b {
    default <T> T a(Class<T> cls) {
        return (T) e(u.a(cls));
    }

    <T> Pg.b<Set<T>> b(u<T> uVar);

    default <T> Set<T> c(u<T> uVar) {
        return b(uVar).get();
    }

    <T> Pg.b<T> d(u<T> uVar);

    default <T> T e(u<T> uVar) {
        Pg.b<T> bVarD = d(uVar);
        if (bVarD == null) {
            return null;
        }
        return bVarD.get();
    }

    default <T> Pg.b<T> f(Class<T> cls) {
        return d(u.a(cls));
    }

    <T> a<T> g(u<T> uVar);
}
