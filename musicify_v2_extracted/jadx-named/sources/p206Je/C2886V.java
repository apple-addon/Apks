package p206Je;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import je.C19514d;
import ne.AbstractC20844g;
import p118F9.C1361g;
import p955xe.C25113b;

/* JADX INFO: renamed from: Je.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2886V extends AbstractC20844g {
    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: A */
    public final String mo1500A() {
        return "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: B */
    public final String mo1501B() {
        return "com.google.android.gms.fido.fido2.regular.START";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: F */
    public final boolean mo1502F() {
        return true;
    }

    @Override // ne.AbstractC20834b, ke.C19920a.f
    /* JADX INFO: renamed from: m */
    public final int mo1504m() {
        return 13000000;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: s */
    public final IInterface mo1505s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
        return iInterfaceQueryLocalInterface instanceof C2888X ? (C2888X) iInterfaceQueryLocalInterface : new C2888X(iBinder, "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: u */
    public final C19514d[] mo1796u() {
        return new C19514d[]{C25113b.f85680b, C25113b.f85679a};
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: x */
    public final Bundle mo1506x() {
        return C1361g.m2291d("FIDO2_ACTION_START_SERVICE", "com.google.android.gms.fido.fido2.regular.START");
    }
}
