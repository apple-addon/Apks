package Ee;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import p245le.C5419y;
import p283ne.AbstractC5532g;
import p283ne.C5529d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends AbstractC5532g {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Wd.g f3385f0;

    public r(Context context, Looper looper, C5529d c5529d, Wd.g gVar, C5419y c5419y, C5419y c5419y2) {
        super(context, looper, 68, c5529d, c5419y, c5419y2);
        gVar = gVar == null ? Wd.g.f25002c : gVar;
        Wd.f fVar = new Wd.f();
        fVar.f25000a = Boolean.FALSE;
        Wd.g gVar2 = Wd.g.f25002c;
        gVar.getClass();
        fVar.f25000a = Boolean.valueOf(gVar.f25003a);
        fVar.f25001b = gVar.f25004b;
        fVar.f25001b = o.a();
        this.f3385f0 = new Wd.g(fVar);
    }

    @Override // p283ne.AbstractC5527b
    public final String A() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // p283ne.AbstractC5527b
    public final String B() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
        return 12800000;
    }

    @Override // p283ne.AbstractC5527b
    public final IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof s ? (s) iInterfaceQueryLocalInterface : new s(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
    }

    @Override // p283ne.AbstractC5527b
    public final Bundle x() {
        Wd.g gVar = this.f3385f0;
        gVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", gVar.f25003a);
        bundle.putString("log_session_id", gVar.f25004b);
        return bundle;
    }
}
