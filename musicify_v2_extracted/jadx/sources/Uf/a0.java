package Uf;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a0<V> implements Tf.r<List<V>>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22737a;

    public a0() {
        Fi.i.d(2, "expectedValuesPerKey");
        this.f22737a = 2;
    }

    @Override // Tf.r
    public final Object get() {
        return new ArrayList(this.f22737a);
    }
}
