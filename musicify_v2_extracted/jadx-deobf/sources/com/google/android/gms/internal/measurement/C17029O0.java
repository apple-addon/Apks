package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import ne.C20856m;
import p371Re.RunnableC5366u3;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17029O0 extends C16945C0.a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ RunnableC5366u3 f55016e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C16945C0 f55017f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17029O0(C16945C0 c16945c0, RunnableC5366u3 runnableC5366u3) {
        super(true);
        this.f55016e = runnableC5366u3;
        this.f55017f = c16945c0;
    }

    @Override // com.google.android.gms.internal.measurement.C16945C0.a
    /* JADX INFO: renamed from: a */
    public final void mo20749a() throws RemoteException {
        InterfaceC17188k0 interfaceC17188k0 = this.f55017f.f54844h;
        C20856m.m27427h(interfaceC17188k0);
        interfaceC17188k0.retrieveAndUploadBatches(new BinderC17022N0(this.f55016e));
    }
}
