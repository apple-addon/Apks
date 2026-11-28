package p434Uf;

import java.util.Iterator;
import p413Tf.InterfaceC6468j;

/* JADX INFO: renamed from: Uf.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6774N extends AbstractC6788b<Object> {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Iterator f23001c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC6468j f23002d;

    public C6774N(Iterator it, InterfaceC6468j interfaceC6468j) {
        this.f23001c = it;
        this.f23002d = interfaceC6468j;
    }

    @Override // p434Uf.AbstractC6788b
    /* JADX INFO: renamed from: a */
    public final Object mo9157a() {
        Object next;
        do {
            Iterator it = this.f23001c;
            if (!it.hasNext()) {
                this.f23030a = AbstractC6788b.b.DONE;
                return null;
            }
            next = it.next();
        } while (!this.f23002d.apply(next));
        return next;
    }
}
