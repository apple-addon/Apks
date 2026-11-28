package p324pe;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.apple.android.music.playback.BR;
import p206je.C5157d;
import p227ke.g;
import p283ne.AbstractC5532g;
import p283ne.C5529d;
import p283ne.C5542q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends AbstractC5532g {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final C5542q f68551f0;

    public d(Context context, Looper looper, C5529d c5529d, C5542q c5542q, g.a aVar, g.b bVar) {
        super(context, looper, BR.likeEnabled, c5529d, aVar, bVar);
        this.f68551f0 = c5542q;
    }

    @Override // p283ne.AbstractC5527b
    public final String A() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // p283ne.AbstractC5527b
    public final String B() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // p283ne.AbstractC5527b
    public final boolean C() {
        return true;
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
        return 203400000;
    }

    @Override // p283ne.AbstractC5527b
    public final IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new a(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    @Override // p283ne.AbstractC5527b
    public final C5157d[] u() {
        return Ge.d.f5400b;
    }

    @Override // p283ne.AbstractC5527b
    public final Bundle x() {
        C5542q c5542q = this.f68551f0;
        c5542q.getClass();
        Bundle bundle = new Bundle();
        String str = c5542q.f66045a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }
}
