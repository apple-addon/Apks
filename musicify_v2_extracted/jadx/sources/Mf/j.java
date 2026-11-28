package Mf;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f12496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ve.l f12497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f12498e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(p pVar, Ve.l lVar, long j10, Ve.l lVar2) {
        super(pVar, lVar);
        this.f12496c = j10;
        this.f12497d = lVar2;
        Objects.requireNonNull(pVar);
        this.f12498e = pVar;
    }

    @Override // Rf.C
    public final void b() {
        Ve.l lVar = this.f12497d;
        long j10 = this.f12496c;
        p pVar = this.f12498e;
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
            pVar.f12515e.f18271n.c2(p.b(pVar, j10), new n(pVar, lVar));
        } catch (RemoteException e10) {
            pVar.f12511a.a(e10, "warmUpIntegrityToken(%s)", Long.valueOf(j10));
            lVar.c(new a(-100, e10));
        }
    }
}
