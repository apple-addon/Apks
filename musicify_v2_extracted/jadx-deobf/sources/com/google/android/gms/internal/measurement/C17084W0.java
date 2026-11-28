package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import ne.C20856m;
import ve.BinderC23744b;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17084W0 extends C16945C0.a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Exception f55070e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C16945C0 f55071f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17084W0(C16945C0 c16945c0, Exception exc) {
        super(false);
        this.f55070e = exc;
        this.f55071f = c16945c0;
    }

    @Override // com.google.android.gms.internal.measurement.C16945C0.a
    /* JADX INFO: renamed from: a */
    public final void mo20749a() throws RemoteException {
        InterfaceC17188k0 interfaceC17188k0 = this.f55071f.f54844h;
        C20856m.m27427h(interfaceC17188k0);
        interfaceC17188k0.logHealthData(5, "Error with data collection. Data lost.", new BinderC23744b(this.f55070e), new BinderC23744b(null), new BinderC23744b(null));
    }
}
