package Bd;

import p422ud.C6307e;
import p422ud.E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q extends p422ud.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f1267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p303od.q f1268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p303od.r f1269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hd.p.b f1270e;

    public q(p303od.a aVar, E e10, p303od.r rVar, p303od.q qVar, hd.p.b bVar) {
        this.f1267b = e10;
        this.f1269d = rVar;
        this.f1268c = qVar == null ? p303od.q.f67389j : qVar;
        this.f1270e = bVar;
    }

    public static q z(p342qd.f fVar, E e10, p303od.r rVar, p303od.q qVar, hd.p.a aVar) {
        hd.p.b bVar;
        hd.p.a aVar2;
        if (aVar == null || aVar == (aVar2 = hd.p.a.USE_DEFAULTS)) {
            bVar = p422ud.p.f76812a;
        } else {
            hd.p.b bVar2 = hd.p.b.f59216e;
            bVar = aVar != aVar2 ? new hd.p.b(aVar, null, null, null) : hd.p.b.f59216e;
        }
        return new q(fVar.c(), e10, rVar, qVar, bVar);
    }

    @Override // p422ud.p
    public final hd.p.b e() {
        return this.f1270e;
    }

    @Override // p422ud.p
    public final p422ud.k p() {
        return null;
    }

    @Override // p422ud.p
    public final C6307e q() {
        return null;
    }

    @Override // p422ud.p
    public final p422ud.h r() {
        return null;
    }

    @Override // p422ud.p
    public final p303od.q s() {
        return this.f1268c;
    }

    @Override // p422ud.p
    public final String t() {
        return this.f1269d.f67400a;
    }

    @Override // p422ud.p
    public final Class<?> u() {
        E e10 = this.f1267b;
        return e10 == null ? Object.class : e10.f76726e.f67370b;
    }

    @Override // p422ud.p
    public final p422ud.h v() {
        return null;
    }

    @Override // p422ud.p
    public final boolean x() {
        return false;
    }

    @Override // p422ud.p
    public final void w() {
    }
}
