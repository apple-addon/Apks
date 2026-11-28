package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N0 extends com.google.android.gms.internal.measurement.V implements com.google.android.gms.internal.measurement.InterfaceC4672q0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Re.RunnableC1989u3 f53558f;

    public N0(Re.RunnableC1989u3 r1) {
            r0 = this;
            r0.f53558f = r1
            java.lang.String r1 = "com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback"
            r0.<init>(r1)
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4672q0
    public final void k1() {
            r0 = this;
            Re.u3 r0 = r0.f53558f
            r0.run()
            return
    }

    @Override // com.google.android.gms.internal.measurement.V
    public final boolean s(int r1, android.os.Parcel r2, android.os.Parcel r3) throws android.os.RemoteException {
            r0 = this;
            r2 = 2
            if (r1 != r2) goto L8
            r0.k1()
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }
}
