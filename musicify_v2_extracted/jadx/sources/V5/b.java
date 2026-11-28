package V5;

import Ei.N;
import Nj.C;
import androidx.work.impl.utils.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface b {
    default C a() {
        return N.d(b());
    }

    m b();

    default void c(Runnable runnable) {
        b().execute(runnable);
    }
}
