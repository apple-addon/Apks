package Mf;

import Rf.C2018d;
import Rf.E;
import android.text.TextUtils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f12491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f12492b;

    public g(p pVar, t tVar) {
        this.f12491a = pVar;
        this.f12492b = tVar;
    }

    @Override // Mf.b
    public final Ve.k a(u uVar) {
        if (!TextUtils.isEmpty(null)) {
            try {
                return Ve.n.e(new s(this.f12492b, uVar.f12522a, Long.parseLong(null)));
            } catch (NumberFormatException e10) {
                return Ve.n.d(e10);
            }
        }
        long j10 = uVar.f12522a;
        Object[] objArr = {Long.valueOf(j10)};
        p pVar = this.f12491a;
        pVar.f12511a.b("warmUpIntegrityToken(%s)", objArr);
        Ve.l lVar = new Ve.l();
        j jVar = new j(pVar, lVar, j10, lVar);
        C2018d c2018d = pVar.f12515e;
        c2018d.getClass();
        c2018d.a().post(new E(c2018d, lVar, lVar, jVar));
        f fVar = new f();
        fVar.f12489a = this;
        fVar.f12490b = uVar;
        return lVar.f24187a.p(fVar);
    }
}
