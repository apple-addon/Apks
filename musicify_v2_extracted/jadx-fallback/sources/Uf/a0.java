package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a0<V> implements Tf.r<java.util.List<V>>, java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22737a;

    public a0() {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = "expectedValuesPerKey"
            r1 = 2
            Fi.i.d(r1, r0)
            r2.f22737a = r1
            return
    }

    @Override // Tf.r
    public final java.lang.Object get() {
            r1 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r1.f22737a
            r0.<init>(r1)
            return r0
    }
}
