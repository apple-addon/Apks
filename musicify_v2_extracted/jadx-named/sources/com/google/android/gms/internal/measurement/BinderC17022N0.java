package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.RemoteException;
import p371Re.RunnableC5366u3;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.N0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC17022N0 extends BinderC17076V implements InterfaceC17230q0 {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ RunnableC5366u3 f55001f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC17022N0(RunnableC5366u3 runnableC5366u3) {
        super("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
        this.f55001f = runnableC5366u3;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17230q0
    /* JADX INFO: renamed from: k1 */
    public final void mo20992k1() {
        this.f55001f.run();
    }

    @Override // com.google.android.gms.internal.measurement.BinderC17076V
    /* JADX INFO: renamed from: s */
    public final boolean mo7603s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 2) {
            return false;
        }
        mo20992k1();
        return true;
    }
}
