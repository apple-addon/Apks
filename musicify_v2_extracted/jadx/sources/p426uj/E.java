package p426uj;

import kotlin.jvm.internal.l;
import p308oi.a;
import p408tj.c;
import p408tj.i;
import vj.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends q0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f76999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a<AbstractC6333z> f77000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i<AbstractC6333z> f77001d;

    public E(c storageManager, a aVar) {
        l.g(storageManager, "storageManager");
        this.f76999b = storageManager;
        this.f77000c = aVar;
        this.f77001d = new c.h(storageManager, aVar);
    }

    @Override // p426uj.AbstractC6333z
    /* JADX INFO: renamed from: J0 */
    public final AbstractC6333z R0(g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new E(this.f76999b, new D(kotlinTypeRefiner, this));
    }

    @Override // p426uj.q0
    public final AbstractC6333z L0() {
        return this.f77001d.invoke();
    }

    @Override // p426uj.q0
    public final boolean M0() {
        c.f fVar = (c.f) this.f77001d;
        return (fVar.f76308c == c.l.NOT_COMPUTED || fVar.f76308c == c.l.COMPUTING) ? false : true;
    }
}
