package com.google.android.gms.internal.cast;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;
import p206je.C5157d;
import p245le.C5419y;
import p283ne.AbstractC5532g;
import p283ne.C5529d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U0 extends AbstractC5532g {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final AtomicReference f53006f0;

    public U0(Context context, Looper looper, C5419y c5419y, C5419y c5419y2, C5529d c5529d) {
        super(context, looper, 41, c5529d, c5419y, c5419y2);
        this.f53006f0 = new AtomicReference();
    }

    @Override // p283ne.AbstractC5527b
    public final String A() {
        return "com.google.android.gms.usagereporting.internal.IUsageReportingService";
    }

    @Override // p283ne.AbstractC5527b
    public final String B() {
        return "com.google.android.gms.usagereporting.service.START";
    }

    @Override // p283ne.AbstractC5527b
    public final boolean F() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p283ne.AbstractC5527b, ke.a.f
    public final void j() {
        try {
            T0 t9 = (T0) this.f53006f0.getAndSet(null);
            if (t9 != null) {
                S0 s10 = new S0();
                P0 p8 = (P0) z();
                Parcel parcelS = p8.s();
                C4369c0.c(parcelS, t9);
                C4369c0.c(parcelS, s10);
                p8.j1(parcelS, 5);
            }
        } catch (RemoteException unused) {
        }
        super.j();
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
        return 12600000;
    }

    @Override // p283ne.AbstractC5527b
    public final IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.usagereporting.internal.IUsageReportingService");
        return iInterfaceQueryLocalInterface instanceof P0 ? (P0) iInterfaceQueryLocalInterface : new P0(iBinder, "com.google.android.gms.usagereporting.internal.IUsageReportingService");
    }

    @Override // p283ne.AbstractC5527b
    public final C5157d[] u() {
        return C4552z0.f53376a;
    }
}
