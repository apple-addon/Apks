package Ee;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.apple.android.music.playback.BR;
import p206je.C5157d;
import p283ne.AbstractC5532g;
import p283ne.C5529d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends AbstractC5532g {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Bundle f3386f0;

    public t(Context context, Looper looper, C5529d c5529d, ke.g.a aVar, ke.g.b bVar) {
        super(context, looper, BR.isExplicit, c5529d, aVar, bVar);
        this.f3386f0 = new Bundle();
    }

    @Override // p283ne.AbstractC5527b
    public final String A() {
        return "com.google.android.gms.auth.api.identity.internal.ICredentialSavingService";
    }

    @Override // p283ne.AbstractC5527b
    public final String B() {
        return "com.google.android.gms.auth.api.identity.service.credentialsaving.START";
    }

    @Override // p283ne.AbstractC5527b
    public final boolean C() {
        return true;
    }

    @Override // p283ne.AbstractC5527b
    public final boolean F() {
        return true;
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
        return 17895000;
    }

    @Override // p283ne.AbstractC5527b
    public final IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ICredentialSavingService");
        return iInterfaceQueryLocalInterface instanceof v ? (v) iInterfaceQueryLocalInterface : new v(iBinder, "com.google.android.gms.auth.api.identity.internal.ICredentialSavingService");
    }

    @Override // p283ne.AbstractC5527b
    public final C5157d[] u() {
        return n.f3382d;
    }

    @Override // p283ne.AbstractC5527b
    public final Bundle x() {
        return this.f3386f0;
    }
}
