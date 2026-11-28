package p102Ee;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import ne.AbstractC20844g;
import ne.C20838d;
import p471Wd.C7474f;
import p471Wd.C7475g;
import p750le.C20385y;

/* JADX INFO: renamed from: Ee.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1086r extends AbstractC20844g {

    /* JADX INFO: renamed from: f0 */
    public final C7475g f3393f0;

    public C1086r(Context context, Looper looper, C20838d c20838d, C7475g c7475g, C20385y c20385y, C20385y c20385y2) {
        super(context, looper, 68, c20838d, c20385y, c20385y2);
        c7475g = c7475g == null ? C7475g.f25337c : c7475g;
        C7474f c7474f = new C7474f();
        c7474f.f25335a = Boolean.FALSE;
        C7475g c7475g2 = C7475g.f25337c;
        c7475g.getClass();
        c7474f.f25335a = Boolean.valueOf(c7475g.f25338a);
        c7474f.f25336b = c7475g.f25339b;
        c7474f.f25336b = C1083o.m1797a();
        this.f3393f0 = new C7475g(c7474f);
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: A */
    public final String mo1500A() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: B */
    public final String mo1501B() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }

    @Override // ne.AbstractC20834b, ke.C19920a.f
    /* JADX INFO: renamed from: m */
    public final int mo1504m() {
        return 12800000;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: s */
    public final IInterface mo1505s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof C1087s ? (C1087s) iInterfaceQueryLocalInterface : new C1087s(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: x */
    public final Bundle mo1506x() {
        C7475g c7475g = this.f3393f0;
        c7475g.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", c7475g.f25338a);
        bundle.putString("log_session_id", c7475g.f25339b);
        return bundle;
    }
}
