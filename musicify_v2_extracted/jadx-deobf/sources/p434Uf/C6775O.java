package p434Uf;

import java.util.Iterator;
import p413Tf.InterfaceC6463e;

/* JADX INFO: renamed from: Uf.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6775O extends AbstractC6833x0<Object, Object> {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC6463e f23003b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6775O(Iterator it, InterfaceC6463e interfaceC6463e) {
        super(it);
        this.f23003b = interfaceC6463e;
    }

    @Override // p434Uf.AbstractC6833x0
    /* JADX INFO: renamed from: a */
    public final Object mo9158a(Object obj) {
        return this.f23003b.apply(obj);
    }
}
