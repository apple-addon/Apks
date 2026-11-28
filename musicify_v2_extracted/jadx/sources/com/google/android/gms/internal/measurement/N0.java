package com.google.android.gms.internal.measurement;

import Re.RunnableC1989u3;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N0 extends V implements InterfaceC4672q0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RunnableC1989u3 f53558f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N0(RunnableC1989u3 runnableC1989u3) {
        super("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
        this.f53558f = runnableC1989u3;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4672q0
    public final void k1() {
        this.f53558f.run();
    }

    @Override // com.google.android.gms.internal.measurement.V
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 2) {
            return false;
        }
        k1();
        return true;
    }
}
