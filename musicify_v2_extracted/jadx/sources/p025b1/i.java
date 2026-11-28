package p025b1;

import X0.e;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c.a f34934a;

    public abstract void a(e eVar);

    public l<i, Unit> b() {
        return this.f34934a;
    }

    public final void c() {
        l<i, Unit> lVarB = b();
        if (lVarB != null) {
            lVarB.invoke(this);
        }
    }

    public void d(c.a aVar) {
        this.f34934a = aVar;
    }
}
