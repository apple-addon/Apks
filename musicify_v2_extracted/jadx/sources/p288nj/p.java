package p288nj;

import p042bi.o;
import p042bi.x;
import p151gj.g;
import p308oi.a;
import p503yi.Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f66136b;

    public /* synthetic */ p(Object obj, int i10) {
        this.f66135a = i10;
        this.f66136b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f66135a) {
            case 0:
                q qVar = (q) this.f66136b;
                return qVar.f66139c ? o.u(g.e(qVar.f66138b)) : x.f36258a;
            default:
                return new Z.a((Z) this.f66136b);
        }
    }
}
