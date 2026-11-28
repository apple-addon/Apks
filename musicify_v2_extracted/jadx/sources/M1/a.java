package M1;

import Fj.i;
import Fj.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface a<T> {
    i<T> a();

    default int getCount() {
        return t.z(a());
    }
}
