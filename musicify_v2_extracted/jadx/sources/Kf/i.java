package Kf;

import Ve.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f10983a;

    public i(p pVar) {
        this.f10983a = pVar;
    }

    @Override // Kf.d
    public final F a(q qVar) {
        p pVar = this.f10983a;
        Me.n nVar = pVar.f11001c;
        if (nVar == null) {
            return p.a(-2);
        }
        if (!pVar.b()) {
            return p.a(-6);
        }
        Ve.l lVar = new Ve.l();
        nVar.a().post(new Me.h(nVar, lVar, lVar, new k(pVar, lVar, lVar, qVar)));
        return lVar.f24187a;
    }

    @Override // Kf.d
    public final F b(f fVar) {
        p pVar = this.f10983a;
        Me.n nVar = pVar.f11001c;
        if (nVar == null) {
            return p.a(-2);
        }
        if (!pVar.b()) {
            return p.a(-6);
        }
        Ve.l lVar = new Ve.l();
        nVar.a().post(new Me.h(nVar, lVar, lVar, new j(pVar, lVar, lVar, fVar)));
        return lVar.f24187a;
    }
}
