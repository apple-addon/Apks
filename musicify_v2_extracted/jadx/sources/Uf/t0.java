package Uf;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t0 extends AbstractC2476b<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Iterator<Object> f22890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f22891d;

    public t0(u0 u0Var) {
        this.f22891d = u0Var;
        this.f22890c = u0Var.f22893a.iterator();
    }

    @Override // Uf.AbstractC2476b
    public final Object a() {
        Object next;
        do {
            Iterator<Object> it = this.f22890c;
            if (!it.hasNext()) {
                this.f22738a = AbstractC2476b.EnumC0237b.DONE;
                return null;
            }
            next = it.next();
        } while (!this.f22891d.f22894b.contains(next));
        return next;
    }
}
