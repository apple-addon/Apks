package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V implements Tf.e<java.util.Map.Entry<java.lang.Object, java.lang.Object>, java.util.Map.Entry<java.lang.Object, java.lang.Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Uf.Y.b f22726a;

    public V(Uf.Y.b r1) {
            r0 = this;
            r0.<init>()
            r0.f22726a = r1
            return
    }

    @Override // Tf.e
    public final java.util.Map.Entry<java.lang.Object, java.lang.Object> apply(java.util.Map.Entry<java.lang.Object, java.lang.Object> r2) {
            r1 = this;
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            Uf.Y$b r1 = r1.f22726a
            r1.getClass()
            r2.getClass()
            Uf.U r0 = new Uf.U
            r0.<init>(r2, r1)
            return r0
    }
}
