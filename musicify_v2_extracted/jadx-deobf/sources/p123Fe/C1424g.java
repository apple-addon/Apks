package p123Fe;

import android.os.IBinder;
import android.os.IInterface;
import je.C19514d;
import ne.AbstractC20844g;

/* JADX INFO: renamed from: Fe.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1424g extends AbstractC20844g {
    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: A */
    public final String mo1500A() {
        return "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: B */
    public final String mo1501B() {
        return "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: F */
    public final boolean mo1502F() {
        return true;
    }

    @Override // ne.AbstractC20834b, ke.C19920a.f
    /* JADX INFO: renamed from: m */
    public final int mo1504m() {
        return 12451000;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: s */
    public final /* synthetic */ IInterface mo1505s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        return iInterfaceQueryLocalInterface instanceof C1422e ? (C1422e) iInterfaceQueryLocalInterface : new C1422e(iBinder);
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: u */
    public final C19514d[] mo1796u() {
        return C1419b.f4419b;
    }
}
