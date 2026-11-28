package Mf;

import Rf.C2018d;
import Rf.E;
import Ve.F;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f12518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f12519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f12520c;

    public s(t tVar, long j10, long j11) {
        this.f12518a = j10;
        this.f12519b = j11;
        Objects.requireNonNull(tVar);
        this.f12520c = tVar;
    }

    @Override // Mf.b.c
    public final F a(v vVar) {
        p pVar = this.f12520c.f12521a;
        long j10 = this.f12519b;
        pVar.f12511a.b("requestExpressIntegrityToken(%s)", Long.valueOf(j10));
        Ve.l lVar = new Ve.l();
        k kVar = new k(pVar, lVar, vVar, this.f12518a, j10, lVar);
        C2018d c2018d = pVar.f12515e;
        c2018d.getClass();
        c2018d.a().post(new E(c2018d, lVar, lVar, kVar));
        return lVar.f24187a;
    }
}
