package p388sj;

import p042bi.L;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q.b f75775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f75776b;

    public s(q.b bVar, q qVar) {
        this.f75775a = bVar;
        this.f75776b = qVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        return L.u(this.f75775a.f75762b.keySet(), this.f75776b.p());
    }
}
