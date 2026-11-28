package Kf;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends Me.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ve.l f10987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f10988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f10989d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p pVar, Ve.l lVar, Ve.l lVar2, q qVar) {
        super(lVar);
        this.f10987b = lVar2;
        this.f10988c = qVar;
        this.f10989d = pVar;
    }

    @Override // Me.e
    public final void a(Exception exc) {
        if (exc instanceof Me.o) {
            super.a(new c(-5));
        } else {
            super.a(exc);
        }
    }

    @Override // Me.e
    public final void b() {
        Ve.l lVar = this.f10987b;
        try {
            p pVar = this.f10989d;
            Lf.b bVar = pVar.f11001c.f12483m;
            String packageName = pVar.f11000b.getPackageName();
            Bundle bundle = new Bundle();
            bundle.putInt("playcore.version.code", 4);
            bVar.E2(packageName, bundle, new n(pVar, lVar, this.f10988c.f11002a));
        } catch (RemoteException e10) {
            p.f10998d.b(e10, "requestAgeSignalsAccess failed.", new Object[0]);
            lVar.c(new c(-100));
        }
    }
}
