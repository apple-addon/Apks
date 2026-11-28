package Kf;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends Me.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ve.l f10984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f10985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f10986d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(p pVar, Ve.l lVar, Ve.l lVar2, f fVar) {
        super(lVar);
        this.f10984b = lVar2;
        this.f10985c = fVar;
        this.f10986d = pVar;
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
        Ve.l lVar = this.f10984b;
        try {
            p pVar = this.f10986d;
            Lf.b bVar = pVar.f11001c.f12483m;
            String packageName = pVar.f11000b.getPackageName();
            Bundle bundle = new Bundle();
            bundle.putInt("playcore.version.code", 4);
            bVar.r2(packageName, bundle, new o(pVar, lVar));
        } catch (RemoteException e10) {
            p.f10998d.b(e10, "checkAgeSignals(%s)", this.f10985c);
            lVar.c(new c(-100));
        }
    }
}
