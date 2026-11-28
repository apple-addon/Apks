package Mf;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f12499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f12500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f12501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ve.l f12502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p f12503g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p pVar, Ve.l lVar, v vVar, long j10, long j11, Ve.l lVar2) {
        super(pVar, lVar);
        this.f12499c = vVar;
        this.f12500d = j10;
        this.f12501e = j11;
        this.f12502f = lVar2;
        Objects.requireNonNull(pVar);
        this.f12503g = pVar;
    }

    @Override // Rf.C
    public final void b() {
        v vVar = this.f12499c;
        Ve.l lVar = this.f12502f;
        p pVar = this.f12503g;
        if (p.c(pVar)) {
            a(new a(-2, null));
            return;
        }
        Ve.l lVar2 = pVar.f12513c;
        if (lVar2.f24187a.o() && ((Integer) lVar2.f24187a.k()).intValue() < 83420000) {
            a(new a(-14, null));
            return;
        }
        try {
            pVar.f12515e.f18271n.C1(p.a(pVar, vVar, this.f12500d, this.f12501e), new m(pVar, lVar));
        } catch (RemoteException e10) {
            pVar.f12511a.a(e10, "requestExpressIntegrityToken(%s, %s, %s)", null, vVar.f12523a, Long.valueOf(this.f12500d));
            lVar.c(new a(-100, e10));
        }
    }
}
