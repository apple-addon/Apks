package p102Ee;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.apple.android.music.playback.C13449BR;
import je.C19514d;
import ke.AbstractC19926g;
import ne.AbstractC20844g;
import ne.C20838d;

/* JADX INFO: renamed from: Ee.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1088t extends AbstractC20844g {

    /* JADX INFO: renamed from: f0 */
    public final Bundle f3394f0;

    public C1088t(Context context, Looper looper, C20838d c20838d, AbstractC19926g.a aVar, AbstractC19926g.b bVar) {
        super(context, looper, C13449BR.isExplicit, c20838d, aVar, bVar);
        this.f3394f0 = new Bundle();
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: A */
    public final String mo1500A() {
        return "com.google.android.gms.auth.api.identity.internal.ICredentialSavingService";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: B */
    public final String mo1501B() {
        return "com.google.android.gms.auth.api.identity.service.credentialsaving.START";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: C */
    public final boolean mo1795C() {
        return true;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: F */
    public final boolean mo1502F() {
        return true;
    }

    @Override // ne.AbstractC20834b, ke.C19920a.f
    /* JADX INFO: renamed from: m */
    public final int mo1504m() {
        return 17895000;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: s */
    public final IInterface mo1505s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ICredentialSavingService");
        return iInterfaceQueryLocalInterface instanceof C1090v ? (C1090v) iInterfaceQueryLocalInterface : new C1090v(iBinder, "com.google.android.gms.auth.api.identity.internal.ICredentialSavingService");
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: u */
    public final C19514d[] mo1796u() {
        return C1082n.f3390d;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: x */
    public final Bundle mo1506x() {
        return this.f3394f0;
    }
}
