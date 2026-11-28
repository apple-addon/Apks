package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import ne.C20856m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.S0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17056S0 extends C16945C0.a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ BinderC17195l0 f55038e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C16945C0 f55039f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17056S0(C16945C0 c16945c0, BinderC17195l0 binderC17195l0) {
        super(true);
        this.f55038e = binderC17195l0;
        this.f55039f = c16945c0;
    }

    @Override // com.google.android.gms.internal.measurement.C16945C0.a
    /* JADX INFO: renamed from: a */
    public final void mo20749a() throws RemoteException {
        InterfaceC17188k0 interfaceC17188k0 = this.f55039f.f54844h;
        C20856m.m27427h(interfaceC17188k0);
        interfaceC17188k0.generateEventId(this.f55038e);
    }

    @Override // com.google.android.gms.internal.measurement.C16945C0.a
    /* JADX INFO: renamed from: b */
    public final void mo20750b() {
        this.f55038e.mo21572o(null);
    }
}
