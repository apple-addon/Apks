package Uf;

import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V implements Tf.e<Map.Entry<Object, Object>, Map.Entry<Object, Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y.b f22726a;

    public V(Y.b bVar) {
        this.f22726a = bVar;
    }

    @Override // Tf.e
    public final Map.Entry<Object, Object> apply(Map.Entry<Object, Object> entry) {
        Map.Entry<Object, Object> entry2 = entry;
        Y.b bVar = this.f22726a;
        bVar.getClass();
        entry2.getClass();
        return new U(entry2, bVar);
    }
}
