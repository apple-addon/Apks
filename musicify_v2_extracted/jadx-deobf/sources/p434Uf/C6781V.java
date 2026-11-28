package p434Uf;

import java.util.Map;
import p413Tf.InterfaceC6463e;

/* JADX INFO: renamed from: Uf.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6781V implements InterfaceC6463e<Map.Entry<Object, Object>, Map.Entry<Object, Object>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6784Y.b f23018a;

    public C6781V(C6784Y.b bVar) {
        this.f23018a = bVar;
    }

    @Override // p413Tf.InterfaceC6463e
    public final Map.Entry<Object, Object> apply(Map.Entry<Object, Object> entry) {
        Map.Entry<Object, Object> entry2 = entry;
        C6784Y.b bVar = this.f23018a;
        bVar.getClass();
        entry2.getClass();
        return new C6780U(entry2, bVar);
    }
}
