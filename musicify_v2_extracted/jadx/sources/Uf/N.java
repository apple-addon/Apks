package Uf;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N extends AbstractC2476b<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Iterator f22709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Tf.j f22710d;

    public N(Iterator it, Tf.j jVar) {
        this.f22709c = it;
        this.f22710d = jVar;
    }

    @Override // Uf.AbstractC2476b
    public final Object a() {
        Object next;
        do {
            Iterator it = this.f22709c;
            if (!it.hasNext()) {
                this.f22738a = AbstractC2476b.EnumC0237b.DONE;
                return null;
            }
            next = it.next();
        } while (!this.f22710d.apply(next));
        return next;
    }
}
