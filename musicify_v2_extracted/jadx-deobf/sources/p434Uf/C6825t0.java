package p434Uf;

import java.util.Iterator;

/* JADX INFO: renamed from: Uf.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6825t0 extends AbstractC6788b<Object> {

    /* JADX INFO: renamed from: c */
    public final Iterator<Object> f23182c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6827u0 f23183d;

    public C6825t0(C6827u0 c6827u0) {
        this.f23183d = c6827u0;
        this.f23182c = c6827u0.f23185a.iterator();
    }

    @Override // p434Uf.AbstractC6788b
    /* JADX INFO: renamed from: a */
    public final Object mo9157a() {
        Object next;
        do {
            Iterator<Object> it = this.f23182c;
            if (!it.hasNext()) {
                this.f23030a = AbstractC6788b.b.DONE;
                return null;
            }
            next = it.next();
        } while (!this.f23183d.f23186b.contains(next));
        return next;
    }
}
