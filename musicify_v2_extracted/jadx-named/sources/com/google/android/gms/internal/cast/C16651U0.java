package com.google.android.gms.internal.cast;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;
import je.C19514d;
import ne.AbstractC20844g;
import ne.C20838d;
import p750le.C20385y;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16651U0 extends AbstractC20844g {

    /* JADX INFO: renamed from: f0 */
    public final AtomicReference f54442f0;

    public C16651U0(Context context, Looper looper, C20385y c20385y, C20385y c20385y2, C20838d c20838d) {
        super(context, looper, 41, c20838d, c20385y, c20385y2);
        this.f54442f0 = new AtomicReference();
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: A */
    public final String mo1500A() {
        return "com.google.android.gms.usagereporting.internal.IUsageReportingService";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: B */
    public final String mo1501B() {
        return "com.google.android.gms.usagereporting.service.START";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: F */
    public final boolean mo1502F() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ne.AbstractC20834b, ke.C19920a.f
    /* JADX INFO: renamed from: j */
    public final void mo5455j() {
        try {
            BinderC16643T0 binderC16643T0 = (BinderC16643T0) this.f54442f0.getAndSet(null);
            if (binderC16643T0 != null) {
                BinderC16635S0 binderC16635S0 = new BinderC16635S0();
                C16612P0 c16612p0 = (C16612P0) m27411z();
                Parcel parcelM20487s = c16612p0.m20487s();
                C16717c0.m20496c(parcelM20487s, binderC16643T0);
                C16717c0.m20496c(parcelM20487s, binderC16635S0);
                c16612p0.m20486j1(parcelM20487s, 5);
            }
        } catch (RemoteException unused) {
        }
        super.mo5455j();
    }

    @Override // ne.AbstractC20834b, ke.C19920a.f
    /* JADX INFO: renamed from: m */
    public final int mo1504m() {
        return 12600000;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: s */
    public final IInterface mo1505s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.usagereporting.internal.IUsageReportingService");
        return iInterfaceQueryLocalInterface instanceof C16612P0 ? (C16612P0) iInterfaceQueryLocalInterface : new C16612P0(iBinder, "com.google.android.gms.usagereporting.internal.IUsageReportingService");
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: u */
    public final C19514d[] mo1796u() {
        return C16923z0.f54817a;
    }
}
